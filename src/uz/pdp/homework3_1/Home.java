package uz.pdp.homework3_1;

public class Home {
    Integer qavat;
    String colour;
    Integer roomCount;
    String PersonName;

    public Home(Integer qavat, String colour, Integer roomCount, String PersonName) {
        this.qavat = qavat;
        this.colour = colour;
        this.roomCount = roomCount;
        this.PersonName = PersonName;
    }

    static void main() {
        Home home = new Home(null, null, null, null);

        try {
            int resultQavat = qavatUchun(home.qavat);
            System.out.println("Qavat: " + resultQavat);
        } catch (QavatCantBeLessThanZeroException e) {
            System.out.println("Xato (Qavat): " + e.getMessage());
        } catch (NullPointerException e) {
            System.out.println("Xato (Qavat): Qavat null bo'lmasligi kerak!");
        }

        try {
            String resultRang = rangUchun(home.colour);
            System.out.println("Rang: " + resultRang);
        } catch (RangCantBeBlankException e) {
            System.out.println("Xato (Rang): " + e.getMessage());
        }

        try {
            int resultRoomCount = roomCountUchun(home.roomCount);
            System.out.println("RoomCount: " + resultRoomCount);
        } catch (RoomCountCantBeLessThanTenException e) {
            System.out.println("Xato (RoomCount): " + e.getMessage());
        } catch (NullPointerException e) {
            System.out.println("Xato (RoomCount): RoomCount null bo'lmasligi kerak!");
        }

        try {
            String resultPersonName = personNameUchun(home.PersonName);
            System.out.println("PersonName: " + resultPersonName);
        } catch (PersonNameCantBeBlankException e) {
            System.out.println("Xato (PersonName): " + e.getMessage());
        }

    }

    static int qavatUchun(Integer qavat) throws QavatCantBeLessThanZeroException {
        if (qavat < 0) {
            throw new QavatCantBeLessThanZeroException("Qavad 0 dan kichik bo'lomedi.");
        }
        return qavat;
    }

    static String rangUchun(String colour) throws RangCantBeBlankException {
        if (colour == null || colour.equals("")) {
            throw new RangCantBeBlankException("Rangda hech narsa yo'q");
        }
        return colour;
    }

    static int roomCountUchun(Integer roomCount) throws RoomCountCantBeLessThanTenException {
        if (roomCount < 10) {
            throw  new RoomCountCantBeLessThanTenException("RoomCount 10 dan kichik bo'lomedi.");
        }
        return roomCount;
    }

    static String personNameUchun(String PersonName) throws PersonNameCantBeBlankException{
        if (PersonName == null || PersonName.equals("")) {
            throw new PersonNameCantBeBlankException("PersonName 0 yoki bo'sh bo'lomedi");
        }
        return PersonName;
    }

    static class QavatCantBeLessThanZeroException extends Exception {
        public QavatCantBeLessThanZeroException(String massage) {
            super(massage);
        }
    }

    static class RangCantBeBlankException extends Exception {
        public RangCantBeBlankException(String massage) {
            super(massage);
        }
    }

    static class RoomCountCantBeLessThanTenException extends Exception {
        public RoomCountCantBeLessThanTenException(String massage) {
            super(massage);
        }
    }

    static class PersonNameCantBeBlankException extends Exception {
        public PersonNameCantBeBlankException(String massage) {
            super(massage);
        }
    }
}
