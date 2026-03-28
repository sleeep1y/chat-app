package uz.pdp.homework3_1;

public class ProgrammingLanguage {
    String name;
    String owner;
    String releaseData;

    public ProgrammingLanguage(String name, String owner, String releaseData) {
        this.name = name;
        this.owner = owner;
        this.releaseData = releaseData;
    }

    static void main() {
        ProgrammingLanguage lang = new ProgrammingLanguage(null, null, null);


        try {
            System.out.println("Name" + lang.name.toUpperCase());
        } catch (NullPointerException e) {
            System.out.println("Name tutildi");
        }

        try {
            System.out.println("Owner" + lang.owner.toUpperCase());
        } catch (NullPointerException e) {
            System.out.println("Owner tutildi");
        }

        try {
            System.out.println("ReleaseData" + lang.releaseData.toUpperCase());
        } catch (NullPointerException e) {
            System.out.println("ReleaseData tutildi");
        }
    }
}
