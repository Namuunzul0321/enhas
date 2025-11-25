// // header.js
// document.addEventListener("DOMContentLoaded", function () {
//   const usernameBtn = document.getElementById("usernameBtn");
//   const modal = document.getElementById("userModal");
//   const closeModalBtn = document.getElementById("closeModalBtn");

//   if (!usernameBtn || !modal) return;

//   // Хэрэглэгчийн нэр дээр дарахад popup нээгдэнэ/хаагдана
//   usernameBtn.addEventListener("click", () => {
//     modal.classList.toggle("hidden");
//   });

//   // ✖ товч дарахад popup хаагдана
//   closeModalBtn.addEventListener("click", () => {
//     modal.classList.add("hidden");
//   });

//   // Modal гадуур дарахад хаах
//   document.addEventListener("click", (e) => {
//     if (modal && !modal.classList.contains("hidden")) {
//       if (!modal.contains(e.target) && e.target !== usernameBtn) {
//         modal.classList.add("hidden");
//       }
//     }
//   });
// });
