// Ejercicio 1 Calcular estación del año
  let mes = "4";
  let estacion;

  if ((mes === 12 && dia >= 21) || (mes <= 3 && (mes < 3 || (mes === 3 && dia < 21)))) {
    estacion = "Verano";      // Desde 21 de diciembre a 20 de marzo
  } else if ((mes === 3 && dia >= 21) || (mes < 6) || (mes === 6 && dia < 21)) {
    estacion = "Otoño";       // Desde 21 de marzo a 20 de junio
  } else if ((mes === 6 && dia >= 21) || (mes < 9) || (mes === 9 && dia < 21)) {
    estacion = "Invierno";    // Desde 21 de junio a 20 de septiembre
  } else if ((mes === 9 && dia >= 21) || (mes < 12) || (mes === 12 && dia < 21)) {
    estacion = "Primavera";   // Desde 21 de septiembre a 20 de diciembre
  }
else{
    estacion = "Valor incorrecto";
}
  return estacion;

console.log("La estación actual es: " + obtenerEstacion());

// Ejercicio 2 Hora del día

function horaDelDia() {
  const ahora = new Date();
  const hora = ahora.getHours(); // Obtiene la hora (0-23)

  let mensaje = "";

  if (hora >= 6 && hora < 12) {
    mensaje = "Buenos días";
  } else if (hora >= 12 && hora < 18) {
    mensaje = "Buenas tardes";
  } else if (hora >= 18 && hora < 22) {
    mensaje = "Buenas noches";
  } else {
    mensaje = "Hora de descanso";
  }

  console.log(`Son las ${hora} horas. ${mensaje}.`);
}

horaDelDia();

// Estructura switch, la sintaxis es igual a Java

function calcularEstacion(mes) {
  let estacion = "";

  switch(mes) {
    case 12:
    case 1:
    case 2:
      estacion = "Verano"; // Para hemisferio sur
      break;

    case 3:
    case 4:
    case 5:
      estacion = "Otoño";
      break;

    case 6:
    case 7:
    case 8:
      estacion = "Invierno";
      break;

    case 9:
    case 10:
    case 11:
      estacion = "Primavera";
      break;

    default:
      estacion = "Mes inválido. Por favor ingresa un número del 1 al 12.";
  }

  return estacion;
}

# Tarea funcion mejorada
function calcularEstacion(mes) {
  if (mes < 1 || mes > 12) {
    return "Mes inválido. Por favor ingresa un número del 1 al 12.";
  }

  const estaciones = {
    Verano: [12, 1, 2],
    Otoño: [3, 4, 5],
    Invierno: [6, 7, 8],
    Primavera: [9, 10, 11]
  };

  for (const [estacion, meses] of Object.entries(estaciones)) {
    if (meses.includes(mes)) {
      return estacion;
    }
  }
}

// Ejemplos de uso
console.log(calcularEstacion(3));   // Otoño
console.log(calcularEstacion(10));  // Primavera
console.log(calcularEstacion(13));  // Mes inválido
