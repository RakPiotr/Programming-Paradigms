object task3 {
  def foldWhile(x_sequence: Iterable[Int])(condition: Int => Boolean): Int = {
    def loop(it: Iterator[Int], acc: Int): Int =
      if (!condition(acc) || !it.hasNext) acc
      else loop(it, acc + it.next())

    loop(x_sequence.iterator, 0)
  }

  def main(args: Array[String]): Unit = {
    val numbers = List(10, 25, 40, 30, 50, 5)

    val result = foldWhile(numbers)(_ <= 100)

    println(s"Sum until exceeding 100 = $result")
  }
}