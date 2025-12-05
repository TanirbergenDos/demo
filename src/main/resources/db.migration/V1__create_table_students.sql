-- noinspection SqlCurrentSchemaInspectionForFile

create table if not exists countries(
                                        id              bigint primary key,
                                        name            varchar(255)
    );

create table if not exists cities(
                                     id              bigint primary key,
                                     name            varchar(255),
    country_id      bigint references countries(id)
    );

create table if not exists teachers(
                                       id              bigint primary key,
                                       first_name      varchar(255),
    last_name       varchar(255),
    email           varchar(255)
    );

create table if not exists courses(
                                      id              bigint primary key,
                                      teacher_id      bigint references teachers(id),
    title           varchar(255),
    credits         int
    );

create table if not exists students(
                                       id              bigint primary key,
                                       name            varchar(255),
    email           varchar(255),
    dob             date,
    phone           varchar(255),
    address         varchar(255),
    city_id         bigint references cities(id),
    country_id      bigint references countries(id),
    active          boolean,
    enrolled_date   date,
    average_score   double precision
    );

create table if not exists student_courses(
                                              student_id      bigint references students(id),
    course_id       bigint references courses(id)
    );

create sequence if not exists all_sequence;
