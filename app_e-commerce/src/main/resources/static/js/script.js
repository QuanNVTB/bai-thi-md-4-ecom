document.addEventListener("DOMContentLoaded", function () {
    const popup = document.getElementById("editPopup");
    const cancelBtn = document.getElementById("cancelBtn");
    const orderIdInput = document.getElementById("orderId");
    const orderDateInput = document.getElementById("orderDate");
    const orderQuantityInput = document.getElementById("orderQuantity");

    document.querySelectorAll(".edit-btn").forEach(btn => {
        btn.addEventListener("click", function () {
            const id = this.getAttribute("data-id");
            const date = this.getAttribute("data-date");
            const quantity = this.getAttribute("data-quantity");

            orderIdInput.value = id;
            orderDateInput.value = date;
            orderQuantityInput.value = quantity;

            popup.style.display = "flex";
        });
    });

    cancelBtn.addEventListener("click", function () {
        popup.style.display = "none";
    });

    window.addEventListener("click", function (e) {
        if (e.target === popup) {
            popup.style.display = "none";
        }
    });
});
