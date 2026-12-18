
class AutoPolicy {

    constructor(state) {
        this.setState(state);
    }

    setState(state) {

        if (state === "CT" ||
            state === "MA" ||
            state === "ME" ||
            state === "NH" ||
            state === "NJ" ||
            state === "NY" ||
            state === "PA" ||
            state === "VT") {

            this.state = state;
            console.log("Valid state:", state);

        } else {

            this.state = "Invalid";
            console.log("Invalid state code:", state);
        }
    }

    getState() {
        return this.state;
    }
}

let policy1 = new AutoPolicy("NY");
let policy2 = new AutoPolicy("CA");

console.log(policy1.getState());
console.log(policy2.getState());
