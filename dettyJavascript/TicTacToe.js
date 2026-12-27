
const readline = require("readline");

const input = readline.createInterface({
    input: process.stdin,
    output: process.stdout
});

let board = [
    ["1", "2", "3"],
    ["4", "5", "6"],
    ["7", "8", "9"]
];

let player = "X";
let move = 0;

function displayBoard() {
    console.log("\nCurrent Board:");

    for (let row = 0; row < 3; row++) {
        for (let column = 0; column < 3; column++) {
            process.stdout.write(board[row][column] + " | ");
        }

        console.log();
        console.log("------------");
    }
}

function checkWinner(player) {

    for (let row = 0; row < 3; row++) {
        if (
            board[row][0] === player &&
            board[row][1] === player &&
            board[row][2] === player
        ) {
            return true;
        }
    }

    for (let column = 0; column < 3; column++) {
        if (
            board[0][column] === player &&
            board[1][column] === player &&
            board[2][column] === player
        ) {
            return true;
        }
    }

    if (
        board[0][0] === player &&
        board[1][1] === player &&
        board[2][2] === player
    ) {
        return true;
    }

    if (
        board[0][2] === player &&
        board[1][1] === player &&
        board[2][0] === player
    ) {
        return true;
    }

    return false;
}

function playGame() {

    displayBoard();

    input.question(
        `Player ${player}, select a position (1-9): `,
        function (answer) {

            let position = Number(answer);

            if (
                answer.trim() === "" ||
                !Number.isInteger(position) ||
                position < 1 ||
                position > 9
            ) {
                console.log("Invalid position. Choose a number from 1 to 9.");
                playGame();
                return;
            }

            let row = Math.floor((position - 1) / 3);
            let column = (position - 1) % 3;

            if (
                board[row][column] === "X" ||
                board[row][column] === "O"
            ) {
                console.log("Position already occupied. Try again.");
                playGame();
                return;
            }

            board[row][column] = player;
            move++;

            if (checkWinner(player)) {
                displayBoard();
                console.log(`Player ${player} wins!`);
                input.close();
                return;
            }

            if (move === 9) {
                displayBoard();
                console.log("Game ended in a draw!");
                input.close();
                return;
            }

            if (player === "X") {
                player = "O";
            } else {
                player = "X";
            }

            playGame();
        }
    );
}

playGame();
