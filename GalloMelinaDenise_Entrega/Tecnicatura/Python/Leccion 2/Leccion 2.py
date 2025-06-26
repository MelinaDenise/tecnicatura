# En esta clase veremos la sentencia if/else
"""
condicion = True
if condicion == True:
    print("Condición verdadera")
elif condicion == False:
    print("Condicion falsa")
else:
    print("Condición sin especificar")
"""
"""
# Conversión de número a txt
num = int(input("Digite un número en el rango del 1 al 3: "))
numTexto = ''
if num == 1:
    numTexto = 'Número uno'
elif num == 2:
    numTexto = 'Número dos'
elif num == 3:
    numTexto = 'Número tres'
else:
    numTexto = 'Has ingresado un número fuera de rango'
print(f'El número ingresado es: {num} - {numTexto}')
"""

condicion = True
#if condicion:
#    print('Condición verdadera')
#else:
#    print('Condicion falsa')

print('Condición verdadera') if condicion else print('Condición falsa')

