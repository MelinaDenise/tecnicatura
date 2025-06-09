"""
miVariable = 3
print(miVariable)
miVariable = "Hola a todos los estudiantes de la tecnicatura"
print(miVariable)
miVariable = 3.5
print(miVariable)
x = 10
y = 2
z = x + y
print(id(x))
#Las literlaes se escriben x528, la variable y=x272, la variable z=x592
print(id(y))
print(id(z))

#Tipos booleanos
#Tipos int, float, string, bool
x = 10
print(x)
print(type(x))
x = 14.5
print(x)
print(type(x))
x = "Hola Alumnos"
print(x)
print(type(x))
x = True
print(x)
print(type(x))
x = False
print(x)
print(type(x))

#Manejo de cadenas (String)
miGrupoFavorito = "The letter black"+" "+"The best rock band"
print("Mi grupo favorito es: " +miGrupoFavorito)

#Manejo de cadenas (String)
miGrupoFavorito = "The letter black"
caracteristicas = "The best rock band"
print("Mi grupo favorito es: "+miGrupoFavorito+" "+caracteristicas+"")

numero1 = "7"
numero2= "8"
print(numero1 + numero2)

numero1 = "7"
numero2= "8"
print(int(numero1) + int(numero2))

# Tipos booleanos (Bool)
miBooleano = 1 > 2
print(miBooleano)

if miBooleano:
    print("El resultado es verdadero")
else:
    print("El resultado es falso")

# Procesar la entrada del usuario
# Función input
# resultado = input("Digite un número: ")   # Regresa un dato tipo string
# print(resultado)

# Conversión de la entrada de datos
numero1 = int(input("Escribe el primer número: "))
numero2 = int(input("Escribe el segundo número: "))
resultado = numero1 + numero2
print("El resultado de la suma es: ", resultado)
"""
"""
operandoA = 8
operandoB = 5
suma = operandoA + operandoB
print("Resultado de la suma: ", suma)
print(f"El resultado de la suma es: {suma}")

resta = operandoA - operandoB
print(f"El resultado de la resta es: {resta}")

multiplicacion = operandoA * operandoB
print(f"El resultado de la multiplicacion es: {multiplicacion}")

division = operandoA/operandoB
print(f"el resultado de la division es: {division}")
division = operandoA//operandoB
print(f"El resultado de la division (int) es: {division}")

modulo = operandoA%operandoB
print(f"El resultado de la división o residuo (módulo) es: {modulo}")

exponente = operandoA**operandoB
print(f"El resultado del exponente es: {exponente}")
"""
"""
alto = int(input("Proporciona el alto del rectángulo: "))
ancho = int(input("Proporciona el ancho del rectángulo: "))
area = alto*ancho
perimetro = (alto + ancho) * 2
print("Área: ", area)
print("Perímetro: ", perimetro)
"""
"""
# Operadores de asignación
miVariable3 = 10
print(miVariable3)

# Operadores de reasignación
miVariable3 = miVariable3 + 1
print(miVariable3)

miVariable3 += 1
print(miVariable3)

# miVariable3 = miVariable3 - 2
miVariable3 -= 2
print(miVariable3)

# miVariable3 = MiVariable3 * 3
miVariable3 *= 3
print(miVariable3)

# miVariable3 = miVariable3/2

miVariable3 /= 2
print(miVariable3)

# Operadores de comparación
d = 4
b = 2
resultado = d == b # Comprobamos si son iguales
print(resultado)

# Operador diferente
resultado = d != b
print(resultado)

# Operador Mayor que
resultado = d > b
print(resultado)

# Operador Menor que
resultado = d < b
print(resultado)

# Operador Menor o igual que
resultado = d <= b
print(resultado)

# Operador Mayor o igual que
resultado = d >= b
print(resultado)
"""
"""
a = int(input("Digite un núemro: "))
print(f"El residuo de la división es: {a % 2}")
if a % 2 == 0:
    print(f"El valor es: {a} es un número PAR")
else:
    print(f"El valor es: {a} es un número IMPAR")
"""
"""
edadAdulto = 18
edadPersona = int(input("Digite su edad: "))

if edadPersona >= edadAdulto:
    print(f"Su edad es: {edadPersona}, es mayor de edad.")
else:
    print(f"Su edad es: {edadPersona}, es menor de edad")
"""
"""
# Operadores Lógicos
a = True
b = True
resultado = a and b
print(resultado)

# Operador OR

resultado = a or b
print(resultado)

# Operador NOT
resultado = not a
print(resultado)
"""
"""
# Ejercicio Valor dentro de un rango
valor = int(input("Digite un número: "))
valorMinimo = 0
valorMaximo = 5
dentroRango = (valor >= valorMinimo and  valor <= valorMaximo)
if dentroRango:
    print(f"El valor {valor} está dentro del rango.")
else:
    print(f"El valor {valor} no está dentro del rango.")
"""
"""
# Ejercicio con el operador OR; Operador NOT
vacaciones = True
diaDescanso = True

if not (vacaciones or diaDescanso):
    print("Tiene trabajo que hacer")
else:
    print("Puede asistir al juego")
"""
"""
# Ejercicio rango entre 20 y 30 años
edad = int(input("Digite su edad: "))
# veinte = edad >= 20 and  edad < 30
# print(veinte)
# treinta = edad >= 30 and edad < 40
# print(treinta)

# Sintaxis simplificada del operador AND
# if veinte or treinta:

if (20 <= edad < 30) or (30 <= edad < 40):
    print("Estás dentro del rango de los 30\'0 a 40\'0 años ")
   # print("Estás dentro del rango de los 20\'0 años")
 # elif treinta:
  #  print("Estás dentro del rango de los 30\'0 años")
 # else:
    # print("No estás dentro del rango")
else:
    print("Estás dentro del rango de los 30\'0 a 40\'0 años ")
"""
"""
# Ejericio El mayor de dos números
numero1 = int(input("Digite el valor para el número 1: "))
numero2 = int(input("Digite el valor para el número 2: "))
if numero1 > numero2:
    print("El número 1 es mayor")
else:
    print("El número 2 es mayor")
"""




