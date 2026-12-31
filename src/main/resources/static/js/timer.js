const timer = document.getElementById("timer");
if (timer) {
    const started = Date.now() - Number(timer.dataset.seconds) * 1000;
    const updateTimer = () => {
        const seconds = Math.floor((Date.now() - started) / 1000);
        const minutes = Math.floor(seconds / 60);
        timer.textContent = `${minutes}:${String(seconds % 60).padStart(2, "0")}`;
    };
    updateTimer();
    setInterval(updateTimer, 1000);
}
