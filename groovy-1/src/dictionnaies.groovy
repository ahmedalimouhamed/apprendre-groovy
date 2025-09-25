def personne = [
	nom: "Dupont",
	age: 30,
	ville: "Paris"
]

println "Nom : ${personne.nom}"
personne.metier = "Développeur"
personne.each{ cle, valeur ->
	println "$cle : $valeur"
}