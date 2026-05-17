async function loadReservations() {
    const res = await fetch(`${API_BASE_URL}/api/reservations/passenger?id=${user.id}`);
    const reservations = await res.json();

    const container = document.getElementById("my-reservations-container");
    container.innerHTML = "";

   for (const r of reservations) {

        const rideRes = await fetch(`${API_BASE_URL}/api/rides/ride?id=${r.rideId}`);
        const ride = await rideRes.json();

        const driverRes = await fetch(`${API_BASE_URL}/api/user?id=${ride.driverId}`);
        const driver = await driverRes.json();

        const statusClass =
            r.status === "APPROVED" ? "status-approved" :
            r.status === "REJECTED" ? "status-rejected" :
            "status-pending";

        container.innerHTML += `
            <div class="ride-card reservation-ride-card">

                <div class="ride-header">
                    <h3>${ride.fromCity} → ${ride.toCity}</h3>

                    <div class="ride-price">
                        ${ride.price} €
                    </div>
                </div>

                <p>Driver: ${driver.name}</p>
                <p>Vehicle: ${ride.vehicleEcv}</p>
                <p>Date: ${ride.departureTime.split("T")[0]} ${ride.departureTime.split("T")[1]}</p>

                <p>
                    Status:
                    <span class="status ${statusClass}">
                        ${r.status}
                    </span>
                </p>

                ${
                    r.status === "PENDING"
                    ? `
                        <button
                            class="cancel-reservation-btn"
                            onclick="cancel(${r.rideId})"
                        >
                            Cancel Reservation
                        </button>
                    `
                    : ""
                }

            </div>
        `;
    }
}

async function cancel(rideId) {
    await fetch(`${API_BASE_URL}/api/reservations`, {
        method: "DELETE",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
            rideId: rideId,
            passengerId: user.id
        })
    });

    const res = await fetch(`${API_BASE_URL}/api/reservations/passenger?id=${user.id}`);
    const reservations = await res.json();
    if (reservations.length == 0) {
        goToHomepage();
    }

    loadReservations();
}

loadReservations();

