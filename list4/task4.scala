object task4 {
  lazy val squares: LazyList[Int] = LazyList.from(1).map {
    x =>
      println(s"computing $x^2")
      x * x
  }

  def main(args: Array[String]): Unit = {
    println("head:")
    val h1 = squares.head
    println(s"head value = $h1")
    println()

    println("take(3).toList:")
    val first3 = squares.take(3).toList
    println(s"first3 = $first3")
    println()

    println("take(5).toList:")
    val first5 = squares.take(5).toList
    println(s"first5 = $first5")
    println()
  }
}