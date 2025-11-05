package jt.studyplanner.model

import scalafx.beans.property.ObjectProperty
import scalafx.collections.ObservableBuffer

class Curriculum(
                  val subjectsS: Seq[Subject]
                ) {
  var subjects = ObjectProperty(ObservableBuffer(subjectsS: _*))
}
