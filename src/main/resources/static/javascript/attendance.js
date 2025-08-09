function updateClock() {
    const now = new Date();
    const hh = String(now.getHours()).padStart(2, '0');
    const mm = String(now.getMinutes()).padStart(2, '0');
    const ss = String(now.getSeconds()).padStart(2, '0');
    document.getElementById('digital-clock').textContent = `${hh}:${mm}:${ss}`;
}

function isLate(action) {
    const now = new Date();
    const h = now.getHours();
    const m = now.getMinutes();

    switch (action) {
        case 'check-in':
            return (h > 8 || (h === 8 && m > 30)); // Late after 8:30 AM
        case 'break-in':
            return !(h === 11 && m >= 30 && m < 60);
        case 'break-out':
            return (h === 12 && m > 30); // Late after 12:30
        case 'check-out':
            return (h < 17 || (h === 17 && m < 30)); // Early before 5:30 PM
        default:
            return false;
    }
}

function showLateWarning(action) {
    const modal = new bootstrap.Modal(document.getElementById('lateModal'));
    const msg = document.getElementById('lateMessage');

    if (action === 'check-in') {
        msg.textContent = 'You are late for check-in (after 8:30 AM). Proceed?';
    } else if (action === 'break-out') {
        msg.textContent = 'You are late returning from break (after 12:30 PM). Proceed?';
    } else if (action === 'check-out') {
        msg.textContent = 'You are checking out early (before 5:30 PM). Proceed?';
    } else {
        msg.textContent = 'This action is outside the allowed time range. Proceed?';
    }

    modal.show();
}

function handleAction(action) {
    if (isLate(action)) {
        showLateWarning(action);
    } else {
        alert(`${action} recorded successfully!`);
        // TODO: send to backend
    }
}

document.getElementById('check-in').addEventListener('click', () => handleAction('check-in'));
document.getElementById('break-in').addEventListener('click', () => handleAction('break-in'));
document.getElementById('break-out').addEventListener('click', () => handleAction('break-out'));
document.getElementById('check-out').addEventListener('click', () => handleAction('check-out'));

setInterval(updateClock, 1000);
updateClock();
