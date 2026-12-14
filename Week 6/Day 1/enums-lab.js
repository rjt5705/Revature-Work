"use strict";
var Direction;
(function (Direction) {
    Direction[Direction["Up"] = 0] = "Up";
    Direction[Direction["Down"] = 1] = "Down";
    Direction[Direction["Left"] = 2] = "Left";
    Direction[Direction["Right"] = 3] = "Right";
})(Direction || (Direction = {}));
console.log("Task 1:");
console.log(Direction.Up, Direction.Down, Direction.Left, Direction.Right);
var Priority;
(function (Priority) {
    Priority[Priority["Low"] = 1] = "Low";
    Priority[Priority["Medium"] = 2] = "Medium";
    Priority[Priority["High"] = 3] = "High";
})(Priority || (Priority = {}));
var HTTPStatus;
(function (HTTPStatus) {
    HTTPStatus[HTTPStatus["OK"] = 200] = "OK";
    HTTPStatus[HTTPStatus["NotFound"] = 404] = "NotFound";
    HTTPStatus[HTTPStatus["ServerError"] = 500] = "ServerError";
})(HTTPStatus || (HTTPStatus = {}));
console.log("Task 2:");
console.log(Priority.Low, Priority.Medium, Priority.High, "|", HTTPStatus.NotFound);
console.log("Task 3:");
console.log(Direction[2]);
console.log("Saved value 3 means:", Direction[3]);
function isUrgent(priority) {
    if (priority === Priority.High)
        return true;
    return false;
}
console.log(isUrgent(Priority.Medium), isUrgent(Priority.High));
console.log("\nPart B:\n");
var OrderStatus;
(function (OrderStatus) {
    OrderStatus["Pending"] = "PENDING";
    OrderStatus["Shipped"] = "SHIPPED";
    OrderStatus["Delivered"] = "DELIVERED";
})(OrderStatus || (OrderStatus = {}));
let orderStat = OrderStatus.Pending;
orderStat = OrderStatus.Shipped;
// orderStat = "SHIPPED"
console.log("Task 5:");
console.log(orderStat);
function getMessage(s) {
    switch (s) {
        case OrderStatus.Pending: return "Your order is being prepared";
        case OrderStatus.Shipped: return "Your order is on the way";
        case OrderStatus.Delivered: return "Your order has arrived";
    }
}
console.log("Task 6:");
console.log(getMessage(OrderStatus.Pending));
console.log("Task 7:");
console.log(Object.values(OrderStatus));
console.log(Object.keys(Direction));
console.log(Object.keys(Direction).filter((key) => isNaN(Number(key))));
function toOrderStatus(input) {
    switch (input) {
        case OrderStatus.Pending: return OrderStatus.Pending;
        case OrderStatus.Shipped: return OrderStatus.Shipped;
        case OrderStatus.Delivered: return OrderStatus.Delivered;
        default: return undefined;
    }
}
console.log("Task 8:");
console.log(toOrderStatus("DELIVERED"), toOrderStatus("LOST"));
