package error

class ManquesUnJoueur
    : Exception("Il manque un joueur dans la partie")

class TropDeJoueur
    : Exception("Il y a trop de joueur dans la partie")
