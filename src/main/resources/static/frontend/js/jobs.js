if (!getToken()) logout();

async function loadJobs() {
    const tbody = document.getElementById("jobs");
    tbody.innerHTML = "";

    const res = await apiRequest("/jobs/user/" + getUserIdFromToken());
    res.forEach(job => {
        const row = document.createElement("tr");
        row.innerHTML = `
            <td>${job.name}</td>
            <td>${job.status}</td>
            <td>${job.runAt || "-"}</td>
            <td>
                <button onclick="deleteJob(${job.id})">Delete</button>
            </td>
        `;
        tbody.appendChild(row);
    });
}

async function createJob() {
    const name = document.getElementById("name").value;
    const command = document.getElementById("command").value;
    const runAt = document.getElementById("runAt").value;

    const res = await apiRequest("/jobs", "POST", {
        name,
        command,
        runOnce: true,
        runAt,
        description: "",
        userId: getUserIdFromToken()
    });
    console.log(res);
    loadJobs();
}

async function deleteJob(id) {
    console.log(id);
    await apiRequest(`/jobs/${id}`, "DELETE");
    loadJobs();
}

function getUserIdFromToken() {
    const token = getToken();
    const payload = JSON.parse(atob(token.split(".")[1]));
    return payload.userId; // ensure backend includes this
}

loadJobs();