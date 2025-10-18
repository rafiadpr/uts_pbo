package game;

import java.util.*;

public class Battle {
    private final List<Character> teamA; // pemain
    private final List<Character> teamB; // musuh

    public Battle(List<Character> teamA, List<Character> teamB) {
        this.teamA = teamA;
        this.teamB = teamB;
    }

    // cek apakah masih ada karakter hidup di tim
    private boolean teamAlive(List<Character> team) {
        for (Character c : team) {
            if (c.isAlive()) return true;
        }
        return false;
    }

    // player memilih target musuh yang threat tertinggi, lalu hp terendah
    private Character pickTargetForPlayer() {
        Character target = null;
        int highestThreat = -1;
        int lowestHP = Integer.MAX_VALUE;

        for (Character c : teamB) {
            if (c.isAlive() && c instanceof Enemy) {
                Enemy e = (Enemy) c;
                if (e.getThreatLevel() > highestThreat) {
                    highestThreat = e.getThreatLevel();
                    lowestHP = e.getHealth();
                    target = e;
                } else if (e.getThreatLevel() == highestThreat && e.getHealth() < lowestHP) {
                    lowestHP = e.getHealth();
                    target = e;
                }
            }
        }
        return target;
    }

    // musuh memilih player dengan hp tertinggi
    private Character pickTargetForEnemy() {
        Character target = null;
        int highestHP = -1;

        for (Character c : teamA) {
            if (c.isAlive() && c.getHealth() > highestHP) {
                highestHP = c.getHealth();
                target = c;
            }
        }
        return target;
    }

    public void run() {
        System.out.println("\n=== BATTLE START ===\n");

        int turn = 1;
        while (teamAlive(teamA) && teamAlive(teamB)) {
            System.out.println("=== TURN " + turn + " ===");

            // giliran tim a
            for (Character p : teamA) {
                if (p.isAlive()) {
                    Character target = pickTargetForPlayer();
                    if (target != null && target.isAlive()) {
                        p.performTurn(target);
                    }
                }
            }

            // jika semua musuh sudah kalah
            if (!teamAlive(teamB)) break;

            // giliran tim b
            for (Character e : teamB) {
                if (e.isAlive()) {
                    Character target = pickTargetForEnemy();
                    if (target != null && target.isAlive()) {
                        e.performTurn(target);
                    }
                }
            }

            // jika semua player sudah kalah
            if (!teamAlive(teamA)) break;

            turn++;
            System.out.println();
        }

        // menentukan hasil akhir
        System.out.println("\n=== RESULT ===");
        if (teamAlive(teamA)) {
            System.out.println("Team A menang!");
        } else {
            System.out.println("Team B menang!");
        }

        System.out.println("\nSisa HP:");
        for (Character c : teamA) {
            System.out.println(" - " + c.getName() + ": " + c.getHealth());
        }
        for (Character c : teamB) {
            System.out.println(" - " + c.getName() + ": " + c.getHealth());
        }
    }
}
