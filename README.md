# Student Management System

A console-based Student Management System built in Java that allows users to manage student records with CRUD (Create, Read, Update, Delete) operations. The application stores student information including ID, name, and grades for Mathematics and English, with data persistence through CSV file storage.

## 📋 Features

- **Add Student**: Register new students with ID, name, and subject grades
- **View Students**: Display all registered students with their complete information
- **Update Student**: Modify existing student records (name and grades)
- **Delete Student**: Remove student records by ID
- **Data Persistence**: Automatic save/load functionality using CSV file storage
- **User-Friendly Interface**: Simple console-based menu system

## 🛠️ Technologies Used

- **Language**: Java SE 25 LTS
- **Data Storage**: CSV (Comma-Separated Values)
- **I/O Operations**: BufferedReader, FileWriter, PrintWriter

## 📁 Project Structure

```
Intership/
│
├── Student.java           # Student class with properties and CSV conversion
├── StudentManager.java    # Main application with CRUD operations
├── students.csv          # Data storage file (auto-generated)
└── README.md             # Project documentation
```

## 📝 Class Overview

### Student.java
Represents a student entity with the following attributes:
- `id` (int): Unique student identifier
- `name` (String): Student's full name
- `maths` (double): Mathematics grade
- `english` (double): English grade

**Methods**:
- `toCSV()`: Converts student object to CSV format string

### StudentManager.java
Main application class that handles:
- Menu-driven user interface
- CRUD operations for student records
- File I/O operations for data persistence

## 🚀 Getting Started

### Prerequisites

- Java Development Kit (JDK) 8 or higher
- Command line interface (CMD, Terminal, PowerShell, etc.)

### Installation

1. **Clone or download the project files** to your local directory

2. **Navigate to the project directory**:
   ```bash
   cd c:\Users\LENOVO\Desktop\Intership
   ```

### Compilation

Compile the Java files using the following command:

```bash
javac Student.java StudentManager.java
```

### Running the Application

Execute the compiled program:

```bash
java StudentManager
```

## 💡 Usage Guide

Upon running the application, you'll see a menu with the following options:

```
===== MENU =====
1 Add
2 View
3 Update
4 Delete
5 Exit
Choice:
```

### 1. Add Student
- Select option **1**
- Enter student ID (integer)
- Enter student name (string)
- Enter Mathematics grade (double)
- Enter English grade (double)
- Data is automatically saved to `students.csv`

**Example**:
```
Choice: 1
ID: 101
Name: John Doe
Maths: 85.5
English: 90.0
```

### 2. View Students
- Select option **2**
- Displays all students in the format: `ID | Name | Maths | English`

**Example Output**:
```
101 | John Doe | 85.5 | 90.0
102 | Jane Smith | 92.0 | 88.5
```

### 3. Update Student
- Select option **3**
- Enter the student ID you want to update
- Enter new name
- Enter new Mathematics grade
- Enter new English grade
- Changes are automatically saved

**Example**:
```
Choice: 3
Enter ID: 101
New Name: John Michael Doe
New Maths: 87.0
New English: 91.5
```

### 4. Delete Student
- Select option **4**
- Enter the student ID to delete
- Student is removed and changes are saved

**Example**:
```
Choice: 4
Enter ID: 102
```

### 5. Exit
- Select option **5**
- Saves all data and exits the application

## 📊 Data Format

Student data is stored in `students.csv` with the following format:

```csv
id,name,maths,english,
101,John Doe,85.5,90.0,
102,Jane Smith,92.0,88.5,
```

**Note**: The CSV file is automatically created on first save and loaded on application startup.

## 🔍 Error Handling

- **File Not Found**: If `students.csv` doesn't exist on first run, displays "No previous data" and creates a new file on first save
- **Student Not Found**: When updating a non-existent ID, displays "Not found"
- **Save Errors**: If file writing fails, displays "Save error"

## 🎯 Future Enhancements

Potential improvements for the system:
- [ ] Add search functionality by name
- [ ] Include more subjects5
- [ ] Add input validation
- [ ] Implement sorting options
- [ ] Add export to other formats (JSON, XML)
- [ ] Create a graphical user interface (GUI)
- [ ] Add student attendance tracking
- [ ] Implement user authentication

## 🤝 Contributing

Contributions are welcome! To contribute:
1. Fork the project
2. Create your feature branch
3. Commit your changes
4. Push to the branch
5. Open a Pull Request

## 📄 License

This project is open source and available for educational purposes.

## 👨‍💻 Author

Developed as part of an internship project.

## 📞 Support

For issues, questions, or suggestions, please create an issue in the project repository.

---

**Last Updated**: February 2026
