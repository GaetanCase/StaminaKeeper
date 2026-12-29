import hevs.graphics.FunGraphics

object Main extends App {

  // Size of the main window
  val WIDTH: Int = 1600
  val HEIGHT: Int = 1000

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

  // borderWalls
  grid.createWall(0, 0, 20, 1)
  grid.createWall(0, 0, 1, 20)
  grid.createWall(0, 19, 20, 1)
  grid.createWall(19, 0, 1, 20)

  // insideWalls
  grid.createWall(2, 3, 5, 1)
  grid.createWall(8, 1, 1, 3)
  grid.createWall(13, 2, 1, 2)
  grid.createWall(10, 4, 6, 1)
  grid.createWall(5, 5, 3, 3)
  grid.createWall(17, 5, 1, 4)
  grid.createWall(2, 7, 1, 4)
  grid.createWall(10, 7, 5, 1)
  grid.createWall(10, 8, 1, 5)
  grid.createWall(3, 10, 5, 1)
  grid.createWall(6, 11, 1, 4)
  grid.createWall(13, 11, 4, 1)
  grid.createWall(13, 12, 1, 4)
  grid.createWall(2, 13, 2, 3)
  grid.createWall(16, 14, 1, 4)
  grid.createWall(9, 15, 4, 1)
  grid.createWall(5, 17, 4, 1)


  grid.createPath(0, 10, 1, 1)
  grid.createPath(10, 0, 1, 1)
  grid.createPath(9, 19, 1, 1)
  grid.createPath(19, 9, 1, 1)


  println(grid.gridOfTile(0)(9).isBlocked)
  println(grid.gridOfTile(2)(3).isBlocked)


  val playerDiam = 20
  val player: Player = new Player(mainWindow, playerDiam, grid.gridOfTile(4)(2).centerX - playerDiam / 2, grid.gridOfTile(4)(2).centerY - playerDiam / 2)
  player.drawPlayer()

  println(grid)


}
