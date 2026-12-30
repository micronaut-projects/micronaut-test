package io.micronaut.test.junit5.lifecycle

import jakarta.inject.Singleton

@Singleton
class OrderService:
  def place(item: String): String = s"placed $item"
  def cancel(item: String): String = s"cancelled $item"
