import hevs.graphics.FunGraphics

object Main extends App {

  // Size of the main window
  val WIDTH:Int = 1600
  val HEIGHT:Int = 1000

  val mainWindow: FunGraphics = new FunGraphics(WIDTH, HEIGHT, "Stamina Keeper", true)

  // test first constructor
  //val grid: Grid = new Grid(mainWindow)

  // test second constructor
  val grid: Grid = new Grid(mainWindow, 800, 20)

  grid.constructGrid()
}
