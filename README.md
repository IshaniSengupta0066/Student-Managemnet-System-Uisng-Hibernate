# Hibernate Student Management System

A console-based Java application demonstrating CRUD (Create, Read, Update, Delete) operations using Hibernate ORM framework.

## Features

✅ **Insert** - Add new student records with name and age  
✅ **Fetch** - Retrieve student details by ID  
✅ **Update** - Modify existing student information  
✅ **Delete** - Remove student records by ID  
✅ Interactive console menu interface

## Technologies Used

- **Java** - Core programming language
- **Hibernate ORM** - Object-relational mapping framework
- **JPA Annotations** - Jakarta Persistence API for entity mapping
- **MySQL** - Database (configurable)
- **DAO Pattern** - Data Access Object design pattern

## Project Structure

```
src/main/java/com/naehas/
├── Main.java          # Console interface with menu-driven operations
├── Student.java       # Entity class with JPA annotations
├── StudentDAO.java    # Data access layer with CRUD methods
└── HibernateUtil.java # SessionFactory configuration utility
```

## Key Concepts Demonstrated

- Entity mapping with `@Entity`, `@Table`, `@Id` annotations
- Hibernate SessionFactory and Session management
- Transaction handling for data persistence
- DAO pattern for separation of concerns
- CRUD operations: persist, get, merge, remove

## Setup Instructions

1. Clone the repository
   ```bash
   git clone https://github.com/YOUR_USERNAME/hibernate-project.git
   ```

2. Configure database connection in `hibernate.cfg.xml`

3. Build and run the `Main.java` class

4. Follow the interactive menu prompts

## Usage

Run the application and choose from the menu:

```
1. Insert  - Add new student
2. Fetch   - View student by ID
3. Update  - Modify student details
4. Delete  - Remove student record
5. Exit    - Close application
```

## Example

```
1.Insert  2.Fetch  3.Update  4.Delete  5.Exit
Choice: 1
Name: John Doe
Age: 20

1.Insert  2.Fetch  3.Update  4.Delete  5.Exit
Choice: 2
ID: 1
Student{rollNo=1, name='John Doe', age=20}
```

## Database Schema

The application creates a `student_details` table with the following structure:

| Column  | Type    | Description              |
|---------|---------|--------------------------|
| rollNo  | INT     | Primary Key (Auto)       |
| name    | VARCHAR | Student name             |
| age     | INT     | Student age              |

## License

This project is open source and available for educational purposes.
