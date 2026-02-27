object task2 {
  def gcd(a: BigInt, b: BigInt): BigInt = {
    def loop(x: BigInt, y: BigInt): BigInt =
      if (y == 0) x.abs else loop(y, x % y)

    loop(a.abs, b.abs)
  }

  def main(args: Array[String]): Unit = {
    println(gcd(54, 24)) // expected: 6
    println(gcd(-12, 18)) // expected: 6
    println(gcd(0, 7)) // expected: 7
    println(gcd(0, 0)) // expected: 0
    println(gcd(21, 14)) // expected: 7
  }
}