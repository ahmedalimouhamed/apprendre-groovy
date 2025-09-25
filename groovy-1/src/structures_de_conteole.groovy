def note = 15

if(note >= 16) {
	println "Excellent!"
}else if(note >= 10) {
	println "passable"
}else {
	println "Echec"
}

def resultat = (note >= 10) ? "Réussi" : "Echoué"