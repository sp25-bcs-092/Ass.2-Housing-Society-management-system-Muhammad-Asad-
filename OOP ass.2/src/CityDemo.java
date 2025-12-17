public class CityDemo {
    public static void main(String[] args) {

        CityHousing lahore = new CityHousing();

        HousingSociety lda1 = lahore.getSociety("LDA Avenue 1");
        Block blockA = lda1.getBlock("Block A");

        Plot p = blockA.findPlot("3-007");

        System.out.println(p);
        System.out.println("Booking: " + p.book());
        System.out.println("Booking again: " + p.book());
        p.cancel();
        System.out.println("After cancel: " + p);
    }
}
