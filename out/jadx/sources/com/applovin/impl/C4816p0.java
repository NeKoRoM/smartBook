package com.applovin.impl;

import com.amazon.device.ads.DTBAdSize;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.p0 */
/* JADX INFO: loaded from: classes5.dex */
public class C4816p0 {

    /* JADX INFO: renamed from: a */
    private final String f57322a;

    /* JADX INFO: renamed from: b */
    private final DTBAdSize f57323b;

    /* JADX INFO: renamed from: com.applovin.impl.p0$a */
    /* JADX INFO: loaded from: classes.dex */
    private enum a {
        VIDEO,
        DISPLAY,
        INTERSTITIAL
    }

    public C4816p0(String str, JSONObject jSONObject, MaxAdFormat maxAdFormat) {
        this.f57322a = str;
        this.f57323b = m50623a(JsonUtils.getInt(jSONObject, "type", m50624a(maxAdFormat).ordinal()), maxAdFormat, str);
    }

    /* JADX INFO: renamed from: a */
    private DTBAdSize m50623a(int i3, MaxAdFormat maxAdFormat, String str) {
        try {
            if (a.VIDEO.ordinal() == i3) {
                return new DTBAdSize.DTBVideo(320, 480, str);
            }
            if (a.DISPLAY.ordinal() == i3) {
                return new DTBAdSize(maxAdFormat.getSize().getWidth(), maxAdFormat.getSize().getHeight(), str);
            }
            if (a.INTERSTITIAL.ordinal() == i3) {
                return new DTBAdSize.DTBInterstitialAdSize(str);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private a m50624a(MaxAdFormat maxAdFormat) {
        return maxAdFormat.isAdViewAd() ? a.DISPLAY : a.INTERSTITIAL;
    }

    /* JADX INFO: renamed from: a */
    public DTBAdSize m50625a() {
        return this.f57323b;
    }
}
