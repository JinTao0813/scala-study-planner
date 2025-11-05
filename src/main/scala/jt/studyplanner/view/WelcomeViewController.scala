package jt.studyplanner.view

import jt.studyplanner.MainApp
import jt.studyplanner.model.Logs
import scalafx.scene.control.TextField
import scalafxml.core.macros.sfxml

import java.time.LocalDateTime

@sfxml
class WelcomeViewController(
                             private var usernameField: TextField
                           ) {
  def handleSignIn(): Unit = {
    val username = usernameField.getText.trim
    if (username.nonEmpty) {
      val logs = Logs(username, LocalDateTime.now)
      logs.save()
      MainApp.syncLogsData()
      // Transition to the main scene
      MainApp.showRootLayout(username)
    } else {
      // Optionally, you can show an alert if the username is empty
      println("Username cannot be empty!")
    }
  }
}
