(() => {
    function actualizarEnlace(enlace) {
        const destino = new URL(window.location.href);
        destino.searchParams.set("lang", enlace.dataset.focusLang);
        enlace.href = destino.href;
    }

    for (const enlace of document.querySelectorAll("[data-focus-lang]")) {
        actualizarEnlace(enlace);
        enlace.addEventListener("click", () => actualizarEnlace(enlace));
    }
})();
