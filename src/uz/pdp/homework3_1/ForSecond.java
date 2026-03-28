package uz.pdp.homework3_1;

public class ForSecond {
    static void main() {
        int[] arr = {1, 2, 21, 21, 34, 12, 4, 12, 42, 23};

        IO.print("Enter random number 1 to 10: ");
        Integer command = Integer.parseInt(IO.readln());


        try {
            int result = getNumber(arr, command);
            System.out.println("Massivdagi " + command + " - element: " + result);
        } catch (NoFoundNumberException e) {
            System.out.println("NoFoundNumberException tutildi" + e.getMessage());
        }

    }


    static class NoFoundNumberException extends Exception{
        public NoFoundNumberException(String massage) {
            super(massage);
        }
    }

    static int getNumber(int[] arr, int command) throws NoFoundNumberException{
        if (command < 0 || command > 10) {
            throw new NoFoundNumberException("Xato! Kiritilgan son 1 dan 10 gacha bo'lishi kerak. Siz kiritdingiz: " + command);
        }
        return arr[command - 1];
    }
}
