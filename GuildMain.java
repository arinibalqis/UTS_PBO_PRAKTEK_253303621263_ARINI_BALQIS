public class GuildMain {

    public static void main(String[] args) {

        try {

            // Upcasting polymorphism ke array Agent
            Agent[] guildAgents = {

                    new Hacker("ZeroGhost", 150),

                    new Cyborg("Titan-X", 200)
            };

            System.out.println("=== ARENA BATTLE ===");

            // Loop polymorphism
            for (Agent agent : guildAgents) {

                System.out.println(
                        "\nAgent : " + agent.name);

                // Dynamic polymorphism
                agent.ultimateSkill();

                // Mengecek apakah object adalah Hacker
                if (agent instanceof Hackable) {

                    // Downcasting
                    Hackable hacker = (Hackable) agent;

                    hacker.bypassFirewall();
                }
            }

            System.out.println(
                    "\n=== SIMULASI DAMAGE ===");

            // Menyerang Hacker sampai HP minus
            guildAgents[0].setHp(-50);

        } catch (DeadAgentException e) {

            // Menangkap custom exception
            System.out.println(
                    "ERROR : " + e.getMessage());
        }
    }
}