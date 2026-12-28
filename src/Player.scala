import hevs.graphics.FunGraphics

import java.awt.Color

class Player (val window: FunGraphics, val diameter: Int, var posX: Int, var posY : Int) {

  def drawPlayer(): Unit = {
    window.setColor(Color.yellow)

    window.drawFilledCircle(posX, posY, diameter)
  }
}
