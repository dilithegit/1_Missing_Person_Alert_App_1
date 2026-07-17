# ReUnite

Native Android Studio project for real-time missing-person reporting, police verification, live alerts, and community comments/tips.

This version uses Supabase Auth and Supabase Postgres tables through the Supabase REST API.

## Supabase Tables

`app_users`
- id
- full_name
- phone
- email
- user_type
- created_at

`missing_reports`
- id
- missing_name
- age
- gender
- last_seen_location
- last_seen_date
- description
- clothes_worn
- reporter_id
- reporter_phone
- status
- created_at

`community_tips`
- id
- report_id
- location
- description
- submitted_by
- created_at

## Status Values

- `pending_verification`
- `verified`
- `rejected`
- `found`

## Important Setup

Replace `app/google-services.json` with the real file downloaded from Firebase Console for package:

`com.example.missingpersonalert`

## Android Studio Steps

1. Open Android Studio.
2. Click **File > Open**.
3. Select this folder: `MissingPersonAlertApp`.
4. Wait for Gradle sync to finish.
5. In Supabase, create a project.
6. Open **SQL Editor** and run `supabase-schema.sql`.
7. Open **Authentication > Providers** and enable email/password.
8. For demo, turn off email confirmation.
9. In Android Studio, click **Sync Now**.
10. Run the app on an emulator or phone.
11. On the app setup screen, paste your Supabase Project URL and anon public key from **Project Settings > API**.

## Demo Flow

1. Sign up as a `Community` user.
2. Submit a missing-person report.
3. Open **My Reports** and show status `pending_verification`.
4. Sign out.
5. Sign up as `Police`.
6. Open **Police Verification**.
7. Approve the report.
8. Open **Live Map & Alerts** and show the report is now public.
9. Open details and add a community comment/tip.
10. In Supabase Table Editor, open `community_tips` and show the saved tip.
