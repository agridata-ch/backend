-- Until now, CONSENT_REQUEST_REOPENED was logged for every change to OPENED.
-- From now on, CONSENT_REQUEST_REOPENED only stands for reopening a withdrawn consent request,
-- while reverting the data producer's decision within 30 seconds is logged as CONSENT_REQUEST_DECISION_REVERTED.
--
-- This migration fixes the action_code of the existing audit log entries in PROD, after confirming these were the
-- only ones related to reverting the data producer's decision within 30 seconds.
UPDATE audit_log
SET action_code = 'CONSENT_REQUEST_DECISION_REVERTED'
WHERE action_code = 'CONSENT_REQUEST_REOPENED'
  AND id IN ('533fa279-c8eb-4c14-82c9-b63c47b5876c',
             'cb030933-8a7a-4f4b-8235-320babb096ff',
             '4c5a91f6-d9d2-4d1b-b8ea-1c39fe37339c',
             'cfea082d-9a4f-468a-8709-a49835c1d063');
