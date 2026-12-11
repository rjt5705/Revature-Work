function checkStock(item, qty) {
  const stock = { pen: 10, book: 3, bag: 0 };
  return new Promise((resolve, reject) => {
    setTimeout(() => {
      if (stock[item] !== undefined && stock[item] >= qty) {
        resolve(`${qty} ${item}(s) available`);
      } else {
        reject(new Error(`Out of stock: ${item}`));
      }
    }, 1000);
  });
}

checkStock("pen", 5)
  .then(res => console.log(res))
  .catch(err => console.log(err.message))
  .finally(() => console.log("Stock check complete"));

checkStock("bag", 1)
  .then(res => console.log(res))
  .catch(err => console.log(err.message))
  .finally(() => console.log("Stock check complete"));

checkStock("book", 5)
  .then(res => console.log(res))
  .catch(err => console.log(err.message))
  .finally(() => console.log("Stock check complete"));