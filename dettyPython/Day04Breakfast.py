# 1. Print characters at even indexes

def print_even_index_characters(word):

    for i in range(0, len(word), 2):
        print(word[i], end=" ")

    print()


# 2. Sum numbers from 1 to 100 divisible by 5

def sum_divisible_by_five():

    total = 0

    for i in range(1, 101):

        if i % 5 == 0:
            total += i

    return total


# 3. Find the index of a given value

def find_index(numbers, target):

    for i in range(len(numbers)):

        if numbers[i] == target:
            return i

    return -1


# Main program

word = "SEMICOLON"

print("Characters at even indexes:")
print_even_index_characters(word)

print("Sum divisible by 5:")
print(sum_divisible_by_five())

numbers = [2, 4, 6, 8, 10]

print("Index of 8:")
print(find_index(numbers, 8))

print("Index of 15:")
print(find_index(numbers, 15))