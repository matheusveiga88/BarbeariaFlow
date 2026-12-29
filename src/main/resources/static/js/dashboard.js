const todayDate = document.getElementById('today-date');

if (todayDate instanceof HTMLTimeElement) {
    const now = new Date();
    todayDate.dateTime = now.toISOString().slice(0, 10);
    todayDate.textContent = new Intl.DateTimeFormat('pt-BR', {
        weekday: 'long',
        day: 'numeric',
        month: 'long'
    }).format(now);
}
