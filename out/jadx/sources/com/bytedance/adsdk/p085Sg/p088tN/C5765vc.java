package com.bytedance.adsdk.p085Sg.p088tN;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.tN.vc */
/* JADX INFO: loaded from: classes13.dex */
public class C5765vc {

    /* JADX INFO: renamed from: Sg */
    public final float f63323Sg;
    public final float YFl;

    /* JADX INFO: renamed from: tN */
    private final String f63324tN;

    public C5765vc(String str, float f3, float f4) {
        this.f63324tN = str;
        this.f63323Sg = f4;
        this.YFl = f3;
    }

    public boolean YFl(String str) {
        if (this.f63324tN.equalsIgnoreCase(str)) {
            return true;
        }
        if (this.f63324tN.endsWith("\r")) {
            String str2 = this.f63324tN;
            if (str2.substring(0, str2.length() - 1).equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }
}
