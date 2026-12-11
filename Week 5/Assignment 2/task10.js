document.getElementById("dashBtn").addEventListener("click", async () => {
  const id = document.getElementById("userId").value;
  const dash = document.getElementById("dashboard");
  dash.innerHTML = "Loading...";

  const userUrl = `https://jsonplaceholder.typicode.com/users/${id}`;
  const postsUrl = `https://jsonplaceholder.typicode.com/posts?userId=${id}`;
  const todosUrl = `https://jsonplaceholder.typicode.com/todos?userId=${id}`;

  console.time("Parallel_Fetch");
  try {
    const [userRes, postsRes, todosRes] = await Promise.all([
      fetch(userUrl),
      fetch(postsUrl),
      fetch(todosUrl)
    ]);

    if (!userRes.ok || !postsRes.ok || !todosRes.ok) {
      throw new Error("One or more requests failed.");
    }

    const [user, posts, todos] = await Promise.all([
      userRes.json(),
      postsRes.json(),
      todosRes.json()
    ]);

    // Display Data
    const completedTodos = todos.filter(t => t.completed).length;
    const totalTodos = todos.length;
    const postTitles = posts.slice(0, 3).map(p => `<li>${p.title}</li>`).join("");

    dash.innerHTML = `
      <h2>${user.name} - ${user.company.name}</h2>
      <p>Total Posts: ${posts.length}</p>
      <ul>${postTitles}</ul>
      <p>Todos: ${completedTodos} of ${totalTodos} completed</p>
    `;
  } catch (err) {
    dash.innerHTML = `<p style="color:red;">Error: ${err.message}</p>`;
  } finally {
    console.timeEnd("Parallel_Fetch");
  }

  console.time("Sequential_Fetch");
  try {
    await fetch(userUrl);
    await fetch(postsUrl);
    await fetch(todosUrl);
  } catch (err) {
    console.error(err);
  } finally {
    console.timeEnd("Sequential_Fetch");
  }
});