document.getElementById("profile-role").textContent = user.role;
document.getElementById("profile-name").textContent = user.name || "—";
document.getElementById("profile-email").textContent = user.email;
document.getElementById("profile-phone").textContent = user.phone || "—";

const verifySection = document.getElementById("verify-section");

if (user.photo) {
    document.getElementById("profile-photo").src = user.photo;
} else {
    document.getElementById("profile-photo").src = "/images/account.png";
}

if (user.role === "USER") {
    verifySection.innerHTML = `
        <button class="verify-btn" onclick="verifyDriver()">Verify</button>
    `;
} else if (user.role === "DRIVER") {
    verifySection.innerHTML = `
        <button class="vehicle-btn" onclick="addVehicle()">Add vehicle</button>
    `;
}

function editField(field) {
    editingField = field;

    document.getElementById("edit-title").textContent =
        "Edit " + field.charAt(0).toUpperCase() + field.slice(1);

    document.getElementById("edit-input").value = user[field] || "";
    document.getElementById("edit-modal").style.display = "flex";
}

async function saveEdit() {
    const newValue = document.getElementById("edit-input").value;

    user[editingField] = newValue;

    const response = await fetch(`${API_BASE_URL}/api/user/update`, {
        method: "PUT",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(user)
    });

    if (response.ok) {
        const updated = await response.json();
        localStorage.setItem("user", JSON.stringify(updated));
        document.getElementById("profile-" + editingField).textContent = newValue;
    }

    document.getElementById("edit-modal").style.display = "none";
}

async function verifyDriver() {
    alert("Upload window here – po uložení sa role zmení na DRIVER");
    user.role = "DRIVER";

    const response = await fetch(`${API_BASE_URL}/api/user/update`, {
        method: "PUT",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(user)
    });
    
    localStorage.setItem("user", JSON.stringify(user));

    location.reload();
}

async function savePhoto() {
    const fileInput = document.getElementById("photo-input");
    const file = fileInput.files[0];

    if (!file) {
        alert("Please select an image");
        return;
    }

    const reader = new FileReader();
    reader.onloadend = async function () {

        const base64 = reader.result;
        user.photo = base64;

        const response = await fetch(`${API_BASE_URL}/api/user/update`, {
            method: "PUT",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(user)
        });

        if (response.ok) {
            const updated = await response.json();
            localStorage.setItem("user", JSON.stringify(updated));

            document.getElementById("profile-photo").src = updated.photo;
            document.getElementById("photo-modal").style.display = "none";
        } else {
            alert("Failed to upload photo");
        }
    };

    reader.readAsDataURL(file);
}

async function saveVehicle() {

    const vehicle = {
        ecv: document.getElementById("vehicle-ecv").value,
        model: document.getElementById("vehicle-model").value,
        year: parseInt(document.getElementById("vehicle-year").value),
        seat: parseInt(document.getElementById("vehicle-seat").value),
        color: document.getElementById("vehicle-color").value,
        ownerId: user.id
    };

    console.log(vehicle)
    const response = await fetch(`${API_BASE_URL}/api/vehicle/create`, {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(vehicle)
    });

    if (response.ok) {

        closeVehicleModal();

        loadVehicles();

    } else {
        alert("Failed to create vehicle");
    }
}

async function loadVehicles() {

    const response = await fetch(
        `${API_BASE_URL}/api/vehicle/owner/${user.id}`
    );

    if (!response.ok) return;

    const vehicles = await response.json();

    const section = document.getElementById("vehicles-section");

    section.innerHTML = "";

    vehicles.forEach(vehicle => {

        section.innerHTML += `
            <div class="profile-field">
                <label>Vehicle</label>
                <span>ECV: ${vehicle.ecv}</span>

                <span>Model: ${vehicle.model}</span>

                <span>
                    • Year: ${vehicle.year}  • Color: ${vehicle.color}  • Seats: ${vehicle.seat}
                </span>
            </div>
        `;
    });
}

function addVehicle() {
    document.getElementById("vehicle-modal").style.display = "flex";
}

function changePhoto() {
    document.getElementById("photo-modal").style.display = "flex";
}

function closeEdit() {
    document.getElementById("edit-modal").style.display = "none";
}

function closePhotoEdit() {
    document.getElementById("photo-modal").style.display = "none";
}

function closeVehicleModal() {
    document.getElementById("vehicle-modal").style.display = "none";
}

if (user.role === "DRIVER") {
    loadVehicles();
}
