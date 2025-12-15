package cc.alexlin7.osubounty.domain;

import java.util.Optional;
import java.util.function.Function;

import cc.alexlin7.osubounty.infrastructure.EnumUtils;

public enum PlayMod {
    NM, EZ, HT, HD, FL, HR, DT, NC, V2, AUTO, RX;

    private static final Function<String, PlayMod> lookup =
            EnumUtils.createLookupFunc(PlayMod.class, PlayMod::name);

    public static Optional<PlayMod> lookup(String name) {
        return Optional.ofNullable(lookup.apply(name));
    }
}
