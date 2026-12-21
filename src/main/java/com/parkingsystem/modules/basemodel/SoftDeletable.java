package com.parkingsystem.modules.basemodel;

import java.time.Instant;

public interface SoftDeletable {
    Instant getRemovedAt();
    void setRemovedAt(Instant removedAt);

    Long getRemovedBy();
    void setRemovedBy(Long removedBy);

    default void softDelete() {
        setRemovedAt(Instant.now());
    }

    default void softDelete(Long removedBy) {
        setRemovedAt(Instant.now());
        setRemovedBy(removedBy);
    }

    default void restore() {
        setRemovedAt(null);
        setRemovedBy(null);
    }

    default boolean isDeleted() {
        return getRemovedAt() != null;
    }
}
