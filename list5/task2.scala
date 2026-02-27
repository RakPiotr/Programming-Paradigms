object task2 {
  def main(args: Array[String]): Unit = {
    print("Enter an integer: ")
    val n = scala.io.StdIn.readInt()

    if (n % 2 == 0)
      println(s"$n is even")
    else
      println(s"$n is odd")
  }
}