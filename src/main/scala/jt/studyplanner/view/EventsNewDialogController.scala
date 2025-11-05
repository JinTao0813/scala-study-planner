package jt.studyplanner.view

import jt.studyplanner.MainApp
import jt.studyplanner.model.Event
import scalafx.event.ActionEvent
import scalafx.scene.control.Alert.AlertType
import scalafx.scene.control.{Alert, DatePicker, TextField}
import scalafx.stage.Stage
import scalafxml.core.macros.sfxml

import java.time.{LocalDate, LocalTime}

@sfxml
class EventsNewDialogController(
                                 private val titleField: TextField,
                                 private val descriptionField: TextField,
                                 private val datePicker: DatePicker,
                                 private val startTimeField: TextField,
                                 private val endTimeField: TextField,
                                 private val locationField: TextField
                               ) {
  var dialogStage: Stage = _
  var okClicked = false
  private var _selectedDate: LocalDate = _

  // Getter and Setter for selectedDate
  def selectedDate: LocalDate = _selectedDate

  def selectedDate_=(date: LocalDate): Unit = {
    _selectedDate = date
    // Initialize the form with the selected date
    handleNewEvent()
  }

  // Method to set up the dialog for creating a new event
  private def handleNewEvent(): Unit = {
    // Clear the fields for new event entry
    titleField.text = ""
    descriptionField.text = ""
    datePicker.value = _selectedDate
    startTimeField.text = ""
    endTimeField.text = ""
    locationField.text = ""
  }

  // Handle OK button action
  def handleOk(action: ActionEvent): Unit = {
    if (isInputValid()) {
      // Create a new event based on the user input
      val newEvent = new Event(
        titleS = titleField.text(),
        descriptionS = descriptionField.text(),
        dateS = datePicker.value(),
        startTimeS = LocalTime.parse(startTimeField.text()),
        endTimeS = LocalTime.parse(endTimeField.text()),
        locationS = locationField.text()
      )

      // Add the new event to the event data in MainApp
      MainApp.eventData += newEvent

      // Mark okClicked as true and close the dialog
      okClicked = true
      dialogStage.close()
    }
  }

  // Method to validate input fields
  private def isInputValid(): Boolean = {
    var errorMessage = ""

    if (titleField.text().trim.isEmpty) {
      errorMessage += "No valid title!\n"
    }
    if (descriptionField.text().trim.isEmpty) {
      errorMessage += "No valid description!\n"
    }
    if (datePicker.value() == null) {
      errorMessage += "No valid date!\n"
    }
    if (startTimeField.text().trim.isEmpty) {
      errorMessage += "No valid start time!\n"
    } else {
      try {
        LocalTime.parse(startTimeField.text())
      } catch {
        case _: Exception =>
          errorMessage += "No valid start time (must be in HH:mm format)!\n"
      }
    }
    if (endTimeField.text().trim.isEmpty) {
      errorMessage += "No valid end time!\n"
    } else {
      try {
        LocalTime.parse(endTimeField.text())
      } catch {
        case _: Exception =>
          errorMessage += "No valid end time (must be in HH:mm format)!\n"
      }
    }
    if (locationField.text().trim.isEmpty) {
      errorMessage += "No valid location!\n"
    }

    if (errorMessage.isEmpty) {
      true
    } else {
      // Show the error message
      val alert = new Alert(AlertType.Error) {
        initOwner(dialogStage)
        title = "Invalid Fields"
        headerText = "Please correct invalid fields"
        contentText = errorMessage
      }
      alert.showAndWait()
      false
    }
  }

  // Handle Cancel button action
  def handleCancel(action: ActionEvent): Unit = {
    dialogStage.close()
  }
}
