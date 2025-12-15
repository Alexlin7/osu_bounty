package cc.alexlin7.osubounty.domain;

import java.util.Optional;
import java.util.function.Function;

import cc.alexlin7.osubounty.infrastructure.EnumUtils;


public enum BountyStatus {
    OPEN,
    PENDING_CLAIM,
    PENDING_APPROVAL,
    PAID_CONFIRMATION,
    CLOSED_PAID,
    CANCELLED;

    private static final Function<String, BountyStatus> lookupFunc
            = EnumUtils.createLookupFunc(BountyStatus.class, BountyStatus::name);

    public static Optional<BountyStatus> lookup(String name) {
        return Optional.ofNullable(lookupFunc.apply(name));
    }
}
