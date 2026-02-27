object task5 {
  sealed trait MyStream[+A] {
    def take(n: Int): MyStream[A] = this match {
      case Empty => Empty
      case _ if n <= 0 => Empty
      case c: Cons[A] => Cons(c.head, c.tail.take(n - 1))
    }

    def map[B](f: A => B): MyStream[B] = this match {
      case Empty => Empty
      case c: Cons[A] =>
        Cons({
          val x = c.head
          println(s"map: f($x)")
          f(x)
        }, c.tail.map(f))
    }
  }

  case object Empty extends MyStream[Nothing]

  final class Cons[+A](hd: => A, tl: => MyStream[A]) extends MyStream[A] {
    lazy val head: A = {
      println(">> head"); hd
    }
    lazy val tail: MyStream[A] = {
      println(">> tail"); tl
    }
  }

  def main(args: Array[String]): Unit = {
    def from(n: Int): MyStream[Int] =
      Cons({
        println(s"gen $n"); n
      }, from(n + 1))

    val naturals = from(1)
    val squares = naturals.map(x => {
      println(s"square($x)"); x * x
    })

    println("take(1):")
    println(squares.take(1))

    println("take(3):")
    println(squares.take(3))

    println("reuse take(2):")
    val first2 = squares.take(2)
    println(first2)
    println(first2)
  }
}