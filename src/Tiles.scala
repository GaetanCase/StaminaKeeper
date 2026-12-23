
// on crée la classe playground pour représenter le terrain et faire un tableau 2d ou on pourra dire comment fonctionnent
// les cases par la suite. Le seul argument est le nombre de cases pour rester cohérent avec la classe grid et pouvoir
// moduler le plateau de jeu.
class PlayGround(val numberOfTiles: Int) {

  // on définit le terrain et on attribue également un boolean pour déterminer si une case est occupée ou pas
  // par un mur
  val tabPground: Array[Array[Boolean]] = Array.ofDim[Boolean](numberOfTiles, numberOfTiles)

  for (i <- tabPground.indices) {
    for (j <- tabPground(i).indices) {
      tabPground(i)(j) = true // on initialise à vrai la condition pour que toutes les cases qu'on va définir puissent être accessibles
      // on pourrait faire l'inverse et mettre à false pour dire que ce sont toutes des murs.


    }

  }

  // je veux faire une méthode qui m'indique si je suis sur un bord du terrain ou pas
  def isBorder(posI: Int, posJ: Int): Boolean = {
    {
      if (posI == 0 || posJ == 0 || posI == tabPground.length - 1 || posJ == tabPground.length - 1){
      true
      }
  }

  // je veux faire les bords du terrain avec des murs ici on veut retourner Unit parce qu'on va vouloir modifier le tableau et pas faire
  // un nouveau

//  def borderWall(): Unit = {
//    for (i <- tabPground.indices) {
//      for (j <- tabPground(i).indices) {
//      }
//
    }
 }
    // dans l'ordre je veux faire
// 1) le terrain
//2) est-ce un bord
//3) les murs de bords
//4) est-ce un mur
// 5) les murs intérieurs