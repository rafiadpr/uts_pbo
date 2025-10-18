package game;

public class ValidationTest {
    public static void main(String[] args) {
        System.out.println("=== TEST VALIDASI INPUT ===\n");

        // Test nilai negatif pada Character (health & attackPower)
        System.out.println("[1] Membuat Player dengan health dan attackPower negatif...");
        Player p1 = new Player("TesterNegatif", -100, -50, 0, null);
        System.out.println("Nama: " + p1.getName() + ", HP: " + p1.getHealth() + ", AP: " + p1.getAttackPower() + ", Level: " + p1.getLevel());
        System.out.println();

        // Test threat level tidak valid
        System.out.println("[2] Membuat Monster dengan threat level = 10 (di atas 5)...");
        Monster m1 = new Monster("MonsterInvalid", 80, 10, 10, null);
        System.out.println("Nama: " + m1.getName() + ", Threat Level: " + m1.getThreatLevel());
        System.out.println();

        // Test skill null
        System.out.println("[3] Menambahkan skill null ke Player...");
        p1.addSkill(null);
        System.out.println();

        // Test AttackStrategy null
        System.out.println("[4] Membuat BossMonster dengan strategy null...");
        BossMonster boss = new BossMonster("NullBoss", 150, 25, 4, null);
        System.out.println("Nama: " + boss.getName() + ", Strategy: " + boss.getStrategy().name());
        System.out.println();

        // Test efek dengan nilai negatif / durasi nol
        System.out.println("[5] Menambahkan efek Shield dan Regen dengan nilai tidak valid...");
        p1.addEffect(new Shield(-5, 0));
        p1.addEffect(new Regen(-3, 0));
        System.out.println();

        // Jalankan 1 turn dummy
        System.out.println("[6] Simulasi 1 turn dummy...");
        boss.performTurn(p1);
        p1.performTurn(boss);

        System.out.println("\n=== SELESAI TEST ===");
    }
}
