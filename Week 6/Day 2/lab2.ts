export {};

interface Product {
    id: number;
    name: string;
    price: number;
    category: string;
}

// Create ProductKeys using keyof
type ProductKey = keyof Product;
let key1 : ProductKey = "id";
let key2 : ProductKey = "name";
let key3 : ProductKey = "price";
let key4 : ProductKey = "category";

// Create product object
const laptop: Product = {
  id: 1,
  name: "Laptop",
  price: 55000,
  category: "Electronics",
};

// Create displayProductProperty() function
function displayProductProperty(product : Product, key : keyof Product): void{
    console.log(`Product Property: ${key}\n Value: ${product[key]}`);
}

// Call the function
displayProductProperty(laptop, "id");