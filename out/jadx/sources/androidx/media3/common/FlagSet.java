package androidx.media3.common;

import android.util.SparseBooleanArray;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class FlagSet {

    /* JADX INFO: renamed from: a */
    private final SparseBooleanArray f38888a;

    /* JADX INFO: loaded from: classes14.dex */
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private final SparseBooleanArray f38889a = new SparseBooleanArray();

        /* JADX INFO: renamed from: b */
        private boolean f38890b;

        /* JADX INFO: renamed from: a */
        public Builder m31833a(int i3) {
            Assertions.m32646g(!this.f38890b);
            this.f38889a.append(i3, true);
            return this;
        }

        /* JADX INFO: renamed from: b */
        public Builder m31834b(FlagSet flagSet) {
            for (int i3 = 0; i3 < flagSet.m31832c(); i3++) {
                m31833a(flagSet.m31831b(i3));
            }
            return this;
        }

        /* JADX INFO: renamed from: c */
        public Builder m31835c(int... iArr) {
            for (int i3 : iArr) {
                m31833a(i3);
            }
            return this;
        }

        /* JADX INFO: renamed from: d */
        public Builder m31836d(int i3, boolean z2) {
            return z2 ? m31833a(i3) : this;
        }

        /* JADX INFO: renamed from: e */
        public FlagSet m31837e() {
            Assertions.m32646g(!this.f38890b);
            this.f38890b = true;
            return new FlagSet(this.f38889a);
        }
    }

    private FlagSet(SparseBooleanArray sparseBooleanArray) {
        this.f38888a = sparseBooleanArray;
    }

    /* JADX INFO: renamed from: a */
    public boolean m31830a(int i3) {
        return this.f38888a.get(i3);
    }

    /* JADX INFO: renamed from: b */
    public int m31831b(int i3) {
        Assertions.m32642c(i3, 0, m31832c());
        return this.f38888a.keyAt(i3);
    }

    /* JADX INFO: renamed from: c */
    public int m31832c() {
        return this.f38888a.size();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FlagSet)) {
            return false;
        }
        FlagSet flagSet = (FlagSet) obj;
        if (Util.f39943a >= 24) {
            return this.f38888a.equals(flagSet.f38888a);
        }
        if (m31832c() != flagSet.m31832c()) {
            return false;
        }
        for (int i3 = 0; i3 < m31832c(); i3++) {
            if (m31831b(i3) != flagSet.m31831b(i3)) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        if (Util.f39943a >= 24) {
            return this.f38888a.hashCode();
        }
        int iM31832c = m31832c();
        for (int i3 = 0; i3 < m31832c(); i3++) {
            iM31832c = (iM31832c * 31) + m31831b(i3);
        }
        return iM31832c;
    }
}
