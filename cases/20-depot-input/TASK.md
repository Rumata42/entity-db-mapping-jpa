# Accept pasted depot codes

`GET /api/depots/lookup?code=%20ber-01%20` returns 404, although BER-01 exists.
Remove surrounding whitespace and compare codes without letter case, independent of the process locale.
Return the canonical stored code and the existing depot name.
Keep the tenant restriction and return 404 for an unknown code.
Do not change stored codes, mappings, or the schema.
