package io.micronaut.test.r2dbc

import org.testcontainers.mysql.MySQLContainer

import scala.jdk.CollectionConverters.*

object MySQL:

  private lazy val mysql =
    val container = MySQLContainer("mysql:lts")
    container.start()
    container

  def properties: java.util.Map[String, String] =
    Map(
      "r2dbc.datasources.default.url" -> mysql.getJdbcUrl.replace("jdbc", "r2dbc"),
      "r2dbc.datasources.default.username" -> mysql.getUsername,
      "r2dbc.datasources.default.password" -> mysql.getPassword,
      "r2dbc.datasources.default.dialect" -> "MYSQL"
    ).asJava
