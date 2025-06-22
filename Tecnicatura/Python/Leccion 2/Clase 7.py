# Ejercicio 3
mes = int(input('Ingrese el numero del mes (1 al 12): '))

nombres_meses = { 1: "Enero", 2: "Febrero", 3: "Marzo",
                  4: "Abril", 5: "Mayo", 6: "Junio",
                  7: "Julio", 8: "Agosto", 9: "Septiembre",
                  10: "Octubre", 11: "Noviembre", 12: "Diciembre"}

estacion = None


if 1 <= mes <= 3:
    estacion = "Verano"
elif 4 <= mes <= 6:
    estacion = "Otoño"
elif 7 <= mes <= 9:
    estacion = "Invierno"
elif 10 <= mes <= 12:
    estacion = "Primavera"
else:
    print("Número de mes inválido. Seleccione un número del 1 al 12")

if estacion is not None:
    nombre_mes = nombres_meses[mes]
    print(f'Mes{mes}: {nombre_mes}')
    print(f'Estacion: {estacion}')

# Ejercicio 4

edad = int(input("Ingresa tu edad: "))
if 0 <=  edad <= 10:
    print("La infancia es increíble y bella")
elif 11 <= edad <= 19:
    print("Tienes muchos cambios, mucho que estudiar")
elif 20 <= edad <= 29:
    print("Amor y comienza el trabajo")
elif 30 <= edad <= 39:
    print("Concretar objetivos y metas")
elif 40 <= edad <= 49:
    print("Nuevos desafíos")
elif 50 <= edad <= 59:
    print("Serenidad y calma")
elif edad >= 60:
    print("Vivir en paz")
else:
    print("Edad no válida.")

# Ejercicio 5

nota = float(input("Ingrese un valor del 0 al 10: "))

if 9 <= nota <= 10:
    print("A")
elif 8 <= nota < 9:
    print("B")
elif 7 <= nota < 8:
    print("C")
elif 6 <= nota < 7:
    print("D")
elif 0 <= nota < 6:
    print("F")
else:
    print("El valor ingresado es incorrecto")