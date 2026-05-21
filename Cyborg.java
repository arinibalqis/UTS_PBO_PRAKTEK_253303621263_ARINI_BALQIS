// Cyborg hanya extends Agent
public class Cyborg extends Agent {

    // Constructor
    public Cyborg(String name, int hp)
            throws DeadAgentException {

        // Memanggil constructor parent
        super(name, hp);
    }

    // Override ultimateSkill()
    @Override
    public void ultimateSkill() {

        System.out.println(
                name + " menembakkan Laser Plasma!");
    }
}