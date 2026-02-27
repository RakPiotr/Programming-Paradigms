object task2 {
  trait Expr

  case class Num(n: Int) extends Expr

  case class Add(l: Expr, r: Expr) extends Expr

  case class Mul(l: Expr, r: Expr) extends Expr

  def eval(e: Expr): Int = e match {
    case Num(n) => n
    case Add(l, r) => eval(l) + eval(r)
    case Mul(l, r) => eval(l) * eval(r)
  }

    def main(args: Array[String]): Unit = {
      print(eval(Add(Num(2), Mul(Num(3), Num(4)))))
    }
}