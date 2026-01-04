public class ConversionTable {

    public static void main(String[] args) {

        final int FEET_IN_MILE = 5280;
        final double KM_IN_MILE = 1.609;

        // Headers (fixed-width)
        System.out.printf("%-8s%-8s%-12s| %-12s%-10s%-12s%n",
                "Miles", "Feet", "Kilometers",
                "Kilometers", "Miles", "Feet");

        // Rows 1..15
        for (int i = 1; i <= 15; i++) {

            int feet = FEET_IN_MILE * i;
            double km = KM_IN_MILE * i;

            double milesFromKm = i / KM_IN_MILE;
            double feetFromKm = milesFromKm * FEET_IN_MILE;

            System.out.printf("%-8d%-8d%-12.3f| %-12d%-10.3f%-12.3f%n",
                    i, feet, km,
                    i, milesFromKm, feetFromKm);
        }
    }
}
