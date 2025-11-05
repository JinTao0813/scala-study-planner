package jt.studyplanner

import scalafx.Includes._
import scalafx.application.JFXApp
import scalafxml.core.{FXMLLoader, NoDependencyResolver}
import javafx.{scene => jfxs}
import jt.studyplanner.model.{Assignment, Chapter, Event, Logs, Question, Subject}
import jt.studyplanner.util.Database
import scalafx.application.JFXApp.PrimaryStage
import scalafx.scene.Scene
import scalafx.scene.image.Image
import scalafx.collections.ObservableBuffer
import jt.studyplanner.view
import jt.studyplanner.view.{CurriculumEditDialogController, EventsEditDialogController, EventsNewDialogController, EventsViewController, RevisionEditDialogController, RootLayoutController}
import scalafx.scene.text.Font
import scalafx.stage.{Modality, Stage}

import java.time.{LocalDate, LocalTime}


object MainApp extends JFXApp {
  // Sample questions for DSA Chapter 1
  val dsaQuestions1 = Seq(
    new Question("What is an array?", "An array is a data structure...", "Chapter 1"),
    new Question("Explain binary search.", "Binary search is an efficient...", "Chapter 1")
  )

  // Sample questions for DSA Chapter 2
  val dsaQuestions2 = Seq(
    new Question("What is a linked list?", "A linked list is a linear data structure...", "Chapter 2"),
    new Question("Explain the difference between stack and queue.", "Stack is LIFO...", "Chapter 2")
  )

  // Sample chapters for DSA subject
  val dsaChapters = Seq(
    new Chapter("Chapter 1: Introduction to Data Structures", dsaQuestions1),
    new Chapter("Chapter 2: Linked Lists", dsaQuestions2)
  )

  // Sample questions for OOP Chapter 1
  val oopQuestions1 = Seq(
    new Question("What is a class?", "A class is a blueprint...", "Chapter 1"),
    new Question("Explain inheritance in OOP.", "Inheritance is a mechanism...", "Chapter 1")
  )

  // Sample questions for OOP Chapter 2
  val oopQuestions2 = Seq(
    new Question("What is polymorphism?", "Polymorphism allows methods...", "Chapter 2"),
    new Question("Explain encapsulation.", "Encapsulation is the bundling...", "Chapter 2")
  )

  // Sample chapters for OOP subject
  val oopChapters = Seq(
    new Chapter("Chapter 1: Introduction to OOP", oopQuestions1),
    new Chapter("Chapter 2: Advanced OOP Concepts", oopQuestions2)
  )

  // Sample questions for DSA Chapter 3
  val dsaQuestions3 = Seq(
    new Question("What is a binary tree?", "A binary tree is a hierarchical data structure...", "Chapter 3"),
    new Question("Explain tree traversal methods.", "Tree traversal methods include Inorder, Preorder, and Postorder...", "Chapter 3"),
    new Question("What is a heap?", "A heap is a specialized tree-based data structure...", "Chapter 3"),
    new Question("Explain the concept of priority queues.", "A priority queue is an abstract data type where each element has a priority...", "Chapter 3"),
    new Question("Describe a balanced binary tree.", "A balanced binary tree is a binary tree in which the height of the left and right subtrees of any node differ by no more than one...", "Chapter 3")
  )


  // Sample questions for DIP Chapter 1
  val dipQuestions1 = Seq(
    new Question("What is digital image processing?", "Digital image processing involves the manipulation of digital images...", "Chapter 1"),
    new Question("Explain the concept of image enhancement.", "Image enhancement is the process of improving the visual appearance of an image...", "Chapter 1"),
    new Question("What are spatial filters?", "Spatial filters are used in image processing to modify the pixels of an image...", "Chapter 1"),
    new Question("Describe the histogram equalization technique.", "Histogram equalization is a method to enhance the contrast of an image...", "Chapter 1"),
    new Question("What is a convolution operation in image processing?", "Convolution is a mathematical operation used for filtering in image processing...", "Chapter 1")
  )

  // Sample questions for DIP Chapter 2
  val dipQuestions2 = Seq(
    new Question("What is image segmentation?", "Image segmentation is the process of dividing an image into multiple parts...", "Chapter 2"),
    new Question("Explain edge detection.", "Edge detection is a technique used to identify the boundaries within images...", "Chapter 2"),
    new Question("What is morphological processing?", "Morphological processing deals with the shape and structure of objects in an image...", "Chapter 2"),
    new Question("Describe the thresholding technique.", "Thresholding is a technique for converting a grayscale image into a binary image...", "Chapter 2"),
    new Question("What is the role of color models in DIP?", "Color models are used in digital image processing to describe the way colors are represented...", "Chapter 2")
  )

  // Sample chapters for DIP subject
  val dipChapters = Seq(
    new Chapter("Chapter 1: Fundamentals of Digital Image Processing", dipQuestions1),
    new Chapter("Chapter 2: Advanced Image Processing Techniques", dipQuestions2)
  )

  // Sample questions for OS Chapter 1
  val osQuestions1 = Seq(
    new Question("What is an operating system?", "An operating system is software that manages hardware and software resources...", "Chapter 1"),
    new Question("Explain process management.", "Process management involves the creation, scheduling, and termination of processes...", "Chapter 1"),
    new Question("What is a thread?", "A thread is the smallest unit of a process that can be scheduled by the operating system...", "Chapter 1"),
    new Question("Describe the concept of virtual memory.", "Virtual memory is a memory management technique that gives an application the impression it has contiguous working memory...", "Chapter 1"),
    new Question("What is a system call?", "A system call is a mechanism used by an application to request services from the operating system...", "Chapter 1")
  )

  // Sample questions for OS Chapter 2
  val osQuestions2 = Seq(
    new Question("What is CPU scheduling?", "CPU scheduling is the process of determining which process will own the CPU for execution while another process is on hold...", "Chapter 2"),
    new Question("Explain deadlock in operating systems.", "A deadlock is a situation in an operating system where two or more processes are unable to proceed because each is waiting for the other to release a resource...", "Chapter 2"),
    new Question("What is a semaphore?", "A semaphore is a synchronization mechanism used to control access to a common resource in a concurrent system...", "Chapter 2"),
    new Question("Describe the concept of paging in memory management.", "Paging is a memory management scheme that eliminates the need for contiguous allocation of physical memory...", "Chapter 2"),
    new Question("What is a context switch?", "A context switch is the process of storing the state of a process or thread so that it can be resumed later...", "Chapter 2")
  )

  // Sample chapters for OS subject
  val osChapters = Seq(
    new Chapter("Chapter 1: Basics of Operating Systems", osQuestions1),
    new Chapter("Chapter 2: Advanced OS Concepts", osQuestions2)
  )

  // Sample questions for DBMS Chapter 1
  val dbmsQuestions1 = Seq(
    new Question("What is a database?", "A database is an organized collection of data, generally stored and accessed electronically...", "Chapter 1"),
    new Question("Explain the concept of a relational database.", "A relational database is a type of database that stores and provides access to data points that are related to one another...", "Chapter 1"),
    new Question("What is SQL?", "SQL (Structured Query Language) is a domain-specific language used in programming for managing and manipulating relational databases...", "Chapter 1"),
    new Question("Describe the concept of normalization.", "Normalization is the process of organizing data in a database to reduce redundancy and improve data integrity...", "Chapter 1"),
    new Question("What are database transactions?", "A database transaction is a unit of work performed within a database management system...", "Chapter 1")
  )

  // Sample questions for DBMS Chapter 2
  val dbmsQuestions2 = Seq(
    new Question("What is ACID in databases?", "ACID stands for Atomicity, Consistency, Isolation, Durability; these are the properties of database transactions...", "Chapter 2"),
    new Question("Explain indexing in databases.", "Indexing is a data structure technique to quickly retrieve records from a database file...", "Chapter 2"),
    new Question("What is a primary key?", "A primary key is a field in a table that uniquely identifies each row/record in that table...", "Chapter 2"),
    new Question("Describe the concept of foreign keys.", "A foreign key is a column or group of columns in a relational database table that provides a link between data in two tables...", "Chapter 2"),
    new Question("What is a NoSQL database?", "NoSQL databases are non-relational databases that store data in a format other than tabular relations used in relational databases...", "Chapter 2")
  )

  // Sample chapters for DBMS subject
  val dbmsChapters = Seq(
    new Chapter("Chapter 1: Introduction to Databases", dbmsQuestions1),
    new Chapter("Chapter 2: Advanced Database Concepts", dbmsQuestions2)
  )

  val dsaAssignments = new ObservableBuffer[Assignment]()
  dsaAssignments += new Assignment("Assignment 1", "Completed", LocalDate.of(2024,9,1))
  dsaAssignments += new Assignment("Assignment 2", "Done part 1", LocalDate.of(2024,9,5))

  val oopAssignments = new ObservableBuffer[Assignment]()
  oopAssignments += new Assignment("Assignment 1", "In Progress", LocalDate.of(2024,9,8))
  oopAssignments += new Assignment("Assignment 2", "Completed", LocalDate.of(2024,9,12))

  val falsafahAssignments = new ObservableBuffer[Assignment]()
  falsafahAssignments += new Assignment("Report", "Completed", LocalDate.of(2024,9,10))
  falsafahAssignments += new Assignment("Analisa Kritis", "In Progress", LocalDate.of(2024,9,20))

  // Assignments for each subject
  val dipAssignments = new ObservableBuffer[Assignment]()
  dipAssignments += new Assignment("Project 1", "In Progress", LocalDate.of(2024,9,15))
  dipAssignments += new Assignment("Midterm Exam", "Completed", LocalDate.of(2024,9,25))

  val osAssignments = new ObservableBuffer[Assignment]()
  osAssignments += new Assignment("Lab 1", "Completed", LocalDate.of(2024,9,18))
  osAssignments += new Assignment("Assignment 2", "Pending", LocalDate.of(2024,9,22))

  val dbmsAssignments = new ObservableBuffer[Assignment]()
  dbmsAssignments += new Assignment("Case Study", "In Progress", LocalDate.of(2024,9,14))
  dbmsAssignments += new Assignment("Final Project", "Not Started", LocalDate.of(2024,9,30))


  // Adding subjects to subjectData
  val subjectData = new ObservableBuffer[Subject]()
  subjectData += new Subject("DSA", dsaChapters, dsaAssignments, "Dr. Muthu", "muthu@imail.sunway.edu.my")
  subjectData += new Subject("OOP", oopChapters, oopAssignments, "Dr. Chin", "teckmin@imail.sunway.edu.my")
  subjectData += new Subject("DIP", dipChapters, dipAssignments, "Prof. Ali", "ali@imail.sunway.edu.my")
  subjectData += new Subject("OS", osChapters, osAssignments, "Dr. Smith", "smith@imail.sunway.edu.my")
  subjectData += new Subject("DBMS", dbmsChapters, dbmsAssignments, "Dr. Lee", "lee@imail.sunway.edu.my")




  val eventData = new ObservableBuffer[Event]()

  // Existing Events
  eventData += new Event("DSA Finals", "Chapter 1-8", LocalDate.of(2024, 8, 27), LocalTime.of(10,0), LocalTime.of(12,0), "SW-1-1")
  eventData += new Event("DIP Finals", "Chapter 1-10", LocalDate.of(2024, 8, 30), LocalTime.of(9,0), LocalTime.of(11,0), "SE-1-3")
  eventData += new Event("Falsafah Finals", "Chapter 1-6", LocalDate.of(2024, 8, 27), LocalTime.of(13,0), LocalTime.of(15,0), "NE-1-4")

  // New September Events
  eventData += new Event("OOP Midterm Exam", "Chapter 1-5", LocalDate.of(2024, 9, 5), LocalTime.of(10,0), LocalTime.of(12,0), "SW-2-1")
  eventData += new Event("DSA Assignment 1 Submission", "Assignment 1 Due Date", LocalDate.of(2024, 9, 1), LocalTime.of(23,59), LocalTime.of(23,59), "Online Submission")
  eventData += new Event("Digital Image Processing Midterm", "Chapter 1-6", LocalDate.of(2024, 9, 10), LocalTime.of(9,0), LocalTime.of(11,0), "SE-1-3")
  eventData += new Event("Falsafah Report Submission", "Report Due Date", LocalDate.of(2024, 9, 10), LocalTime.of(23,59), LocalTime.of(23,59), "Online Submission")
  eventData += new Event("OOP Project Presentation", "Final Project Presentation", LocalDate.of(2024, 9, 15), LocalTime.of(14,0), LocalTime.of(16,0), "SW-2-1")
  eventData += new Event("DSA Assignment 2 Submission", "Assignment 2 Due Date", LocalDate.of(2024, 9, 5), LocalTime.of(23,59), LocalTime.of(23,59), "Online Submission")
  eventData += new Event("Advanced Programming Exam", "Chapters 1-4", LocalDate.of(2024, 9, 20), LocalTime.of(10,0), LocalTime.of(12,0), "NE-2-1")
  eventData += new Event("Database Systems Midterm", "Chapter 1-5", LocalDate.of(2024, 9, 25), LocalTime.of(11,0), LocalTime.of(13,0), "NE-1-2")


  def getSubjects: ObservableBuffer[Subject] = subjectData

  Database.setupDB()
  // the data as an observable list of Persons
  val logsData = new ObservableBuffer[Logs]()

  //assign all person into personData array
  syncLogsData()

  def syncLogsData(): Unit = {
    logsData.clear()
    logsData ++= Logs.getAllLogs
  }

  // Load root layout from FXML once
  val rootResource = getClass.getResourceAsStream("view/RootLayout.fxml")
  val loader = new FXMLLoader(null, NoDependencyResolver)
  loader.load(rootResource)
  val mainRoot = loader.getRoot[jfxs.layout.BorderPane]

  val cssResource = getClass.getResource("view/DarkTheme.css")
  mainRoot.stylesheets = List(cssResource.toExternalForm)

  def showWelcomeView(): Unit = {
    val resource = getClass.getResource("view/WelcomeView.fxml")
    val loader = new FXMLLoader(resource, NoDependencyResolver)
    loader.load()
    val welcomeRoot = loader.getRoot[jfxs.layout.AnchorPane]
    welcomeRoot.stylesheets = List(cssResource.toExternalForm)

    stage = new PrimaryStage {
      title = "Study Planner"
      icons += new Image(getClass.getResourceAsStream("/images/calendar.png"))
      scene = new Scene {
        root = welcomeRoot
        stylesheets = Seq(cssResource.toExternalForm)
      }
    }
    stage.show()
  }

  def showRootLayout(username: String): Unit = {
    // Use the already loaded mainRoot
    stage.scene = new Scene {
      root = mainRoot
      stylesheets = Seq(cssResource.toExternalForm)
    }

    // Pass the username to the RootLayoutController
    val controller = loader.getController[RootLayoutController#Controller]
    controller.setUsername(username)
    controller.initialize()
  }

  showWelcomeView()

  // Show Events View as a dialog
  def showEventsViewDialog(): Unit = {
    val resource = getClass.getResource("view/EventsView.fxml")
    val loader = new FXMLLoader(resource, NoDependencyResolver)
    loader.load()
    val roots = loader.getRoot[jfxs.Parent]
    roots.stylesheets = List(cssResource.toExternalForm)
    val controller = loader.getController[EventsViewController#Controller]

    val dialog = new Stage() {
      initModality(Modality.APPLICATION_MODAL)
      initOwner(stage)
      title = "All Events"
      scene = new Scene {
        icons += new Image(getClass.getResourceAsStream("/images/eventview.png"))
        root = roots
        stylesheets = Seq(getClass.getResource("view/DarkTheme.css").toString)
      }
    }
    dialog.showAndWait()
  }

  def showEventsNewDialog(date: LocalDate): Boolean = {
    val resource = getClass.getResource("view/EventsNewDialog.fxml")
    val loader = new FXMLLoader(resource, NoDependencyResolver)
    loader.load();
    val roots2 = loader.getRoot[jfxs.Parent]
    roots2.stylesheets = List(cssResource.toExternalForm)
    val control = loader.getController[EventsNewDialogController#Controller]

    val dialog = new Stage() {
      initModality(Modality.APPLICATION_MODAL)
      initOwner(stage)
      scene = new Scene {
        icons += new Image(getClass.getResourceAsStream("/images/edit.png"))
        title = "Create New Event"
        root = roots2
        stylesheets = Seq(getClass.getResource("view/DarkTheme.css").toString)
      }
    }
    control.dialogStage = dialog
    control.selectedDate = date
    dialog.showAndWait()
    control.okClicked
  }

  def showEventEditDialog(event: Event): Boolean = {
    val resource = getClass.getResource("view/EventsEditDialog.fxml")
    val loader = new FXMLLoader(resource, NoDependencyResolver)
    loader.load();
    val roots2 = loader.getRoot[jfxs.Parent]
    roots2.stylesheets = List(cssResource.toExternalForm)
    val control = loader.getController[EventsEditDialogController#Controller]

    val dialog = new Stage() {
      initModality(Modality.APPLICATION_MODAL)
      initOwner(stage)
      scene = new Scene {
        icons += new Image(getClass.getResourceAsStream("/images/edit.png"))
        title = "Edit Event"
        root = roots2
        stylesheets = Seq(getClass.getResource("view/DarkTheme.css").toString)
      }
    }
        control.dialogStage = dialog
        control.event = event
        dialog.showAndWait()
        control.okClicked
  }

  def showCurriculumEditDialog(subject: Subject): Boolean = {
    val resource = getClass.getResource("view/CurriculumEditDialog.fxml")
    val loader = new FXMLLoader(resource, NoDependencyResolver)
    loader.load();
    val roots2 = loader.getRoot[jfxs.Parent]
    roots2.stylesheets = List(cssResource.toExternalForm)
    val control = loader.getController[CurriculumEditDialogController#Controller]

    val dialog = new Stage() {
      initModality(Modality.APPLICATION_MODAL)
      initOwner(stage)
      scene = new Scene {
        icons += new Image(getClass.getResourceAsStream("/images/edit.png"))
        title = "Edit Subject"
        root = roots2
        stylesheets = Seq(getClass.getResource("view/DarkTheme.css").toString)
      }
    }
    control.dialogStage = dialog
    control.subject = subject
    dialog.showAndWait()
    control.okClicked
  }

  def showRevisionEditDialog(): Unit = {
    val resource = getClass.getResource("view/RevisionEditDialog.fxml")
    val loader = new FXMLLoader(resource, NoDependencyResolver)
    loader.load()
    val roots = loader.getRoot[jfxs.Parent]
    roots.stylesheets = List(cssResource.toExternalForm)
    val controller = loader.getController[RevisionEditDialogController#Controller]

    val dialog = new Stage() {
      initModality(Modality.APPLICATION_MODAL)
      initOwner(stage)
      title = "Edit Revision Questions"
      scene = new Scene {
        icons += new Image(getClass.getResourceAsStream("/images/edit.png"))
        root = roots
        stylesheets = Seq(getClass.getResource("view/DarkTheme.css").toString)
      }
    }
    dialog.showAndWait()
  }

}
