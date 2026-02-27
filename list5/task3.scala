object task3 {
  def power(x: Int, exp: Int): Int = {
    var result = 1
    var i = 0

    while (i < exp) {
      result *= x
      i += 1
    }

    result
  }

  def main(args: Array[String]): Unit = {
    print("Enter base (x): ")
    val x = scala.io.StdIn.readInt()

    print("Enter exponent (exp): ")
    val exp = scala.io.StdIn.readInt()

    println(s"$x ^ $exp = ${power(x, exp)}")
  }
}