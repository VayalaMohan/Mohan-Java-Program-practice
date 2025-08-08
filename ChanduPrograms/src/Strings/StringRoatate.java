package Strings;

public class StringRoatate {
    public static void main(String[] args) {
        String str="chandu";

        int d = 2;

        // Convert string to char array to modify characters
        char[] charArray = str.toCharArray();

        // Right rotation
        rightRotateString(charArray, d);
        System.out.println("Right Rotation: "
                + String.valueOf(charArray));

        // Right rotation
        leftRotateString(charArray, d);
        System.out.println("Right Rotation: "
                + String.valueOf(charArray));

    }

    private static void leftRotateString(char[] str, int d) {

        for (int i=0;i<d;i++) {
            char first =str[0];

            for(int j=0;j<str.length-1;j++) {
                str[j] =str[j+1];
            }
            str[str.length-1] = first;
        }
    }

    static void rightRotateString(char[] str, int d)
    {
        int n = str.length;

        // Perform right rotation
        for (int i = 0; i < d; i++) {
            char lastChar = str[str.length - 1];
            for (int j = str.length- 1; j > 0; j--) {
                str[j] = str[j - 1];
            }
            str[0] = lastChar;
        }
    }

}
