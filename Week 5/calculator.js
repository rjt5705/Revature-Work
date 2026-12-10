function addition(a, b) {
    console.log("Addition Called");
    return a + b;
}

function subtraction(a, b) {
    console.log("Subtraction Called");
    return a - b;
}

function multiplication(a, b) {
    console.log("Multiplication Called");
    return a * b;
}

function division(a, b) {
    console.log("Division Called");
    return a / b;
}

function calculate(x, y, operation) {
    let result = operation(x, y);
    console.log("Result:", result);
}

const a = 20;
const b = 10;

console.log(`Operands: a = ${a}, b = ${b}\n`);
calculate(a, b, addition);
calculate(a, b, subtraction);
calculate(a, b, multiplication);
calculate(a, b, division);