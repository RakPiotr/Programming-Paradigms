object task1 {
  sealed trait Transport

  case class Car(make: String, seats: Int) extends Transport

  case class Bike(make: String) extends Transport

  case class Bus(make: String, seats: Int) extends Transport

  def capacity(t: Transport): Int = t match {
    case Car(_, seats) => seats
    case Bike(_) => 1
    case Bus(_, seats) => seats
  }

  def main(args: Array[String]): Unit = {
    val t1 = Car("Toyota", 5)
    val t2 = Bike("Yamaha")
    val t3 = Bus("Volvo", 40)

    println(capacity(t1))
    println(capacity(t2))
    println(capacity(t3))
  }
}