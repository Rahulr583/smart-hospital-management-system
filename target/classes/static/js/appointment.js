document.getElementById("appointmentForm").addEventListener("submit", async function (e) {
    e.preventDefault();

    const appointment = {
        patient: document.getElementById("patientName").value,
        doctor: document.getElementById("doctorName").value,
        date: document.getElementById("date").value,
        time: document.getElementById("time").value,
        problem: document.getElementById("problem").value
    };

    const response = await fetch("http://localhost:8080/api/appointments", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(appointment)
    });

    if (response.ok) {
        alert("Appointment Booked Successfully!");
        this.reset();
    } else {
        alert("Error booking appointment");
    }
});