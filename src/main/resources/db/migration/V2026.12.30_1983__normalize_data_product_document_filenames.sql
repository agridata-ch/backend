-- Same rule as DataProductDocumentService.normalizeFileName: remove control characters, path separators
-- and double quotes, then append .pdf unless already present.
UPDATE data_product_document
SET original_filename = COALESCE(
        NULLIF(
                btrim(left(
                        regexp_replace(
                                btrim(regexp_replace(original_filename, '[\u0001-\u001F\u007F-\u009F/\\"]', '', 'g')),
                                '\.pdf$', '', 'i'),
                        1020)),
                ''),
        'document') || '.pdf';
