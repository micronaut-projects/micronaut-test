package example.micronaut.entities

import jakarta.persistence.{Column, Entity, Id, Table}

import scala.annotation.meta.field

@Entity
@Table(name = "products")
class Product(
  @(Id @field) var id: java.lang.Long,
  @(Column @field)(nullable = false) var code: String,
  @(Column @field)(nullable = false) var name: String
):
  def this() = this(null, null, null)
