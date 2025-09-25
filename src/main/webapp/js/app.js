// JavaScript for toggling the dropdown menu
document.addEventListener("DOMContentLoaded", function () {
    const navToggle = document.querySelector(".nav-toggle");
    const navLinks = document.querySelector(".nav-links");
    const resetFilterButton = document.querySelector("#reset-filter-button");

    navToggle.addEventListener("click", function () {
        navLinks.classList.toggle("active");
    });

    resetFilterButton.addEventListener("click", function() {
        document.querySelector(".input-filter").value = "";
        document.querySelector("#search-form").submit();
    })
});