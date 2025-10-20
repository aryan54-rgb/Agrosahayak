

public class FarmerInput {
    private String soilType;
    private String season;
    private String lastCrop;

    // Constructor
    public FarmerInput(String soilType, String season, String lastCrop) {
        this.soilType = soilType;
        this.season = season;
        this.lastCrop = lastCrop;
    }

    // Getters & Setters
    public String getSoilType() { return soilType; }
    public String getSeason() { return season; }
    public String getLastCrop() { return lastCrop; }
}
