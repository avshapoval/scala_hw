package task4

import play.api.libs.json._

case class Product(id: Long, name: String, price: Double, tags: List[String])

object Product {
  implicit val productFormat: Format[Product] = Json.format[Product]
}
