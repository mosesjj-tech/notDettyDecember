const readline = require("readline");

const input = readline.createInterface({
    input: process.stdin,
    output: process.stdout
});

function isPrime(number) {
    if (number <= 1) {
        return false;
    }

    for (let i = 2; i < number; i++) {
        if (number % i === 0) {
            return false;
        }
    }

    return true;
}

input.question("Enter a number: ", function(answer) {
    let number = Number(answer);

    console.log("Is prime:", isPrime(number));
    console.log("Prime numbers:");

    for (let i = 2; i <= number; i++) {
        if (isPrime(i)) {
            console.log(i);
        }
    }

    input.close();
});