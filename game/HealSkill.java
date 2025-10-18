package game;

public class HealSkill implements Skill {
    private final int amount;

    public HealSkill(int amount) {
        if (amount <= 0) {
            System.out.println("[Warning] Jumlah heal tidak valid. Diset ke 10.");
            this.amount = 10;
        } else {
            this.amount = amount;
        }
    }

    @Override
    public String name() {
        return "HealSkill (+" + amount + ")";
    }

    @Override
    public void apply(Character self, Character target) {
        int before = self.getHealth();
        int after = before + amount;

        if (after > 9999)
            after = 9999;

        self.healTo(after);

        System.out.println(self.getName() + " menggunakan " + name() +
                " memulihkan HP dari " + before + " → " + after);
    }
}
