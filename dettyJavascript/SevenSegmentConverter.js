const readline = require("readline");

const input = readline.createInterface({
    input: process.stdin,
    output: process.stdout
});

function ask(question) {
    return new Promise(resolve => {
        input.question(question, resolve);
    });
}

async function main() {

    while (true) {

        let binary = await ask("Enter an 8-bit binary value: ");

        let A = binary.charAt(0) === "1";
        let B = binary.charAt(1) === "1";
        let C = binary.charAt(2) === "1";
        let D = binary.charAt(3) === "1";
        let E = binary.charAt(4) === "1";
        let F = binary.charAt(5) === "1";
        let G = binary.charAt(6) === "1";

        let display = [];

        for (let row = 0; row < 5; row++) {
            display[row] = [];

            for (let column = 0; column < 4; column++) {
                display[row][column] = " ";
            }
        }

        if (A) {
            for (let column = 0; column < 4; column++) {
                display[0][column] = "#";
            }
        }

        if (F) {
            display[1][0] = "#";
        }

        if (B) {
            display[1][3] = "#";
        }

        if (G) {
            for (let column = 0; column < 4; column++) {
                display[2][column] = "#";
            }
        }

        if (E) {
            display[3][0] = "#";
        }

        if (C) {
            display[3][3] = "#";
        }

        if (D) {
            for (let column = 0; column < 4; column++) {
                display[4][column] = "#";
            }
        }

        console.log("\nSeven Segment Display:");

        for (let row = 0; row < 5; row++) {
            let line = "";

            for (let column = 0; column < 4; column++) {
                line += display[row][column];
            }

            console.log(line);
        }

        let answer = await ask("Enter another value? (yes/no): ");

        if (answer.toLowerCase() !== "yes" && answer.toLowerCase() !== "y") {
            break;
        }
    }

    input.close();
}

main();
