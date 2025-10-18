package game;

public class LevelScaledStrategy implements AttackStrategy {
    private final int bonusPerLevel;

    public LevelScaledStrategy(int bonusPerLevel) {
        if (bonusPerLevel < 0) {
            System.out.println("[Warning] bonusPerLevel tidak boleh negatif. Diset ke 0.");
            this.bonusPerLevel = 0;
        } else {
            this.bonusPerLevel = bonusPerLevel;
        }
    }

    @Override
    public int computeDamage(Character self, Character target) {
        int base = self.getAttackPower();
        int level = (self instanceof Player) ? ((Player) self).getLevel() : 1;
        return base + (bonusPerLevel * level);
    }

    @Override
    public String name() {
        return "LevelScaledStrategy(+" + bonusPerLevel + "/level)";
    }
}
