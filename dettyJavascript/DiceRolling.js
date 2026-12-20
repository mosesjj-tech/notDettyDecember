let frequency = new Array(13).fill(0);

for (let roll = 1; roll <= 36000000; roll++) {
    let die1 = Math.floor(Math.random() * 6) + 1;
    let die2 = Math.floor(Math.random() * 6) + 1;

    let sum = die1 + die2;

    frequency[sum]++;
}

console.log("Sum\tFrequency");
console.log("----------------------");

for (let sum = 2; sum <= 12; sum++) {
    console.log(sum + "\t" + frequency[sum]);
}
