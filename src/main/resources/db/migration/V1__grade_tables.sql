create table grade (
    id serial primary key,
    name varchar(255) not null
);

create table subject (
    id serial primary key,
    grade_id int not null,
    name varchar(255) not null,
    foreign key (grade_id) references grade(id)
);

create table question_level (
    id serial primary key,
    name varchar(255) not null
);