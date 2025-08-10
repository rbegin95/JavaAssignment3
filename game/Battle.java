package game;

import scouts.Scout;
import enemies.Enemy;

import java.util.Scanner;

public class Battle {
    public void startBattle(Scout scout, Enemy enemy) {
        Scanner scanner = new Scanner(System.in);
        int turn = 1;

        System.out.println("\n=== Battle: " + scout.getName() + " vs " + enemy.getName() + " ===");

        while (scout.isAlive() && enemy.isAlive()) {
            System.out.println("\nTurn " + turn);
            System.out.println(scout.getStatus() + " vs " + enemy.getStatus());
            System.out.println("1. Attack\n2. Pass");
            String input = scanner.nextLine();

            if (input.equals("1")) {
                scout.attack(enemy);
            } else {
                System.out.println(scout.getName() + " passes the turn.");
            }

            if (enemy.isAlive()) {
                enemy.attack(scout);
            }

            turn++;
        }

        if (scout.isAlive()) {
            System.out.println("\n  " + scout.getName() + " wins!");
        } else {
            System.out.println("\n  " + enemy.getName() + " wins!");
        }
    }
}
