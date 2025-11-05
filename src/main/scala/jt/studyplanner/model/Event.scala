package jt.studyplanner.model

import scalafx.beans.property.{ObjectProperty, StringProperty}

import java.time.{LocalDate, LocalTime}


class Event(
             val titleS: String,
             val descriptionS: String,
             val dateS: LocalDate,
             val startTimeS: LocalTime,
             val endTimeS: LocalTime,
             val locationS: String
           ) {
  var title = new StringProperty(titleS)
  var description = new StringProperty(descriptionS)
  var date = ObjectProperty(dateS)
  var startTime = ObjectProperty(startTimeS)
  var endTime = ObjectProperty(endTimeS)
  var location = new StringProperty(locationS)
}
