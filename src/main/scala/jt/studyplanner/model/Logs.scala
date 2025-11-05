package jt.studyplanner.model

import jt.studyplanner.util.Database
import scalafx.beans.property.{ObjectProperty, StringProperty}
import scalikejdbc.{DB, scalikejdbcSQLInterpolationImplicitDef}

import java.time.LocalDateTime
import scala.util.Try


class Logs(val usernameS: String, val loginTimeL: LocalDateTime) extends Database {
  var username = new StringProperty(usernameS)
  var loginTime = ObjectProperty[LocalDateTime](loginTimeL)

  def this() = this(null, null)

  def save(): Try[Int] = {
    Try(DB autoCommit { implicit session =>
      sql"""
					insert into logs (username, loginTime) values
						(${username.value}, ${loginTime.value.toString})
				""".update.apply()
    })
  }

}

object Logs extends Database {
  def initializeTable() = {
    DB autoCommit { implicit session =>
      sql"""
			create table logs (
			  id int not null GENERATED ALWAYS AS IDENTITY (START WITH 1, INCREMENT BY 1),
			  username varchar(64),
			  loginTime varchar(64)
			)
			""".execute.apply()
    }
  }

  def getAllLogs: List[Logs] = {
    DB readOnly { implicit session =>
      sql"select * from logs".map(rs => Logs(rs.string("username"),
        LocalDateTime.parse(rs.string("loginTime")))).list.apply()
    }
  }

  def apply(
             usernameS: String,
             loginTimeL: LocalDateTime
           ): Logs = {

    new Logs(usernameS, loginTimeL)
  }
}

