package cc.alexlin7.osubounty.domain;

public enum Condition {
    // 1. 擊敗個人目標
    SCORE_HIGHER_THAN_TARGET,       // Score > 被懸賞人歷史成績 (或特定分數)
    ACCURACY_HIGHER_THAN_TARGET,    // Accuracy > 被懸賞人歷史成績 (或特定準確度)

    // 2. 絕對排名目標 (主要用於多人房或全服排名)
    ACHIEVE_RANK_ONE,               // 達成該地圖的全服 #1 排名 (極高難度)

    // 3. 遊戲內動作目標
    FULL_COMBO,                     // 達成 Full Combo (FC)
    NO_MISS,                        // 達成 No Miss (雖然和 FC 接近，但部分模式有差異)

    // 4. 對戰目標 (用於多人房)
    WIN_VS_TARGET_USER              // 在同一房內擊敗特定的被懸賞人 (僅限多人房/比賽)


}
