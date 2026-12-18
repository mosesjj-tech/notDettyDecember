
for (let day = 1; day <= 12; day++) {

    switch (day) {
        case 1:
            console.log("On the first day of Christmas,");
            break;
        case 2:
            console.log("On the second day of Christmas,");
            break;
        case 3:
            console.log("On the third day of Christmas,");
            break;
        case 4:
            console.log("On the fourth day of Christmas,");
            break;
        case 5:
            console.log("On the fifth day of Christmas,");
            break;
        case 6:
            console.log("On the sixth day of Christmas,");
            break;
        case 7:
            console.log("On the seventh day of Christmas,");
            break;
        case 8:
            console.log("On the eighth day of Christmas,");
            break;
        case 9:
            console.log("On the ninth day of Christmas,");
            break;
        case 10:
            console.log("On the tenth day of Christmas,");
            break;
        case 11:
            console.log("On the eleventh day of Christmas,");
            break;
        case 12:
            console.log("On the twelfth day of Christmas,");
            break;
    }

    console.log("My true love gave to me:");

    for (let gift = day; gift >= 1; gift--) {

        switch (gift) {
            case 1:
                console.log("A partridge in a pear tree.");
                break;
            case 2:
                console.log("Two turtle doves,");
                break;
            case 3:
                console.log("Three French hens,");
                break;
            case 4:
                console.log("Four calling birds,");
                break;
            case 5:
                console.log("Five golden rings,");
                break;
            case 6:
                console.log("Six geese a-laying,");
                break;
            case 7:
                console.log("Seven swans a-swimming,");
                break;
            case 8:
                console.log("Eight maids a-milking,");
                break;
            case 9:
                console.log("Nine ladies dancing,");
                break;
            case 10:
                console.log("Ten lords a-leaping,");
                break;
            case 11:
                console.log("Eleven pipers piping,");
                break;
            case 12:
                console.log("Twelve drummers drumming,");
                break;
        }
    }

    console.log("");
}
