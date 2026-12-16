-- Run with psql --single-transaction --set=ON_ERROR_STOP=1.
DO $$
DECLARE
    account_name TEXT;
BEGIN
    FOREACH account_name IN ARRAY ARRAY[
        'api_user_account',
        'junior_employee',
        'mid_employee',
        'senior_employee'
    ]
    LOOP
        IF NOT EXISTS (
            SELECT 1
            FROM pg_roles
            WHERE rolname = account_name
        ) THEN
            EXECUTE format('CREATE ROLE %I', account_name);
        END IF;

        EXECUTE format(
            'ALTER ROLE %I LOGIN NOSUPERUSER NOCREATEDB
             NOCREATEROLE NOREPLICATION NOBYPASSRLS',
            account_name
        );
    END LOOP;
END
$$;

GRANT CONNECT ON DATABASE appdb
TO api_user_account, junior_employee,
   mid_employee, senior_employee;

GRANT USAGE ON SCHEMA fleetmaster
TO api_user_account, junior_employee,
   mid_employee, senior_employee;

-- Remove inherited PUBLIC permissions that would let the service create objects.
REVOKE CREATE, TEMPORARY ON DATABASE appdb
FROM PUBLIC, api_user_account, junior_employee, mid_employee, senior_employee;

REVOKE CREATE ON SCHEMA public, fleetmaster
FROM PUBLIC, api_user_account, junior_employee, mid_employee, senior_employee;

CREATE OR REPLACE VIEW fleetmaster.employee_company_summary AS
SELECT company_id, company_name, activated_at, account_status
FROM fleetmaster."Company";

CREATE OR REPLACE VIEW fleetmaster.employee_registered_vehicles AS
SELECT vehicle_id, company_id, registration_number, vehicle_type, operational_status
FROM fleetmaster."Vehicle";

CREATE OR REPLACE VIEW fleetmaster.employee_order_status AS
SELECT order_id, company_id, status
FROM fleetmaster."TransportOrder";

CREATE OR REPLACE VIEW fleetmaster.employee_trip_details AS
SELECT order_id, company_id, vehicle_id, driver_user_id,
       pickup_location_id, delivery_location_id, planned_pickup_at,
       planned_delivery_at, status
FROM fleetmaster."TransportOrder";

CREATE OR REPLACE VIEW fleetmaster.senior_billing AS
SELECT company.company_id, company.company_name, plan.name AS license_plan,
       invoice.invoice_id, invoice.invoice_date, invoice.due_date,
       invoice.total_amount, invoice.payment_status
FROM fleetmaster."Invoice" AS invoice
JOIN fleetmaster."Subscription" AS subscription USING (subscription_id)
JOIN fleetmaster."Company" AS company USING (company_id)
JOIN fleetmaster."LicensePlan" AS plan USING (plan_id);

-- Reapply the grants to the existing FleetMaster schema as well as a fresh one.
REVOKE ALL ON ALL TABLES IN SCHEMA fleetmaster
FROM PUBLIC, api_user_account, junior_employee, mid_employee, senior_employee;

REVOKE ALL ON ALL SEQUENCES IN SCHEMA fleetmaster
FROM PUBLIC, api_user_account, junior_employee, mid_employee, senior_employee;

REVOKE EXECUTE ON ALL ROUTINES IN SCHEMA fleetmaster
FROM PUBLIC, api_user_account, junior_employee, mid_employee, senior_employee;

GRANT SELECT ON fleetmaster.employee_company_summary,
                fleetmaster.employee_registered_vehicles,
                fleetmaster.employee_order_status
TO junior_employee, mid_employee;

GRANT SELECT ON fleetmaster.employee_trip_details TO mid_employee;
GRANT UPDATE (operational_status) ON fleetmaster.employee_registered_vehicles TO mid_employee;
GRANT UPDATE (planned_pickup_at, planned_delivery_at)
ON fleetmaster.employee_trip_details TO mid_employee;

GRANT SELECT, INSERT, UPDATE, DELETE ON
    fleetmaster."Company", fleetmaster."LicensePlan", fleetmaster."Subscription",
    fleetmaster."Location", fleetmaster."UserAccount", fleetmaster."Vehicle",
    fleetmaster."TransportOrder", fleetmaster."RouteEvent", fleetmaster."Maintenance",
    fleetmaster."UserPreference", fleetmaster."AuthToken", fleetmaster."LoadingActivity",
    fleetmaster."Invitation", fleetmaster."DiscountAward", fleetmaster."Invoice"
TO senior_employee;

GRANT USAGE ON ALL SEQUENCES IN SCHEMA fleetmaster TO senior_employee;

GRANT SELECT ON fleetmaster.employee_company_summary,
                fleetmaster.employee_registered_vehicles,
                fleetmaster.employee_order_status,
                fleetmaster.employee_trip_details,
                fleetmaster.senior_billing
TO senior_employee;

-- The JPA repositories read vehicles and maintenance records. Maintenance
-- also reads the associated vehicle for filtering and JSON serialization.
GRANT SELECT ON fleetmaster."Vehicle", fleetmaster."Maintenance" TO api_user_account;
