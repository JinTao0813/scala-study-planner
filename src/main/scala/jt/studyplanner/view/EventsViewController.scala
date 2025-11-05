package jt.studyplanner.view

import javafx.beans.property.SimpleStringProperty
import jt.studyplanner.MainApp
import jt.studyplanner.model.Event
import scalafx.Includes._
import scalafx.event.ActionEvent
import scalafx.scene.control._
import scalafxml.core.macros.sfxml

@sfxml
class EventsViewController(
                            private val eventsTable: TableView[Event],
                            private val dateColumn: TableColumn[Event, String],
                            private val titleColumn: TableColumn[Event, String],
                            private val titleLabel: Label,
                            private val descriptionLabel: Label,
                            private val dateLabel: Label,
                            private val startTimeLabel: Label,
                            private val endTimeLabel: Label,
                            private val locationLabel: Label,
                            private val editButton: Button,
                            private val deleteButton: Button
                          ) {
  // Initialize Table View display contents model
  eventsTable.items = MainApp.eventData

  // Initialize columns' cell values
  dateColumn.cellValueFactory = cellData => new SimpleStringProperty(cellData.value.date.value.toString)
  titleColumn.cellValueFactory = _.value.title

  // Display details of the selected event
  showEventDetails(None)

  // Bind selection change to detail display
  eventsTable.selectionModel().selectedItem.onChange(
    (_, _, newValue) => showEventDetails(Option(newValue))
  )

  // Handle the action for editing the selected event
  def handleEditEvent(action: ActionEvent): Unit = {
    val selectedEvent = eventsTable.selectionModel().selectedItem.value
    if (selectedEvent != null) {
      val okClicked = MainApp.showEventEditDialog(selectedEvent)
      if (okClicked) showEventDetails(Some(selectedEvent))
    } else {
      // Show warning if no event is selected
      val alert = new Alert(Alert.AlertType.Warning) {
        initOwner(MainApp.stage)
        title = "No Selection"
        headerText = "No Event Selected"
        contentText = "Please select an event in the table."
      }
      alert.showAndWait()
    }
  }

  // Show details of the selected event
  private def showEventDetails(event: Option[Event]): Unit = {
    event match {
      case Some(e) =>
        titleLabel.text = e.title.value
        descriptionLabel.text = e.description.value
        dateLabel.text = e.date.value.toString
        startTimeLabel.text = e.startTime.value.toString
        endTimeLabel.text = e.endTime.value.toString
        locationLabel.text = e.location.value
      case None =>
        // Clear the labels if no event is selected
        titleLabel.text = ""
        descriptionLabel.text = ""
        dateLabel.text = ""
        startTimeLabel.text = ""
        endTimeLabel.text = ""
        locationLabel.text = ""
    }
  }

  // Handle the action for deleting the selected event
  def handleDeleteEvent(action: ActionEvent): Unit = {
    val selectedIndex = eventsTable.selectionModel().selectedIndex.value
    if (selectedIndex >= 0) {
      // Confirm deletion
      val confirmation = new Alert(Alert.AlertType.Confirmation) {
        initOwner(MainApp.stage)
        title = "Confirm Deletion"
        headerText = "Are you sure you want to delete this event?"
        contentText = s"Event: ${eventsTable.items().get(selectedIndex).title.value}"
      }
      val result = confirmation.showAndWait()
      if (result.contains(ButtonType.OK)) {
        eventsTable.items().remove(selectedIndex)
        showEventDetails(None) // Clear details after deletion
      }
    } else {
      // Show warning if no event is selected
      val alert = new Alert(Alert.AlertType.Warning) {
        initOwner(MainApp.stage)
        title = "No Selection"
        headerText = "No Event Selected"
        contentText = "Please select an event in the table."
      }
      alert.showAndWait()
    }
  }
}
