function countVowels(str) {
  const vowels = "aeiouAEIOU";
  let count = 0;
  for (const ch of str) {
    if (vowels.includes(ch)) {
      count++;
    }
  }
  return count;
}

console.log(countVowels("hello world")); // 3
console.log(countVowels("JavaScript Basics")); // 5

/*
Prompt: 
You are a JavaScript Developer. Write the JS function that counts and returns the number of vowels (a, e, i, o, u) in a given string.
*/