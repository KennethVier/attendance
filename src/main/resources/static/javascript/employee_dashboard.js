document.addEventListener('DOMContentLoaded', () => {
    const frontBody = document.getElementById("front-timesheet-body");

    for (let i = 1; i <= 15; i++) {
        const frontRow = document.createElement('tr');

        frontRow.innerHTML = `
            <td class="timesheet-cell border border-black text-center">${i}</td>
            <td class="timesheet-cell border border-black"></td>
            <td class="timesheet-cell border border-black"></td>
            <td class="timesheet-cell border border-black"></td>
            <td class="timesheet-cell border border-black"></td>
            <td class="timesheet-cell border border-black"></td>
            <td class="timesheet-cell border border-black"></td>
            <td class="timesheet-cell border border-black"></td>
        `;

        frontBody.appendChild(frontRow);
    }
});
