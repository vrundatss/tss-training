let totalTasks = [];
let completedTasks = [];

function addTask() {
    const input = document.getElementById("taskInput");
    const task = input.value.trim();

    if (task === "") return;

    totalTasks.push(task);
    input.value = "";
    render();
}

function render() {
    const totalDiv = document.getElementById("totalTasks");
    const completedDiv = document.getElementById("completedTasks");

    // Render Total Tasks
    totalDiv.innerHTML = "";
    totalTasks.forEach((task, index) => {
        totalDiv.innerHTML += `
            <div class="task">
                <span>${task}</span>
                <div>
                    <button onclick="completeTask(${index})">Complete</button>
                    <button onclick="removeTask(${index})">Remove</button>
                </div>
            </div>
        `;
    });

    // Render Completed Tasks
    completedDiv.innerHTML = "";
    completedTasks.forEach((task, index) => {
        completedDiv.innerHTML += `
            <div class="task">
                <span>${task}</span>
                <button onclick="removeCompleted(${index})">Remove</button>
            </div>
        `;
    });
}

function removeTask(index) {
    totalTasks.splice(index, 1);
    render();
}

function completeTask(index) {
    const task = totalTasks[index];
    completedTasks.push(task);
    totalTasks.splice(index, 1);
    render();
}

function removeCompleted(index) {
    completedTasks.splice(index, 1);
    render();
}