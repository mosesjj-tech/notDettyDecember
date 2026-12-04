def check_even(numbers):
    for number in numbers:
        if number % 2 != 0:
            return False

    return True


numbers = []

for i in range(3):
    number = int(input("Enter a number: "))
    numbers.append(number)

result = check_even(numbers)

print(result)