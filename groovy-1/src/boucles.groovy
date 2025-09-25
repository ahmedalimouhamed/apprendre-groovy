for (int i = 1; i<= 5; i++) {
	println "Itération : $i";
}

(1..5).each{ numero ->
	println "Numéro : $numero"
}

def fruits = ['pomme', 'bnane', 'orange']
fruits.each{ fruit -> 
	println "Fruit : $fruit"
}
