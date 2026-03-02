package task4

import org.scalatest.flatspec.AnyFlatSpec
import org.scalatest.matchers.should.Matchers
import play.api.libs.json._

class ProductJsonTest extends AnyFlatSpec with Matchers {

  "Product JSON serialization" should "deserialize, modify and serialize back" in {
    val jsonStr = """{"id": 1, "name": "Laptop", "price": 999.99, "tags": ["tech", "work"]}"""
    
    val product = Json.parse(jsonStr).as[Product]
    
    val updatedProduct = product.copy(price = product.price * 1.1)
    
    val resultJson = Json.toJson(updatedProduct).toString()
    
    updatedProduct.price shouldBe 1099.989 +- 0.001
    resultJson should include("1099.989")
  }
}
