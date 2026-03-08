
// Run this to get BCrypt hash for "admin123"
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class GeneratePassword {
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String plainPassword = "admin123";
        String hashedPassword = encoder.encode(plainPassword);

        System.out.println("Plain password: " + plainPassword);
        System.out.println("Hashed password: " + hashedPassword);
        System.out.println("\nSQL to insert admin:");
        System.out.println("INSERT INTO users (name, email, password, role, created_at) VALUES");
        System.out.println("('Admin User', 'admin@example.com', '" + hashedPassword + "', 'ADMIN', NOW());");
    }
}