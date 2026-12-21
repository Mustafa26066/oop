package futsal;

// n - arena name, cap - capacity, pr - rent price, free - is free
public class Field {
    private String n;
    private int cap;
    private double pr;
    private boolean free;

    public Field() {
        this.n = "Irtysh Arena";
        this.cap = 1000;
        this.pr = 15000.0;
        this.free = true;
    }

    public Field(String n, int cap, double pr, boolean free) {
        this.n = n;
        this.cap = cap;
        setPr(pr);
        this.free = free;
    }

    public void book() {
        if (this.free) {
            this.free = false;
            System.out.println(this.n + " booked");
        } else {
            System.out.println(this.n + " busy");
        }
    }

    public boolean isBig() {
        return this.cap >= 2000;
    }

    public String getN() {
        return this.n;
    }

    public void setN(String n) {
        this.n = n;
    }

    public int getCap() {
        return this.cap;
    }

    public void setCap(int cap) {
        if (cap > 0) {
            this.cap = cap;
        }
    }

    public double getPr() {
        return this.pr;
    }

    public void setPr(double pr) {
        if (pr >= 0) {
            this.pr = pr;
        } else {
            this.pr = 0.0;
        }
    }

    public boolean isFree() {
        return this.free;
    }

    public void setFree(boolean free) {
        this.free = free;
    }
}