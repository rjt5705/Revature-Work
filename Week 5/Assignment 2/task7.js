function getPost(id) {
  const resultDiv = document.getElementById("postResult");
  resultDiv.textContent = "Loading...";

  fetch(`https://jsonplaceholder.typicode.com/posts/${id}`)
    .then(res => {
      if (!res.ok) {
        throw new Error(`HTTP Error: ${res.status}`);
      }
      return res.json();
    })
    .then(post => {
      resultDiv.innerHTML = `<h3>${post.title}</h3><p>${post.body}</p>`;
    })
    .catch(err => {
      resultDiv.innerHTML = `<p style="color:red;">Post not found (404) or error: ${err.message}</p>`;
    });
}

document.getElementById("fetchBtn").addEventListener("click", () => {
  const id = document.getElementById("postId").value;
  getPost(id);
});
