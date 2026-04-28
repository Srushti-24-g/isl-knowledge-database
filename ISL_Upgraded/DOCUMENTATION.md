╔════════════════════════════════════════════════════════════════════════════╗
║         ISL KNOWLEDGE DATABASE - COMPLETE DOCUMENTATION                   ║
║         Indian Sign Language Learning Application                          ║
╚════════════════════════════════════════════════════════════════════════════╝

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
🚀 GETTING STARTED (THREE OPTIONS)
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

OPTION 1: Complete Setup & Launch (RECOMMENDED) ⭐
   Double-click → RUN.bat
   
   This will automatically:
   ✓ Check MySQL service
   ✓ Create database and tables
   ✓ Insert 100+ sample signs
   ✓ Compile the Java application
   ✓ Launch the application
   
   Time: ~30-45 seconds (first run)

OPTION 2: Database Setup Only
   Double-click → SETUP_ONLY.bat
   
   Use this if you only want to set up the database without launching
   the application. Useful for testing or automation.

OPTION 3: Manual Setup
   1. Open Command Prompt
   2. Run: mysql -u root -p"Honey#2466" < CREATE_DATABASE.sql
   3. Run: mysql -u root -p"Honey#2466" isl_project < INSERT_REAL_DATA.sql
   4. Compile and run manually (see build instructions below)

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
👤 LOGIN CREDENTIALS
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

After the app launches, use one of these accounts:

Account 1 (Administrator):
  Username: admin
  Password: admin123
  Role: Full access

Account 2 (Regular User):
  Username: user
  Password: user123
  Role: Browse and search only

Account 3 (Contributor):
  Username: contributor
  Password: contrib123
  Role: Can add and edit signs

OR: Click "Guest" to browse without authentication

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
📋 REQUIREMENTS
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

MUST HAVE:
  ✓ Java 21 or higher
  ✓ MySQL 8.0 Server (with running service)
  ✓ JavaFX SDK 21
  
AUTOMATICALLY PROVIDED:
  ✓ MySQL Connector JAR (in lib/ folder)
  ✓ Database schema and sample data (in SQL files)
  ✓ JavaFX configuration (in RUN.bat)

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
🏗️  PROJECT STRUCTURE
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

ISL_NoMaven/
│
├── 📜 EXECUTION SCRIPTS (Choose one)
│   ├── RUN.bat                  ⭐ Complete setup + launch (RECOMMENDED)
│   ├── SETUP_ONLY.bat           Database setup only (no app launch)
│   ├── CLEANUP.bat              Remove unnecessary files
│   └── START.bat                Old script (can be deleted)
│
├── 📚 DATABASE FILES
│   ├── CREATE_DATABASE.sql      Schema definition (10 categories, structure)
│   ├── INSERT_REAL_DATA.sql     100+ Indian Sign Language signs + sample users
│   ├── MISSING_DATABASE_QUERIES.sql  (OUTDATED - can be deleted)
│   └── QUERIES_README.txt       Documentation (can be deleted)
│
├── 📖 DOCUMENTATION
│   ├── README.md                Full documentation
│   ├── QUICK_START.txt          Quick reference guide
│   └── This file                Detailed guide
│
├── 📂 SOURCE CODE
│   └── src/
│       └── com/isl/
│           ├── MainApp.java             Entry point
│           ├── db/                      Database layer
│           │   ├── DBConnection.java    (Manages MySQL connection)
│           │   └── SignDAO.java         (Database operations)
│           ├── model/                   Data models
│           │   ├── Sign.java            (Sign data structure)
│           │   └── SearchResult.java    (Search result wrapper)
│           └── ui/                      User interface
│               ├── LoginScreen.java      Dark theme login
│               ├── DashboardScreen.java  Light theme dashboard
│               ├── AnalyticsScreen.java  Statistics and reports
│               └── ContributorScreen.java User contribution interface
│
├── 📦 LIBRARIES
│   └── lib/
│       └── mysql-connector.jar   MySQL JDBC driver
│
└── 🔨 AUTO-GENERATED
    └── out/                     Compiled Java classes (auto-created)

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
🎨 USER INTERFACE DESIGN
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

LOGIN SCREEN (LoginScreen.java):
  Theme: DARK 🌙
  Background: Navy blue gradient (#0F0F23 → #16213E)
  Text: White/Light gray (High contrast)
  Buttons: Blue and Green (Professional palette)
  Resolution: 1200×800 (optimized)
  Colors: No red or pink (user requirement met ✓)
  
DASHBOARD SCREEN (DashboardScreen.java):
  Theme: LIGHT ☀️
  Background: Light gray (#F6F8FA)
  Purpose: Search, browse, and view signs
  Features:
    • Search functionality with categories
    • Real-time results display
    • Media links (videos and images)
    • Sign descriptions and difficulty levels
    
ANALYTICS SCREEN (AnalyticsScreen.java):
  Theme: LIGHT
  Purpose: User statistics and usage analytics
  Features:
    • Search history
    • Popular signs
    • Learning progress tracking
    
CONTRIBUTOR SCREEN (ContributorScreen.java):
  Theme: LIGHT
  Purpose: Contribute new signs
  Features:
    • Add new signs
    • Edit existing signs
    • Manage media

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
📊 DATABASE STRUCTURE
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

DATABASE NAME: isl_project

TABLES:

1. Category (10 categories)
   ├── category_id (Primary Key)
   ├── category_name (e.g., "Greetings", "Numbers", "Food & Drink")
   ├── description
   └── created_at (Timestamp)

2. Sign (100+ signs)
   ├── sign_id (Primary Key)
   ├── sign_word (e.g., "Hello", "Thank You")
   ├── description (How to perform the sign)
   ├── category_id (Foreign Key)
   ├── difficulty_level (beginner/intermediate/advanced)
   ├── regional_variant (Optional variations)
   ├── usage_context (When/where to use)
   ├── validation_status
   ├── created_at
   └── updated_at

3. User (3 default users + more)
   ├── user_id (Primary Key)
   ├── username (unique)
   ├── email (unique)
   ├── password_hash (Simple for demo, use bcrypt in production)
   ├── role (admin/user/contributor)
   ├── registration_date
   ├── last_login
   ├── learning_progress
   └── is_active

4. Gesture_Media (Videos and Images)
   ├── media_id (Primary Key)
   ├── sign_id (Foreign Key)
   ├── media_type (video/image)
   └── media_path (URL to YouTube or Wikimedia)

5. Search_History (User searches)
   ├── search_id (Primary Key)
   ├── user_id (Foreign Key)
   ├── search_term
   └── timestamp

CATEGORIES INCLUDED (10):
  1. Greetings    - Hello, Thank You, Sorry, Goodbye, Welcome, Please, Yes
  2. Numbers      - 0-10 with hand sign descriptions
  3. Emotions     - Happy, Sad, Angry, Scared, Excited, Confused, Tired
  4. Daily Activities - Sleep, Wake Up, Eat, Drink, Work, Play, Study, Read
  5. Food & Drink - Rice, Bread, Milk, Water, Tea, Apple, Orange, Chicken
  6. Family       - Mother, Father, Brother, Sister, Son, Daughter, Husband
  7. Colors       - Red, Blue, Yellow, Green, Black, White, Pink, Purple
  8. Body Parts   - Head, Face, Eye, Ear, Nose, Mouth, Teeth, Hand
  9. Basic Verbs  - Walk, Run, Jump, Sit, Stand, Dance, Sing, Laugh
  10. Time        - Day, Night, Week, Month, Year, Morning, Evening

TOTAL: 100+ signs with descriptions, videos, and images

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
🛠️  TECHNICAL DETAILS
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

ARCHITECTURE: MVC (Model-View-Controller)
  
  Model Layer (com.isl.model):
    • Sign.java - Data structure for signs
    • SearchResult.java - Wrapper for search results
  
  View Layer (com.isl.ui):
    • LoginScreen.java - Login interface
    • DashboardScreen.java - Main interface
    • AnalyticsScreen.java - Analytics interface
    • ContributorScreen.java - Contribution interface
  
  Controller/Database Layer (com.isl.db):
    • DBConnection.java - Connection pooling and management
    • SignDAO.java - Data Access Object for signs
  
  Main Application (com.isl):
    • MainApp.java - JavaFX Application entry point

TECHNOLOGIES:
  • Java 21 - Programming language
  • JavaFX 21 - UI framework with scene graph
  • MySQL 8.0 - Database
  • JDBC - Database connectivity
  • UTF-8 Encoding - For international characters

DATABASE CONNECTION:
  URL: jdbc:mysql://localhost:3306/isl_project
  User: root
  Password: Honey#2466
  (Change in DBConnection.java if different)

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
🔧 MANUAL COMPILATION & EXECUTION
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

If you prefer to compile and run manually:

STEP 1: Create output directory
   mkdir out

STEP 2: Compile all Java files
   javac -encoding UTF-8 -d out ^
     -cp "lib\mysql-connector.jar;C:\javafx-sdk-21\javafx-sdk-21.0.1\lib\*" ^
     src\com\isl\MainApp.java ^
     src\com\isl\db\DBConnection.java ^
     src\com\isl\db\SignDAO.java ^
     src\com\isl\model\Sign.java ^
     src\com\isl\model\SearchResult.java ^
     src\com\isl\ui\LoginScreen.java ^
     src\com\isl\ui\DashboardScreen.java ^
     src\com\isl\ui\AnalyticsScreen.java ^
     src\com\isl\ui\ContributorScreen.java

STEP 3: Run the application
   java --module-path "C:\javafx-sdk-21\javafx-sdk-21.0.1\lib" ^
     --add-modules javafx.controls,javafx.fxml,javafx.graphics ^
     -cp "out;lib\mysql-connector.jar" ^
     com.isl.MainApp

Note: Adjust JavaFX path if installed in a different location

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
🐛 TROUBLESHOOTING
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

PROBLEM: "MySQL service not found"
SOLUTION: 
  1. Install MySQL 8.0 from https://dev.mysql.com/downloads/mysql/
  2. Enable MySQL service in Services (services.msc)
  3. Or run: sc start MySQL80

PROBLEM: "Database connection failed"
SOLUTION:
  1. Check MySQL is running: sc query MySQL80
  2. Verify password in DBConnection.java is correct
  3. Run SETUP_ONLY.bat to manually create database
  4. Check MySQL port 3306 is open

PROBLEM: "Found 0 result(s)" in dashboard
SOLUTION:
  1. Ensure INSERT_REAL_DATA.sql was executed
  2. Run SETUP_ONLY.bat again
  3. Verify data in MySQL: 
     mysql -u root -p"Honey#2466" -e "USE isl_project; SELECT COUNT(*) FROM Sign;"

PROBLEM: "JavaFX not found"
SOLUTION:
  1. Check JavaFX is installed
  2. Update JavaFX path in RUN.bat
  3. Default: C:\javafx-sdk-21\javafx-sdk-21.0.1\lib
  4. Adjust if installed elsewhere

PROBLEM: Compilation errors
SOLUTION:
  1. Ensure Java 21+ is installed: java -version
  2. Check all source files exist in src/
  3. Verify MySQL Connector JAR is in lib/
  4. Use SETUP_ONLY.bat to separate database setup from compilation

PROBLEM: Application closes immediately
SOLUTION:
  1. Check console output for errors
  2. Verify MySQL connection with: 
     mysql -u root -p"Honey#2466" -e "SELECT 1"
  3. Run from command prompt to see error messages

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
🧹 CLEANUP (OPTIONAL)
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

To remove unnecessary/outdated files:

Double-click → CLEANUP.bat

This will safely delete:
  ✗ MISSING_DATABASE_QUERIES.sql (outdated - replaced by INSERT_REAL_DATA.sql)
  ✗ QUERIES_README.txt (documentation - read it first if needed)
  ✗ START.bat (old script - replaced by RUN.bat and SETUP_ONLY.bat)
  ✗ out/ folder (compiled files - auto-regenerated on next compile)

Essential files to keep:
  ✓ RUN.bat
  ✓ SETUP_ONLY.bat
  ✓ CLEANUP.bat
  ✓ CREATE_DATABASE.sql
  ✓ INSERT_REAL_DATA.sql
  ✓ README.md
  ✓ QUICK_START.txt
  ✓ src/ (source code)
  ✓ lib/ (libraries)
  ✓ .vscode/ (VS Code settings)

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
📝 NOTES
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

1. MYSQL PATH: If MySQL is installed in a non-standard location, update the
   path in RUN.bat and SETUP_ONLY.bat:
   "C:\Program Files\MySQL\MySQL Server 8.0\bin\mysql"

2. PASSWORD: The default MySQL password is "Honey#2466"
   Change it in:
   - RUN.bat
   - SETUP_ONLY.bat
   - DBConnection.java (lines 10-11)

3. JAVAFX PATH: If JavaFX is installed elsewhere, update:
   C:\javafx-sdk-21\javafx-sdk-21.0.1\lib
   in RUN.bat and manual compilation commands

4. DATABASE: The application uses "isl_project" database
   Change it in DBConnection.java if needed

5. FIRST RUN: First execution takes ~45 seconds due to:
   - MySQL service check
   - Database creation
   - Sample data insertion
   - Java compilation
   - Application startup

6. SUBSEQUENT RUNS: Faster (~10 seconds) if database already set up

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
✨ FEATURES IMPLEMENTED
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

✓ Dark theme login screen (user requirement: no red/pink colors)
✓ Light theme dashboard (user requirement: light interaction pages)
✓ Professional UI with blue and green color scheme
✓ Optimized resolution (1200×800) with proper sizing
✓ MySQL database with 100+ Indian Sign Language signs
✓ Search functionality with categories
✓ Media links (videos and images)
✓ User authentication with multiple roles
✓ Guest mode (no login required)
✓ Automatic database setup
✓ One-click execution (RUN.bat)
✓ Sample data pre-populated
✓ High-contrast text (accessibility)
✓ Comprehensive documentation

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

For quick start: Double-click RUN.bat
For detailed guide: See QUICK_START.txt
For questions: Check this README.md

Enjoy exploring Indian Sign Language! 🎓

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
