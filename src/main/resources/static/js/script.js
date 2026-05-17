async function login() {
    const email = document.getElementById("login-username").value;
    const password = document.getElementById("login-password").value;

    const response = await fetch(`${API_BASE_URL}/api/user/login`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ email, password })
    });

    if (response.ok) {
        const user = await response.json();
        localStorage.setItem("user", JSON.stringify(user));
        
        if (user.role === "ADMIN") {
            window.location.href = "/admin.html";
        }
        else {
            window.location.href = "/home.html";
        }
    } else if (response.status === 403) {
        alert("Your account is banned");
        return;
    } else {
        alert("Invalid credentials");
    }
}

async function signup() {
    const email = document.getElementById("signup-email").value;
    const name = document.getElementById("signup-name").value;
    const password = document.getElementById("signup-password").value;
    const confirm = document.getElementById("signup-confirm").value;

    if (password !== confirm) {
        alert("Passwords do not match");
        return;
    }

    const response = await fetch(`${API_BASE_URL}/api/user/register`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ email, name, password })
    });

    if (response.ok) {
        const user = await response.json();
        localStorage.setItem("user", JSON.stringify(user));
        window.location.href = "/home.html";
    } else {
        alert("Email already exists");
    }
}

async function searchRides() {

    const from = document.getElementById("from").value;
    const to = document.getElementById("to").value;
    const day = document.getElementById("day").value;

    if (!from || !to || !day) {
        return;
    }

    const user = JSON.parse(localStorage.getItem("user"));
    let userReservations = [];

    if (user) {
        const res = await fetch(`${API_BASE_URL}/api/reservations/passenger?id=${user.id}`);
        userReservations = await res.json();
    }

    try {

        const response = await fetch(
            `${API_BASE_URL}/api/rides/search?from=${from}&to=${to}&date=${day}`
        );

        const rides = await response.json();

        const container =
            document.getElementById("rides-container");

        container.innerHTML = "";

        if (rides.length === 0) {

            container.innerHTML = "<p>Neboli nájdené žiadne jazdy.</p>";
            return;
        }

        for (const ride of rides) {
            const reservation = userReservations.find(r => r.rideId === ride.id);

            if (reservation && reservation.status !== "PENDING") {
                continue;
            }

            const driverRes = await fetch(`${API_BASE_URL}/api/user?id=${ride.driverId}`);
            const driver = await driverRes.json();

            const isBooked = userReservations.some(r => r.rideId === ride.id);

            const user = JSON.parse(localStorage.getItem("user"));
            const bookButton = user
                ? isBooked
                    ? `<button class="book-btn booked" onclick="cancelReservation(event, ${ride.id})">Booked</button>`
                    : `<button class="book-btn" onclick="bookRide(event, ${ride.id})">Book</button>`
                : "";

            container.innerHTML += `
                <div class="ride-card">
                    <div class="ride-header">
                        <h3>${ride.fromCity} → ${ride.toCity}</h3>
                        <div class="ride-price">${ride.price} €</div>
                    </div>

                    <p><strong>Šofér:</strong> ${driver.name}</p>
                    <p><strong>Odchod:</strong> ${ride.departureTime.split("T")[1]}</p>
                    <p><strong>Vozidlo:</strong> ${ride.vehicleEcv}</p>
                    <p><strong>Voľné miesta:</strong> ${ride.seats}</p>

                    ${bookButton}
                </div>
            `;
        }


    } catch (error) {

        console.error(error);

        document.getElementById("rides-container").innerHTML =
            "<p>Chyba pri načítaní jázd.</p>";
    }
}


function openLogin() {
    document.getElementById("login-modal").style.display = "block";
}

function closeLogin() {
    document.getElementById("login-modal").style.display = "none";
}

function openSignup() {
    document.getElementById("signup-modal").style.display = "block";
}

function closeSignup() {
    document.getElementById("signup-modal").style.display = "none";
}

window.onclick = function(event) {
    const loginModal = document.getElementById("login-modal");
    const signupModal = document.getElementById("signup-modal");

    if (event.target === loginModal) loginModal.style.display = "none";
    if (event.target === signupModal) signupModal.style.display = "none";
}

function toggleMenu() {
    const menu = document.getElementById("mobile-menu");
    menu.style.display = menu.style.display === "flex" ? "none" : "flex";
}



