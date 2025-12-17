public class Park {
    private ShapeType shape;
    private double[] dims;
    private double area;

    public Park(ShapeType shape, double... dims) {
        this.shape = shape;
        this.dims = dims;
        this.area = dims[0] * dims[1];
    }

    public double getArea() {
        return area;
    }
}
