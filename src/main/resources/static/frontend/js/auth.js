let isLogin = true;

function toggle() {
    isLogin = !isLogin;
    document.getElementById("title").innerText = isLogin ? "Login" : "Signup";
    document.querySelector("button").innerText = isLogin ? "Login" : "Create Account";
    document.getElementById("toggleText").innerHTML =
        isLogin
            ? `No account? <a onclick="toggle()">Signup</a>`
            : `Already registered? <a onclick="toggle()">Login</a>`;
}

async function submit() {
    const username = document.getElementById("username").value;
    const password = document.getElementById("password").value;
    const error = document.getElementById("error");
    error.innerText = "";
    console.log(username, password);
    const uri = "/auth/login?username="+username+"&password="+password;
    try {
        if (isLogin) {
            const res = await apiRequest(uri, "POST",
                {
                    "username" : username,
                    "password": password
                }
            );
            setToken(res.Token);
            window.location.href = "jobs.html";
        } else {
            await apiRequest("/auth/register", "POST",
                {
                    "username" : username, "password" : password
                }
            );
            alert("Signup successful. Please login.");
            toggle();
        }
    } catch (e) {
        error.innerText = e.message;
    }
}