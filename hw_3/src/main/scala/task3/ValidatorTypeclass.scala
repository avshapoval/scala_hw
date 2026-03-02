package task3

trait Validator[T] {
  def validate(value: T): Boolean
}

object Validator {
  implicit val stringValidator: Validator[String] = new Validator[String] {
    def validate(value: String): Boolean = value.nonEmpty
  }

  implicit val intValidator: Validator[Int] = new Validator[Int] {
    def validate(value: Int): Boolean = value > 0
  }
}

object ValidatorSyntax {
  implicit class ValidatorOps[T](value: T) {
    def isValid(implicit v: Validator[T]): Boolean = v.validate(value)
  }
}

object ValidatorApp extends App {
  import Validator._
  import ValidatorSyntax._

  def check[T](value: T)(implicit v: Validator[T]): Unit = {
    if (v.validate(value)) println("OK") else println("Error")
  }

  check("hello")
  check("")
  check(42)
  check(-5)

  println("test".isValid)
  println("".isValid)
  println(10.isValid)
  println((-3).isValid)
}
