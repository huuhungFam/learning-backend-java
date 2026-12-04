# Fictional design brief — S09 and S11

This is supplied exercise data. It is not a claim about the learner's project, measured traffic or a production requirement.

## Current app

A single Spring Boot API stores Suppliers, Products and Orders in PostgreSQL. Two sample users own separate orders; STAFF supports both. The API receives bearer access tokens. Keycloak is a planned identity provider until S10 is actually completed. The app has no implemented URL import or upload feature unless the learner adds one in an agreed lab.

## S09 feature scenarios

- Threat model: focus on reading and changing an order note. Assets: order data, account identity and stock/amount integrity. Consider an untrusted client, API process and database as separate trust boundaries. Select two abuse cases and explain the controls; the brief does not supply a completed threat model.
- SSRF design only: a proposed import endpoint accepts one HTTPS URL and reads at most 1 MiB within 3 seconds. Only a named partner host is needed; arbitrary internet/private-network fetches are not required. Decide redirect, DNS resolution and egress controls. Do not call any internal/cloud-metadata endpoint to complete this design task.
- Upload design only: allow a single PDF up to 2 MiB for the authenticated owner's order. Storage is private; client filenames do not choose paths. Decide content verification, download authorization/headers, quotas and malware-scan handling. No public upload endpoint is required.
- Incident tabletop: a **fake** credential appears in a public training commit. The app also needs to restore a sample DB backup. State what evidence you need before asserting access or data loss; use no real credential.

## S11 cloud design

Plan for 50 simultaneous demo users, 5 GiB database data and one region. These are fictional sizing inputs, not a benchmark. Assume an API, private database, identity provider and an optional private file store if the upload design is included. Separate already implemented components from planned ones.

Use HTTPS for public API access. Keep database ingress restricted to the app's needs. The practice recovery targets are RPO 24 hours and RTO 4 hours; explain what backup/restore steps could meet them and what a real test would measure. These are exercise targets, not promises.

AWS is the reference provider for this course. Draw a single-provider design; do not add Kubernetes or multi-cloud. A cost estimate needs current regional prices at study time. **Actual spend limit, account and cleanup scope are not yet agreed**, so design work is allowed but no real resources should be created from this brief alone.
