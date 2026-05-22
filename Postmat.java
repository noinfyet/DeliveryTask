package task;

import java.time.LocalDate;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;

public class Postmat implements DeliveryPoint {
    public final long id;
    private final Position position;
    private final Map<Long, Cell> cells = new TreeMap<>();
    private final int storageTime;
    private static long lastId = 0;

    private static final Random random = new Random();

    public Postmat(int storageTimeDispersion, int maxCellsCount) {
        this.id = lastId++;
        this.position = new Position();
        this.storageTime = random.nextInt(storageTimeDispersion + 1);

        int cellsCount = random.nextInt(2, maxCellsCount + 1);
        for (int i = 0; i < cellsCount; i++) {
            Cell cell = new Cell();
            this.cells.put(cell.id, cell);
        }
    }

    public Postmat(Position position, int storageTime, java.util.Set<Cell> cellsToLoad) {
        this.id = lastId++;
        this.position = position;
        this.storageTime = storageTime;
        for (Cell cell : cellsToLoad) {
            this.cells.put(cell.id, cell);
        }
    }


    public class Cell {
        public final long id;
        public final Dimensions dimensions;
        Parcel parcel = null;
        private static final Random random = new Random(System.nanoTime());
        private static long lastId = 0;

        public Cell() {
            this.id = ++lastId;
            this.dimensions = new Dimensions();
        }

        public Cell(Dimensions dimensions) {
            this.id = ++lastId;
            this.dimensions = dimensions;
        }

        Parcel pickParcel() {
            Parcel extractedParcel = this.parcel;
            this.parcel = null;
            return extractedParcel;
        }

        void putParcel(Parcel parcel) {
            if (this.parcel != null) {
                throw new RuntimeException("Error. Please put parcel in other free cell");
            }
            if (!parcel.dimensions.fits(this.dimensions)) {
                throw new IllegalArgumentException("Error. Parcel is too big for this cell");
            }
            this.parcel = parcel;
        }

        @Override
        public String toString() {
            String status = (parcel == null) ? "Пусто"+dimensions : parcel.toString();
            return String.format("| %-50s |\n", status)+"=".repeat(54);
        }
    }

    @Override
    public Position getPosition() {
        return position;
    }

    @Override
    public LocalDate calculateArrivalDate(Parcel parcel) {
        return parcel.arrivalDate;
    }

    @Override
    public LocalDate calculateReturnDate(Parcel parcel) {
        return parcel.arrivalDate.plusDays(storageTime);
    }

    @Override
    public Dimensions getMaxDimensions() {
        Dimensions maxDimession = new Dimensions(0, 0, 0, 0);
        long maxVolume = 0;

        for (Cell cell : cells.values()) {
            if (cell.parcel == null) {
                long Volume = cell.dimensions.width * cell.dimensions.height * cell.dimensions.depth;
                if (Volume > maxVolume) {
                    maxVolume = Volume;
                    maxDimession = cell.dimensions;
                }
            }
        }
        return maxDimession;
    }

    @Override
    public void acceptParcel(Parcel parcel) {
        if (!parcel.dimensions.fits(getMaxDimensions())) {
            throw new RuntimeException("Error. Postamat doesnt have free cell for this parcel");
        }
        for (Cell cell: cells.values()) {
            if (cell.parcel == null && parcel.dimensions.fits(cell.dimensions)) {
                cell.putParcel(parcel);
                break;
            }
        }
    }

    @Override
    public void pickParcel(long id) {
        for (Cell cell : cells.values()) {
            if (cell.parcel != null && cell.parcel.trackId == id) {
                cell.pickParcel();
                return;
            }
        }
        throw new RuntimeException("Error. Cant find parcel in cells");
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Postmat (id").append(id).append("):\n");
        for (Cell cell: cells.values()) {
            stringBuilder.append(cell).append("\n");
        }
        return stringBuilder.toString();
    }
}