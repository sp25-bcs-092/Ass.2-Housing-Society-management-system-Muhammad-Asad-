public class Block {
    private String name;
    private Plot[][] plots;
    private Park[] parks;
    private CommercialMarket market;

    public Block(String name) {
        this.name = name;
        plots = new Plot[5][];
        int len = 10;

        for (int s = 0; s < 5; s++) {
            plots[s] = new Plot[len++];
            for (int p = 0; p < plots[s].length; p++) {
                String id = (s + 1) + "-" + String.format("%03d", p + 1);
                PlotType type = PlotType.values()[s];
                if ((p + 1) % 5 == 0) type = PlotType.PARKING;

                if ((p + 1) % 4 == 0 && s < 3)
                    plots[s][p] = new CornerPlot(id, type, ShapeType.RECTANGLE, 10, 20);
                else
                    plots[s][p] = new Plot(id, type, ShapeType.RECTANGLE, 10, 20);
            }
        }

        parks = new Park[]{ new Park(ShapeType.RECTANGLE, 30, 40) };
        market = new CommercialMarket(15);
    }

    public Plot findPlot(String id) {
        for (Plot[] row : plots)
            for (Plot p : row)
                if (p.getId().equals(id)) return p;
        return null;
    }

    public String getName() {
        return name;
    }
}
