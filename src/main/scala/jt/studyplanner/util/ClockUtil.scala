package jt.studyplanner.util

import java.time.LocalTime
import java.time.format.DateTimeFormatter

object ClockUtil {
  // Define a formatter for HH-mm-ss format
  private val timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss a")

  // Method to get the current time formatted as HH-mm-ss
  def getCurrentFormattedTime: String = {
    LocalTime.now().format(timeFormatter)
  }
}