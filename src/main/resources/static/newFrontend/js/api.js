
const API_BASE = "http://localhost:8081/api";

function getToken() {
    return localStorage.getItem("token");
}
function setToken(token) {
    localStorage.setItem("token", token);
}

function logout() {
    localStorage.removeItem("token");
    window.location.href = "index.html";
}

async function apiRequest(path, method = "GET", body) {
    console.log(path, method, body)

    const token = getToken();
    if (!token) logout();

    headers = { "Content-Type": "application/json" };
    if(token){
        headers["Authorization"] = "Bearer " + token
    }

    const res = await fetch(API_BASE + path, {
        method,
        headers,
        body: body ? JSON.stringify(body) : null
    });
    // console.log(await res.json())
    if (!res.ok) {
        const msg = await res.text();
        throw new Error(msg);
    }

    return res;
}