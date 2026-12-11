async function getPostAsync(id) {
  const resultDiv = document.getElementById("postResult");
  resultDiv.textContent = "Loading...";

  try {
    const res = await fetch(`https://jsonplaceholder.typicode.com/posts/${id}`);
    if (!res.ok) {
      throw new Error(`HTTP Error: ${res.status}`);
    }
    const post = await res.json();
    resultDiv.innerHTML = `<h3>${post.title}</h3><p>${post.body}</p>`;
  } catch (err) {
    resultDiv.innerHTML = `<p style="color:red;">Post not found (404) or error: ${err.message}</p>`;
  } finally {
    console.log(`Finished fetching post ${id}`);
  }
}

document.getElementById("fetchBtn").addEventListener("click", () => {
  const id = document.getElementById("postId").value;
  getPostAsync(id);
});

async function loadSequentialPosts() {
  for (const id of [1, 2, 3]) {
    try {
      const res = await fetch(`https://jsonplaceholder.typicode.com/posts/${id}`);
      const post = await res.json();
      console.log(`Sequential Post ${id}: ${post.title}`);
    } catch (err) {
      console.log(`Error fetching ${id}: ${err.message}`);
    }
  }
}

document.getElementById("loadSequential").addEventListener("click", loadSequentialPosts);