package com.parkingsystem.modules.basemodel;

import java.time.Instant;

public interface SoftDeletable {
    Instant getRemovedAt();
    void setRemovedAt(Instant removedAt);

    default void softDelete() {
        setRemovedAt(Instant.now());
    }

    default void restore() {
        setRemovedAt(null);
    }

    default boolean isDeleted() {
        return getRemovedAt() != null;
    }
}
