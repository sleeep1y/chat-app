package uz.pdp.homework_lesson_7;

public record Location(String regionName, String districtName, int homeNumber) {

    public Location {
        if (regionName == null) {
            regionName = "Unknown region";
        }
        if (districtName == null) {
            districtName = "Unknown district";
        }
        if (homeNumber == 0) {
            homeNumber = -1;
        }
    }
}
