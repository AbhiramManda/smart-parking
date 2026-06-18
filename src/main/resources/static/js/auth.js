function getUsers() {
    return JSON.parse(localStorage.getItem("users") || "[]");
}

function saveUsers(users) {
    localStorage.setItem("users", JSON.stringify(users));
}

/* -------------------------
   SIGNUP
--------------------------*/
function signup() {

    const username = document.getElementById("username").value.trim();
    const password = document.getElementById("password").value.trim();

    const msg = document.getElementById("msg");

    if (!username || !password) {
        msg.style.color = "red";
        msg.innerText = "Please enter username and password";
        return;
    }

    let users = getUsers();

    const exists = users.find(u => u.username === username);

    if (exists) {
        msg.style.color = "red";
        msg.innerText = "User already exists!";
        return;
    }

    users.push({ username, password });
    saveUsers(users);

    msg.style.color = "green";
    msg.innerText = "Account created! Redirecting to login...";

    setTimeout(() => {
        window.location.href = "/login.html";
    }, 1200);
}

/* -------------------------
   LOGIN
--------------------------*/
function login() {

    const username = document.getElementById("username").value.trim();
    const password = document.getElementById("password").value.trim();

    const msg = document.getElementById("msg");

    let users = getUsers();

    const user = users.find(u =>
        u.username === username && u.password === password
    );

    if (!user) {
        msg.style.color = "red";
        msg.innerText = "Invalid credentials";
        return;
    }

    localStorage.setItem("loggedInUser", username);

    msg.style.color = "green";
    msg.innerText = "Login successful! Redirecting...";

    setTimeout(() => {
        window.location.href = "/index.html";
    }, 800);
}

/* -------------------------
   PROTECT DASHBOARD
--------------------------*/
if (window.location.pathname.includes("index")) {
    if (!localStorage.getItem("loggedInUser")) {
        window.location.href = "/login.html";
    }
}