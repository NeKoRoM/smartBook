package com.applovin.impl;

/* JADX INFO: renamed from: com.applovin.impl.y8 */
/* JADX INFO: loaded from: classes4.dex */
public final class C5308y8 implements InterfaceC4476ij {

    /* JADX INFO: renamed from: a */
    private final C5345z8 f60633a;

    /* JADX INFO: renamed from: b */
    private final long f60634b;

    public C5308y8(C5345z8 c5345z8, long j3) {
        this.f60633a = c5345z8;
        this.f60634b = j3;
    }

    /* JADX INFO: renamed from: a */
    private C4549kj m54124a(long j3, long j4) {
        return new C4549kj((j3 * 1000000) / ((long) this.f60633a.f60860e), this.f60634b + j4);
    }

    @Override // com.applovin.impl.InterfaceC4476ij
    /* JADX INFO: renamed from: b */
    public InterfaceC4476ij.a mo47397b(long j3) {
        AbstractC4198b1.m46368b(this.f60633a.f60866k);
        C5345z8 c5345z8 = this.f60633a;
        C5345z8.a aVar = c5345z8.f60866k;
        long[] jArr = aVar.f60868a;
        long[] jArr2 = aVar.f60869b;
        int iM53961b = AbstractC5288xp.m53961b(jArr, c5345z8.m54413a(j3), true, false);
        C4549kj c4549kjM54124a = m54124a(iM53961b == -1 ? 0L : jArr[iM53961b], iM53961b != -1 ? jArr2[iM53961b] : 0L);
        if (c4549kjM54124a.f55886a == j3 || iM53961b == jArr.length - 1) {
            return new InterfaceC4476ij.a(c4549kjM54124a);
        }
        int i3 = iM53961b + 1;
        return new InterfaceC4476ij.a(c4549kjM54124a, m54124a(jArr[i3], jArr2[i3]));
    }

    @Override // com.applovin.impl.InterfaceC4476ij
    /* JADX INFO: renamed from: b */
    public boolean mo47398b() {
        return true;
    }

    @Override // com.applovin.impl.InterfaceC4476ij
    /* JADX INFO: renamed from: d */
    public long mo47400d() {
        return this.f60633a.m54418b();
    }
}
