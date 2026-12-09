const student = {
  name: "Aarav Sharma",
  rollNo: 101,
  marks: [85, 90, 78],

  // Method to compute average of marks
  getAverage() {
    const total = this.marks.reduce((acc, m) => acc + m, 0);
    return total / this.marks.length;
  }
};

console.log("Name:", student.name);
console.log("Roll No:", student.rollNo);
console.log("Marks:", student.marks.join(", "));
console.log("Average:", student.getAverage());

/*
Prompt:
You are a Javascript Developer. Write the JS code to create a student object with the properties name, rollNo and marks (an array of 3 subject marks).
Add a method getAverage() that returns the average of the marks.
Print the student's details and average.
*/