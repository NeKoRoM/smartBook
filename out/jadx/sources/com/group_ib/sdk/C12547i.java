package com.group_ib.sdk;

/* JADX INFO: renamed from: com.group_ib.sdk.i */
/* JADX INFO: loaded from: classes4.dex */
public final class C12547i extends C12578p {
    public C12547i(int i3, long j3) {
        super(i3, j3, new C12578p.a[]{new C12578p.a(), new C12578p.a(), new C12578p.a(), new C12578p.a()});
    }

    @Override // com.group_ib.sdk.C12578p, com.group_ib.sdk.C12600u1.b
    /* JADX INFO: renamed from: c */
    public final void mo89043c(long j3, float[] fArr) {
        if (j3 < this.f94356c || fArr.length != 3) {
            return;
        }
        super.mo89043c(j3, fArr);
        C12578p.a aVar = this.f94360g[3];
        float f3 = fArr[0];
        float f4 = fArr[1];
        float f5 = (f4 * f4) + (f3 * f3);
        float f6 = fArr[2];
        aVar.mo89062b(Math.sqrt((f6 * f6) + f5));
    }
}
