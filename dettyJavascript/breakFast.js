const readline = require("readline");

const input = readline.createInterface({
    input: process.stdin,
    output: process.stdout
});

function splitWords(sentence) {
    return sentence.split(" ");
}

input.question("Enter a sentence: ", function(sentence) {
    let words = splitWords(sentence);

    console.log(words);

    input.close();
});