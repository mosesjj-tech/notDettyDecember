function areInLove(flower1, flower2) {

    if (flower1 % 2 === 0 && flower2 % 2 !== 0) {
        return true;
    }

    if (flower1 % 2 !== 0 && flower2 % 2 === 0) {
        return true;
    }

    return false;
}

console.log(areInLove(4, 7));
console.log(areInLove(3, 5));
console.log(areInLove(2, 6));