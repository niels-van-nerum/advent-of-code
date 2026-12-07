import model.AlignedForest;

import java.io.InputStream;

public class FoggyForest implements Challenge<Integer, Integer> {
    private static final String INPUT_FILE = "FoggyForest.txt";

    @Override
    public Integer partOne() {
        var input = getChallengeInput();
        AlignedForest forest = new AlignedForest(input, false);
        return forest.getTrees();
    }

    @Override
    public Integer partTwo() {
        var input = getChallengeInput();
        AlignedForest forest = new AlignedForest(input, true);
        return forest.getTrees();
    }

    private InputStream getChallengeInput() {
        var classLoader = FoggyForest.class.getClassLoader();
        return classLoader.getResourceAsStream(INPUT_FILE);
    }
}
