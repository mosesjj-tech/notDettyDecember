// Merge two sorted arrays without using built-in sort

function mergeSortedArrays(first, second) {

    let merged = [];

    let i = 0;
    let j = 0;

    while (i < first.length && j < second.length) {

        if (first[i] < second[j]) {
            merged.push(first[i]);
            i++;
        } else {
            merged.push(second[j]);
            j++;
        }
    }

    while (i < first.length) {
        merged.push(first[i]);
        i++;
    }

    while (j < second.length) {
        merged.push(second[j]);
        j++;
    }

    return merged;
}


// Main program

let first = [1, 3, 5, 7];
let second = [2, 4, 6, 8];

let result = mergeSortedArrays(first, second);

console.log("First array:", first);
console.log("Second array:", second);
console.log("Merged sorted array:", result);