package error

class ManquesUnJoueur
    : Exception("Il manque un joueur dans la partie")

class TropDeJoueur
    : Exception("Il y a trop de joueur dans la partie")

class JoueurIdentique
    : Exception("Pas possible de lancer une partie avec 2 joueur identique")

class ErreurTirage
    : Exception("Une Erreur c'est produite lors du tirage")

class DejaJoueur
    : Exception("Il y a deja un Joueur")