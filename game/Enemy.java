package game;

public abstract class Enemy extends Character {
    private int threatLevel; // 1–5
    protected AttackStrategy strategy;

    protected Enemy(String name, int health, int attackPower, int threatLevel, AttackStrategy strategy) {
        super(name, health, attackPower);

        if (threatLevel < 1 || threatLevel > 5) {
            System.out.println("[Warning] Threat level harus 1–5. Diset ke 1.");
            this.threatLevel = 1;
        } else {
            this.threatLevel = threatLevel;
        }

        if (strategy == null) {
            System.out.println("[Warning] Strategy null, gunakan FixedStrategy.");
            this.strategy = new FixedStrategy();
        } else {
            this.strategy = strategy;
        }
    }

    public int getThreatLevel() {
        return threatLevel;
    }

    public void setStrategy(AttackStrategy s) {
        if (s == null) {
            System.out.println("[Warning] Strategy null, diabaikan.");
            return;
        }
        this.strategy = s;
    }

    public AttackStrategy getStrategy() {
        return strategy;
    }

    public void displayInfo() {
        System.out.println(getName() + " [HP=" + getHealth() +
                ", AP=" + getAttackPower() +
                ", Threat=" + threatLevel + "]");
    }
}
