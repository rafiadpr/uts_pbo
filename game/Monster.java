package game;

import java.util.Random;

public class Monster extends Enemy {
    private final Random rand = new Random();

    public Monster(String name, int health, int attackPower, int threatLevel, AttackStrategy strategy) {
        super(name, health, attackPower, threatLevel, strategy);
    }

    @Override
    public void attack(Character target) {
        int damage = strategy.computeDamage(this, target);
        System.out.println(getName() + " menyerang " + target.getName() +
                " dengan strategi " + strategy.name() + ": " + damage + " dmg");
        target.takeDamage(damage);
    }

    private void performDamage(Character target, int damage) {
        targetDamage(target, damage);
    }

    private static void targetDamage(Character t, int dmg) {
        t.performTurn(t); 
    }
}
