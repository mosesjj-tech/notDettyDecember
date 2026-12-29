# Create a 10 by 11 drawing surface
picture = []

for row in range(10):
    picture.append([])

    for column in range(11):
        picture[row].append(" ")

# Draw a tree
picture[0][5] = "*"

picture[1][4] = "*"
picture[1][5] = "*"
picture[1][6] = "*"

picture[2][3] = "*"
picture[2][4] = "*"
picture[2][5] = "*"
picture[2][6] = "*"
picture[2][7] = "*"

picture[3][2] = "*"
picture[3][3] = "*"
picture[3][4] = "*"
picture[3][5] = "*"
picture[3][6] = "*"
picture[3][7] = "*"
picture[3][8] = "*"

picture[4][1] = "*"
picture[4][2] = "*"
picture[4][3] = "*"
picture[4][4] = "*"
picture[4][5] = "*"
picture[4][6] = "*"
picture[4][7] = "*"
picture[4][8] = "*"
picture[4][9] = "*"

picture[5][2] = "*"
picture[5][3] = "*"
picture[5][4] = "*"
picture[5][5] = "*"
picture[5][6] = "*"
picture[5][7] = "*"
picture[5][8] = "*"

picture[6][3] = "*"
picture[6][4] = "*"
picture[6][5] = "*"
picture[6][6] = "*"
picture[6][7] = "*"

picture[7][4] = "*"
picture[7][5] = "*"
picture[7][6] = "*"

picture[8][5] = "*"

# Print the picture using nested loops
for row in range(10):
    for column in range(11):
        print(picture[row][column], end="")
    print()
