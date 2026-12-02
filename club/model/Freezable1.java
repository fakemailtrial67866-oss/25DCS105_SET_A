package club.model;

public interface Freezable1 {
    int MAX_FREEZE_DAYS = 30;

    void freeze(int days) throws FreezeLimitException1;

    int getFrozenDays();
}