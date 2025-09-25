def doubler = {nombre -> nombre * 2}

println doubler(5)

def nombres = [1,2,3,4]
def nombresDoubles = nombres.collect{it  * 2}
println nombresDoubles