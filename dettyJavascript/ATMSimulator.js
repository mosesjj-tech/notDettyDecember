const readline = require("readline");

const input = readline.createInterface({
    input: process.stdin,
    output: process.stdout
});

let balance = 1000;

function atm() {
    console.log("\n===== ATM MENU =====");
    console.log("1. Deposit");
    console.log("2. Withdraw");
    console.log("3. Check Balance");
    console.log("4. Exit");

    input.question("Choose an option: ", function(answer) {
        let choice = Number(answer);

        if (choice === 1) {
            input.question("Enter deposit amount: ", function(amount) {
                amount = Number(amount);

                if (amount > 0) {
                    balance += amount;
                    console.log("Deposit successful!");
                } else {
                    console.log("Invalid amount!");
                }

                atm();
            });

        } else if (choice === 2) {
            input.question("Enter withdrawal amount: ", function(amount) {
                amount = Number(amount);

                if (amount > 0 && amount <= balance) {
                    balance -= amount;
                    console.log("Withdrawal successful!");
                } else {
                    console.log("Insufficient balance!");
                }

                atm();
            });

        } else if (choice === 3) {
            console.log("Your balance is: " + balance);
            atm();

        } else if (choice === 4) {
            console.log("Thank you for using the ATM!");
            input.close();

        } else {
            console.log("Invalid option!");
            atm();
        }
    });
}

atm();