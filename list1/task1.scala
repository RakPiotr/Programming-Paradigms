object task1 extends App {
  def sumList(numbers: List[Int]): Int = {
    var s = 0
    for (n <- numbers) s += n
    s
  }

  println(sumList(List(1,2,3,4,5)))
}