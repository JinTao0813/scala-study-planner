package jt.studyplanner.model

import scalafx.beans.property.{ObjectProperty, StringProperty}
import scalafx.collections.ObservableBuffer

class Subject(
               val subjectNameS: String,
               val chaptersS: Seq[Chapter],
               val assignmentsS: Seq[Assignment],
               val profNameS: String,
               val profEmailS: String
             ) {
  var subjectName = new StringProperty(subjectNameS)
  var chapters = ObjectProperty(ObservableBuffer(chaptersS: _*))
  var assignments = ObjectProperty(ObservableBuffer(assignmentsS: _*))
  var profName = new StringProperty(profNameS)
  var profEmail = new StringProperty(profEmailS)
}