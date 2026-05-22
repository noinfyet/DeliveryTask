package task;

import java.util.Arrays;
import java.util.Random;

public class Dimensions {
    public final int width;
    public final int depth;
    public final int height;
    public final int weight;

    private static class Generate {
        private static volatile int minWidth = 10;
        private static volatile int maxWidth = 100;

        private static volatile int minDepth = 10;
        private static volatile int maxDepth = 200;

        private static volatile int minHeight = 5;
        private static volatile int maxHeight = 50;

        private static volatile int minWeight = 100;
        private static volatile int maxWeight = 75000;
    }


    private static final Random random = new Random();

    public Dimensions() {
        this.width = random.nextInt(Generate.minWidth, Generate.maxWidth+1);
        this.depth = random.nextInt(Generate.minDepth, Generate.maxDepth+1);
        this.height = random.nextInt(Generate.minHeight, Generate.maxHeight+1);
        this.weight = random.nextInt(Generate.minWeight, Generate.maxWeight+1);
    }
    public Dimensions(int width, int depth, int height, int weight) {
        this.width = width;
        this.depth = depth;
        this.height = height;
        this.weight = weight;
    }

    public static void setGenerate(int minWidth, int maxWidth, int minDepth, int maxDepth,
                                   int minHeight, int maxHeight, int minWeight, int maxWeight) {
        Generate.minWidth = minWidth;
        Generate.maxWidth = maxWidth;

        Generate.minDepth = minDepth;
        Generate.maxDepth = maxDepth;

        Generate.minHeight = minHeight;
        Generate.maxHeight = maxHeight;

        Generate.minWeight = minWeight;
        Generate.maxWeight = maxWeight;
    }

    public boolean fits(Dimensions space) {
        if (weight>space.weight) return false;

        int[] objSides = {this.width, this.depth, this.height};
        int[] spaceSides = {space.width, space.depth, space.height};

        Arrays.sort(objSides);
        Arrays.sort(spaceSides);

        return objSides[0] <= spaceSides[0] && objSides[1] <= spaceSides[1] && objSides[2] <= spaceSides[2];
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("(").append(width).append("x").append(depth).append("x").append(height).append(" cm) - ").append((float) weight/1000).append(" kg");
        return stringBuilder.toString();
    }
}