package chessPieces

interface Action {

    fun seDeplacer(posX : Int, posY : Int)
    fun peutSeDeplacer(posX : Int, posY : Int) : Boolean
    fun pieceTrajectoire(posX : Int, posY: Int) : Boolean

}