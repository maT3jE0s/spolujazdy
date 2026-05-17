async function loadMyRides() {
    const res = await fetch(`${API_BASE_URL}/api/rides/driver?id=${user.id}`);
    const rides = await res.json();

    const container = document.getElementById("my-rides-container");
    container.innerHTML = "";

    for (const ride of rides) {

        const reservationsRes = await fetch(`${API_BASE_URL}/api/reservations/ride?id=${ride.id}`);
        const reservations = await reservationsRes.json();

        let html = `
            <div class="ride-card my-ride-card" onclick="openEditRide(${ride.id})">

                <div class="ride-header">
                    <h3>${ride.fromCity} → ${ride.toCity}</h3>
                    <div class="ride-price">${ride.price} €</div>
                </div>

                <p>Dátum: ${ride.departureTime.split("T")[0]} ${ride.departureTime.split("T")[1]}</p>
                <p>Vozidlo: ${ride.vehicleEcv}</p>
                <p>Voľné miesta: ${ride.seats}</p>

                <h4>Rezervácie:</h4>
        `;

        for (const r of reservations) {
            const passengerRes = await fetch(`${API_BASE_URL}/api/user?id=${r.passengerId}`);
            const passenger = await passengerRes.json();

            html += `
                <div class="reservation-item-card">

                    <div class="reservation-top">
                        <span class="reservation-passenger">
                            Passenger: ${passenger.name}
                        </span>

                        <span class="status status-${r.status.toLowerCase()}">
                            ${r.status}
                        </span>
                    </div>

                    ${r.status === "PENDING" ? `
                        <div class="reservation-buttons">
                            <button onclick="approve(${r.id}); event.stopPropagation();">
                                Approve
                            </button>

                            <button onclick="reject(${r.id}); event.stopPropagation();">
                                Reject
                            </button>
                        </div>
                    ` : ""}

                </div>
            `;
        }

        html += "</div>";
        container.innerHTML += html;
    }
}

async function approve(id) {
    await fetch(`${API_BASE_URL}/api/reservations/approve`, {
        method: "PUT",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ id })
    });
    loadMyRides();
}

async function reject(id) {
    await fetch(`${API_BASE_URL}/api/reservations/reject`, {
        method: "PUT",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ id })
    });
    loadMyRides();
}

async function openCreateRide() {

    const hasVehicles = await loadVehicleOptions();

    if (!hasVehicles) {

        alert("You must add a vehicle first");

        return;
    }

    document.getElementById("create-ride-modal").style.display = "flex";
}

function closeCreateRide() {
    document.getElementById("create-ride-modal").style.display = "none";
}

async function saveRide() {
    const user = JSON.parse(localStorage.getItem("user"));

    const fromCity = document.getElementById("ride-from").value;
    const toCity = document.getElementById("ride-to").value;
    const date = document.getElementById("ride-date").value;
    const time = document.getElementById("ride-time").value;
    const vehicleEcv = document.getElementById("ride-vehicle").value;
    const price = document.getElementById("ride-price").value;
    const seats = document.getElementById("ride-seats").value;

    const departureTime = `${date}T${time}`;

    const response = await fetch(`${API_BASE_URL}/api/rides`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
            fromCity,
            toCity,
            departureTime,
            price,
            seats,
            vehicleEcv,
            driverId: user.id
        })
    });

    if (response.ok) {
        closeCreateRide();
        loadMyRides();
    } else {
        alert("Failed to create ride");
    }
}

let selectedRideId = null;

async function openEditRide(id) {

    selectedRideId = id;

    const response = await fetch(
        `${API_BASE_URL}/api/rides/ride?id=${id}`
    );

    const ride = await response.json();

    document.getElementById("edit-from").value = ride.fromCity;
    document.getElementById("edit-to").value = ride.toCity;

    const dt = ride.departureTime.split(" ");

    document.getElementById("edit-date").value = dt[0];
    document.getElementById("edit-time").value = dt[1];

    document.getElementById("edit-price").value = ride.price;
    document.getElementById("edit-seats").value = ride.seats;

    document.getElementById("edit-ride-modal").style.display = "flex";
}

function closeEditRide() {

    document.getElementById("edit-ride-modal").style.display = "none";
}

async function updateRide() {

    const fromCity = document.getElementById("edit-from").value;
    const toCity = document.getElementById("edit-to").value;

    const date = document.getElementById("edit-date").value;
    const time = document.getElementById("edit-time").value;

    const departureTime = `${date}T${time}`;

    const price = document.getElementById("edit-price").value;
    const seats = document.getElementById("edit-seats").value;

    await fetch(
        `${API_BASE_URL}/api/rides`,
        {
            method: "PUT",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                id: selectedRideId,
                fromCity,
                toCity,
                departureTime,
                price,
                seats
            })
        }
    );

    closeEditRide();

    loadMyRides();
}

async function deleteRide() {
    await fetch(
        `${API_BASE_URL}/api/rides`,
        {
            method: "DELETE",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                id: selectedRideId
            })
        }
    );

    closeEditRide();

    loadMyRides();
}

async function loadVehicleOptions() {

    const response = await fetch(
        `${API_BASE_URL}/api/vehicle/owner/${user.id}`
    );

    const vehicles = await response.json();

    const select = document.getElementById("ride-vehicle");

    select.innerHTML = "";

    if (vehicles.length === 0) {

        select.innerHTML = `
            <option value="">
                No vehicles found
            </option>
        `;

        return false;
    }

    vehicles.forEach(vehicle => {

        select.innerHTML += `
            <option value="${vehicle.model} (${vehicle.ecv})">
                ${vehicle.model} (${vehicle.ecv})
            </option>
        `;
    });

    return true;
}

loadMyRides();
