create table if not exists vendedores(
    id serial,
    n0me varchar(50) not null,
    constraint pk_vendedor primary key(id)
 )