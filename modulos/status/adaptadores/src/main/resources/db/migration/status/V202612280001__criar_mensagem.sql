create schema status;

create table status.mensagem (
    id    integer      primary key,
    texto varchar(200) not null
);

insert into status.mensagem (id, texto)
values (1, 'Tudo no ar! Esta mensagem veio do PostgreSQL.');
