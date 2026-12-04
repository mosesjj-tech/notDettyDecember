function areInLove(flower1, flower2) {
    return (flower1 % 2 === 0 && flower2 % 2 !== 0)
        || (flower1 % 2 !== 0 && flower2 % 2 === 0);
}

console.log(areInLove(4, 7));
console.log(areInLove(3, 5));
console.log(areInLove(8, 2));