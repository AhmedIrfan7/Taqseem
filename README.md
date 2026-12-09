# Taqseem · تقسیم

**Every family reached once.**

Taqseem is an offline-first Android app for relief distribution drives. During floods and other emergencies the network is often down exactly where aid is handed out, and lines turn chaotic: some families get aid twice while others get nothing. Taqseem lets volunteers register families and hand out aid with no signal at all, then syncs everything to a central server on its own as soon as a connection comes back, where duplicate registrations are caught and the coordinator sees the whole drive live.

![Taqseem screens](docs/screens.png)

<sub>Volunteer home, coordinator dashboard, families list, family registration, aid handover and the Urdu interface, from the Figma design the app was built from.</sub>

## Features

- **Two roles.** A coordinator creates a drive (area, dates, aid items with stock and amount per family) and shares a 6-character code. Volunteers join the drive with that code.
- **Register families offline.** Head of family, CNIC, phone, family size, needs, urgency and a photo. The CNIC is checked against families already on the phone, and every family gets a token.
- **Tokens that never clash.** Each volunteer owns a block of 100 tokens (the coordinator gets 001 to 100, the next volunteer 101 to 200, and so on), so two phones working offline can never hand out the same token. A new block is requested automatically when fewer than 10 are left.
- **Hand out aid with proof.** Find the family by token on a keypad or by CNIC, choose the items, and take a photo of the handover. If the family already received an item, the app warns and asks for a reason.
- **Automatic sync.** Everything is saved in SQLite on the phone first. A background loop runs every 10 seconds and after every save: it uploads pending families and handovers, then downloads the rest of the drive. Photos can be held back until the phone is on Wi-Fi to save mobile data.
- **Duplicate detection.** The server flags the same CNIC registered twice in a drive and alerts the coordinator, who can merge the two records or mark them as different families.
- **Live dashboard.** Families served, stock handed out against stock available, urgent cases and possible duplicates. A volunteers screen shows who is active and who still has records waiting to upload.
- **Push notifications.** Firebase Cloud Messaging alerts the coordinator about urgent families and duplicates, and delivers announcements to volunteers.
- **Announcements.** The coordinator can message every volunteer, or only those whose phones still have records waiting to upload.
- **Search and filters.** By name, CNIC, token or area, and by status: waiting, partly served or served.
- **English and Urdu.** The whole interface is translated, Urdu is right-to-left, and the language switches instantly.
- **Accounts.** Sign up and log in with email, and reset a forgotten password through an emailed link.

## How it works

```mermaid
flowchart LR
    subgraph Phone["Android app"]
        UI["Screens"] --> DB[("SQLite")]
        DB --> Sync["Sync loop<br/>every 10 s"]
    end
    Sync -- "upload families, handovers, photos" --> API["PHP API"]
    API -- "download the drive" --> Sync
    API --> MySQL[("MySQL")]
    API --> Images["images/"]
    API -- "urgent, duplicate, announcement" --> FCM["Firebase Cloud Messaging"]
    FCM --> Phone
```

Every record gets an ID made on the phone (`userId-timestamp`) and a `synced` flag. Uploads are idempotent by that ID, so a request that is retried after a dropped connection never creates a second copy.

## Tech stack

| Part | Built with |
| --- | --- |
| Android app | Kotlin, XML layouts, `SQLiteOpenHelper`, Volley, Picasso, Firebase Cloud Messaging |
| Server | PHP and MySQL on XAMPP |
| Push | FCM HTTP v1, signed with a service account |
| Email | Gmail SMTP for password reset links |

The app targets API 37 and runs on Android 7.0 (API 24) and newer.

## Project structure

```
app/src/main/java/com/fast/taqseem/   activities, adapters, SQLite helper, sync and push code
app/src/main/res/layout/              XML layouts for every screen and list row
app/src/main/res/values-ur/           Urdu strings
backend/                              PHP endpoints and taqseem.sql
```

## Run it yourself

### 1. Server

1. Install [XAMPP](https://www.apachefriends.org/) and start Apache and MySQL.
2. Copy the `backend` folder into `htdocs` and rename it to `taqseem`.
3. Inside it, create an `images` folder that the web server can write to.
4. In phpMyAdmin, create a database named `taqseem` and import `backend/taqseem.sql`.
5. `conn.php` connects as `root` with an empty password, which is the XAMPP default. Change it if your setup is different.

### 2. Push notifications (optional)

1. Create a Firebase project and add an Android app with the package name `com.fast.taqseem`.
2. Replace `app/google-services.json` with the one from your project.
3. Download a service account key from the Firebase console and save it as `htdocs/taqseem/service_account.json`. Keep it out of Git; the `.htaccess` file blocks it from being downloaded.

### 3. Password reset email (optional)

Create `htdocs/taqseem/mail.php` with your Gmail address and an [app password](https://support.google.com/accounts/answer/185833):

```php
<?php
$mail_user = "you@gmail.com";
$mail_pass = "your app password";
```

Never commit this file.

### 4. App

1. Open the project in Android Studio.
2. In `app/src/main/res/values/strings.xml`, set `server_ip` to your computer's IP address on the local network.
3. Connect the phone to the same Wi-Fi network as the computer, then build and run.

## API

All endpoints live under `http://<server_ip>/taqseem/`.

| Endpoint | What it does |
| --- | --- |
| `signup.php`, `login.php` | Create an account and log in |
| `forgot_password.php`, `reset.php` | Email a reset link and set a new password |
| `create_drive.php`, `join_drive.php` | Create a drive, or join one with its code |
| `get_drive.php`, `my_drives.php` | Drive details and the drives a user belongs to |
| `new_block.php` | Give a volunteer the next block of 100 tokens |
| `upload_family.php`, `get_families.php` | Sync registered families and their photos |
| `upload_handover.php`, `get_handovers.php` | Sync aid handovers and photo proof |
| `get_duplicates.php`, `resolve_duplicate.php` | List possible duplicates, then merge or dismiss them |
| `get_members.php` | Volunteers in a drive with their sync status |
| `send_announcement.php`, `get_notifications.php` | Announcements and in-app notifications |
| `save_token.php` | Store a phone's FCM token for push notifications |

## Team

Built by a team of three for CS-4039 Software for Mobile Devices at FAST NUCES Islamabad, Fall 2026.

- **Ahmed Irfan** ([@AhmedIrfan7](https://github.com/AhmedIrfan7)): project setup, accounts, drives, the sync engine, aid handover, dashboard, duplicate detection and password reset.
- **Muhammad Bilal** ([@BigB-904](https://github.com/BigB-904)): families: registration, list, search, filters, family details and editing.
- **Shahzad Ahmed** ([@shahzadmahar41](https://github.com/shahzadmahar41)): volunteers, announcements, notifications, push notifications, settings and the Urdu translation.
