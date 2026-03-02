import play.api.libs.json._

case class Product(id: Long, name: String, price: Double, tags: List[String])

object Product {
  implicit val productFormat: Format[Product] = Json.format[Product]
}

object TestTask4 extends App {
  println("Task 4 - JSON serialization:")
  
  val jsonStr = """{"id": 1, "name": "Laptop", "price": 999.99, "tags": ["tech", "work"]}"""
  
  val product = Json.parse(jsonStr).as[Product]
  println(s"Deserialized: $product")
  
  val updatedProduct = product.copy(price = product.price * 1.1)
  println(s"Updated price: ${updatedProduct.price}")
  
  val resultJson = Json.toJson(updatedProduct).toString()
  println(s"Serialized: $resultJson")
  
  assert(math.abs(updatedProduct.price - 1099.989) < 0.001)
  assert(resultJson.contains("1099.989"))
  
  println("✓ Task 4 passed")
}
