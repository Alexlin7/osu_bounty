package cc.alexlin7.osubounty.domain;

import java.util.Optional;
import java.util.function.Function;

import cc.alexlin7.osubounty.infrastructure.EnumUtils;

public enum RestrictionsScope {
    GLOBAL, REGION, GROUP;

    private static final Function<String, RestrictionsScope> lookup =
            EnumUtils.createLookupFunc(RestrictionsScope.class, RestrictionsScope::name);

    public static Optional<RestrictionsScope> lookup(String name) {
        return Optional.ofNullable(lookup.apply(name));
    }
}
