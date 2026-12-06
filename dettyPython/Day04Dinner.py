# Merge two sorted arrays without using built-in sort

def merge_sorted_arrays(first, second):

    merged = []

    i = 0
    j = 0

    while i < len(first) and j < len(second):

        if first[i] < second[j]:
            merged.append(first[i])
            i += 1

        else:
            merged.append(second[j])
            j += 1

    while i < len(first):
        merged.append(first[i])
        i += 1

    while j < len(second):
        merged.append(second[j])
        j += 1

    return merged


# Main program

first = [1, 3, 5, 7]
second = [2, 4, 6, 8]

result = merge_sorted_arrays(first, second)

print("First array:", first)
print("Second array:", second)
print("Merged sorted array:", result)