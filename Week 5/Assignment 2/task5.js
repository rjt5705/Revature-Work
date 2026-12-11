function login(username) {
    return new Promise((resolve, reject) => {
        if (!username) {
            reject(new Error("Username cannot be empty"));
        } else {
            resolve({ id: 1, name: username });
        }
    });
}

function getCart(user) {
  return new Promise((resolve) => {
      resolve([{ item: "Pen", price: 20 }, { item: "Book", price: 350 }]); 
  });
}

function placeOrder(cart) {
  return new Promise((resolve) => {
      let total = cart.reduce((sum, item) => sum + item.price, 0);
      resolve(`Receipt: ${cart.length} items, Total: ${total}`);
  });
}

// login()
//   .then(user => {
//     console.log(`Logged in as ${user.name}`);
//     return getCart(user);
//   })
//   .then(cart => {
//     console.log("Cart fetched");
//     return placeOrder(cart);
//   })
//   .then(receipt => console.log(receipt))
//   .catch(err => console.error("Error:", err.message));

//   login("Ravi")
//   .then(user => {
//     console.log(`Logged in as ${user.name}`);
//     return getCart(user);
//   })
//   .then(cart => {
//     console.log("Cart fetched");
//     return placeOrder(cart);
//   })
//   .then(receipt => console.log(receipt))
//   .catch(err => console.error("Error:", err.message));