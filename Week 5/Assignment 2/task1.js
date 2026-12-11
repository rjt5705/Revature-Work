let product = {
  id: 1,
  name: "Mouse",
  price: 19.99,
  inStock: true,
  tags: ["electronics", "accessories", "computer"],
  createdOn: new Date(),
  discount: undefined,
  getLabel: function() {
    return `${this.name} - $${this.price}`;
  }
};

const jsonString = JSON.stringify(product);
console.log("Stringified JSON:", jsonString);

const parsedProduct = JSON.parse(jsonString);
console.log("Parsed Object:", parsedProduct);