package jt.studyplanner.model

import scalafx.animation.{ParallelTransition, RotateTransition}
import scalafx.scene.control.Label
import scalafx.scene.layout.StackPane
import scalafx.util.Duration

class Flashcard(
                 flashcardPane: StackPane,
                 flashcardFrontLabel: Label,
                 flashcardBackLabel: Label
               ) {

  private var isFlipped: Boolean = false

  def animateFlashcardRotation(): Unit = {
    val rotationDuration = Duration(600)

    val rotateX = new RotateTransition {
      node = flashcardPane
      axis = scalafx.scene.transform.Rotate.XAxis
      fromAngle = 0
      toAngle = 360
      duration = rotationDuration
    }

    val rotateY = new RotateTransition {
      node = flashcardPane
      axis = scalafx.scene.transform.Rotate.YAxis
      fromAngle = 0
      toAngle = 360
      duration = rotationDuration
    }

    val rotateZ = new RotateTransition {
      node = flashcardPane
      axis = scalafx.scene.transform.Rotate.ZAxis
      fromAngle = 0
      toAngle = 360
      duration = rotationDuration
    }

    val rotationAnimation = new ParallelTransition {
      children = Seq(rotateX, rotateY, rotateZ)
    }

    rotationAnimation.play()
  }

  def resetFlashcard(): Unit = {
    if (isFlipped) {
      flipFlashcard()
    }
  }

  def flipFlashcard(): Unit = {
    val flipDuration = Duration(300)

    val rotateOut = new RotateTransition {
      node = flashcardPane
      axis = scalafx.scene.transform.Rotate.XAxis
      fromAngle = 0
      toAngle = 90
      duration = flipDuration
    }

    val rotateIn = new RotateTransition {
      node = flashcardPane
      axis = scalafx.scene.transform.Rotate.XAxis
      fromAngle = -90
      toAngle = 0
      duration = flipDuration
    }

    rotateOut.onFinished = _ => {
      if (isFlipped) {
        flashcardFrontLabel.setVisible(true)
        flashcardBackLabel.setVisible(false)
      } else {
        flashcardFrontLabel.setVisible(false)
        flashcardBackLabel.setVisible(true)
      }
      isFlipped = !isFlipped
    }

    val flipAnimation = new ParallelTransition {
      children = Seq(rotateOut, rotateIn)
    }

    flipAnimation.play()
  }
}
