def are_in_love(flower1, flower2):
    return (flower1 % 2 == 0 and flower2 % 2 != 0) or \
           (flower1 % 2 != 0 and flower2 % 2 == 0)


print(are_in_love(4, 7))
print(are_in_love(3, 5))
print(are_in_love(8, 2))