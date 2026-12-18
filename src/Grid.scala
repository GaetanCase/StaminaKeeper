import hevs.graphics.FunGraphics

import java.awt.Color

class Grid (val window: FunGraphics, val squareSide: Int, val numberTile: Int,val positionX: Int, val positionY: Int) {

  def this(window: FunGraphics) = this(window, 800, 25, 100, 100)

  /**
   * Creates a grid with a specified size and number of tiles.
   * Be sure to enter a number of tiles that divides the grid size evenly !!
   *
   * @param window The main window
   * @param squareSide The grid side size
   * @param numberTile The number of tiles needed on one side to cover the surface of the grid
   */
  def this(window: FunGraphics, squareSide: Int, numberTile: Int) = this(window, squareSide, numberTile, 100, 100)

  val tileSide: Int = squareSide / numberTile

  def constructGrid(): Unit = {
    window.setColor(Color.lightGray)
    window.drawFillRect(positionX, positionY, squareSide, squareSide)

    window.setColor(Color.BLACK)

    for(x <- 0 until squareSide by tileSide){
      for(y <- 0 until squareSide by tileSide){
        window.drawRect(x + positionX, y + positionY, tileSide, tileSide)
      }
    }
  }
}
