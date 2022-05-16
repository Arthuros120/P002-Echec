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

    public fun getPosition(posX : Int, posY : Int) = field[posY - 1][ posX - 1]

    public fun visualisation(): String {

        var str =  "Visualisation:                     \n" +
                "    A   B   C   D   E   F   G   H  \n" +
                "  ╔═══╤═══╤═══╤═══╤═══╤═══╤═══╤═══╗\n"

        for(i in 1..8){
            str +=  "$i ║" +
                    " ${getPosition(1, i)?.getSymbole()} │" +
                    " ${getPosition(2, i)?.getSymbole()} │" +
                    " ${getPosition(3, i)?.getSymbole()} │" +
                    " ${getPosition(4, i)?.getSymbole()} │" +
                    " ${getPosition(5, i)?.getSymbole()} │" +
                    " ${getPosition(6, i)?.getSymbole()} │" +
                    " ${getPosition(7, i)?.getSymbole()} │" +
                    " ${getPosition(8, i)?.getSymbole()} ║" +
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
