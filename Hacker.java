// Hacker mewarisi Agent dan implements Hackable
public class Hacker extends Agent implements Hackable {

    // Constructor
    public Hacker(String name, int hp)
            throws DeadAgentException {

        // Memanggil constructor parent
        super(name, hp);
    }

    // Override method abstract
    @Override
    public void ultimateSkill() {

        System.out.println(
                name + " menyebarkan Virus EMP!");
    }

    // Override method interface
    @Override
    public void bypassFirewall() {

        System.out.println(
                "Firewall jebol dalam 3 detik.");
    }
}