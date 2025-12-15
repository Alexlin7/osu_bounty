package cc.alexlin7.osubounty.infrastructure;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class DateTimeUtils {
    public static final ZoneId TAIPEI_ZONE = ZoneId.of("Asia/Taipei");

    public static final DateTimeFormatter short_formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd (E) HH:mm",
            Locale.TAIWAN).withZone(TAIPEI_ZONE);

    public static final DateTimeFormatter full_formatter = DateTimeFormatter.ofPattern("MM/dd (E) HH:mm",
            Locale.TAIWAN).withZone(TAIPEI_ZONE);

    public static LocalDateTime toTaipeiTime(OffsetDateTime offsetDateTime) {
        return offsetDateTime.atZoneSameInstant(TAIPEI_ZONE).toLocalDateTime();
    }
}
