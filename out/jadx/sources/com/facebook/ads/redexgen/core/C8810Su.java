package com.facebook.ads.redexgen.core;

import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Su */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8810Su extends AbstractC76068x<C76369R> {
    public static String[] A01 = {"Xm4oO1fgaoMOjj45N8r00LATVp4gHrYG", "MO5WiyOQHdAIBAUWSCIdsXDipyRYP8jB", "8ZD7midsUGLLHTawsvmUwyHXKE63ocNK", "eXsxAyUW", "", "KTVY2IhXiCn688zdyYvQYy9fTV", "AuZpLEz4ubgydEKdqdaVeIvdhtRZUWrW", "O3ESmZOEeO27LGblO6LyKeoijHa02l1o"};
    public final /* synthetic */ C76379S A00;

    public C8810Su(C76379S c76379s) {
        this.A00 = c76379s;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.AbstractC76068x
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final void A03(C76369R c76369r) {
        int iA00 = c76369r.A00();
        int duration = c76369r.A01();
        int currentPosition = this.A00.A00;
        if (currentPosition > 0 && iA00 == duration) {
            int currentPosition2 = this.A00.A00;
            if (duration > currentPosition2) {
                return;
            }
        }
        int currentPosition3 = iA00 + UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE;
        if (duration < currentPosition3) {
            if (duration == 0) {
                C76379S c76379s = this.A00;
                int currentPosition4 = this.A00.A00;
                c76379s.A0i(currentPosition4);
                return;
            }
            this.A00.A0i(duration);
            return;
        }
        C76379S c76379s2 = this.A00;
        String[] strArr = A01;
        String str = strArr[7];
        String str2 = strArr[0];
        int duration2 = str.charAt(6);
        int currentPosition5 = str2.charAt(6);
        if (duration2 == currentPosition5) {
            throw new RuntimeException();
        }
        String[] strArr2 = A01;
        strArr2[5] = "eYEuq0G9XeIp1YNIhTPdTiyuyz";
        strArr2[3] = "ZD2QUH1g";
        c76379s2.A0i(iA00);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC76068x
    public final Class<C76369R> A01() {
        return C76369R.class;
    }
}
