\set ON_ERROR_STOP on

BEGIN;

-- This file creates db config accounts in case they dont exist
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
            EXECUTE format(
                'CREATE ROLE %I LOGIN NOSUPERUSER NOCREATEDB
                 NOCREATEROLE NOREPLICATION NOBYPASSRLS',
                account_name
            );
        END IF;
    END LOOP;
END
$$;

GRANT CONNECT ON DATABASE appdb
TO api_user_account, junior_employee,
   mid_employee, senior_employee;

GRANT USAGE ON SCHEMA fleetmaster
TO api_user_account, junior_employee,
   mid_employee, senior_employee;

COMMIT;