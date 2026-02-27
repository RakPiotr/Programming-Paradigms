object task4 {
  def main(args: Array[String]): Unit = {
    print("Enter temperature in Celsius: ")
    val celsius = scala.io.StdIn.readDouble()

    val fahrenheit = celsius * 9.0 / 5.0 + 32.0

    println(f"$celsius%.2f°C = $fahrenheit%.2f°F")
  }
}