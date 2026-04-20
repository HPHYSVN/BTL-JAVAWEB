import { fetchProducts } from "../api/productApi.js";
import { renderProductCard } from "../components/productCard.js";

export async function loadHomePage() {
  const container = document.getElementById("product-list");
  if (!container) return;

  try {
    const products = await fetchProducts();
    container.innerHTML = (products || []).map(renderProductCard).join("");
  } catch (error) {
    container.innerHTML = `<div class="card">Khong tai duoc du lieu: ${error.message}</div>`;
  }
}
