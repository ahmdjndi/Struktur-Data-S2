import java.util.Stack;
public class StackOperations {
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();
        
        stack.push(10);
        stack.push(20);
        stack.push(30);
        System.out.println("Stack setelah push: " + stack);

        int poppedElement = stack.pop();
        System.out.println("Elemen yang di pop: " + poppedElement);
        System.out.println("Stack Stelah pop: " + stack);
        
        int topElement = stack.peek();
        System.out.println("Eelemen Yang di pop: " + topElement);
        
        stack.clear();
        System.out.println("Stack Setelah Clear: " + stack);
    }
}