object task1 {
  def describeList(list: List[Any]): String = list match {
    case Nil => "empty"
    case _ :: Nil => "single"
    case _ => "long"
  }

  def main(args: Array[String]): Unit = {
    println(describeList(Nil)) // expected: empty
    println(describeList(List(42))) // expected: single
    println(describeList(List("a", "b"))) // expected: long
    println(describeList(List(1, 2, 3, 4))) // expected: long
    println(describeList(List("x"))) // expected: single
    println(describeList(List("y", "z"))) // expected: long
  }
}