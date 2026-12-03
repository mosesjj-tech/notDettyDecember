const readline = require("readline");

const input = readline.createInterface({
    input: process.stdin,
    output: process.stdout
});

const secretNumber = 7;

function guessNumber() {
    input.question("Guess the number: ", function(answer) {
        let guess = Number(answer);

        if (guess > secretNumber) {
            console.log("Too high!");
            guessNumber();
        } else if (guess < secretNumber) {
            console.log("Too low!");
            guessNumber();
        } else {
            console.log("Correct! You guessed it.");
            input.close();
        }
    });
}

guessNumber();