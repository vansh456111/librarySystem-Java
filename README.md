# Library Management System

A Java-based Library Management System with MySQL database integration.

## Project Structure

```
librarySystem-Java/
├── lib/
│   └── mysql-connector-j-9.5.0.jar
├── src/
│   ├── Main.java
│   ├── TestConnection.java
│   ├── constants/
│   │   └── DBConstants.java
│   ├── dao/
│   │   ├── BookDAO.java
│   │   ├── IssuedBookDAO.java
│   │   └── StudentDAO.java
│   ├── database/
│   │   ├── DBConnection.java
│   │   └── RunSQLFile.java
│   ├── models/
│   │   ├── Book.java
│   │   ├── IssuedBook.java
│   │   └── Student.java
│   ├── services/
│   │   ├── BookService.java
│   │   ├── IssuedBookService.java
│   │   └── StudentService.java
│   └── utils/
│       └── DateUtil.java
└── setup.sql
```

## Setup Instructions

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- MySQL Server
- MySQL Connector/J 9.5.0

### Database Setup
1. Start your MySQL server
2. Run the `setup.sql` file to create the database and tables:
   ```bash
   mysql -u root -p < setup.sql
   ```

### Configuration
1. Update database credentials in `src/constants/DBConstants.java`
2. Ensure the MySQL connector JAR is in the `lib/` directory

### Compilation
```bash
javac -cp "lib/*" -d bin src/**/*.java
```

### Running
```bash
java -cp "bin:lib/*" Main
```

## Features
- Add, view, and manage books
- Add, view, and manage students
- Issue books to students
- Return books and calculate fines
- View issued books and student borrow history

## Original Source
This project is based on: https://github.com/zorviv/LibrarySystem-Java

## To Complete This Repository

To get all remaining source files, you can:

1. **Clone the complete project:**
   ```bash
   git clone https://github.com/zorviv/LibrarySystem-Java.git
   cd LibrarySystem-Java
   # Then copy all files to this repository
   ```

2. **Or download the ZIP:**
   - Visit: https://github.com/zorviv/LibrarySystem-Java
   - Click "Code" → "Download ZIP"
   - Extract and copy all files to this repository

3. **Required files to add:**
   - All files in `src/constants/`, `src/dao/`, `src/database/`
   - All files in `src/models/`, `src/services/`, `src/utils/`
   - MySQL connector JAR in `lib/` directory
   - `src/TestConnection.java` for database connectivity testing

## License
Please refer to the original repository for license information.
