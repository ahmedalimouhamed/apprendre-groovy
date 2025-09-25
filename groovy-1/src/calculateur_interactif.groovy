
def calculer(a, b, operation) {
	switch(operation) {
		case '+': return a + b
		case '-': return a - b
		case '*': return a * b
		case '/': return b != 0 ? a/b : "Erreur: division par zéro"
		default: return "Opération non reconnue"
	}
}

println "=== Calculatrice groovy ==="
println "Opéraions : +, -, *, /"
println "Tapez 'quit' pour quitter"

while(true) {
	print "Entrer le premier nembre : "
	def input1 = System.console()?.readLine() ?: new Scanner(System.in).nextLine()
	if(input1 == 'quit') break
	
	print "Entrez l'opération : "
	def op = System.console()?.readLine() ?: new Scanner(System.in).nextLine()
	if(op == 'quit') break
	
	print "Entrez le deuxième nombre : "
	def input2 = System.console()?.readLine() ?: new Scanner(System.in).nextLine()
	if(input2 == 'quit') break
	
	try {
		def resultat = calculer(input1.toDouble(), input2.toDouble(), op)
		println "Résultat : $resultat\n"
	}catch(e) {
		println "Erreur : Entrée invalide\n"
	}
}