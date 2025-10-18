package game;

public class Monster extends Enemy {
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
}
