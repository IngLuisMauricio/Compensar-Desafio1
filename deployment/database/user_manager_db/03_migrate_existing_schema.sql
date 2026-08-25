ALTER TABLE workday
    ADD COLUMN IF NOT EXISTS work_days VARCHAR(50);

UPDATE workday
SET work_days = :'default_work_days'
WHERE work_days IS NULL;

ALTER TABLE workday
    ALTER COLUMN work_days SET NOT NULL;

ALTER TABLE employee
    ADD COLUMN IF NOT EXISTS id_workday INTEGER;

WITH inserted_workday AS (
    INSERT INTO workday(start_hour, end_hour, work_days)
    SELECT
        :'default_start_hour'::TIME,
        :'default_end_hour'::TIME,
        :'default_work_days'
    WHERE NOT EXISTS (SELECT 1 FROM workday)
    RETURNING id
),
selected_workday AS (
    SELECT id FROM inserted_workday
    UNION ALL
    SELECT id FROM workday
    ORDER BY id
    LIMIT 1
)
UPDATE employee
SET id_workday = (SELECT id FROM selected_workday)
WHERE id_workday IS NULL;

ALTER TABLE employee
    ALTER COLUMN id_workday SET NOT NULL;

DO $$
BEGIN
    IF NOT EXISTS (
        SELECT 1
        FROM information_schema.table_constraints
        WHERE constraint_name = 'fk_employee_workday'
          AND table_name = 'employee'
    ) THEN
        ALTER TABLE employee
            ADD CONSTRAINT fk_employee_workday FOREIGN KEY (id_workday) REFERENCES workday(id);
    END IF;
END $$;
