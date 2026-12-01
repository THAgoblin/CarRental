
    import { apiGet } from "../api.js";
    import { initializeFilters } from "./filters.js";
    import { initializeVehicleForm } from "./vehicleForm.js";

    export let vehicles = [];


export async function getVehicles() {
    try {
        const [vehicleData, cars, motorcycles] = await Promise.all([
            apiGet("/vehicles"),
            apiGet("/vehicles/cars"),
            apiGet("/vehicles/motorcycles")
        ]);

        vehicles = vehicleData.map(vehicle => {
            const car = cars.find(c => c.id === vehicle.id);
            const motorcycle = motorcycles.find(m => m.id === vehicle.id);

            return {
                ...vehicle,
                numberOfDoors: car?.numberOfDoors,
                engineCapacity: motorcycle?.engineCapacity
            };
        });

        displayVehicles();

    } catch (error) {
        console.error("Could not load vehicles:", error);
    }
}

    function initializeRentButtons() {
        const container = document.getElementById("vehicles");

        container?.addEventListener("click", (event) => {
            const button = event.target.closest(".rent-button");

            if (!button || button.disabled) return;

            const vehicleId = button.dataset.vehicleId;

            window.location.href = `rentals.html?vehicleId=${vehicleId}`;
        });
    }
    export function displayVehicles(filteredVehicles = vehicles) {
        const container = document.getElementById("vehicles");

        if (!container) return;

        const count = document.getElementById("vehicle-count");

        if (count) count.textContent = filteredVehicles.length;

        if (filteredVehicles.length === 0) {
            container.innerHTML = `
                <div class="empty-state">
                    <h3>No vehicles found</h3>
                    <p>Try changing your search or filters.</p>
                </div>`;
            return;
        }

        container.innerHTML = filteredVehicles.map(vehicle => `
            <div class="vehicle-card">

                <div class="vehicle-card-content">

                    <div class="vehicle-card-header">
                        <span class="vehicle-type">
                            ${vehicle.type.toUpperCase()}
                        </span>

                        <span class="vehicle-status ${vehicle.available ? "available" : "rented"}">
                            ${vehicle.available ? "AVAILABLE" : "RENTED"}
                        </span>
                    </div>

                    <div class="vehicle-info">
                        <h3>${vehicle.brand} ${vehicle.model}</h3>
                        <p>Vehicle ID: ${vehicle.id}</p>
                        <h2>${vehicle.dailyPrice} <small>/ day</small></h2>
                        <p>
                            ${vehicle.type?.toLowerCase() === "car"
                                ? `🚪 ${vehicle.numberOfDoors} Doors`
                                : `⚙️ ${vehicle.engineCapacity} CC`}
                        </p>
                    </div>

                    <button class="rent-button"
                        data-vehicle-id="${vehicle.id}"
                        ${!vehicle.available ? "disabled" : ""}>
                        ${vehicle.available ? "RENT VEHICLE" : "UNAVAILABLE"}
                    </button>

                </div>

                <div class="vehicle-image">
                    <img
                        src="${vehicle.imageUrl ? `http://localhost:8080${vehicle.imageUrl}` : '../assets/images/vehicles/default-vehicle.png'}"
                        alt="${vehicle.brand} ${vehicle.model}"
                    >
                </div>

            </div>
        `).join("");
    }

    // Initialize page features without circular imports
    initializeFilters(() => vehicles, displayVehicles);
    initializeVehicleForm(getVehicles);

    getVehicles();
    initializeRentButtons();