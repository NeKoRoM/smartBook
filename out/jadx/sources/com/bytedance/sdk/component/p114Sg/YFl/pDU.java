package com.bytedance.sdk.component.p114Sg.YFl;

/* JADX INFO: loaded from: classes12.dex */
public class pDU {
    public String AlY;

    /* JADX INFO: renamed from: tN */
    public NjR f64017tN;

    /* JADX INFO: renamed from: vc */
    public YFl f64018vc;

    /* JADX INFO: renamed from: wN */
    public byte[] f64019wN;

    /* JADX INFO: loaded from: classes14.dex */
    public enum YFl {
        STRING_TYPE,
        BYTE_ARRAY_TYPE
    }

    public pDU() {
    }

    public pDU(NjR njR, String str, YFl yFl) {
        this.f64017tN = njR;
        this.AlY = str;
        this.f64018vc = yFl;
    }

    public pDU(NjR njR, byte[] bArr, YFl yFl) {
        this.f64017tN = njR;
        this.f64019wN = bArr;
        this.f64018vc = yFl;
    }

    public static pDU YFl(NjR njR, String str) {
        return new pDU(njR, str, YFl.STRING_TYPE);
    }

    public static pDU YFl(NjR njR, byte[] bArr) {
        return new pDU(njR, bArr, YFl.BYTE_ARRAY_TYPE);
    }

    public String YFl() {
        return this.AlY;
    }
}
