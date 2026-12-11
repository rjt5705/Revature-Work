document.getElementById("loadBtn").addEventListener("click", () => {
  const resultDiv = document.getElementById("result");
  resultDiv.innerHTML = "Loading...";

  fetch("https://jsonplaceholder.typicode.com/users")
    .then(response => {
      if (!response.ok) throw new Error("Network response was not ok");
      return response.json();
    })
    .then(users => {
      resultDiv.innerHTML = ""; 
      users.forEach(user => {
        const card = document.createElement("div");
        card.style.border = "1px solid #ccc";
        card.style.margin = "10px";
        card.style.padding = "10px";
        card.style.borderRadius = "5px";

        const name = document.createElement("h3");
        name.textContent = user.name;
        
        const email = document.createElement("p");
        email.textContent = `Email: ${user.email}`;
        
        const city = document.createElement("p");
        city.textContent = `City: ${user.address.city}`;

        card.appendChild(name);
        card.appendChild(email);
        card.appendChild(city);
        resultDiv.appendChild(card);
      });
    })
    .catch(error => {
      resultDiv.innerHTML = `<p style="color:red;">Error: ${error.message}</p>`;
    });
});