def calculate_wage(deliveries):
    base_pay = 5000
    amount_per_parcel = 0

    if deliveries < 60:
        amount_per_parcel = 160
    elif deliveries < 70:
        amount_per_parcel = 250
    else:
        amount_per_parcel = 500

    total_wage = (deliveries * amount_per_parcel) + base_pay

    return total_wage


deliveries = int(input("Enter successful deliveries: "))

if deliveries < 0 or deliveries > 100:
    print("Please enter a valid number between 0 and 100.")
else:
    wage = calculate_wage(deliveries)
    print("Rider's total wage:", wage)