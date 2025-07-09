-- database tenmo
START TRANSACTION;


DROP TABLE IF EXISTS account_te, transfer, tenmo_user CASCADE;


CREATE TABLE tenmo_user (
	user_id INT GENERATED ALWAYS AS IDENTITY,
	username VARCHAR(50) NOT NULL UNIQUE,
	password_hash VARCHAR(200) NOT NULL,
	role VARCHAR(50) NOT NULL,
	CONSTRAINT pk_user PRIMARY KEY (user_id)
);

CREATE TABLE account_te (
	user_id INT GENERATED ALWAYS AS IDENTITY,
	account_id SERIAL NOT NULL,
	balance DECIMAL(20,2) NOT NULL,
	account_type_id SERIAL NOT NULL,
	CONSTRAINT pk_account_te PRIMARY KEY (account_id),
	CONSTRAINT fk_account_user FOREIGN KEY (user_id) REFERENCES tenmo_user (user_id)
);

CREATE TABLE transfer (
	account_to_id SERIAL NOT NULL,
	account_from_id SERIAL NOT NULL,
	transfer_amount DECIMAL NOT NULL,
	"date" DATE,
	transfer_id SERIAL NOT NULL,
	status VARCHAR(9),
	CONSTRAINT pk_transfer PRIMARY KEY (transfer_id),
	CONSTRAINT fk_transfer_transfer_to FOREIGN KEY (account_to_id) REFERENCES account_te (account_id),
	CONSTRAINT fk_transfer_transfer_from FOREIGN KEY (account_from_id) REFERENCES account_te (account_id)
);


INSERT INTO
	tenmo_user (username, password_hash, role)

VALUES
	('user','$2a$10$tmxuYYg1f5T0eXsTPlq/V.DJUKmRHyFbJ.o.liI1T35TFbjs2xiem','ROLE_USER'),
	('admin','$2a$10$tmxuYYg1f5T0eXsTPlq/V.DJUKmRHyFbJ.o.liI1T35TFbjs2xiem','ROLE_ADMIN');


COMMIT;