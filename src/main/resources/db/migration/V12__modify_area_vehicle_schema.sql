ALTER TABLE parking_areas
    ADD area_type NVARCHAR(50) NOT NULL;

ALTER TABLE vehicles
    ADD color     NVARCHAR(50) NOT NULL,
        brand     NVARCHAR(100)    NULL,
        description NVARCHAR(MAX)  NULL;
ALTER TABLE  vehicles
    DROP COLUMN priority;