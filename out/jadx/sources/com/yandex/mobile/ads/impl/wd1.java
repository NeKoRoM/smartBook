package com.yandex.mobile.ads.impl;

import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes5.dex */
public final class wd1 {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.wd1$a */
    /* JADX INFO: loaded from: classes12.dex */
    private static class C22686a<T> implements vd1<T>, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: b */
        private final List<? extends vd1<? super T>> f160489b;

        private C22686a(List<? extends vd1<? super T>> list) {
            this.f160489b = list;
        }

        @Override // com.yandex.mobile.ads.impl.vd1
        public final boolean apply(T t2) {
            for (int i3 = 0; i3 < this.f160489b.size(); i3++) {
                if (!this.f160489b.get(i3).apply(t2)) {
                    return false;
                }
            }
            return true;
        }

        public final boolean equals(@CheckForNull Object obj) {
            if (obj instanceof C22686a) {
                return this.f160489b.equals(((C22686a) obj).f160489b);
            }
            return false;
        }

        public final int hashCode() {
            return this.f160489b.hashCode() + 306654252;
        }

        public final String toString() {
            List<? extends vd1<? super T>> list = this.f160489b;
            StringBuilder sb = new StringBuilder("Predicates.and(");
            boolean z2 = true;
            for (T t2 : list) {
                if (!z2) {
                    sb.append(',');
                }
                sb.append(t2);
                z2 = false;
            }
            sb.append(')');
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: a */
    public static <T> vd1<T> m142396a(vd1<? super T> vd1Var, vd1<? super T> vd1Var2) {
        vd1Var.getClass();
        vd1Var2.getClass();
        return new C22686a(Arrays.asList(vd1Var, vd1Var2));
    }
}
