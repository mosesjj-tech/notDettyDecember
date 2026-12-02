const readline = require("readline");

const input = readline.createInterface({
    input: process.stdin,
    output: process.stdout
});

function calculateWage(deliveries) {
    let basePay = 5000;
    let amountPerParcel = 0;

    if (deliveries < 60) {
        amountPerParcel = 160;
    } 
    else if (deliveries < 70) {
        amountPerParcel = 250;
    } 
    else {
        amountPerParcel = 500;
    }

    let totalWage = (deliveries * amountPerParcel) + basePay;

    return totalWage;
}

input.question("Enter successful deliveries: ", function(answer) {
    let deliveries = Number(answer);

    if (isNaN(deliveries) || deliveries < 0 || deliveries > 100) {
        console.log("Please enter a valid number between 0 and 100.");
    } 
    else {
        let wage = calculateWage(deliveries);

        console.log("Rider's total wage: " + wage);
    }

    input.close();
});