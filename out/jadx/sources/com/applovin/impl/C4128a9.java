package com.applovin.impl;

import android.util.SparseBooleanArray;

/* JADX INFO: renamed from: com.applovin.impl.a9 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4128a9 {

    /* JADX INFO: renamed from: a */
    private final SparseBooleanArray f52875a;

    /* JADX INFO: renamed from: com.applovin.impl.a9$b */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private final SparseBooleanArray f52876a = new SparseBooleanArray();

        /* JADX INFO: renamed from: b */
        private boolean f52877b;

        /* JADX INFO: renamed from: a */
        public b m45827a(int i3) {
            AbstractC4198b1.m46369b(!this.f52877b);
            this.f52876a.append(i3, true);
            return this;
        }

        /* JADX INFO: renamed from: a */
        public b m45828a(int i3, boolean z2) {
            return z2 ? m45827a(i3) : this;
        }

        /* JADX INFO: renamed from: a */
        public b m45829a(C4128a9 c4128a9) {
            for (int i3 = 0; i3 < c4128a9.m45823a(); i3++) {
                m45827a(c4128a9.m45826b(i3));
            }
            return this;
        }

        /* JADX INFO: renamed from: a */
        public b m45830a(int... iArr) {
            for (int i3 : iArr) {
                m45827a(i3);
            }
            return this;
        }

        /* JADX INFO: renamed from: a */
        public C4128a9 m45831a() {
            AbstractC4198b1.m46369b(!this.f52877b);
            this.f52877b = true;
            return new C4128a9(this.f52876a);
        }
    }

    private C4128a9(SparseBooleanArray sparseBooleanArray) {
        this.f52875a = sparseBooleanArray;
    }

    /* JADX INFO: renamed from: a */
    public int m45823a() {
        return this.f52875a.size();
    }

    /* JADX INFO: renamed from: a */
    public boolean m45824a(int i3) {
        return this.f52875a.get(i3);
    }

    /* JADX INFO: renamed from: a */
    public boolean m45825a(int... iArr) {
        for (int i3 : iArr) {
            if (m45824a(i3)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public int m45826b(int i3) {
        AbstractC4198b1.m46362a(i3, 0, m45823a());
        return this.f52875a.keyAt(i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4128a9)) {
            return false;
        }
        C4128a9 c4128a9 = (C4128a9) obj;
        if (AbstractC5288xp.f60487a >= 24) {
            return this.f52875a.equals(c4128a9.f52875a);
        }
        if (m45823a() != c4128a9.m45823a()) {
            return false;
        }
        for (int i3 = 0; i3 < m45823a(); i3++) {
            if (m45826b(i3) != c4128a9.m45826b(i3)) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        if (AbstractC5288xp.f60487a >= 24) {
            return this.f52875a.hashCode();
        }
        int iM45823a = m45823a();
        for (int i3 = 0; i3 < m45823a(); i3++) {
            iM45823a = (iM45823a * 31) + m45826b(i3);
        }
        return iM45823a;
    }
}
