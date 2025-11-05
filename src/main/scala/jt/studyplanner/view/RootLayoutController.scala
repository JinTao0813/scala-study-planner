package jt.studyplanner.view

import javafx.{scene => jfxs}
import jt.studyplanner.MainApp.cssResource
import jt.studyplanner.util.ClockUtil
import scalafx.Includes._
import scalafx.application.Platform
import scalafx.scene.control.{Button, Label, TextField}
import scalafx.scene.image.{Image, ImageView}
import scalafx.scene.layout.AnchorPane
import scalafx.scene.media.{Media, MediaPlayer}
import scalafxml.core.macros.sfxml
import scalafxml.core.{FXMLLoader, NoDependencyResolver}

import java.io.File
import scala.concurrent.ExecutionContext.Implicits.global
import scala.concurrent.Future
import scala.util.{Failure, Success, Try}


@sfxml
class RootLayoutController(
                            private val sideMenu: AnchorPane,
                            private val mainContent: AnchorPane,
                            private val usernameLabel: Label,
                            private var clockLabel: Label,
                            private val hoursField: TextField,
                            private val minutesField: TextField,
                            private val countdownLabel: Label,
                            private val startButton: Button,
                            private val resetButton: Button,
                            private val dashboardButton: Button,
                            private val curriculumButton: Button,
                            private val revisionButton: Button,
                            private val logsButton: Button,
                            private val dashboardImg: ImageView,
                            private val curriculumImg: ImageView,
                            private val revisionImg: ImageView,
                            private val logsImg: ImageView
                          ) {

  sideMenu.styleClass.add("pane")
  mainContent.styleClass.add("pane")

  @volatile private var countdownTimeInSeconds: Long = 0
  @volatile private var isCountingDown: Boolean = false

  private var mediaPlayer: Option[MediaPlayer] = None

  def initialize(): Unit = {
    startClock()
    loadButtonImages()
  }

  // Generic method to load a view
  private def loadView[T](fxmlFileName: String, initializeController: T => Unit): Unit = {
    val resource = getClass.getResource(fxmlFileName)
    val loader = new FXMLLoader(resource, NoDependencyResolver)
    loader.load()
    val view = loader.getRoot[jfxs.layout.AnchorPane]
    view.stylesheets = List(cssResource.toExternalForm)
    val controller = loader.getController[T]
    setMainContent(view)
    initializeController(controller)
  }

  // Specific methods for loading views using the generic method
  def loadDashboard(): Unit = {
    loadView[DashboardViewController#Controller]("DashboardView.fxml", _.initialize())
    highlightActiveButton(dashboardButton)
  }

  def loadCurriculum(): Unit = {
    loadView[CurriculumViewController#Controller]("CurriculumView.fxml", _.loadSubjectTiles())
    highlightActiveButton(curriculumButton)
  }

  def loadRevision(): Unit = {
    loadView[RevisionViewController#Controller]("RevisionView.fxml", _.initialize())
    highlightActiveButton(revisionButton)
  }

  def loadLogs(): Unit = {
    loadView[LogsViewController#Controller]("LogsView.fxml", _.initialize())
    highlightActiveButton(logsButton)
  }

  private def setMainContent(content: jfxs.Parent): Unit = {
    mainContent.getChildren.clear()
    mainContent.getChildren.add(content)
  }

  // Refactor image loading to reduce duplication
  private def loadButtonImages(): Unit = {
    loadImage("images/dashboard.png", dashboardImg)
    loadImage("images/curriculum.png", curriculumImg)
    loadImage("images/revision.png", revisionImg)
    loadImage("images/logs.png", logsImg)
  }

  private def loadImage(imageUrl: String, imageView: ImageView): Unit = {
    val image = new Image(imageUrl)
    imageView.setImage(image)
  }

  // Highlight the active button
  private def highlightActiveButton(activeButton: Button): Unit = {
    val buttons = Seq(dashboardButton, curriculumButton, revisionButton, logsButton)
    buttons.foreach(_.getStyleClass.remove("active"))
    activeButton.getStyleClass.add("active")
  }

  def setUsername(username: String): Unit = {
    usernameLabel.setText(username)
  }

  def startClock(): Unit = {
    Future {
      while (true) {
        Platform.runLater {
          clockLabel.text = ClockUtil.getCurrentFormattedTime
        }
        Thread.sleep(1000)
      }
    }
  }

  def handleStartTimer(): Unit = {
    if (!isCountingDown) {
      val hours = safeToInt(hoursField.text.value).getOrElse(0)
      val minutes = safeToInt(minutesField.text.value).getOrElse(0)
      countdownTimeInSeconds = hours * 3600 + minutes * 60

      if (countdownTimeInSeconds > 0) {
        isCountingDown = true
        startCountdown()
      }
    }
  }

  private def startCountdown(): Unit = {
    Future {
      while (countdownTimeInSeconds > 0 && isCountingDown) {
        Platform.runLater {
          val hours = countdownTimeInSeconds / 3600
          val minutes = (countdownTimeInSeconds % 3600) / 60
          val seconds = countdownTimeInSeconds % 60
          countdownLabel.text = f"$hours%02d:$minutes%02d:$seconds%02d"
        }
        Thread.sleep(1000)
        countdownTimeInSeconds -= 1
      }
      if (countdownTimeInSeconds == 0) {
        isCountingDown = false
        Platform.runLater {
          countdownLabel.text = "Time's up!"
          playAudioInLoop("src/main/resources/sounds/times_up.wav")
        }
      }
    }
  }

  def handleResetTimer(): Unit = {
    isCountingDown = false
    countdownTimeInSeconds = 0
    stopAudio()
    Platform.runLater {
      countdownLabel.text = "00:00:00"
      hoursField.text = ""
      minutesField.text = ""
    }
  }

  private def safeToInt(str: String): Option[Int] = {
    Try(str.toInt) match {
      case Success(value) => Some(value)
      case Failure(_) => None
    }
  }

  def playAudioInLoop(filePath: String): Unit = {
    val file = new File(filePath)
    val media = new Media(file.toURI.toString)
    val player = new MediaPlayer(media)
    player.setCycleCount(MediaPlayer.Indefinite)
    player.play()
    mediaPlayer = Some(player)
  }

  def stopAudio(): Unit = {
    mediaPlayer.foreach { player =>
      player.stop()
      player.dispose()
    }
    mediaPlayer = None
  }
}
