const readline = require("readline");

const input = readline.createInterface({
    input: process.stdin,
    output: process.stdout
});

function breakfast(name) {
    return name.toUpperCase();
}

input.question("Enter a sentence: ", function(userInput) {

    let answer = breakfast(userInput);

    console.log(answer);

    input.close();
});