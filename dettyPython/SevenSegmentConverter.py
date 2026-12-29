while True:

    binary = input("Enter an 8-bit binary value: ")

    A = binary[0] == "1"
    B = binary[1] == "1"
    C = binary[2] == "1"
    D = binary[3] == "1"
    E = binary[4] == "1"
    F = binary[5] == "1"
    G = binary[6] == "1"

    display = []

    for row in range(5):
        display.append([])

        for column in range(4):
            display[row].append(" ")

    if A:
        for column in range(4):
            display[0][column] = "#"

    if F:
        display[1][0] = "#"

    if B:
        display[1][3] = "#"

    if G:
        for column in range(4):
            display[2][column] = "#"

    if E:
        display[3][0] = "#"

    if C:
        display[3][3] = "#"

    if D:
        for column in range(4):
            display[4][column] = "#"

    print("\nSeven Segment Display:")

    for row in range(5):
        for column in range(4):
            print(display[row][column], end="")

        print()

    answer = input("Enter another value? (yes/no): ")

    if answer.lower() != "yes" and answer.lower() != "y":
        break
