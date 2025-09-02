CREATE TABLE dbConstant
(
    id         BIGINT AUTO_INCREMENT NOT NULL,
    created_at datetime     NOT NULL,
    updated_at datetime     NOT NULL,
    name       VARCHAR(255) NOT NULL,
    value      VARCHAR(255) NULL,
    CONSTRAINT pk_dbConstant PRIMARY KEY (id)
);

ALTER TABLE dbconstant
    ADD CONSTRAINT uc_dbConstant_name UNIQUE (name);