
import { apiPost } from "../api.js";

export function initializeVehicleForm(refreshVehicles) {
    const form = document.getElementById("vehicleForm");
    const formContainer = document.getElementById("vehicleFormContainer");
    const openButton = document.getElementById("openVehicleForm");
    const closeButton = document.getElementById("closeVehicleForm");
    const typeSelect = document.getElementById("vehicleType");

    openButton?.addEventListener("click", () => {
        formContainer.hidden = false;
    });

    closeButton?.addEventListener("click", () => {
        formContainer.hidden = true;
    });

    function updateFields() {
        const isCar = typeSelect.value === "car";

        document.getElementById("carFields").hidden = !isCar;
        document.getElementById("motorcycleFields").hidden = isCar;

        document.getElementById("numberOfDoors").disabled = !isCar;
        document.getElementById("engineCapacity").disabled = isCar;
    }

const imageInput = document.getElementById("vehicleImage");
const previewContainer = document.getElementById("imagePreviewContainer");
const previewImage = document.getElementById("imagePreview");

imageInput?.addEventListener("change", () => {
    const file = imageInput.files[0];

    if (file) {
        previewImage.src = URL.createObjectURL(file);
        previewContainer.hidden = false;
    } else {
        previewContainer.hidden = true;
    }
});

    typeSelect?.addEventListener("change", updateFields);
    updateFields();

    form?.addEventListener("submit", async (event) => {
        event.preventDefault();

        const type = typeSelect.value;

        const vehicle = {
            type,
            brand: document.getElementById("vehicleBrand").value,
            model: document.getElementById("vehicleModel").value,
            dailyPrice: Number(document.getElementById("vehiclePrice").value),
            available: true
        };

        if (type === "car") {
            vehicle.numberOfDoors = Number(
                document.getElementById("numberOfDoors").value
            );
        } else {
            vehicle.engineCapacity = Number(
                document.getElementById("engineCapacity").value
            );
        }

        const image = document.getElementById("vehicleImage").files[0];

        if (!image) {
            alert("Please select a vehicle image!");
            return;
        }

        const formData = new FormData();

        formData.append("data", JSON.stringify(vehicle));
        formData.append("image", image);

        try {
            const response = await fetch("http://localhost:8080/vehicles", {
                method: "POST",
                body: formData
            });

            if (!response.ok) {
                throw new Error("Could not add vehicle!");
            }

            alert("Vehicle added successfully!");

            form.reset();
            updateFields();

            previewImage.src = "";
            previewContainer.hidden = true;

            formContainer.hidden = true;

            await refreshVehicles();

        } catch (error) {
            alert(error.message);
        }
    });
}
