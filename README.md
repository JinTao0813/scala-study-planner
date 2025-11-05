# Scala Study Planner - Academic Management System

A comprehensive desktop application designed for students to efficiently manage their academic schedule, track assignments, organize study materials, and enhance learning through flashcards and revision tools.

## 📋 Project Overview

Scala Study Planner is a full-featured academic management solution built with ScalaFX to help students stay organized throughout their academic journey. The system provides complete functionality for managing subjects, chapters, assignments, events, and study resources, along with an interactive flashcard system for effective revision.

This project was developed for the PRG2104 Object-Oriented Programming course under my Bachelor's Degree programme. It demonstrates practical application of functional and object-oriented programming concepts in Scala, GUI development using ScalaFX, database integration with ScalikeJDBC, and the Model-View-Controller (MVC) architectural pattern.

## ✨ Key Features

- **Subject Management** - Add, edit, and organize academic subjects with professor details
- **Chapter Organization** - Track chapters within subjects with associated questions
- **Assignment Tracking** - Create and monitor assignment progress with due dates
- **Event Calendar** - Schedule and manage academic events, exams, and deadlines
- **Flashcard System** - Interactive flashcard-based revision with question banks
- **Study Logs** - Record and track study sessions and progress
- **Dashboard View** - Real-time overview of upcoming deadlines and study metrics
- **Curriculum View** - Comprehensive view of all subjects and their content
- **Progress Monitoring** - Visual tracking of assignment completion status
- **Database Persistence** - All data saved locally using Apache Derby database

## 🛠️ Technology Stack

- **Language**: Scala 2.12.19
- **GUI Framework**: ScalaFX 8.0.192-R14
- **FXML Support**: ScalaFXML Core 0.5
- **Database**: Apache Derby 10.13.1.1
- **Database Access**: ScalikeJDBC 3.1.0
- **Build Tool**: SBT (Scala Build Tool)
- **Logging**: Logback Classic 1.2.3

## 📦 Prerequisites

Before you begin, ensure you have the following installed:

- [Java Development Kit (JDK) 8](https://www.oracle.com/java/technologies/javase/javase-jdk8-downloads.html) or higher
- [SBT (Scala Build Tool)](https://www.scala-sbt.org/download.html) - version 1.0 or higher
- A modern IDE (IntelliJ IDEA recommended with Scala plugin)

## 🚀 Installation & Setup

### Step 1: Install Java JDK

1. Download and install JDK 8 or higher from Oracle's website
2. Set the `JAVA_HOME` environment variable to your JDK installation path
3. Verify installation by running:
   ```powershell
   java -version
   ```

### Step 2: Install SBT

1. Download and install SBT from the official website
2. Verify installation by running:
   ```powershell
   sbt sbtVersion
   ```

### Step 3: Clone/Download the Project

1. Clone this repository or download the project files
2. Navigate to the project directory:
   ```powershell
   cd c:\Users\JTYAP\IdeaProjects\scala-study-planner
   ```

### Step 4: Build the Project

1. Open a terminal in the project root directory
2. Run SBT to download dependencies and compile the project:
   ```powershell
   sbt compile
   ```
3. Wait for SBT to download all dependencies and compile the project

### Step 5: Database Setup

The application uses Apache Derby for local database storage. The database will be automatically created on first run with the following structure:

- **subjects** - Stores subject information including professor details
- **chapters** - Contains chapter data linked to subjects
- **questions** - Question bank for flashcards and revision
- **assignments** - Assignment tracking with due dates and progress
- **events** - Academic events and calendar entries
- **logs** - Study session logs and progress tracking

> **Note**: The database files will be created in the project directory automatically.

### Step 6: Launch the Application

1. Run the application using SBT:
   ```powershell
   sbt run
   ```
2. The application window will launch, displaying the welcome screen

### Alternative: Using IntelliJ IDEA

1. Open IntelliJ IDEA
2. Select **File** → **Open** and navigate to the project directory
3. Wait for IntelliJ to import the SBT project
4. Right-click on `MainApp.scala` and select **Run 'MainApp'**

## 💡 Usage Guide

### Dashboard

- View upcoming assignments and deadlines
- Quick access to recent study logs
- Overview of subjects and their progress
- Navigate to different modules from the main menu

### Subject & Curriculum Management

- **Add Subjects**: Create new subjects with professor name and email
- **Manage Chapters**: Organize course content into chapters
- **Track Progress**: Monitor completion status for each subject
- **Edit Details**: Update subject information and reorganize content

### Assignment Tracking

- **Create Assignments**: Add new assignments with due dates
- **Update Progress**: Mark assignments as "Not Started", "In Progress", or "Completed"
- **Due Date Alerts**: Visual indicators for approaching deadlines
- **Assignment History**: View all past and current assignments

### Event Calendar

- **Schedule Events**: Add academic events, exams, study sessions
- **Event Types**: Categorize events (exam, lecture, study session, deadline)
- **Time Management**: Set specific dates and times for events
- **Edit/Delete**: Modify or remove events as needed

### Flashcard Revision

- **Question Banks**: Access subject-specific questions
- **Interactive Study**: Flip flashcards to reveal answers
- **Chapter-wise Organization**: Study questions by chapter
- **Custom Questions**: Add your own questions and answers

### Study Logs

- **Log Sessions**: Record study time and topics covered
- **Progress Tracking**: Monitor study hours and patterns
- **Performance Review**: Analyze study effectiveness over time

## 📂 Project Structure

```
scala-study-planner/
├── build.sbt                 # SBT build configuration
├── README.md                 # This file
├── project/
│   ├── build.properties      # SBT version configuration
│   └── target/               # SBT project build artifacts
├── src/
│   └── main/
│       ├── scala/
│       │   └── jt/
│       │       └── studyplanner/
│       │           ├── MainApp.scala           # Application entry point
│       │           ├── model/                  # Data models
│       │           │   ├── Subject.scala       # Subject entity
│       │           │   ├── Chapter.scala       # Chapter entity
│       │           │   ├── Assignment.scala    # Assignment entity
│       │           │   ├── Event.scala         # Event entity
│       │           │   ├── Question.scala      # Question entity
│       │           │   ├── Flashcard.scala     # Flashcard entity
│       │           │   ├── Logs.scala          # Study logs entity
│       │           │   ├── Curriculum.scala    # Curriculum entity
│       │           │   └── Calendar.scala      # Calendar entity
│       │           ├── view/                   # Controllers for FXML views
│       │           │   ├── RootLayoutController.scala
│       │           │   ├── WelcomeViewController.scala
│       │           │   ├── DashboardViewController.scala
│       │           │   ├── CurriculumViewController.scala
│       │           │   ├── CurriculumEditDialogController.scala
│       │           │   ├── RevisionViewController.scala
│       │           │   ├── RevisionEditDialogController.scala
│       │           │   ├── EventsViewController.scala
│       │           │   ├── EventsNewDialogController.scala
│       │           │   ├── EventsEditDialogController.scala
│       │           │   └── LogsViewController.scala
│       │           └── util/                   # Utility classes
│       │               └── Database.scala      # Database connection utilities
│       └── resources/
│           └── jt/
│               └── studyplanner/
│                   ├── view/                   # FXML layout files
│                   ├── fonts/                  # Custom fonts
│                   ├── images/                 # Image assets
│                   └── sounds/                 # Sound effects
└── target/                   # Compiled classes and build output
```

## 🎨 Sample Data

The application comes pre-loaded with sample data for demonstration purposes:

### Sample Subjects

1. **Data Structures & Algorithms (DSA)**

   - Chapter 1: Introduction to Data Structures
   - Chapter 2: Linked Lists
   - Chapter 3: Trees and Heaps

2. **Object-Oriented Programming (OOP)**

   - Chapter 1: Introduction to OOP
   - Chapter 2: Advanced OOP Concepts

3. **Digital Image Processing (DIP)**

   - Chapter 1: Fundamentals of Digital Image Processing
   - Chapter 2: Advanced Image Processing Techniques

4. **Operating Systems (OS)**
   - Chapter 1: OS Fundamentals and Process Management

Each chapter includes sample questions for flashcard revision.

## 🔧 Troubleshooting

### Common Issues

**Application won't start**

- Ensure Java JDK 8 or higher is installed and `JAVA_HOME` is set correctly
- Verify SBT is properly installed by running `sbt sbtVersion`
- Check for error messages in the terminal when running `sbt run`

**Compilation errors**

- Run `sbt clean` followed by `sbt compile` to rebuild the project
- Ensure all dependencies are downloaded (check internet connection)
- Verify Scala version compatibility in `build.sbt`

**Database issues**

- Delete the Derby database folder and restart the application to recreate
- Check file permissions in the project directory
- Ensure no other instances of the application are running

**UI elements not displaying correctly**

- Verify JavaFX is properly installed with your JDK
- For JDK 11+, you may need to add JavaFX as a separate dependency
- Check that all FXML files are present in the resources folder

**SBT dependency resolution fails**

- Clear the SBT cache: Delete `~/.sbt` and `~/.ivy2/cache` directories
- Run `sbt clean` and then `sbt update` to re-download dependencies
- Check your internet connection and proxy settings if applicable

## 🎓 Academic Context

This project was developed to demonstrate:

- Functional programming paradigms in Scala
- GUI application development with ScalaFX
- Database integration using ScalikeJDBC
- MVC architectural pattern implementation
- Object-oriented design principles
- Build automation with SBT
