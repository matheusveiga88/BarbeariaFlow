document.querySelectorAll('[data-toggle-password]').forEach((button) => {
    button.addEventListener('click', () => {
        const input = document.getElementById(button.dataset.togglePassword);
        if (!(input instanceof HTMLInputElement)) {
            return;
        }

        const isVisible = input.type === 'text';
        input.type = isVisible ? 'password' : 'text';
        button.textContent = isVisible ? 'Mostrar' : 'Ocultar';
        button.setAttribute('aria-label', isVisible ? 'Mostrar senha' : 'Ocultar senha');
        button.setAttribute('aria-pressed', String(!isVisible));
    });
});
