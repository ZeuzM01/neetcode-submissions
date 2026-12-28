

create table videos (

    id INTEGER,
    name TEXT,
    created_at DATE,
    published BOOLEAN

);

select * from videos;





-- Do not modify below this line --
SELECT table_name, column_name, data_type
FROM information_schema.columns
WHERE table_name = 'videos';
