import random

frequency = [0] * 13

for roll in range(36000000):

    die1 = random.randint(1, 6)
    die2 = random.randint(1, 6)

    total = die1 + die2

    frequency[total] += 1

print("Sum\tFrequency")
print("----------------------")

for total in range(2, 13):
    print(total, "\t", frequency[total])
