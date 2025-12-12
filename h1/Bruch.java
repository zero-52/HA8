package h1;

public class Bruch {
    public int zaehler;
    public int nenner;

    public Bruch (int zaehler, int nenner){
        this.zaehler = zaehler;
        this.nenner = nenner;
    }

    private int ggT (int x, int y){
        int r;
        while (y != 0){
            r = x % y;
            x = y;
            y = r;
        }

        return x;

    }

    public void shorten(){
        if (nenner == 0){
            System.out.println("Wrong");
            return;
        }
        int ggTWert = ggT(zaehler, nenner);
        this.zaehler /= ggTWert;
        this.nenner /= ggTWert;
    }

    public boolean hasSameValueAs (Bruch b){
        if (this.nenner == 0 || b.nenner == 0){
            return false;
        }
        return (long) this.zaehler * b.nenner == (long) b.zaehler * nenner;

    }
}
