package chessMain

class Equipe(joueur: Joueur, color : Boolean, terrain : Terrain) {

    private val joueur : Joueur
    private val terrain : Terrain

    private val color: Boolean

    init {

        this.joueur = joueur
        this.terrain = terrain

        this.color = color

    }

    public fun getColor() : Boolean = color

    public fun getTerrain() : Terrain = terrain

}
