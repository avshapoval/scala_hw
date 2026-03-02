case class User(id: Int, name: String)
case class Order(userId: Int, amount: Double)

object TestTask2 extends App {
  def findUser(id: Int): Option[User] = {
    if (id > 0) Some(User(id, s"User$id")) else None
  }

  def getActiveOrder(user: User): Option[Order] = {
    if (user.id % 2 == 0) Some(Order(user.id, 600.0)) else Some(Order(user.id, 300.0))
  }

  def calculateDiscount(order: Order): Either[String, Double] = {
    if (order.amount < 500) Left("Слишком маленькая сумма для скидки")
    else Right(order.amount * 0.1)
  }

  def getUserDiscount(userId: Int): Either[String, Double] = {
    val result = for {
      user <- findUser(userId).toRight("Пользователь не найден")
      order <- getActiveOrder(user).toRight("Активный заказ не найден")
      discount <- calculateDiscount(order)
    } yield discount

    result
  }

  println("Task 2 - Food order service:")
  val test1 = getUserDiscount(2)
  println(s"User 2: $test1")
  assert(test1.isRight)
  
  val test2 = getUserDiscount(3)
  println(s"User 3: $test2")
  assert(test2.isLeft)
  
  val test3 = getUserDiscount(-1)
  println(s"User -1: $test3")
  assert(test3.isLeft)
  
  println("✓ Task 2 passed")
}
