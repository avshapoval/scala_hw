package task1

object LazyFibonacci extends App {
  
  def fibonacci: LazyList[BigInt] = {
    def fib(a: BigInt, b: BigInt): LazyList[BigInt] = 
      a #:: fib(b, a + b)
    fib(0, 1)
  }

  val result = fibonacci
    .filter(_ % 3 == 0)
    .take(10)
    .toVector

  println(result)
}
