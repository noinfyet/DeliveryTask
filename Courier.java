package task;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Courier {
    private Map<LocalDate, ArrayList<Event>> tasks = new HashMap<LocalDate, ArrayList<Event>>();
    public void addTask(Event event) {
        tasks.computeIfAbsent(event.executionDate, k -> new ArrayList<>()).add(event);
    }
    public void Work(LocalDate currentDate) {
        ArrayList<Event> taskList = tasks.get(currentDate);
        if (taskList == null) {
            System.out.println("Good day. I dont have to work today\n"+this);
            return;
        }
        for (Event event: taskList) {
            event.execute();
            event = null;
        }
    }

    public static class Event {
        public final LocalDate executionDate;
        public final Parcel parcel;
        public final DeliveryPoint destination;
        public final ActionType actionType;

        public Event(Parcel parcel, DeliveryPoint destination, ActionType actionType) {
            this.parcel = parcel;
            this.destination = destination;
            this.actionType = actionType;
            switch (actionType) {
                case RETURN -> this.executionDate = destination.calculateReturnDate(parcel);
                case DELIVERY -> this.executionDate = destination.calculateArrivalDate(parcel);
                default -> throw new IllegalArgumentException("Unknown action type");
            }
        }

        public enum ActionType {DELIVERY, RETURN}

        public void execute() {
            switch (actionType) {
                case DELIVERY -> destination.acceptParcel(parcel);
                case RETURN -> destination.pickParcel(parcel.trackId);
            }
            System.out.println("Done. "+this+" successful");
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Event ").append(actionType).append(" parcel ").append(parcel).append(" at ").append(executionDate);
            return stringBuilder.toString();
        }
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        for (ArrayList<Event> tasks: tasks.values()) {
            for (Event task : tasks) {
                stringBuilder.append("\n-> ").append(task);
            }
        }
        return stringBuilder.toString();
    }
}