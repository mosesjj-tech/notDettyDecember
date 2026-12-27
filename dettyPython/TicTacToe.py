
board = [
    ["1", "2", "3"],
    ["4", "5", "6"],
    ["7", "8", "9"]
]

player = "X"


def display_board():
    print("\nCurrent Board:")

    for row in range(3):
        for column in range(3):
            print(board[row][column], end=" | ")

        print()
        print("------------")


def check_winner(player):

    for row in range(3):
        if (board[row][0] == player and
                board[row][1] == player and
                board[row][2] == player):
            return True

    for column in range(3):
        if (board[0][column] == player and
                board[1][column] == player and
                board[2][column] == player):
            return True

    if (board[0][0] == player and
            board[1][1] == player and
            board[2][2] == player):
        return True

    if (board[0][2] == player and
            board[1][1] == player and
            board[2][0] == player):
        return True

    return False


for move in range(1, 10):

    display_board()

    while True:

        try:
            position = int(input(
                f"Player {player}, select a position (1-9): "
            ))

        except ValueError:
            print("Please enter a number.")
            continue

        if position < 1 or position > 9:
            print("Invalid position. Choose 1 to 9.")
            continue

        row = (position - 1) // 3
        column = (position - 1) % 3

        if board[row][column] == "X" or board[row][column] == "O":
            print("Position already occupied. Try again.")
            continue

        board[row][column] = player

        break

    if check_winner(player):
        display_board()
        print(f"Player {player} wins!")
        break

    if player == "X":
        player = "O"
    else:
        player = "X"

else:
    display_board()
    print("Game ended in a draw!")
