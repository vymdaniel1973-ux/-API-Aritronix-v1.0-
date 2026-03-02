// Efecto de agrandar al pasar el mouse
document.querySelectorAll(".product-card img").forEach(imagen => {
  imagen.addEventListener("mouseenter", () => {
    imagen.style.transform = "scale(1.1) rotate3d(1, 1, 0, 10deg)";
    imagen.style.transition = "transform 0.6s ease";
    imagen.style.boxShadow = "0 10px 20px rgba(0, 0, 0, 0.2)";
  });

  imagen.addEventListener("mouseleave", () => {
    imagen.style.transform = "scale(1) rotate3d(0, 0, 0, 0deg)";
    imagen.style.boxShadow = "none";
  });
});

// Desplazamiento suave al hacer clic en los enlaces
document.querySelectorAll("nav a").forEach(enlace => {
  enlace.addEventListener("click", e => {
    e.preventDefault();
    const destino = document.querySelector(enlace.getAttribute("href"));
    if (destino) destino.scrollIntoView({ behavior: "smooth" });
  });
});

// Botón para volver al inicio
const botonArriba = document.getElementById("botonArriba");
if (botonArriba) {
  botonArriba.addEventListener("click", () => {
    window.scrollTo({ top: 0, behavior: "smooth" });
  });
}



