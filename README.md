# ನಮ್ಮ ಪ್ಲಾಟ್‌ಫಾರ್ಮ್ — Namma Platform
### MindMatrix VTU Internship Program — Project 11
**Android App Development using GenAI — Namma-Platform (Infrastructure)**

---

## 📱 App Overview

**Namma Platform** is a Kannada-first local railway assistant for small stations in Karnataka. It shows:
- 🚉 **Station Selection** — Search and select your local station
- 🚂 **Platform Number** — Large, clear platform badge for each train
- 🚃 **Coach Layout** — Horizontal scrollable coach strip (Engine → General → S1 → S2)
- 🔊 **Kannada Audio** — TTS announcement in Kannada via "Help Me" button

---

## 🛠 Setup Instructions

### Requirements
- Android Studio Hedgehog (2023.1.1) or later
- Android SDK 34
- Minimum device: Android 7.0 (API 24)
- JDK 8 or higher

### Steps to Open in Android Studio
1. Extract this ZIP file
2. Open **Android Studio**
3. Click **File → Open**
4. Navigate to the extracted `NammaPlatform` folder and click **OK**
5. Wait for Gradle sync to complete (first time may take a few minutes)
6. Connect an Android device or start an emulator
7. Click ▶️ **Run**

### Gradle Sync Note
On first run, Gradle will download:
- `com.google.code.gson:gson:2.10.1`
- `com.google.android.material:material:1.11.0`
- AndroidX libraries

Ensure you have internet connection during first sync.

---

## 📁 Project Structure

```
NammaPlatform/
├── app/
│   ├── src/main/
│   │   ├── AndroidManifest.xml
│   │   ├── assets/
│   │   │   └── stations.json          ← All station/train data
│   │   ├── java/com/nammaplatform/app/
│   │   │   ├── ui/
│   │   │   │   ├── SplashActivity.java
│   │   │   │   ├── MainActivity.java       ← Station search/list
│   │   │   │   ├── StationDetailActivity.java  ← Train list
│   │   │   │   └── TrainDetailActivity.java    ← Full train detail + TTS
│   │   │   ├── model/
│   │   │   │   ├── Station.java
│   │   │   │   ├── Train.java
│   │   │   │   ├── Coach.java
│   │   │   │   └── StationData.java
│   │   │   ├── data/
│   │   │   │   └── DataManager.java    ← Loads JSON, search logic
│   │   │   ├── adapters/
│   │   │   │   ├── StationAdapter.java
│   │   │   │   └── TrainAdapter.java   ← Coach strip builder
│   │   │   └── utils/
│   │   │       └── TTSHelper.java      ← Kannada TTS
│   │   └── res/
│   │       ├── layout/                 ← All XML layouts
│   │       ├── drawable/               ← Coach color drawables
│   │       └── values/                 ← colors, strings, themes
│   └── build.gradle
└── build.gradle
```

---

## ➕ How to Add More Stations/Trains

Edit `app/src/main/assets/stations.json`:

```json
{
  "id": "NEW",
  "nameKannada": "ನಿಮ್ಮ ನಿಲ್ದಾಣ",
  "nameEnglish": "Your Station",
  "code": "NEW",
  "trains": [
    {
      "id": "12345",
      "number": "12345",
      "nameKannada": "ರೈಲು ಹೆಸರು",
      "nameEnglish": "Train Name",
      "destinationKannada": "ಗಮ್ಯ",
      "destinationEnglish": "Destination",
      "arrivalTime": "10:30",
      "platformNumber": 1,
      "standNearKannada": "GEN ಕೋಚ್ ಹತ್ತಿರ ನಿಲ್ಲಿ",
      "standNearEnglish": "Stand near GEN coach",
      "announcementKannada": "ಗಮನ ಕೊಡಿ, ರೈಲು ಸಂಖ್ಯೆ 12345...",
      "coaches": [
        {"type": "ENGINE", "label": "ENG", "isHighlighted": false},
        {"type": "GENERAL", "label": "GEN", "isHighlighted": true},
        {"type": "SLEEPER", "label": "S1", "isHighlighted": false}
      ]
    }
  ]
}
```

**Coach types:** `ENGINE`, `GENERAL`, `LADIES`, `SLEEPER`, `AC`, `PANTRY`  
Set `isHighlighted: true` on the coach passengers should stand near.

---

## 🎨 Design

- **Theme:** Blue (#0A1F5C) + Yellow (#FFD700) — high contrast railway theme
- **Language:** Kannada-first, English subtitle on every label
- **TTS:** Uses Android TextToSpeech with Kannada (`kn_IN`) locale
- **Coach Colors:**
  - 🔴 Engine | 🟡 General | 🩷 Ladies | 🔵 Sleeper | 🟢 AC

---

## 📋 Success Criteria Checklist

| Criteria | Status |
|---|---|
| Coach Layout visually clear + matches train name | ✅ |
| Kannada Audio loud and clear (TTS) | ✅ |
| UI high-contrast Blue/Yellow | ✅ |
| Platform number prominently displayed | ✅ |
| Coach data stored in local JSON | ✅ |
| Search station by name/code | ✅ |

---

*Built for MindMatrix VTU Internship Program — Project 11*
