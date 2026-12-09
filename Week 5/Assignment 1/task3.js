// Set the three numbers to compare.
const firstNumber = 10;
const secondNumber = 25;
const thirdNumber = 15;

// Compare the numbers and print the largest one.
if (firstNumber >= secondNumber && firstNumber >= thirdNumber) {
    console.log(`The largest number is ${firstNumber}.`);
} else if (secondNumber >= firstNumber && secondNumber >= thirdNumber) {
    console.log(`The largest number is ${secondNumber}.`);
} else {
    console.log(`The largest number is ${thirdNumber}.`);
}

/*
Prompt:
You are a JavaScript Developer. Write the JS code to find the largest of three given numbers using if...else statements. Use console.log() and add comments
*/