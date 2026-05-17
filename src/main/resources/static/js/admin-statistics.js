async function loadStatistics() {
    const res = await fetch(`${API_BASE_URL}/api/admin/statistics`);
    const data = await res.json();

    document.getElementById("stat-users").innerText = data.totalUsers;
    document.getElementById("stat-rides").innerText = data.totalRides;
    document.getElementById("stat-reservations").innerText = data.totalReservations;
    document.getElementById("stat-revenue").innerText = data.totalRevenue + " €";

    new Chart(document.getElementById("chartRides"), {
        type: "line",
        data: {
            labels: data.dailyRides.labels,
            datasets: [{
                label: "Rides",
                data: data.dailyRides.values,
                borderColor: "#1e88e5",
                backgroundColor: "rgba(30,136,229,0.2)",
                fill: true,
                tension: 0.3
            }]
        }
    });

    new Chart(document.getElementById("chartReservations"), {
        type: "line",
        data: {
            labels: data.dailyReservations.labels,
            datasets: [{
                label: "Reservations",
                data: data.dailyReservations.values,
                borderColor: "#43a047",
                backgroundColor: "rgba(67,160,71,0.2)",
                fill: true,
                tension: 0.3
            }]
        }
    });

    new Chart(document.getElementById("chartDrivers"), {
        type: "bar",
        data: {
            labels: data.topDrivers.labels,
            datasets: [{
                label: "Rides",
                data: data.topDrivers.values,
                backgroundColor: "#1e88e5"
            }]
        }
    });

    new Chart(document.getElementById("chartRoutes"), {
        type: "bar",
        data: {
            labels: data.popularRoutes.labels,
            datasets: [{
                label: "Trips",
                data: data.popularRoutes.values,
                backgroundColor: "#e53935"
            }]
        }
    });

    new Chart(document.getElementById("chartUserTypes"), {
        type: "pie",
        data: {
            labels: ["Drivers", "Users", "Admins"],
            datasets: [{
                data: [
                    data.userTypes.drivers,
                    data.userTypes.users,
                    data.userTypes.admins
                ],
                backgroundColor: ["#1e88e5", "#43a047", "#fbc02d"]
            }]
        }
    });

    new Chart(document.getElementById("chartReservationStatus"), {
        type: "doughnut",
        data: {
            labels: ["Pending", "Approved", "Rejected"],
            datasets: [{
                data: [
                    data.reservationStatus.pending,
                    data.reservationStatus.approved,
                    data.reservationStatus.rejected
                ],
                backgroundColor: ["#fbc02d", "#43a047", "#e53935"]
            }]
        }
    });

    new Chart(document.getElementById("chartRevenueDrivers"), {
        type: "bar",
        data: {
            labels: data.revenueDrivers.labels,
            datasets: [{
                label: "€",
                data: data.revenueDrivers.values,
                backgroundColor: "#1e88e5"
            }]
        }
    });

    new Chart(document.getElementById("chartRevenueDaily"), {
        type: "line",
        data: {
            labels: data.revenueDaily.labels,
            datasets: [{
                label: "Revenue €",
                data: data.revenueDaily.values,
                borderColor: "#8e24aa",
                backgroundColor: "rgba(142,36,170,0.2)",
                fill: true,
                tension: 0.3
            }]
        }
    });

}

loadStatistics();
