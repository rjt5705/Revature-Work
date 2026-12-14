class Book {
    title : string = "";
    author : string = "";

    constructor(title : string, author : string) {
        this.title = title;
        this.author = author;
    }

    getInfo(): string  {
        return `${this.title} by ${this.author}`;
    }
}

let book = new Book("TypeScript Basics", "Asha");
console.log(book.getInfo());

class LibraryMember {
    readonly memberId: string = "";
    private borrowedCount : number = 0;

    constructor(memberId : string) {
        this.memberId = memberId;
    }

    borrow() {
        if(this.borrowedCount == 3) {
            console.log("Limit reached: you can borrow only 3 books");
        } else {
            this.borrowedCount++;
        }
    }

    getBorrowedCount(): number {
        return this.borrowedCount;
    }
}

let member = new LibraryMember("M-101");
member.borrow();
member.borrow();
member.borrow();
member.borrow();
console.log(`${member.memberId} has borrowed ${member.getBorrowedCount()}`);

class Laptop {
    public brand : string = "";
    private price : number = 0;

    constructor(brand : string, price : number) {
        this.brand = brand;
        this.price = price;
    }

    priceAfterDiscount(percent : number): number {
        return (1 - percent) * this.price;
    }
}

let laptop = new Laptop("Dell", 50000);
console.log(`${laptop.brand} after 10% discount: ${laptop.priceAfterDiscount(0.1)}`);

class Result {
    private score : number = 0;

    set_score(value : number) {
        if(value >= 0 && value <= 100) {
            this.score = value;
        } else {
            console.log(`Invalid score: ${value}`);
        }
    }

    get_grade(): string {
        if(this.score >= 90) {
            return "A";
        } else if (this.score >= 75) {
            return "B";
        } else if (this.score >= 50) {
            return "C";
        }
        return "F";
    }
}

let result = new Result();
result.set_score(120);
result.set_score(82);
console.log(`Grade: ${result.get_grade()}`);

class IdGenerator {
    static nextId = 1;

    static generate(): string {
        let temp : string = `EMP-${IdGenerator.nextId}`;
        IdGenerator.nextId++;
        return temp;
    }
}

console.log(IdGenerator.generate(),IdGenerator.generate(),IdGenerator.generate());

class Employee {
    name : string = "";
    salary : number = 0;

    constructor(name : string, salary : number) {
        this.name = name;
        this.salary = salary;
    }

    describe() {
        return `${this.name} earns $${this.salary}`;
    }
}

class Manager extends Employee {
    teamSize : number = 0;
    constructor(name : string, salary : number, teamSize : number) {
        super(name, salary);
        this.teamSize = teamSize;
    }

    describe(): string {
        return `${super.describe()} and manages ${this.teamSize} people`;
    }
}

let employee = new Employee("Ravi", 40000);
let manager = new Manager("Meera", 90000, 5);
console.log(employee.describe());
console.log(manager.describe());

abstract class Vehicle {
    name : string = "";

    constructor(name : string) {
        this.name = name;
    }

    abstract wheels(): number;

    info() : string {
        return `${this.name} has ${this.wheels()} wheels`;
    }
}

class Car extends Vehicle {
    constructor(name : string) {
        super(name);
    }

    wheels() {
        return 4;
    }
}

class Bike extends Vehicle {
        constructor(name : string) {
        super(name);
    }

    wheels() {
        return 2;
    }
}

const vechicles : Vehicle[] = [new Car("Swift"), new Bike("Pulsar")];
vechicles.forEach(vechicle => console.log(vechicle.info()));

interface Payable {
    pay(amount : number): string;
}

class UpiPayment implements Payable {
    upiId : string = "";

    constructor(upiId : string) {
        this.upiId = upiId;
    }

    pay(amount : number) {
        return `Paid $${amount} using UPI ${this.upiId}`
    }
}

class CardPayment implements Payable {
    cardId : string = "";

    constructor(cardId : string) {
        this.cardId = cardId;
    }

    pay(amount : number) {
        return `Paid $${amount} using card ending in ${this.cardId}`;
    }
}

const payments: Payable[] = [
  new UpiPayment("asha@okbank"),
  new CardPayment("4321"),
];

for (const payment of payments) {
  console.log(payment.pay(500));
}