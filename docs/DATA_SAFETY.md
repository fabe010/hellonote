# HelloNote — Play Store Data Safety Form

**Section:** App content → Data safety  
**Purpose:** Exact answers to fill in Google Play Console Data Safety section

---

## Question 1: Does your app collect or share any of the required user data types?

**Answer: No** — the app does not collect or share user data.

*(Exception: if cloud AI fallback is used, text is sent to Google's Gemini API. This is third-party data transmission, not "collection" by HelloNote.)*

---

## Question 2: Is all of the user data collected by your app encrypted in transit?

**Answer: Yes** — all network communication uses HTTPS/TLS (Gemini API cloud fallback only).

---

## Question 3: Do you provide a way for users to request that their data is deleted?

**Answer: Yes** — users can delete all app data via Android Settings → Apps → HelloNote → Storage → Clear Data.

---

## Data Types — Complete Form Answers

Go through each category in Play Console. Select **"No"** for all unless noted:

### Personal info
- Name: **No**
- Email address: **No**
- User IDs: **No**
- Address: **No**
- Phone number: **No**
- Race and ethnicity: **No**
- Political or religious beliefs: **No**
- Sexual orientation: **No**
- Other personal info: **No**

### Financial info
- User payment info: **No**
- Purchase history: **No** *(Google Play handles billing, not the app)*
- Credit score: **No**
- Other financial info: **No**

### Health and fitness
- Health info: **No**
- Fitness info: **No**

### Messages
- Emails: **No**
- SMS or MMS: **No**
- Other in-app messages: **No**

### Photos and videos
- Photos: **No**
- Videos: **No**

### Audio files
- Voice or sound recordings: **No**
- Music files: **No**
- Other audio files: **No**

### Files and docs
- Files and docs: **No**

### Calendar
- Calendar events: **No**

### Contacts
- Contacts: **No**

### App activity
- App interactions: **No**
- In-app search history: **No**
- Installed apps: **No**
- Other user-generated content: **No**
- Other actions: **No**

### Web browsing
- Web browsing history: **No**

### App info and performance
- Crash logs: **No** *(if adding Firebase Crashlytics later, update this)*
- Diagnostics: **No**
- Other app performance data: **No**

### Device or other IDs
- Device or other IDs: **No**

---

## Data Sharing

**Does your app share any of the collected user data with third parties?**

Answer: **No** *(the app does not collect data to share)*

**Note for reviewers:** When cloud AI fallback activates, the user's copied text (truncated to 8,000 chars) is transmitted to Google's Gemini API over HTTPS. This is a user-initiated action (copying text while service is active). The app displays a visible "Using cloud AI" indicator. This is covered under Google's own Gemini API privacy policy, not HelloNote's data collection.

---

## Data Handling Practices

**Is all user data encrypted in transit?**
→ **Yes**

**Do you provide a way for users to request data deletion?**
→ **Yes** — via Android system (clear app data)

---

## Summary Statement for Play Console

When prompted to summarize data practices, enter:

```
HelloNote does not collect, store, or transmit personal data. 
Text summarization runs on-device using Gemini Nano. 
When cloud AI fallback is used (user-initiated), text is sent to 
Google's Gemini API over HTTPS and is not stored by HelloNote. 
All local app data (summaries, templates) is stored only on the 
user's device and deleted on app uninstall.
```
