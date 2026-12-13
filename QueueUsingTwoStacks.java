import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class QueueUsingTwoStacks {
    private final Deque<Integer> input = new ArrayDeque<>();
    private final Deque<Integer> output = new ArrayDeque<>();

    private void enqueue(int value) {
        input.push(value);
    }

    private void moveIfNeeded() {
        if (output.isEmpty()) {
            while (!input.isEmpty()) {
                output.push(input.pop());
            }
        }
    }

    private Integer dequeue() {
        moveIfNeeded();
        return output.isEmpty() ? null : output.pop();
    }

    private Integer peek() {
        moveIfNeeded();
        return output.peek();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int operationCount = Integer.parseInt(scanner.nextLine().trim());
        QueueUsingTwoStacks queue = new QueueUsingTwoStacks();

        for (int i = 0; i < operationCount; i++) {
            String operation = scanner.nextLine().trim();
            String command = operation;
            String argument = "";
            int open = operation.indexOf('(');
            if (open >= 0 && operation.endsWith(")")) {
                command = operation.substring(0, open);
                argument = operation.substring(open + 1, operation.length() - 1).trim();
            } else {
                int separator = operation.indexOf(' ');
                if (separator >= 0) {
                    command = operation.substring(0, separator);
                    argument = operation.substring(separator + 1).trim();
                }
            }

            if (command.equalsIgnoreCase("enqueue")) {
                queue.enqueue(Integer.parseInt(argument));
            } else if (command.equalsIgnoreCase("dequeue")) {
                Integer value = queue.dequeue();
                System.out.println(value == null ? "Queue is empty" : "Dequeued = " + value);
            } else if (command.equalsIgnoreCase("peek")) {
                Integer value = queue.peek();
                System.out.println(value == null ? "Queue is empty" : "Front = " + value);
            } else if (command.equalsIgnoreCase("isempty")) {
                System.out.println(queue.input.isEmpty() && queue.output.isEmpty());
            } else {
                throw new IllegalArgumentException("Unknown queue operation: " + command);
            }
        }
    }
}
