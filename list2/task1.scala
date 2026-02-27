object task1 {
  def dayKind(d: String): String = d.toLowerCase match {
    case day if Set("monday","tuesday","wednesday","thursday","friday")(day) => "weekday"
    case day if Set("saturday","sunday")(day) => "weekend"
    case _ => "invalid"
  }

  def main(args: Array[String]): Unit = {
    print(dayKind("thursday"))
  }
}