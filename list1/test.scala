object test extends App {

  def discount(rate: Double)(price: Double): Double = price * (1 - rate)

  val studentDiscount = discount(0.15)

  println(studentDiscount(100))

}