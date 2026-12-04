// 1. Count words longer than 5 letters

function countLongWords(sentence) {
    let words = sentence.split(" ");
    let count = 0;

    for (let word of words) {
        if (word.length > 5) {
            count++;
        }
    }

    return count;
}


// 2. Print Fibonacci numbers up to 100

function fibonacci() {
    let first = 0;
    let second = 1;

    while (first <= 100) {
        process.stdout.write(first + " ");

        let next = first + second;
        first = second;
        second = next;
    }

    console.log();
}


// 3. Reverse an array in place

function reverseArray(numbers) {
    let start = 0;
    let end = numbers.length - 1;

    while (start < end) {
        let temp = numbers[start];
        numbers[start] = numbers[end];
        numbers[end] = temp;

        start++;
        end--;
    }
}


// Main program

let sentence = "Hello My People";

console.log("Long words:", countLongWords(sentence));

process.stdout.write("Fibonacci numbers: ");
fibonacci();

let numbers = [1, 2, 3, 4, 5];

reverseArray(numbers);

console.log("Reversed array:", numbers);