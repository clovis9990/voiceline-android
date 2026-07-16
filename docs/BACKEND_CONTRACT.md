# VoiceLine backend contract

The Android project deliberately contains no provider secrets. The production backend must authenticate every request, enforce role access, and return only the minimum data needed by a screen.

## Recommended MVP endpoints

| Method | Endpoint | Role | Purpose |
| --- | --- | --- | --- |
| POST | `/v1/auth/session` | all | Exchange the identity-provider token for a VoiceLine session. |
| GET | `/v1/providers` | client | List verified, available providers. |
| POST | `/v1/appointments` | client | Book a consultation. |
| GET | `/v1/appointments` | all | Return appointments visible to the current user. |
| POST | `/v1/appointments/{id}/call-access` | client/provider | Return an expiring Daily room URL and participant meeting token. |
| POST | `/v1/appointments/{id}/complete` | provider | Complete a consultation and save the care summary. |
| GET | `/v1/care-plans` | client | Return the client's care plans. |
| POST | `/v1/safety/escalations` | client/provider | Create a safety escalation. |
| PATCH | `/v1/admin/providers/{id}/verification` | admin | Approve, decline, or request more information. |
| PATCH | `/v1/admin/services/{id}` | admin | Change service availability. |

## Call access response

```json
{
  "roomUrl": "https://your-domain.daily.co/private-room-id",
  "meetingToken": "short-lived-participant-token",
  "expiresAt": "2026-07-16T11:00:00Z",
  "participant": {
    "displayName": "River23",
    "role": "client"
  }
}
```

Rules:

- Create private rooms and short-lived meeting tokens on the server.
- Bind every token to the appointment, participant and role.
- Never put the Daily API key, Firebase admin credentials or signing keys in the APK.
- Do not enable recording by default. If recording is introduced, add explicit consent and jurisdiction-specific review first.
- Store clinical notes separately from analytics and crash reporting.
- Do not send consultation text, diagnoses or sexual-health details to general-purpose analytics.

## Android integration seam

`VideoCallEngine` is the app-facing interface. `DemoVideoCallEngine` lets all call screens run locally. Implement `DailyVideoCallEngine` using Daily's native Android SDK, inject it in place of the demo engine, and obtain `roomUrl` plus `meetingToken` from `/call-access` immediately before joining.
