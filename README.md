# Intellexa Chatbot - Run Instructions

## Prerequisites
- Java JDK 17 or higher
- Gradle (optional, wrapper included)

## How to Run
1. Open a terminal in the project root.
2. Run the following command:
   ```bash
   ./gradlew run
   ```
   
## Features
- **Persistent Chat History**: stored in `intellexa.db`.
- **Responsive UI**: Database operations run on background threads.
- **Logic Engine**: Simple rule-based responses.

## Structure
- `com.intellexa.ui`: JavaFX Controllers
- `com.intellexa.logic`: Brain logic
- `com.intellexa.database`: SQLite management

