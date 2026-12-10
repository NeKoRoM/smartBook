package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.media.AudioTrack;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import com.monetization.ads.base.model.reward.RewardData;
import com.yandex.mobile.ads.banner.BannerAdEventListener;
import com.yandex.mobile.ads.banner.BannerAdView;
import com.yandex.mobile.ads.common.AdActivity;
import com.yandex.mobile.ads.common.AdInfo;
import com.yandex.mobile.ads.common.AdRequest;
import com.yandex.mobile.ads.common.AdType;
import com.yandex.mobile.ads.common.ImpressionData;
import com.yandex.mobile.ads.common.MobileAds;
import com.yandex.mobile.ads.common.VideoController;
import com.yandex.mobile.ads.common.VideoEventListener;
import com.yandex.mobile.ads.interstitial.InterstitialAd;
import com.yandex.mobile.ads.interstitial.InterstitialAdEventListener;
import com.yandex.mobile.ads.rewarded.Reward;
import com.yandex.mobile.ads.rewarded.RewardedAd;
import com.yandex.mobile.ads.rewarded.RewardedAdEventListener;
import com.yandex.mobile.ads.video.playback.VideoAdPlaybackListener;
import com.yandex.mobile.ads.video.playback.model.MediaFile;
import com.yandex.mobile.ads.video.playback.model.VideoAd;
import io.appmetrica.analytics.BuildConfig;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import okhttp3.internal.p420ws.WebSocketProtocol;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.cf */
/* JADX INFO: loaded from: classes12.dex */
public final class C13056cf extends AbstractC13025bb {

    /* JADX INFO: renamed from: ﱡ */
    private static int f97438 = 0;

    /* JADX INFO: renamed from: ﺙ */
    private static int f97439 = 1;

    /* JADX INFO: renamed from: ﻐ */
    private static char[] f97440 = {'m', 211, 210, 207, 182, 182, 182, 193, 218, 210, 163, 171, 134, 161, '~', 172, 'u', 252, 261, 261, 277, 285, 279, 278, 285, '2', 'j', 't', 'f', '\\', 'R', '$', '[', 'n', 'q', 'k', 'l', 's', 'n', 'l', 'n', 'Y', 'R', 'j', 'j', '7', 'h', 'e', 'j', 'h', 'S', 'R', 'k', '`', 'r', 234, 239, 206, 212, 238, 232, 234, 229, 239, 212, 206, 239, 233, 230, 235, 233, 202, 200, 227, 236, 209, 201, 226, 232, 239, 234, 236, 209, 185, 210, 232, 239, 234, 236, 218, 211, 222, 224, 232, 239, 'i', 220, 227, 225, 231, 214, 214, 235, 238, 240, 237, 234, 233, 229, 232, 222, 222, 209, 178, 226, 213, 222, 213, 228, 227, 217, 188, 228, 222, 213, 230, 181, 212, 177, 226, 213, '{', 265, 287, 282, 281, 288, 289, 284, 284, 284, 275, 276, 260, 256, '@', 'q', 'z', 138, 134, 142, '}', 'w', 139, 144, 137, 134, 134, 136, Ascii.MAX, 'x', 139, 137, 134, 136, 129, 129, 'o', '2', 'h', 'j', 'W', 'S', 'e', 'f', 'd', 'Y', 178, 159, 174, 193, 174, 145, 177, 191, 174, 196, 'S', 153, 161, 177, 174, 164, 159, 149, 157, 175, 169, 'w', 239, 237, 243, 243, 219, 230, 245, 226, 236, 133, 258, 252, 257, 256, 256, 241, 240, 252, 251, 260, 260, 260, 265, 264, 257, 258, 265, 262, 241, '3', 'f', 'l', 'c', '[', 'n', 'l', 'i', 'k', '\\', 'f', 't', 'j', '+', 'e', 'l', 'f', 'k', 'j', 'j', '[', 'V', 'R', 'X', 'j', 'd', 'f', '7', 'i', 'k', 'r', 'l', 'l', '[', 'Q', 'g', 'n', 'i', 'k', 'Y', 'R', 'T', ']', 'm', 'i', 'q', '`', 'Z', 'n', 's', 'l'};

    /* JADX INFO: renamed from: ｋ */
    private static boolean f97442 = true;

    /* JADX INFO: renamed from: ﻛ */
    private static boolean f97441 = true;

    /* JADX INFO: renamed from: ﾒ */
    private static int f97444 = 41;

    /* JADX INFO: renamed from: ﾇ */
    private static char[] f97443 = {140, 152, 150, 'W', 162, 138, 151, 141, 142, 161, 139, 146, 149, 156, 'j', 157, 159, 'k', 155, Ascii.MAX, 160, 'n', 'u', 'r', '{', 'y', 148, 144, 158, 143, 'v', 'o', '~'};

    public C13056cf(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﻐ */
    static /* synthetic */ int m91974(Reward reward) {
        f97438 = (f97439 + 107) % 128;
        int iM91980 = m91980(reward);
        int i3 = f97439 + 25;
        f97438 = i3 % 128;
        if (i3 % 2 == 0) {
            return iM91980;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static String m91975(AdInfo adInfo) {
        f97438 = (f97439 + 73) % 128;
        String adUnitId = adInfo.getAdUnitId();
        int i3 = f97439 + 19;
        f97438 = i3 % 128;
        if (i3 % 2 == 0) {
            return adUnitId;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ */
    static /* synthetic */ String m91976(MediaFile mediaFile) {
        f97439 = (f97438 + 101) % 128;
        String strM91988 = m91988(mediaFile);
        f97439 = (f97438 + 77) % 128;
        return strM91988;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static String m91977(VideoAd videoAd) {
        int i3 = f97439 + 15;
        f97438 = i3 % 128;
        if (i3 % 2 == 0) {
            return videoAd.getInfo();
        }
        videoAd.getInfo();
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static void m91978(BannerAdView bannerAdView, BannerAdEventListener bannerAdEventListener) {
        int i3 = f97438 + 87;
        f97439 = i3 % 128;
        int i4 = i3 % 2;
        bannerAdView.setBannerAdEventListener(bannerAdEventListener);
        if (i4 == 0) {
            int i5 = 28 / 0;
        }
    }

    /* JADX INFO: renamed from: ﻐ */
    static /* synthetic */ void m91979(VideoController videoController, VideoEventListener videoEventListener) {
        int i3 = f97438 + InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR;
        f97439 = i3 % 128;
        int i4 = i3 % 2;
        m91996(videoController, videoEventListener);
        if (i4 == 0) {
            throw null;
        }
        int i5 = f97438 + 91;
        f97439 = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    private static int m91980(Reward reward) {
        int i3 = f97439 + 15;
        f97438 = i3 % 128;
        int i4 = i3 % 2;
        int amount = reward.getAmount();
        if (i4 != 0) {
            int i5 = 63 / 0;
        }
        int i6 = f97438 + 55;
        f97439 = i6 % 128;
        if (i6 % 2 != 0) {
            return amount;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ */
    private static AdInfo m91981(InterstitialAd interstitialAd) {
        int i3 = f97439 + 39;
        f97438 = i3 % 128;
        int i4 = i3 % 2;
        AdInfo info = interstitialAd.getInfo();
        if (i4 != 0) {
            int i5 = 30 / 0;
        }
        int i6 = f97439 + 93;
        f97438 = i6 % 128;
        if (i6 % 2 == 0) {
            return info;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ void m91982(BannerAdView bannerAdView, BannerAdEventListener bannerAdEventListener) {
        int i3 = f97438 + 29;
        f97439 = i3 % 128;
        int i4 = i3 % 2;
        m91978(bannerAdView, bannerAdEventListener);
        if (i4 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ void m91983(InterstitialAd interstitialAd, InterstitialAdEventListener interstitialAdEventListener) {
        f97438 = (f97439 + 57) % 128;
        m91990(interstitialAd, interstitialAdEventListener);
        int i3 = f97438 + 33;
        f97439 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ AdInfo m91984(InterstitialAd interstitialAd) {
        int i3 = f97438 + 35;
        f97439 = i3 % 128;
        if (i3 % 2 != 0) {
            return m91981(interstitialAd);
        }
        m91981(interstitialAd);
        throw null;
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ AdInfo m91985(RewardedAd rewardedAd) {
        int i3 = f97438 + 117;
        f97439 = i3 % 128;
        if (i3 % 2 == 0) {
            m91992(rewardedAd);
            throw null;
        }
        AdInfo adInfoM91992 = m91992(rewardedAd);
        int i4 = f97439 + 49;
        f97438 = i4 % 128;
        if (i4 % 2 == 0) {
            return adInfoM91992;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ String m91986(AdInfo adInfo) {
        int i3 = f97438 + 75;
        f97439 = i3 % 128;
        int i4 = i3 % 2;
        String strM91975 = m91975(adInfo);
        if (i4 == 0) {
            int i5 = 35 / 0;
        }
        return strM91975;
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ String m91987(Reward reward) {
        int i3 = f97438 + 95;
        f97439 = i3 % 128;
        if (i3 % 2 == 0) {
            m91999(reward);
            throw null;
        }
        String strM91999 = m91999(reward);
        f97439 = (f97438 + BuildConfig.API_LEVEL) % 128;
        return strM91999;
    }

    /* JADX INFO: renamed from: ｋ */
    private static String m91988(MediaFile mediaFile) {
        f97439 = (f97438 + 123) % 128;
        String url = mediaFile.getUrl();
        int i3 = f97439 + 123;
        f97438 = i3 % 128;
        if (i3 % 2 == 0) {
            return url;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ String m91989(VideoAd videoAd) {
        f97438 = (f97439 + 97) % 128;
        String strM91977 = m91977(videoAd);
        int i3 = f97439 + 77;
        f97438 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 80 / 0;
        }
        return strM91977;
    }

    /* JADX INFO: renamed from: ｋ */
    private static void m91990(InterstitialAd interstitialAd, InterstitialAdEventListener interstitialAdEventListener) {
        f97438 = (f97439 + 125) % 128;
        interstitialAd.setAdEventListener(interstitialAdEventListener);
        f97438 = (f97439 + 85) % 128;
    }

    /* JADX INFO: renamed from: ｋ */
    private static void m91991(RewardedAd rewardedAd, RewardedAdEventListener rewardedAdEventListener) {
        int i3 = f97438 + 53;
        f97439 = i3 % 128;
        int i4 = i3 % 2;
        rewardedAd.setAdEventListener(rewardedAdEventListener);
        if (i4 == 0) {
            throw null;
        }
        int i5 = f97438 + 121;
        f97439 = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 33 / 0;
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    private static AdInfo m91992(RewardedAd rewardedAd) {
        f97439 = (f97438 + 1) % 128;
        AdInfo info = rewardedAd.getInfo();
        int i3 = f97438 + 19;
        f97439 = i3 % 128;
        if (i3 % 2 != 0) {
            return info;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ */
    private static MediaFile m91993(VideoAd videoAd) {
        int i3 = f97439 + 57;
        f97438 = i3 % 128;
        if (i3 % 2 != 0) {
            videoAd.getMediaFile();
            throw null;
        }
        MediaFile mediaFile = videoAd.getMediaFile();
        f97439 = (f97438 + 85) % 128;
        return mediaFile;
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ String m91994(ImpressionData impressionData) {
        int i3 = f97439 + 39;
        f97438 = i3 % 128;
        if (i3 % 2 == 0) {
            return m91998(impressionData);
        }
        m91998(impressionData);
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ */
    private static String m91995(String str, boolean z2, int[] iArr) throws UnsupportedEncodingException {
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
                System.arraycopy(f97440, i3, cArr, 0, i4);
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

    /* JADX INFO: renamed from: ﾇ */
    private static void m91996(VideoController videoController, VideoEventListener videoEventListener) {
        int i3 = f97439 + 87;
        f97438 = i3 % 128;
        int i4 = i3 % 2;
        videoController.setVideoEventListener(videoEventListener);
        if (i4 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    static /* synthetic */ MediaFile m91997(VideoAd videoAd) {
        f97439 = (f97438 + 73) % 128;
        MediaFile mediaFileM91993 = m91993(videoAd);
        int i3 = f97439 + 17;
        f97438 = i3 % 128;
        if (i3 % 2 == 0) {
            return mediaFileM91993;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static String m91998(ImpressionData impressionData) {
        int i3 = f97438 + 21;
        f97439 = i3 % 128;
        if (i3 % 2 == 0) {
            impressionData.getRawData();
            throw null;
        }
        String rawData = impressionData.getRawData();
        int i4 = f97439 + 59;
        f97438 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 80 / 0;
        }
        return rawData;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static String m91999(Reward reward) {
        f97439 = (f97438 + 45) % 128;
        String type = reward.getType();
        int i3 = f97438 + 99;
        f97439 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 95 / 0;
        }
        return type;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static String m92000(String str, int[] iArr, int i3, String str2) throws UnsupportedEncodingException {
        Object bytes = str2;
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13273o.f99039) {
            try {
                char[] cArr2 = f97443;
                int i4 = f97444;
                if (f97441) {
                    int length = bArr.length;
                    C13273o.f99038 = length;
                    char[] cArr3 = new char[length];
                    C13273o.f99037 = 0;
                    while (C13273o.f99037 < C13273o.f99038) {
                        int i5 = C13273o.f99037;
                        int i6 = C13273o.f99038 - 1;
                        int i7 = C13273o.f99037;
                        cArr3[i5] = (char) (cArr2[bArr[i6 - i7] + i3] - i4);
                        C13273o.f99037 = i7 + 1;
                    }
                    return new String(cArr3);
                }
                if (f97442) {
                    int length2 = cArr.length;
                    C13273o.f99038 = length2;
                    char[] cArr4 = new char[length2];
                    C13273o.f99037 = 0;
                    while (C13273o.f99037 < C13273o.f99038) {
                        int i8 = C13273o.f99037;
                        int i9 = C13273o.f99038 - 1;
                        int i10 = C13273o.f99037;
                        cArr4[i8] = (char) (cArr2[cArr[i9 - i10] - i3] - i4);
                        C13273o.f99037 = i10 + 1;
                    }
                    return new String(cArr4);
                }
                int length3 = iArr.length;
                C13273o.f99038 = length3;
                char[] cArr5 = new char[length3];
                C13273o.f99037 = 0;
                while (C13273o.f99037 < C13273o.f99038) {
                    int i11 = C13273o.f99037;
                    int i12 = C13273o.f99038 - 1;
                    int i13 = C13273o.f99037;
                    cArr5[i11] = (char) (cArr2[iArr[i12 - i13] - i3] - i4);
                    C13273o.f99037 = i13 + 1;
                }
                return new String(cArr5);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    static /* synthetic */ void m92001(RewardedAd rewardedAd, RewardedAdEventListener rewardedAdEventListener) {
        f97438 = (f97439 + 125) % 128;
        m91991(rewardedAd, rewardedAdEventListener);
        int i3 = f97438 + 19;
        f97439 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﻐ */
    final Map<String, AbstractC13025bb.a> mo91186() {
        HashMap map = new HashMap();
        map.put(m91995("\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000", true, new int[]{187, 11, 67, 0}).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.cf.2
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13056cf.m91986((AdInfo) list.get(0));
            }
        });
        map.put(m91995("\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000", true, new int[]{198, 10, 137, 2}).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.cf.9
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13056cf.m91994((ImpressionData) list.get(0));
            }
        });
        map.put(m92000(null, null, (ViewConfiguration.getWindowTouchSlop() >> 8) + 127, "\u0093\u0089\u0087\u0089\u0090\u008e\u008c\u0097\u0090\u0087\u0089\u0091\u0096\u0082\u0089\u0088\u008c\u0094\u0090\u0089\u008e").intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.cf.6
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                C13056cf.m91979((VideoController) list.get(0), (VideoEventListener) list.get(1));
                return null;
            }
        });
        map.put(m91995("\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001", true, new int[]{208, 20, IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 3}).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.cf.7
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13056cf.m91984((InterstitialAd) list.get(0));
            }
        });
        map.put(m92000(null, null, 127 - View.resolveSize(0, 0), "\u0090\u0087\u009d\u0082\u0083\u008f\u0088\u0093\u0086\u0095\u0089\u0099\u0090\u0089\u009c").intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.cf.8
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return Integer.valueOf(C13056cf.m91974((Reward) list.get(0)));
            }
        });
        map.put(m91995("\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0001", false, new int[]{228, 13, 0, 0}).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.cf.10
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13056cf.m91987((Reward) list.get(0));
            }
        });
        map.put(m92000(null, null, 127 - (ViewConfiguration.getEdgeSlop() >> 16), "\u0082\u009e\u0087\u0098\u0088\u008f\u0088\u0089\u0088\u0093\u0086\u0095\u0089\u0099\u0090\u0089\u009c").intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.cf.14
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13056cf.m91985((RewardedAd) list.get(0));
            }
        });
        map.put(m92000(null, null, (ViewConfiguration.getFadingEdgeLength() >> 16) + 127, "\u0093\u0089\u0087\u0089\u0090\u008e\u008c\u0097\u0090\u0087\u0089\u0091\u0096\u0088\u008f\u0088\u0089\u0088\u0093\u0086\u0095\u0089\u0099\u0090\u0089\u008e").intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.cf.15
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                C13056cf.m92001((RewardedAd) list.get(0), (RewardedAdEventListener) list.get(1));
                return null;
            }
        });
        map.put(m92000(null, null, (-16777089) - Color.rgb(0, 0, 0), "\u0093\u0089\u0087\u0089\u0090\u008e\u008c\u0097\u0090\u0087\u0089\u0091\u0096\u0088\u008f\u008d\u0086\u008c\u0090\u008c\u0090\u008e\u0093\u0089\u0090\u0087\u0098\u0090\u0089\u008e").intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.cf.11
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                C13056cf.m91983((InterstitialAd) list.get(0), (InterstitialAdEventListener) list.get(1));
                return null;
            }
        });
        map.put(m92000(null, null, 127 - (ViewConfiguration.getFadingEdgeLength() >> 16), "\u008d\u0093¡\u0089\u008d\u008c \u0086\u008c\u0088\u0089\u009f\u0090\u0089\u009c").intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.cf.4
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13056cf.m91976((MediaFile) list.get(0));
            }
        });
        map.put(m92000(null, null, (ViewConfiguration.getDoubleTapTimeout() >> 16) + 127, "\u0089\u008d\u008c \u0086\u008c\u0088\u0089\u009f\u0088\u008f\u0082\u0089\u0088\u008c\u0094\u0090\u0089\u009c").intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.cf.1
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13056cf.m91997((VideoAd) list.get(0));
            }
        });
        map.put(m91995("\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001", true, new int[]{241, 14, 0, 4}).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.cf.3
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13056cf.m91989((VideoAd) list.get(0));
            }
        });
        map.put(m91995("\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001", false, new int[]{255, 24, 0, 3}).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.cf.5
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                C13056cf.m91982((BannerAdView) list.get(0), (BannerAdEventListener) list.get(1));
                return null;
            }
        });
        int i3 = f97438 + 15;
        f97439 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 70 / 0;
        }
        return map;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:81:0x02ab  */
    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﾇ */
    final Class mo91187(String str) {
        byte b3;
        switch (str.hashCode()) {
            case -1850459313:
                if (!str.equals(m92000(null, null, 126 - TextUtils.indexOf((CharSequence) "", '0'), "\u0088\u0093\u0086\u0095\u0089\u0099").intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52490SO;
                }
                break;
            case -1836618638:
                if (!str.equals(m91995("\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001", true, new int[]{0, 10, 100, 7}).intern())) {
                    b3 = -1;
                } else {
                    b3 = 0;
                }
                break;
            case -1666698098:
                if (!str.equals(m91995("\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000", false, new int[]{45, 9, 0, 8}).intern())) {
                    b3 = -1;
                } else {
                    b3 = 6;
                }
                break;
            case -1401317165:
                if (!str.equals(m92000(null, null, (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + WebSocketProtocol.PAYLOAD_SHORT, "\u0093\u0089\u0087\u0089\u0090\u008e\u008c\u0097\u0090\u0087\u0089\u0091\u0096\u0082\u0089\u0088\u008c\u0094").intern())) {
                    b3 = -1;
                } else {
                    int i3 = f97438 + 125;
                    f97439 = i3 % 128;
                    b3 = i3 % 2 != 0 ? (byte) 10 : Ascii.DEL;
                }
                break;
            case -1338246468:
                if (!str.equals(m91995("\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000", false, new int[]{54, 41, TsExtractor.TS_STREAM_TYPE_AC3, 0}).intern())) {
                    b3 = -1;
                } else {
                    int i4 = f97439 + 49;
                    f97438 = i4 % 128;
                    b3 = i4 % 2 == 0 ? (byte) 8 : (byte) 70;
                }
                break;
            case -1139615429:
                if (!str.equals(m92000(null, null, 127 - TextUtils.indexOf("", ""), "\u0085\u0090\u008c\u0091\u008c\u0090\u0081\u008f\u0088\u008f\u0084\u0087\u0082\u0083\u0083\u0082\u0081\u0084\u008e\u0088\u0086\u0084\u0089\u008d\u008c\u008b\u0082\u0083\u0084\u008a\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081").intern())) {
                    b3 = -1;
                } else {
                    b3 = 1;
                }
                break;
            case -1115843213:
                if (!str.equals(m91995("\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0001", false, new int[]{31, 14, 0, 0}).intern())) {
                    b3 = -1;
                } else {
                    b3 = 5;
                }
                break;
            case -650052115:
                if (!str.equals(m92000(null, null, TextUtils.indexOf((CharSequence) "", '0') + 128, "\u0093\u0089\u0087\u0089\u0090\u008e\u008c\u0097\u009b\u0081\u0086\u008b\u0085\u0086\u008d\u009a\u0088\u008f\u0082\u0089\u0088\u008c\u0094").intern())) {
                    b3 = -1;
                } else {
                    b3 = 17;
                }
                break;
            case -610771047:
                if (!str.equals(m91995(null, true, new int[]{177, 10, 77, 2}).intern())) {
                    b3 = -1;
                } else {
                    f97439 = (f97438 + 55) % 128;
                    b3 = Ascii.DC4;
                }
                break;
            case -609786639:
                if (!str.equals(m92000(null, null, (ViewConfiguration.getWindowTouchSlop() >> 8) + 127, "\u0088\u008f\u0088\u0089\u0088\u0093\u0086\u0095\u0089\u0099").intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52489SI;
                }
                break;
            case -572702516:
                if (!str.equals(m91995("\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0001", false, new int[]{16, 9, 170, 0}).intern())) {
                    b3 = -1;
                } else {
                    f97439 = (f97438 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL) % 128;
                    b3 = 3;
                }
                break;
            case -564429827:
                if (!str.equals(m91995("\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001", false, new int[]{145, 23, 29, 14}).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DLE;
                }
                break;
            case -150968480:
                if (!str.equals(m91995("\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000", true, new int[]{168, 9, 0, 0}).intern())) {
                    b3 = -1;
                } else {
                    f97439 = (f97438 + 105) % 128;
                    b3 = Ascii.DC2;
                }
                break;
            case 308060116:
                if (!str.equals(m92000(null, null, ExpandableListView.getPackedPositionGroup(0L) + 127, "\u0095\u0089\u008c\u0094\u0088\u008f\u0093\u0089\u0087\u0087\u0086\u0092").intern())) {
                    b3 = -1;
                } else {
                    b3 = 7;
                }
                break;
            case 320151695:
                if (!str.equals(m91995("\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001", false, new int[]{131, 14, 174, 0}).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52482FF;
                }
                break;
            case 871099991:
                if (!str.equals(m91995("\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001", false, new int[]{95, 15, 125, 0}).intern())) {
                    b3 = -1;
                } else {
                    b3 = 9;
                }
                break;
            case 957243679:
                if (!str.equals(m91995(null, true, new int[]{InterfaceC13347c3.d.b.INSTANCE_LOAD_FAILED_INIT_IN_PROGRESS, 21, InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 4}).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52493VT;
                }
                break;
            case 1228411167:
                if (!str.equals(m92000(null, null, TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 128, "\u0093\u0089\u0087\u0089\u0090\u008e\u008c\u0097\u0090\u0087\u0089\u0091\u0096\u0088\u008f\u008d\u0086\u008c\u0090\u008c\u0090\u008e\u0093\u0089\u0090\u0087\u0098").intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52480CR;
                }
                break;
            case 1955530641:
                if (str.equals(m91995(null, true, new int[]{10, 6, 61, 5}).intern())) {
                    b3 = 2;
                } else {
                    b3 = -1;
                }
                break;
            case 1955869213:
                if (!str.equals(m91995("\u0001\u0001\u0001\u0001\u0000\u0001", true, new int[]{25, 6, 0, 0}).intern())) {
                    b3 = -1;
                } else {
                    f97438 = (f97439 + 47) % 128;
                    b3 = 4;
                }
                break;
            case 2117435870:
                if (!str.equals(m92000(null, null, (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 127, "\u0088\u008f\u0082\u0089\u0088\u008c\u0094").intern())) {
                    b3 = -1;
                } else {
                    int i5 = f97438 + 59;
                    f97439 = i5 % 128;
                    b3 = i5 % 2 != 0 ? (byte) 19 : (byte) 77;
                }
                break;
            default:
                b3 = -1;
                break;
        }
        switch (b3) {
            case 0:
            case 1:
                return AdActivity.class;
            case 2:
                return AdInfo.class;
            case 3:
                return AdRequest.class;
            case 4:
                return AdType.class;
            case 5:
                return ImpressionData.class;
            case 6:
                return MobileAds.class;
            case 7:
            case 8:
                return BannerAdView.class;
            case 9:
                return VideoController.class;
            case 10:
                return VideoEventListener.class;
            case 11:
                return BannerAdEventListener.class;
            case 12:
                return InterstitialAd.class;
            case 13:
                return InterstitialAdEventListener.class;
            case 14:
                return Reward.class;
            case 15:
                return RewardedAd.class;
            case 16:
                return RewardedAdEventListener.class;
            case 17:
                return VideoAdPlaybackListener.class;
            case 18:
                return MediaFile.class;
            case 19:
                return VideoAd.class;
            case 20:
                return RewardData.class;
            default:
                return null;
        }
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﾇ */
    public final String mo91188() {
        int i3 = f97439 + 5;
        f97438 = i3 % 128;
        if (i3 % 2 == 0) {
            return MobileAds.getLibraryVersion();
        }
        int i4 = 12 / 0;
        return MobileAds.getLibraryVersion();
    }
}
