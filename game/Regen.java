package game;

public class Regen implements StatusEffect {
    private final int perTurn;
    private int remainingTurns;

    public Regen(int perTurn, int duration) {
        this.perTurn = Math.max(perTurn, 1);
        this.remainingTurns = Math.max(duration, 1);
    }

    @Override
    public void onTurnStart(Character self) {
    }

    @Override
    public void onTurnEnd(Character self) {
        int before = self.getHealth();
        self.healTo(before + perTurn);
        remainingTurns--;
        System.out.println(self.getName() + " terkena efek Regen: +" + perTurn +
                " HP (" + remainingTurns + " turn tersisa)");
    }

    @Override
    public boolean isExpired() {
        return remainingTurns <= 0;
    }

    @Override
    public String name() {
        return "Regen(+" + perTurn + "/turn, " + remainingTurns + " turns)";
    }
}
