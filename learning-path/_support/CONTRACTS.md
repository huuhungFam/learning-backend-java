# Baseline exercise contracts

These are assignment requirements, not answers written by the learner. Use them when a lesson refers to the Supplier/order contract. Explicit learner variants take precedence only after their differences and checks are recorded. Implementation/file/DB permission is separate: see [PROJECT](PROJECT.md).

## Supplier — introduced in S04, persisted in S05

Use `/api/suppliers`. Before S07 it is an isolated local learning API; S07 adds the caller policy below. A response is a plain DTO, not the JPA entity or a required copy of the reference app's JSON wrapper.

| Field | Rule |
| --- | --- |
| id | Server-generated positive ID; never editable |
| code | Trim, uppercase with Locale.ROOT, then require 1–30 ASCII letters/digits/underscore/hyphen; stored normalized and unique |
| name | Trim; 1–80 characters; no case folding; use ASCII sample names for length-boundary exercises |
| contact | Optional text; trim; blank becomes null; maximum 120 characters |
| active | Server default true on create; changed only by the active operation |
| version | Added in S05-L11: server-managed @Version; included in reads and used as the expected version on PUT |

| Operation | Contract |
| --- | --- |
| POST `/api/suppliers` | Body: code/name/contact. Return 201, created DTO and Location `/api/suppliers/{id}` |
| GET `/{id}` | Return 200 DTO, including inactive rows; missing ID returns 404 |
| PUT `/{id}` | Replace code/name/contact; code/name required, omitted contact becomes null. Return 200 updated DTO. Inactive row returns 409. ID/active/audit fields cannot be changed by the body |
| PATCH `/{id}/active` | Body contains boolean active. Return 204; repeating the same value is allowed and does not create another row |
| GET collection | Default active=true, keyword empty, page=0, size=20; page >= 0 and 1 <= size <= 50. Invalid values return 400 |

Collection response: `content`, `totalElements`, `page`, `size`. Search matches normalized code or name, ignoring case, with **literal substring** keyword semantics: `%`, `_` and quotes are data. SQL LIKE implementations must escape wildcard characters. Sort accepts only `name` or `code`, ascending, with `id` ascending as a tie-breaker; default is name. An empty/out-of-range page returns 200 with empty content and the actual matching total. The active filter can be true/false; absence means true.

Input failures return 400; duplicate normalized code 409; missing resource 404. Error DTO: `code`, `message`, `fieldErrors` (empty map when not field-related), `requestId`. Use a generic message for unexpected 500 errors. State changes never trust client ID/active/audit fields; either reject those fields consistently or ignore them consistently, recording that one binding choice in S04-L02. Do not grade that deliberate choice as a hidden requirement.

**Sample list for S04/S05:** `(id, code, name, active)` = `(1,A,Alpha,true)`, `(2,B,Alpha,true)`, `(3,C,Beta,false)`, `(4,D,Delta,true)`. Default matching IDs are 1,2,4. With size 2, page 0 contains 1,2; page 1 contains 4; page 2 is empty; totalElements is 3 throughout. Give each contact a null default. These are practice-app sample rows, separate from the SQL fixture's products.

S05-L11's main variant adds a required expected body `version` to PUT: a stale version gives 409 without changing data. Compare it inside the write transaction; keep ORM version protection for a race after comparison. Never overwrite the entity's managed version with the request value. If-Match/412 is an optional separately recorded HTTP variant.

## Related entities and orders — S05/S06

Category has generated ID and required name. Product has generated ID, unique code, required name, positive decimal price, nonnegative integer stock and a required Category foreign key. Add these tables to the separate practice app with migrations; do not map its entities onto the SQL fixture schema. Order owns its OrderItems; a Product/Category can be shared and must not be cascade-deleted with an order.

`POST /api/orders` accepts 1–10 items, each with productId and quantity 1–100. Reject repeated product IDs with 400 for this baseline. Missing product returns 404; insufficient stock returns 409. Read current prices on the server, save the price on each OrderItem and deduct stock in the same transaction. Use BigDecimal/NUMERIC with two fractional digits; reject an invalid negative/zero price. Order total is the sum of saved unit prices times quantities. Client price/total values cannot control the stored amount.

New orders start in `NEW`. `PAID` and `CANCELLED` are the other allowed states. Introduce a Java enum stored by name, not ordinal; the client cannot choose the initial status. In S06 tests use a fixed internal sample owner; S07 replaces that assumption with the authenticated local account. It is not a public userId selector.

`POST /api/orders/{id}/cancel`: NEW → CANCELLED and restore stock once; repeating cancellation returns 200 with CANCELLED and no second stock restoration. PAID → cancellation is rejected with 409; missing order returns 404. All state/stock changes are atomic. Two concurrent cancellations may both return the idempotent result but restore stock only once.

Concurrency fixture: one product, stock=1, two separate purchase transactions each request quantity=1. Exactly one succeeds and creates an order; the other receives the defined stock conflict; stock ends at 0. A row-lock strategy is the main lab; conditional updates are a later equivalent variant. Lock multiple product rows in ascending ID order. Do not put a two-worker barrier after one worker has already acquired the row lock.

## Caller policy — S07 onward

Configure an API bearer-token entry point: missing/invalid authentication → 401; authenticated caller without required permission/ownership → 403. Resolve a resource only after its endpoint-level permission check; an otherwise allowed caller requesting a nonexistent ID gets 404. A different enumeration policy requires an explicit variant.

Supplier and Warehouse reads require USER or STAFF authority; their writes/active changes require STAFF. Order read/note/cancel operations allow the owner or STAFF. User A must never read/write user B's order. Staff authority does not make an unvalidated token valid. Denied writes leave data unchanged. The server derives owner identity from trusted authentication. Unlisted API operations are denied by default; health/readiness exposure is decided explicitly in S08.

In S10, map the trusted Keycloak realm roles to ROLE_USER/ROLE_STAFF rather than assuming automatic conversion. S10-L07 adds one explicit machine permission: API client role catalog-reader → CATALOG_READ. That authority permits Supplier reads only; it grants neither human account ownership nor Supplier writes/order access. Keep this mapping separate from ordinary OAuth SCOPE_ authorities.

Order-note gate: `PUT /api/orders/{id}/note`, required text trimmed to 1–200 characters; owner/STAFF may update it; success returns 200 with ID/note. Use order IDs 10/11 owned by account 1 and ID 12 owned by account 2 in an independent app/test fixture. The SQL fixture's customer IDs are not automatically security-account IDs; create that mapping explicitly for the app test.

## Fresh gate tasks

- S01 Basket: add positive integer quantities, reject zero/negative without changing state; empty total=0; additions 2 and 3 give total=5. Inject a LabelPolicy with normal/detailed text implementations; display changes must not change quantities.
- S03 Supplier DDL: implement the Supplier field constraints above on a disposable schema; migration sequence adds nullable contact to an existing code/name/active table. A plain SQL script and verification are enough here; Flyway integration comes in S05.
- S05 Warehouse: use Supplier code/name/active/version rules and endpoints under `/api/warehouses`; omit contact. Require an independent implementation/variant, fresh-context reload and page/count checks.
- S08 address module: generated ID, server-derived ownerId, label (trimmed 1–30), line1 (trimmed 1–120), active default true. Implement POST `/api/me/addresses` (201/Location), GET `/api/addresses/{id}` (200) and PATCH `/api/addresses/{id}/active` (204); owner/STAFF can read/change active. List own addresses at GET `/api/me/addresses` using the Supplier page bounds, active=true default, ID ascending order and no required keyword/sort feature. Allow repeated labels for this baseline. Missing ID is 404 for an allowed caller; cross-user denial is 403; invalid lengths/body are 400. Check the migration on a disposable database. No public deploy is required.

For any gate whose solution was already supplied, a reviewer records a fresh equivalent variant before assessment. Do not silently add fields, endpoints or grade criteria after submission.
