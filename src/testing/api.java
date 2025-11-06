package testing;

public class api {


	public static void main(String[] args) {
        String str = "annab";

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (str.indexOf(ch) == str.lastIndexOf(ch)) {
                System.out.println("First non-repeating character: " + ch);
                return;
            }
        }
        System.out.println("No non-repeating character found");
    }
	}



