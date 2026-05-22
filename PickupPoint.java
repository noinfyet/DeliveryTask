package task;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class PickupPoint implements DeliveryPoint{
    public final long id;
    private final Position position;
    private Map<Long, Parcel> parcels = new HashMap<Long, Parcel>();
    private final int unloadingTime;
    private final int storageTime;
    private static long lastId = 0;

    private static final Random random = new Random();

    public PickupPoint(int unloadingTimeDispersion, int storageTimeDispersion) {
        this.id = ++lastId;
        this.position = new Position();
        this.unloadingTime = random.nextInt(1, unloadingTimeDispersion+1);
        this.storageTime = random.nextInt(storageTimeDispersion+1);
    }
    public PickupPoint(Position position, int unloadingTime, int storageTime) {
        this.id = ++lastId;
        this.position = position;
        this.unloadingTime = unloadingTime;
        this.storageTime = storageTime;
    }

    @Override
    public Position getPosition() {
        return position;
    }

    @Override
    public LocalDate calculateArrivalDate(Parcel parcel) {
        return parcel.arrivalDate.plusDays(unloadingTime);
    }

    @Override
    public LocalDate calculateReturnDate(Parcel parcel) {
        return parcel.arrivalDate.plusDays(unloadingTime+storageTime);
    }

    @Override
    public Dimensions getMaxDimensions() {
        return new Dimensions(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE);
    }

    @Override
    public void acceptParcel(Parcel parcel) {
        parcels.put(parcel.trackId, parcel);
    }

    @Override
    public void pickParcel(long id) {
        Parcel extractedParcel = parcels.remove(id);
        if (extractedParcel == null) {
            throw new RuntimeException("Error. Cant find parcel");
        }
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Pickup point (id").append(id).append("):\n");
        for (Parcel parcel: parcels.values()) {
            stringBuilder.append("-> ").append(parcel).append(" unload on ").append(calculateArrivalDate(parcel)).append("\n");
        }
        return stringBuilder.toString();
    }
}