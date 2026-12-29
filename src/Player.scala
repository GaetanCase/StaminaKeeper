import hevs.graphics.FunGraphics

import java.awt.Color

class Player (val window: FunGraphics, val diameter: Int, var tile: Tile) {

  var newTile: Tile = tile

  def drawPlayer(tile: Tile): Unit = {
    window.setColor(Color.yellow)
    window.drawFilledCircle(tile.centerX - diameter / 2, tile.centerY - diameter / 2, diameter)
  }

  def move(tile: Tile, oldTile: Tile): Unit = {
      Grid.cleanTile(window, oldTile)
      drawPlayer(tile)
  }
}
