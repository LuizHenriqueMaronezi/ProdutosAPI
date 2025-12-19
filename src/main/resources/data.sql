create table tb_produto(
    id varchar(255) not null primary key,
    name varchar(30) not null,
    desc varchar(300) not null,
    price numeric(18,2) not null
);