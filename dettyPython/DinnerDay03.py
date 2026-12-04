# 1. Count words longer than 5 letters

def count_long_words(sentence):
    words = sentence.split()
    count = 0

    for word in words:
        if len(word) > 5:
            count += 1

    return count


# 2. Print Fibonacci numbers up to 100

def fibonacci():
    first = 0
    second = 1

    while first <= 100:
        print(first, end=" ")

        next_number = first + second
        first = second
        second = next_number

    print()


# 3. Reverse an array in place

def reverse_array(numbers):
    start = 0
    end = len(numbers) - 1

    while start < end:
        temp = numbers[start]
        numbers[start] = numbers[end]
        numbers[end] = temp

        start += 1
        end -= 1


# Main program

sentence = "Hello My People"

print("Long words:", count_long_words(sentence))

print("Fibonacci numbers:", end=" ")
fibonacci()

numbers = [1, 2, 3, 4, 5]

reverse_array(numbers)

print("Reversed array:", numbers)