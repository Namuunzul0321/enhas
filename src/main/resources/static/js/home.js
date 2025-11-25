// // small enhancement: click to refresh product list using API (optional)
// async function refreshProducts() {
//   try {
//     const res = await fetch("/api/products");
//     if (!res.ok) return;
//     const data = await res.json();
//     // Not updating DOM here because Thymeleaf renders at server side.
//     console.log("Products:", data);
//   } catch (e) {
//     console.error(e);
//   }
// }
