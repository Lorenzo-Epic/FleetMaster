INSERT INTO fleetmaster."LicensePlan"
    (name, monthly_price, max_drivers, max_active_orders)
VALUES
    ('Basic',        100.00,  5, 10),
    ('Professional', 150.00, 10, 20),
    ('Enterprise',   250.00, 20, 40)
ON CONFLICT (name) DO NOTHING;
