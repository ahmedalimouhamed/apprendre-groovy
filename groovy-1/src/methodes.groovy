
def saluer(nom) {
	return "Bonjour $nom!!"
}

def calculer(a, b, operation='addition') {
	switch(operation) {
		case 'addition': return a + b
		case 'soustraction' : return a - b
		default: return a * b 
	}
}

println saluer("Marie")
println calculer(5, 3, 'soustraction')



