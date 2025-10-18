package game;

public class PiercingStrike implements Skill {
    private final double multiplier;

    public PiercingStrike(double multiplier) {
        if (multiplier < 1.0) {
            System.out.println("[Warning] Multiplier terlalu kecil, diset ke 1.0");
            this.multiplier = 1.0;
        } else {
            this.multiplier = multiplier;
        }
    }

    @Override
    public String name() {
        return "PiercingStrike (x" + multiplier + ")";
    }

    @Override
    public void apply(Character self, Character target) {
        int baseDamage = self.getAttackPower();
        int damage = (int) (baseDamage * multiplier);

        System.out.println(self.getName() + " menggunakan " + name() +
                " ke " + target.getName() + " → damage " + damage);
        target.takeDamage(damage);
    }
}
