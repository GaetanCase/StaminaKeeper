class Tile(val size: Int, var isBlocked: Boolean, val posX: Int, val posY: Int) {

  val centerX = posX - size / 2
  val centerY = posY - size / 2
}
