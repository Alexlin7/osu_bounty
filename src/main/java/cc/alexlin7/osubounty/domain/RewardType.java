package cc.alexlin7.osubounty.domain;

import java.util.function.Function;

import cc.alexlin7.osubounty.infrastructure.EnumUtils;

public enum RewardType {
    OSU_SUPPORTER;

    private static final Function<String, RewardType> lookup =
            EnumUtils.createLookupFunc(RewardType.class, RewardType::name);

    public static RewardType lookup(String name) {
        return lookup.apply(name);
    }

}
