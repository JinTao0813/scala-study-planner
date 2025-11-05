package jt.studyplanner.model

import scalafx.beans.property.StringProperty

class Question(
                val questionTextS: String,
                val answerTextS: String,
                val chapterS: String
              ) {
  var questionText = new StringProperty(questionTextS)
  var answerText = new StringProperty(answerTextS)
  var chapter = new StringProperty(chapterS)
}