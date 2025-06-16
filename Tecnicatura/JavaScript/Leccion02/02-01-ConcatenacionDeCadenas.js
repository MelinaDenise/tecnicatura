var nombre = 'José ';
var apellido = 'Montes';
var nombreCompleto = nombre+' '+apellido; // Primera concatenación
console.log(nombreCompleto);
var nombreCompleto2 = 'Melina'+' '+'Denise'; // Segunda concatenación
console.log(nombreCompleto2);
var juntos = nombre + 219; // Lee de izq a der, siguiendo la cadena. Lee el nro como tipo string
console.log(juntos);
juntos = nombre + (78 + 17); // Aquí se puede diferenciar a través de paréntesis
console.log(juntos);
juntos = 78 + 17 + nombre;
console.log(juntos);

nombre+=apellido; // Tercera concatenación usando el operador simplificado 
console.log(nombre);

// Hoy ya no se usa var, se utiliza let y const
let nombre2 = "Pedro";
console.log(nombre2);

const apellido2 = "Lepes";
// apellido2 = "Peres"; una constante no puede ser modificada
console.log(apellido2);

let x, y; // Se pueden crear varias variables dentro de una misma línea
x = 17, y = 21; // Se puede hacer asignación de varias variables en una misma línea
let z = x + y; // Se asigna el valor de la operación
console.log(z)

let $1num = 31; // No utilizar números para el inicio de una palabra de variable
let rompiendo = "rompe"; // No utilizar palabras reservadas como variables

console.log($1num);
console.log(rompiendo)