let currentPage = 0;
const pageSize = 10;

async function loadUsers() {
    const name = document.getElementById("filter-name").value;
    const role = document.getElementById("filter-role").value;

    const params = new URLSearchParams({
        page: currentPage,
        size: pageSize
    });

    if (name) params.append("name", name);
    if (role && role !== "BANNED") params.append("role", role);
    if (role === "BANNED") params.append("banned", true);

    const res = await fetch(`${API_BASE_URL}/api/user/all?${params.toString()}`);
    const users = await res.json();

    renderUsers(users);
}

function applyFilters() {
    currentPage = 0;
    loadUsers();
}

function renderUsers(users) {
    const container = document.getElementById("users-list");
    container.innerHTML = "";

    users.forEach(u => {
        const isBanned = u.banned;

        const div = document.createElement("div");
        div.className = "user-card";

        div.innerHTML = `
            <div class="user-info">
                <div class="user-name">${u.name}</div>
                <div>${u.email}</div>
                <div class="user-role">${u.role}</div>
            </div>

            <div class="user-actions">
                <button class="user-btn ${isBanned ? "unban-btn" : "ban-btn"}"
                        onclick="${isBanned ? `unbanUser(${u.id})` : `banUser(${u.id})`}">
                    ${isBanned ? "Unban" : "Ban"}
                </button>

                <button class="user-delete-btn" onclick="deleteUser(${u.id})">
                    Delete
                </button>
            </div>
        `;

        container.appendChild(div);
    });

    renderPaginationControls(users.length);
}

function renderPaginationControls(usersCount) {
    const container = document.getElementById("users-list");

    if (usersCount < pageSize && currentPage === 0) {
        return;
    }

    const controls = document.createElement("div");
    controls.className = "pagination-controls";

    controls.innerHTML = `
        <button onclick="prevPage()" ${currentPage === 0 ? "disabled" : ""}>Previous</button>
        <span>Page ${currentPage + 1}</span>
        <button onclick="nextPage()" ${usersCount < pageSize ? "disabled" : ""}>Next</button>
    `;

    container.appendChild(controls);
}

function nextPage() {
    currentPage++;
    loadUsers();
}

function prevPage() {
    if (currentPage > 0) {
        currentPage--;
        loadUsers();
    }
}

async function banUser(id) {
    await fetch(`${API_BASE_URL}/api/user/ban/${id}`, {
        method: "POST"
    });
    loadUsers();
}

async function unbanUser(id) {
    await fetch(`${API_BASE_URL}/api/user/unban/${id}`, {
        method: "POST"
    });
    loadUsers();
}

async function deleteUser(id) {
    await fetch(`${API_BASE_URL}/api/user/delete/${id}`, {
        method: "POST"
    });
    loadUsers();
}

loadUsers();
