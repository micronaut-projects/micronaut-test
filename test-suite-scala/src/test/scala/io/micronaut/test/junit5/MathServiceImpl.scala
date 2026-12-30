package io.micronaut.test.junit5

import jakarta.inject.Singleton

@Singleton
class MathServiceImpl extends MathService:
  override def compute(num: Int): Int = num * 4
