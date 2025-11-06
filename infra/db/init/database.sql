CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

CREATE TABLE customers (
  id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
  fullname VARCHAR(120) NOT NULL,
  gender VARCHAR(10) NOT NULL,
  age INT NOT NULL,
  identification VARCHAR(30) UNIQUE NOT NULL,
  address VARCHAR(200),
  telephone VARCHAR(30)
);

CREATE TABLE customer_sessions (
  customer_session_id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
  customer_id UUID NOT NULL UNIQUE REFERENCES customers(id) ON DELETE CASCADE,
  password VARCHAR(120) NOT NULL,
  status BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE accounts (
  account_number VARCHAR(30) PRIMARY KEY,
  type VARCHAR(20) NOT NULL,
  initial_balance NUMERIC(18,2) NOT NULL,
  status BOOLEAN NOT NULL DEFAULT TRUE,
  customer_id UUID NOT NULL REFERENCES customers(id)
);

CREATE TABLE transactions (
  id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
  date TIMESTAMP NOT NULL DEFAULT NOW(),
  operation VARCHAR(20) NOT NULL,
  amount NUMERIC(18,2) NOT NULL,
  balance NUMERIC(18,2) NOT NULL,
  account_number VARCHAR(30) NOT NULL REFERENCES accounts(account_number)
);
