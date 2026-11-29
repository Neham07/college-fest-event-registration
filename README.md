# CollegeFest

A Java Swing application for managing college-fest student event registrations. It connects to MySQL and provides a searchable registration table with add, update, and delete operations.

## Requirements

- Windows
- JDK 8 or later, with `java` and `javac` available on `PATH`
- MySQL Server
- The MySQL Connector/J driver at `lib\mysql-connector-j-9.7.0.jar`

## Database setup

1. Start MySQL.
2. Run `db\schema_mysql.sql` to create the `CollegeFestDB` database and its `Students`, `Events`, and `Registrations` tables.
3. Run `db\seed_data.sql` to add sample events.
4. Configure the MySQL username and password used by the application in `DBConnection.java`. The connection currently targets `localhost:3306/CollegeFestDB` and uses the `root` username.

## Compile and run

From the project folder, double-click `compile_and_run.bat`, or run it from Command Prompt. It compiles `DBConnection.java` into the generated `build` folder using the Connector/J JAR and starts the Swing application.

The application expects the database to be available when it starts. To rebuild manually from the project folder:

```bat
if not exist build mkdir build
javac -encoding UTF-8 -cp "lib\mysql-connector-j-9.7.0.jar" -d build DBConnection.java
java -cp "build;lib\mysql-connector-j-9.7.0.jar" DBConnection
```

## Project layout

```text
CollegeFest/
├── DBConnection.java
├── compile_and_run.bat
├── README.md
├── assets/                 # Place screenshots here (for example, screenshot.png)
├── db/
│   ├── schema_mysql.sql
│   └── seed_data.sql
└── lib/
    └── mysql-connector-j-9.7.0.jar
```
