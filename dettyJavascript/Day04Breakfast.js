// 1. Print characters at even indexes

function printEvenIndexCharacters(word) {

    for (let i = 0; i < word.length; i += 2) {
        process.stdout.write(word[i] + " ");
    }

    console.log();
}


// 2. Sum numbers from 1 to 100 divisible by 5

function sumDivisibleByFive() {

    let total = 0;

    for (let i = 1; i <= 100; i++) {

        if (i % 5 === 0) {
            total += i;
        }
    }

    return total;
}


// 3. Find the index of a given value

function findIndex(numbers, target) {

    for (let i = 0; i < numbers.length; i++) {

        if (numbers[i] === target) {
            return i;
        }
    }

    return -1;
}


// Main program

let word = "SEMICOLON";

console.log("Characters at even indexes:");
printEvenIndexCharacters(word);

console.log("Sum divisible by 5:");
console.log(sumDivisibleByFive());

let numbers = [2, 4, 6, 8, 10];

console.log("Index of 8:");
console.log(findIndex(numbers, 8));

console.log("Index of 15:");
console.log(findIndex(numbers, 15));