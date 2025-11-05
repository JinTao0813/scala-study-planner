package jt.studyplanner.view

import javafx.beans.property.SimpleStringProperty
import jt.studyplanner.model.{Assignment, Subject}
import scalafx.Includes._
import scalafx.event.ActionEvent
import scalafx.scene.control._
import scalafx.stage.Stage
import scalafxml.core.macros.sfxml

import java.time.LocalDate

@sfxml
class CurriculumEditDialogController(
                                      private val subjectNameField: TextField,
                                      private val profNameField: TextField,
                                      private val profEmailField: TextField,
                                      private val assignmentNameField: TextField,
                                      private val progressField: TextField,
                                      private val dueDatePicker: DatePicker,
                                      private val assignmentsTable: TableView[Assignment],
                                      private val assignmentNameColumn: TableColumn[Assignment, String],
                                      private val progressColumn: TableColumn[Assignment, String],
                                      private val dueDateColumn: TableColumn[Assignment, String]
                                    ) {

  var dialogStage: Stage = _
  var okClicked = false
  private var _subject: Subject = _

  // Getter and Setter for the subject
  def subject: Subject = _subject

  def subject_=(subject: Subject): Unit = {
    _subject = subject
    subjectNameField.text = _subject.subjectName.value
    profNameField.text = _subject.profName.value
    profEmailField.text = _subject.profEmail.value

    // Initialize assignments table
    assignmentsTable.items = _subject.assignments.value
    assignmentNameColumn.cellValueFactory = _.value.assignmentName
    progressColumn.cellValueFactory = _.value.progress
    dueDateColumn.cellValueFactory = cellData => new SimpleStringProperty(cellData.value.dueDate.value.toString)

    // Display the first assignment's details in the text fields
    showAssignmentDetails(None)

    // Add listener to the selection model to handle row selection
    assignmentsTable.selectionModel().selectedItemProperty().addListener { (_, _, newValue) =>
      showAssignmentDetails(Option(newValue))
    }
  }

  // Display details of the selected assignment in the text fields
  private def showAssignmentDetails(assignment: Option[Assignment]): Unit = {
    assignment match {
      case Some(a) =>
        assignmentNameField.text = a.assignmentName.value
        progressField.text = a.progress.value
        dueDatePicker.value = a.dueDate.value
      case None =>
        // Clear the fields if no assignment is selected
        assignmentNameField.text = ""
        progressField.text = ""
        dueDatePicker.value = null
    }
  }

  // Handle OK button action
  def handleSave(action: ActionEvent): Unit = {
    if (isInputValid) {
      // Update the subject details
      _subject.subjectName.value = subjectNameField.text.value
      _subject.profName.value = profNameField.text.value
      _subject.profEmail.value = profEmailField.text.value

      // Update the selected assignment details, if any
      val selectedAssignment = assignmentsTable.selectionModel().selectedItemProperty().get
      if (selectedAssignment != null && isAssignmentInputValid) {
        selectedAssignment.assignmentName.value = assignmentNameField.text.value
        selectedAssignment.progress.value = progressField.text.value
        selectedAssignment.dueDate.value = dueDatePicker.value.value
      }

      okClicked = true
      dialogStage.close()
    }
  }

  // Check if the input is valid
  private def isInputValid: Boolean = {
    var errorMessage = ""

    if (nullOrEmpty(subjectNameField.text.value))
      errorMessage += "No valid subject name!\n"
    if (nullOrEmpty(profNameField.text.value))
      errorMessage += "No valid professor name!\n"
    if (nullOrEmpty(profEmailField.text.value))
      errorMessage += "No valid professor email!\n"

    if (errorMessage.isEmpty) {
      true
    } else {
      // Show the error message.
      val alert = new Alert(Alert.AlertType.Error) {
        initOwner(dialogStage)
        title = "Invalid Fields"
        headerText = "Please correct invalid fields"
        contentText = errorMessage
      }
      alert.showAndWait()
      false
    }
  }

  // Check if the assignment input is valid
  private def isAssignmentInputValid: Boolean = {
    var errorMessage = ""

    if (nullOrEmpty(assignmentNameField.text.value))
      errorMessage += "No valid assignment name!\n"
    if (nullOrEmpty(progressField.text.value))
      errorMessage += "No valid progress!\n"
    if (dueDatePicker.value == null)
      errorMessage += "No valid due date!\n"

    if (errorMessage.isEmpty) {
      true
    } else {
      // Show the error message.
      val alert = new Alert(Alert.AlertType.Error) {
        initOwner(dialogStage)
        title = "Invalid Assignment Fields"
        headerText = "Please correct invalid assignment fields"
        contentText = errorMessage
      }
      alert.showAndWait()
      false
    }
  }

  // Utility method to check for null or empty strings
  private def nullOrEmpty(x: String): Boolean = x == null || x.trim.isEmpty

  // Handle Cancel button action
  def handleCancel(action: ActionEvent): Unit = {
    dialogStage.close()
  }

  // Handles the "Add Assignment" button action
  def handleAddAssignment(): Unit = {
    // Create a new assignment with default or placeholder values
    val newAssignment = new Assignment(
      assignmentNameS = "New Assignment", // Placeholder assignment name
      progressS = "Pending", // Default progress
      dueDateS = LocalDate.now() // Default to today's date
    )

    // Add the new assignment to the subject's assignment list and the table view
    _subject.assignments.value += newAssignment
    assignmentsTable.items = _subject.assignments.value

    // Select the new assignment in the table view
    assignmentsTable.selectionModel().select(newAssignment)

    // Display the new assignment's details in the text fields for editing
    showAssignmentDetails(Some(newAssignment))
  }


  // Handles the "Delete Assignment" button action
  def handleDeleteAssignment(): Unit = {
    // Get the selected assignment from the table
    val selectedAssignment = assignmentsTable.selectionModel().selectedItem
    // Extract the value from the ReadOnlyObjectProperty
    val selectedAssignmentValue = selectedAssignment.value

    if (selectedAssignmentValue != null) {
      // Show confirmation dialog
      val confirmationAlert = new Alert(Alert.AlertType.Confirmation) {
        initOwner(dialogStage)
        title = "Confirm Deletion"
        headerText = "Delete Assignment"
        contentText = s"Are you sure you want to delete the assignment: '${selectedAssignmentValue.assignmentName.value}'?"
      }

      val result = confirmationAlert.showAndWait()

      result match {
        case Some(ButtonType.OK) =>
          // Remove the selected assignment from the subject's assignment list
          _subject.assignments.value -= selectedAssignmentValue

          // Update the table view to reflect the changes
          assignmentsTable.items = _subject.assignments.value

          // Clear the assignment details from the text fields
          showAssignmentDetails(None)
        case _ => // Do nothing if cancel is pressed
      }
    } else {
      // Show an alert if no assignment is selected
      val alert = new Alert(Alert.AlertType.Warning) {
        initOwner(dialogStage)
        title = "No Selection"
        headerText = "No Assignment Selected"
        contentText = "Please select an assignment in the table to delete."
      }
      alert.showAndWait()
    }
  }

}
