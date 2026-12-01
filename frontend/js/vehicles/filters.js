
export function initializeFilters(getVehicles, displayVehicles) {
    const searchInput = document.getElementById("searchInput");
    const typeFilter = document.getElementById("typeFilter");
    const availabilityFilter = document.getElementById("availabilityFilter");

    function applyFilters() {
        const search = searchInput?.value.toLowerCase() || "";
        const type = typeFilter?.value || "all";
        const availability = availabilityFilter?.value || "all";

        const filteredVehicles = getVehicles().filter(vehicle => {
            const matchesSearch =
                vehicle.brand.toLowerCase().includes(search) ||
                vehicle.model.toLowerCase().includes(search);

            const matchesType =
                type === "all" || vehicle.type.toLowerCase() === type;

            const matchesAvailability =
                availability === "all" ||
                (availability === "available" && vehicle.available) ||
                (availability === "rented" && !vehicle.available);

            return matchesSearch && matchesType && matchesAvailability;
        });

        displayVehicles(filteredVehicles);
    }

    searchInput?.addEventListener("input", applyFilters);
    typeFilter?.addEventListener("change", applyFilters);
    availabilityFilter?.addEventListener("change", applyFilters);
}
