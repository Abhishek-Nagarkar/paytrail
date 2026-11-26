# PayTrail

**A context-aware expense journal for trips.** Every payment keeps its story: who you paid, where, when, and why. Splitting with friends is built in.

## Why

On a trip to Goa, our GPay history showed only the receiver's account name, such as "RAJESH K", and nothing about what the payment was for. A week later nobody could tell which payment was the beach shack, which was fuel, and which was the scooter rental. That made it very hard to track spending or split it fairly.

PayTrail fixes this by logging the payment *before* you pay, while the context is still right in front of you.

## How it works

1. **Tap Pay in PayTrail.** The app captures the current time and location.
2. **Scan the shop's UPI QR.** The form auto-fills the payee, the place (via a places lookup) and a tag such as food or fuel.
3. **Enter the amount.** Optionally attach a receipt photo and split it with trip members.
4. **Pay with UPI.** PayTrail opens any UPI app through a UPI deep link.
5. **Confirm on return.** The app asks "Paid?" and the entry is confirmed.

**Cash payments** use the same form. Choose "Paid in cash" to skip the QR and save the entry as confirmed, or "Save for later" to capture time and location now and fill in details afterwards.

## Key ideas

- **Payee memory.** UPI names like "RAJESH K" are remembered as real names ("Rajesh's Beach Shack"). Memory is shared within a trip, and a member's own override applies only to them. It is keyed by UPI ID, or by place for cash.
- **Drafts.** A UPI payment is saved as a draft before the UPI app opens. Unconfirmed drafts are kept (and can be deleted) but never count toward totals. Drafts are labelled "Payment unconfirmed" (UPI) or "Details pending" (cash).
- **Ownership.** Only the person who logged a transaction can edit it.
- **Never blocked by location.** Location and camera permissions are asked at onboarding. If location is off, the app shows a banner with retry and falls back to payee memory, recent places and manual entry.
- **Trips.** Trip groups, per-member balances with debt simplification, and a trip summary at the end.

## MVP scope

**In:** trips and members, QR and cash payment logging, UPI deep links, drafts and confirmation, payee memory, splits, balances with debt simplification, trip summary.

**Not yet:** maps, receipt OCR, bank statement import, budgets, notifications.

## Tech stack

- Java, Spring Boot (web app)
- Spring Security with JWT authentication
- PostgreSQL

## Status

Early planning. This repository holds the project idea for now; code comes next.
