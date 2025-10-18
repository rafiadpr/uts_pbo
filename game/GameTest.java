package game;

import java.util.*;

public class GameTest {
    public static void main(String[] args) {
        Player hero = new Player("RafiAdrian", 120, 25, 5, new LevelScaledStrategy(2));
        hero.addSkill(new HealSkill(15));
        hero.addSkill(new PiercingStrike(1.2));

        hero.addEffect(new Shield(10, 3));
        hero.addEffect(new Regen(8, 4));

        BossMonster boss = new BossMonster("King Goblin", 150, 28, 5, new FixedStrategy());
        Monster goblin = new Monster("Goblin", 80, 12, 2, new FixedStrategy());

        List<Character> teamA = new ArrayList<>();
        teamA.add(hero);

        List<Character> teamB = new ArrayList<>();
        teamB.add(boss);
        teamB.add(goblin);

        Battle battle = new Battle(teamA, teamB);
        battle.run();
    }
}
