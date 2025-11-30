public class MethodNLoops {
    public static void BreakOnVowel(char c) {

        for (char i = c; i <= 'z'; i++) {
            if (i == 'a' || i == 'e' || i == 'i' || i == 'o' || i == 'u')
                break;//instead of break if we use continue it will skip next number and check again iteration
            System.out.println(i);

        }
    }

    public static void main(String[] args) {

        BreakOnVowel('v');
    }
}
