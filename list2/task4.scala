object task4 {
  def romanToInt(s: String): Int = {
    val v = Map('I' -> 1, 'V' -> 5, 'X' -> 10, 'L' -> 50, 'C' -> 100, 'D' -> 500, 'M' -> 1000)
    
    def loop(i: Int, acc: Int): Int = {
      if (i >= s.length) acc
      else {
        val cur = v(s(i))
        if (i + 1 < s.length && cur < v(s(i + 1))) loop(i + 1, acc - cur)
        else loop(i + 1, acc + cur)
      }
    }

    loop(0, 0)
  }

  def main(args: Array[String]): Unit = {
    print(romanToInt("VIII"))
  }
}