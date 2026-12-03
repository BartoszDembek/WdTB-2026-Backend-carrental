insert into rental (reservation_number, start_date, end_date, pickup_city, total_price, status, customer_id, car_id) values
    ('WYN-P3-001', '2026-11-20', '2026-11-23', 'Wrocław', 500.00, 'RETURNED',
     (select id from customer where email = 'jan.nowak@example.com'),
     (select id from car where plate_number = 'DW 12345'));