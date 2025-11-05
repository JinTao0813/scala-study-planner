package jt.studyplanner.view

import jt.studyplanner.MainApp
import jt.studyplanner.model.{Assignment, Subject}
import scalafx.Includes._
import scalafx.scene.control.{Button, Label, TableColumn, TableView}
import scalafx.scene.layout.{TilePane, VBox}
import scalafx.scene.paint.Color
import scalafx.scene.shape.Rectangle
import scalafxml.core.macros.sfxml

@sfxml
class CurriculumViewController(
                                private val subjectTilePane: TilePane,
                                private val subjectNameLabel: Label,
                                private val profNameLabel: Label,
                                private val profEmailLabel: Label,
                                private val assignmentsTable: TableView[Assignment], // Assuming assignments are strings for simplicity
                                private val assignmentNameColumn: TableColumn[Assignment, String],
                                private val progressColumn: TableColumn[Assignment, String],
                                private val dueDateColumn: TableColumn[Assignment, String]
                              ) {


  // Initialize TableView display contents model
  assignmentNameColumn.cellValueFactory = {
    _.value.assignmentName
  }
  progressColumn.cellValueFactory = {
    _.value.progress
  }
  dueDateColumn.cellValueFactory = {
    _.value.dueDate.asString
  }

  private val colors: List[Color] = List(
    Color.Red, Color.Green, Color.Blue, Color.Orange, Color.Purple,
    Color.Yellow, Color.Pink, Color.Brown, Color.Cyan, Color.Magenta,
    Color.Lime, Color.Teal, Color.Violet, Color.Indigo, Color.Aquamarine,
    Color.Gold, Color.Silver, Color.Coral, Color.DarkSalmon, Color.Khaki
  )

  // Method to handle adding a new subject when the "Add New Subject" button is clicked
  def createNewSubject(): Unit = {
    // Create a new subject (this could be more sophisticated with a dialog for input)
    val newSubject = new Subject(
      subjectNameS = "New Subject",
      chaptersS = Seq.empty, // Default empty sequence for chapters
      assignmentsS = Seq.empty, // Default empty sequence for assignments
      profNameS = "Professor Y",
      profEmailS = "profy@example.com"
    )
    MainApp.getSubjects += newSubject // Add the new subject to the list
    loadSubjectTiles() // Reload the tiles to include the new subject
  }

  // Method to load the subject tiles into the TilePane
  def loadSubjectTiles(): Unit = {
    // Clear the existing tiles but keep the "Add New Subject" button
    val addNewButton = if (subjectTilePane.getChildren.nonEmpty) {
      subjectTilePane.getChildren.remove(subjectTilePane.getChildren.size() - 1)
    } else {
      null
    }

    subjectTilePane.getChildren.clear()

    // Iterate through subjects and assign a color to each one
    for ((subject, index) <- MainApp.getSubjects.zipWithIndex) {
      val tile = createSubjectTile(subject, colors(index % colors.length))
      subjectTilePane.getChildren.add(tile)
    }

    // Re-add the "Add New Subject" button if it was removed
    if (addNewButton != null) {
      subjectTilePane.getChildren.add(addNewButton)
    }
  }

  // Method to create a tile for a given subject
  def createSubjectTile(subject: Subject, color: Color): VBox = {
    val tile = new VBox(5) // 5 is the spacing between elements in the VBox
    tile.setStyle("-fx-border-color: gray; -fx-padding: 10;") // Styling the tile

    // Subject name label
    val subjectNameLabel = new Label(subject.subjectName.value)

    // Colored rectangle (subject indicator)
    val colorIndicator = new Rectangle {
      width = 50
      height = 10
      fill = color // Assign the color passed to the method
    }

    // Button for editing the subject
    val editButton = new Button("Edit")
    editButton.setOnAction(_ => editSubject(subject))

    // Adding elements to the tile
    tile.getChildren.addAll(colorIndicator, subjectNameLabel, editButton)

    // Make the tile clickable to show subject details
    tile.setOnMouseClicked(_ => showSubjectDetails(Some(subject)))

    tile
  }

  private def showSubjectDetails(subject: Option[Subject]): Unit = {
    subject match {
      case Some(subject) =>
        // Fill the labels with info from the subject object
        subjectNameLabel.text <== subject.subjectName
        profNameLabel.text <== subject.profName
        profEmailLabel.text <== subject.profEmail

        // Update assignments table with the subject's assignments
        assignmentsTable.items = subject.assignments.value

      case None =>
        // Subject is null, remove all the text and clear assignments table
        subjectNameLabel.text.unbind()
        profNameLabel.text.unbind()
        profEmailLabel.text.unbind()

        subjectNameLabel.text = ""
        profNameLabel.text = ""
        profEmailLabel.text = ""

        // Clear the assignments table
        assignmentsTable.items = null
    }
  }

  // Method to handle editing a subject
  def editSubject(subject: Subject): Unit = {
    MainApp.showCurriculumEditDialog(subject)
  }
}
