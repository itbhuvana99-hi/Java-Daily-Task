import java.util.Scanner;

public class Count {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();
        int count = 0;

        for(int i = 0; i < s.length(); i++) {
            count = 0;
            for(int j = 0; j < s.length(); j++) {
                if(s.charAt(i) == s.charAt(j)) {
                    count++;
                }
            }

            if(count > 0) {
                System.out.println(s.charAt(i) + " = " + count);
            }
        }
    }
}