object task5 {
  trait Tree

  case object Leaf extends Tree

  case class Branch(value: Any, left: Tree, right: Tree) extends Tree

  // Counts total nodes
  def size(t: Tree): Int = t match {
    case Leaf => 1
    case Branch(_, left, right) => 1 + size(left) + size(right)
  }

  // Height with convention size(Leaf) = 1
  def height(t: Tree): Int = t match {
    case Leaf => 1
    case Branch(_, left, right) => 1 + math.max(height(left), height(right))
  }

  // Maps over values stored in Branch nodes
  def mapTree(t: Tree)(f: Any => Any): Tree = t match {
    case Leaf => Leaf
    case Branch(v, left, right) => Branch(f(v), mapTree(left)(f), mapTree(right)(f))
  }

  def main(args: Array[String]): Unit = {
    val tree: Tree = Branch(
      1,
      Branch(2, Leaf, Leaf),
      Branch(3, Branch(4, Leaf, Leaf), Leaf)
    )

    println(s"Tree: $tree")
    println(s"size = ${size(tree)}")
    println(s"height = ${height(tree)}")

    val mapped: Tree = mapTree(tree) {
      case i: Int    => i * 10
      case s: String => s.toUpperCase
      case x         => x
    }

    println(s"Mapped tree: $mapped")
  }
}