-- The IDE generator wrote this key before its fix.
CREATE SEQUENCE record_ids START WITH 1 INCREMENT BY 1;

CREATE TABLE warranty_policy
(
    id               BIGINT         NOT NULL,
    version          BIGINT         NOT NULL,
    policy_code      VARCHAR(30)    NOT NULL,
    ceiling_amount   DECIMAL(14, 2) NOT NULL,
    ceiling_currency VARCHAR(3)     NOT NULL,
    CONSTRAINT pk_warranty_policy PRIMARY KEY (id)
);

CREATE TABLE warranty_tier
(
    policy_id        BIGINT        NOT NULL,
    max_days         INT           NOT NULL,
    coverage_percent DECIMAL(5, 2) NOT NULL,
    tier_position    INT
);

ALTER TABLE warranty_tier
    ADD CONSTRAINT pk_warranty_tier PRIMARY KEY (tier_position, policy_id);

ALTER TABLE warranty_policy
    ADD CONSTRAINT uk_warranty_code UNIQUE (policy_code);

ALTER TABLE warranty_tier
    ADD CONSTRAINT fk_warranty_tier_on_warranty_policy FOREIGN KEY (policy_id) REFERENCES warranty_policy (id);
