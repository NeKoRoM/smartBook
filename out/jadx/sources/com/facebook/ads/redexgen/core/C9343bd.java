package com.facebook.ads.redexgen.core;

import android.view.View;
import com.facebook.ads.AdError;
import com.facebook.ads.InterfaceC7041Ad;
import com.facebook.ads.InterstitialAd;
import com.facebook.ads.InterstitialAdExtendedListener;
import com.facebook.ads.InterstitialAdListener;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bd */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9343bd extends AbstractC71210q {
    public static byte[] A01;
    public static String[] A02 = {"swComlxz6aoGHqKS8LOj1g5iAOstdInC", "iLoXwxITRpbgZFbT1koR1uJW4vvDXY2W", "MpkXHfR6HdYIg9t449R", "HQI6v11U6roDlbOuDHGyMjhCWVrAbgmk", "qsbQ14vrFuO8q1N0nwgFIOsRNgh3HWyt", "NXqrvE65RyYHWICx", "E9yzS8MfEszoKvwo", "osh9YHk0bwFUuMRHqHbnPk"};
    public final /* synthetic */ C9341bb A00;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 98);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{97, 112, 105, 47, 35, 34, 56, 62, 35, 32, 32, 41, 62, 108, 37, Utf8.REPLACEMENT_BYTE, 108, 34, 57, 32, 32};
    }

    static {
        A01();
    }

    public C9343bd(C9341bb c9341bb) {
        this.A00 = c9341bb;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC71210q
    public final void A02() {
        if (this.A00.A01 == null) {
            this.A00.A04 = false;
            this.A00.A07.onInterstitialActivityDestroyed();
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC71210q
    public final void A04() {
        if (this.A00.A01 != null) {
            this.A00.A01.show();
            return;
        }
        this.A00.A04 = false;
        if (this.A00.A03 != null && C8187Im.A22(this.A00.A06)) {
            this.A00.A03.A0R(new C9344be(this));
            this.A00.A03.A0M();
            this.A00.A03.A0J();
            this.A00.A03 = null;
        }
        this.A00.A07.onInterstitialDismissed(this.A00.A08.A6E());
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC71210q
    public final void A05() {
        this.A00.A07.onInterstitialDisplayed(this.A00.A08.A6E());
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC71210q
    public final void A06() {
        this.A00.A07.onRewardedAdServerFailed();
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC71210q
    public final void A07() {
        this.A00.A07.onRewardedAdServerSucceeded();
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC71210q
    public final void A08() {
        this.A00.A07.onRewardedAdCompleted();
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC71210q
    public final void A0C() {
        this.A00.A06.A0E().A35();
        this.A00.A07.onAdClicked(this.A00.A08.A6E());
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC71210q
    public final void A0D() {
        this.A00.A07.onLoggingImpression(this.A00.A08.A6E());
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC71210q
    public final void A0E(View view) {
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC71210q
    public final void A0F(InterfaceC71200p interfaceC71200p) {
        if (this.A00.A03 != null) {
            this.A00.A05 = true;
            this.A00.A02 = this.A00.A03.A0H();
            if (!(this.A00.A02 instanceof AbstractC9379cD)) {
                InterstitialAdExtendedListener interstitialAdExtendedListener = this.A00.A07;
                String[] strArr = A02;
                if (strArr[0].charAt(8) == strArr[3].charAt(8)) {
                    String[] strArr2 = A02;
                    strArr2[6] = "JHAXxmwzHKs3NajX";
                    strArr2[5] = "FHZeNyejFCAXh3Vz";
                    interstitialAdExtendedListener.onAdLoaded(this.A00.A08.A6E());
                    return;
                }
            } else {
                final AbstractC9379cD abstractC9379cD = (AbstractC9379cD) this.A00.A02;
                if (abstractC9379cD.A1N() > 0) {
                    C8326L6 c8326l6 = new C8326L6();
                    if (c8326l6.A09(this.A00.A06, this.A00.A08.A08(), abstractC9379cD.A1N())) {
                        c8326l6.A08(this.A00.A06, true);
                        this.A00.A01 = c8326l6.A06(this.A00.A06, this.A00.A08.A0A(), this.A00.A08.A08());
                    } else {
                        C9341bb c9341bb = this.A00;
                        if (A02[1].charAt(2) != 'w') {
                            A02[7] = "alFbtn3b1";
                            c8326l6.A08(c9341bb.A06, false);
                        } else {
                            String[] strArr3 = A02;
                            strArr3[6] = "OkLAbmcEeyte5Vfo";
                            strArr3[5] = "zgaU15rF2mVDrexS";
                            c8326l6.A08(c9341bb.A06, false);
                        }
                    }
                }
                C9341bb c9341bb2 = this.A00;
                if (A02[1].charAt(2) != 'w') {
                    A02[1] = "23I4hcZMgJ395X2lYna8PMjzW0ozt3hz";
                    if (c9341bb2.A01 != null) {
                        abstractC9379cD.A1Z(true);
                        InterstitialAd.InterstitialLoadAdConfig loadAdConfig = this.A00.A01.buildLoadAdConfig().withAdListener(new InterstitialAdListener() { // from class: com.facebook.ads.redexgen.X.23
                            @Override // com.facebook.ads.AdListener
                            public final void onAdClicked(InterfaceC7041Ad interfaceC7041Ad) {
                            }

                            @Override // com.facebook.ads.AdListener
                            public final void onAdLoaded(InterfaceC7041Ad interfaceC7041Ad) {
                                this.A01.A00.A07.onAdLoaded(this.A01.A00.A08.A6E());
                            }

                            @Override // com.facebook.ads.AdListener
                            public final void onError(InterfaceC7041Ad interfaceC7041Ad, AdError adError) {
                                this.A01.A00.A01 = null;
                                abstractC9379cD.A1Z(false);
                                this.A01.A00.A07.onAdLoaded(this.A01.A00.A08.A6E());
                            }

                            @Override // com.facebook.ads.InterstitialAdListener
                            public final void onInterstitialDismissed(InterfaceC7041Ad interfaceC7041Ad) {
                                this.A01.A00.A04 = false;
                                if (this.A01.A00.A03 != null) {
                                    this.A01.A00.A03.A0R(new C9345bf(this));
                                    this.A01.A00.A03.A0M();
                                    this.A01.A00.A03.A0J();
                                    this.A01.A00.A03 = null;
                                }
                                this.A01.A00.A07.onInterstitialDismissed(this.A01.A00.A08.A6E());
                            }

                            @Override // com.facebook.ads.InterstitialAdListener
                            public final void onInterstitialDisplayed(InterfaceC7041Ad interfaceC7041Ad) {
                            }

                            @Override // com.facebook.ads.AdListener
                            public final void onLoggingImpression(InterfaceC7041Ad interfaceC7041Ad) {
                            }
                        }).withCacheFlags(this.A00.A08.A0B()).withRewardData(this.A00.A08.A03()).build();
                        this.A00.A01.loadAd(loadAdConfig);
                        return;
                    }
                    C9341bb c9341bb3 = this.A00;
                    String[] strArr4 = A02;
                    if (strArr4[0].charAt(8) != strArr4[3].charAt(8)) {
                        c9341bb3.A07.onAdLoaded(this.A00.A08.A6E());
                        return;
                    } else {
                        A02[2] = "joZPUUFug9Ts";
                        c9341bb3.A07.onAdLoaded(this.A00.A08.A6E());
                        return;
                    }
                }
            }
            throw new RuntimeException();
        }
        this.A00.A06.A07().AA0(A00(0, 3, 98), AbstractC75628E.A0N, new C75638F(A00(3, 18, 46)));
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC71210q
    public final void A0G(C8242Jg c8242Jg) {
        this.A00.A06.A0E().A38(C8376Lu.A01(this.A00.A00), c8242Jg.A03().getErrorCode(), c8242Jg.A04());
        this.A00.A07.onError(this.A00.A08.A6E(), AbstractC8328L8.A00(c8242Jg));
    }
}
