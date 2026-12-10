package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.util.Queue;

/* JADX INFO: loaded from: classes3.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class ConsumingQueueIterator<T> extends AbstractIterator<T> {

    /* JADX INFO: renamed from: d */
    private final Queue f86544d;

    ConsumingQueueIterator(Queue queue) {
        this.f86544d = (Queue) Preconditions.m79303q(queue);
    }

    @Override // com.google.common.collect.AbstractIterator
    /* JADX INFO: renamed from: a */
    public Object mo79611a() {
        return this.f86544d.isEmpty() ? m79612b() : this.f86544d.remove();
    }
}
