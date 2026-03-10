import java.util.*;
import java.util.stream.*;

public class Main {
    record Student(String name, double gpa, String group) {}

    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        List<String> words = List.of("apple", "banana", "avocado", "cherry", "apricot", "blueberry");
        List<Double> doubles = List.of(3.5, 1.2, 4.8, 2.1, 4.8, 3.5, 1.2);

        List<Student> students = List.of(
                new Student("Alice",   3.8, "A"),
                new Student("Atai",     3.2, "B"),
                new Student("Azamat", 3.9, "A"),
                new Student("Daud",   2.7, "B"),
                new Student("Aiperi",     3.6, "A"),
                new Student("Frank",   3.1, "C"),
                new Student("Eldar",   3.7, "C")
        );


        // 1
        List<Integer> evens = numbers.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());
        System.out.println("1. Even numbers: " + evens);


        // 2
        List<String> upperWords = words.stream()
                .map(String::toUpperCase)
                .collect(Collectors.toList());
        System.out.println("2. Uppercase: " + upperWords);


        // 3
        char letter = 'a';
        long count = words.stream()
                .filter(w -> w.toLowerCase().charAt(0) == letter)
                .count();
        System.out.println("3. Words starting with '" + letter + "': " + count);


        // 4
        List<Double> sortedDesc = doubles.stream()
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());
        System.out.println("4. Sorted descending: " + sortedDesc);


        // 5
        double max = doubles.stream()
                .mapToDouble(Double::doubleValue)
                .max()
                .orElseThrow();
        double min = doubles.stream()
                .mapToDouble(Double::doubleValue)
                .min()
                .orElseThrow();
        System.out.println("5. Max: " + max + ", Min: " + min);


        // 6
        List<Double> noDuplicates = doubles.stream()
                .distinct()
                .collect(Collectors.toList());
        System.out.println("6. No duplicates: " + noDuplicates);


        // 7
        String joined = words.stream()
                .collect(Collectors.joining(", "));
        System.out.println("7. Joined: " + joined);


        // 8
        Map<String, List<Student>> byGroup = students.stream()
                .collect(Collectors.groupingBy(Student::group));
        System.out.println("8. Grouped by group:");
        byGroup.forEach((g, list) -> {
            List<String> names = list.stream().map(Student::name).toList();
            System.out.println("   Group " + g + ": " + names);
        });


        // 9
        double avgGpa = students.stream()
                .mapToDouble(Student::gpa)
                .average()
                .orElseThrow();
        System.out.printf("9. Average GPA: %.2f%n", avgGpa);


        // 10
        List<Student> top3 = students.stream()
                .filter(s -> s.gpa() > 3.5)
                .limit(3)
                .collect(Collectors.toList());
        System.out.println("10. First 3 students with GPA > 3.5: "
                + top3.stream().map(Student::name).toList());


        // 11
        long highGpaCount = students.stream()
                .filter(s -> s.gpa() > 3.5)
                .count();
        System.out.println("11. Students with GPA > 3.5: " + highGpaCount);
    }
}