
public class Day05Exercise530 {

    private String state;

    public Day05Exercise530(String state) {
        setState(state);
    }

    public void setState(String state) {

        if (state.equals("CT") ||
            state.equals("MA") ||
            state.equals("ME") ||
            state.equals("NH") ||
            state.equals("NJ") ||
            state.equals("NY") ||
            state.equals("PA") ||
            state.equals("VT")) {

            this.state = state;
            System.out.println("Valid state: " + state);

        } else {

            this.state = "Invalid";
            System.out.println("Invalid state code: " + state);
        }
    }

    public String getState() {
        return state;
    }

    public static void main(String[] args) {

        Day05Exercise530 policy1 =
                new Day05Exercise530("NY");

        Day05Exercise530 policy2 =
                new Day05Exercise530("CA");

        System.out.println(policy1.getState());
        System.out.println(policy2.getState());
    }
}
