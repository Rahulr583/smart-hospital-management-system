const loginForm = document.getElementById("loginForm");

loginForm.addEventListener("submit", async (e) => {

    e.preventDefault();

    const email = document.getElementById("email").value;
    const password = document.getElementById("password").value;

    try {

        const response = await fetch(
            "http://localhost:8080/api/auth/login",
            {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify({
                    email,
                    password
                })
            }
        );

        // ✅ SAFE RESPONSE HANDLING (IMPORTANT FIX)
        const text = await response.text();

        let data;
        try {
            data = JSON.parse(text); // try JSON first
        } catch (e) {
            data = { message: text }; // fallback for plain text
        }

        if (response.ok) {

            alert(data.message || "Login successful");

            // store user info safely
            localStorage.setItem("userEmail", email);

            // ✅ FIXED PATH FOR SPRING BOOT
            window.location.href = "/pages/dashboard.html";

        } else {

            alert(data.message || "Login failed");

        }

    } catch (error) {

        console.log("Login error:", error);

        alert("Server Error");
    }

});