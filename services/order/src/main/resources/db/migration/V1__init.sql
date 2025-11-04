create table if not exists orders (
  id bigserial primary key,
  customer_email varchar(255) not null,
  status varchar(32) not null,
  total numeric(19,2) not null,
  address text not null,
  payment_method varchar(32) not null,
  shipping_method varchar(32) not null,
  created_at timestamp without time zone not null
);

create table if not exists order_items (
  id bigserial primary key,
  sku varchar(255) not null,
  quantity int not null,
  price numeric(19,2) not null,
  order_id bigint not null references orders(id) on delete cascade
);

create index if not exists idx_orders_email on orders (customer_email);

