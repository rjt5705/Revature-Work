function isValidJSON(text) {
    try {
    JSON.parse(text);
    return true;
  } catch (error) {
    console.log(`Invalid JSON: ${error.message}`);
    return false;
  }
}

const testStrings = [
  '{"name": "Asha", "age": 25}',
  "{'name': 'Asha'}",
  '{"name": "Asha", "age": 25,}',
  '[1, 2, 3]',
  '{name: "Asha"}'
];

testStrings.forEach(str => {
  console.log(`Testing: ${str}`);
  console.log(`Result: ${isValidJSON(str)}\n`);
});