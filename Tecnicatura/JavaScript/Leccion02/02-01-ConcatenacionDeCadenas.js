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