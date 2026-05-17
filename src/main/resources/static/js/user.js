const user = JSON.parse(localStorage.getItem("user"));

if (!user) {
    window.location.href = "/index.html";
}


window.addEventListener("DOMContentLoaded", updateProfileMenu);

async function updateProfileMenu() {
    const user = JSON.parse(localStorage.getItem("user"));
    const menu = document.getElementById("profile-menu");

    if (!user) return;

    menu.innerHTML = `
        <div onclick="goToProfile()">Profile</div>
        <div onclick="logout()">Log out</div>
    `;

    if (user.role === "DRIVER") {
        const myRides = document.createElement("div");
        myRides.textContent = "My rides";
        myRides.onclick = () => window.location.href = "/my-rides.html";
        menu.prepend(myRides);
    }

    try {
        const res = await fetch(`${API_BASE_URL}/api/reservations/passenger?id=${user.id}`);
        const reservations = await res.json();

        if (reservations.length > 0) {
            const myRes = document.createElement("div");
            myRes.textContent = "My reservations";
            myRes.onclick = () => window.location.href = "/my-reservations.html";
            menu.prepend(myRes);
        }
    } catch (e) {
        console.error("user does not have reservations", e);
    }
}


function toggleProfileMenu(event) {
    event.stopPropagation();
    const menu = document.getElementById("profile-menu");
    menu.style.display = menu.style.display === "block" ? "none" : "block";
}

window.addEventListener("click", function(event) {

    const menu = document.getElementById("profile-menu");
    const profileIcon = document.querySelector(".profile-icon");

    if (
        !menu.contains(event.target) &&
        !profileIcon.contains(event.target)
    ) {
        menu.style.display = "none";
    }
});

function goToHomepage() {
    window.location.href = "/home.html";
}

function goToProfile() {
    window.location.href = "/profile.html";
}

function logout() {
    localStorage.removeItem("user");
    window.location.href = "/index.html";
}

window.addEventListener("DOMContentLoaded", () => {
    const user = JSON.parse(localStorage.getItem("user"));
    const headerPhoto = document.getElementById("header-profile-photo");

    if (user && headerPhoto) {
        if (user.photo) {
            headerPhoto.src = user.photo;
        } else {
            headerPhoto.src = "/images/account.png";
        }
    }
});

async function bookRide(event, rideId) {
    event.stopPropagation();

    const response = await fetch(`${API_BASE_URL}/api/reservations`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
            rideId: rideId,
            passengerId: user.id
        })
    });

    if (response.ok) {
        await updateProfileMenu();
        searchRides();
    }
}

async function cancelReservation(event, rideId) {
    event.stopPropagation();

    const user = JSON.parse(localStorage.getItem("user"));
    if (!user) return;

    const response = await fetch(`${API_BASE_URL}/api/reservations`, {
        method: "DELETE",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
            rideId: rideId,
            passengerId: user.id
        })
    });

    if (response.ok) {
        await updateProfileMenu();
        searchRides();
    }
}
