const API_BASE = "http://localhost:8081/api";

function getToken() {
    console.log("arun",localStorage.getItem("token")==null)
    return localStorage.getItem("token");
}

function setToken(token) {
    localStorage.setItem("token", token);
}

function logout() {
    localStorage.removeItem("token");
    window.location.href = "index.html";
}

async function apiRequest(url, method = "GET", body) {
    const headers = { "Content-Type": "application/json" };

    const token = getToken();
    if (token) {
        headers["Authorization"] = `Bearer ${token}`;
    }

    const response = await fetch(API_BASE + url, {
        method,
        headers,
        body: body ? JSON.stringify(body) : null
    });

    if (!response.ok) {
        const msg = await response.text();
        throw new Error(msg || "Request failed");
    }
    const data = await response.json();
    console.log(data)
    return data;
}