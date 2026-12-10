package com.google.common.cache;

import com.google.common.annotations.GwtCompatible;

/* JADX INFO: loaded from: classes3.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public abstract class AbstractCache<K, V> implements Cache<K, V> {

    /* JADX INFO: loaded from: classes9.dex */
    public static final class SimpleStatsCounter implements StatsCounter {

        /* JADX INFO: renamed from: a */
        private final LongAddable f86139a = LongAddables.m79578a();

        /* JADX INFO: renamed from: b */
        private final LongAddable f86140b = LongAddables.m79578a();

        /* JADX INFO: renamed from: c */
        private final LongAddable f86141c = LongAddables.m79578a();

        /* JADX INFO: renamed from: d */
        private final LongAddable f86142d = LongAddables.m79578a();

        /* JADX INFO: renamed from: e */
        private final LongAddable f86143e = LongAddables.m79578a();

        /* JADX INFO: renamed from: f */
        private final LongAddable f86144f = LongAddables.m79578a();

        @Override // com.google.common.cache.AbstractCache.StatsCounter
        /* JADX INFO: renamed from: a */
        public void mo79395a(int i3) {
            this.f86139a.mo79576a(i3);
        }

        @Override // com.google.common.cache.AbstractCache.StatsCounter
        /* JADX INFO: renamed from: b */
        public void mo79396b() {
            this.f86144f.mo79577b();
        }

        @Override // com.google.common.cache.AbstractCache.StatsCounter
        /* JADX INFO: renamed from: c */
        public void mo79397c(long j3) {
            this.f86141c.mo79577b();
            this.f86143e.mo79576a(j3);
        }

        @Override // com.google.common.cache.AbstractCache.StatsCounter
        /* JADX INFO: renamed from: d */
        public void mo79398d(int i3) {
            this.f86140b.mo79576a(i3);
        }

        @Override // com.google.common.cache.AbstractCache.StatsCounter
        /* JADX INFO: renamed from: e */
        public void mo79399e(long j3) {
            this.f86142d.mo79577b();
            this.f86143e.mo79576a(j3);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    public interface StatsCounter {
        /* JADX INFO: renamed from: a */
        void mo79395a(int i3);

        /* JADX INFO: renamed from: b */
        void mo79396b();

        /* JADX INFO: renamed from: c */
        void mo79397c(long j3);

        /* JADX INFO: renamed from: d */
        void mo79398d(int i3);

        /* JADX INFO: renamed from: e */
        void mo79399e(long j3);
    }
}
