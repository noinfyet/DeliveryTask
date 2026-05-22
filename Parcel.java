package task;

import java.time.LocalDate;
import java.util.Random;

public class Parcel {
    public final long trackId;
    public final Dimensions dimensions;
    public final long receiver;
    public final LocalDate arrivalDate;
    private static long lastId;

    private static final Random random = new Random();

    public Parcel(long receiver, LocalDate arrivalDate, int dateDispersion) {
        this.trackId = ++lastId;
        this.dimensions = new Dimensions();
        this.receiver = receiver;
        this.arrivalDate = arrivalDate.plusDays(random.nextInt(dateDispersion));
    }

    public Parcel(Dimensions dimensions, long receiver, LocalDate arrivalDate) {
        this.trackId = ++lastId;
        this.dimensions = dimensions;
        this.receiver = receiver;
        this.arrivalDate = arrivalDate;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TrackId(").append(trackId).append("):  ").append(dimensions).
                append(" to (id").append(receiver).append(") on arrival date ").append(arrivalDate);
        return stringBuilder.toString();
    }
}
