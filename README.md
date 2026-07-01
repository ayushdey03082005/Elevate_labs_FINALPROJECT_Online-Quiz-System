# Online Quiz System (Java Swing + MySQL)

A complete, working desktop quiz app: register/login, pick a quiz, answer
randomized questions against a countdown timer, and see your score with the
correct answers. Every attempt is saved to MySQL.

## What's included

```
QuizApp/
├── sql/schema.sql                 → run this first to create the database
├── src/com/quizapp/
│   ├── Main.java                  → entry point
│   ├── db/DBConnection.java       → MySQL connection settings (EDIT THIS)
│   ├── util/PasswordUtil.java     → SHA-256 password hashing
│   ├── model/                     → User, Quiz, Question, Result
│   ├── dao/                       → UserDAO, QuizDAO, QuestionDAO, ResultDAO
│   └── ui/                        → LoginFrame, RegisterFrame, DashboardFrame,
│                                     QuizFrame (timer + quiz), ResultFrame
└── lib/                           → put the MySQL JDBC driver jar here
```

## Step 1 — Install prerequisites

1. **JDK 17+** — check with `java -version`. If missing, install from
   [adoptium.net](https://adoptium.net) or `sudo apt install default-jdk`.
2. **MySQL Server** — install and make sure it's running
   (`sudo apt install mysql-server`, or MySQL Installer on Windows).
3. **MySQL Connector/J** (the JDBC driver) — download the `.jar` from
   https://dev.mysql.com/downloads/connector/j/ (choose "Platform Independent")
   and place it inside `QuizApp/lib/`.
4. Optional but recommended: an IDE like **IntelliJ IDEA Community** or
   **Eclipse** — makes running/debugging much easier than the command line.

## Step 2 — Create the database

```bash
mysql -u root -p < sql/schema.sql
```

This creates the `quiz_system` database with `users`, `quizzes`, `questions`,
`quiz_results`, and `quiz_answers` tables, plus two sample quizzes (Java
Basics, General Knowledge) with 5 questions each so you can test immediately.

## Step 3 — Configure the DB connection

Open `src/com/quizapp/db/DBConnection.java` and set your own credentials:

```java
private static final String URL =
        "jdbc:mysql://localhost:3306/quiz_system?useSSL=false&serverTimezone=UTC";
private static final String USER = "root";
private static final String PASSWORD = "your_mysql_password";
```

## Step 4 — Compile and run

**Option A — Command line**

```bash
cd QuizApp
javac -d out -cp "lib/mysql-connector-j-9.x.x.jar" $(find src -name "*.java")
java -cp "out:lib/mysql-connector-j-9.x.x.jar" com.quizapp.Main
```
(On Windows use `;` instead of `:` in the classpath.)

**Option B — IntelliJ IDEA / Eclipse**

1. Open `QuizApp` as a project.
2. Add the connector jar: *File → Project Structure → Libraries → +* (IntelliJ)
   or right-click project → *Build Path → Add External Archives* (Eclipse).
3. Right-click `Main.java` → **Run**.

**Option C — VS Code**

This project already includes `.vscode/settings.json` and `.vscode/launch.json`
pre-configured for you. See "Running in VS Code" below.

## Step 5 — Use the app

1. **Register** a new account (username, password, full name, email).
2. **Login**.
3. On the dashboard, pick a quiz from the dropdown and click **Start Quiz**.
4. Answer questions using the radio buttons; use **Previous/Next** to move
   around. The countdown timer in the top-right auto-submits when it hits 0.
5. Click **Submit Quiz** — you'll see your score, correct/total count, time
   taken, and each question with your answer vs. the correct answer.
6. Back on the dashboard, click **View My Results** to see your full history
   (this is your "quiz report", pulled straight from `quiz_results`).

## Running in VS Code

1. Install the **Extension Pack for Java** (Microsoft) from the Extensions
   marketplace.
2. Open the `QuizApp` folder in VS Code (File → Open Folder).
3. Download the MySQL Connector/J jar and place it in `lib/`:
   https://repo1.maven.org/maven2/com/mysql/mysql-connector-j/9.7.0/mysql-connector-j-9.7.0.jar
   (`.vscode/settings.json` already tells the Java extension to pick up any
   jar placed in `lib/`, so no manual classpath configuration is needed.)
4. Wait for the "Java: Building workspace..." notification to finish.
5. Make sure MySQL is running and you've loaded `sql/schema.sql`, and that
   `DBConnection.java` has your real username/password.
6. Open `src/com/quizapp/Main.java` and click the **Run** ▷ link above
   `public static void main`, or press `F5` to use the included
   **"Run QuizApp (Main)"** launch configuration.

## How each requirement maps to the code

| Requirement                          | Where it lives |
|---------------------------------------|----------------|
| DB schema (users, quizzes, questions) | `sql/schema.sql` |
| Login system                          | `LoginFrame`, `RegisterFrame`, `UserDAO` (passwords hashed with SHA-256) |
| Load & randomize questions per user   | `QuestionDAO.getQuestionsByQuiz()` — `Collections.shuffle()` reshuffles on every attempt |
| Quiz timer                            | `QuizFrame` — `javax.swing.Timer` ticking every second, auto-submits at 0 |
| Scoring logic                         | `QuizFrame.finishQuiz()` — compares selected vs. correct option per question |
| Store results in DB                   | `ResultDAO.saveResult()` — writes to `quiz_results` and `quiz_answers` |
| Display results with correct answers  | `ResultFrame` |

## Adding your own quizzes/questions

Insert more rows into `quizzes` and `questions` via MySQL Workbench, phpMyAdmin,
or plain SQL — no code changes needed, the app reads them dynamically:

```sql
INSERT INTO quizzes (title, description, duration_minutes)
VALUES ('Python Basics', 'Fundamentals of Python', 5);

INSERT INTO questions (quiz_id, question_text, option_a, option_b, option_c, option_d, correct_option, marks)
VALUES (3, 'What year was Python first released?', '1989', '1991', '1995', '2000', 'B', 1);
```

## Ideas for extending it (good for a report/viva)

- Add an **admin panel** to create/edit quizzes and questions from the UI
  instead of raw SQL.
- Add **question categories/difficulty levels**.
- Export the results table to PDF/CSV for the "quiz report" deliverable.
- Add **negative marking** (subtract marks for wrong answers) by adjusting
  the scoring loop in `QuizFrame.finishQuiz()`.
- Switch `JRadioButton` layout to `JList`/`CardLayout` for a nicer one-page-
  per-question navigation experience.

## Taking screenshots for your deliverable

![register](image.png)
![login](image-1.png)
![result](image-2.png)
![Dashboard](image-3.png)
![Question panel](image-4.png)
