// Write a Java program using forEach and the Stream API: from a list of integers filter the even numbers, map them to squares, collect to a list and find the sum using reduce. From a list of strings, filter those that start with 'A'.
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;
public class Q12 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Integer> nums = Arrays.asList(scanner.nextInt(), scanner.nextInt(), scanner.nextInt(), scanner.nextInt());
        List<Integer> evenSquares = nums.stream().filter(n -> n % 2 == 0).map(n -> n * n).collect(Collectors.toList());
        evenSquares.forEach(System.out::println);
        int sum = evenSquares.stream().reduce(0, Integer::sum);
        System.out.println("Sum: " + sum);
        List<String> words = Arrays.asList(scanner.next(), scanner.next(), scanner.next());
        words.stream().filter(s -> s.startsWith("A")).forEach(System.out::println);
    }
}