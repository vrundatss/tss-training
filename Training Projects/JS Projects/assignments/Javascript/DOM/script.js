let studentsList = [
    { id:101, firstName:"Jayesh", lastName:"Vichare", email:"jayesh@gmail.com" },
    { id:102, firstName:"Nitin", lastName:"Shinde", email:"nitin@gmail.com" },
    { id:103, firstName:"Rupesh", lastName:"Singh", email:"rupesh@gmail.com" },
    { id:104, firstName:"Yogi", lastName:"Maurya", email:"yogi@gmail.com" },
    { id:105, firstName:"Mayur", lastName:"Patil", email:"mayur@gmail.com" }
];

const body = document.querySelector("#studnetsTable tbody")

studentsList.forEach(student => {
    let row = document.createElement("tr");

    row.innerHTML = `
        <td>${student.id}</td>
        <td>${student.firstName}</td>
        <td>${student.lastName}</td>
        <td>${student.email}</td>
    `;
    
    body.appendChild(row);
})  

body.addEventListener("click", (e) => {
    if (e.target.tagName === "TD") {
        alert(e.target.innerText);
    }
});



// const bodyRef = document.querySelector("body");
// const html = `<h1>Heading</h1>
// <p>This is a paragraph</p>`;

// // Insert HTML without replacing all existing body content (preserves input/button)
// bodyRef.insertAdjacentHTML("afterbegin", html);

// const pElement = document.createElement("p");
// pElement.textContent = "This is a new paragraph created using createElement";
// bodyRef.appendChild(pElement);


// const players = ["Sachin", "Virat", "Rohit"];
// const ulElement = document.createElement("ul");

// players.forEach(player => {
//     const liElement = document.createElement("li");
//     liElement.textContent = player;
//     ulElement.appendChild(liElement);
// });

// bodyRef.appendChild(ulElement);

// const inputRef = document.querySelector("#input");
// const buttonRef = document.querySelector("#btn");

// if (buttonRef && inputRef) {
//     buttonRef.addEventListener("click", () => {
//         const inputValue = inputRef.value;
//         alert(`You entered: ${inputValue}`);
//     });
// } else {
//     console.warn("Input or button not found: inputRef=", inputRef, "buttonRef=", buttonRef);
// }

// let studentsList=[
//     {
//         id:101,
//         firstName:"Jayesh",
//         lastName:"Vichare",
//         email:"jayesh@gmail.com"
//     },
//     {
//         id:102,
//         firstName:"Nitin",
//         lastName:"Shinde",
//         email:"nitin@gmail.com"
//     },
//     {
//         id:103,
//         firstName:"Rupesh",
//         lastName:"Singh",
//         email:"rupesh@gmail.com"
//     },
//     {
//         id:104,
//         firstName:"Yogi",
//         lastName:"Maurya",
//         email:"yogi@gmail.com"
//     },
//     {
//         id:105,
//         firstName:"Mayur",
//         lastName:"Patil",
//         email:"mayur@gmail.com"
//     }
// ];

// const tableRef = document.createElement("table");
// const headerRow = document.createElement("tr");
// const headerLabels = ["ID", "First Name", "Last Name", "Email"];
// const dataKeys = ["id", "firstName", "lastName", "email"];

// headerLabels.forEach(headerText => {
//     const th = document.createElement("th");
//     th.textContent = headerText;
//     headerRow.appendChild(th);
// });
// tableRef.appendChild(headerRow);

// studentsList.forEach(student => {
//     const row = document.createElement("tr");
//     dataKeys.forEach(field => {
//         const td = document.createElement("td");
//         td.textContent = student[field];
//         row.appendChild(td);
//     });
//     tableRef.appendChild(row);
// });

// bodyRef.appendChild(tableRef);