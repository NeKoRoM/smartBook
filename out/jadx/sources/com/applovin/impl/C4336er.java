package com.applovin.impl;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: com.applovin.impl.er */
/* JADX INFO: loaded from: classes3.dex */
final class C4336er extends AbstractC4404gl {

    /* JADX INFO: renamed from: n */
    private a f54292n;

    /* JADX INFO: renamed from: o */
    private int f54293o;

    /* JADX INFO: renamed from: p */
    private boolean f54294p;

    /* JADX INFO: renamed from: q */
    private AbstractC4373fr.d f54295q;

    /* JADX INFO: renamed from: r */
    private AbstractC4373fr.b f54296r;

    /* JADX INFO: renamed from: com.applovin.impl.er$a */
    static final class a {

        /* JADX INFO: renamed from: a */
        public final AbstractC4373fr.d f54297a;

        /* JADX INFO: renamed from: b */
        public final AbstractC4373fr.b f54298b;

        /* JADX INFO: renamed from: c */
        public final byte[] f54299c;

        /* JADX INFO: renamed from: d */
        public final AbstractC4373fr.c[] f54300d;

        /* JADX INFO: renamed from: e */
        public final int f54301e;

        public a(AbstractC4373fr.d dVar, AbstractC4373fr.b bVar, byte[] bArr, AbstractC4373fr.c[] cVarArr, int i3) {
            this.f54297a = dVar;
            this.f54298b = bVar;
            this.f54299c = bArr;
            this.f54300d = cVarArr;
            this.f54301e = i3;
        }
    }

    C4336er() {
    }

    /* JADX INFO: renamed from: a */
    static int m47694a(byte b3, int i3, int i4) {
        return (b3 >> i4) & (255 >>> (8 - i3));
    }

    /* JADX INFO: renamed from: a */
    private static int m47695a(byte b3, a aVar) {
        return !aVar.f54300d[m47694a(b3, aVar.f54301e, 1)].f54559a ? aVar.f54297a.f54569g : aVar.f54297a.f54570h;
    }

    /* JADX INFO: renamed from: a */
    static void m47696a(C4177ah c4177ah, long j3) {
        if (c4177ah.m46084b() < c4177ah.m46090e() + 4) {
            c4177ah.m46081a(Arrays.copyOf(c4177ah.m46087c(), c4177ah.m46090e() + 4));
        } else {
            c4177ah.m46091e(c4177ah.m46090e() + 4);
        }
        byte[] bArrM46087c = c4177ah.m46087c();
        bArrM46087c[c4177ah.m46090e() - 4] = (byte) (j3 & 255);
        bArrM46087c[c4177ah.m46090e() - 3] = (byte) ((j3 >>> 8) & 255);
        bArrM46087c[c4177ah.m46090e() - 2] = (byte) ((j3 >>> 16) & 255);
        bArrM46087c[c4177ah.m46090e() - 1] = (byte) ((j3 >>> 24) & 255);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m47697c(C4177ah c4177ah) {
        try {
            return AbstractC4373fr.m48129a(1, c4177ah, true);
        } catch (C4250ch unused) {
            return false;
        }
    }

    @Override // com.applovin.impl.AbstractC4404gl
    /* JADX INFO: renamed from: a */
    protected long mo47698a(C4177ah c4177ah) {
        if ((c4177ah.m46087c()[0] & 1) == 1) {
            return -1L;
        }
        int iM47695a = m47695a(c4177ah.m46087c()[0], (a) AbstractC4198b1.m46368b(this.f54292n));
        long j3 = this.f54294p ? (this.f54293o + iM47695a) / 4 : 0;
        m47696a(c4177ah, j3);
        this.f54294p = true;
        this.f54293o = iM47695a;
        return j3;
    }

    @Override // com.applovin.impl.AbstractC4404gl
    /* JADX INFO: renamed from: a */
    protected void mo47699a(boolean z2) {
        super.mo47699a(z2);
        if (z2) {
            this.f54292n = null;
            this.f54295q = null;
            this.f54296r = null;
        }
        this.f54293o = 0;
        this.f54294p = false;
    }

    @Override // com.applovin.impl.AbstractC4404gl
    /* JADX INFO: renamed from: a */
    protected boolean mo47700a(C4177ah c4177ah, long j3, AbstractC4404gl.b bVar) throws C4250ch {
        if (this.f54292n != null) {
            AbstractC4198b1.m46363a(bVar.f54760a);
            return false;
        }
        a aVarM47701b = m47701b(c4177ah);
        this.f54292n = aVarM47701b;
        if (aVarM47701b == null) {
            return true;
        }
        AbstractC4373fr.d dVar = aVarM47701b.f54297a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(dVar.f54572j);
        arrayList.add(aVarM47701b.f54299c);
        bVar.f54760a = new C4318e9.b().m47560f(MimeTypes.AUDIO_VORBIS).m47551b(dVar.f54567e).m47565k(dVar.f54566d).m47553c(dVar.f54564b).m47568n(dVar.f54565c).m47547a(arrayList).m47549a();
        return true;
    }

    /* JADX INFO: renamed from: b */
    a m47701b(C4177ah c4177ah) throws C4250ch {
        AbstractC4373fr.d dVar = this.f54295q;
        if (dVar == null) {
            this.f54295q = AbstractC4373fr.m48131b(c4177ah);
            return null;
        }
        AbstractC4373fr.b bVar = this.f54296r;
        if (bVar == null) {
            this.f54296r = AbstractC4373fr.m48126a(c4177ah);
            return null;
        }
        byte[] bArr = new byte[c4177ah.m46090e()];
        System.arraycopy(c4177ah.m46087c(), 0, bArr, 0, c4177ah.m46090e());
        AbstractC4373fr.c[] cVarArrM48130a = AbstractC4373fr.m48130a(c4177ah, dVar.f54564b);
        return new a(dVar, bVar, bArr, cVarArrM48130a, AbstractC4373fr.m48123a(cVarArrM48130a.length - 1));
    }

    @Override // com.applovin.impl.AbstractC4404gl
    /* JADX INFO: renamed from: c */
    protected void mo47702c(long j3) {
        super.mo47702c(j3);
        this.f54294p = j3 != 0;
        AbstractC4373fr.d dVar = this.f54295q;
        this.f54293o = dVar != null ? dVar.f54569g : 0;
    }
}
