package jt.studyplanner.view

import jt.studyplanner.model.Event
import jt.studyplanner.util.DateUtil._
import scalafx.event.ActionEvent
import scalafx.scene.control.{Alert, DatePicker, TextField}
import scalafx.stage.Stage
import scalafxml.core.macros.sfxml

@sfxml
class EventsEditDialogController(
                                  private val titleField: TextField,
                                  private val descriptionField: TextField,
                                  private val datePicker: DatePicker,
                                  private val startTimeField: TextField,
                                  private val endTimeField: TextField,
                                  private val locationField: TextField
                                ) {
  var dialogStage: Stage = _
  var okClicked = false
  private var _event: Event = _

  // Getter and Setter for the event
  def event: Event = _event

  def event_=(event: Event): Unit = {
    _event = event
    titleField.text = _event.title.value
    descriptionField.text = _event.description.value
    datePicker.value = _event.date.value
    startTimeField.text = _event.startTime.value.asString
    endTimeField.text = _event.endTime.value.asString
    locationField.text = _event.location.value
  }

  // Handle OK button action
  def handleOk(action: ActionEvent): Unit = {
    if (isInputValid) {
      // Convert start time and end time from String to LocalTime using DateUtil
      val startTime = startTimeField.text.value.parseLocalTime
      val endTime = endTimeField.text.value.parseLocalTime

      _event.title.value = titleField.text.value
      _event.description.value = descriptionField.text.value
      _event.date.value = datePicker.value.value
      _event.startTime.value = startTime
      _event.endTime.value = endTime
      _event.location.value = locationField.text.value

      okClicked = true
      dialogStage.close()
    }
  }

  // Check if the input is valid
  private def isInputValid: Boolean = {
    var errorMessage = ""

    if (nullOrEmpty(titleField.text.value))
      errorMessage += "No valid title!\n"
    if (nullOrEmpty(descriptionField.text.value))
      errorMessage += "No valid description!\n"
    if (datePicker.value.value == null)
      errorMessage += "No valid date!\n"
    if (nullOrEmpty(startTimeField.text.value) || !startTimeField.text.value.isValidTime)
      errorMessage += "No valid start time or format!\n"
    if (nullOrEmpty(endTimeField.text.value) || !endTimeField.text.value.isValidTime)
      errorMessage += "No valid end time or format!\n"
    if (nullOrEmpty(locationField.text.value))
      errorMessage += "No valid location!\n"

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

  // Utility method to check for null or empty strings
  private def nullOrEmpty(x: String): Boolean = x == null || x.trim.isEmpty

  // Handle Cancel button action
  def handleCancel(action: ActionEvent): Unit = {
    dialogStage.close()
  }
}
