package io.micronaut.test.junit5.lifecycle

import jakarta.persistence.{Entity, GeneratedValue, Id}

import scala.annotation.meta.field

@Entity
class Book(var title: String):

  @(Id @field)
  @(GeneratedValue @field)
  var id: java.lang.Long = null

  def this() = this(null)
