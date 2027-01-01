create table question
(
    id         serial,
    text       varchar(512) not null,
    question_level_id int not null,
    is_deleted boolean   default false,
    created_at timestamp default current_timestamp,
    updated_at timestamp default current_timestamp,
    deleted_at timestamp default null,
    constraint question_pk primary key (id),
    constraint question_question_level_fk foreign key (question_level_id) references question_level (id)
);

/*Following table is answer table which stores answers for each question. Each row is a single option for a question.*/

create table answer
(
    id           serial,
    question_id  int          not null,
    text         varchar(512) not null,
    answer_order int       default 0,
    is_correct   boolean   default false,
    is_deleted   boolean   default false,
    created_at   timestamp default current_timestamp,
    updated_at   timestamp default current_timestamp,
    deleted_at   timestamp default null,
    constraint answer_pk primary key (id),
    constraint answer_question_fk foreign key (question_id) references question (id)
);