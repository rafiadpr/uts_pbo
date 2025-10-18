package game;

import java.util.*;

public class Player extends Character {
    private int level;
    private final List<Skill> skills = new ArrayList<>();
    private AttackStrategy strategy;

    public Player(String name, int health, int attackPower, int level, AttackStrategy strategy) {
        super(name, health, attackPower);
        if (level < 1) {
            System.out.println("[Warning] Level tidak valid. Diset ke 1.");
            this.level = 1;
        } else {
            this.level = level;
        }
        this.strategy = (strategy != null) ? strategy : new FixedStrategy();
    }

    public int getLevel() {
        return level;
    }

    public void addSkill(Skill skill) {
        if (skill == null) {
            System.out.println("[Warning] Skill null tidak ditambahkan.");
            return;
        }
        skills.add(skill);
        System.out.println(getName() + " mempelajari skill: " + skill.name());
    }

    @Override
    public void attack(Character target) {
        if (!isAlive()) {
            System.out.println(getName() + " sudah kalah dan tidak bisa menyerang.");
            return;
        }

        Random rand = new Random();
        boolean usedSkill = false;

        for (Skill s : skills) {
            if (s instanceof PiercingStrike && rand.nextInt(100) < 40) { // 40% peluang pakai
                s.apply(this, target);
                usedSkill = true;
                break;
            }
        }

        if (!usedSkill) {
            int damage = strategy.computeDamage(this, target);
            System.out.println(getName() + " menyerang " + target.getName() +
                    " dengan strategi " + strategy.name() + ": " + damage + " dmg");
            target.takeDamage(damage);
        }
    }
}
