package cc.alexlin7.osubounty.domain;

import java.util.Optional;
import java.util.function.Function;

import cc.alexlin7.osubounty.infrastructure.EnumUtils;

public enum ProofMethod {
    API_AUTO, SCREENSHOT, REPLAY_FILE, MATCH_LINK;
    private static final Function<String, ProofMethod> lookup =
            EnumUtils.createLookupFunc(ProofMethod.class, ProofMethod::name);

    public static Optional<ProofMethod> lookup(String name) {
        return Optional.ofNullable(lookup.apply(name));
    }
}
