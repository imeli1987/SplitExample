public class Main {
    public static void main(String[] args) {
        String text = "Hello, world!";

        String[] parts = text.split(" ");

        for (String part: parts){
            System.out.println(part);
        }
    }
}