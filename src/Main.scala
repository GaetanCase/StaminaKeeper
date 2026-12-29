import hevs.graphics.FunGraphics

import java.awt.Color
import java.awt.event.{KeyEvent, KeyListener}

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
  var tile = grid.gridOfTile(4)(2)
  var oldTile = tile
  val player: Player = new Player(mainWindow, playerDiam, tile)
  player.drawPlayer(tile)

  var key : KeyListener = new KeyListener {

    override def keyTyped(e: KeyEvent): Unit = {}

    override def keyPressed(e: KeyEvent): Unit = {
      println(s"vous avez appuyé sur ${e.getKeyCode}")

      oldTile = tile

      e.getKeyCode match {
        // code for w or up arrow key
        case 87 | 38 => println("up")
          tile = Grid.getTile(grid.gridOfTile, tile, 'u')

          // code for s or down arrow key
        case 83 | 40 => println("down")
          tile = Grid.getTile(grid.gridOfTile, tile, 's')

          // code for a or left arrow key
        case 65 | 37 => println("left")
          tile = Grid.getTile(grid.gridOfTile, tile, 'a')

          // code for d or right arrow key
        case 68 | 39 => println("right")
          tile = Grid.getTile(grid.gridOfTile, tile, 'd')

          // other code key
        case _ => print("not correct")
      }

      if(!tile.isBlocked){
        player.move(tile, oldTile)
      }else{
        tile = oldTile
        println("it's blocked")
      }
    }
    override def keyReleased(e: KeyEvent): Unit = {}
  }

  mainWindow.setKeyManager(key)

  println(grid)


}
