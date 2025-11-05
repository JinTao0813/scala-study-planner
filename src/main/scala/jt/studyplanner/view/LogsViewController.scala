package jt.studyplanner.view

import jt.studyplanner.MainApp
import jt.studyplanner.model.Logs
import jt.studyplanner.util.DateUtil
import scalafx.beans.property.StringProperty
import scalafx.scene.control.{TableColumn, TableView}
import scalafxml.core.macros.sfxml

@sfxml
class LogsViewController(
                          private val logsTable: TableView[Logs], // Reference to the TableView
                          private val usernameColumn: TableColumn[Logs, String], // Reference to the Username column
                          private val timeColumn: TableColumn[Logs, String] // Reference to the Time Logged In column
                        ) {


  // Initialize method to set up the TableView
  def initialize(): Unit = {
    logsTable.items = MainApp.logsData
    // Set the cell value factories for the columns
    usernameColumn.cellValueFactory = _.value.username
    timeColumn.cellValueFactory = { data =>
      StringProperty(data.value.loginTime.value.format(DateUtil.DATETIME_FORMATTER))
    }
  }
}
