# Ejercicio 5 Clase 10

num = int(input("Digite un número: "))
i = 1
factorial = 1

while i <= num:
    factorial *= i
    i += 1

print("El factorial es", factorial)

# Ejercicio 6 Clase 10

# Variables
n_elementos = int(input("Digite la cantidad de elementos a ingresar: "))
i = 1
suma_pares = 0
conteo_pares = 0
conteo_impares = 0
suma_impares = 0

while i <= n_elementos:
    num = int(input(f"{i} Digite un número: "))

    if num % 2 == 0:
        # PAR
        suma_pares += num
        conteo_pares += 1
    else:
        # IMPAR
        suma_impares += num
        conteo_impares += 1

    i += 1

# Resultados para números pares
if conteo_pares == 0:
    print("No se han digitado números pares")
else:
    print("La suma de los números pares es:", suma_pares)
    print("El conteo de los números pares es:", conteo_pares)

# Resultados para números impares
if conteo_impares == 0:
    print("No se han digitado números impares")
else:
    promedio_impares = suma_impares / conteo_impares
    print("El promedio de impares es:", promedio_impares)