import scouts.*;
import enemies.*;
import game.Battle;
import arena.*;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Scout[] scouts = {
            new SailorMoon(),
            new SailorMercury(),
            new SailorMars(),
            new SailorJupiter(),
            new SailorVenus()
        };

        Enemy[] enemies = {
            new Beryl(),
            new DoomBloom(),
            new FishEye(),
            new HawkEye(),
            new TigersEye(),
            new Pharaoh90(),
            new SailorGalaxia()
        };

        Arena[] arenas = {
            new CrystalCastle(),
            new DarkMoonCircus(),
            new MugenSchool()
        };

        System.out.println("Welcome to the Sailor Moon Battle Arena!");
        System.out.println("Choose your Scout:");

        for (int i = 0; i < scouts.length; i++) {
            System.out.println((i + 1) + ". " + scouts[i].getName());
        }

        int scoutChoice = scanner.nextInt();
        scanner.nextLine();
        Scout player = scouts[scoutChoice - 1];

        System.out.println("\n Choose your enemy:");
        for (int i = 0; i < enemies.length; i++) {
            System.out.println((i + 1) + ". " + enemies[i].getName());
        }

        int enemyChoice = scanner.nextInt();
        scanner.nextLine();
        Enemy boss = enemies[enemyChoice - 1];

        System.out.println("\nChoose your battle arena:");
        for (int i = 0; i < arenas.length; i++) {
            System.out.println((i + 1) + ". " + arenas[i].getName());
        }

        int arenaChoice = scanner.nextInt();
        scanner.nextLine();
        Arena selectedArena = arenas[arenaChoice - 1];

        System.out.println("\n Arena selected: " + selectedArena.getName());
        selectedArena.applyEffect(player, boss);

        Battle battle = new Battle();
        battle.startBattle(player, boss);
    }
}
