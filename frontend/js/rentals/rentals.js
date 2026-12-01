
import { apiGet } from "../api.js";

// Stores all rentals retrieved from the backend.
let rentals = [];

// Loads rentals from the backend.
export async function getRentals() {
    try {
        rentals = await apiGet("/rentals");
        displayRentals();

    } catch (error) {
        console.error("Could not load rentals:", error);

        const container = document.getElementById("rentals");

        if (container) {
            container.innerHTML = `
                <tr>
                    <td colspan="7">Could not load rentals.</td>
                </tr>
            `;
        }
    }
}

// Displays rentals inside the HTML table.
function displayRentals() {
    const container = document.getElementById("rentals");

    if (!container) return;

    const count = document.getElementById("rental-count");

    if (count) {
        count.textContent = rentals.length;
    }

    if (rentals.length === 0) {
        container.innerHTML = `
            <tr>
                <td colspan="7">No rentals recorded.</td>
            </tr>
        `;
        return;
    }

    container.innerHTML = rentals.map(rental => {

        const returned = rental.status === "RETURNED";

        return `
            <tr>
                <td>#${rental.id}</td>

                <td>
                    <strong>${rental.customer.name}</strong>
                    <small>${rental.customer.email}</small>
                </td>

                <td>
                    ${rental.vehicle.brand} ${rental.vehicle.model}
                    <small>${rental.vehicle.type.toUpperCase()}</small>
                </td>

                <td>${rental.days} days</td>

                <td>${rental.totalPrice.toLocaleString()}</td>

                <td>
                    <span class="rental-status">
                        ${returned ? "RETURNED" : "ACTIVE"}
                    </span>
                </td>

                <td>
                    ${!returned ? `
                        <button
                            class="return-button"
                            data-rental-id="${rental.id}"
                            data-vehicle-id="${rental.vehicle.id}">
                            PAY & RETURN
                        </button>
                    ` : "—"}
                </td>
            </tr>
        `;
    }).join("");
}

// Loads rentals when the page opens.
getRentals();
