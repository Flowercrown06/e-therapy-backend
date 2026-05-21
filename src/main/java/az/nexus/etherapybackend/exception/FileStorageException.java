package az.nexus.etherapybackend.exception;

public class FileStorageException extends RuntimeException {

    // Sadəcə mesaj qəbul edən konstruktor
    public FileStorageException(String message) {
        super(message);
    }

    // Həm mesaj, həm də xətanın əsl kökünü (Throwable cause) qəbul edən konstruktor (Best Practice)
    public FileStorageException(String message, Throwable cause) {
        super(message, cause);
    }
}