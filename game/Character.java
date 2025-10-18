package game;

import java.util.ArrayList;
import java.util.List;

public abstract class Character {
    private final String name;
    private int health;
    private final int attackPower;
    private final List<StatusEffect> effects = new ArrayList<>();

    protected Character(String name, int health, int attackPower) {
        if (health < 0) {
            System.out.println("[Warning] Health tidak boleh negatif. Diset ke 0.");
            health = 0;
        }
        if (attackPower < 0) {
            System.out.println("[Warning] Attack Power tidak boleh negatif. Diset ke 0.");
            attackPower = 0;
        }
        this.name = name;
        this.health = health;
        this.attackPower = attackPower;
    }

    public final String getName() {
        return name;
    }

    public final int getHealth() {
        return health;
    }

    public final int getAttackPower() {
        return attackPower;
    }

    protected final void setHealth(int value) {
        if (value < 0)
            value = 0;
        this.health = value;
    }

    public final boolean isAlive() {
        return health > 0;
    }

    public abstract void attack(Character target);

    public final void addEffect(StatusEffect effect) {
        if (effect == null)
            return;
        effects.add(effect);
        System.out.println(getName() + " mendapatkan efek: " + effect.name());
    }

    protected int onIncomingDamage(int baseDamage) {
        int reduced = baseDamage;
        for (StatusEffect e : effects) {
            if (e instanceof Shield) {
                Shield s = (Shield) e;
                reduced = Math.max(0, reduced - s.getFlatReduce());
            }
        }
        return reduced;
    }

    public void takeDamage(int dmg) {
        int finalDmg = onIncomingDamage(dmg);
        setHealth(getHealth() - finalDmg);
        System.out.println(getName() + " menerima " + finalDmg + " damage. (HP: " + getHealth() + ")");
    }

    public void healTo(int newHealth) {
        setHealth(newHealth);
    }

    public final void performTurn(Character target) {
        if (!isAlive()) {
            System.out.println(getName() + " sudah kalah dan tidak bisa menyerang.");
            return;
        }

        for (StatusEffect e : new ArrayList<>(effects))
            e.onTurnStart(this);

        attack(target);

        for (StatusEffect e : new ArrayList<>(effects))
            e.onTurnEnd(this);

        effects.removeIf(StatusEffect::isExpired);
    }
}
