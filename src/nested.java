public class nested {
    public static void main(String[] args) {
        boolean isStudent = true;
        boolean isSenior = true;
        double price = 99.99;
        if (isStudent) {
            if (isSenior) {
                System.out.println("you get a student discount of 10%");
                price *= 0.9;
            } else {
                price *= 1;
            }
            System.out.println("the price is " + price);
        }
    }
}