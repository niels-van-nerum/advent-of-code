import java.io.InputStream;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class DustyShed implements Challenge<Integer, Integer> {
    private static final String INPUT_FILE = "DustyShed.txt";
    private List<Integer> values;

    @Override
    public Integer partOne() {
        List<Integer> values = getValues();
        var answer = 1;

        Map<Integer, Long> counts = values.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        for (int i = 0; i < 3; i++) {
            var key = Collections.max(counts.entrySet(), Map.Entry.comparingByValue()).getKey();
            answer *= key;
            counts.remove(key);
        }

        return answer;
    }

    @Override
    public Integer partTwo() {
        List<Integer> values = getValues();
        var answer = 1;

        Map<Integer, Long> counts = values.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        for (int i = 0; i < 3; i++) {
            var key = Collections.min(counts.entrySet(), Map.Entry.comparingByValue()).getKey();
            answer *= key;
            counts.remove(key);
        }

        return answer;
    }

    private List<Integer> getValues() {
        if (values == null) {
            values = readFileValues(getChallengeInput());
        }
        return values;
    }

    private List<Integer> readFileValues(InputStream file) {
        var values = new LinkedList<Integer>();
        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                var line = scanner.nextLine();
                values.add(Integer.parseInt(line));
            }
        }
        return values;
    }

    private InputStream getChallengeInput() {
        var classLoader = DustyShed.class.getClassLoader();
        return classLoader.getResourceAsStream(INPUT_FILE);
    }
}
