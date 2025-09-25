
def nombres = [1,2,3,4,5]

nombres << 6
nombres.add(7)

nombres.each{ n -> println n }

println "Taille : ${nombres.size()}"
println "Max : ${nombres.max()}"
println "Somme : ${nombres.sum()}"