# EcoDrop

An Android app that helps people recycle: where each item goes, when each bin is collected,
and how to book a bulky-waste pickup.

Bachelor's project, January 2024. Written by hand in Java with the Android SDK, without
AI coding tools. It is an **interactive prototype**: every screen and flow works, while the
data (products, collection days, users) is sample data kept in the app, with no server
behind it.

## What it does

| Screen | What you can do |
|---|---|
| **Sign up / Log in** | Create an account (required fields, adult age check, password of at least 8 characters with upper and lower case letters), log in, or continue as a guest |
| **Where does it go?** (*Dove si butta*) | Type an item ("pacco di pasta", "spugna", "bottiglia di sugo"…) and find out which bin it belongs to; unknown items link to the official guide of the local waste service |
| **Scanner** | Scan a product to see its material, whether it can be recycled and how to dispose of it (the scan is simulated with sample products) |
| **Collection calendar** | A monthly calendar with each day's collection (organic, general, glass, paper, plastic), colour-coded; tap a day for details |
| **Bulky waste** | Book a pickup: name, address, town, phone, pickup address, category (appliances, TVs, PC accessories…) and description, with validation of every field |
| **Reports** | Send a report to the waste service |
| **Personal area** | See your profile and change your password (old password check, new one different from the old one, same rules as sign-up) |

The interface is in Italian.

## How it is built

- **11 activities**, one per screen, with the user passed between them through `Intent`
  extras (`Utente` is `Serializable`).
- Users live in memory in the `Application` class (`MyApplication`) for as long as the app
  runs; an `admin` / `admin` account is added at start-up.
- The calendar is a `RecyclerView` with a custom adapter (`CalendarAdapter`,
  `CalendarViewHolder`) built on `java.time.YearMonth`.
- Date of birth through a `DialogFragment` with a `DatePicker`.
- Layouts with `ConstraintLayout` and Material Components.

## Run it

1. Open the folder in **Android Studio**.
2. Let Gradle sync, then run the `app` configuration on an emulator or a device with
   **Android 13 (API 33)** or later.
3. Log in with `admin` / `admin`, sign up a new user, or continue as a guest.
