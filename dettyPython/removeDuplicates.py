def removeDuplicatesIn(numbers):

    result = []

    for number in numbers:

        if number not in result:
            result.append(number)

    return result


numbers = [1, 2, 2, 3, 1]

result = removeDuplicatesIn(numbers)

print("Unique elements:", result)