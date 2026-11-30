# BusGo — Bus Travel Booking Management System

Spring Boot 3.3.5 / Java 17+ / MySQL / HTML5 / CSS3 / JavaScript.

## Run in Eclipse
1. Extract the ZIP. Import > Maven > Existing Maven Projects. Select the folder containing pom.xml.
2. Start MySQL. Check src/main/resources/application.properties for your local database credentials. This file is preserved from the upload; keep it private.
3. Run BusTravelBookingApplication.java as a Java or Spring Boot application. Maven downloads dependencies on first use.
4. Open http://localhost:8080/ (not the HTML file directly).
5. If the database is new, run database/sample-buses.sql AFTER the first application startup creates the tables. Existing databases need no changes.

## Pages
index.html, booking.html, mybookings.html, update.html, cancel.html, reports.html. Shared css/style.css and js/app.js. No Bootstrap or external libraries.

## API reference
Base: http://localhost:8080/api/v1/bus-bookings
- POST base — 201; GET base — 200
- GET /{id} — 200; PUT /{id} — 200; DELETE /{id} — 204
- GET /reports/route?source=Mangalore&dest=Bangalore
- GET /reports/date?travelDate=YYYY-MM-DD
- GET /reports/passenger?passengerName=Example
- GET /booked-seats?busNumber=KA19AB1234&travelDate=YYYY-MM-DD
- GET http://localhost:8080/api/v1/buses/search?source=Mangalore&destination=Bangalore
POST/PUT JSON fields: passengerName, busNumber, source, destination, travelDate, seatNumber, ticketFare. Use a present/future date and available seat.

## Demo checklist
Search Mangalore to Bangalore; select a bus and available seat; book; view booking; update name/date; test all three reports; cancel after reviewing details; verify released seat; inspect browser console. My Bookings lists all reservations because the original backend has no authentication. Confirmed means a reservation exists, not that payment was processed.

## Preservation
All Java files, pom.xml, Eclipse metadata and application.properties are copied unchanged. Only frontend and documentation were replaced; target build output was excluded. The database itself is not included. The optional SQL is sample inventory, not a database backup. Bootstrap was omitted by request; confirm rubric acceptance with your lecturer.
