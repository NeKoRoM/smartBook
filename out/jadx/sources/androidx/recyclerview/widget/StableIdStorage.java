package androidx.recyclerview.widget;

import androidx.collection.LongSparseArray;

/* JADX INFO: loaded from: classes2.dex */
interface StableIdStorage {

    public static class IsolatedStableIdStorage implements StableIdStorage {

        /* JADX INFO: renamed from: a */
        long f46869a;

        /* JADX INFO: loaded from: classes4.dex */
        class WrapperStableIdLookup implements StableIdLookup {

            /* JADX INFO: renamed from: a */
            private final LongSparseArray f46870a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ IsolatedStableIdStorage f46871b;

            @Override // androidx.recyclerview.widget.StableIdStorage.StableIdLookup
            /* JADX INFO: renamed from: a */
            public long mo40155a(long j3) {
                Long lValueOf = (Long) this.f46870a.m2331e(j3);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(this.f46871b.m40154a());
                    this.f46870a.m2336m(j3, lValueOf);
                }
                return lValueOf.longValue();
            }
        }

        /* JADX INFO: renamed from: a */
        long m40154a() {
            long j3 = this.f46869a;
            this.f46869a = 1 + j3;
            return j3;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static class NoStableIdStorage implements StableIdStorage {

        /* JADX INFO: renamed from: androidx.recyclerview.widget.StableIdStorage$NoStableIdStorage$1 */
        /* JADX INFO: loaded from: classes2.dex */
        class C33351 implements StableIdLookup {
            @Override // androidx.recyclerview.widget.StableIdStorage.StableIdLookup
            /* JADX INFO: renamed from: a */
            public long mo40155a(long j3) {
                return -1L;
            }
        }
    }

    public static class SharedPoolStableIdStorage implements StableIdStorage {

        /* JADX INFO: renamed from: androidx.recyclerview.widget.StableIdStorage$SharedPoolStableIdStorage$1 */
        /* JADX INFO: loaded from: classes4.dex */
        class C33361 implements StableIdLookup {
            @Override // androidx.recyclerview.widget.StableIdStorage.StableIdLookup
            /* JADX INFO: renamed from: a */
            public long mo40155a(long j3) {
                return j3;
            }
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public interface StableIdLookup {
        /* JADX INFO: renamed from: a */
        long mo40155a(long j3);
    }
}
