// Custom Exception untuk menangani agen yang HP-nya habis
public class DeadAgentException extends Exception {

    // Constructor menerima pesan error
    public DeadAgentException(String message) {

        // Mengirim pesan ke parent class Exception
        super(message);
    }
}