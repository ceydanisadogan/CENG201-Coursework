import java.util.Scanner;

public class PalindromeDemo {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = input.nextLine();

        Stack stack = new Stack(text.length());
        Queue queue = new Queue(text.length());

        for (int i = 0; i < text.length(); i++) {
            char character = text.charAt(i);
            stack.push(character);
            queue.enqueue(character);
        }

        boolean isPalindrome = true;

        while (!stack.isEmpty()) {
            char stackCharacter = stack.pop();
            char queueCharacter = queue.dequeue();

            if (stackCharacter != queueCharacter) {
                isPalindrome = false;
                break;
            }
        }

        if (isPalindrome) {
            System.out.println("PALINDROME");
        } else {
            System.out.println("NOT PALINDROME");
        }

        input.close();
    }
}
