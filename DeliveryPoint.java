package task;

import java.time.LocalDate;

public interface DeliveryPoint {
    Position getPosition();

    LocalDate calculateArrivalDate(Parcel parcel);
    LocalDate calculateReturnDate(Parcel parcel);

    Dimensions getMaxDimensions();

    void acceptParcel(Parcel parcel);
    void pickParcel(long id);
}