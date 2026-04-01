public class UC7HelloApp {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Hello, World!");
        } else {
            // Use String.join() to concatenate names with comma and space
            String names = String.join(", ", args);

            System.out.println("Hello, " + names + "!");
        }
    }
}