# My Merchant Payment Gateway

Spring Boot service scaffold for the acquiring side of a merchant payment platform.

## Scope

This service is intentionally modeled as a `payment gateway / orchestrator` for merchant acquiring:

- merchant onboarding and KYC
- provider abstraction for multiple payment methods and processors
- Redis-backed routing/cache layer
- Kafka payment events
- PostgreSQL-backed merchant and transaction data

It does **not** model issuer-side CMS/issuer processor flows where Visa or Mastercard send ISO 8583 messages directly to an issuer processor.

## Core APIs

- `POST /api/v1/merchants`
- `PUT /api/v1/merchants/{merchantId}/kyc`
- `GET /api/v1/providers`
- `POST /api/v1/payments/authorize`
- `POST /api/v1/payments/{paymentId}/capture`
- `POST /api/v1/payments/{paymentId}/refund`
- `POST /api/v1/payments/{paymentId}/reverse`

## Internal Design

- `merchant`: onboarding, KYC, merchant lifecycle
- `payment`: authorization, capture, refund, reversal, event publishing
- `provider`: abstraction layer so multiple acquirers/wallets/BNPL connectors can be plugged in
- `routing`: provider resolution with cache semantics suitable for Redis-backed rules
- `shared`: API error handling

## Next Production Steps

- replace `MockAcquirerProvider` with real provider connectors
- persist routing rules in Redis with merchant/payment-method-specific priorities
- add outbox/idempotency for payment event publishing
- add reconciliation, settlement, chargeback, and failed-settlement flows as separate modules
- add fraud/risk checks before provider authorization
