
import { apiPost, apiGet } from "../api.js";
import { getRentals } from "./rentals.js";

export async function initializeRentalForm() {

    const form = document.getElementById("rentalForm");
    const customerSelect = document.getElementById("customerId");
    const vehicleSelect = document.getElementById("vehicleId");
    const daysInput = document.getElementById("rentalDays");
    const totalDisplay = document.getElementById("rentalTotal");

    let vehicles = [];

    // Load customers
    try {
        const customers = await apiGet("/customers");

        customerSelect.innerHTML =
            '<option value="">Select a customer</option>';

        customers.forEach(customer => {
            const option = document.createElement("option");
            option.value = customer.id;
            option.textContent = `${customer.name} (ID: ${customer.id})`;
            customerSelect.appendChild(option);
        });

    } catch (error) {
        customerSelect.innerHTML =
            '<option value="">Failed to load customers</option>';
        console.error(error);
    }

    // Load vehicles
    try {
        vehicles = await apiGet("/vehicles");

        vehicleSelect.innerHTML =
            '<option value="">Select a vehicle</option>';

        vehicles.forEach(vehicle => {
            const option = document.createElement("option");
            option.value = vehicle.id;

            option.textContent =
                `${vehicle.brand} ${vehicle.model} (ID: ${vehicle.id})`;

            vehicleSelect.appendChild(option);
        });

    } catch (error) {
        vehicleSelect.innerHTML =
            '<option value="">Failed to load vehicles</option>';
        console.error(error);
    }

    // Calculate rental total
    function calculateTotal() {

        const vehicleId = Number(vehicleSelect.value);
        const days = Number(daysInput.value);

        const vehicle = vehicles.find(v => v.id === vehicleId);

        if (!vehicle || !days || days <= 0) {
            totalDisplay.textContent = "—";
            return;
        }

        const total = vehicle.dailyPrice * days;

        totalDisplay.textContent =
            total.toLocaleString() + " MAD";
    }

    // Update calculation when selections change
    vehicleSelect.addEventListener("change", calculateTotal);
    daysInput.addEventListener("input", calculateTotal);

    // Keep selected vehicle from URL
    const params = new URLSearchParams(window.location.search);
    const selectedVehicleId = params.get("vehicleId");

    if (selectedVehicleId) {
        vehicleSelect.value = selectedVehicleId;
        calculateTotal();
    }

    // Create rental
    form?.addEventListener("submit", async (event) => {
        event.preventDefault();

        const customerId = Number(customerSelect.value);
        const vehicleId = Number(vehicleSelect.value);
        const days = Number(daysInput.value);

        if (!customerId || !vehicleId || days <= 0) {
            alert("Please select a customer, vehicle, and valid rental days.");
            return;
        }

        try {
            await apiPost("/rentals", {
                customerId,
                vehicleId,
                days
            });

            alert("Rental created successfully!");

            form.reset();
            calculateTotal();

            await getRentals();

        } catch (error) {
            alert(error.message);
        }
    });
}
