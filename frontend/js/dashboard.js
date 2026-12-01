
import { apiGet } from "./api.js";

export async function loadDashboard() {
    try {
        const [vehicles, customers, rentals] = await Promise.all([
            apiGet("/vehicles"),
            apiGet("/customers"),
            apiGet("/rentals")
        ]);

        const availableVehicles = vehicles.filter(
            vehicle => vehicle.available
        );

        document.getElementById("totalVehicles").textContent =
            vehicles.length;

        document.getElementById("totalCustomers").textContent =
            customers.length;

        document.getElementById("activeRentals").textContent =
            rentals.length;

        document.getElementById("availableVehicles").textContent =
            availableVehicles.length;

    } catch (error) {
        console.error("Dashboard loading failed:", error);
    }
}
