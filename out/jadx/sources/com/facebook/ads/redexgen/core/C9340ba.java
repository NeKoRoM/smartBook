package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.AdError;
import com.facebook.ads.InterfaceC7041Ad;
import com.facebook.ads.RewardedVideoAd;
import com.facebook.ads.RewardedVideoAdListener;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ba */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9340ba extends AbstractC71210q {
    public static byte[] A01;
    public final /* synthetic */ C9338bY A00;

    static {
        A01();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 43);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{9, Ascii.CAN, 1, 36, 40, 41, 51, 53, 40, 43, 43, 34, 53, 103, 46, 52, 103, 41, 50, 43, 43};
    }

    public C9340ba(C9338bY c9338bY) {
        this.A00 = c9338bY;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC71210q
    public final void A06() {
        this.A00.A08.onRewardServerFailed();
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC71210q
    public final void A07() {
        this.A00.A08.onRewardServerSuccess();
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC71210q
    public final void A08() {
        if (this.A00.A03 == null) {
            this.A00.A08.onRewardedVideoCompleted();
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC71210q
    public final void A09() {
        if (this.A00.A03 == null) {
            this.A00.A08.onRewardedVideoActivityDestroyed();
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC71210q
    public final void A0A() {
        if (this.A00.A03 != null) {
            C743961 c743961 = (C743961) this.A00.A03.buildShowAdConfig();
            c743961.A02(System.currentTimeMillis() - this.A00.A02);
            this.A00.A03.show(c743961.build());
            return;
        }
        this.A00.A08.onRewardedVideoClosed();
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC71210q
    public final void A0C() {
        this.A00.A07.A0E().A35();
        this.A00.A08.onAdClicked(this.A00.A09.A6E());
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC71210q
    public final void A0D() {
        this.A00.A08.onLoggingImpression(this.A00.A09.A6E());
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC71210q
    public final void A0F(InterfaceC71200p interfaceC71200p) {
        if (this.A00.A05 == null) {
            this.A00.A07.A07().AA0(A00(0, 3, 67), AbstractC75628E.A0N, new C75638F(A00(3, 18, 108)));
            return;
        }
        AbstractC9383cH abstractC9383cH = (AbstractC9383cH) interfaceC71200p;
        if (this.A00.A09.A03 != null) {
            abstractC9383cH.A02(this.A00.A09.A03);
        }
        this.A00.A09.A00 = abstractC9383cH.A0G();
        this.A00.A06 = true;
        this.A00.A04 = this.A00.A05.A0H();
        if (this.A00.A04 != null) {
            int iA1N = 0;
            if (!this.A00.A04.A15()) {
                iA1N = ((AbstractC9379cD) this.A00.A04).A1N();
            }
            if (iA1N > 0) {
                C8326L6 c8326l6 = new C8326L6();
                if (c8326l6.A09(this.A00.A07, this.A00.A09.A06, iA1N)) {
                    c8326l6.A08(this.A00.A07, true);
                    this.A00.A03 = c8326l6.A07(this.A00.A07, this.A00.A09.A0D, this.A00.A09.A06);
                } else {
                    c8326l6.A08(this.A00.A07, false);
                }
            }
        }
        if (this.A00.A03 != null) {
            ((AbstractC9379cD) this.A00.A04).A1Z(true);
            RewardedVideoAd.RewardedVideoLoadAdConfig loadAdConfig = this.A00.A03.buildLoadAdConfig().withFailOnCacheFailureEnabled(true).withRewardData(this.A00.A04.A0W()).withAdExperience(this.A00.A09.A02).withAdListener(new RewardedVideoAdListener() { // from class: com.facebook.ads.redexgen.X.24
                @Override // com.facebook.ads.AdListener
                public final void onAdClicked(InterfaceC7041Ad interfaceC7041Ad) {
                }

                @Override // com.facebook.ads.AdListener
                public final void onAdLoaded(InterfaceC7041Ad interfaceC7041Ad) {
                    this.A00.A00.A08.onAdLoaded(this.A00.A00.A09.A6E());
                }

                @Override // com.facebook.ads.AdListener
                public final void onError(InterfaceC7041Ad interfaceC7041Ad, AdError adError) {
                    this.A00.A00.A03 = null;
                    ((AbstractC9379cD) this.A00.A00.A04).A1Z(false);
                    this.A00.A00.A08.onAdLoaded(this.A00.A00.A09.A6E());
                }

                @Override // com.facebook.ads.AdListener
                public final void onLoggingImpression(InterfaceC7041Ad interfaceC7041Ad) {
                }

                @Override // com.facebook.ads.RewardedVideoAdListener
                public final void onRewardedVideoClosed() {
                    this.A00.A00.A08.onRewardedVideoClosed();
                }

                @Override // com.facebook.ads.RewardedVideoAdListener
                public final void onRewardedVideoCompleted() {
                    this.A00.A00.A08.onRewardedVideoCompleted();
                }
            }).build();
            this.A00.A03.loadAd(loadAdConfig);
            return;
        }
        this.A00.A08.onAdLoaded(this.A00.A09.A6E());
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC71210q
    public final void A0G(C8242Jg c8242Jg) {
        this.A00.A0D(true);
        this.A00.A09.A0B.A0E().A38(C8376Lu.A01(this.A00.A01), c8242Jg.A03().getErrorCode(), c8242Jg.A04());
        this.A00.A08.onError(this.A00.A09.A6E(), AbstractC8328L8.A00(c8242Jg));
    }
}
