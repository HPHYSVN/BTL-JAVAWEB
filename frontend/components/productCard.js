export function renderProductCard(product) {
  return `
    <article class="card">
      <h3>${product.name}</h3>
      <p>Gia: ${product.price || "Dang cap nhat"}</p>
      <p>${product.description || "Khong co mo ta"}</p>
    </article>
  `;
}
