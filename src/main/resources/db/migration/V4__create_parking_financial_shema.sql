-- =========================================================
-- V4: Parking financial (quotations, subscriptions,subscription_plates,payments,payment_transactions)
-- Target DB: SQL Server
-- =========================================================

CREATE TABLE quotations(
     id                   BIGINT IDENTITY(1,1) NOT NULL,

     CONSTRAINT pk_reservations PRIMARY KEY (id),
);


CREATE TABLE subscriptions(
     id                   BIGINT IDENTITY(1,1) NOT NULL,

     CONSTRAINT pk_subscriptions PRIMARY KEY (id),
);


CREATE TABLE subscription_plates(
     id                   BIGINT IDENTITY(1,1) NOT NULL,

     CONSTRAINT pk_subscription_plates PRIMARY KEY (id),
);


CREATE TABLE payments(
     id                   BIGINT IDENTITY(1,1) NOT NULL,
     CONSTRAINT pk_payments PRIMARY KEY (id),
);


CREATE TABLE payment_transactions(
     id                   BIGINT IDENTITY(1,1) NOT NULL,
     CONSTRAINT pk_transactions PRIMARY KEY (id),
);