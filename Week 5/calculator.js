function addition(a, b) {
    return a + b;
}

function subtraction(a, b) {
    return a - b;
}

function multiplication(a, b) {
    return a * b;
}

function division(a, b) {
    return a / b;
}

function calculate(x, y, operation) {
    return operation(x, y);
}

const a = 20;
const b = 10;

console.log(`Operands: a = ${a}, b = ${b}\n`);

console.log("Addition: ", calculate(a, b, addition));

console.log("Subtraction: ", calculate(a, b, subtraction));

console.log("Multiplication: ", calculate(a, b, multiplication));

console.log("Division: ", calculate(a, b, division));