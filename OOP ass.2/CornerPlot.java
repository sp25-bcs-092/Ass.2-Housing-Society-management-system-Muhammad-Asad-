public class CornerPlot extends Plot {

    public CornerPlot(String id, PlotType type, ShapeType shape, double... dims) {
        super(id, type, shape, dims);
        this.price = this.price * 1.08; // 8% premium
    }

    @Override
    public String toString() {
        return super.toString() + " (CORNER)";
    }
}
