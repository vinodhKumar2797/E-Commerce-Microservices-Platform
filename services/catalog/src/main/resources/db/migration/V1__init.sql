create table if not exists categories (
  id bigserial primary key,
  name varchar(255) not null
);

create table if not exists products (
  id bigserial primary key,
  sku varchar(255) not null unique,
  name varchar(255) not null,
  type varchar(32) not null,
  price numeric(19,2) not null,
  download_url varchar(1024),
  weight_kg double precision,
  category_id bigint references categories(id)
);

create table if not exists inventory (
  id bigserial primary key,
  sku varchar(255) not null unique,
  available int not null
);

create index if not exists idx_products_name on products (name);

