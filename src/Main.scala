import hevs.graphics.FunGraphics

object Main extends App {

  // Size of the main window
  val WIDTH:Int = 1600
  val HEIGHT:Int = 1000

  val mainWindow: FunGraphics = new FunGraphics(WIDTH, HEIGHT, "Stamina Keeper", true)

  // test first constructor
  //val grid: Grid = new Grid(mainWindow)

  // test second constructor
  val gridSize: Int = 800
  val numberTile: Int = 20
  val tileSide: Int = gridSize / numberTile

  val grid: Grid = new Grid(mainWindow, gridSize, numberTile, tileSide)
  grid.constructGrid()
  grid.gridOfTile(0)(2).isBlocked = true

  val playerDiam = 20
  val player: Player = new Player(mainWindow, playerDiam, grid.gridOfTile(4)(2).centerX - playerDiam/2, grid.gridOfTile(4)(2).centerY - playerDiam/2)
  player.drawPlayer()
}
