object test {
  def splitOddEven(nums: List[Int]): (List[Int], List[Int]) = {
    def loop(lst: List[Int], odds: List[Int], evens: List[Int]): (List[Int], List[Int]) = lst match {
      case Nil => (odds.reverse, evens.reverse)
      case head :: tail =>
        if (head % 2 != 0)
          loop(tail, head :: odds, evens)
        else
          loop(tail, odds, head :: evens)
    }

    loop(nums, Nil, Nil)
  }

  def main(args: Array[String]): Unit = {
    val numbers = List(1, 2, 3, 4, 5, 6)
    val (odds, evens) = splitOddEven(numbers)
    println(s"Odd numbers: $odds")
    println(s"Even numbers: $evens")
  }
}