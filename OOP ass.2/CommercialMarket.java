public class CommercialMarket {
    private Shop[] shops;
    private int size = 0;

    public CommercialMarket(int capacity) {
        shops = new Shop[capacity];
        for (int i = 0; i < capacity; i++) {
            shops[size++] = new Shop("Shop-" + (i + 1));
        }
    }

    public Shop[] getVacantShops() {
        int count = 0;
        for (int i = 0; i < size; i++)
            if (shops[i].isAvailable()) count++;

        Shop[] result = new Shop[count];
        int idx = 0;
        for (int i = 0; i < size; i++)
            if (shops[i].isAvailable()) result[idx++] = shops[i];

        return result;
    }
}
