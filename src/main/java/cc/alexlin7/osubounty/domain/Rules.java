package cc.alexlin7.osubounty.domain;

import java.util.Set;

import lombok.Builder;

@Builder
public class Rules {

    Condition winCondition;

    String targetValue;

    Set<PlayMod> requiredMods;

    Set<PlayMod> forbiddenMods;

    ProofMethod proofMethod;
}
