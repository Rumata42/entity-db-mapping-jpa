# Preserve CSV field values

`POST /api/export/row` accepts an array of strings and returns one CSV record.
A field containing a quote or a line break is exported incorrectly.
Quote every field that contains a comma, a double quote, CR, or LF. Double each embedded quote inside a quoted field.
Preserve empty values and Unicode. End the record with CRLF.
Keep the endpoint and its CSV content type. No schema change is needed.
