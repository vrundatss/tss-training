const taskInput = document.getElementById("taskInput");
const dueDateInput = document.getElementById("dueDateInput");
const priorityInput = document.getElementById("priorityInput");
const addTaskBtn = document.getElementById("addTaskBtn");
const taskList = document.getElementById("taskList");
const clearAllBtn = document.getElementById("clearAllBtn");
const themeToggle = document.getElementById("themeToggle");
const filterStatus = document.getElementById("filterStatus");
const sortBy = document.getElementById("sortBy");

// Load theme
document.body.classList.toggle("dark", localStorage.getItem("theme") === "dark");
updateThemeIcon();

// Events
document.addEventListener("DOMContentLoaded", loadTasks);
addTaskBtn.addEventListener("click", addTask);
clearAllBtn.addEventListener("click", clearAllTasks);
themeToggle.addEventListener("click", toggleTheme);
filterStatus.addEventListener("change", renderTasks);
sortBy.addEventListener("change", renderTasks);
taskInput.addEventListener("keypress", (e) => { if (e.key === "Enter") addTask(); });

function getCurrentDateTime() {
  const now = new Date();
  const date = now.toLocaleDateString();
  const time = now.toLocaleTimeString([], { hour: "2-digit", minute: "2-digit" });
  return `${date} ${time}`;
}

function addTask() {
  const text = taskInput.value.trim();
  const dueDate = dueDateInput.value;
  const priority = priorityInput.value;

  if (!text) return alert("Please enter a task!");

  const tasks = getTasks();
  if (tasks.some(t => t.text.toLowerCase() === text.toLowerCase())) {
    alert("This task already exists!");
    return;
  }

  const task = {
    text,
    dueDate: dueDate || "No due date",
    priority,
    completed: false,
    addedOn: getCurrentDateTime(),
    completedOn: null,
  };

  tasks.push(task);
  localStorage.setItem("tasks", JSON.stringify(tasks));
  taskInput.value = "";
  dueDateInput.value = "";
  priorityInput.value = "Low";
  renderTasks();
}

function createTaskElement(task) {
  const li = document.createElement("li");
  if (task.completed) li.classList.add("completed");

  const contentDiv = document.createElement("div");
  contentDiv.className = "task-content";

  const taskText = document.createElement("span");
  taskText.className = "task-text";
  taskText.textContent = task.text;

  const priorityTag = document.createElement("span");
  priorityTag.className = `priority-tag priority-${task.priority}`;
  priorityTag.textContent = task.priority;
  taskText.appendChild(priorityTag);

  const actions = document.createElement("div");
  actions.className = "action-buttons";

  const completeBtn = document.createElement("button");
  completeBtn.textContent = "✔";
  completeBtn.className = "complete-btn";
  completeBtn.addEventListener("click", () => toggleComplete(task.text));

  const editBtn = document.createElement("button");
  editBtn.textContent = "✎";
  editBtn.className = "edit-btn";
  editBtn.addEventListener("click", () => startEdit(task));

  const deleteBtn = document.createElement("button");
  deleteBtn.textContent = "🗑";
  deleteBtn.className = "delete-btn";
  deleteBtn.addEventListener("click", () => deleteTask(task.text));

  actions.append(completeBtn, editBtn, deleteBtn);
  contentDiv.append(taskText, actions);

  const timeStamp = document.createElement("div");
  timeStamp.className = "time-stamp";
  timeStamp.innerHTML = `🕒 Added on: ${task.addedOn}<br>📅 Due: ${task.dueDate}` +
    (task.completedOn ? `<br>✅ Completed: ${task.completedOn}` : "");

  li.append(contentDiv, timeStamp);
  return li;
}

// === Inline Edit Functionality ===
function startEdit(task) {
  const editContainer = document.createElement("div");
  editContainer.className = "edit-container";
  editContainer.style.marginTop = "10px";

  editContainer.innerHTML = `
    <input type="text" id="editText" value="${task.text}" />
    <input type="date" id="editDate" value="${task.dueDate !== 'No due date' ? task.dueDate : ''}" />
    <select id="editPriority">
      <option value="Low" ${task.priority === "Low" ? "selected" : ""}>Low</option>
      <option value="Medium" ${task.priority === "Medium" ? "selected" : ""}>Medium</option>
      <option value="High" ${task.priority === "High" ? "selected" : ""}>High</option>
    </select>
    <button id="saveEditBtn" class="save-btn">💾 Save</button>
  `;

  // Show edit form below task input area
  document.querySelector(".input-section").after(editContainer);

  document.getElementById("saveEditBtn").addEventListener("click", () => {
    const newText = document.getElementById("editText").value.trim();
    const newDate = document.getElementById("editDate").value || "No due date";
    const newPriority = document.getElementById("editPriority").value;

    if (!newText) return alert("Task name cannot be empty.");

    const tasks = getTasks();
    const updated = tasks.map((t) =>
      t.text === task.text
        ? { ...t, text: newText, dueDate: newDate, priority: newPriority }
        : t
    );

    localStorage.setItem("tasks", JSON.stringify(updated));
    editContainer.remove();
    renderTasks();
  });
}

// === Filtering & Sorting ===
function renderTasks() {
  const tasks = getTasks();
  taskList.innerHTML = "";

  let filtered = tasks;
  if (filterStatus.value === "completed") filtered = tasks.filter(t => t.completed);
  if (filterStatus.value === "pending") filtered = tasks.filter(t => !t.completed);

  if (sortBy.value === "dueDate") {
    filtered.sort((a, b) => new Date(a.dueDate) - new Date(b.dueDate));
  } else if (sortBy.value === "priority") {
    const order = { High: 1, Medium: 2, Low: 3 };
    filtered.sort((a, b) => order[a.priority] - order[b.priority]);
  } else {
    filtered.sort((a, b) => new Date(a.addedOn) - new Date(b.addedOn));
  }

  filtered.forEach(task => taskList.appendChild(createTaskElement(task)));
}

function toggleComplete(text) {
  const tasks = getTasks();
  const updated = tasks.map(task => {
    if (task.text === text) {
      task.completed = !task.completed;
      task.completedOn = task.completed ? getCurrentDateTime() : null;
    }
    return task;
  });
  localStorage.setItem("tasks", JSON.stringify(updated));
  renderTasks();
}

function deleteTask(text) {
  const tasks = getTasks().filter(t => t.text !== text);
  localStorage.setItem("tasks", JSON.stringify(tasks));
  renderTasks();
}

function clearAllTasks() {
  if (confirm("Are you sure you want to delete all tasks?")) {
    localStorage.removeItem("tasks");
    renderTasks();
  }
}

function getTasks() {
  return JSON.parse(localStorage.getItem("tasks") || "[]");
}

function loadTasks() {
  renderTasks();
}

// === Theme ===
function toggleTheme() {
  document.body.classList.toggle("dark");
  const theme = document.body.classList.contains("dark") ? "dark" : "light";
  localStorage.setItem("theme", theme);
  updateThemeIcon();
}

function updateThemeIcon() {
  themeToggle.textContent = document.body.classList.contains("dark") ? "☀️" : "🌙";
}
