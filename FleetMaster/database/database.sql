-- Stop immediately if a statement fails.
\set ON_ERROR_STOP on

-- Apply the whole script as one transaction.
BEGIN;

CREATE SCHEMA IF NOT EXISTS fleetmaster;

-- Unqualified table names below refer to this schema.
SET LOCAL search_path = fleetmaster, pg_catalog;


-- 1. Company
CREATE TABLE "Company" (
    company_id INT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
    company_name TEXT,
    business_email TEXT,
    activated_at TIMESTAMPTZ,
    account_status TEXT
);


-- 2. LicensePlan
CREATE TABLE "LicensePlan" (
    plan_id INT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
    name TEXT UNIQUE,
    monthly_price NUMERIC(12, 2),
    max_drivers INTEGER,
    max_active_orders INTEGER
);


-- 3. Subscription
CREATE TABLE "Subscription" (
    subscription_id INT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,

    plan_id INT NOT NULL
        REFERENCES "LicensePlan"(plan_id),

    company_id INT NOT NULL
        REFERENCES "Company"(company_id)
);


-- 4. Location
CREATE TABLE "Location" (
    location_id INT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
    name TEXT,
    address TEXT,
    location_type TEXT,

    company_id INT NOT NULL
        REFERENCES "Company"(company_id)
);


-- 5. UserAccount
CREATE TABLE "UserAccount" (
    user_id INT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
    email TEXT,
    password_hash TEXT,
    name TEXT,
    role TEXT,
    failed_login_attempts INTEGER,
    blocked_until TIMESTAMPTZ,
    email_verified_at TIMESTAMPTZ,

    company_id INT NOT NULL
        REFERENCES "Company"(company_id),

    location_id INT
        REFERENCES "Location"(location_id)
);

CREATE TYPE vehicle_type_enum AS ENUM ('lorry', 'van', 'refrigerated_truck');
CREATE TYPE load_type_enum AS ENUM ('normal', 'refrigerated', 'hazardous');

-- 6. Vehicle
CREATE TABLE "Vehicle" (
    vehicle_id INT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
    registration_number TEXT,
    vehicle_type vehicle_type_enum,
    load_capacity_kg NUMERIC(12, 3),
    supported_load_type load_type_enum,
    manufacture_year INTEGER,
    operational_status TEXT,

    company_id INT NOT NULL
        REFERENCES "Company"(company_id)
);


-- 7. TransportOrder
CREATE TABLE "TransportOrder" (
    order_id INT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,

    -- These three references are inferred from their column names.
    driver_user_id INT
        REFERENCES "UserAccount"(user_id),

    pickup_location_id INT
        REFERENCES "Location"(location_id),

    delivery_location_id INT
        REFERENCES "Location"(location_id),

    load_type load_type_enum,
    load_weight_kg NUMERIC(12, 3),
    planned_pickup_at TIMESTAMPTZ,
    planned_delivery_at TIMESTAMPTZ,
    status TEXT,

    company_id INT NOT NULL
        REFERENCES "Company"(company_id),

    vehicle_id INT NOT NULL
        REFERENCES "Vehicle"(vehicle_id),

    user_id INT NOT NULL
        REFERENCES "UserAccount"(user_id),

    location_id INT NOT NULL
        REFERENCES "Location"(location_id)
);


-- 8. RouteEvent
CREATE TABLE "RouteEvent" (
    event_id INT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
    event_type TEXT,
    occurred_at TIMESTAMPTZ,
    location_description TEXT,
    latitude NUMERIC(10, 7),
    longitude NUMERIC(10, 7),

    order_id INT NOT NULL
        REFERENCES "TransportOrder"(order_id)
);


-- 9. Maintenance
CREATE TABLE "Maintenance" (
    maintenance_id INT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
    maintenance_date DATE,
    maintenance_type TEXT,
    result TEXT,

    vehicle_id INT NOT NULL
        REFERENCES "Vehicle"(vehicle_id)
);


-- 10. UserPreference
CREATE TABLE "UserPreference" (
    preference_id INT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
    preference_key TEXT NOT NULL UNIQUE,
    preference_value TEXT,

    user_id INT NOT NULL
        REFERENCES "UserAccount"(user_id)
);


-- 11. AuthToken
CREATE TABLE "AuthToken" (
    token_id INT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
    token_hash TEXT NOT NULL,
    purpose TEXT,
    expires_at TIMESTAMPTZ,
    used_at TIMESTAMPTZ NOT NULL,

    user_id INT NOT NULL
        REFERENCES "UserAccount"(user_id)
);


-- 12. LoadingActivity
CREATE TABLE "LoadingActivity" (
    activity_id INT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,

    -- Reference inferred from the column name.
    registered_by_user_id INT
        REFERENCES "UserAccount"(user_id),

    activity_type TEXT,
    occurred_at TIMESTAMPTZ NOT NULL,

    user_id INT NOT NULL
        REFERENCES "UserAccount"(user_id),

    location_id INT NOT NULL
        REFERENCES "Location"(location_id),

    order_id INT NOT NULL
        REFERENCES "TransportOrder"(order_id)
);


-- 13. Invitation
CREATE TABLE "Invitation" (
    invitation_id INT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,

    -- References inferred from the column names.
    sender_company_id INT
        REFERENCES "Company"(company_id),

    -- Spelling retained from the ERD.
    accpeted_company_id INT
        REFERENCES "Company"(company_id),

    invited_email TEXT,
    status TEXT,
    sent_at TIMESTAMPTZ,
    accepted_at TIMESTAMPTZ,
    expires_at TIMESTAMPTZ,

    company_id INT
        REFERENCES "Company"(company_id)
);


-- 14. DiscountAward
CREATE TABLE "DiscountAward" (
    discount_award_id INT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,

    -- Reference inferred from the column name.
    company_id INT
        REFERENCES "Company"(company_id),

    discount_percentage NUMERIC(5, 2),
    valid_from TIMESTAMPTZ,
    valid_until TIMESTAMPTZ,

    invitation_id INT NOT NULL
        REFERENCES "Invitation"(invitation_id)
);


-- 15. Invoice
CREATE TABLE "Invoice" (
    invoice_id INT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
    invoice_date DATE,
    due_date DATE,
    billing_period_start DATE,

    -- Spelling retained from the ERD.
    blling_period_end DATE,

    subtotal NUMERIC(12, 2),
    discount_amount NUMERIC(12, 2),
    total_amount NUMERIC(12, 2),
    payment_status TEXT,
    paid_at TIMESTAMPTZ,

    subscription_id INT NOT NULL
        REFERENCES "Subscription"(subscription_id),

    discount_award_id INT NOT NULL
        REFERENCES "DiscountAward"(discount_award_id)
);

COMMIT;
