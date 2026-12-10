package com.applovin.impl;

import android.util.SparseArray;
import com.applovin.exoplayer2.common.base.Objects;
import java.io.IOException;

/* JADX INFO: renamed from: com.applovin.impl.s0 */
/* JADX INFO: loaded from: classes6.dex */
public interface InterfaceC4933s0 {

    /* JADX INFO: renamed from: com.applovin.impl.s0$a */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final long f57904a;

        /* JADX INFO: renamed from: b */
        public final AbstractC4370fo f57905b;

        /* JADX INFO: renamed from: c */
        public final int f57906c;

        /* JADX INFO: renamed from: d */
        public final InterfaceC4174ae.a f57907d;

        /* JADX INFO: renamed from: e */
        public final long f57908e;

        /* JADX INFO: renamed from: f */
        public final AbstractC4370fo f57909f;

        /* JADX INFO: renamed from: g */
        public final int f57910g;

        /* JADX INFO: renamed from: h */
        public final InterfaceC4174ae.a f57911h;

        /* JADX INFO: renamed from: i */
        public final long f57912i;

        /* JADX INFO: renamed from: j */
        public final long f57913j;

        public a(long j3, AbstractC4370fo abstractC4370fo, int i3, InterfaceC4174ae.a aVar, long j4, AbstractC4370fo abstractC4370fo2, int i4, InterfaceC4174ae.a aVar2, long j5, long j6) {
            this.f57904a = j3;
            this.f57905b = abstractC4370fo;
            this.f57906c = i3;
            this.f57907d = aVar;
            this.f57908e = j4;
            this.f57909f = abstractC4370fo2;
            this.f57910g = i4;
            this.f57911h = aVar2;
            this.f57912i = j5;
            this.f57913j = j6;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f57904a == aVar.f57904a && this.f57906c == aVar.f57906c && this.f57908e == aVar.f57908e && this.f57910g == aVar.f57910g && this.f57912i == aVar.f57912i && this.f57913j == aVar.f57913j && Objects.equal(this.f57905b, aVar.f57905b) && Objects.equal(this.f57907d, aVar.f57907d) && Objects.equal(this.f57909f, aVar.f57909f) && Objects.equal(this.f57911h, aVar.f57911h);
        }

        public int hashCode() {
            return Objects.hashCode(Long.valueOf(this.f57904a), this.f57905b, Integer.valueOf(this.f57906c), this.f57907d, Long.valueOf(this.f57908e), this.f57909f, Integer.valueOf(this.f57910g), this.f57911h, Long.valueOf(this.f57912i), Long.valueOf(this.f57913j));
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.s0$b */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private final C4128a9 f57914a;

        /* JADX INFO: renamed from: b */
        private final SparseArray f57915b;

        public b(C4128a9 c4128a9, SparseArray sparseArray) {
            this.f57914a = c4128a9;
            SparseArray sparseArray2 = new SparseArray(c4128a9.m45823a());
            for (int i3 = 0; i3 < c4128a9.m45823a(); i3++) {
                int iM45826b = c4128a9.m45826b(i3);
                sparseArray2.append(iM45826b, (a) AbstractC4198b1.m46363a((a) sparseArray.get(iM45826b)));
            }
            this.f57915b = sparseArray2;
        }
    }

    /* JADX INFO: renamed from: a */
    void m51329a(InterfaceC4876qh interfaceC4876qh, b bVar);

    /* JADX INFO: renamed from: a */
    void m51330a(a aVar);

    /* JADX INFO: renamed from: a */
    void m51331a(a aVar, float f3);

    /* JADX INFO: renamed from: a */
    void m51332a(a aVar, int i3);

    /* JADX INFO: renamed from: a */
    void m51333a(a aVar, int i3, int i4);

    /* JADX INFO: renamed from: a */
    void m51334a(a aVar, int i3, int i4, int i5, float f3);

    /* JADX INFO: renamed from: a */
    void m51335a(a aVar, int i3, long j3);

    /* JADX INFO: renamed from: a */
    void m51336a(a aVar, int i3, long j3, long j4);

    /* JADX INFO: renamed from: a */
    void m51337a(a aVar, int i3, C4318e9 c4318e9);

    /* JADX INFO: renamed from: a */
    void m51338a(a aVar, int i3, C4609m5 c4609m5);

    /* JADX INFO: renamed from: a */
    void m51339a(a aVar, int i3, String str, long j3);

    /* JADX INFO: renamed from: a */
    void m51340a(a aVar, long j3);

    /* JADX INFO: renamed from: a */
    void m51341a(a aVar, long j3, int i3);

    /* JADX INFO: renamed from: a */
    void m51342a(a aVar, C4175af c4175af);

    /* JADX INFO: renamed from: a */
    void m51343a(a aVar, C4318e9 c4318e9);

    /* JADX INFO: renamed from: a */
    void m51344a(a aVar, C4318e9 c4318e9, C4821p5 c4821p5);

    /* JADX INFO: renamed from: a */
    void m51345a(a aVar, C4609m5 c4609m5);

    /* JADX INFO: renamed from: a */
    void m51346a(a aVar, C4616mc c4616mc, C5128td c5128td);

    /* JADX INFO: renamed from: a */
    void m51347a(a aVar, C4616mc c4616mc, C5128td c5128td, IOException iOException, boolean z2);

    /* JADX INFO: renamed from: a */
    void m51348a(a aVar, C4759nh c4759nh);

    /* JADX INFO: renamed from: a */
    void m51349a(a aVar, C4833ph c4833ph);

    /* JADX INFO: renamed from: a */
    void m51350a(a aVar, C4840po c4840po, C5139to c5139to);

    /* JADX INFO: renamed from: a */
    void m51351a(a aVar, InterfaceC4876qh.b bVar);

    /* JADX INFO: renamed from: a */
    void m51352a(a aVar, InterfaceC4876qh.f fVar, InterfaceC4876qh.f fVar2, int i3);

    /* JADX INFO: renamed from: a */
    void m51353a(a aVar, C4946sd c4946sd, int i3);

    /* JADX INFO: renamed from: a */
    void m51354a(a aVar, C5128td c5128td);

    /* JADX INFO: renamed from: a */
    void m51355a(a aVar, C5165ud c5165ud);

    /* JADX INFO: renamed from: a */
    void m51356a(a aVar, C5289xq c5289xq);

    /* JADX INFO: renamed from: a */
    void m51357a(a aVar, Exception exc);

    /* JADX INFO: renamed from: a */
    void m51358a(a aVar, Object obj, long j3);

    /* JADX INFO: renamed from: a */
    void m51359a(a aVar, String str);

    /* JADX INFO: renamed from: a */
    void m51360a(a aVar, String str, long j3);

    /* JADX INFO: renamed from: a */
    void m51361a(a aVar, String str, long j3, long j4);

    /* JADX INFO: renamed from: a */
    void m51362a(a aVar, boolean z2);

    /* JADX INFO: renamed from: a */
    void m51363a(a aVar, boolean z2, int i3);

    /* JADX INFO: renamed from: b */
    void m51364b(a aVar);

    /* JADX INFO: renamed from: b */
    void m51365b(a aVar, int i3);

    /* JADX INFO: renamed from: b */
    void m51366b(a aVar, int i3, long j3, long j4);

    /* JADX INFO: renamed from: b */
    void m51367b(a aVar, int i3, C4609m5 c4609m5);

    /* JADX INFO: renamed from: b */
    void m51368b(a aVar, C4318e9 c4318e9);

    /* JADX INFO: renamed from: b */
    void m51369b(a aVar, C4318e9 c4318e9, C4821p5 c4821p5);

    /* JADX INFO: renamed from: b */
    void m51370b(a aVar, C4609m5 c4609m5);

    /* JADX INFO: renamed from: b */
    void m51371b(a aVar, C4616mc c4616mc, C5128td c5128td);

    /* JADX INFO: renamed from: b */
    void m51372b(a aVar, Exception exc);

    /* JADX INFO: renamed from: b */
    void m51373b(a aVar, String str);

    /* JADX INFO: renamed from: b */
    void m51374b(a aVar, String str, long j3);

    /* JADX INFO: renamed from: b */
    void m51375b(a aVar, String str, long j3, long j4);

    /* JADX INFO: renamed from: b */
    void m51376b(a aVar, boolean z2);

    /* JADX INFO: renamed from: b */
    void m51377b(a aVar, boolean z2, int i3);

    /* JADX INFO: renamed from: c */
    void m51378c(a aVar);

    /* JADX INFO: renamed from: c */
    void m51379c(a aVar, int i3);

    /* JADX INFO: renamed from: c */
    void m51380c(a aVar, C4609m5 c4609m5);

    /* JADX INFO: renamed from: c */
    void m51381c(a aVar, C4616mc c4616mc, C5128td c5128td);

    /* JADX INFO: renamed from: c */
    void m51382c(a aVar, Exception exc);

    /* JADX INFO: renamed from: c */
    void m51383c(a aVar, boolean z2);

    /* JADX INFO: renamed from: d */
    void m51384d(a aVar);

    /* JADX INFO: renamed from: d */
    void m51385d(a aVar, int i3);

    /* JADX INFO: renamed from: d */
    void m51386d(a aVar, C4609m5 c4609m5);

    /* JADX INFO: renamed from: d */
    void m51387d(a aVar, Exception exc);

    /* JADX INFO: renamed from: d */
    void m51388d(a aVar, boolean z2);

    /* JADX INFO: renamed from: e */
    void m51389e(a aVar);

    /* JADX INFO: renamed from: e */
    void m51390e(a aVar, int i3);

    /* JADX INFO: renamed from: e */
    void m51391e(a aVar, boolean z2);

    /* JADX INFO: renamed from: f */
    void m51392f(a aVar);

    /* JADX INFO: renamed from: f */
    void m51393f(a aVar, int i3);

    /* JADX INFO: renamed from: g */
    void m51394g(a aVar);

    /* JADX INFO: renamed from: h */
    void m51395h(a aVar);
}
