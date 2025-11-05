package jt.studyplanner.model

import scalafx.beans.property.{ObjectProperty, StringProperty}

import java.time.LocalDate

class Assignment(
                  val assignmentNameS: String,
                  val progressS: String,
                  val dueDateS: LocalDate
                ) {
  var assignmentName = new StringProperty(assignmentNameS)
  var progress = new StringProperty(progressS)
  var dueDate = ObjectProperty(dueDateS)
}
