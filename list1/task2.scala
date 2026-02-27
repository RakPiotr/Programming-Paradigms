object task2 extends App {
  def sumList(numbers: List[Int]): Int = numbers match{
    case Nil => 0
    case head :: tail => head + sumList(tail)
  }

  println(sumList(List(1,2,3,4,5)))
}