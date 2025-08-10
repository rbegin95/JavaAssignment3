package enemies;

import java.util.Random;
import scouts.Scout;
import utility.Ink;

public class Enemy {
    protected String name;
    protected int health;
    protected int power;
    protected String specialMove;

    protected Random rand = new Random();

    public Enemy(String name, int minHealth, int bonusHealth, int minPower, int bonusPower, String specialMove) {
        this.name = name;
        this.health = rand.nextInt(bonusHealth) + minHealth;
        this.power = rand.nextInt(bonusPower) + minPower;
        this.specialMove = specialMove;
    }

    public void attack(Scout target) {
        int damage = rand.nextInt(6) + power;
        System.out.println(Ink.RED + name + " uses " + specialMove + " on " + target.getName() + " and deals " + damage + " damage!" + Ink.RESET);
        target.takeDamage(damage);
    }

    public void takeDamage(int damage) {
        health -= damage;
        System.out.println(Ink.YELLOW + name + " takes " + damage + " damage! Remaining HP: " + health + Ink.RESET);
    }

    public void heal(int amount) {
        health += amount;
        System.out.println(Ink.GREEN + name + " heals for " + amount + " HP!" + Ink.RESET);
    }

    public void boostPower(int amount) {
        System.out.println(Ink.PURPLE + name + "'s power increases by " + amount + "!" + Ink.RESET);
    }

    public boolean isAlive() {
        return health > 0;
    }

    public String getStatus() {
        return name + " [HP: " + health + "]";
    }

    public String getName() {
        return name;
    }
}
