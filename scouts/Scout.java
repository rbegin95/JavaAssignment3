package scouts;

import attack.Attack;
import enemies.Enemy;
import utility.Ink;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Scout {
    protected String name;
    protected int health;
    protected List<Attack> attacks = new ArrayList<>();
    private final Random rand = new Random();

    public Scout(String name, int minHealth, int bonusHealth, Attack... attacks) {
        this.name = name;
        this.health = rand.nextInt(bonusHealth) + minHealth;
        for (Attack a : attacks) this.attacks.add(a);
    }

    public void attack(Enemy enemy) {
        Attack chosen = chooseAttack(enemy.getName());
        int damage = chosen.calculateDamage();
        System.out.println(Ink.CYAN + name + " uses " + chosen.getName()
                + " and deals " + damage + " damage!" + Ink.RESET);
        enemy.takeDamage(damage);
    }

    private Attack chooseAttack(String enemyName) {
        // Prefer a move that is marked effective vs this enemy
        for (Attack a : attacks) {
            if (a.isEffectiveAgainst(enemyName)) return a;
        }
        // otherwise pick a random move
        return attacks.get(rand.nextInt(attacks.size()));
    }

    public void takeDamage(int damage) {
        health -= damage;
        System.out.println(Ink.YELLOW + name + " takes " + damage
                + " damage! Remaining HP: " + health + Ink.RESET);
    }

    public void heal(int amount) {
        health += amount;
        System.out.println(Ink.GREEN + name + " heals for " + amount + " HP!" + Ink.RESET);
    }

    // keep for arena “power boost” messages; you don’t need a power stat anymore
    public void boostPower(int amount) {
        System.out.println(Ink.PURPLE + name + " feels empowered!" + Ink.RESET);
    }

    public boolean isAlive() { return health > 0; }
    public String getStatus() { return name + " [HP: " + health + "]"; }
    public String getName() { return name; }
}
