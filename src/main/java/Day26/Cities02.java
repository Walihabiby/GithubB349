package Day26;

public enum Cities02 {

    /*

            Enum Structure:
                - Enum Constants
                - Variables
                - Constructor

            If you want to have custom values for your enums,
            then just like a normal class, you need variables,
            and a constructor for that.
            EXAMPLE: WARSAW(1, "Warsaw", "010100")

     */

    WARSAW(1, "Warsaw", "010100"),
    ROME(2, "Rome", "010101"),
    ATHENS(3, "Athens", "010102"),
    BARCELONA(4, "Barcelona", "010103"),;

    private final int plateCode;

    private final String cityName;

    private final String postalCode;

    Cities02(int plateCode, String cityName, String postalCode){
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
