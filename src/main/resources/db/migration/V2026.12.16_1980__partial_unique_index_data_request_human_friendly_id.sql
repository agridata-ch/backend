ALTER TABLE data_request
    DROP CONSTRAINT uc_data_request_human_friendly;

CREATE UNIQUE INDEX uc_data_request_human_friendly
    ON data_request (human_friendly_id)
    WHERE archived = false;
