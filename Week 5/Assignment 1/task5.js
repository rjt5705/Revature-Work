function factorial(n) {
  if (n < 0) return undefined; // factorial not defined for negatives
  let result = 1;
  for (let i = 2; i <= n; i++) {
    result *= i;
  }
  return result;
}

console.log("factorial(0) =", factorial(0));
console.log("factorial(5) =", factorial(5));
console.log("factorial(7) =", factorial(7));

/*
Prompt:
You are a Javascript Developer. Write the JS code to calculate the factorial of a given number using a loop and print the result using console.log(). Write comments to explain each part
*/