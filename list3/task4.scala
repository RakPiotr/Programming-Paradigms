object task4 {

  // all possible commands for the robot operator
  sealed trait Command
  case object Forward extends Command
  case object Backward extends Command
  case object LeftTurn extends Command
  case object RightTurn extends Command
  case class Repeat(n: Int, cmd: Command) extends Command

  // all directions robot can face
  sealed trait Direction
  case object N extends Direction
  case object E extends Direction
  case object S extends Direction
  case object W extends Direction

  // start at (0,0) facing north, and then execute all commands
  def interpret(cmds: List[Command]): (Int, Int, String) = {
    val (x, y, d) = run(0, 0, N, cmds)

    // final position:
    (x, y, DirectionToString(d))
  }

  // recursion - executing all commands
  def run(x: Int, y: Int, d: Direction, cmds: List[Command]): (Int, Int, Direction) =
    cmds match {
      case Nil => (x, y, d)
      case c :: rest =>
        // executing one instruction:
        val (nx, ny, nd) = step(x, y, d, c)
        // executing rest of instructions:
        run(nx, ny, nd, rest)
    }

  // executing one instruction
  def step(x: Int, y: Int, d: Direction, c: Command): (Int, Int, Direction) = c match {
    case Forward  => d match {
      case N => (x, y + 1, d)
      case E => (x + 1, y, d)
      case S => (x, y - 1, d)
      case W => (x - 1, y, d)
    }
    case Backward => d match {
      case N => (x, y - 1, d)
      case E => (x - 1, y, d)
      case S => (x, y + 1, d)
      case W => (x + 1, y, d)
    }
    case LeftTurn  => (x, y, left(d))
    case RightTurn => (x, y, right(d))

    case Repeat(n, cmd) =>
      def loop(times: Int, cx: Int, cy: Int, cd: Direction): (Int, Int, Direction) =
        if (times <= 0) (cx, cy, cd)
        else {
          val (nx, ny, nd) = step(cx, cy, cd, cmd)
          loop(times - 1, nx, ny, nd)
        }
      loop(n, x, y, d)
  }

  private def left(d: Direction): Direction = d match {
    case N => W; case W => S; case S => E; case E => N
  }
  private def right(d: Direction): Direction = d match {
    case N => E; case E => S; case S => W; case W => N
  }

  private def DirectionToString(d: Direction): String = d match {
    case N => "N"; case E => "E"; case S => "S"; case W => "W"
  }

  def main(args: Array[String]): Unit = {
    val program = List(Forward, RightTurn, Forward, Repeat(3, LeftTurn), Backward)
    val result  = interpret(program)
    println(result)
  }
}

