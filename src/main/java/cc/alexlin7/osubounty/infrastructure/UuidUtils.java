package cc.alexlin7.osubounty.infrastructure;

import java.nio.ByteBuffer;
import java.security.SecureRandom;
import java.util.UUID;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class UuidUtils {

    public static final String UUID_REGEX = "^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F" +
            "]{12}$";
    private static final SecureRandom random = new SecureRandom();

    public static boolean isValidUuid(String uuid) {
        if (uuid == null || uuid.length() != 36) {
            return false;
        }

        // 檢查連字符位置
        if (uuid.charAt(8) != '-' || uuid.charAt(13) != '-' ||
                uuid.charAt(18) != '-' || uuid.charAt(23) != '-') {
            return false;
        }

        // 檢查每個字符是否為十六進位或連字符
        for (int i = 0; i < uuid.length(); i++) {
            char c = uuid.charAt(i);
            if (i == 8 || i == 13 || i == 18 || i == 23) {
                continue; // 跳過連字符
            }
            if (!isHexDigit(c)) {
                return false;
            }
        }
        return true;
    }

    private static boolean isHexDigit(char c) {
        return (c >= '0' && c <= '9') ||
                (c >= 'a' && c <= 'f') ||
                (c >= 'A' && c <= 'F');
    }

    public static UUID randomV7() {
        byte[] value = randomBytes();
        ByteBuffer buf = ByteBuffer.wrap(value);
        long high = buf.getLong();
        long low = buf.getLong();
        return new UUID(high, low);
    }

    public static byte[] randomBytes() {
        byte[] value = new byte[16];
        random.nextBytes(value);

        ByteBuffer timestamp = ByteBuffer.allocate(Long.BYTES);
        timestamp.putLong(System.currentTimeMillis());

        System.arraycopy(timestamp.array(), 2, value, 0, 6);

        value[6] = (byte) ((value[6] & 0x0F) | 0x70);
        value[8] = (byte) ((value[8] & 0x3F) | 0x80);

        return value;
    }
}

