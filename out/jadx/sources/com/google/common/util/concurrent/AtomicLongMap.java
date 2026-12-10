package com.google.common.util.concurrent;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Function;
import java.io.Serializable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public final class AtomicLongMap<K> implements Serializable {

    /* JADX INFO: renamed from: b */
    private final ConcurrentHashMap f88348b;

    /* JADX INFO: renamed from: com.google.common.util.concurrent.AtomicLongMap$1 */
    /* JADX INFO: loaded from: classes7.dex */
    class C114261 implements Function<AtomicLong, Long> {
        @Override // com.google.common.base.Function
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Long apply(AtomicLong atomicLong) {
            return Long.valueOf(atomicLong.get());
        }
    }

    public String toString() {
        return this.f88348b.toString();
    }
}
