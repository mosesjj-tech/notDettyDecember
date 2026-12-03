function secondLargest(numbers) {
    let uniqueNumbers = [...new Set(numbers)];

    if (uniqueNumbers.length < 2) {
        return "No second largest number";
    }

    uniqueNumbers.sort(function(a, b) {
        return b - a;
    });

    return uniqueNumbers[1];
}


function countNegative(numbers) {
    let count = 0;

    for (let number of numbers) {
        if (number < 0) {
            count++;
        }
    }

    return count;
}


let numbers = [-10, 5, 2, 8, -3, 8];

console.log("Second largest:", secondLargest(numbers));
console.log("Negative numbers:", countNegative(numbers));