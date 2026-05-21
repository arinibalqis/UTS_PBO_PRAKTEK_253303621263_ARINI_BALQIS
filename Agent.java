// Abstract Class sebagai parent seluruh agen
public abstract class Agent {

    // Protected agar bisa diwarisi subclass
    protected String name;

    // Private = Encapsulation
    private int hp;

    // Constructor
    public Agent(String name, int hp) throws DeadAgentException {

        this.name = name;

        // Memakai setter agar validasi berjalan
        setHp(hp);
    }

    // Getter HP
    public int getHp() {

        return hp;
    }

    // Setter HP dengan validasi
    public void setHp(int hp) throws DeadAgentException {

        // Jika HP <= 0 lempar custom exception
        if (hp <= 0) {

            throw new DeadAgentException(
                    name + " telah tumbang! HP = " + hp);
        }

        this.hp = hp;
    }

    // Method abstract wajib dioverride
    public abstract void ultimateSkill();
}