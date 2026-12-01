
import { apiGet, apiPost } from "../api.js";

let customers = [];
let editingCustomerId = null;

export async function getCustomers() {
    try {
        customers = await apiGet("/customers");
        displayCustomers();
    } catch (error) {
        console.error("Could not load customers:", error);
    }
}

function displayCustomers() {
    const container = document.getElementById("customers");
    if (!container) return;

    container.innerHTML = customers.map(customer => `
        <tr>
            <td>${customer.id}</td>
            <td>${customer.name}</td>
            <td>${customer.email}</td>
            <td>${customer.pNum}</td>
            <td>
                <button onclick="editCustomerForm(${customer.id})">
                    EDIT
                </button>
                <button onclick="deleteCustomer(${customer.id})">
                    DELETE
                </button>
            </td>
        </tr>
    `).join("");
}

export async function addCustomer(customer) {
    try {
        await apiPost("/customers", customer);
        await getCustomers();
        return true;
    } catch (error) {
        alert(error.message);
        return false;
    }
}

export async function editCustomer(id, customer) {
    try {
        const response = await fetch(
            `http://localhost:8080/customers/${id}`,
            {
                method: "PUT",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify(customer)
            }
        );

        if (!response.ok) {
            throw new Error("Could not update customer");
        }

        editingCustomerId = null;
        await getCustomers();
        alert("Customer updated successfully!");
        return true;

    } catch (error) {
        alert(error.message);
        return false;
    }
}

// Fill the form with existing customer information
window.editCustomerForm = function (id) {
    const customer = customers.find(c => c.id === id);
    if (!customer) return;

    editingCustomerId = id;

    document.getElementById("customerName").value = customer.name;
    document.getElementById("customerEmail").value = customer.email;
    document.getElementById("customerPhone").value = customer.pNum;

    document.querySelector("#customerForm button[type='submit']").textContent =
        "UPDATE CUSTOMER";
};

// Delete customer
// Delete customer
window.deleteCustomer = async function (id) {
    if (!confirm("Delete this customer?")) return;

    try {
        const response = await fetch(
            `http://localhost:8080/customers/${id}`,
            { method: "DELETE" }
        );

        if (!response.ok) {
            const errorMessage = await response.text();

            throw new Error(
                errorMessage || "Could not delete customer."
            );
        }

        await getCustomers();
        alert("Customer deleted successfully!");

    } catch (error) {
        alert(error.message);
    }
};
// Add or update customer
document.getElementById("customerForm")?.addEventListener("submit", async event => {
    event.preventDefault();

    const customer = {
        name: document.getElementById("customerName").value,
        email: document.getElementById("customerEmail").value,
        pNum: document.getElementById("customerPhone").value
    };

    let success;

    if (editingCustomerId !== null) {
        success = await editCustomer(editingCustomerId, customer);
    } else {
        success = await addCustomer(customer);

        if (success) {
            alert("Customer added successfully!");
        }
    }

    if (success) {
        event.target.reset();
        editingCustomerId = null;

        document.querySelector("#customerForm button[type='submit']").textContent =
            "ADD CUSTOMER";
    }
});

getCustomers();
