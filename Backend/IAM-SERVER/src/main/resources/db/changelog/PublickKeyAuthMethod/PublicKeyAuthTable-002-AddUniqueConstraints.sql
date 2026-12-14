ALTER TABLE ClientPublickey_Authentication
ADD CONSTRAINT uq_client_public_key_key_id
UNIQUE (key_id);
