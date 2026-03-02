object TestTask1 extends App {
  def fibonacci: LazyList[BigInt] = {
    def fib(a: BigInt, b: BigInt): LazyList[BigInt] = 
      a #:: fib(b, a + b)
    fib(0, 1)
  }

  val result = fibonacci
    .filter(_ % 3 == 0)
    .take(10)
    .toVector

  println("Task 1 - First 10 Fibonacci numbers divisible by 3:")
  println(result)
  assert(result.length == 10)
  assert(result.head == 0)
  println("✓ Task 1 passed")
}
