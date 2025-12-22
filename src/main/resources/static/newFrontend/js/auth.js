let isSignup = true;

function toggle() {
    isSignup = !isSignup;
    document.getElementById("title").innerText =
        isSignup ? "Create Account" : "Welcome Back";
    document.getElementById("subtitle").innerText =
        isSignup ? "Join Chronos Scheduler 🚀" : "Login to continue";
    document.getElementById("actionBtn").innerText =
        isSignup ? "Sign Up" : "Login";

    document.getElementById("switchText").innerHTML =
        isSignup
            ? `Already have an account? <a onclick="toggle()">Login</a>`
            : `New here? <a onclick="toggle()">Sign Up</a>`;

    document.getElementById("error").innerText = "";
    document.getElementById("success").innerText = "";
}

async function parseResponse(res) {
    const text = await res.text();
    let data;
    console.log(text)
    try {
        data = text ? JSON.parse(text) : {};
        console.log(data)
    } catch {
        data = { message: text };
    }

    if (!res.ok) {
        throw new Error(data.message || "Request failed");
    }

    return data;
}

async function submit() {
    const username = document.getElementById("username").value;
    const password = document.getElementById("password").value;
    const error = document.getElementById("error");
    const success = document.getElementById("success");

    console.log(isSignup, username, password);
    error.innerText = "";
    success.innerText = "";

    try {
        if (isSignup) {
            const res = await fetch(API_BASE + "/auth/register", {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body : JSON.stringify({ "username" : username, "password" : password })
            });
            console.log("Signup Response:", res.status, res.statusText, "==> ", res)

            const data = await res.text();

            if (!res.ok) throw new Error(data);

            success.innerText =
                "Account created! Verify using the link sent.";
            console.log("Verification Token:", JSON.parse(data).Token);

        } else {
            const uri = "/auth/login?username="+username+"&password="+password;
            const res = await fetch(API_BASE + uri, {
                method: "POST",
                headers: { "Content-Type": "application/json" },
            });
            console.log("Login Response:", res.status, res.statusText, "==> ", res)
            const data = await res.text();
            if (!res.ok) throw new Error(data);

            setToken(JSON.parse(data).Token);
            window.location.href = "jobs.html";
        }
    } catch (e) {
        error.innerText = e.message;
    }
}

async function verifyToken() {
    const token = document.getElementById("verifyToken").value;
    const success = document.getElementById("verifySuccess");
    const error = document.getElementById("verifyError");

    success.innerText = "";
    error.innerText = "";

    if (!token) {
        error.innerText = "Please enter a verification token";
        return;
    }

    try {
        const res = await fetch(
            API_BASE + "/auth/verify?token=" + encodeURIComponent(token),
            { method: "POST" } // or GET depending on backend
        );

        const text = await res.text();

        if (!res.ok) {
            throw new Error(text || "Verification failed");
        }

        success.innerText = text || "✅ Account verified successfully!";
    } catch (e) {
        error.innerText = e.message;
    }
}

