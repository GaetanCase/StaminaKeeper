import hevs.graphics.FunGraphics

import java.awt.Color

class Grid (val window: FunGraphics, val squareSide: Int, val numberTile: Int, val tileSide: Int,val positionX: Int, val positionY: Int) {

  val gridOfTile: Array[Array[Tile]] = Array.ofDim(numberTile, numberTile)

  def this(window: FunGraphics) = this(window, 800, 25, 32, 100, 100)

  /**
   * Creates a grid with a specified size and number of tiles.
   * Be sure to enter a number of tiles that divides the grid size evenly !!
   *
   * @param window The main window
   * @param squareSide The grid side size
   * @param numberTile The number of tiles needed on one side to cover the surface of the grid
   */
  def this(window: FunGraphics, squareSide: Int, numberTile: Int, tileSide: Int) = this(window, squareSide, numberTile, tileSide, 100, 100)

  def constructGrid(): Unit = {
    window.setColor(Color.lightGray)
    window.drawFillRect(positionX, positionY, squareSide, squareSide)

    window.setColor(Color.BLACK)

    var tileRaw: Int = 0
    var tileCollumn: Int = 0

    for(x <- 0 until squareSide by tileSide){
      for(y <- 0 until squareSide by tileSide){
        window.drawRect(x + positionX, y + positionY, tileSide, tileSide)
        gridOfTile(tileRaw)(tileCollumn) = new Tile(tileSide, false, x + positionX, y + positionY)

        tileCollumn += 1
      }

      tileRaw += 1
      tileCollumn = 0
    }
  }
}
