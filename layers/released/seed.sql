INSERT INTO tenant(id, version, code) VALUES (1, 0, 'MERIDIAN'), (2, 0, 'PARTNER');
INSERT INTO country(code, name) VALUES ('DE', 'Germany'), ('FR', 'France');
INSERT INTO depot(id, version, tenant_id, depot_code, name, location_street, location_postal_code, location_country, location_latitude, location_longitude, return_street, return_postal_code, return_country, return_latitude, return_longitude) VALUES
(10, 0, 1, 'BER-01', 'Berlin central', 'Werkstrasse 12', '10115', 'DE', 52.532100, 13.384900, 'Tor 3', '10115', 'DE', 52.532200, 13.385100),
(11, 0, 1, 'PAR-01', 'Paris depot', 'Rue du Port', '75001', 'FR', 48.856600, 2.352200, null, null, null, null, null),
(12, 0, 2, 'BER-01', 'Partner Berlin', null, null, 'DE', null, null, null, null, null, null, null);
INSERT INTO customer(id, version, tenant_id, external_ref, display_name, contact_email) VALUES
(20, 0, 1, 'C-20', 'Bau und Sohn', 'buyer@example.test'), (21, 0, 2, 'C-21', 'Partner customer', null);
UPDATE customer SET preferred_locale = 'de-DE' WHERE id = 20;
UPDATE customer SET preferred_locale = 'en-GB' WHERE id = 21;
INSERT INTO asset(id, version, tenant_id, external_ref, serial_number, display_name, condition_code, purchase_amount, purchase_currency) VALUES
(30, 0, 1, 'A-30', 'DRILL-0030', 'Rotary drill', 'G', 1234.56, 'EUR'),
(31, 0, 1, 'A-31', 'VAN-0031', 'Delivery van', 'S', 19000.00, 'EUR');
INSERT INTO machine(asset_id, service_interval_days) VALUES (30, 90);
INSERT INTO vehicle(asset_id, seat_count, vin) VALUES (31, 3, 'WVWZZZ1JZXW000031');
INSERT INTO asset_inspection(asset_id, inspection_number, passed) VALUES (30, 1, true), (31, 1, false);
INSERT INTO daily_rate(id, version, label, amount, currency, included_hours) VALUES (40, 0, 'Standard day', 25.00, 'EUR', 8);
INSERT INTO weekly_rate(id, version, label, amount, currency, weekend_included) VALUES (41, 0, 'Full week', 150.00, 'EUR', true);
INSERT INTO hire_order(id, version, tenant_id, external_ref, customer_id, depot_id, placed_at, state) VALUES
(50, 0, 1, 'H-50', 20, 10, TIMESTAMP WITH TIME ZONE '2026-11-01 10:00:00+00', 'CONFIRMED');
INSERT INTO hire_line(order_id, line_number, asset_id, quantity, amount, currency) VALUES (50, 1, 30, 2, 25.00, 'EUR'), (50, 2, 31, 1, 60.00, 'EUR');
INSERT INTO hire_order_tags(order_id, tag) VALUES (50, 'priority'), (50, 'site-delivery');
INSERT INTO order_document(order_id) VALUES (50);
INSERT INTO payment(id, version, order_id, amount, currency, payment_kind, card_last_four, bank_reference) VALUES
(60, 0, 50, 100.00, 'EUR', 'CARD', '4242', null), (61, 0, 50, 10.00, 'EUR', 'TRANSFER', null, 'BANK-61');
INSERT INTO warranty_policy(id, version, policy_code, ceiling_amount, ceiling_currency) VALUES (70, 0, 'STANDARD', 5000.00, 'EUR');
INSERT INTO warranty_tier(policy_id, tier_position, max_days, coverage_percent) VALUES (70, 0, 30, 100.00), (70, 1, 365, 80.00);
ALTER SEQUENCE record_ids RESTART WITH 1000;
