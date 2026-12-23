# Calculate elapsed return time

`POST /api/returns/late-fee` compares local clock readings and can charge for a return that is not late.
Compare the instants represented by `dueAt` and `returnedAt`, including differing offsets and daylight-saving transitions.
The first 15 minutes are free. After that, charge one hour for each started hour.
A return exactly 15 minutes late is free. A return 15 minutes and one second late incurs one hour.
Early returns incur no charge. Keep the response field `chargeableHours` and avoid a schema change.
