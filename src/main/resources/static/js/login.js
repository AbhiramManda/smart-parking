
function login() {

    const username = document.getElementById("username").value;
    const password = document.getElementById("password").value;

    const users = JSON.parse(localStorage.getItem("users") || "[]");

    const found = users.find(u =>
        u.username === username && u.password === password
    );

    if (!found) {
        document.getElementById("msg").innerText = "Invalid credentials";
        return;
    }

    localStorage.setItem("loggedInUser", username);

    window.location.href = "/index.html";
}

function signup() {

    const username = document.getElementById("username").value;
    const password = document.getElementById("password").value;

    if (!username || !password) {
        document.getElementById("msg").innerText = "Fill all fields";
        return;
    }

    let users = JSON.parse(localStorage.getItem("users") || "[]");

    const exists = users.find(u => u.username === username);

    if (exists) {
        document.getElementById("msg").innerText = "User already exists";
        return;
    }

    users.push({ username, password });

    localStorage.setItem("users", JSON.stringify(users));

    document.getElementById("msg").innerText =
        "Account created! Please login.";
}