// Tipos de datos en JavaScript
/* La sintaxis en los que es comentarios es muy similar a Java,
diríamos que es idéntica */

var nombre = 'Melina'; // Tipo String
console.log(typeof nombre);
var nombre = 7;
console.log(typeof nombre);

var numero = 12.3; // Tipo numérico
console.log(typeof numero);

var objeto = {
    nombre : "Melina",
    apellido : "Gallo",
    telefono : "2604555555"
}

console.log(objeto);

// Tipo de dato Boolean

var bandera = true;
console.log(typeof bandera);

// Tipo de dato función

function miFuncion(){}
console.log(miFuncion)

// Tipo de dato symbol

var simbolo = Symbol("Mi símbolo");
console.log(typeof simbolo);

// Tipo de dato clase
class Persona{
    constructor(nombre,apellido){
        this.nombre = nombre;
        this.apellido = apellido;
    }
}
console.log(typeof Persona);

// Tipo de dato Undefined

var x;
console.log(typeof x);

x = undefined;
console.log(x);

// Null significa: ausencia de valor.

var y = null; // Null no es un tipo de dato, su origen es de tipo 'object'
console.log(typeof y);

// Tipo de dato Array o Empty string

var autos = ['Citröen', 'Audi', 'BMW', 'Ford'];
console.log(typeof autos); // Preguntamos qué tipo de dato es:

var z = '';
console.log(z); // Esto refiere a una cadena vacía:
console.log(typeof z);