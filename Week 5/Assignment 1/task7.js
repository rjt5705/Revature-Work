const numbers = [12, 5, 8, 21, 3];

// Sum of all elements
const sum = numbers.reduce((acc, curr) => acc + curr, 0);

// Largest element
const largest = Math.max(...numbers);

// New array with only even numbers
const evens = numbers.filter(num => num % 2 === 0);

console.log("Array:", numbers);
console.log("Sum:", sum);
console.log("Largest:", largest);
console.log("Even numbers:", evens);

/*
Prompt:
You are a Javascript Developer. Write the JS code that, for a given array of numbers such as [12, 5, 8, 21, 3], finds:
The sum of all elements
The largest element
A new array containing only the even numbers (use filter())
*/