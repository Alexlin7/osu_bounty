package cc.alexlin7.osubounty.domain;

import java.time.OffsetDateTime;
import java.util.Set;
import java.util.UUID;

public class Bounty {
    UUID id;

    UUID targetUserId;

    String targetUserName;

    UUID issuerId;

    BountyStatus status;

    String title;

    OffsetDateTime createdAt;

    Set<Mapper> mappers;

    Rules rules;

    Reward reward;

    Restrictions restrictions;

    OffsetDateTime deadline;

}
