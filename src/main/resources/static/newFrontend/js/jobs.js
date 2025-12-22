let editingJobId = null;

async function loadJobs() {
    const jobsRes = await apiRequest("/jobs")
    const jobs = await jobsRes.json();
    aw = jobs
    const table = document.getElementById("jobsTable");
    table.innerHTML = "";


    if (!jobs || jobs.length === 0) {
        table.innerHTML =
            `<tr><td colspan="4" style="text-align:center">No jobs found</td></tr>`;
        return;
    }

    jobs["Jobs"].forEach(job => {
        const row = document.createElement("tr");

        row.innerHTML = `
        <td>${job.name}</td>
        <td><span class="status ${job.status}">${job.status}</span></td>
        <td>${job.runAt || "-"}</td>
        <td>
            <button class="edit-btn">Edit</button>
            <button class="delete-btn">Delete</button>
        </td>
       `

        // Attach handlers SAFELY
        row.querySelector(".edit-btn")
            .addEventListener("click", () =>
                editJob(job.id, job.name, job.command, job.runAt)
            );

        row.querySelector(".delete-btn")
            .addEventListener("click", () =>
                deleteJob(job.id)
            );

        table.appendChild(row);
    });

    console.log(table)
}

function openModal() {
    editingJobId = null;
    document.getElementById("jobModal").classList.remove("hidden");
}

function closeModal() {
    document.getElementById("jobModal").classList.add("hidden");
}

function editJob(id, name, command, runAt) {
    editingJobId = id;
    document.getElementById("jobName").value = name;
    document.getElementById("jobCommand").value = command;
    document.getElementById("jobRunAt").value = runAt;
    openModal();
}

async function saveJob() {
    const jobName = document.getElementById("jobName");
    const jobCommand = document.getElementById("jobCommand");
    const jobRunAt = document.getElementById("jobRunAt");
    if (!jobName.value || !jobCommand.value) return alert("Please fill all fields");


    const payload = {
        name: jobName.value,
        command: jobCommand.value,
        runAt: jobRunAt.value,
        runOnce: true
    };

    if (editingJobId) {
        await apiRequest(`/jobs/${editingJobId}`, "PUT", payload);
    } else {
        await apiRequest("/jobs", "POST", payload);
    }

    closeModal();
    loadJobs();
}

async function deleteJob(id) {
    if (!confirm("Delete this job?")) return;
    await apiRequest(`/jobs/${id}`, "DELETE");
    loadJobs();
}

function renderUserName(){
    const userInfo = document.getElementById("userInfo")
    // userInfo.innerText = localStorage.getItem("token")
    userInfo.innerText += " " + JSON.parse(atob(localStorage.getItem("token").split(".")[1]))["sub"];
    userInfo.style.fontSize = ".7rem"
}

renderUserName()
loadJobs();