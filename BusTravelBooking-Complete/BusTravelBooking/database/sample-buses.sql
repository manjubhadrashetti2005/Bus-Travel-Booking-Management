-- Run only after Hibernate creates the tables. Default Spring Boot physical naming.
USE busticketdb;
INSERT INTO buses (bus_number,bus_name,bus_type,source,destination,departure_time,arrival_time,ticket_fare,total_seats,is_active)
SELECT 'KA19AB1234','Coastal Express','AC Sleeper','Mangalore','Bangalore','21:00:00','06:00:00',1200.00,40,TRUE
WHERE NOT EXISTS (SELECT 1 FROM buses WHERE bus_number='KA19AB1234');
INSERT INTO buses (bus_number,bus_name,bus_type,source,destination,departure_time,arrival_time,ticket_fare,total_seats,is_active)
SELECT 'KA20CD5678','City Travels','Non-AC Sleeper','Mangalore','Bangalore','20:00:00','05:30:00',850.00,40,TRUE
WHERE NOT EXISTS (SELECT 1 FROM buses WHERE bus_number='KA20CD5678');
