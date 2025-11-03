public class Name {
    public static void main(String[] args) {
        String text = "abcdefghijklmnopqrstuvwxyz";
        char[] c = new char[26];

        for (int i = 0; i < c.length; i++) {
            c[i] = text.charAt(i);
        }

        System.out.print(Character.toUpperCase(c[0]));
        System.out.print(c[19]); 
        System.out.print(c[8]); 
        System.out.print(c[15]);
        
System.out.print(" ");

        System.out.print(Character.toUpperCase(c[3]));
        System.out.print(c[4]);
        System.out.print(c[4]);
        System.out.print(c[13]);
        System.out.print(c[8]);
        System.out.print(c[22]);
        System.out.print(c[4]);
        System.out.print(c[19]);
        
        System.out.println();
    }
}