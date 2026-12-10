package com.google.common.cache;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Supplier;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
final class LongAddables {

    /* JADX INFO: renamed from: a */
    private static final Supplier f86333a;

    /* JADX INFO: loaded from: classes3.dex */
    private static final class PureJavaLongAddable extends AtomicLong implements LongAddable {
        private PureJavaLongAddable() {
        }

        @Override // com.google.common.cache.LongAddable
        /* JADX INFO: renamed from: a */
        public void mo79576a(long j3) {
            getAndAdd(j3);
        }

        @Override // com.google.common.cache.LongAddable
        /* JADX INFO: renamed from: b */
        public void mo79577b() {
            getAndIncrement();
        }
    }

    static {
        Supplier<LongAddable> supplier;
        try {
            new LongAdder();
            supplier = new Supplier<LongAddable>() { // from class: com.google.common.cache.LongAddables.1
                @Override // com.google.common.base.Supplier
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public LongAddable get() {
                    return new LongAdder();
                }
            };
        } catch (Throwable unused) {
            supplier = new Supplier<LongAddable>() { // from class: com.google.common.cache.LongAddables.2
                @Override // com.google.common.base.Supplier
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public LongAddable get() {
                    return new PureJavaLongAddable();
                }
            };
        }
        f86333a = supplier;
    }

    /* JADX INFO: renamed from: a */
    public static LongAddable m79578a() {
        return (LongAddable) f86333a.get();
    }
}
