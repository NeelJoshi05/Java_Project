create database ordering_system;

use ordering_system;

create table users (
    username varchar(50) primary key,
    password varchar(100),
    name varchar(100),
    role varchar(20)
);

create table products (
    product_id int auto_increment primary key,
    product_name varchar(100),
    price double,
    quantity int,
    seller_username varchar(50),
    foreign key (seller_username) references users(username)
);

create table orders (
    order_id int auto_increment primary key,
    product_id int,
    product_name varchar(100),
    consumer_username varchar(50),
    seller_username varchar(50),
    quantity int,
    total double,
    status varchar(30),
    foreign key (product_id) references products(product_id),
    foreign key (consumer_username) references users(username),
    foreign key (seller_username) references users(username)
);