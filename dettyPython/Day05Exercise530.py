
class AutoPolicy:

    def __init__(self, state):
        self.set_state(state)

    def set_state(self, state):

        if (state == "CT" or
            state == "MA" or
            state == "ME" or
            state == "NH" or
            state == "NJ" or
            state == "NY" or
            state == "PA" or
            state == "VT"):

            self.state = state
            print("Valid state:", state)

        else:

            self.state = "Invalid"
            print("Invalid state code:", state)

    def get_state(self):
        return self.state


policy1 = AutoPolicy("NY")
policy2 = AutoPolicy("CA")

print(policy1.get_state())
print(policy2.get_state())
