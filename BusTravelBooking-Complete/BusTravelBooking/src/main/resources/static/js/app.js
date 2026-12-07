const API = "/api/v1/bus-bookings";
const $ = id => document.getElementById(id);
const val = id => $(id).value.trim();
const qs = data => new URLSearchParams(data).toString();
const today = () => { const d = new Date(); return new Date(d-d.getTimezoneOffset()*60000).toISOString().slice(0,10); };
async function api(url, method="GET", data) {
    const options = {method, cache:"no-store"};
    if(data) { options.headers={"Content-Type":"application/json"}; options.body=JSON.stringify(data); }
    const r=await fetch(url,options);
    const result=r.status===204 ? null : await r.json().catch(()=>null);
    if(!r.ok) throw Error(result?.message || result?.detail || `Request failed (${r.status})`);
    return result;
}
function el(tag,text="",cls="") { const n=document.createElement(tag); n.textContent=text; n.className=cls; return n; }
function btn(text,fn,cls="") { const b=el("button",text,cls); b.type="button"; b.onclick=fn; return b; }
function msg(id,text,error=false) { $(id).textContent=text; $(id).className=error?"error":"success"; }
const money=n=>`₹${Number(n).toFixed(2)}`;
const fields=[["Booking ID","bookingId"],["Passenger","passengerName"],["Bus Number","busNumber"],["Source","source"],["Destination","destination"],["Travel Date","travelDate"],["Seat","seatNumber"],["Fare","ticketFare"]];
const fieldValue=(b,k)=>k==="ticketFare"?money(b[k]):b[k];
function table(id,rows,mode="view") {
    const target=$(id); target.replaceChildren();
    if(!rows.length){target.textContent="No bookings found.";return;}
    const t=el("table"), head=t.createTHead().insertRow();
    fields.forEach(([label])=>head.append(el("th",label)));
    head.append(el("th","Status"));
    if(mode!=="view")head.append(el("th","Action"));
    const body=t.createTBody();
    rows.forEach(b=>{const row=body.insertRow();fields.forEach(([,k])=>row.insertCell().textContent=fieldValue(b,k));row.insertCell().append(el("span","Confirmed","badge"));if(mode!=="view")row.insertCell().append(btn(mode==="edit"?"Update":"Cancel",()=>openDialog(b,mode),mode==="cancel"?"danger":""));});
    target.append(t);
}
let tableVersion=0;
async function load(id,url=API,mode="view") { const version=++tableVersion; $(id).textContent="Loading…";try{const rows=await api(url);if(version===tableVersion)table(id,rows,mode);}catch(e){if(version===tableVersion)$(id).textContent=e.message;} }
// Booking page
if($("searchForm")) {
    let bus=null,seat=null,date="",version=0,submitting=false;
    $("travelDate").min=today();
    function reset(){version++;bus=null;seat=null;$("busResults").replaceChildren();$("seatSection").hidden=true;$("passengerSection").hidden=true;msg("searchMessage","");}
	// Source and destination: allow only alphabets and spaces

	["source", "destination"].forEach(id => {

	    $(id).oninput = function () {

	        this.value = this.value.replace(/[^a-zA-Z ]/g, "");

	        reset();

	    };

	});

	// Journey date

	$("travelDate").oninput = reset;

	// Passenger name: allow only alphabets and spaces

	$("passengerName").oninput = function () {

	    this.value = this.value.replace(/[^a-zA-Z ]/g, "");

	};
    $("searchForm").onsubmit=async e=>{
        e.preventDefault();reset();msg("bookingMessage","");const token=version;
        const source=val("source"),destination=val("destination");date=val("travelDate");
        if(!source||!destination||source.toLowerCase()===destination.toLowerCase()||!date||date<today())return msg("searchMessage","Enter different cities and a valid date.",true);
        msg("searchMessage","Searching…");
        try{const buses=await api(`/api/v1/buses/search?${qs({source,destination})}`);if(token!==version)return;
            msg("searchMessage",buses.length?`${buses.length} bus(es) found.`:"No buses found for this route.");
            buses.forEach(b=>{const card=el("article","","card");card.append(el("h2",b.busName));[`${b.busNumber} · ${b.busType}`,`${b.source} → ${b.destination}`,`Departure: ${b.departureTime} | Arrival: ${b.arrivalTime}`,`Total seats: ${b.totalSeats}`,`Fare: ${money(b.ticketFare)}`].forEach(s=>card.append(el("p",s)));card.append(btn("Select bus",()=>select(b)));$("busResults").append(card);});
        }catch(e){if(token===version)msg("searchMessage",e.message,true);}
    };
    async function select(b){if(submitting)return;const token=++version;bus=b;seat=null;$("seatSection").hidden=false;$("passengerSection").hidden=true;$("seats").textContent="Loading…";msg("seatMessage","");
        try{const booked=await api(`${API}/booked-seats?${qs({busNumber:b.busNumber,travelDate:date})}`);if(token!==version)return;$("seats").replaceChildren();
            for(let i=1;i<=Math.min(50,b.totalSeats);i++){if((i-1)%4===2)$("seats").append(el("div"));const s=btn(i,()=>{if(submitting)return;seat=i;document.querySelectorAll(".seat").forEach(n=>{if(!n.disabled)n.className="seat "+(n===s?"selected":"available");});msg("seatMessage",`Selected seat: ${i}`);$("passengerSection").hidden=false;$("summary").textContent=`${b.busName} | Seat ${i} | ${date} | ${money(b.ticketFare)}`;},"seat available");if(booked.map(Number).includes(i)){s.disabled=true;s.className="seat booked";}$("seats").append(s);}$("seatSection").scrollIntoView({behavior:"smooth"});
        }catch(e){if(token===version)$("seats").textContent=e.message;}
    }
    $("bookingForm").onsubmit=async e=>{e.preventDefault();if(submitting)return;if(!bus||seat===null||!val("passengerName"))return msg("bookingMessage","Complete passenger and seat details.",true);submitting=true;const controls=[...document.querySelectorAll("main input,main button")].filter(n=>!n.disabled);controls.forEach(n=>n.disabled=true);
        try{const b=await api(API,"POST",{passengerName:val("passengerName"),busNumber:bus.busNumber,source:bus.source,destination:bus.destination,travelDate:date,seatNumber:seat,ticketFare:Number(bus.ticketFare)});reset();$("bookingForm").reset();msg("bookingMessage",`Booking successful! Booking ID: ${b.bookingId}. View it in My Bookings.`);}catch(e){msg("bookingMessage",e.message,true);}finally{submitting=false;controls.forEach(n=>n.disabled=false);}
    };
}
// View, update and cancel pages
let current=null,action="";
function refresh(){return load("records",API,$("records").dataset.mode);}
if($("records")){$("refresh").onclick=refresh;refresh();}
function openDialog(b,mode){current=b;action=mode;const edit=mode==="edit";$("dialogTitle").textContent=edit?"Update booking":"Cancel booking?";$("details").replaceChildren();fields.forEach(([label,k])=>$("details").append(el("dt",label),el("dd",fieldValue(b,k))));$("editFields").hidden=!edit;["editName","editDate"].forEach(id=>{$(id).disabled=!edit;$(id).required=edit;});$("editName").value=b.passengerName;$("editDate").value=b.travelDate;$("editDate").min=today();$("confirmDialog").textContent=edit?"Save changes":"Confirm cancellation";$("confirmDialog").className=edit?"":"danger";$("closeDialog").textContent=edit?"Close":"Keep booking";msg("dialogMessage",edit?"":"Cancellation cannot be undone. The seat will be released.",!edit);$("dialog").showModal();}
if($("dialog")){
    $("closeDialog").onclick=()=>$("dialog").close();$("dialog").oncancel=e=>{if($("confirmDialog").disabled)e.preventDefault();};
    $("dialogForm").onsubmit=async e=>{e.preventDefault();const b=current,edit=action==="edit";$("confirmDialog").disabled=$("closeDialog").disabled=true;
        try{if(edit){const passengerName=val("editName"),travelDate=val("editDate");if(!passengerName||!travelDate||travelDate<today())throw Error("Enter valid passenger details.");if(travelDate!==b.travelDate){const seats=await api(`${API}/booked-seats?${qs({busNumber:b.busNumber,travelDate})}`);if(seats.map(Number).includes(Number(b.seatNumber)))throw Error("Seat unavailable on that date.");}await api(`${API}/${b.bookingId}`,"PUT",{passengerName,travelDate,busNumber:b.busNumber,source:b.source,destination:b.destination,seatNumber:b.seatNumber,ticketFare:Number(b.ticketFare)});}else await api(`${API}/${b.bookingId}`,"DELETE");$("dialog").close();msg("recordMessage",edit?"Booking updated successfully.":"Booking cancelled successfully.");await refresh();}catch(e){msg("dialogMessage",e.message,true);}finally{$("confirmDialog").disabled=$("closeDialog").disabled=false;}
    };
}
// Reports
document.querySelectorAll("[data-report]").forEach(form=>form.onsubmit=e=>{e.preventDefault();const params=Object.fromEntries([...new FormData(form)].map(([k,v])=>[k,v.trim()]));if(Object.values(params).some(v=>!v)||(params.source&&params.source.toLowerCase()===params.dest.toLowerCase())){$("reportResults").textContent="Enter valid report details.";return;}load("reportResults",`${API}/reports/${form.dataset.report}?${qs(params)}`);});
