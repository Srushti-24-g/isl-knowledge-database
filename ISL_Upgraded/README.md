# ISL Knowledge Database — No Maven Version

## Folder Structure

```
ISL_NoMaven/
├── setup.ps1          ← Run ONCE — downloads MySQL connector JAR
├── compile.ps1        ← Run to compile all Java files
├── run.ps1            ← Run to launch the app
├── lib/
│   └── mysql-connector.jar   ← auto downloaded by setup.ps1
├── out/               ← compiled .class files go here (auto created)
└── src/com/isl/
    ├── MainApp.java
    ├── db/
    │   ├── DBConnection.java
    │   └── SignDAO.java
    ├── model/
    │   ├── Sign.java
    │   └── SearchResult.java
    └── ui/
        ├── LoginScreen.java
        ├── DashboardScreen.java
        ├── AnalyticsScreen.java
        └── ContributorScreen.java
```

---

## How to Run (3 steps only)

### Step 1 — Open PowerShell in this folder
Right-click inside the ISL_NoMaven folder → "Open in Terminal"

### Step 2 — Run setup (downloads connector, only once)
```powershell
.\setup.ps1
```

### Step 3 — Open DBConnection.java and change password
```java
private static final String PASSWORD = "your_password"; // ← your MySQL password
```

### Step 4 — Compile
```powershell
.\compile.ps1
```

### Step 5 — Run
```powershell
.\run.ps1
```

---

## Requirements
- Java 17+
- JavaFX SDK 21 extracted to: C:\javafx-sdk-21
- MySQL running with isl_project database
