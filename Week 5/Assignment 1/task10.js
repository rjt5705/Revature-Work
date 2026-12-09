class Employee {
  constructor(name, id, salary) {
    this.name = name;
    this.id = id;
    this.salary = salary;
  }

  displayDetails() {
    console.log("Name:", this.name);
    console.log("ID:", this.id);
    console.log("Salary:", this.salary);
  }
}

class PermanentEmployee extends Employee {
  constructor(name, id, salary, bonus) {
    super(name, id, salary); // call parent constructor
    this.bonus = bonus;
  }

  // Override displayDetails to include bonus and total salary
  displayDetails() {
    super.displayDetails();
    console.log("Bonus:", this.bonus);
    console.log("Total Salary:", this.salary + this.bonus);
  }
}

// Create objects
const emp = new Employee("Ravi Kumar", "E001", 40000);
const permEmp = new PermanentEmployee("Sneha Patel", "P101", 50000, 10000);

console.log("--- Employee ---");
emp.displayDetails();

console.log("\n--- Permanent Employee ---");
permEmp.displayDetails();

/*
Prompt:
You are a Javascript Developer. Write the JS code to implement inheritance using classes:
Create a class Employee with the properties name, id and salary, and a method displayDetails().
Create a class PermanentEmployee that extends Employee and adds a bonus property.
Use super() in the PermanentEmployee constructor.
Override displayDetails() in PermanentEmployee to also show the bonus and total salary (salary + bonus).
Create an object of each class and call displayDetails().
*/