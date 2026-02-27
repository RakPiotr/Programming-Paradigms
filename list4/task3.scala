object task3 {
  def flatten(xs: List[Any]): List[Any] = xs match {
    case Nil => Nil
    case (h: List[_]) :: t => flatten(h.asInstanceOf[List[Any]]) ::: flatten(t)
    case h :: t => h :: flatten(t)
  }

  def main(args: Array[String]): Unit = {
    println(flatten(Nil)) // expected: List()
    println(flatten(List(1, 2, 3))) // expected: List(1, 2, 3)
    println(flatten(List(1, List(2, 3), 4))) // expected: List(1, 2, 3, 4)
    println(flatten(List(List(1, List(2)), 3, List(4)))) // expected: List(1, 2, 3, 4)
    println(flatten(List(List(List(1)), List(List(2))))) // expected: List(1, 2)
    println(flatten(List("a", List("b", List("c")), 1))) // expected: List(a, b, c, 1)
  }
}