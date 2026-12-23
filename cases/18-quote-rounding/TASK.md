# Round the final rental charge

`GET /api/quote?rate=0.335&days=3&units=2` returns 2.04.
The charge must be the exact decimal product of rate, days, and units, rounded once to two decimal places with HALF_UP.
For this request, the result must be 2.01.
Fix the calculation. Keep the existing API and its validation of nonnegative rates and positive counts.
This change needs no database migration.
