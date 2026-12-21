package futsal;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Player p1 = new Player("Birzhan Orazov", 10, 14, 8.4, false);
        Player p2 = new Player();
        Coach c1 = new Coach("Nurzhan Abdrasilov", 7, 25, 500000.0);
        Field f1 = new Field("Irtysh Arena", 2500, 20000.0, true);

        System.out.print("player name: ");
        p2.setN(sc.nextLine());
        System.out.print("number: ");
        p2.setNum(sc.nextInt());
        System.out.print("goals: ");
        p2.setG(sc.nextInt());
        System.out.print("rating: ");
        p2.setR(sc.nextDouble());

        System.out.println("before: " + c1.getN() + " " + c1.getS());
        c1.setN("Serikzhan Taku");
        c1.setS(550000.0);
        System.out.println("after: " + c1.getN() + " " + c1.getS());

        p1.score();
        System.out.println("top player: " + p1.isTop());

        c1.addWin();
        System.out.println("pro coach: " + c1.isPro());

        f1.book();
        System.out.println("big arena: " + f1.isBig());

        Player p3 = new Player("Dauren Tursagulov", 9, 11, 8.1, false);
        Player[] team = {p1, p2, p3};

        for (int i = 0; i < team.length; i++) {
            System.out.println(team[i].getN() + " #" + team[i].getNum() + " goals: " + team[i].getG() + " rating: " + team[i].getR());
        }

        System.out.println("total players in Irtysh: " + Player.getCnt());

        sc.close();
    }
}