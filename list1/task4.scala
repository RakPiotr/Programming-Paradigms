object task4 extends App {
  @scala.annotation.tailrec // Its just information for compiler that this method is tail reccursive
    // it makes compiler check if the method is written correctly
  def sum(n: Int, acc: Int): Int =
    if (n <= 0) acc else sum(n - 1, acc + n)

  def sum(n: Int): Int = sum(n, 0)

  println(sum(5))
}