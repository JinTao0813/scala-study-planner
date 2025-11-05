package jt.studyplanner.model

import jt.studyplanner.MainApp
import jt.studyplanner.util.DateUtil.DateFormatter
import scalafx.Includes._
import scalafx.scene.control.Label
import scalafx.scene.input.MouseEvent
import scalafx.scene.layout.GridPane
import scalafx.scene.paint.Color
import scalafx.scene.shape.Rectangle
import scalafx.scene.text.{Text, TextAlignment}

import java.time.{DayOfWeek, LocalDate}

class Calendar(private val calendarGrid: GridPane, private val monthLabel: Label, private val yearLabel: Label) {
  private var currentDate: LocalDate = LocalDate.now()

  def prevMonth(): Unit = {
    currentDate = currentDate.minusMonths(1)
    drawGrid()
  }

  def nextMonth(): Unit = {
    currentDate = currentDate.plusMonths(1)
    drawGrid()
  }

  def drawGrid(): Unit = {
    // Clear the previous grid content
    calendarGrid.getChildren.clear()

    // Days of the week
    val daysOfWeek = List("Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat")

    // Add days of the week to the grid
    for (col <- daysOfWeek.indices) {
      val dayLabel = new Label(daysOfWeek(col)) {
        style = "-fx-font-weight: bold;"
      }
      calendarGrid.add(dayLabel, col, 0)
    }

    // Set month and year labels
    setMonthAndYear()

    // Get the first day of the month
    val firstDayOfMonth = currentDate.withDayOfMonth(1)
    // Get the day of the week of the first day of the month
    val firstDayOfWeek = firstDayOfMonth.getDayOfWeek
    // Calculate the index of the first day (Sun=0, Mon=1, ..., Sat=6)
    val dayOffset = if (firstDayOfWeek == DayOfWeek.SUNDAY) 0 else firstDayOfWeek.getValue

    // Define the number of rows (5 weeks) and columns (7 days)
    val numCols = 7
    val numRows = 6

    for (row <- 1 to numRows; col <- 0 until numCols) {
      val dayOfMonth = row * numCols + col - dayOffset - 6
      drawGridCell(col, row, dayOfMonth)
    }
  }

  private def drawGridCell(col: Int, row: Int, dayOfMonth: Int): Unit = {
    if (dayOfMonth > 0 && dayOfMonth <= currentDate.lengthOfMonth()) {
      val date = LocalDate.of(this.currentDate.getYear, this.currentDate.getMonth, dayOfMonth)
      val dayString = dayOfMonth.toString
      val cellRect = new Rectangle {
        width = 160
        height = 80
        fill = if (date.equals(LocalDate.now())) Color.Magenta else Color.Transparent
        strokeWidth = 2
        styleClass = Seq("custom-rectangle")
        onMouseEntered = (event: MouseEvent) => {
          fill = Color.Turquoise
        }
        onMouseExited = (event: MouseEvent) => {
          fill = if (date.equals(LocalDate.now())) Color.Magenta else Color.Transparent
        }
        onMouseClicked = (event: MouseEvent) => {
          // Open the event dialog for the selected date
          MainApp.showEventsNewDialog(date)
        }
      }
      val label = new Text(dayString) {
        textAlignment = TextAlignment.Right
        wrappingWidth = 140
        fill = Color.White
      }

      // Fetch events for the day
      val eventsForTheDay = MainApp.eventData.filter(_.date.value.equals(date))

      // Display at most two events in the grid
      val eventTitles = eventsForTheDay.take(2).map(_.title.value).mkString("\n")
      val eventLabel = new Text(eventTitles) {
        textAlignment = TextAlignment.Center
        wrappingWidth = 140
        fill = Color.Wheat
      }

      calendarGrid.add(cellRect, col, row)
      calendarGrid.add(label, col, row)
      calendarGrid.add(eventLabel, col, row)
    } else {
      // Add empty rectangles for padding
      val rectangle = new Rectangle {
        width = 160
        height = 80
        styleClass = Seq("custom-rectangle")
        fill = Color.Transparent
      }
      calendarGrid.add(rectangle, col, row)
    }
  }

  private def setMonthAndYear(): Unit = {
    monthLabel.text = currentDate.asMonthString
    yearLabel.text = currentDate.asYearString
    monthLabel.style = "-fx-text-fill: #FBF5F3; -fx-font-size: 20px;"
    yearLabel.style = "-fx-text-fill: #FBF5F3; -fx-font-size: 20px;"
  }
}
