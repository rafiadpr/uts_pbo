package game;

public class Shield implements StatusEffect {
    private final int flatReduce;
    private int remainingTurns;

    public Shield(int flatReduce, int duration) {
        this.flatReduce = Math.max(flatReduce, 0);
        this.remainingTurns = Math.max(duration, 1);
    }

    public int getFlatReduce() {
        return flatReduce;
    }

    @Override
    public void onTurnStart(Character self) {
    }

    @Override
    public void onTurnEnd(Character self) {
        remainingTurns--;
        System.out.println(self.getName() + " masih dilindungi Shield (" +
                remainingTurns + " turn tersisa)");
    }

    @Override
    public boolean isExpired() {
        return remainingTurns <= 0;
    }

    @Override
    public String name() {
        return "Shield(-" + flatReduce + " dmg, " + remainingTurns + " turns)";
    }
}
