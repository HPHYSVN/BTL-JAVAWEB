import { loadHomePage } from "../../pages/homePage.js";

document.getElementById("loadProductsBtn")?.addEventListener("click", () => {
  loadHomePage();
});

loadHomePage();
