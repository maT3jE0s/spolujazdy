let currentPage = 0;
const pageSize = 7;

async function loadRides() {
    const from = document.getElementById("filter-from").value;
    const to = document.getElementById("filter-to").value;
    const date = document.getElementById("filter-date").value;

    const params = new URLSearchParams({
        page: currentPage,
        size: pageSize
    });

    if (from) params.append("from", from);
    if (to) params.append("to", to);
    if (date) params.append("date", date);

    const res = await fetch(`${API_BASE_URL}/api/rides/all?${params.toString()}`);
    const rides = await res.json();

    renderRides(rides);
}

function applyFilters() {
    currentPage = 0;
    loadRides();
}

function renderRides(rides) {
    const container = document.getElementById("rides-list");
    container.innerHTML = "";

    rides.forEach(r => {
        const div = document.createElement("div");
        div.className = "user-card";

        div.innerHTML = `
            <div class="user-info">
                <div class="user-name">${r.fromCity} → ${r.toCity}</div>
                <div>Date: ${r.departureTime.split("T")[0]} ${r.departureTime.split("T")[1]}</div>
                <div>Price: ${r.price} €</div>
                <div>Seats: ${r.seats}</div>
                <div id="driver-${r.id}">Driver: loading...</div>
            </div>

            <div class="user-actions">
                <button class="user-delete-btn" onclick="deleteRide(${r.id})">
                    Delete
                </button>
            </div>
        `;

        container.appendChild(div);
        loadDriverName(r.driverId, r.id);
    });

    renderPaginationControls(rides.length);
}

async function loadDriverName(driverId, rideId) {
    const res = await fetch(`${API_BASE_URL}/api/user?id=${driverId}`);
    const user = await res.json();

    document.getElementById(`driver-${rideId}`).innerText =
        "Driver: " + user.name;
}

function renderPaginationControls(count) {
    const container = document.getElementById("rides-list");

    if (count < pageSize && currentPage === 0) return;

    const controls = document.createElement("div");
    controls.className = "pagination-controls";

    controls.innerHTML = `
        <button onclick="prevPage()" ${currentPage === 0 ? "disabled" : ""}>Previous</button>
        <span>Page ${currentPage + 1}</span>
        <button onclick="nextPage()" ${count < pageSize ? "disabled" : ""}>Next</button>
    `;

    container.appendChild(controls);
}

function nextPage() {
    currentPage++;
    loadRides();
}

function prevPage() {
    if (currentPage > 0) {
        currentPage--;
        loadRides();
    }
}

async function deleteRide(rideId) {
    await fetch(
        `${API_BASE_URL}/api/rides`,
        {
            method: "DELETE",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                id: rideId
            })
        }
    );
    loadRides();
}

loadRides();
