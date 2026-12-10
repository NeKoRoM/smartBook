package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;

/* JADX INFO: renamed from: com.applovin.impl.x8 */
/* JADX INFO: loaded from: classes8.dex */
final class C5271x8 extends AbstractC4404gl {

    /* JADX INFO: renamed from: n */
    private C5345z8 f60286n;

    /* JADX INFO: renamed from: o */
    private a f60287o;

    /* JADX INFO: renamed from: com.applovin.impl.x8$a */
    /* JADX INFO: loaded from: classes14.dex */
    private static final class a implements InterfaceC4509jg {

        /* JADX INFO: renamed from: a */
        private C5345z8 f60288a;

        /* JADX INFO: renamed from: b */
        private C5345z8.a f60289b;

        /* JADX INFO: renamed from: c */
        private long f60290c = -1;

        /* JADX INFO: renamed from: d */
        private long f60291d = -1;

        public a(C5345z8 c5345z8, C5345z8.a aVar) {
            this.f60288a = c5345z8;
            this.f60289b = aVar;
        }

        @Override // com.applovin.impl.InterfaceC4509jg
        /* JADX INFO: renamed from: a */
        public long mo48302a(InterfaceC4538k8 interfaceC4538k8) {
            long j3 = this.f60291d;
            if (j3 < 0) {
                return -1L;
            }
            long j4 = -(j3 + 2);
            this.f60291d = -1L;
            return j4;
        }

        @Override // com.applovin.impl.InterfaceC4509jg
        /* JADX INFO: renamed from: a */
        public InterfaceC4476ij mo48303a() {
            AbstractC4198b1.m46369b(this.f60290c != -1);
            return new C5308y8(this.f60288a, this.f60290c);
        }

        @Override // com.applovin.impl.InterfaceC4509jg
        /* JADX INFO: renamed from: a */
        public void mo48304a(long j3) {
            long[] jArr = this.f60289b.f60868a;
            this.f60291d = jArr[AbstractC5288xp.m53961b(jArr, j3, true, true)];
        }

        /* JADX INFO: renamed from: b */
        public void m53767b(long j3) {
            this.f60290c = j3;
        }
    }

    C5271x8() {
    }

    /* JADX INFO: renamed from: a */
    private static boolean m53764a(byte[] bArr) {
        return bArr[0] == -1;
    }

    /* JADX INFO: renamed from: b */
    private int m53765b(C4177ah c4177ah) {
        int i3 = (c4177ah.m46087c()[2] & 255) >> 4;
        if (i3 == 6 || i3 == 7) {
            c4177ah.m46095g(4);
            c4177ah.m46075D();
        }
        int iM53130b = AbstractC5197v8.m53130b(c4177ah, i3);
        c4177ah.m46093f(0);
        return iM53130b;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m53766c(C4177ah c4177ah) {
        return c4177ah.m46076a() >= 5 && c4177ah.m46111w() == 127 && c4177ah.m46113y() == 1179402563;
    }

    @Override // com.applovin.impl.AbstractC4404gl
    /* JADX INFO: renamed from: a */
    protected long mo47698a(C4177ah c4177ah) {
        if (m53764a(c4177ah.m46087c())) {
            return m53765b(c4177ah);
        }
        return -1L;
    }

    @Override // com.applovin.impl.AbstractC4404gl
    /* JADX INFO: renamed from: a */
    protected void mo47699a(boolean z2) {
        super.mo47699a(z2);
        if (z2) {
            this.f60286n = null;
            this.f60287o = null;
        }
    }

    @Override // com.applovin.impl.AbstractC4404gl
    /* JADX INFO: renamed from: a */
    protected boolean mo47700a(C4177ah c4177ah, long j3, AbstractC4404gl.b bVar) {
        byte[] bArrM46087c = c4177ah.m46087c();
        C5345z8 c5345z8 = this.f60286n;
        if (c5345z8 == null) {
            C5345z8 c5345z9 = new C5345z8(bArrM46087c, 17);
            this.f60286n = c5345z9;
            bVar.f54760a = c5345z9.m54415a(Arrays.copyOfRange(bArrM46087c, 9, c4177ah.m46090e()), (C4175af) null);
            return true;
        }
        if ((bArrM46087c[0] & Ascii.DEL) == 3) {
            C5345z8.a aVarM53377a = AbstractC5234w8.m53377a(c4177ah);
            C5345z8 c5345z8M54416a = c5345z8.m54416a(aVarM53377a);
            this.f60286n = c5345z8M54416a;
            this.f60287o = new a(c5345z8M54416a, aVarM53377a);
            return true;
        }
        if (!m53764a(bArrM46087c)) {
            return true;
        }
        a aVar = this.f60287o;
        if (aVar != null) {
            aVar.m53767b(j3);
            bVar.f54761b = this.f60287o;
        }
        AbstractC4198b1.m46363a(bVar.f54760a);
        return false;
    }
}
