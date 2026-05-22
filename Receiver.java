package task;

public class Receiver {
    public final long id;
    public final Position position;
    public final String name;
    private static long lastId = 0;

    public Receiver() {
        this.id = lastId++;
        this.position = new Position();
        this.name = "Пользователь " + lastId;
    }
    public Receiver(Position position, String name) {
        this.id = ++lastId;
        this.position = position;
        this.name = name;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("User (id").append(id).append(") ").append(name).append(" at ").append(position);
        return stringBuilder.toString();
    }
}