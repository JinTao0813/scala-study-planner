package jt.studyplanner.util

import java.time.{LocalDate, LocalTime}
import java.time.format.{DateTimeFormatter, DateTimeParseException}
import java.util.Locale

object DateUtil {
  // Existing Date formatter patterns
  val MONTH_PATTERN = "MMMM"
  val YEAR_PATTERN = "yyyy"

  // Existing Date formatters for month and year
  val MONTH_FORMATTER: DateTimeFormatter = DateTimeFormatter.ofPattern(MONTH_PATTERN, Locale.ENGLISH)
  val YEAR_FORMATTER: DateTimeFormatter = DateTimeFormatter.ofPattern(YEAR_PATTERN)

  // New Date formatter patterns
  val DATE_PATTERN = "yyyy-MM-dd"
  val TIME_PATTERN = "HH:mm"

  // New Date and Time formatters
  val DATE_FORMATTER: DateTimeFormatter = DateTimeFormatter.ofPattern(DATE_PATTERN)
  val TIME_FORMATTER: DateTimeFormatter = DateTimeFormatter.ofPattern(TIME_PATTERN)
  val DATETIME_FORMATTER: DateTimeFormatter = DateTimeFormatter.ofPattern(s"$DATE_PATTERN $TIME_PATTERN")

  // Existing implicit class to format LocalDate objects
  implicit class DateFormatter(val date: LocalDate) {
    def asMonthString: String = {
      if (date == null) null
      else MONTH_FORMATTER.format(date)
    }

    def asYearString: String = {
      if (date == null) null
      else YEAR_FORMATTER.format(date)
    }
  }

  // New implicit class to format LocalDate and LocalTime objects
  implicit class DateAndTimeFormatter(val date: LocalDate) {
    def asString: String = {
      if (date == null) null
      else DATE_FORMATTER.format(date)
    }
  }

  implicit class TimeFormatter(val time: LocalTime) {
    def asString: String = {
      if (time == null) null
      else TIME_FORMATTER.format(time)
    }
  }

  // Existing implicit class to parse String objects into LocalDate
  implicit class StringFormatter(val data: String) {
    def parseLocalDate(pattern: String): LocalDate = {
      val formatter = DateTimeFormatter.ofPattern(pattern)
      try {
        LocalDate.parse(data, formatter)
      } catch {
        case _: DateTimeParseException => null
      }
    }

    def isValid(pattern: String): Boolean = {
      parseLocalDate(pattern) != null
    }

    // New methods to parse String into LocalDate and LocalTime using default patterns
    def parseLocalDate: LocalDate = {
      try {
        LocalDate.parse(data, DATE_FORMATTER)
      } catch {
        case _: DateTimeParseException => null
      }
    }

    def parseLocalTime: LocalTime = {
      try {
        LocalTime.parse(data, TIME_FORMATTER)
      } catch {
        case _: DateTimeParseException => null
      }
    }

    def isValidDate: Boolean = parseLocalDate != null

    def isValidTime: Boolean = parseLocalTime != null
  }
}
