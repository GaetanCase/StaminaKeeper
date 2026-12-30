import hevs.graphics.FunGraphics

import java.awt.Color

class Coin(val window: FunGraphics, val diameter: Int, val tile: Tile, var isPickable: Boolean = true) {

  def drawCoin(tile: Tile): Unit = {
    window.setColor(Color.green)
    window.drawFilledCircle(tile.centerX - diameter / 2, tile.centerY - diameter / 2, diameter)

  }
  def pickCoin (playerTile: Tile): Boolean ={
    if (playerTile.posX == tile.posX && playerTile.posY == tile.posY && isPickable == true){
      isPickable = false
     return true
    }
    else {
      return false
    }
  }

}
