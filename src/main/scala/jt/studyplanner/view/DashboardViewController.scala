package jt.studyplanner.view

import jt.studyplanner.MainApp
import jt.studyplanner.model.Calendar
import scalafx.event.ActionEvent
import scalafx.scene.control.Label
import scalafx.scene.image.{Image, ImageView}
import scalafx.scene.layout.{AnchorPane, GridPane}
import scalafxml.core.macros.sfxml

@sfxml
class DashboardViewController(
                               private val calendarGrid: GridPane,
                               private val monthLabel: Label,
                               private val yearLabel: Label,
                               private val bannerImg: ImageView,
                               private val leftButtonImg: ImageView,
                               private val rightButtonImg: ImageView,
                               private val refreshButtonImg: ImageView,
                               private val mainContent: AnchorPane,
                               private val dashboardLabel: Label
                             ) {
  private val calendar = new Calendar(calendarGrid, monthLabel, yearLabel)

  def initialize(): Unit = {
    setImage(bannerImg, "images/lofibg.jpg")
    loadButtonImages()
    calendar.drawGrid()
  }

  // Helper method to set an image to an ImageView
  private def setImage(imageView: ImageView, imageUrl: String): Unit = {
    val image = new Image(imageUrl)
    imageView.setImage(image)
  }

  // Refactor to use the helper method for button images
  def loadButtonImages(): Unit = {
    setImage(leftButtonImg, "images/left-arrow.png")
    setImage(rightButtonImg, "images/right-arrow.png")
    setImage(refreshButtonImg, "images/refresh.png")
  }

  def refreshCalendar(): Unit = {
    calendar.drawGrid()
  }

  def showEvents(action: ActionEvent): Unit = {
    MainApp.showEventsViewDialog()
  }

  def prevMonth(action: ActionEvent): Unit = {
    calendar.prevMonth()
  }

  def nextMonth(action: ActionEvent): Unit = {
    calendar.nextMonth()
  }
}