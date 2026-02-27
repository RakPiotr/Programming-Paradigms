object task3 {
  def isPalindrome(s: String): Boolean = {
    val a = s.toLowerCase
    
    def loop(i: Int, j: Int): Boolean = {
      if (i >= j) true
      else if (i < j && !a(i).isLetter) loop(i + 1, j)
      else if (i < j && !a(j).isLetter) loop(i, j - 1)
      else if (a(i) != a(j)) false
      else loop(i + 1, j - 1)
    }

    loop(0, a.length - 1)
  }

  def main(args: Array[String]): Unit = {
    print(isPalindrome("a man, a plan, a canal: Panama"))
  }
}