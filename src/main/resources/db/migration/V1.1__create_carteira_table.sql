create table if not exists carteira (
    id serial,
    nome varchar(50) not null,
    vendedor_id integer not null,
    constraint pk_carteira primary key(id),
    constraint fk_vendedor foreign key(vendedor_id) references vendedor(id)
 )