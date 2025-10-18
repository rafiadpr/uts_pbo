package game;

public class BossMonster extends Enemy {
    private int turnCounter = 0;

    public BossMonster(String name, int health, int attackPower, int threatLevel, AttackStrategy strategy) {
        super(name, health, attackPower, threatLevel, strategy);
    }

    @Override
    public void attack(Character target) {
        turnCounter++;

        double damage = getAttackPower();
        boolean rage = false;

        if (getHealth() < (getAttackPower() * 2) / 2 || turnCounter % 3 == 0) {
            damage *= 2.0;
            rage = true;
        }

        int dmgInt = (int) damage;
        if (rage)
            System.out.println(getName() + " menggunakan RAGE STRIKE!");
        else
            System.out.println(getName() + " menyerang dengan damage: " + dmgInt);

        targetDamage(target, dmgInt);
    }

    private static void targetDamage(Character t, int dmg) {
        int newHP = t.getHealth() - dmg;
        if (newHP < 0)
            newHP = 0;
        System.out.println(t.getName() + " kehilangan " + dmg + " HP → tersisa " + newHP);
    }
}
