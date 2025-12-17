public class Plot {
    protected String id;
    protected PlotType type;
    protected ShapeType shape;
    protected double[] dims;
    protected double area;
    protected double price;
    protected boolean available = true;

    public Plot(String id, PlotType type, ShapeType shape, double... dims) {
        this.id = id;
        this.type = type;
        this.shape = shape;
        this.dims = dims;
        this.area = calculateArea();
        this.price = calculatePrice();
    }

    protected double calculateArea() {
        switch (shape) {
            case RECTANGLE:
                return dims[0] * dims[1];
            case TRAPEZOID:
                return ((dims[0] + dims[1]) / 2) * dims[2];
            case L_SHAPE:
                return (dims[0] * dims[1]) + (dims[2] * dims[3]);
        }
        return 0;
    }

    protected double calculatePrice() {
        switch (type) {
            case RES_5_MARLA: return 4_000_000;
            case RES_10_MARLA: return 7_500_000;
            case RES_1_KANAL: return 14_000_000;
            case COMM_SHOP: return 3_000_000;
            case COMM_OFFICE: return 5_000_000;
            case PARKING: return 200_000;
        }
        return 0;
    }

    public boolean book() {
        if (!available) return false;
        available = false;
        return true;
    }

    public void cancel() {
        available = true;
    }

    public boolean isAvailable() {
        return available;
    }

    public String getId() {
        return id;
    }

    public PlotType getType() {
        return type;
    }

    @Override
    public String toString() {
        return id + " | " + type +
               " | Area: " + area +
               " | Price: " + price +
               " | " + (available ? "Available" : "Booked");
    }
}
