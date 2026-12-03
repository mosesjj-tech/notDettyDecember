def second_largest(numbers):
    unique_numbers = set(numbers)

    if len(unique_numbers) < 2:
        return "No second largest number"

    unique_numbers.remove(max(unique_numbers))

    return max(unique_numbers)


def count_negative(numbers):
    count = 0

    for number in numbers:
        if number < 0:
            count += 1

    return count


numbers = [-10, 5, 2, 8, -3, 8]

print("Second largest:", second_largest(numbers))
print("Negative numbers:", count_negative(numbers))