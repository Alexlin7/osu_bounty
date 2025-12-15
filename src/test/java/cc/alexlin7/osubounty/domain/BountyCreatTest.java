package cc.alexlin7.osubounty.domain;

import java.time.OffsetDateTime;
import java.util.Set;
import java.util.UUID;

import org.junit.jupiter.api.Test;

class BountyCreatTest {

    @Test
    void createOneTargetMapBountyTest() {
        final UUID targetUserId = UUID.randomUUID();
        final String mapLink = "https://osu.ppy.sh/beatmapsets/2278181#fruits/4858344";
        final String difficulty = "Katsuragi's Espressivo";

        final Condition winCondition = Condition.FULL_COMBO;
        final Set<PlayMod> forbiddenMods = Set.of(PlayMod.EZ,
                PlayMod.HT, PlayMod.RX);
        final ProofMethod proofMethod = ProofMethod.API_AUTO;
        final Rules rules =
                Rules.builder().winCondition(winCondition).forbiddenMods(forbiddenMods).proofMethod(proofMethod).build();

        final RestrictionsScope restrictionsScope = RestrictionsScope.REGION;
        final String registerCode = "TW";
        final int limitPerUser = 1;
        final Restrictions restrictions =
                Restrictions.builder().scope(restrictionsScope).registerCode(registerCode).limitPerUser(limitPerUser).build();

        final RewardType rewardType = RewardType.OSU_SUPPORTER;
        final Integer rewardAmount = 1;
        final RewardUnit rewardUnit = RewardUnit.MONTH;
        final String note = "數量有限 賣完為止";
        final Reward reward = Reward.builder().type(rewardType).amount(rewardAmount).unit(rewardUnit).note(note).build();

        final OffsetDateTime deadline = OffsetDateTime.now().plusDays(1);
    }
}
