
import { getRentals } from "./rentals.js";
import { apiPost, apiPut } from "../api.js";

export function initializeReturns() {

    const container = document.getElementById("rentals");

    container?.addEventListener("click", async (event) => {

        const button = event.target.closest(".return-button");

        if (!button) return;

        const rentalId = button.dataset.rentalId;

        // Ask the customer to choose a payment method.
        const method = prompt(
            "Choose payment method:\n1. CASH\n2. CARD"
        );

        if (!method) return;

        let paymentMethod;

        if (method === "1") {
            paymentMethod = "CASH";
        } else if (method === "2") {
            paymentMethod = "CARD";
        } else {
            alert("Invalid payment method.");
            return;
        }

        if (!confirm("Confirm payment and return this vehicle?")) {
            return;
        }

        button.disabled = true;

        try {

           // Payment
           console.log("STEP 1: Processing payment");

           await apiPost(`/payments/${rentalId}`, {
               method: paymentMethod
           });

           console.log("STEP 1 SUCCESS");

           // Return
           console.log("STEP 2: Returning vehicle");

           await apiPut(
               `/rentals/return/${button.dataset.vehicleId}`
           );

           console.log("STEP 2 SUCCESS");
            alert("Payment successful! Vehicle returned.");

            // Step 3: Refresh rentals.
            await getRentals();

        } catch (error) {

            alert(error.message);

            button.disabled = false;
        }
    });
}
