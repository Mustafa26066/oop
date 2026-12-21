package futsal;

// n - name, num - jersey number, g - goals, r - rating, inj - injured, cnt - total players
public class Player {
    private String n;
    private int num;
    private int g;
    private double r;
    private boolean inj;

    private static int cnt = 0;

    public Player() {
        this.n = "none";
        this.num = 0;
        this.g = 0;
        this.r = 6.0;
        this.inj = false;
        cnt++;
    }

    public Player(String n, int num, int g, double r, boolean inj) {
        this.n = n;
        setNum(num);
        this.g = g;
        setR(r);
        this.inj = inj;
        cnt++;
    }

    public void score() {
        if (!this.inj) {
            this.g++;
            System.out.println(this.n + " scored, goals: " + this.g);
        } else {
            System.out.println(this.n + " is injured");
        }
    }

    public boolean isTop() {
        return this.g >= 10 && this.r >= 7.5;
    }

    public static int getCnt() {
        return Player.cnt;
    }

    public String getN() {
        return this.n;
    }

    public void setN(String n) {
        this.n = n;
    }

    public int getNum() {
        return this.num;
    }

    public void setNum(int num) {
        if (num > 0 && num <= 99) {
            this.num = num;
        } else {
            this.num = 1;
        }
    }

    public int getG() {
        return this.g;
    }

    public void setG(int g) {
        if (g >= 0) {
            this.g = g;
        }
    }

    public double getR() {
        return this.r;
    }

    public void setR(double r) {
        if (r >= 0.0 && r <= 10.0) {
            this.r = r;
        } else {
            this.r = 6.0;
        }
    }

    public boolean isInj() {
        return this.inj;
    }

    public void setInj(boolean inj) {
        this.inj = inj;
    }
}