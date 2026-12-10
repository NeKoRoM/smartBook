package com.google.android.exoplayer2.util;

import android.util.SparseBooleanArray;

/* JADX INFO: loaded from: classes13.dex */
@Deprecated
public final class FlagSet {

    /* JADX INFO: renamed from: a */
    private final SparseBooleanArray f80458a;

    /* JADX INFO: loaded from: classes4.dex */
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private final SparseBooleanArray f80459a = new SparseBooleanArray();

        /* JADX INFO: renamed from: b */
        private boolean f80460b;

        /* JADX INFO: renamed from: a */
        public Builder m73680a(int i3) {
            Assertions.m73588g(!this.f80460b);
            this.f80459a.append(i3, true);
            return this;
        }

        /* JADX INFO: renamed from: b */
        public Builder m73681b(FlagSet flagSet) {
            for (int i3 = 0; i3 < flagSet.m73679c(); i3++) {
                m73680a(flagSet.m73678b(i3));
            }
            return this;
        }

        /* JADX INFO: renamed from: c */
        public Builder m73682c(int i3, boolean z2) {
            return z2 ? m73680a(i3) : this;
        }

        /* JADX INFO: renamed from: d */
        public FlagSet m73683d() {
            Assertions.m73588g(!this.f80460b);
            this.f80460b = true;
            return new FlagSet(this.f80459a);
        }
    }

    private FlagSet(SparseBooleanArray sparseBooleanArray) {
        this.f80458a = sparseBooleanArray;
    }

    /* JADX INFO: renamed from: a */
    public boolean m73677a(int i3) {
        return this.f80458a.get(i3);
    }

    /* JADX INFO: renamed from: b */
    public int m73678b(int i3) {
        Assertions.m73584c(i3, 0, m73679c());
        return this.f80458a.keyAt(i3);
    }

    /* JADX INFO: renamed from: c */
    public int m73679c() {
        return this.f80458a.size();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FlagSet)) {
            return false;
        }
        FlagSet flagSet = (FlagSet) obj;
        if (Util.f80617a >= 24) {
            return this.f80458a.equals(flagSet.f80458a);
        }
        if (m73679c() != flagSet.m73679c()) {
            return false;
        }
        for (int i3 = 0; i3 < m73679c(); i3++) {
            if (m73678b(i3) != flagSet.m73678b(i3)) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        if (Util.f80617a >= 24) {
            return this.f80458a.hashCode();
        }
        int iM73679c = m73679c();
        for (int i3 = 0; i3 < m73679c(); i3++) {
            iM73679c = (iM73679c * 31) + m73678b(i3);
        }
        return iM73679c;
    }
}
