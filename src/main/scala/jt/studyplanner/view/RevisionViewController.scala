package jt.studyplanner.view

import jt.studyplanner.MainApp
import jt.studyplanner.model.{Flashcard, Question, Subject}
import scalafx.Includes._
import scalafx.collections.ObservableBuffer
import scalafx.scene.control.{Button, ComboBox, Label}
import scalafx.scene.input.MouseEvent
import scalafx.scene.layout.StackPane
import scalafxml.core.macros.sfxml

@sfxml
class RevisionViewController(
                              private val subjectComboBox: ComboBox[String],
                              private val chapterComboBox: ComboBox[String],
                              private val flashcardPane: StackPane,
                              private val flashcardFrontLabel: Label,
                              private val flashcardBackLabel: Label,
                              private val revisionTrackerLabel1: Label,
                              private val loadQuestionsButton: Button,
                              private val showRevisionEditDialogButton: Button,
                              private val showPreviousQuestionButton: Button,
                              private val showNextQuestionButton: Button
                            ) {
  private val flashcard = new Flashcard(flashcardPane, flashcardFrontLabel, flashcardBackLabel)
  private var subjects: ObservableBuffer[Subject] = ObservableBuffer.empty
  private var currentQuestions: ObservableBuffer[Question] = ObservableBuffer.empty
  private var currentIndex: Int = 0

  def initialize(): Unit = {
    subjects = MainApp.subjectData
    subjectComboBox.items = subjects.map(_.subjectName.value)
    subjectComboBox.onAction = _ => updateChapters(subjectComboBox.getValue)

    flashcardPane.onMouseClicked = (event: MouseEvent) => {
      flashcard.flipFlashcard()
    }
  }

  private def updateChapters(selectedSubjectName: String): Unit = {
    val selectedSubject = subjects.find(_.subjectName.value == selectedSubjectName)
    chapterComboBox.items = selectedSubject match {
      case Some(subject) => subject.chapters.value.map(_.chapterName.value)
      case None => ObservableBuffer.empty[String]
    }
  }

  def loadQuestions(): Unit = {
    val selectedSubject = subjects.find(_.subjectName.value == subjectComboBox.getValue)
    val selectedChapter = selectedSubject.flatMap(subject =>
      subject.chapters.value.find(_.chapterName.value == chapterComboBox.getValue)
    )

    selectedChapter match {
      case Some(chapter) =>
        currentQuestions = chapter.questions.value
        currentIndex = 0
        if (currentQuestions.nonEmpty) {
          updateFlashcard()
        }
      case None =>
        currentQuestions.clear()
        flashcardFrontLabel.text = "No questions available."
        flashcardBackLabel.text = ""
        revisionTrackerLabel1.text = ""
    }
  }

  def showPreviousQuestion(): Unit = {
    if (currentIndex > 0) {
      currentIndex -= 1
      flashcard.resetFlashcard()
      flashcard.animateFlashcardRotation()
      updateFlashcard()
    }
  }

  private def updateFlashcard(): Unit = {
    val currentQuestion = currentQuestions(currentIndex)
    flashcardFrontLabel.text = currentQuestion.questionText.value
    flashcardBackLabel.text = currentQuestion.answerText.value
    revisionTrackerLabel1.text = s"Question ${currentIndex + 1} of ${currentQuestions.size}"
  }

  def showNextQuestion(): Unit = {
    if (currentIndex < currentQuestions.size - 1) {
      currentIndex += 1
      flashcard.resetFlashcard()
      flashcard.animateFlashcardRotation()
      updateFlashcard()
    }
  }

  def showRevisionEditDialog(): Unit = {
    MainApp.showRevisionEditDialog()
  }
}
