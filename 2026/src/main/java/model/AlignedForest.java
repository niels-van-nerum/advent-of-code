package model;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AlignedForest {
    private static final char tree = '#';
    private final boolean anyRotation;
    private final char[][] grid;
    int size;

    public AlignedForest(InputStream map, boolean anyRotation) {
        grid = buildGrid(readFileLines(map));
        this.anyRotation = anyRotation;
    }

    public int getTrees() {
        return increaseWindow();
    }

    private int increaseWindow() {
        int trees = 0;
        for (int i = 1; i < size; i++) {
            trees += slideOverGrid(i);
        }
        return trees;
    }

    private int slideOverGrid(int frame) {
        int trees = 0;
        for (int x = 0; x < this.size - frame; x++) {
            for (int y = 0; y < this.size - frame; y++) {
                if (!anyRotation && checkGridForTreesInSquare(x, y, frame)) trees++;
                if (anyRotation) trees += checkGridForTreesInAnyRotation(x, y, frame);
            }
        }
        return trees;
    }

    private boolean checkGridForTreesInSquare(int x, int y, int frame) {
        if (!isTree(grid[x][y])) return false;
        if (!isTree(grid[x + frame][y])) return false;
        if (!isTree(grid[x][y + frame])) return false;
        return isTree(grid[x + frame][y + frame]);
    }

    private int checkGridForTreesInAnyRotation(int x, int y, int frame) {
        int trees = 0;
        for (int i = 0; i < frame; i++) {
            if (isTree(grid[x + i][y])
                    && isTree(grid[x + frame][y + i])
                    && isTree(grid[x][y + frame - i])
                    && isTree(grid[x + frame - i][y + frame])) {
                trees++;
            }
        }
        return trees;
    }

    private boolean isTree(char c) {
        return c == tree;
    }

    private char[][] buildGrid(List<String> lines) {
        size = lines.size();

        char[][] grid = new char[size][size];

        for (int y = 0; y < size; y++) {
            grid[y] = lines.get(y).toCharArray();
        }

        return grid;
    }

    private List<String> readFileLines(InputStream file) {
        var lines = new ArrayList<String>();
        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) lines.add(scanner.next());
        }
        return lines;
    }
}
