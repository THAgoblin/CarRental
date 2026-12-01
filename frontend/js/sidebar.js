const toggleButton = document.getElementById("sidebarToggle");

toggleButton.addEventListener("click", () => {
    document.body.classList.toggle("sidebar-collapsed");

    const collapsed = document.body.classList.contains("sidebar-collapsed");

    toggleButton.textContent = collapsed ? "»" : "«";
});