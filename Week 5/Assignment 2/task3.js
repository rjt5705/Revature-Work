const orderJSON = '{"orderId": 1042, "customer": {"name": "Ravi", "city": "Pune"}, "items": [{"item": "Pen", "price": 20, "qty": 5}, {"item": "Book", "price": 350, "qty": 2}, {"item": "Bag", "price": 900, "qty": 1}]}';

let order = JSON.parse(orderJSON);

console.log(`Customer: ${order.customer.name}, City: ${order.customer.city}`);

order.items.map(item => {
  console.log(`${item.item} * ${item.qty} = ${item.price * item.qty}`);
});

let total = order.items.reduce((sum, item) => sum + (item.price * item.qty), 0);
console.log(`Order Total: ₹${total}`);

order.status = "PLACED";
console.log(JSON.stringify(order, null, 2));