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

async function verify(){
    const token = document.getElementById("token").value;

    const response = await fetch(API_BASE + "/auth/verify?token="+token, {
        method : "POST",
        headers : {"Content-Type":"application/json"}
    });
    if(response.ok) alert("User Verified Successfully.");
    console.log(response);
}

async function submit() {
    const username = document.getElementById("username").value;
    const password = document.getElementById("password").value;
    const error = document.getElementById("error");
    error.innerText = "";
    console.log(username, password);

    try {

        if (isLogin) {
            const uri = "/auth/login?username="+username+"&password="+password;

            const res = await apiRequest(uri, "POST");
            setToken(res.Token);
            window.location.href = "jobs.html";
        } else {
            const res = await apiRequest("/auth/register", "POST",
                {
                    "username" : username, "password" : password
                }
            );


            console.log("RegistrationResponse" , res.Token)
            alert("Signup successful. Verify and login. \n Token : " + res.Token);
            toggle();
        }
    } catch (e) {
        error.innerText = e.message;
    }
}