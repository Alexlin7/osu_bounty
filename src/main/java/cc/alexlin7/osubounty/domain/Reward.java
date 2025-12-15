package cc.alexlin7.osubounty.domain;

import lombok.Builder;
import lombok.ToString;

@Builder
@ToString
public class Reward {
    RewardType type;

    Integer amount;

    RewardUnit unit;

    String note;

}
