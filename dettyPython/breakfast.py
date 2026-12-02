def are_in_love(flower1, flower2):

    if flower1 % 2 == 0 and flower2 % 2 != 0:
        return True

    if flower1 % 2 != 0 and flower2 % 2 == 0:
        return True

    return False


print(are_in_love(4, 7))
print(are_in_love(3, 5))
print(are_in_love(2, 6))