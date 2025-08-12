
# Java Swing To-Do App

A simple, polished To-Do list desktop application built with Java Swing.

## Features
- Add tasks using the text field and **Add Task** button (or press Enter).
- Delete the selected task using the **Delete Selected** button or the `Delete` key.
- Double-click a task to toggle a `[Done]` prefix as a simple "completed" marker.
- Tasks are **persisted to `tasks.txt`** on exit and loaded on start.
- Uses Swing, event handling, and layout managers (BorderLayout, FlowLayout).

## Files
- `ToDoApp.java` — main application source file.
- `tasks.txt` — created automatically when you exit the app (stores tasks).
- `README.md` — this file.
- `INTERVIEW_QUESTIONS.md` — short answers to interview questions included with the task.

## How to run
1. Ensure you have Java (JDK 8+) installed.
2. Open terminal/command prompt in the project folder.
3. Compile:
   ```
   javac ToDoApp.java
   ```
4. Run:
   ```
   java ToDoApp
   ```

You can also import this single file into IntelliJ IDEA Community Edition or Eclipse and run it from the IDE.

## Notes for submission
- This project follows the task PDF: uses `JFrame`, `JButton`, `JTextField`, Swing components, event handling, and layout managers.
- Create a new GitHub repo and upload these files. Include screenshots if desired.

## Improvements (optional)
- Add "Edit task" feature.
- Use JSON for richer persistence.
- Add due dates and filtering.
