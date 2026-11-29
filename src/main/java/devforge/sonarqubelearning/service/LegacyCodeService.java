
package devforge.sonarqubelearning.service;

import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

@Service
public class LegacyCodeService {

    // Проблема 1: сравнение строк через оператор ==.
    public boolean isAdmin(String role) {
        return role == "ADMIN";
    }

    // Проблема 2: гарантированное разыменование null.
    public String normalizeName() {
        String name = null;

        return name.trim();
    }

    // Проблема 3: неиспользуемая локальная переменная.
    // Проблема 4: прямой вывод в System.out.
    public String processUser(String username) {

        String debugMessage = "Processing user";

        System.out.println(
                "Processing user: " + username
        );

        return username.trim().toLowerCase();
    }

    // Проблема 5: использование слабого алгоритма хеширования.
    public String calculateLegacyHash(String value) throws NoSuchAlgorithmException {

        MessageDigest digest = MessageDigest.getInstance("MD5");

        byte[] hash = digest.digest(
                value.getBytes(StandardCharsets.UTF_8)
        );

        return HexFormat.of().formatHex(hash);
    }
}
