package chessPieces

import chessMain.Equipe

class Tour(posX : Int, posY : Int, equipe : Equipe, symbole : String, name : String) : Piece(posX, posY, equipe, symbole, name)  {

    override fun peutSeDeplacer(posX: Int, posY: Int): Boolean {

        if ((posX != positionX && posY == positionY) || (posX == positionX && posY != positionY))  {

            if (!pieceTrajectoire(posX, posY)) {
                return super.peutSeDeplacer(posX, posY)
            }

        }
        return false
    }

    override fun pieceTrajectoire(posX: Int, posY: Int): Boolean {

        val terrain = equipe.getTerrain()

        if (posX == positionX){

            val caseX : Int = posX

            if (posY < positionY){

                for (caseY in posY until positionY){

                    if (terrain.getPosition(caseX, caseY) !is Vide){

                        return true

                    }

                }

            } else {

                for (caseY in posY downTo  positionY){

                    if (terrain.getPosition(caseX, caseY) !is Vide){

                        return true

                    }

                }

            }

        }else{

            val caseY : Int = posY

            if (posX < positionX){

                for (caseX in posX until positionX){

                    if (terrain.getPosition(caseX, caseY) !is Vide){

                        return true

                    }

                }

            } else {

                for (caseX in posX downTo  positionX){

                    if (terrain.getPosition(caseX, caseY) !is Vide){

                        return true

                    }

                }

            }

        }

        return false

    }
}
