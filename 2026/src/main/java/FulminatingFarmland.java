import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;

public class FulminatingFarmland implements Challenge<Integer, Integer> {
    private static final String INPUT_FILE = "FulminatingFarmland.txt";
    private final char[] pattern = {'r', 'o', 'y', 'g', 'b', 'v'};
    private char[] values;

    @Override
    public Integer partOne() {
        int position = 0;

        int indexOfPreviousChar = 0;
        for (char instruction : getValues()) {
            int index = findIndexOfCharInPattern(instruction);
            if (index == indexOfPreviousChar) position += pattern.length;
            if (indexOfPreviousChar < index) position += index - indexOfPreviousChar;
            if (index < indexOfPreviousChar) position += index - indexOfPreviousChar + pattern.length;
            indexOfPreviousChar = index;
        }

        return position;
    }

    @Override
    public Integer partTwo() {
        return getValues().length * 6 - 5;
    }

    private int findIndexOfCharInPattern(char c) {
        for (int i = 0; i < pattern.length; i++) {
            if (pattern[i] == c) return i;
        }
        throw new RuntimeException("Could not find character in pattern");
    }

    private char[] getValues() {
        if (values == null) {
            values = getChallengeInput();
        }
        return values;
    }

    private char[] getChallengeInput() {
        String filePath = Objects.requireNonNull(getClass().getClassLoader().getResource(INPUT_FILE)).getPath();
        try {
            return Files.readString(Path.of(filePath)).strip().toCharArray();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
