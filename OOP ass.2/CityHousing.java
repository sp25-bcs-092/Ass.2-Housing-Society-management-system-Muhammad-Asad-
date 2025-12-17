public class CityHousing {
    private HousingSociety[] societies = new HousingSociety[2];

    public CityHousing() {
        societies[0] = new HousingSociety("LDA Avenue 1");
        societies[1] = new HousingSociety("LDA Avenue 2");
    }

    public HousingSociety getSociety(String name) {
        for (HousingSociety s : societies)
            if (s.getName().equals(name)) return s;
        return null;
    }
}
