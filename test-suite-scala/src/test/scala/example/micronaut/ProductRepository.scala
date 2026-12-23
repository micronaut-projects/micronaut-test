package example.micronaut

import example.micronaut.entities.Product
import io.micronaut.data.annotation.Repository
import io.micronaut.data.jpa.repository.JpaRepository

@Repository
trait ProductRepository extends JpaRepository[Product, java.lang.Long]
