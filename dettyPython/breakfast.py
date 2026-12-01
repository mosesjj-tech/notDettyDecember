def breakfast(name):
    result = name.upper()
    return result


user_input = input("Enter a sentence: ")

answer = breakfast(user_input)

print(answer)