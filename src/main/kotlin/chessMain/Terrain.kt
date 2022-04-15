package chessMain

import chessPieces.Piece

class Terrain(partie : Partie) {

    private val field : Array<Array<Piece?>> = Array<Array<Piece?>>(8){arrayOfNulls<Piece>(8)}
    private val graveyard : Array<Piece?> = arrayOfNulls<Piece>(29)

    public fun setPosition(piece : Piece, posX : Int, posY : Int){

        field[posX - 1][posY - 1] = piece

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
