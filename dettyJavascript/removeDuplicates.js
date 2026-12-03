function removeDuplicatesIn(numbers) {

    let result = [];

    for (let i = 0; i < numbers.length; i++) {

        if (!result.includes(numbers[i])) {
            result.push(numbers[i]);
        }
    }

    return result;
}

let numbers = [1, 2, 2, 3, 1];

let result = removeDuplicatesIn(numbers);

console.log("Unique elements:", result);