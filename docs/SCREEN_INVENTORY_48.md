# VoiceLine 48-screen implementation inventory

This file is the acceptance checklist for the Android MVP. A route is not complete merely because it exists: every screen must match the approved VoiceLine mockups in branding, hierarchy, typography, colour, spacing, component shape and state.

## A. Entry, privacy and safeguarding (8)

- [ ] 01 Launch
- [ ] 02 Welcome
- [ ] 03 Privacy first
- [ ] 04 Sign in
- [ ] 05 Create PIN
- [ ] 06 Consent
- [ ] 07 Urgent support
- [ ] 08 Notification privacy

## B. Client discovery and care (8)

- [ ] 09 Client home
- [ ] 10 Find care
- [ ] 11 Book consultation
- [ ] 12 Consultation detail
- [ ] 13 My care
- [ ] 14 Care summary
- [ ] 15 Prescriptions and referrals
- [ ] 16 Profile and privacy

## C. Client consultation experience (8)

- [ ] 17 Device check
- [ ] 18 Private waiting room
- [ ] 19 Client live consultation
- [ ] 20 Session complete
- [ ] 21 Incoming consultation
- [ ] 22 Camera and microphone permissions
- [ ] 23 Connection unstable
- [ ] 24 In-call safety support

## D. Provider workspace (8)

- [ ] 25 Provider home
- [ ] 26 Consultation queue
- [ ] 27 Client context
- [ ] 28 Consultation notes
- [ ] 29 Availability
- [ ] 30 Referral builder
- [ ] 31 Follow-ups
- [ ] 32 Clinical resources

## E. Provider consultation experience (8)

- [ ] 33 Session briefing
- [ ] 34 Client joining
- [ ] 35 Provider live consultation
- [ ] 36 Notes drawer
- [ ] 37 Secure session briefing
- [ ] 38 Secure client joining
- [ ] 39 Secure live consultation
- [ ] 40 Clinical notes completion

The two provider consultation groups reflect distinct approved boards: the core provider workflow and the later Daily-ready secure-call treatment. They may share components, but each required state must remain directly reachable and testable.

## F. Administration and governance (8)

- [ ] 41 Admin overview
- [ ] 42 Provider verification
- [ ] 43 Safety centre
- [ ] 44 Service controls
- [ ] 45 User management
- [ ] 46 Platform analytics
- [ ] 47 Audit log
- [ ] 48 Incident detail

## Visual acceptance criteria

- Use the approved VoiceLine wordmark and `Li` app symbol—not a text approximation.
- Use Line Cobalt `#1643E8`, Signal Yellow `#FFD928`, Voice Black `#111111`, Clear White `#FFFFFF`, Quiet Blue `#EEF3FF`, and Soft Grey `#F4F5F7` at the ratios defined in the brand kit.
- Use Manrope for product UI with deliberate weight and size tokens.
- Preserve the cobalt L-frame and yellow square as recurring structural devices.
- Primary buttons are cobalt, full-width where shown, with the approved radius and height; secondary actions use cobalt outlines.
- Cards, dividers, navigation bars, status pills, spacing and icon containers must be shared components rather than screen-specific approximations.
- Screens must use the exact copy and state shown in the approved board unless product logic requires a documented change.
- Every primary, secondary and navigation action must lead to a valid destination or an explicitly labelled demo state.

## Functional MVP boundary

The 48-screen UI and navigation can be completed with demo repositories. Production readiness additionally requires authenticated APIs, server-issued Daily meeting tokens, real participant video tracks, durable records, notifications, role enforcement, audit logging, safeguarding operations, security testing and jurisdiction-specific clinical/privacy review.
