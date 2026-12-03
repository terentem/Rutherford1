-- liquibase formatted sql

        -- changeset terentem:9-add-columns-to-professors

        ALTER TABLE professors
        ADD COLUMN create_date DATE,
        ADD COLUMN update_date DATE;

        -- rollback ALTER TABLE professors DROP COLUMN create_date, DROP COLUMN update_date;