enum Direction {
    Up,
    Down,
    Left,
    Right
}
console.log("Task 1:");
console.log(Direction.Up, Direction.Down, Direction.Left, Direction.Right);

enum Priority {
    Low = 1,
    Medium,
    High
}

enum HTTPStatus {
    OK = 200,
    NotFound = 404,
    ServerError = 500
}
console.log("Task 2:");
console.log(Priority.Low, Priority.Medium, Priority.High, "|", HTTPStatus.NotFound);

console.log("Task 3:");
console.log(Direction[2]);
console.log("Saved value 3 means:", Direction[3]);

function isUrgent(priority : Priority): boolean {
    if(priority === Priority.High) return true;
    return false;
}

console.log(isUrgent(Priority.Medium), isUrgent(Priority.High));

console.log("\nPart B:\n")

enum OrderStatus {
    Pending = "PENDING",
    Shipped = "SHIPPED",
    Delivered = "DELIVERED"
}

let orderStat: OrderStatus = OrderStatus.Pending;
orderStat = OrderStatus.Shipped;
// orderStat = "SHIPPED"
console.log("Task 5:");
console.log(orderStat);

function getMessage (s : OrderStatus): string {
    switch(s) {
        case OrderStatus.Pending: return "Your order is being prepared";
        case OrderStatus.Shipped: return "Your order is on the way";
        case OrderStatus.Delivered: return "Your order has arrived";
    }
}

console.log("Task 6:");
console.log(getMessage(OrderStatus.Pending));

console.log("Task 7:")
console.log(Object.values(OrderStatus));
console.log(Object.keys(Direction));
console.log(Object.keys(Direction).filter((key) => isNaN(Number(key))));


function toOrderStatus(input: string): OrderStatus | undefined {
    switch(input) {
        case OrderStatus.Pending: return OrderStatus.Pending;
        case OrderStatus.Shipped: return OrderStatus.Shipped;
        case OrderStatus.Delivered: return OrderStatus.Delivered;
        default: return undefined;
    }
}
console.log("Task 8:")
console.log(toOrderStatus("DELIVERED"), toOrderStatus("LOST"));