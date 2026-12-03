def string_lengths(words):
    result = []

    for word in words:
        if len(word) > 0:
            result.append(len(word))

    return result


words = ["apple", "banana", "", "orange", ""]

answer = string_lengths(words)

print(answer)