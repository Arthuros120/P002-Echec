package chessPieces

interface Action {

    fun seDeplacer(posY : Int, posX : Int)
    fun peutSeDeplacer(posY : Int, posX : Int) : Boolean
    fun pieceTrajectoire(posY : Int, posX : Int) : Boolean

}