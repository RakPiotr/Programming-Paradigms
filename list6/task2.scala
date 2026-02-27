object task2 {
  // Queue ADT for Int values
  trait QueueInt {
    def enqueue(x: Int): Unit

    def dequeue(): Int

    def front: Int

    def isEmpty: Boolean
  }

  // =======================
  // Array-based circular buffer
  // =======================
  class ArrayCircularQueue(capacity: Int) extends QueueInt {
    private val data = new Array[Int](capacity)
    private var head = 0 // index of current front
    private var tail = 0 // index of next free slot
    private var size = 0

    def enqueue(x: Int): Unit = {
      data(tail) = x
      tail = (tail + 1) % capacity
      size += 1
    }

    def dequeue(): Int = {
      val value = data(head)
      head = (head + 1) % capacity
      size -= 1
      value
    }

    def front: Int = {
      data(head)
    }

    def isEmpty: Boolean = size == 0
  }

  // =======================
  // Linked-list based queue
  // =======================
  class LinkedListQueue extends QueueInt {
    private class Node(val value: Int, var next: Node)

    private var head: Node = null // front
    private var tail: Node = null // back

    def enqueue(x: Int): Unit = {
      val n = new Node(x, null)
      if (tail == null) {
        head = n
        tail = n
      } else {
        tail.next = n
        tail = n
      }
    }

    def dequeue(): Int = {
      val value = head.value
      head = head.next
      if (head == null) {
        tail = null
      }
      value
    }

    def front: Int = {
      head.value
    }

    def isEmpty: Boolean = head == null
  }

  // =======================
  // Benchmark
  // =======================
    def main(args: Array[String]): Unit = {
      val n = 100000

      // --- Array-based circular buffer queue ---
      val arrayQueue = new ArrayCircularQueue(n)

      val t1Start = System.nanoTime()
      for (i <- 0 until n) arrayQueue.enqueue(i)
      for (_ <- 0 until n) arrayQueue.dequeue()
      val t1End = System.nanoTime()

      val arrayTimeMs = (t1End - t1Start) / 1e6 // ms
      println(arrayTimeMs)

      // --- Linked-list queue ---
      val listQueue = new LinkedListQueue

      val t2Start = System.nanoTime()
      for (i <- 0 until n) listQueue.enqueue(i)
      for (_ <- 0 until n) listQueue.dequeue()
      val t2End = System.nanoTime()

      val listTimeMs = (t2End - t2Start) / 1e6 //ms
      println(listTimeMs)
    }
  }
