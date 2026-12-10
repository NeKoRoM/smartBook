package com.applovin.impl;

import com.amazon.device.ads.AdError;
import com.amazon.device.ads.DTBAdCallback;
import com.amazon.device.ads.DTBAdRequest;
import com.amazon.device.ads.DTBAdResponse;
import com.amazon.device.ads.DTBAdSize;
import com.applovin.mediation.MaxAdFormat;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.o0 */
/* JADX INFO: loaded from: classes3.dex */
public class C4779o0 implements DTBAdCallback {

    /* JADX INFO: renamed from: a */
    private final MaxAdFormat f57045a;

    /* JADX INFO: renamed from: b */
    private final a f57046b;

    /* JADX INFO: renamed from: c */
    private DTBAdRequest f57047c;

    /* JADX INFO: renamed from: com.applovin.impl.o0$a */
    /* JADX INFO: loaded from: classes6.dex */
    public interface a {
        void onAdLoadFailed(AdError adError, MaxAdFormat maxAdFormat);

        void onAdResponseLoaded(DTBAdResponse dTBAdResponse, MaxAdFormat maxAdFormat);
    }

    public C4779o0(C4816p0 c4816p0, MaxAdFormat maxAdFormat, a aVar) {
        this(Arrays.asList(c4816p0.m50625a()), maxAdFormat, aVar);
    }

    public C4779o0(List list, MaxAdFormat maxAdFormat, a aVar) {
        this.f57045a = maxAdFormat;
        this.f57046b = aVar;
        try {
            DTBAdSize[] dTBAdSizeArr = new DTBAdSize[list.size()];
            for (int i3 = 0; i3 < list.size(); i3++) {
                Object obj = list.get(i3);
                if (obj instanceof DTBAdSize) {
                    dTBAdSizeArr[i3] = (DTBAdSize) obj;
                }
            }
            DTBAdRequest dTBAdRequest = new DTBAdRequest();
            this.f57047c = dTBAdRequest;
            dTBAdRequest.setSizes(dTBAdSizeArr);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m50337a() {
        DTBAdRequest dTBAdRequest = this.f57047c;
        if (dTBAdRequest == null) {
            this.f57046b.onAdLoadFailed(null, this.f57045a);
        } else {
            dTBAdRequest.loadAd(this);
        }
    }

    public void onFailure(AdError adError) {
        this.f57046b.onAdLoadFailed(adError, this.f57045a);
    }

    public void onSuccess(DTBAdResponse dTBAdResponse) {
        this.f57046b.onAdResponseLoaded(dTBAdResponse, this.f57045a);
    }
}
