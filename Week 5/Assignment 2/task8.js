const newPost = {
  title: "My New Post",
  body: "This is the content of my post.",
  userId: 1
};

fetch("https://jsonplaceholder.typicode.com/posts", {
  method: "POST",
  headers: {
    "Content-Type": "application/json"
  },
  body: JSON.stringify(newPost)
})
  .then(res => {
    console.log("Response Status:", res.status); 
    if (!res.ok) throw new Error("Failed to create post");
    return res.json();
  })
  .then(data => {
    console.log("Server Response (JSON):", data);
    console.log("New Post ID assigned by server:", data.id);
  })
  .catch(err => console.error("Error:", err));
