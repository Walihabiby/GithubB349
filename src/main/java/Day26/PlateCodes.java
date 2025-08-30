package Day26;

public enum PlateCodes {

 /*

                Let user enter a plate code,
                based on that plate code, find the city name
                and print it out.
                Plate codes cannot be less than 1, and more than 100.

         */

    WARSAW(11, "Warsaw", "385693"),
    ROME(22, "Rome", "235691"),
    ATHENS(35, "Athens", "45289"),
    BARCELONA(48, "Barcelona", "125896"),;

    private final int plateCode;

    private final String cityName;

    private final String postalCode;

    PlateCodes(int plateCode, String cityName, String postalCode) {
        this.plateCode = plateCode;
        this.cityName = cityName;
        this.postalCode = postalCode;
    }


    // Getters
    public int getPlateCode() {
        return plateCode;
    }

    public String getCityName() {
        return cityName;
    }

    public String getPostalCode() {
        return postalCode;
    }
}