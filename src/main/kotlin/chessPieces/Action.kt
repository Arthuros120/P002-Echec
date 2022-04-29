package chessPieces

interface Action {

    fun seDeplacer(posX : Int, posY : Int)
    fun peuSeDeplacer(posX : Int, posY : Int) : Boolean

    fun attaquer(poxX : Int, posY : Int)
    fun peutAttaquer(poxX : Int, posY : Int) : Boolean
}