-- Anna Kowalska dostaje dwa wynajmy ACTIVE: bez distinct wyszłaby w wyniku dwa razy.
insert into rental (reservation_number, start_date, end_date, pickup_city, total_price, status, customer_id, car_id) values
 ('WYN-P2-004', '2026-11-10', '2026-11-12', 'Wrocław', 298.00, 'ACTIVE',
  (select id from customer where email = 'anna.kowalska@example.com'),
  (select id from car where plate_number = 'DW 67890')),
 ('WYN-P2-003', '2026-11-15', '2026-11-17', 'Wrocław', 298.00, 'ACTIVE',
  (select id from customer where email = 'anna.kowalska@example.com'),
  (select id from car where plate_number = 'DW 12345'));