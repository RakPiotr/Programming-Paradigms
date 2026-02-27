object task2 {
  def keep[A](xs: List[A], p: A => Boolean): List[A] =
    xs.foldRight(List[A]()) { (x, acc) =>
      if (p(x)) x :: acc
      else acc
    }

  def main(args: Array[String]): Unit = {
    print(keep(List(1, 2, 3, 4, 5, 6), (x: Int) => x % 2 == 0))
  }
}