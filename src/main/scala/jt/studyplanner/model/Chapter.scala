package jt.studyplanner.model

import scalafx.beans.property.{ObjectProperty, StringProperty}
import scalafx.collections.ObservableBuffer

class Chapter(
               val chapterNameS: String,
               val questionsS: Seq[Question]
             ) {
  var chapterName = new StringProperty(chapterNameS)
  var questions = ObjectProperty(ObservableBuffer(questionsS: _*))
}
