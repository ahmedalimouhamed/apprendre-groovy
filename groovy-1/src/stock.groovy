inventaire = [
	[nom: "Ordinateur", quantite: 10, prix: 800],
	[nom: "Souris", quantite: 50, prix: 25],
	[nom: "Clavier", quantite: 30, prix: 45],
]

def afficherInventaire() {
	println "\n=== INVENTAIRE ==="
	inventaire.eachWithIndex { produit, index -> 
		def valeur = produit.quantite * produit.prix
		println "${index + 1}. ${produit.nom} - Stock: ${produit.quantite} - prix: ${produit.prix}€ - valeur: ${valeur}€"
	}
}

def ajouterProduit(nom, quantite, prix) {
	inventaire << [nom: nom, quantite: quantite, prix: prix]
	println "produit ajouté : $nom"
}

def vendreProduit(nom, quantiteVendue) {
	def produit = inventaire.find{it.nom == nom}
	if(produit && produit.quantite >= quantiteVendue) {
		produit.quantite -= quantiteVendue
		println "Vente de $quantiteVendue $nom - Stock restant: ${produit.quantite}"
	}else {
		println "Stock insuffisant pour nom $nom" 
	}
}


afficherInventaire()
ajouterProduit("Ecran", 15, 150)
vendreProduit("Souris", 5)
afficherInventaire()