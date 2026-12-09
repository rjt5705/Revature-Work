const principal = 1000;
const rate = 5;
const time = 2;

const simpleInterest = (principal * rate * time) / 100;
const totalAmount = principal + simpleInterest;

console.log(`Simple interest: ${simpleInterest}`);
console.log(`Total amount: ${totalAmount}`);

/*
Prompt:
You are a Javascript Developer. Write the JS code to calculate the simple interest for a given principal, rate of interest and time period.
Use the formula: SI = (P × R × T) / 100
Print the simple interest and the total amount (P + SI) using the console.log()


*/