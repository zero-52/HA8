package h1;

public class H1_main {
    public static void main (String [] args){
        Bruch b1 = new Bruch(4,6);
        b1.shorten();
        System.out.println(b1.zaehler + "/" + b1.nenner);

        Bruch b2 = new Bruch (14,28);
        Bruch b3 = new Bruch(12,24);

        System.out.println(b2.hasSameValueAs(b3));




    }
}
