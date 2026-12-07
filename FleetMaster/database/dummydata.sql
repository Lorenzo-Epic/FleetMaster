BEGIN;

SET LOCAL search_path = fleetmaster, pg_catalog;

-- Companies and subscriptions
INSERT INTO "Company" (company_name, business_email, activated_at, account_status)
VALUES
    ('Frisian Freight',   'office@frisian-freight.example.test',   CURRENT_DATE - 70, 'active'),
    ('IJssel Logistics',  'office@ijssel-logistics.example.test', CURRENT_DATE - 45, 'active');

INSERT INTO "Subscription" (plan_id, company_id)
VALUES
    ((SELECT plan_id FROM "LicensePlan" WHERE name = 'Professional'),
     (SELECT company_id FROM "Company" WHERE company_name = 'Frisian Freight')),
    ((SELECT plan_id FROM "LicensePlan" WHERE name = 'Basic'),
     (SELECT company_id FROM "Company" WHERE company_name = 'IJssel Logistics'));

-- Locations and employees
INSERT INTO "Location" (name, address, location_type, company_id)
VALUES
    ('Leeuwarden Depot', 'Depotstraat 10, Leeuwarden', 'depot',
     (SELECT company_id FROM "Company" WHERE company_name = 'Frisian Freight')),
    ('Heerenveen Warehouse', 'Pakhuisweg 20, Heerenveen', 'warehouse',
     (SELECT company_id FROM "Company" WHERE company_name = 'Frisian Freight')),
    ('Zwolle Depot', 'Depotstraat 15, Zwolle', 'depot',
     (SELECT company_id FROM "Company" WHERE company_name = 'IJssel Logistics')),
    ('Kampen Warehouse', 'Pakhuisweg 25, Kampen', 'warehouse',
     (SELECT company_id FROM "Company" WHERE company_name = 'IJssel Logistics'));

INSERT INTO "UserAccount" (email, name, role, company_id, location_id, failed_login_attempts, email_verified_at)
VALUES
    ('admin@frisian-freight.example.test', 'Noor de Vries', 'company_administrator',
     (SELECT company_id FROM "Company" WHERE company_name = 'Frisian Freight'), NULL, 0, CURRENT_DATE),
    ('planner@frisian-freight.example.test', 'Sam Bakker', 'planner',
     (SELECT company_id FROM "Company" WHERE company_name = 'Frisian Freight'),
     (SELECT location_id FROM "Location" WHERE name = 'Leeuwarden Depot'), 0, CURRENT_DATE),
    ('driver@frisian-freight.example.test', 'Daan Visser', 'driver',
     (SELECT company_id FROM "Company" WHERE company_name = 'Frisian Freight'),
     (SELECT location_id FROM "Location" WHERE name = 'Leeuwarden Depot'), 0, CURRENT_DATE),
    ('warehouse@frisian-freight.example.test', 'Roos Jansen', 'warehouse_employee',
     (SELECT company_id FROM "Company" WHERE company_name = 'Frisian Freight'),
     (SELECT location_id FROM "Location" WHERE name = 'Heerenveen Warehouse'), 0, CURRENT_DATE),
    ('planner@ijssel-logistics.example.test', 'Luca Mulder', 'planner',
     (SELECT company_id FROM "Company" WHERE company_name = 'IJssel Logistics'),
     (SELECT location_id FROM "Location" WHERE name = 'Zwolle Depot'), 0, CURRENT_DATE),
    ('driver@ijssel-logistics.example.test', 'Eva Bos', 'driver',
     (SELECT company_id FROM "Company" WHERE company_name = 'IJssel Logistics'),
     (SELECT location_id FROM "Location" WHERE name = 'Zwolle Depot'), 0, CURRENT_DATE);

-- Vehicles and maintenance
INSERT INTO "Vehicle" (registration_number, vehicle_type, load_capacity_kg,
                       supported_load_type, manufacture_year, operational_status, company_id)
VALUES
    ('DEMO-FR-01', 'lorry', 12000, 'normal', 2021, 'available',
     (SELECT company_id FROM "Company" WHERE company_name = 'Frisian Freight')),
    ('DEMO-FR-02', 'van', 1200, 'normal', 2023, 'maintenance',
     (SELECT company_id FROM "Company" WHERE company_name = 'Frisian Freight')),
    ('DEMO-FR-03', 'refrigerated_truck', 7500, 'refrigerated', 2024, 'available',
     (SELECT company_id FROM "Company" WHERE company_name = 'Frisian Freight')),
    ('DEMO-IJ-01', 'lorry', 14000, 'hazardous', 2022, 'available',
     (SELECT company_id FROM "Company" WHERE company_name = 'IJssel Logistics'));

INSERT INTO "Maintenance" (maintenance_date, maintenance_type, result, vehicle_id)
VALUES
    (CURRENT_DATE - 65, 'annual_inspection', 'passed',
     (SELECT vehicle_id FROM "Vehicle" WHERE registration_number = 'DEMO-FR-01')),
    (CURRENT_DATE - 14, 'oil_change', 'completed',
     (SELECT vehicle_id FROM "Vehicle" WHERE registration_number = 'DEMO-FR-01')),
    (CURRENT_DATE, 'brake_inspection', 'repair_required',
     (SELECT vehicle_id FROM "Vehicle" WHERE registration_number = 'DEMO-FR-02'));

-- Transport orders
INSERT INTO "TransportOrder" (load_type, load_weight_kg, planned_pickup_at, planned_delivery_at, status,
                               company_id, vehicle_id, user_id, location_id,
                               driver_user_id, pickup_location_id, delivery_location_id)
VALUES
    ('normal', 4500, CURRENT_DATE - 3 + TIME '08:00', CURRENT_DATE - 3 + TIME '11:00', 'completed',
     (SELECT company_id FROM "Company" WHERE company_name = 'Frisian Freight'),
     (SELECT vehicle_id FROM "Vehicle" WHERE registration_number = 'DEMO-FR-01'),
     (SELECT user_id FROM "UserAccount" WHERE email = 'planner@frisian-freight.example.test'),
     (SELECT location_id FROM "Location" WHERE name = 'Leeuwarden Depot'),
     (SELECT user_id FROM "UserAccount" WHERE email = 'driver@frisian-freight.example.test'),
     (SELECT location_id FROM "Location" WHERE name = 'Leeuwarden Depot'),
     (SELECT location_id FROM "Location" WHERE name = 'Heerenveen Warehouse')),
    ('hazardous', 5100, CURRENT_DATE + 1 + TIME '09:00', CURRENT_DATE + 1 + TIME '13:00', 'planned',
     (SELECT company_id FROM "Company" WHERE company_name = 'IJssel Logistics'),
     (SELECT vehicle_id FROM "Vehicle" WHERE registration_number = 'DEMO-IJ-01'),
     (SELECT user_id FROM "UserAccount" WHERE email = 'planner@ijssel-logistics.example.test'),
     (SELECT location_id FROM "Location" WHERE name = 'Zwolle Depot'),
     (SELECT user_id FROM "UserAccount" WHERE email = 'driver@ijssel-logistics.example.test'),
     (SELECT location_id FROM "Location" WHERE name = 'Zwolle Depot'),
     (SELECT location_id FROM "Location" WHERE name = 'Kampen Warehouse'));

COMMIT;
