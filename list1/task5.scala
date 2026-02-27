object task5 extends App {
  def factorial(n: Int): Int = n match {
    case 0 => 1
    case _ => n * factorial(n-1)
  }

  @scala.annotation.tailrec
  def factorialTR(n: Int, acc: Int): Int =
    if (n <= 1) acc else factorialTR(n-1, acc*n)

  def factorialTR(n: Int): Int = factorialTR(n, 1)


  println(factorialTR(4))
}