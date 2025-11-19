insert into users (id, join_date, name, password, ssn) values (90001, now(), 'user1', 'wd1111', '700101-1111111');
insert into users (id, join_date, name, password, ssn) values (90002, now(), 'user2', 'wd2222', '700101-2222222');
insert into users (id, join_date, name, password, ssn) values (90003, now(), 'user3', 'wd3333', '700101-3333333');


insert into post (description, user_id) values ('first post', 90001);
insert into post (description, user_id) values ('second post', 90001);