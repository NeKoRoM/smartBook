package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Process;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.applovin.exoplayer2.common.base.Ascii;
import com.moloco.sdk.publisher.AdFormatType;
import com.moloco.sdk.publisher.AdShowListener;
import com.moloco.sdk.publisher.Banner;
import com.moloco.sdk.publisher.BannerAdShowListener;
import com.moloco.sdk.publisher.FullscreenAd;
import com.moloco.sdk.publisher.InterstitialAd;
import com.moloco.sdk.publisher.InterstitialAdShowListener;
import com.moloco.sdk.publisher.MediationInfo;
import com.moloco.sdk.publisher.Moloco;
import com.moloco.sdk.publisher.MolocoAd;
import com.moloco.sdk.publisher.RewardedInterstitialAd;
import com.moloco.sdk.publisher.RewardedInterstitialAdShowListener;
import com.moloco.sdk.publisher.init.MolocoInitParams;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.MraidActivity;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.StaticAdActivity;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastActivity;
import io.appmetrica.analytics.BuildConfig;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.bt */
/* JADX INFO: loaded from: classes8.dex */
public final class C13043bt extends AbstractC13025bb {

    /* JADX INFO: renamed from: ﱡ */
    private static int f97170 = 0;

    /* JADX INFO: renamed from: ﻏ */
    private static int f97171 = 1;

    /* JADX INFO: renamed from: ﻛ */
    private static int[] f97173 = {196855656, -1842828929, -341770247, -751767824, -1347144767, 420788699, -1948626507, -25758281, -1869410800, 621293554, 180089554, -306457966, 2120074129, 361717218, -1722151405, -1197642878, 11121326, -1020711439};

    /* JADX INFO: renamed from: ﻐ */
    private static boolean f97172 = true;

    /* JADX INFO: renamed from: ﾒ */
    private static boolean f97176 = true;

    /* JADX INFO: renamed from: ｋ */
    private static int f97174 = 143;

    /* JADX INFO: renamed from: ﾇ */
    private static char[] f97175 = {220, 254, 251, 242, 208, 243, 209, 240, 253, 244, 257, 248, 259, 216, 245, 225, 262, 258, 261, 264, 226, 229};

    public C13043bt(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﮐ */
    static /* synthetic */ Object m91622() {
        f97170 = (f97171 + 105) % 128;
        Object objM91623 = m91623();
        f97171 = (f97170 + 95) % 128;
        return objM91623;
    }

    /* JADX INFO: renamed from: ﱡ */
    private static Object m91623() {
        Moloco moloco;
        int i3 = f97171 + 9;
        f97170 = i3 % 128;
        if (i3 % 2 != 0) {
            moloco = Moloco.INSTANCE;
            int i4 = 73 / 0;
        } else {
            moloco = Moloco.INSTANCE;
        }
        f97171 = (f97170 + 105) % 128;
        return moloco;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static void m91624(Banner banner, BannerAdShowListener bannerAdShowListener) {
        f97171 = (f97170 + 53) % 128;
        banner.setAdShowListener(bannerAdShowListener);
        int i3 = f97170 + 11;
        f97171 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 19 / 0;
        }
    }

    /* JADX INFO: renamed from: ｋ */
    private static BannerAdShowListener m91625(Banner banner) {
        int i3 = f97171 + 19;
        f97170 = i3 % 128;
        if (i3 % 2 == 0) {
            return banner.getAdShowListener();
        }
        banner.getAdShowListener();
        throw null;
    }

    /* JADX INFO: renamed from: ｋ */
    private static String m91626(int[] iArr, int i3) {
        String str;
        synchronized (C13104e.f98024) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[iArr.length << 1];
                int[] iArr2 = (int[]) f97173.clone();
                C13104e.f98023 = 0;
                while (true) {
                    int i4 = C13104e.f98023;
                    if (i4 < iArr.length) {
                        int i5 = iArr[i4];
                        char c3 = (char) (i5 >> 16);
                        cArr[0] = c3;
                        char c4 = (char) i5;
                        cArr[1] = c4;
                        char c5 = (char) (iArr[i4 + 1] >> 16);
                        cArr[2] = c5;
                        char c6 = (char) iArr[i4 + 1];
                        cArr[3] = c6;
                        C13104e.f98022 = (c3 << 16) + c4;
                        C13104e.f98025 = (c5 << 16) + c6;
                        C13104e.m92554(iArr2);
                        for (int i6 = 0; i6 < 16; i6++) {
                            int i7 = C13104e.f98022 ^ iArr2[i6];
                            C13104e.f98022 = i7;
                            C13104e.f98025 = C13104e.m92553(i7) ^ C13104e.f98025;
                            int i8 = C13104e.f98022;
                            C13104e.f98022 = C13104e.f98025;
                            C13104e.f98025 = i8;
                        }
                        int i9 = C13104e.f98022;
                        C13104e.f98022 = C13104e.f98025;
                        C13104e.f98025 = i9;
                        C13104e.f98025 = i9 ^ iArr2[16];
                        C13104e.f98022 ^= iArr2[17];
                        int i10 = C13104e.f98023;
                        int i11 = C13104e.f98022;
                        cArr[0] = (char) (i11 >>> 16);
                        cArr[1] = (char) i11;
                        int i12 = C13104e.f98025;
                        cArr[2] = (char) (i12 >>> 16);
                        cArr[3] = (char) i12;
                        C13104e.m92554(iArr2);
                        int i13 = C13104e.f98023;
                        cArr2[i13 << 1] = cArr[0];
                        cArr2[(i13 << 1) + 1] = cArr[1];
                        cArr2[(i13 << 1) + 2] = cArr[2];
                        cArr2[(i13 << 1) + 3] = cArr[3];
                        C13104e.f98023 = i13 + 2;
                    } else {
                        str = new String(cArr2, 0, i3);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ void m91627(Banner banner, BannerAdShowListener bannerAdShowListener) {
        f97171 = (f97170 + 105) % 128;
        m91624(banner, bannerAdShowListener);
        int i3 = f97170 + 51;
        f97171 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ BannerAdShowListener m91628(Banner banner) {
        f97170 = (f97171 + 81) % 128;
        BannerAdShowListener bannerAdShowListenerM91625 = m91625(banner);
        int i3 = f97171 + 105;
        f97170 = i3 % 128;
        if (i3 % 2 == 0) {
            return bannerAdShowListenerM91625;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static String m91629(String str, int[] iArr, int i3, String str2) throws UnsupportedEncodingException {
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
                char[] cArr2 = f97175;
                int i4 = f97174;
                if (f97176) {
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
                if (f97172) {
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

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﻐ */
    final Map<String, AbstractC13025bb.a> mo91186() {
        HashMap map = new HashMap();
        map.put(m91626(new int[]{-1109908418, -1357995736, 2009563222, -1725580654, -2004583491, -75110343, -2075628306, -1440548433, -96700337, -1965629718}, 19 - TextUtils.lastIndexOf("", '0', 0)).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bt.1
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13043bt.m91622();
            }
        });
        map.put(m91626(new int[]{-2021466478, -1372906621, -1411093027, 1068548280, -546377207, -122172162, -722299308, 1775205395, 566321180, 1617140012, 648943208, -338305693}, ((byte) KeyEvent.getModifierMetaStateMask()) + Ascii.CAN).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bt.2
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13043bt.m91628((Banner) list.get(0));
            }
        });
        map.put(m91626(new int[]{-257908211, -468636657, -1411093027, 1068548280, -546377207, -122172162, -722299308, 1775205395, 566321180, 1617140012, 648943208, -338305693}, View.resolveSizeAndState(0, 0, 0) + 23).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bt.3
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                C13043bt.m91627((Banner) list.get(0), (BannerAdShowListener) list.get(1));
                return null;
            }
        });
        f97171 = (f97170 + 57) % 128;
        return map;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:12:0x0063  */
    /* JADX WARN: Code duplicated, block: B:13:0x0066  */
    /* JADX WARN: Code duplicated, block: B:79:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:86:0x02da  */
    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﾇ */
    final Class mo91187(String str) {
        byte b3 = 8;
        switch (str.hashCode()) {
            case -1984684559:
                if (!str.equals(m91626(new int[]{1116254251, -657817706, 460540029, -735884464}, 7 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    int i3 = f97170 + 19;
                    f97171 = i3 % 128;
                    if (i3 % 2 != 0) {
                        b3 = 1;
                    } else {
                        b3 = 0;
                    }
                }
                break;
            case -1940439161:
                if (!str.equals(m91626(new int[]{1116254251, -657817706, -1555340713, 1408896551, 1610608235, 401276926, -1674699643, -1216807868}, TextUtils.getTrimmedLength("") + 16).intern())) {
                    b3 = -1;
                } else {
                    b3 = 0;
                }
                break;
            case -1921270373:
                if (!str.equals(m91629(null, null, TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 128, "\u0094\u008d\u008c\u0093\u008c\u008d\u0084\u0085\u008d\u0092\u0088\u0096").intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DC2;
                }
                break;
            case -1483746188:
                if (!str.equals(m91626(new int[]{2134593010, 1355239564, 764481666, -536128744, -1923292337, -2086138685}, ExpandableListView.getPackedPositionChild(0L) + 13).intern())) {
                    b3 = -1;
                } else {
                    f97170 = (f97171 + 83) % 128;
                    b3 = 3;
                }
                break;
            case -1473265726:
                if (!str.equals(m91626(new int[]{1629218667, 1575422006, 811450046, -1103154586, 725877821, 1250095892, -879976544, 1163690622, 12780534, -441739807, -1527009927, 1771946691, 1715807701, 1084230846, 648943208, -338305693}, View.getDefaultSize(0, 0) + 31).intern())) {
                    b3 = -1;
                } else {
                    b3 = 6;
                }
                break;
            case -1435839138:
                if (!str.equals(m91626(new int[]{1982701548, -682552718, -1263267796, -580239945, 717113541, -874588300}, '<' - AndroidCharacter.getMirror('0')).intern())) {
                    b3 = -1;
                } else {
                    f97170 = (f97171 + 123) % 128;
                }
                break;
            case -1413560652:
                if (!str.equals(m91626(new int[]{756326860, 1763495261, -1144251173, 677568156, 1583736587, 1393617214, 1350707429, 646919042}, 15 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    int i4 = f97171 + 95;
                    f97170 = i4 % 128;
                    if (i4 % 2 == 0) {
                        b3 = 4;
                    } else {
                        b3 = 3;
                    }
                }
                break;
            case -1323289850:
                if (!str.equals(m91626(new int[]{1629218667, 1575422006, 811450046, -1103154586, 725877821, 1250095892, -568577215, 1231940909, -583892643, 1711203892, 1273016798, 36077912, -147217607, 1455576805, -2070414370, -682224859, -522671923, -228739919, -829278344, -1937128548, 1758373969, 566568483, -897607351, -1277707252, 649246093, 56886484, -1033694787, 723202617, 351253178, 942858014, -1174631236, 1616386057, 1003800308, 1921241855, -897607351, -1277707252, 347562032, -576252853, 897395487, 396805662, 1542647012, 132653188, 748942952, 2065523648, 1612792746, -17625588}, Color.red(0) + 91).intern())) {
                    b3 = -1;
                } else {
                    int i5 = f97170 + 9;
                    f97171 = i5 % 128;
                    if (i5 % 2 != 0) {
                        b3 = 17;
                    }
                }
                break;
            case -789262976:
                if (!str.equals(m91629(null, null, (ViewConfiguration.getTapTimeout() >> 16) + 127, "\u0094\u008d\u008c\u0093\u008c\u008d\u0084\u0085\u0086\u0085\u0084\u008c\u008d\u0088\u008d\u0095").intern())) {
                    b3 = -1;
                } else {
                    int i6 = f97170 + 61;
                    f97171 = i6 % 128;
                    if (i6 % 2 != 0) {
                        b3 = Ascii.DLE;
                    } else {
                        b3 = 7;
                    }
                }
                break;
            case -671875674:
                if (!str.equals(m91629(null, null, 127 - TextUtils.indexOf("", "", 0, 0), "\u0082\u008f\u0089\u008e\u0089\u0082\u008c\u008d\u0088\u008c\u0086\u008a\u0081").intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52493VT;
                }
                break;
            case -556413696:
                if (!str.equals(m91626(new int[]{2062233290, 1885972180, 500772579, 122597559, 894416348, -534390290, 756326860, 1763495261, -1144251173, 677568156, 1583736587, 1393617214, 1350707429, 646919042}, 27 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    int i7 = f97171 + 81;
                    f97170 = i7 % 128;
                    b3 = i7 % 2 == 0 ? (byte) 10 : (byte) 56;
                }
                break;
            case -543102915:
                if (!str.equals(m91629(null, null, TextUtils.indexOf("", "") + 127, "\u0086\u0085\u0083\u0088\u008c\u008d\u008c\u008d\u0092\u008b\u008a\u008d\u0089\u008e\u0086\u008a\u0086\u008b\u0088\u0091\u008a\u0090").intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52482FF;
                }
                break;
            case -517600968:
                if (!str.equals(m91626(new int[]{1629218667, 1575422006, 811450046, -1103154586, 725877821, 1250095892, -568577215, 1231940909, -583892643, 1711203892, 1273016798, 36077912, -147217607, 1455576805, -2070414370, -682224859, -522671923, -228739919, -829278344, -1937128548, 1758373969, 566568483, -897607351, -1277707252, 649246093, 56886484, -1033694787, 723202617, 351253178, 942858014, -854764677, -955760935, 1234270149, -847939725, 1152251722, 1882170492, 748942952, 2065523648, 1612792746, -17625588}, 79 - (ViewConfiguration.getEdgeSlop() >> 16)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52489SI;
                }
                break;
            case -316379660:
                if (!str.equals(m91629(null, null, ImageFormat.getBitsPerPixel(0) + 128, "\u0086\u0085\u0082\u0084\u0082\u0083\u0082\u0081").intern())) {
                    b3 = -1;
                } else {
                    b3 = 2;
                }
                break;
            case 320151695:
                if (!str.equals(m91626(new int[]{2062233290, 1885972180, 500772579, 122597559, 894416348, -534390290, 692243474, 1197695765}, TextUtils.indexOf("", "") + 14).intern())) {
                    b3 = -1;
                } else {
                    b3 = 9;
                }
                break;
            case 664452134:
                if (!str.equals(m91626(new int[]{1629218667, 1575422006, 811450046, -1103154586, 725877821, 1250095892, -568577215, 1231940909, -583892643, 1711203892, 1273016798, 36077912, -147217607, 1455576805, -2070414370, -682224859, -522671923, -228739919, -829278344, -1937128548, 1758373969, 566568483, -897607351, -1277707252, 649246093, 56886484, -1033694787, 723202617, 351253178, 942858014, -1604046520, 1558971119, -1769810790, 1776656407, -734643353, -993942930, -1025487486, 1483385382, 1301781113, -977908195}, (ViewConfiguration.getTapTimeout() >> 16) + 77).intern())) {
                    b3 = -1;
                } else {
                    b3 = 19;
                }
                break;
            case 704479150:
                if (!str.equals(m91626(new int[]{-564316736, 837913800, 1949552809, -374308717, 2062233290, 1885972180, 500772579, 122597559, 894416348, -534390290, 756326860, 1763495261, -1144251173, 677568156, 1583736587, 1393617214, 1350707429, 646919042}, View.combineMeasuredStates(0, 0) + 34).intern())) {
                    b3 = -1;
                } else {
                    int i8 = f97170 + 125;
                    f97171 = i8 % 128;
                    b3 = i8 % 2 != 0 ? Ascii.f52480CR : (byte) 104;
                }
                break;
            case 1395486086:
                if (!str.equals(m91629(null, null, ExpandableListView.getPackedPositionType(0L) + 127, "\u0094\u008d\u008c\u0093\u008c\u008d\u0084\u0085\u0086\u008c\u0088\u008b\u0081").intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52490SO;
                }
                break;
            case 1928690944:
                if (!str.equals(m91626(new int[]{1087845164, -1880932674, -1726468914, 940565454, 117129046, -1184010668, 367538894, 1593451018, 267980048, -141635005}, Color.alpha(0) + 20).intern())) {
                    b3 = -1;
                } else {
                    int i9 = f97171 + BuildConfig.API_LEVEL;
                    f97170 = i9 % 128;
                    if (i9 % 2 == 0) {
                        b3 = 7;
                    } else {
                        b3 = 4;
                    }
                }
                break;
            case 1982491468:
                if (!str.equals(m91629(null, null, 127 - Color.red(0), "\u008b\u008a\u0089\u0089\u0088\u0087").intern())) {
                    b3 = -1;
                } else {
                    b3 = 5;
                }
                break;
            default:
                b3 = -1;
                break;
        }
        switch (b3) {
            case 0:
                return MolocoInitParams.class;
            case 1:
                return Moloco.class;
            case 2:
                return MolocoAd.class;
            case 3:
                return AdFormatType.class;
            case 4:
                return AdShowListener.class;
            case 5:
            case 6:
                return Banner.class;
            case 7:
                return BannerAdShowListener.class;
            case 8:
                return FullscreenAd.class;
            case 9:
                return InterstitialAd.class;
            case 10:
                return InterstitialAdShowListener.class;
            case 11:
                return MediationInfo.class;
            case 12:
                return RewardedInterstitialAd.class;
            case 13:
                return RewardedInterstitialAdShowListener.class;
            case 14:
            case 15:
                return MraidActivity.class;
            case 16:
            case 17:
                return StaticAdActivity.class;
            case 18:
            case 19:
                return VastActivity.class;
            default:
                return null;
        }
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﾇ */
    public final String mo91188() {
        f97170 = (f97171 + 9) % 128;
        try {
            String strM92851 = C13203hr.m92755().m92757().m92851(com.moloco.sdk.BuildConfig.class, m91626(new int[]{-1462271490, -1786142059, -1080227145, 1707503587, -926265394, -1820767176}, View.resolveSize(0, 0) + 11).intern());
            int i3 = f97170 + 55;
            f97171 = i3 % 128;
            if (i3 % 2 != 0) {
                return strM92851;
            }
            throw null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
