class Livre {
	String titre
	String auteur
	int annee
	boolean estEmprunte = false
}

livres = [
	new Livre(titre: "1984", auteur: "George Orwell", annee: 1949),
	new Livre(titre: "Dune", auteur: "Frank Herbert", annee: 1965),
	new Livre(titre: "Fondation", auteur: "Isaac Asimov", annee: 1951)
]

def afficherLivres() {
	println "\n=== Bibliothèque ==="
	livres.eachWithIndex { livre, index ->
		def statut = livre.estEmprunte ? "EMPRUNTÉ" : "DISPONIBLE"
		println "${index + 1}. ${livre.titre} - ${livre.auteur} (${statut})"
	}
}

def emprunterLivre(numero) {
	if(numero >= 1 && numero <= livres.size()) {
		def livre = livres[numero - 1]
		if(!livre.estEmprunte) {
			livre.estEmprunte = true
			println "vous avez emprunté : ${livre.titre}"
		}else {
			println "Livre déja emprunté!"
		}
	}
}

afficherLivres()
println"\nQuel livre voulez vous emprunter ?"

try {
	def choix = (System.console()?.readLine() ?: new Scanner(System.in).nextLine()).toInteger()
	emprunterLivre(choix)
} catch(Exception e) {
	println "Entrée invalide"
}

afficherLivres()