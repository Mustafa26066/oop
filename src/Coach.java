package futsal;

// n - name, exp - experience years, w - wins, s - salary
public class Coach {
    private String n;
    private int exp;
    private int w;
    private double s;

    public Coach() {
        this.n = "coach";
        this.exp = 1;
        this.w = 0;
        this.s = 300000.0;
    }

    public Coach(String n, int exp, int w, double s) {
        this.n = n;
        setExp(exp);
        this.w = w;
        setS(s);
    }

    public void addWin() {
        this.w++;
        System.out.println(this.n + " wins: " + this.w);
    }

    public boolean isPro() {
        return this.exp >= 5 && this.w >= 20;
    }

    public String getN() {
        return this.n;
    }

    public void setN(String n) {
        this.n = n;
    }

    public int getExp() {
        return this.exp;
    }

    public void setExp(int exp) {
        if (exp >= 0) {
            this.exp = exp;
        } else {
            this.exp = 0;
        }
    }

    public int getW() {
        return this.w;
    }

    public void setW(int w) {
        if (w >= 0) {
            this.w = w;
        }
    }

    public double getS() {
        return this.s;
    }

    public void setS(double s) {
        if (s >= 0) {
            this.s = s;
        } else {
            this.s = 0.0;
        }
    }
}