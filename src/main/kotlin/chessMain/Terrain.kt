package chessMain

import chessPieces.Piece
import chessPieces.Vide

class Terrain() {

    private val field : Array<Array<Piece?>> = Array<Array<Piece?>>(8){arrayOfNulls<Piece>(8)}
    private val graveyard : MutableList<Piece> = mutableListOf<Piece>()

    private val eqVide : Equipe = Equipe(true, this)
    private val pieceVide : Piece = Vide(eqVide)

    init {
        for (line  in field.indices){
            for (unit in field[line].indices){

                field[line][unit] = pieceVide

            }
        }
    }

    public fun setPosition(piece : Piece, posX : Int, posY : Int){

        if (posX != -2){
            field[posX - 1][posY - 1] = piece
        }
    }

    fun addGraveyard(piece: Piece) {
        graveyard += piece
    }

    public fun getPosition(posX : Int, posY : Int) = field[posX - 1][posY - 1]

    public fun visualisation(): String {

        var str =  "Visualisation:                     \n" +
                "    A   B   C   D   E   F   G   H  \n" +
                "  ╔═══╤═══╤═══╤═══╤═══╤═══╤═══╤═══╗\n"

        for(i in 1..8){
            str +=  "$i ║" +
                    " ${getPosition(i, 1)?.getSymbole()} │" +
                    " ${getPosition(i, 2)?.getSymbole()} │" +
                    " ${getPosition(i, 3)?.getSymbole()} │" +
                    " ${getPosition(i, 4)?.getSymbole()} │" +
                    " ${getPosition(i, 5)?.getSymbole()} │" +
                    " ${getPosition(i, 6)?.getSymbole()} │" +
                    " ${getPosition(i, 7)?.getSymbole()} │" +
                    " ${getPosition(i, 8)?.getSymbole()} ║" +
                    "\n"
                if (i == 8) {

                    str += "  ╚═══╧═══╧═══╧═══╧═══╧═══╧═══╧═══╝"
                }else {

                    str += "  ╟――—┼――—┼――—┼――—┼――—┼――—┼――—┼――—╢\n"
                
                }
            }

        if(graveyard.isNotEmpty()){

            str += "\n"

            graveyard.forEach {

                str += it.getSymbole()

            }

        }

        return str

    }

    override fun toString(): String {

        var strField : String = ""
        var strGraveyard : String = ""

        for (line in field){

            strField += "\n ["

            for (unit in line){

                strField += "$unit, "

            }

            strField = strField.substring(0, strField.length - 2) + "]"

        }

        for (unit in graveyard){

            strGraveyard += "$unit,"

        }

        strGraveyard = strGraveyard.substring(0, strGraveyard.length - 2) + "]"

        return ("Warfield:\n[$strField\n]\nGraveyard:\n[$strGraveyard\n")

    }

}
