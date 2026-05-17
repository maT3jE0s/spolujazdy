const user = JSON.parse(localStorage.getItem("user"));

if (!user || user.role !== "ADMIN") {
    window.location.href = "/index.html";
}

function goDashboard() {
    window.location.href = "/admin.html";
}

function goToUsersManagement() {
    window.location.href = "/admin-users.html";
}

function goToRidesManagement() {
    window.location.href = "/admin-rides.html";
}

function goToReservationsManagement() {
    window.location.href = "/admin-reservations.html";
}

function goToStatistics() {
    window.location.href = "/admin-statistics.html";
}

function logout() {
    localStorage.removeItem("user");
    window.location.href = "/index.html";
}