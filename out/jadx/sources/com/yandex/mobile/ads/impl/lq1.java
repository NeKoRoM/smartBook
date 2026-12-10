package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import com.json.C14170v8;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes10.dex */
public interface lq1 {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.lq1$a */
    public static final class C22016a {

        /* JADX INFO: renamed from: a */
        public final nq1 f155212a;

        /* JADX INFO: renamed from: b */
        public final nq1 f155213b;

        public C22016a(nq1 nq1Var) {
            this(nq1Var, nq1Var);
        }

        public C22016a(nq1 nq1Var, nq1 nq1Var2) {
            this.f155212a = (nq1) C21988le.m138527a(nq1Var);
            this.f155213b = (nq1) C21988le.m138527a(nq1Var2);
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C22016a.class != obj.getClass()) {
                return false;
            }
            C22016a c22016a = (C22016a) obj;
            return this.f155212a.equals(c22016a.f155212a) && this.f155213b.equals(c22016a.f155213b);
        }

        public final int hashCode() {
            return this.f155213b.hashCode() + (this.f155212a.hashCode() * 31);
        }

        public final String toString() {
            String str;
            StringBuilder sb = new StringBuilder(C14170v8.i.f104246d);
            sb.append(this.f155212a);
            if (this.f155212a.equals(this.f155213b)) {
                str = "";
            } else {
                str = ", " + this.f155213b;
            }
            sb.append(str);
            sb.append(C14170v8.i.f104248e);
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.lq1$b */
    /* JADX INFO: loaded from: classes14.dex */
    public static class C22017b implements lq1 {

        /* JADX INFO: renamed from: a */
        private final long f155214a;

        /* JADX INFO: renamed from: b */
        private final C22016a f155215b;

        public C22017b() {
            this(C16907C.TIME_UNSET, 0L);
        }

        public C22017b(long j3, long j4) {
            this.f155214a = j3;
            this.f155215b = new C22016a(j4 == 0 ? nq1.f155986c : new nq1(0L, j4));
        }

        @Override // com.yandex.mobile.ads.impl.lq1
        /* JADX INFO: renamed from: b */
        public final C22016a mo133863b(long j3) {
            return this.f155215b;
        }

        @Override // com.yandex.mobile.ads.impl.lq1
        /* JADX INFO: renamed from: b */
        public final boolean mo133864b() {
            return false;
        }

        @Override // com.yandex.mobile.ads.impl.lq1
        /* JADX INFO: renamed from: c */
        public final long mo133865c() {
            return this.f155214a;
        }
    }

    /* JADX INFO: renamed from: b */
    C22016a mo133863b(long j3);

    /* JADX INFO: renamed from: b */
    boolean mo133864b();

    /* JADX INFO: renamed from: c */
    long mo133865c();
}
