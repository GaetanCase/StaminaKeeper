import hevs.graphics.FunGraphics

import java.awt.Color

class Grid(val window: FunGraphics, val squareSide: Int, val numberTile: Int, val tileSide: Int, val positionX: Int, val positionY: Int) {

  val gridOfTile: Array[Array[Tile]] = Array.ofDim(numberTile, numberTile)

  def this(window: FunGraphics) = this(window, 800, 25, 32, 100, 100)

  /**
   * Creates a grid with a specified size and number of tiles.
   * Be sure to enter a number of tiles that divides the grid size evenly !!
   *
   * @param window     The main window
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

    for (x <- 0 until squareSide by tileSide) {
      for (y <- 0 until squareSide by tileSide) {
        window.drawRect(x + positionX, y + positionY, tileSide, tileSide)
        gridOfTile(tileRaw)(tileCollumn) = new Tile(tileSide, false, x + positionX, y + positionY)

        tileCollumn += 1
      }

      tileRaw += 1
      tileCollumn = 0
    }
  }

  /**
   * create a method that defines the position of the walls
   *
   * @param row
   * @param col
   * @param width
   * @param height
   */
  def createWall(row: Int, col: Int, width: Int, height: Int): Unit = {
    if (row + width <= numberTile && col + height <= numberTile && row >= 0 && col >= 0 && width > 0 && height > 0) {
      if (row == 0 || col == 0 || row == numberTile - 1 || col == numberTile - 1) { // j'ai ajouté une condition pour distinguer les murs internes des externes avec la couleur
        window.setColor((Color.BLACK))
      }
      else {
        window.setColor((Color.DARK_GRAY))

      }

      window.drawFillRect(gridOfTile(row)(col).posX, gridOfTile(row)(col).posY, tileSide * width, tileSide * height)


      for (x <- row until (row + width)) { // j'ai modifié la borne car si on veut dessiner des murs à partir d'une certaine position il faut additioner la position de départ avec la largeur voulue
        for (y <- col until (col + height)) {
          gridOfTile(x)(y).isBlocked = true
        }
      }
    }


  }

  /**
   * On crée aussi une méthode pour faire les chemin notamment pour les entrées le reste sera par opposition un chemin à voir si
   * on fait plusieurs murs ou on met une entrée
   * @param row
   * @param col
   * @param width
   * @param height
   */
  def createPath(row: Int, col: Int, width: Int, height: Int): Unit = {
    if (row + width <= numberTile && col + height <= numberTile && row >= 0 && col >= 0 && width > 0 && height > 0) {

      window.setColor((Color.lightGray))
      window.drawFillRect(gridOfTile(row)(col).posX, gridOfTile(row)(col).posY, tileSide * width, tileSide * height)


      for (x <- row until (row + width)) {
        for (y <- col until (col + height)) {
          gridOfTile(x)(y).isBlocked = false
        }

      }
    }
  }
 // en m'inspirant du Theater
  override def toString(): String ={
    var display: String =""
    for (i<-gridOfTile.indices) {
      for(j<-gridOfTile(i).indices){
        if (gridOfTile (j)(i).isBlocked == true){
          display+= " X "
        }
        else {
          display+= " . "
        }
      }
      display+="\n"

    }
    display
  }
}

object Grid {

  def cleanTile(window: FunGraphics, tile: Tile): Unit = {
    window.setColor(Color.lightGray)
    window.drawFillRect(tile.posX, tile.posY, tile.size, tile.size)

    window.setColor(Color.BLACK)
    window.drawRect(tile.posX, tile.posY, tile.size, tile.size)
  }

  def getTile(gridOfTile: Array[Array[Tile]], oldTile: Tile, direction: Char): Tile={
    for((tileLine, i) <- gridOfTile.zipWithIndex){
      for((tile, j) <- tileLine.zipWithIndex){
        if(tile == oldTile){
          direction match {
            case 'u' => return gridOfTile(i)(j-1)
            case 's' => return gridOfTile(i)(j+1)
            case 'a' => return gridOfTile(i-1)(j)
            case 'd' => return gridOfTile(i+1)(j)
          }
        }
      }
    }

    oldTile
  }
}
