import { apiGet } from "../api.js";

// Loads all payment records from the backend.
export async function initializePayments() {
    const container = document.getElementById("payments");

    if (!container) return;

    try {
        const payments = await apiGet("/payments");

        displayPayments(payments);

    } catch (error) {
        console.error("Could not load payments:", error);

        container.innerHTML = `
            <tr>
                <td colspan="7">Could not load payments.</td>
            </tr>
        `;
    }
}

// Displays payment records in the table.
function displayPayments(payments) {
    const container = document.getElementById("payments");

    const count = document.getElementById("payment-count");
    const revenue = document.getElementById("total-revenue");

    if (count) count.textContent = payments.length;

    const total = payments
        .filter(payment => payment.status === "PAID")
        .reduce((sum, payment) => sum + payment.amount, 0);

    if (revenue) {
        revenue.textContent = total.toLocaleString();
    }

    if (payments.length === 0) {
        container.innerHTML = `
            <tr>
                <td colspan="7">No payments recorded.</td>
            </tr>
        `;
        return;
    }

    container.innerHTML = payments.map(payment => `
        <tr>
            <td>#${payment.id}</td>
            <td>#${payment.rental.id}</td>
            <td>${payment.rental.customer.name}</td>
            <td>${payment.amount.toLocaleString()}</td>
            <td>${payment.method}</td>
            <td>${new Date(payment.paymentDate).toLocaleString()}</td>
            <td>${payment.status}</td>
        </tr>
    `).join("");
}