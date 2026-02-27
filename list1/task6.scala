object task6 extends App {

  def reverse[A](xs: List[A]): List[A] = {
    @scala.annotation.tailrec
    def loop(rest: List[A], acc: List[A]): List[A] = rest match {
      case Nil => acc
      case h :: t => loop(t, h :: acc)
    }
    loop(xs, Nil)
  }

  println(reverse(List(1, 2, 3, 4, 5)))
}