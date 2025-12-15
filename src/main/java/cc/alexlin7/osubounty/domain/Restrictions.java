package cc.alexlin7.osubounty.domain;

import lombok.Builder;

import java.time.OffsetDateTime;
import java.util.UUID;

@Builder
public class Restrictions {
    RestrictionsScope scope;

    String registerCode;

    UUID guildId;

    Integer limitPerUser;
}
