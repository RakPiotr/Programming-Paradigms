object task1 {
  class IntStack(capacity: Int) {
    private val data = new Array[Int](capacity)
    private var topIndex: Int = -1 // -1 means: empty stack

    def push(x: Int): Unit = {
      topIndex += 1
      data(topIndex) = x
    }

    def pop(): Int = {
      val value = data(topIndex)
      topIndex -= 1
      value
    }

    def top: Int = {
      data(topIndex)
    }

    def isEmpty: Boolean = topIndex == -1
  }

  def main(args: Array[String]): Unit = {
    val stack = new IntStack(10)

    stack.push(10)
    stack.push(20)
    stack.push(30)

    println(stack.top)

    stack.pop()
    println(stack.top)

    stack.pop()
    println(stack.top)
  }
}