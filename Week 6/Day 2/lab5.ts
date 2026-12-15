// export {};

interface Vehicle {
    id?: number;
    brand?: string;
    model?: string;
}

// Use Required
type RegisteredVehicle = Required<Vehicle>;

// Use Readonly
type LockedVehicle = Readonly<RegisteredVehicle>;

// Create vehicle object
const vehicle : Vehicle = {id: 101, brand: "Toyota", model : "Innova"};

// Display vehicle details
console.log(`Vehicle ID: ${vehicle.id}\nVehicle Brand: ${vehicle.brand}\nVehicle Model: ${vehicle.model}`)

// Try modifying vehicle brand
// vehicle.brand = "new brand";