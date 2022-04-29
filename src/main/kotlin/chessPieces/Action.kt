package chessPieces

interface Action {

    fun seDeplacer(posX : Int, posY : Int)
    fun peuSeDeplacer(posX : Int, posY : Int) : Boolean
    fun pieceTrajectoire(posX : Int, posY: Int) : Boolean

}