import task.*;

import java.time.LocalDate;
import java.util.*;

public class Main {
    public static class DeliveryApp {
        Courier courier = new Courier();
        ArrayList<DeliveryPoint> points = new ArrayList<>();
        ArrayList<Receiver> receivers = new ArrayList<>();

        private static class Parameters {
            static final int STORAGETIME_DISPERSION = 10;
            static final int MAX_CELL_COUNT = 10;
            static final int UNLOADTIME_DISPERSION = 5;
        }

        private final Random random = new Random();

        public DeliveryApp(int pointsCount, int receiversCount) {
            for (int count = 0; count<pointsCount; count++) {
                points.add(new Postmat(Parameters.STORAGETIME_DISPERSION, Parameters.MAX_CELL_COUNT));
                points.add(new PickupPoint(Parameters.UNLOADTIME_DISPERSION, Parameters.STORAGETIME_DISPERSION));
            }
            for (int count = 0; count<receiversCount; count++) {
                receivers.add(new Receiver());
            }
        }

        public void addParcells(int parcelsCount, LocalDate date, int dateDispersion) {
            for (int count = 0; count < parcelsCount; count++) {
                Parcel parcel = new Parcel(random.nextInt(receivers.size()), date, dateDispersion);
                Receiver receiver = receivers.get((int) parcel.receiver);

                ArrayList<DeliveryPoint> pointsCopy = new ArrayList<>(points);

                while (!pointsCopy.isEmpty()) {
                    DeliveryPoint nearest = receiver.position.nearest(pointsCopy);

                    if (nearest == null) {
                        System.out.println("Parcel (id"+parcel.trackId+") canceled.");
                        break;
                    }

                    if (parcel.dimensions.fits(nearest.getMaxDimensions())) {
                        System.out.println("");

                        Courier.Event deliveryTask = new Courier.Event(parcel, nearest, Courier.Event.ActionType.DELIVERY);
                        courier.addTask(deliveryTask);

                        Courier.Event returnTask = new Courier.Event(parcel, nearest, Courier.Event.ActionType.RETURN);
                        courier.addTask(returnTask);

                        break;
                    } else {
                        pointsCopy.remove(nearest);
                    }
                }
            }
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            for (DeliveryPoint point: points) {
                stringBuilder.append("\n\n\n").append(point);
            }
            return stringBuilder.toString();
        }
    }
    public static void main(String[] args) throws InterruptedException {
        int daysPassed = 0;
        int dayTime = 20000;
        DeliveryApp app = new DeliveryApp(1, 20);
        final Random random = new Random();
        while (true) {
            LocalDate currentDate = LocalDate.now().plusDays(daysPassed);
            System.out.println(app);
            app.addParcells(random.nextInt(1,2), currentDate, 3);
            System.out.println(currentDate);
            app.courier.Work(currentDate);
            daysPassed++;
            Thread.sleep(dayTime);
        }
    }
}