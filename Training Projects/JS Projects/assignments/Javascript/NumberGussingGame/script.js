startGame();

document.getElementById("newGameBtn").onclick = function () {
    startGame();
};

function startGame() {
    let totalBoxes;

    do {
        totalBoxes = Number(prompt("Enter number of boxes (> 3):"));
    } while (totalBoxes <= 3 || isNaN(totalBoxes));

    let randomNumber = Math.floor(Math.random() * totalBoxes) + 1;

    let maxTries = Math.floor(Math.log2(totalBoxes));
    let triesLeft = maxTries;

    let gameOver = false;

    let container = document.getElementById("container");
    let info = document.getElementById("info");

    container.innerHTML = "";

    info.innerText = "Tries left: " + triesLeft;

    for (let i = 1; i <= totalBoxes; i++) {
        let box = document.createElement("div");
        box.className = "box";
        box.innerText = i;

        box.onclick = function () {
            if (gameOver) return;

            box.classList.add("used");

            triesLeft--;

            if (i === randomNumber) {
                box.style.backgroundColor = "green";
                info.innerText = "You won!";
                gameOver = true;

                disableAllBoxes();
            }
            else if (i < randomNumber) {
                box.style.backgroundColor = "yellow";
                info.innerText = "Too low! Tries left: " + triesLeft;
            }
            else {
                box.style.backgroundColor = "red";
                info.innerText = "Too high! Tries left: " + triesLeft;
            }

            if (triesLeft === 0 && !gameOver) {
                info.innerText = "Game Over! Number was " + randomNumber;
                gameOver = true;

                document.querySelectorAll(".box")[randomNumber - 1].style.backgroundColor = "green";

                disableAllBoxes();
            }
        };

        container.appendChild(box);
    }

    function disableAllBoxes() {
        document.querySelectorAll(".box").forEach(b => {
            b.classList.add("used");
        });
    }
}