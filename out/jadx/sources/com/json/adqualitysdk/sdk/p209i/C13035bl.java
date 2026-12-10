package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.applovin.exoplayer2.common.base.Ascii;
import com.fyber.FairBid;
import com.fyber.fairbid.ads.ImpressionData;
import com.fyber.fairbid.ads.Interstitial;
import com.fyber.fairbid.ads.PlacementType;
import com.fyber.fairbid.ads.Rewarded;
import com.fyber.fairbid.ads.ShowOptions;
import com.fyber.fairbid.ads.interstitial.InterstitialListener;
import com.fyber.fairbid.ads.rewarded.RewardedListener;
import com.fyber.fairbid.common.lifecycle.EventStream;
import com.fyber.fairbid.internal.Constants;
import com.fyber.fairbid.mediation.MediationManager;
import com.fyber.fairbid.mediation.abstr.CachedAd;
import com.fyber.fairbid.mediation.abstr.NetworkAdapter;
import com.fyber.fairbid.mediation.adapter.AdapterConfiguration;
import com.fyber.fairbid.mediation.adapter.AdapterPool;
import com.fyber.fairbid.mediation.config.MediationConfig;
import com.fyber.fairbid.sdk.placements.Placement;
import com.fyber.fairbid.sdk.placements.PlacementsHandler;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import io.appmetrica.analytics.BuildConfig;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import okhttp3.internal.http.StatusLine;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.bl */
/* JADX INFO: loaded from: classes7.dex */
public final class C13035bl extends AbstractC13025bb {

    /* JADX INFO: renamed from: ﱡ */
    private static int f97036 = 0;

    /* JADX INFO: renamed from: ﻏ */
    private static int f97037 = 1;

    /* JADX INFO: renamed from: ﻐ */
    private static char[] f97038 = {'9', 'k', 'i', 'i', 'l', 's', 'n', 'Z', '\\', 'f', 'e', 'n', 'n', 'n', 's', 'r', 'k', 'l', 'q', '[', 'T', 173, 181, 168, 170, 184, 174, 158, 162, 170, 166, 168, 173, '@', '~', '|', 'z', '|', 128, 'm', 'q', 129, 'y', 'k', 'U', 164, 165, 171, 161, 155, 139, 143, 167, 169, 172, 174, 165, 146, ' ', 'R', 'b', 'h', 'r', 'l', 'k', 'a', '_', 'o', 'm', '7', 'n', 'l', 'n', 'j', 'i', 's', 'n', 'h', 'g', 'j', 'n', 'Y', 'Z', 'k', 'l', 'r', 'h', 'b', 'R', '9', 's', 'c', 'c', 'q', 'i', 'm', ']', 'Y', 'g', 'c', 'H', 143, 149, 137, 130, 141, 143, 142, 147, 151, 149, 151, 134, 128, 144, 144, 141, 143, 148, 134, 132, 153, 156, 147, 144, 145, 141, 't', 232, 238, 220, 212, 222, 232, 246, 236, 220, 224, 232, 228, 230, 235, 235, 235, 243, 230, 232, 246, 236, '3', 'f', 'l', '^', '[', 'n', 'q', 'k', 'l', 's', 'n', 'l', 'n', 'Y', 'R', 'j', 'j', 'X', '^', 'f', 'b', 'd', 'i', 'i', 'i', 'q', 'd', 'f', 't', 'j', '2', 'l', 's', 'n', 'l', 'n', 'Y', 'R', 'j', 'j', 'Y', '[', 'i', 'i', 'd', 'k', 'm', 'k', 'j', ']', '[', 'g', 'i', 'f', 'l', '^', '[', 'n', 'q', 160, 173, 171, 168, 132, 175, 160, 162, 160, 158, 173, 176, 170, 142, 159, 169, 156, 168, 160, Ascii.MAX, 156, 175, 156, Ascii.MAX, 169, 170, 164, 174, 174, '2', 'k', 'q', 'n', '[', '^', 'l', 'f', 'e', 'V', '^', 'q', 'g', 'e', 'm', 'i', '[', '[', 'j', 'j', 'R', 'Y', 'n', 'l', 'n', 's', '2', 'V', 'W', 'm', 'o', 'n', 'j', 'c', 'k', 'Z', 'R', 'j', 'j', 'R', 'Y', 'n', 'l', 'n', 's', 'l', 'k', 'q', 'n', '[', '^', 'l', 'f', '0', 'R', 'Y', 'n', 'l', 'n', 's', 'l', 'k', 'q', 'n', '[', '^', 'l', 'f', 'e', 'V', '[', 'j', 'h', 'e', 'h', 'n', 'g', 'R', 'R', 'j', '\\', 171, 177, 197, 173, 175, 193, 187, '3', 'f', 'l', 'Z', 'R', 'b', 'h', 'r', 'l', 'k', 'Z', 'Y', 'n', 'j', 'g', 'h', 'n', 's', 'i', 'j', 'n', 'l', 'n', 'p', '3', 'f', 'l', 'b', '^', 'f', 'b', 'd', 'i', 'i', 'i', 'q', 'a', 'W', 'g', 'i', '3', 'f', 'l', 'b', '^', 'f', 'b', 'd', 'i', 'i', 'i', 'q', 's', ']', 'T', 'g', 'i', 'h', 'h', 'k', 'B', 131, 137, 'w', 'o', 'y', 131, 145, 135, 'r', 'v', 142, 142, 300, 290, 261, 293, 282, 290, 301, 290, 301, 300, 299, 286, 301, 295, 258, 301, 286, 300, 299, 286, 295, 286, 301, 'w', 248, 257, 250, 249, 257, 241, 241, 248, 247, 257, 250, 242, '*', 'Q', 'L', 'L', 'N', 'S', 'R', 'O', 160, 166, 161, 160, 167, 168, 163, 163, 163, 154, 155};

    /* JADX INFO: renamed from: ﻛ */
    private static char f97039 = 37914;

    /* JADX INFO: renamed from: ｋ */
    private static char f97040 = 24038;

    /* JADX INFO: renamed from: ﾇ */
    private static char f97041 = 16764;

    /* JADX INFO: renamed from: ﾒ */
    private static char f97042 = 38475;

    public C13035bl(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: 爫 */
    private static String m91453(ImpressionData impressionData) {
        int i3 = f97036 + InterfaceC13347c3.d.b.f99516g;
        f97037 = i3 % 128;
        int i4 = i3 % 2;
        String creativeId = impressionData.getCreativeId();
        if (i4 == 0) {
            int i5 = 26 / 0;
        }
        int i6 = f97037 + 101;
        f97036 = i6 % 128;
        if (i6 % 2 == 0) {
            return creativeId;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﬤ */
    private static String m91454(ImpressionData impressionData) {
        f97036 = (f97037 + 101) % 128;
        String advertiserDomain = impressionData.getAdvertiserDomain();
        int i3 = f97037 + 35;
        f97036 = i3 % 128;
        if (i3 % 2 == 0) {
            return advertiserDomain;
        }
        throw null;
    }

    /* JADX INFO: renamed from: סּ */
    private static String m91455(ImpressionData impressionData) {
        f97036 = (f97037 + 91) % 128;
        String campaignId = impressionData.getCampaignId();
        f97037 = (f97036 + 61) % 128;
        return campaignId;
    }

    /* JADX INFO: renamed from: ﭖ */
    private static String m91456(ImpressionData impressionData) {
        f97036 = (f97037 + 19) % 128;
        String variantId = impressionData.getVariantId();
        f97037 = (f97036 + 13) % 128;
        return variantId;
    }

    /* JADX INFO: renamed from: ﭴ */
    private static MediationManager m91457() {
        int i3 = f97036 + 89;
        f97037 = i3 % 128;
        if (i3 % 2 == 0) {
            MediationManager.Companion.getInstance();
            throw null;
        }
        MediationManager companion = MediationManager.Companion.getInstance();
        f97037 = (f97036 + InterfaceC13347c3.d.b.f99516g) % 128;
        return companion;
    }

    /* JADX INFO: renamed from: ﭴ */
    private static String m91458(ImpressionData impressionData) {
        int i3 = f97037 + 117;
        f97036 = i3 % 128;
        int i4 = i3 % 2;
        String renderingSdkVersion = impressionData.getRenderingSdkVersion();
        if (i4 != 0) {
            int i5 = 69 / 0;
        }
        int i6 = f97037 + 119;
        f97036 = i6 % 128;
        if (i6 % 2 == 0) {
            return renderingSdkVersion;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﭸ */
    private static double m91459(ImpressionData impressionData) {
        double netPayout;
        int i3 = f97037 + 55;
        f97036 = i3 % 128;
        if (i3 % 2 != 0) {
            netPayout = impressionData.getNetPayout();
            int i4 = 22 / 0;
        } else {
            netPayout = impressionData.getNetPayout();
        }
        int i5 = f97037 + 43;
        f97036 = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 33 / 0;
        }
        return netPayout;
    }

    /* JADX INFO: renamed from: ﮉ */
    private static String m91460(ImpressionData impressionData) {
        f97037 = (f97036 + 101) % 128;
        String renderingSdk = impressionData.getRenderingSdk();
        f97036 = (f97037 + 73) % 128;
        return renderingSdk;
    }

    /* JADX INFO: renamed from: ﮌ */
    private static String m91461(ImpressionData impressionData) {
        f97036 = (f97037 + 65) % 128;
        String demandSource = impressionData.getDemandSource();
        int i3 = f97036 + 87;
        f97037 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 86 / 0;
        }
        return demandSource;
    }

    /* JADX INFO: renamed from: ﮌ */
    private static boolean m91462() {
        boolean zAssertStarted;
        int i3 = f97037 + 31;
        f97036 = i3 % 128;
        if (i3 % 2 != 0) {
            zAssertStarted = FairBid.assertStarted();
            int i4 = 40 / 0;
        } else {
            zAssertStarted = FairBid.assertStarted();
        }
        f97036 = (f97037 + 125) % 128;
        return zAssertStarted;
    }

    /* JADX INFO: renamed from: ﮐ */
    static /* synthetic */ String m91463(ImpressionData impressionData) {
        int i3 = f97036 + InterfaceC13347c3.d.b.f99513d;
        f97037 = i3 % 128;
        int i4 = i3 % 2;
        String strM91453 = m91453(impressionData);
        if (i4 == 0) {
            int i5 = 12 / 0;
        }
        int i6 = f97037 + 7;
        f97036 = i6 % 128;
        if (i6 % 2 == 0) {
            return strM91453;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﮐ */
    static /* synthetic */ boolean m91464() {
        int i3 = f97037 + 121;
        f97036 = i3 % 128;
        if (i3 % 2 != 0) {
            m91462();
            throw null;
        }
        boolean zM91462 = m91462();
        f97036 = (f97037 + 99) % 128;
        return zM91462;
    }

    /* JADX INFO: renamed from: ﱟ */
    static /* synthetic */ String m91465(ImpressionData impressionData) {
        f97037 = (f97036 + 35) % 128;
        String strM91454 = m91454(impressionData);
        f97037 = (f97036 + 45) % 128;
        return strM91454;
    }

    /* JADX INFO: renamed from: ﱡ */
    static /* synthetic */ double m91466(ImpressionData impressionData) {
        int i3 = f97037 + BuildConfig.API_LEVEL;
        f97036 = i3 % 128;
        if (i3 % 2 != 0) {
            m91459(impressionData);
            throw null;
        }
        double dM91459 = m91459(impressionData);
        f97037 = (f97036 + 71) % 128;
        return dM91459;
    }

    /* JADX INFO: renamed from: ﱡ */
    static /* synthetic */ MediationManager m91467() {
        f97037 = (f97036 + 1) % 128;
        MediationManager mediationManagerM91457 = m91457();
        int i3 = f97036 + 107;
        f97037 = i3 % 128;
        if (i3 % 2 != 0) {
            return mediationManagerM91457;
        }
        throw null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x008b  */
    /* JADX INFO: renamed from: ﺙ */
    private static Constants.AdType m91468(String str) {
        byte b3 = 0;
        switch (str.hashCode()) {
            case -1372958932:
                if (!str.equals(m91479("\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001", false, new int[]{441, 12, 85, 0}).intern())) {
                    b3 = -1;
                } else {
                    f97036 = (f97037 + 51) % 128;
                    b3 = 2;
                }
                break;
            case 433141802:
                if (!str.equals(m91479("\u0001\u0001\u0001\u0001\u0001\u0000\u0001", false, new int[]{434, 7, 0, 0}).intern())) {
                    b3 = -1;
                } else {
                    f97037 = (f97036 + 21) % 128;
                }
                break;
            case 543046670:
                if (!str.equals(m91478("\uecb5砯얖痘緩톀듸\u1737", 8 - Color.red(0)).intern())) {
                    b3 = -1;
                } else {
                    f97037 = (f97036 + InterfaceC13347c3.d.b.f99513d) % 128;
                    b3 = 3;
                }
                break;
            case 1951953708:
                if (!str.equals(m91478("㜱〹敩ᤍ륈䌤", (ViewConfiguration.getPressedStateDuration() >> 16) + 6).intern())) {
                    b3 = -1;
                } else {
                    b3 = 1;
                }
                break;
            default:
                b3 = -1;
                break;
        }
        if (b3 == 0) {
            return Constants.AdType.UNKNOWN;
        }
        if (b3 == 1) {
            return Constants.AdType.BANNER;
        }
        if (b3 != 2) {
            if (b3 != 3) {
                return null;
            }
            return Constants.AdType.REWARDED;
        }
        Constants.AdType adType = Constants.AdType.INTERSTITIAL;
        int i3 = f97036 + 71;
        f97037 = i3 % 128;
        if (i3 % 2 != 0) {
            return adType;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﺙ */
    static /* synthetic */ String m91469(ImpressionData impressionData) {
        int i3 = f97036 + 67;
        f97037 = i3 % 128;
        int i4 = i3 % 2;
        String strM91455 = m91455(impressionData);
        if (i4 == 0) {
            int i5 = 93 / 0;
        }
        f97036 = (f97037 + 79) % 128;
        return strM91455;
    }

    /* JADX INFO: renamed from: ﻏ */
    private static PlacementType m91470(ImpressionData impressionData) {
        f97036 = (f97037 + 29) % 128;
        PlacementType placementType = impressionData.getPlacementType();
        f97037 = (f97036 + 67) % 128;
        return placementType;
    }

    /* JADX INFO: renamed from: ﻐ */
    static /* synthetic */ PlacementType m91471(ImpressionData impressionData) {
        int i3 = f97037 + 97;
        f97036 = i3 % 128;
        int i4 = i3 % 2;
        PlacementType placementTypeM91470 = m91470(impressionData);
        if (i4 != 0) {
            int i5 = 75 / 0;
        }
        return placementTypeM91470;
    }

    /* JADX INFO: renamed from: ﻐ */
    static /* synthetic */ Constants.AdType m91472(Placement placement) {
        int i3 = f97036 + 113;
        f97037 = i3 % 128;
        int i4 = i3 % 2;
        Constants.AdType adTypeM91475 = m91475(placement);
        if (i4 == 0) {
            int i5 = 33 / 0;
        }
        int i6 = f97036 + 1;
        f97037 = i6 % 128;
        if (i6 % 2 != 0) {
            return adTypeM91475;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static String m91473(FairBid.AdsConfig adsConfig) {
        f97036 = (f97037 + 3) % 128;
        String str = adsConfig.appId;
        int i3 = f97037 + 113;
        f97036 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 84 / 0;
        }
        return str;
    }

    /* JADX INFO: renamed from: ﻛ */
    private static PlacementType m91474(Constants.AdType adType) {
        f97036 = (f97037 + 51) % 128;
        PlacementType placementType = adType.getPlacementType();
        f97036 = (f97037 + 83) % 128;
        return placementType;
    }

    /* JADX INFO: renamed from: ﻛ */
    private static Constants.AdType m91475(Placement placement) {
        int i3 = f97037 + 39;
        f97036 = i3 % 128;
        if (i3 % 2 == 0) {
            return placement.getAdType();
        }
        placement.getAdType();
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ String m91476(FairBid.AdsConfig adsConfig) {
        int i3 = f97037 + 73;
        f97036 = i3 % 128;
        if (i3 % 2 == 0) {
            return m91473(adsConfig);
        }
        m91473(adsConfig);
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ String m91477(ImpressionData impressionData) {
        f97037 = (f97036 + 105) % 128;
        String strM91461 = m91461(impressionData);
        int i3 = f97037 + 55;
        f97036 = i3 % 128;
        if (i3 % 2 == 0) {
            return strM91461;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ */
    private static String m91478(String str, int i3) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13265k.f98996) {
            try {
                char[] cArr2 = new char[cArr.length];
                C13265k.f98995 = 0;
                char[] cArr3 = new char[2];
                while (true) {
                    int i4 = C13265k.f98995;
                    if (i4 < cArr.length) {
                        cArr3[0] = cArr[i4];
                        cArr3[1] = cArr[i4 + 1];
                        int i5 = 58224;
                        for (int i6 = 0; i6 < 16; i6++) {
                            char c3 = cArr3[1];
                            char c4 = cArr3[0];
                            char c5 = (char) (c3 - (((c4 + i5) ^ ((c4 << 4) + f97039)) ^ ((c4 >>> 5) + f97042)));
                            cArr3[1] = c5;
                            cArr3[0] = (char) (c4 - (((c5 >>> 5) + f97041) ^ ((c5 + i5) ^ ((c5 << 4) + f97040))));
                            i5 -= 40503;
                        }
                        int i7 = C13265k.f98995;
                        cArr2[i7] = cArr3[0];
                        cArr2[i7 + 1] = cArr3[1];
                        C13265k.f98995 = i7 + 2;
                    } else {
                        str2 = new String(cArr2, 0, i3);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﻛ */
    private static String m91479(String str, boolean z2, int[] iArr) throws UnsupportedEncodingException {
        String str2;
        Object bytes = str;
        if (str != null) {
            bytes = str.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        synchronized (C13158g.f98230) {
            try {
                int i3 = iArr[0];
                int i4 = iArr[1];
                int i5 = iArr[2];
                int i6 = iArr[3];
                char[] cArr = new char[i4];
                System.arraycopy(f97038, i3, cArr, 0, i4);
                if (bArr != null) {
                    char[] cArr2 = new char[i4];
                    C13158g.f98229 = 0;
                    char c3 = 0;
                    while (true) {
                        int i7 = C13158g.f98229;
                        if (i7 >= i4) {
                            break;
                        }
                        if (bArr[i7] == 1) {
                            cArr2[i7] = (char) (((cArr[i7] << 1) + 1) - c3);
                        } else {
                            cArr2[i7] = (char) ((cArr[i7] << 1) - c3);
                        }
                        c3 = cArr2[i7];
                        C13158g.f98229 = i7 + 1;
                    }
                    cArr = cArr2;
                }
                if (i6 > 0) {
                    char[] cArr3 = new char[i4];
                    System.arraycopy(cArr, 0, cArr3, 0, i4);
                    int i8 = i4 - i6;
                    System.arraycopy(cArr3, 0, cArr, i8, i6);
                    System.arraycopy(cArr3, i6, cArr, 0, i8);
                }
                if (z2) {
                    char[] cArr4 = new char[i4];
                    C13158g.f98229 = 0;
                    while (true) {
                        int i9 = C13158g.f98229;
                        if (i9 >= i4) {
                            break;
                        }
                        cArr4[i9] = cArr[(i4 - i9) - 1];
                        C13158g.f98229 = i9 + 1;
                    }
                    cArr = cArr4;
                }
                if (i5 > 0) {
                    C13158g.f98229 = 0;
                    while (true) {
                        int i10 = C13158g.f98229;
                        if (i10 >= i4) {
                            break;
                        }
                        cArr[i10] = (char) (cArr[i10] - iArr[2]);
                        C13158g.f98229 = i10 + 1;
                    }
                }
                str2 = new String(cArr);
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ void m91480(InterstitialListener interstitialListener) {
        f97037 = (f97036 + 35) % 128;
        m91487(interstitialListener);
        int i3 = f97036 + 123;
        f97037 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ PlacementType m91481(Constants.AdType adType) {
        int i3 = f97037 + 49;
        f97036 = i3 % 128;
        if (i3 % 2 != 0) {
            m91474(adType);
            throw null;
        }
        PlacementType placementTypeM91474 = m91474(adType);
        int i4 = f97036 + InterfaceC13347c3.d.b.f99516g;
        f97037 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 44 / 0;
        }
        return placementTypeM91474;
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ Constants.AdType m91482(String str) {
        int i3 = f97036 + 121;
        f97037 = i3 % 128;
        if (i3 % 2 != 0) {
            return m91468(str);
        }
        m91468(str);
        throw null;
    }

    /* JADX INFO: renamed from: ｋ */
    private static PlacementsHandler m91483(MediationManager mediationManager) {
        f97037 = (f97036 + 99) % 128;
        PlacementsHandler placementsHandler = mediationManager.getPlacementsHandler();
        int i3 = f97036 + 81;
        f97037 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 34 / 0;
        }
        return placementsHandler;
    }

    /* JADX INFO: renamed from: ｋ */
    private static String m91484(FairBid.AdsConfig adsConfig) {
        f97036 = (f97037 + 33) % 128;
        String str = adsConfig.store;
        int i3 = f97036 + 13;
        f97037 = i3 % 128;
        if (i3 % 2 != 0) {
            return str;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ String m91485(ImpressionData impressionData) {
        f97037 = (f97036 + 31) % 128;
        String strM91456 = m91456(impressionData);
        f97037 = (f97036 + 3) % 128;
        return strM91456;
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ String m91486(Placement placement) {
        int i3 = f97037 + 119;
        f97036 = i3 % 128;
        if (i3 % 2 == 0) {
            return m91495(placement);
        }
        m91495(placement);
        throw null;
    }

    /* JADX INFO: renamed from: ｋ */
    private static void m91487(InterstitialListener interstitialListener) {
        int i3 = f97037 + 5;
        f97036 = i3 % 128;
        int i4 = i3 % 2;
        Interstitial.setInterstitialListener(interstitialListener);
        if (i4 != 0) {
            int i5 = 66 / 0;
        }
        int i6 = f97037 + 47;
        f97036 = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 69 / 0;
        }
    }

    /* JADX INFO: renamed from: ｋ */
    private static void m91488(RewardedListener rewardedListener) {
        int i3 = f97036 + 1;
        f97037 = i3 % 128;
        int i4 = i3 % 2;
        Rewarded.setRewardedListener(rewardedListener);
        if (i4 == 0) {
            throw null;
        }
        f97037 = (f97036 + 29) % 128;
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ PlacementsHandler m91489(MediationManager mediationManager) {
        f97037 = (f97036 + InterfaceC13347c3.d.b.f99516g) % 128;
        PlacementsHandler placementsHandlerM91483 = m91483(mediationManager);
        f97036 = (f97037 + 27) % 128;
        return placementsHandlerM91483;
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ String m91490(ImpressionData impressionData) {
        int i3 = f97036 + 87;
        f97037 = i3 % 128;
        int i4 = i3 % 2;
        String strM91458 = m91458(impressionData);
        if (i4 == 0) {
            int i5 = 88 / 0;
        }
        int i6 = f97037 + 39;
        f97036 = i6 % 128;
        if (i6 % 2 == 0) {
            return strM91458;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ */
    private static List<AdapterConfiguration> m91491(MediationConfig mediationConfig) {
        int i3 = f97036 + 19;
        f97037 = i3 % 128;
        int i4 = i3 % 2;
        List<AdapterConfiguration> adapterConfigurations = mediationConfig.getAdapterConfigurations();
        if (i4 == 0) {
            int i5 = 9 / 0;
        }
        return adapterConfigurations;
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ void m91492(RewardedListener rewardedListener) {
        f97036 = (f97037 + 57) % 128;
        m91488(rewardedListener);
        int i3 = f97036 + 65;
        f97037 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    static /* synthetic */ String m91493(FairBid.AdsConfig adsConfig) {
        int i3 = f97036 + 95;
        f97037 = i3 % 128;
        if (i3 % 2 != 0) {
            return m91484(adsConfig);
        }
        m91484(adsConfig);
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ */
    static /* synthetic */ String m91494(ImpressionData impressionData) {
        f97037 = (f97036 + 51) % 128;
        String strM91460 = m91460(impressionData);
        f97036 = (f97037 + 97) % 128;
        return strM91460;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static String m91495(Placement placement) {
        int i3 = f97036 + 23;
        f97037 = i3 % 128;
        if (i3 % 2 == 0) {
            placement.getName();
            throw null;
        }
        String name = placement.getName();
        f97036 = (f97037 + InterfaceC13347c3.d.b.f99513d) % 128;
        return name;
    }

    /* JADX INFO: renamed from: ﾒ */
    static /* synthetic */ List m91496(MediationConfig mediationConfig) {
        f97036 = (f97037 + 67) % 128;
        List<AdapterConfiguration> listM91491 = m91491(mediationConfig);
        int i3 = f97036 + 123;
        f97037 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 74 / 0;
        }
        return listM91491;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﻐ */
    final Map<String, AbstractC13025bb.a> mo91186() {
        HashMap map = new HashMap();
        map.put(m91479("\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000", false, new int[]{100, 27, 41, 0}).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bl.4
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13035bl.m91467();
            }
        });
        map.put(m91479("\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0001", false, new int[]{127, 22, TsExtractor.TS_STREAM_TYPE_HDMV_DTS, 0}).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bl.11
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13035bl.m91481((Constants.AdType) list.get(0));
            }
        });
        map.put(m91479("\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0001", false, new int[]{149, 30, 0, 0}).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bl.15
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13035bl.m91471((ImpressionData) list.get(0));
            }
        });
        map.put(m91479("\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000", false, new int[]{179, 29, 0, 22}).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bl.16
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13035bl.m91494((ImpressionData) list.get(0));
            }
        });
        map.put(m91478("ᣦ胛茠\ud923睞咔싑\ue94b\ua95a\ue221\ufb08⛶鬾禑᩼⌟껱巓\uf810㾁ᯐ라굾樎菮抯ఔ唿ꌐ䫒阆嚐脎ⳓ傑㷴", 36 - (ViewConfiguration.getTapTimeout() >> 16)).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bl.20
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13035bl.m91490((ImpressionData) list.get(0));
            }
        });
        map.put(m91479((String) null, true, new int[]{208, 29, 59, 8}).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bl.18
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13035bl.m91477((ImpressionData) list.get(0));
            }
        });
        map.put(m91479("\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0000", true, new int[]{237, 26, 0, 8}).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bl.19
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13035bl.m91485((ImpressionData) list.get(0));
            }
        });
        map.put(m91478("ᣦ胛茠\ud923睞咔싑\ue94b\ua95a\ue221\ufb08⛶鬾禑᩼⌟ᴠ粤⇫ㆇ旃שᡙ뾺婀\ue796", 26 - View.resolveSizeAndState(0, 0, 0)).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bl.17
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return Double.valueOf(C13035bl.m91466((ImpressionData) list.get(0)));
            }
        });
        map.put(m91479("\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000", true, new int[]{263, 27, 0, 0}).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bl.21
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13035bl.m91463((ImpressionData) list.get(0));
            }
        });
        map.put(m91478("ᣦ胛茠\ud923睞咔싑\ue94b\ua95a\ue221\ufb08⛶鬾禑᩼⌟ⱬ鳝︵Ⲑ阆嚐ݼ䃴醥뛀皣쌚࿄ˋ妛\uabfb뢸\uf044", 34 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bl.3
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13035bl.m91465((ImpressionData) list.get(0));
            }
        });
        map.put(m91479("\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0001", true, new int[]{290, 27, 0, 15}).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bl.2
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13035bl.m91469((ImpressionData) list.get(0));
            }
        });
        map.put(m91479("\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000", true, new int[]{317, 8, 85, 0}).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bl.1
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13035bl.m91476((FairBid.AdsConfig) list.get(0));
            }
        });
        map.put(m91478("ᣦ胛\udb63⽃銞彜싑\ue94b", 8 - TextUtils.indexOf("", "", 0, 0)).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bl.5
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13035bl.m91493((FairBid.AdsConfig) list.get(0));
            }
        });
        map.put(m91479("\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001", false, new int[]{325, 24, 0, 0}).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bl.9
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13035bl.m91496((MediationConfig) list.get(0));
            }
        });
        map.put(m91478("ᣦ胛ꦀ﹕躑⃕ⴲ䴙\udc2b\udfa8塮躙ﰠ볊ꡤ禡\ue120뷱", (-16777198) - Color.rgb(0, 0, 0)).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bl.10
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13035bl.m91472((Placement) list.get(0));
            }
        });
        map.put(m91479("\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0000", false, new int[]{349, 16, 0, 0}).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bl.7
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13035bl.m91486((Placement) list.get(0));
            }
        });
        map.put(m91479("\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001", false, new int[]{365, 20, 0, 0}).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bl.8
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13035bl.m91489((MediationManager) list.get(0));
            }
        });
        map.put(m91479("\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000", false, new int[]{385, 13, 29, 0}).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bl.6
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13035bl.m91482((String) list.get(0));
            }
        });
        map.put(m91479((String) null, true, new int[]{398, 23, 185, 18}).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bl.13
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                C13035bl.m91480((InterstitialListener) list.get(0));
                return null;
            }
        });
        map.put(m91478("醥뛀\udbee⁸秆憣ㅰᜭᯐ라璓\uedeb亗ࡃ疞뼃䅥⒃ᬂ㈸", 19 - (ViewConfiguration.getLongPressTimeout() >> 16)).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bl.12
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                C13035bl.m91492((RewardedListener) list.get(0));
                return null;
            }
        });
        map.put(m91479("\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001", false, new int[]{StatusLine.HTTP_MISDIRECTED_REQUEST, 13, 142, 0}).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bl.14
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return Boolean.valueOf(C13035bl.m91464());
            }
        });
        f97036 = (f97037 + 17) % 128;
        return map;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:12:0x0067  */
    /* JADX WARN: Code duplicated, block: B:79:0x028b  */
    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﾇ */
    public final Class mo91187(String str) {
        byte b3;
        switch (str.hashCode()) {
            case -2041833493:
                if (!str.equals(m91479("\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001", false, new int[]{58, 11, 0, 0}).intern())) {
                    b3 = -1;
                } else {
                    int i3 = f97036 + 31;
                    f97037 = i3 % 128;
                    b3 = i3 % 2 != 0 ? Ascii.DLE : (byte) 67;
                }
                break;
            case -1598046662:
                if (!str.equals(m91478("␃羗瓢쁽᩼⌟\ufb08⛶㭮ꁹ傑㷴㣤蓣\u0cfaꫤ", 15 - (ViewConfiguration.getScrollBarSize() >> 8)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 4;
                }
                break;
            case -1115843213:
                b3 = 9;
                if (!str.equals(m91478("좻\ue73e烰鿀\u07b2麃脎ⳓ傑㷴꺿ᅯ剏ﰽ", 15 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    int i4 = (f97036 + 49) % 128;
                    f97037 = i4;
                    f97036 = (i4 + 87) % 128;
                }
                break;
            case -847426041:
                if (!str.equals(m91479("\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001", true, new int[]{69, 20, 0, 0}).intern())) {
                    b3 = -1;
                } else {
                    b3 = 17;
                }
                break;
            case -498060603:
                if (!str.equals(m91478("\ue628ᤅ椙鋽而司\uf810㾁궦荛", 9 - (KeyEvent.getMaxKeyCode() >> 16)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 6;
                }
                break;
            case -368841467:
                if (!str.equals(m91478("썸㬤衡\ue48f䩰盡ﰠ볊", 8 - TextUtils.indexOf("", "", 0, 0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52490SO;
                }
                break;
            case -174936018:
                if (!str.equals(m91478("ᒽ\uf4d8\ue4ee껌톺㰪䩰盡", TextUtils.lastIndexOf("", '0', 0) + 9).intern())) {
                    b3 = -1;
                } else {
                    f97037 = (f97036 + 71) % 128;
                    b3 = Ascii.f52482FF;
                }
                break;
            case 99044255:
                if (!str.equals(m91479("\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0000", false, new int[]{20, 13, 68, 7}).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52493VT;
                }
                break;
            case 438795617:
                if (!str.equals(m91479("\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001", true, new int[]{44, 14, 57, 0}).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52489SI;
                }
                break;
            case 578208537:
                if (!str.equals(m91478("꿑췯ϣ\ue812퓲㹰빅ㆅ", 8 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    f97036 = (f97037 + 67) % 128;
                }
                break;
            case 769047372:
                if (str.equals(m91478("\ue09a䔹疞뼃覴װݼ䃴ݼ䃴㵃㰋", 11 - ImageFormat.getBitsPerPixel(0)).intern())) {
                    b3 = 10;
                } else {
                    b3 = -1;
                }
                break;
            case 806552769:
                if (str.equals(m91479("\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001", true, new int[]{33, 11, 14, 0}).intern())) {
                    b3 = Ascii.f52480CR;
                } else {
                    b3 = -1;
                }
                break;
            case 1062384924:
                if (!str.equals(m91478("\ue628ᤅ椙鋽而司\uf810㾁뽤ɵ켐יִ翟辡ݒ녈ᬂ㈸", 18 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    f97037 = (f97036 + 15) % 128;
                    b3 = 5;
                }
                break;
            case 1212533506:
                if (!str.equals(m91478("ᒽ\uf4d8\ue4ee껌톺㰪䩰盡됩뛇㈘瓞\uf810㾁阆嚐", TextUtils.indexOf("", "", 0) + 16).intern())) {
                    b3 = -1;
                } else {
                    b3 = 8;
                }
                break;
            case 1297340448:
                if (!str.equals(m91479("\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001", true, new int[]{0, 20, 0, 0}).intern())) {
                    b3 = -1;
                } else {
                    int i5 = f97036 + 57;
                    f97037 = i5 % 128;
                    b3 = i5 % 2 != 0 ? (byte) 7 : Ascii.f52483FS;
                }
                break;
            case 1775008410:
                if (!str.equals(m91479("\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000", true, new int[]{89, 11, 0, 8}).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DC2;
                }
                break;
            case 1884304309:
                if (!str.equals(m91478("␃羗瓢쁽᩼⌟\ufb08⛶䃞珻絹蓄ぐꎯ阆嚐", Color.rgb(0, 0, 0) + 16777232).intern())) {
                    b3 = -1;
                } else {
                    int i6 = f97037 + 69;
                    f97036 = i6 % 128;
                    b3 = i6 % 2 == 0 ? (byte) 1 : (byte) 0;
                }
                break;
            case 1955869213:
                if (!str.equals(m91478("ﰠ볊ꡤ禡\ue120뷱", TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 7).intern())) {
                    b3 = -1;
                } else {
                    int i7 = f97037 + 23;
                    f97036 = i7 % 128;
                    if (i7 % 2 == 0) {
                        b3 = 2;
                    } else {
                        b3 = 4;
                    }
                }
                break;
            case 1969669106:
                if (!str.equals(m91478("ﰠ볊敁Ꭰ傑㷴㣤蓣\u0cfaꫤ", TextUtils.indexOf((CharSequence) "", '0', 0) + 10).intern())) {
                    b3 = -1;
                } else {
                    f97036 = (f97037 + 51) % 128;
                    b3 = 3;
                }
                break;
            default:
                b3 = -1;
                break;
        }
        switch (b3) {
            case 0:
                return FairBid.class;
            case 1:
                return MediationManager.class;
            case 2:
                return Constants.AdType.class;
            case 3:
                return FairBid.AdsConfig.class;
            case 4:
                return MediationConfig.class;
            case 5:
                return PlacementsHandler.class;
            case 6:
                return Placement.class;
            case 7:
                return InterstitialListener.class;
            case 8:
                return RewardedListener.class;
            case 9:
                return ImpressionData.class;
            case 10:
                return Interstitial.class;
            case 11:
                return PlacementType.class;
            case 12:
                return Rewarded.class;
            case 13:
                return ShowOptions.class;
            case 14:
                return CachedAd.class;
            case 15:
                return NetworkAdapter.class;
            case 16:
                return AdapterPool.class;
            case 17:
                return AdapterConfiguration.class;
            case 18:
                return EventStream.class;
            default:
                return null;
        }
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﾇ */
    public final String mo91188() {
        f97037 = (f97036 + 17) % 128;
        try {
            try {
                String str = (String) FairBid.class.getDeclaredField(m91478("\ufadf㥏굊ṽ溇᥈灱溺嬢ัꀜﰾ", 10 - ImageFormat.getBitsPerPixel(0)).intern()).get(null);
                f97036 = (f97037 + 5) % 128;
                return str;
            } catch (Exception unused) {
                return C13203hr.m92755().m92757().m92851(FairBid.class, m91478("ᦈ摬\uabfd᪽柘\ue4e6ẉ㷏ﶝ峦\uabfd᪽柘\ue4e6ẉ㷏ﶝ峦\uabfd᪽柘\ue4e6\ue13e덭", 23 - Gravity.getAbsoluteGravity(0, 0)).intern());
            }
        } catch (Exception unused2) {
            return null;
        }
    }
}
