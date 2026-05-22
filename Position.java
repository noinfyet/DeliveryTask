package task;

import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.Random;

public class Position {
    public final int x;
    public final int y;

    private static volatile int sizeX = 100;
    private static volatile int sizeY = 100;

    private static final Random random = new Random();

    public Position() {
        this.x = random.nextInt(sizeX);
        this.y = random.nextInt(sizeY);
    }
    public Position(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public static void setPlanSize(int x, int y) {
        sizeX = x;
        sizeY = y;
    }

    public static double distance(Position pos1, Position pos2) {
        int dx = pos1.x - pos2.x;
        int dy = pos1.y - pos2.y;
        return Math.sqrt(dx * dx + dy * dy);
    }
    private static double sqDistance(Position pos1, Position pos2) {
        int dx = pos1.x - pos2.x;
        int dy = pos1.y - pos2.y;
        return dx * dx + dy * dy;
    }


    public DeliveryPoint nearest(ArrayList<DeliveryPoint> points) {
        if (points == null || points.isEmpty()) {
            throw new NoSuchElementException();
        }

        DeliveryPoint nearest = null;
        double minSqDistance = Double.MAX_VALUE;

        for (DeliveryPoint point : points) {
            if (point == null) continue;

            double sqDistance = sqDistance(this, point.getPosition());
            if (sqDistance < minSqDistance) {
                minSqDistance = sqDistance;
                nearest = point;
            }
        }

        if (nearest == null) {
            throw new NoSuchElementException();
        }

        return nearest;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("(").append(x).append("; ").append(y).append(")");
        return stringBuilder.toString();
    }
}