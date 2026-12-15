// export {};

interface LibraryItem {
    id: number;
    title: string;
    author: string;
    copies: number;
    isbn?: string;
}

// Derived types: NewItem, ItemUpdate, ItemSummary, CatalogRecord
type NewItem = Omit<LibraryItem, "id">;
type ItemUpdate = Partial<NewItem>;
type ItemSummary = Pick<LibraryItem, "title" | "author">;
type CatalogRecord = Readonly<Required<LibraryItem>>;

// Loan tuple type
type Loan = [itemId: number, borrower: string, days: number];

const inventory: LibraryItem[] = [];
let nextId = 1;

// addItem(), updateItem(), getField()
function addItem(item: NewItem) {
    const created: LibraryItem = { id: nextId++, ...item };
    inventory.push(created);
    return created;
}

function updateItem(id : number, changes: ItemUpdate) {
    const i = inventory.findIndex(item => item.id === id);
    inventory[i] = {...inventory[i]!, ...changes};
}

function getField<K extends keyof LibraryItem>(item: LibraryItem, key: K) {
    return item[key];
}

function toCatalogRecord(item: LibraryItem): CatalogRecord {
  return { ...item, isbn: item.isbn ?? "N/A" };
}

// Add items and print inventory
addItem({ title: "Clean Code", author: "Robert C. Martin", copies: 3, isbn: "9780132350884" });
addItem({ title: "Refactoring", author: "Martin Fowler", copies: 2 });
console.log("Inventory:");
for (const item of inventory) {
  const summary: ItemSummary = { title: item.title, author: item.author };
  console.log(`${item.id}. ${summary.title} by ${summary.author} (${getField(item, "copies")} copies)`);
}

// Update copies
const updated = updateItem(2, { copies: 5 });
console.log();
console.log(`Updated copies of "${updated?.title}": ${updated?.copies}`);

// Print loans
const loans: Loan[] = [
  [1, "Amit", 14],
  [2, "Priya", 7],
];
console.log();
console.log("Loans:");
for (const [itemId, borrower, days] of loans) {
  const title = inventory.find((i) => i.id === itemId)?.title;
  console.log(`${borrower} borrowed "${title}" for ${days} days`);
}

// Print a read-only catalog record
const record = toCatalogRecord(inventory[1]);
console.log();
console.log(`Catalog Record: ${record.id} | ${record.title} | ISBN: ${record.isbn}`);