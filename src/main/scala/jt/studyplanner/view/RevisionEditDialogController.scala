package jt.studyplanner.view

import jt.studyplanner.MainApp
import jt.studyplanner.model.{Question, Subject}
import scalafx.Includes._
import scalafx.collections.ObservableBuffer
import scalafx.scene.control._
import scalafxml.core.macros.sfxml

@sfxml
class RevisionEditDialogController(
                                    // ComboBoxes for selecting Subject and Chapter
                                    private val subjectComboBox: ComboBox[String],
                                    private val chapterComboBox: ComboBox[String],

                                    // ListView to display the list of questions
                                    private val questionsListView: ListView[String],

                                    // TextAreas for editing the question and answer
                                    private val questionTextArea: TextArea,
                                    private val answerTextArea: TextArea,

                                    // Buttons for content management
                                    private val addNewQuestionButton: Button,
                                    private val saveButton: Button,
                                    private val deleteButton: Button,
                                    private val closeButton: Button
                                  ) {
  // Assuming subjects is available here, replace with actual data source
  private var subjects: ObservableBuffer[Subject] = ObservableBuffer.empty

  // Initialize the controller
  def initialize(): Unit = {
    subjects = MainApp.subjectData
    // Populate the subjectComboBox with subject names
    subjectComboBox.items = subjects.map(_.subjectName.value)

    // Handle subject selection
    subjectComboBox.onAction = _ => handleSubjectSelection()

    // Handle chapter selection
    chapterComboBox.onAction = _ => handleChapterSelection()
  }

  initialize()

  // Method to handle selection of a subject
  def handleSubjectSelection(): Unit = {
    // Get selected subject name
    val selectedSubjectName = subjectComboBox.getValue

    // Find the selected subject
    val selectedSubject = subjects.find(_.subjectName.value == selectedSubjectName)

    selectedSubject match {
      case Some(subject) =>
        // Update chapterComboBox with chapters from the selected subject
        chapterComboBox.items = subject.chapters.value.map(_.chapterName.value)

        // Clear the questions ListView
        questionsListView.items = ObservableBuffer.empty[String]

        // Clear text areas
        questionTextArea.text = ""
        answerTextArea.text = ""

      case None =>
        // Handle case where the subject is not found
        chapterComboBox.items = ObservableBuffer.empty[String]
        questionsListView.items = ObservableBuffer.empty[String]
        questionTextArea.text = ""
        answerTextArea.text = ""
    }
  }

  // Method to handle selection of a chapter
  def handleChapterSelection(): Unit = {
    // Get selected subject name and chapter name
    val selectedSubjectName = subjectComboBox.getValue
    val selectedChapterName = chapterComboBox.getValue

    // Find the selected subject
    val selectedSubject = subjects.find(_.subjectName.value == selectedSubjectName)

    selectedSubject match {
      case Some(subject) =>
        // Find the selected chapter in the subject
        val selectedChapter = subject.chapters.value.find(_.chapterName.value == selectedChapterName)

        selectedChapter match {
          case Some(chapter) =>
            // Update questionsListView with questions from the selected chapter
            questionsListView.items = chapter.questions.value.map(_.questionText.value)

            // Clear text areas
            questionTextArea.text = ""
            answerTextArea.text = ""

            // Handle question selection in the list view
            questionsListView.onMouseClicked = e => {
              if (e.getClickCount == 1) {
                val selectedQuestionText = questionsListView.getSelectionModel.getSelectedItem
                val selectedQuestion = chapter.questions.value.find(_.questionText.value == selectedQuestionText)

                selectedQuestion match {
                  case Some(question) =>
                    // Populate text areas with selected question and answer
                    questionTextArea.text = question.questionText.value
                    answerTextArea.text = question.answerText.value
                  case None =>
                    // Handle case where the question is not found
                    questionTextArea.text = ""
                    answerTextArea.text = ""
                }
              }
            }

          case None =>
            // Handle case where the subject is not found
            questionsListView.items = ObservableBuffer.empty[String]
            questionTextArea.text = ""
            answerTextArea.text = ""
        }
    }
  }

  // Method to handle adding a new question
  def handleAddNewQuestion(): Unit = {
    // Get the selected subject and chapter
    val selectedSubjectName = subjectComboBox.getValue
    val selectedChapterName = chapterComboBox.getValue

    // Find the selected subject
    val selectedSubject = subjects.find(_.subjectName.value == selectedSubjectName)

    selectedSubject match {
      case Some(subject) =>
        // Find the selected chapter in the subject
        val selectedChapter = subject.chapters.value.find(_.chapterName.value == selectedChapterName)

        selectedChapter match {
          case Some(chapter) =>
            // Get the question and answer from the text areas
            val newQuestionText = questionTextArea.text.value.trim
            val newAnswerText = answerTextArea.text.value.trim

            // Ensure that the question and answer are not empty
            if (newQuestionText.nonEmpty && newAnswerText.nonEmpty) {
              // Create a new Question object
              val newQuestion = new Question(
                questionTextS = newQuestionText,
                answerTextS = newAnswerText,
                chapterS = selectedChapterName
              )

              // Add the new Question to the chapter
              chapter.questions.value += newQuestion

              // Update the questions ListView to include the new question
              questionsListView.items = chapter.questions.value.map(_.questionText.value)

              // Clear the text areas after adding the question
              questionTextArea.text = ""
              answerTextArea.text = ""
            } else {
              // Show an alert or message to inform the user to enter both question and answer
              println("Please enter both a question and an answer.")
            }

          case None =>
            // Handle case where the chapter is not found
            println(s"Chapter '$selectedChapterName' not found.")
        }

      case None =>
        // Handle case where the subject is not found
        println(s"Subject '$selectedSubjectName' not found.")
    }
  }

  // Method to handle saving the current question/answer
  def handleSave(): Unit = {
    // Get selected subject and chapter
    val selectedSubjectName = subjectComboBox.getValue
    val selectedChapterName = chapterComboBox.getValue

    // Find the selected subject
    val selectedSubject = subjects.find(_.subjectName.value == selectedSubjectName)

    selectedSubject match {
      case Some(subject) =>
        // Find the selected chapter
        val selectedChapter = subject.chapters.value.find(_.chapterName.value == selectedChapterName)

        selectedChapter match {
          case Some(chapter) =>
            // Get the selected question from the ListView
            val selectedQuestionText = questionsListView.getSelectionModel.getSelectedItem
            val selectedQuestion = chapter.questions.value.find(_.questionText.value == selectedQuestionText)

            selectedQuestion match {
              case Some(question) =>
                // Update the question and answer with the values from the text areas
                question.questionText.value = questionTextArea.text.value.trim
                question.answerText.value = answerTextArea.text.value.trim

                // Refresh the ListView to reflect changes
                questionsListView.items = chapter.questions.value.map(_.questionText.value)

              case None =>
                // Handle case where the question is not found
                println("No question selected.")
            }

          case None =>
            // Handle case where the chapter is not found
            println(s"Chapter '$selectedChapterName' not found.")
        }

      case None =>
        // Handle case where the subject is not found
        println(s"Subject '$selectedSubjectName' not found.")
    }
  }

  // Method to handle deleting the selected question
  def handleDelete(): Unit = {
    // Get selected subject and chapter
    val selectedSubjectName = subjectComboBox.getValue
    val selectedChapterName = chapterComboBox.getValue

    // Find the selected subject
    val selectedSubject = subjects.find(_.subjectName.value == selectedSubjectName)

    selectedSubject match {
      case Some(subject) =>
        // Find the selected chapter
        val selectedChapter = subject.chapters.value.find(_.chapterName.value == selectedChapterName)

        selectedChapter match {
          case Some(chapter) =>
            // Get the selected question from the ListView
            val selectedQuestionText = questionsListView.getSelectionModel.getSelectedItem
            val selectedQuestion = chapter.questions.value.find(_.questionText.value == selectedQuestionText)

            selectedQuestion match {
              case Some(question) =>
                // Show a confirmation dialog
                val confirmationAlert = new Alert(Alert.AlertType.Confirmation) {
                  initOwner(MainApp.stage)
                  title = "Delete Confirmation"
                  headerText = "Are you sure you want to delete this question?"
                  contentText = s"Question: ${question.questionText.value}"
                }

                val result = confirmationAlert.showAndWait()

                result match {
                  case Some(ButtonType.OK) =>
                    // Remove the question from the chapter's question list
                    chapter.questions.value -= question

                    // Update the ListView to reflect the changes
                    questionsListView.items = chapter.questions.value.map(_.questionText.value)

                    // Clear the text areas
                    questionTextArea.text = ""
                    answerTextArea.text = ""

                  case _ =>
                  // Do nothing if the user cancels
                }

              case None =>
                // Handle case where the question is not found
                println("No question selected.")
            }

          case None =>
            // Handle case where the chapter is not found
            println(s"Chapter '$selectedChapterName' not found.")
        }

      case None =>
        // Handle case where the subject is not found
        println(s"Subject '$selectedSubjectName' not found.")
    }
  }
}

