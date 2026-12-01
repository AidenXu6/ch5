public class Fermat {
    public static void main(String[] args) {
        int a = 1;
        int b = 3;
        int c = 3;
        int n = 3;

        if (Math.pow(a, n) + Math.pow(b, n) == Math.pow(c, n) && n > 2) {
            System.out.print("Holy smokes, Fermat was wrong!");
        } else {
            System.out.print("No that doesnt work");
        }
    }
}

