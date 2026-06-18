
const API = "http://localhost:8080";

let vehicleId = null;
let ticketId = null;

/* =========================
   REGISTER VEHICLE
========================= */
async function registerVehicle() {

    const vehicle = {
        number: document.getElementById("number").value,
        make: document.getElementById("make").value,
        model: document.getElementById("model").value,
        type: document.getElementById("type").value
    };

    try {
        const res = await fetch(`${API}/vehicles`, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(vehicle)
        });

        if (!res.ok) throw new Error(await res.text());

        const data = await res.json();

        vehicleId = data.id;
        localStorage.setItem("vehicleId", vehicleId);

        document.getElementById("out").innerText =
            `Vehicle Registered:\n\nID: ${data.id}\nNumber: ${data.number}\nMake: ${data.make}\nModel: ${data.model}\nType: ${data.type}`;

    } catch (err) {
        document.getElementById("out").innerText =
            "Register failed: " + err.message;
    }
}

/* =========================
   LOAD VEHICLES
========================= */
async function loadVehicles() {

    try {
        const res = await fetch(`${API}/vehicles`);
        const vehicles = await res.json();

        let html = "";

        vehicles.forEach(v => {
            html += `
                <div class="border p-2 mb-2">
                    <b>ID:</b> ${v.id}<br>
                    <b>Number:</b> ${v.number}<br>
                    <b>Make:</b> ${v.make}<br>
                    <b>Model:</b> ${v.model}<br>
                    <b>Type:</b> ${v.type}<br>

                    <button class="btn btn-sm btn-primary mt-2"
                        onclick='selectVehicle(${JSON.stringify(v)})'>
                        Select
                    </button>
                </div>
            `;
        });

        document.getElementById("vehicles").innerHTML = html;

    } catch (err) {
        document.getElementById("out").innerText =
            "Load vehicles failed: " + err.message;
    }
}

/* =========================
   SELECT VEHICLE
========================= */
function selectVehicle(v) {

    vehicleId = v.id;
    localStorage.setItem("vehicleId", vehicleId);

    document.getElementById("out").innerText =
        `Selected Vehicle:\n\nID: ${v.id}\nNumber: ${v.number}\nMake: ${v.make}\nModel: ${v.model}\nType: ${v.type}`;
}

/* =========================
   LOAD SPOTS
========================= */
async function loadSpots() {

    try {
        const res = await fetch(`${API}/parking/spots`);
        const spots = await res.json();

        let html = "";

        const available = spots.filter(s => s.status === "AVAILABLE").length;

        html += `<div class="alert alert-info">
                    Available: ${available} / ${spots.length}
                 </div>`;

        spots.forEach(s => {
            html += `
                <div class="border p-2 mb-2">
                    <b>${s.spotNumber}</b> - ${s.type}
                    <span class="float-end badge ${s.status === "AVAILABLE" ? "bg-success" : "bg-danger"}">
                        ${s.status}
                    </span>
                </div>
            `;
        });

        document.getElementById("spots").innerHTML = html;

    } catch (err) {
        document.getElementById("out").innerText =
            "Load spots failed: " + err.message;
    }
}

/* =========================
   RESERVE VEHICLE
========================= */
async function reserveVehicle() {

    vehicleId = localStorage.getItem("vehicleId");

    if (!vehicleId) {
        alert("Select or register a vehicle first");
        return;
    }

    try {
        const res = await fetch(`${API}/parking/reserve?vehicleId=${vehicleId}`, {
            method: "POST"
        });

        const ticket = await res.json();

        ticketId = ticket.id;
        localStorage.setItem("ticketId", ticketId);

        document.getElementById("ticketBox").innerText =
            "Active Ticket: " + ticket.id;

        loadSpots();

    } catch (err) {
        document.getElementById("out").innerText =
            "Reserve failed: " + err.message;
    }
}

/* =========================
   EXIT VEHICLE
========================= */
async function exitVehicle() {

    const ticketId = localStorage.getItem("ticketId");

    if (!ticketId) {
        alert("No active ticket");
        return;
    }

    try {
        await fetch(`${API}/parking/exit/${ticketId}`, {
            method: "POST"
        });

        localStorage.removeItem("ticketId");

        document.getElementById("ticketBox").innerText =
            "No active ticket";

        loadSpots();

    } catch (err) {
        document.getElementById("out").innerText =
            "Exit failed: " + err.message;
    }
}

/* =========================
   LOGOUT (FIXED + WORKING)
========================= */
window.logout = function () {

    console.log("logout clicked");

    localStorage.removeItem("vehicleId");
    localStorage.removeItem("ticketId");

    vehicleId = null;
    ticketId = null;

    const vehicles = document.getElementById("vehicles");
    const spots = document.getElementById("spots");
    const ticketBox = document.getElementById("ticketBox");
    const out = document.getElementById("out");

    if (vehicles) vehicles.innerHTML = "";
    if (spots) spots.innerHTML = "";
    if (ticketBox) ticketBox.innerText = "No active ticket";
    if (out) out.innerText = "Logged out successfully";

    // redirect to login page
    window.location.href = "/login.html";
};