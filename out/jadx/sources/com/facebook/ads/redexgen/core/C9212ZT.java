package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.api.BuildConfigApi;
import com.facebook.ads.internal.bridge.fbsdk.FBLoginASID;
import com.facebook.ads.internal.bridge.gms.AdvertisingId;
import com.facebook.ads.internal.settings.AdInternalSettings;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ZT */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9212ZT implements InterfaceC75367o {
    public static byte[] A01;
    public final C75317j A00;

    static {
        A01();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 57);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-20, Ascii.f52481EM, Ascii.f52489SI, Ascii.f52484GS, Ascii.SUB, Ascii.DC4, Ascii.f52489SI};
    }

    public C9212ZT(C75317j c75317j) {
        this.A00 = c75317j;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC75367o
    public final String A6c() {
        return null;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC75367o
    public final String A7R() {
        return AbstractC8275KE.A02(this.A00);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC75367o
    public final String A7S() {
        return FBLoginASID.getFBLoginASID();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC75367o
    public final String A7n() {
        return AdInternalSettings.getMediationService();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC75367o
    public final String A7t() {
        return null;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC75367o
    public final InterfaceC75357n A8D() {
        AdvertisingId advertisingIdInfoDirectly = AdvertisingId.getAdvertisingIdInfoDirectly(this.A00);
        if (advertisingIdInfoDirectly == null) {
            return null;
        }
        return new C9213ZU(this, advertisingIdInfoDirectly);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC75367o
    public final String A8d() {
        return AdInternalSettings.getUrlPrefix();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC75367o
    public final String A8f() {
        return A00(0, 7, IronSourceConstants.FIRST_INSTANCE_RESULT);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC75367o
    public final String A8g() {
        return BuildConfigApi.getVersionName(this.A00);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC75367o
    public final boolean A9O() {
        return BuildConfigApi.isDebug();
    }
}
