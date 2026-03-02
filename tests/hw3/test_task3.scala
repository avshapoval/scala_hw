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

object TestTask3 extends App {
  import Validator._
  import ValidatorSyntax._

  def check[T](value: T)(implicit v: Validator[T]): Unit = {
    if (v.validate(value)) println("OK") else println("Error")
  }

  println("Task 3 - Validator typeclass:")
  check("hello")
  check("")
  check(42)
  check(-5)

  assert("test".isValid == true)
  assert("".isValid == false)
  assert(10.isValid == true)
  assert((-3).isValid == false)
  
  println("✓ Task 3 passed")
}
