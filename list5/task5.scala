object task5 {
  object ReverseArray {
    def reverse(arr: Array[Int]): Unit = {
      var left = 0
      var right = arr.length - 1

      while (left < right) {
        val tmp = arr(left)
        arr(left) = arr(right)
        arr(right) = tmp

        left += 1
        right -= 1
      }
    }

    def main(args: Array[String]): Unit = {
      val arr = Array(1, 2, 3, 4, 5)

      println("Original: " + arr.mkString(", "))
      reverse(arr)
      println("Reversed: " + arr.mkString(", "))
    }
  }
}