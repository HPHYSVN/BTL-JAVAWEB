import { httpGet } from "./httpClient.js";

export function fetchProducts() {
  return httpGet("/api/products");
}
