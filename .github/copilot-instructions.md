# Copilot Instructions for Proyecto Estudiantes

## Project Overview
This is a Java desktop application for university student/course management. The codebase is organized into clear model, loader, persistence, and view layers.

## Architecture & Key Components
- **src/model/**: Core domain classes (`Student`, `Teacher`, `Subject`, `Course`, `Person`, `University`).
- **src/model/loaders/**: Static loader classes for reading entities from text files in `src/Persistence/`.
- **src/Persistence/**: Data files (`Students.txt`, `Subjects.txt`, `Teachers.txt`) used for initial loading.
- **src/VIEW/**: GUI implementation (`UniversityGUI.java`).
- **App.java**: Main entry point.

### Data Flow
- On startup, `University` loads students, subjects, and teachers using loader classes, reading from persistence text files.
- All entity relationships (students-subjects, subjects-courses) are managed in-memory after loading.

## Developer Workflows
- **Build**: Compile Java sources in `src/` to `bin/`.
- **Run**: Launch from `App.java`.
- **Debug**: Use VS Code Java debugger, set breakpoints in `src/` files.
- **Persistence**: To update data, edit the corresponding `.txt` files in `src/Persistence/` and restart the app.

## Project-Specific Patterns
- **Entity Loading**: Always use loader classes (`StudentLoader`, `SubjectLoader`, `TeacherLoader`) for reading from text files. Do not instantiate entities directly from file data in other places.
- **String Comparison**: Use `.equals()` for comparing IDs and emails, not `==`.
- **Subject Registration**: Use `University.registerSubject()` to add subjects/courses to students.
- **Error Handling**: Most methods return `null` or a message string on failure; check for these in control flow.

## Integration Points
- No external libraries are used by default; dependencies (if any) go in `lib/`.
- GUI interacts with model via `University` class methods.

## Examples
- To find a student by email: `university.getStudent(email)`
- To register a subject: `university.registerSubject(idSubject, idCourse, email)`
- To show a student's subjects: `university.showSubjectsStudents(email)`

## Conventions
- All domain logic is in `model/`.
- Persistence is always via text files, not a database.
- GUI code is separated in `VIEW/`.

---
For questions about unclear patterns or missing documentation, ask the user for clarification or examples from their workflow.
