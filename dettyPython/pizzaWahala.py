people = int(input("Enter number of people: "))

pizzaType = input("Enter pizza type: ")

slicesPerBox = 0
pricePerBox = 0

if pizzaType.lower() == "sapa size":
    slicesPerBox = 4
    pricePerBox = 2500

elif pizzaType.lower() == "small money":
    slicesPerBox = 6
    pricePerBox = 2900

elif pizzaType.lower() == "big boys":
    slicesPerBox = 8
    pricePerBox = 4000

elif pizzaType.lower() == "odogwu":
    slicesPerBox = 12
    pricePerBox = 5200

else:
    print("Invalid pizza type.")