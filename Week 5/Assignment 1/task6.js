function reverseString(str) {
  let reversed = "";
  for (let i = str.length - 1; i >= 0; i--) {
    reversed += str[i];
  }
  return reversed;
}

console.log(reverseString("hello")); // olleh
console.log(reverseString("JavaScript")); // tpircSavaJ

/*
Prompt:
You are a Javascript Developer. Write the JS code to reverse a given string using a loop and print the result using console.log(). Write comments to explain each part
*/