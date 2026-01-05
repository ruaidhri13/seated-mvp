package com.seated.mvp.domain;

public enum TableState {
    READY, // Green: CLean, waiting for guests
    SEATED, // Blue: Guests sat down
    ORDER_PENDING, // Yellow-Red: Waiting for waiter to take order
    IN_PROGRESS, // PURPLE: Kitchen is cooking
    SERVE, // Orange: Food ready, waiting for runner
    CLEANUP; // Grey: Guests left, needs wiping

    // This method enforces the linear flow of the restaurant
    public boolean canTransitionTo(TableState nextState) {
        return switch (this) {
            case READY -> nextState == SEATED;
            case SEATED -> nextState == ORDER_PENDING;
            case ORDER_PENDING -> nextState == IN_PROGRESS;
            case IN_PROGRESS -> nextState == SERVE;
            case SERVE -> nextState == CLEANUP;
            case CLEANUP -> nextState == READY;
            default -> false;
        };
    }
}