package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.InterfaceC13347c3;
import com.vungle.ads.BannerAd;
import com.vungle.ads.BannerAdListener;
import com.vungle.ads.BannerAdSize;
import com.vungle.ads.BannerView;
import com.vungle.ads.BaseAd;
import com.vungle.ads.BaseAdListener;
import com.vungle.ads.BaseFullscreenAd;
import com.vungle.ads.BuildConfig;
import com.vungle.ads.FullscreenAd;
import com.vungle.ads.FullscreenAdListener;
import com.vungle.ads.InterstitialAd;
import com.vungle.ads.InterstitialAdListener;
import com.vungle.ads.RewardedAd;
import com.vungle.ads.RewardedAdListener;
import com.vungle.ads.VungleAds;
import com.vungle.ads.internal.AdInternal;
import com.vungle.ads.internal.model.AdAsset;
import com.vungle.ads.internal.model.AdPayload;
import com.vungle.ads.internal.model.AppNode;
import com.vungle.ads.internal.model.Placement;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import com.vungle.ads.internal.ui.AdActivity;
import com.vungle.ads.internal.ui.VungleActivity;
import com.vungle.ads.internal.ui.VungleWebClient;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ce */
/* JADX INFO: loaded from: classes.dex */
public final class C13055ce extends AbstractC13025bb {

    /* JADX INFO: renamed from: ﱟ */
    private static int f97424 = 0;

    /* JADX INFO: renamed from: ﱡ */
    private static int f97425 = 1;

    /* JADX INFO: renamed from: ﻐ */
    private static int f97426 = 5;

    /* JADX INFO: renamed from: ﻛ */
    private static int f97427 = 209;

    /* JADX INFO: renamed from: ｋ */
    private static char[] f97428 = {274, 309, 282, 319, 325, 310, 323, 306, 317, 289, 330, 320, 321, 287, 275, 292, 314, 331, 324, 285, 279, 326, 308, 286, 291, 277, 318, 328, 255, 327, 312, 295, 276, 313, 307, 294};

    /* JADX INFO: renamed from: ﾇ */
    private static boolean f97429 = true;

    /* JADX INFO: renamed from: ﾒ */
    private static boolean f97430 = true;

    public C13055ce(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﻐ */
    private static AdPayload.TemplateSettings m91958(AdPayload.AdUnit adUnit) {
        int i3 = f97425 + 41;
        f97424 = i3 % 128;
        if (i3 % 2 == 0) {
            return adUnit.getTemplateSettings();
        }
        adUnit.getTemplateSettings();
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ */
    static /* synthetic */ String m91959(AppNode appNode) {
        f97425 = (f97424 + 35) % 128;
        String strM91971 = m91971(appNode);
        f97424 = (f97425 + 125) % 128;
        return strM91971;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static String m91960(boolean z2, String str, int i3, int i4, int i5) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C12995a.f96254) {
            try {
                char[] cArr2 = new char[i4];
                C12995a.f96253 = 0;
                while (true) {
                    int i6 = C12995a.f96253;
                    if (i6 >= i4) {
                        break;
                    }
                    C12995a.f96251 = cArr[i6];
                    cArr2[C12995a.f96253] = (char) (C12995a.f96251 + i3);
                    int i7 = C12995a.f96253;
                    cArr2[i7] = (char) (cArr2[i7] - f97426);
                    C12995a.f96253 = i7 + 1;
                }
                if (i5 > 0) {
                    C12995a.f96252 = i5;
                    char[] cArr3 = new char[i4];
                    System.arraycopy(cArr2, 0, cArr3, 0, i4);
                    int i8 = C12995a.f96252;
                    System.arraycopy(cArr3, 0, cArr2, i4 - i8, i8);
                    int i9 = C12995a.f96252;
                    System.arraycopy(cArr3, i9, cArr2, 0, i4 - i9);
                }
                if (z2) {
                    char[] cArr4 = new char[i4];
                    C12995a.f96253 = 0;
                    while (true) {
                        int i10 = C12995a.f96253;
                        if (i10 >= i4) {
                            break;
                        }
                        cArr4[i10] = cArr2[(i4 - i10) - 1];
                        C12995a.f96253 = i10 + 1;
                    }
                    cArr2 = cArr4;
                }
                str2 = new String(cArr2);
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static boolean m91961(Placement placement) {
        f97424 = (f97425 + 53) % 128;
        boolean zIsRewardedVideo = placement.isRewardedVideo();
        int i3 = f97424 + 113;
        f97425 = i3 % 128;
        if (i3 % 2 != 0) {
            return zIsRewardedVideo;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ */
    private static String m91962(AdPayload.AdUnit adUnit) {
        int i3 = f97424 + 13;
        f97425 = i3 % 128;
        int i4 = i3 % 2;
        String campaign = adUnit.getCampaign();
        if (i4 == 0) {
            int i5 = 50 / 0;
        }
        f97425 = (f97424 + 19) % 128;
        return campaign;
    }

    /* JADX INFO: renamed from: ﻛ */
    private static String m91963(AdPayload.CacheableReplacement cacheableReplacement) {
        f97424 = (f97425 + 57) % 128;
        String url = cacheableReplacement.getUrl();
        int i3 = f97425 + 93;
        f97424 = i3 % 128;
        if (i3 % 2 == 0) {
            return url;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ boolean m91964(Placement placement) {
        f97424 = (f97425 + 95) % 128;
        boolean zM91961 = m91961(placement);
        int i3 = f97425 + 3;
        f97424 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 76 / 0;
        }
        return zM91961;
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ AdPayload.TemplateSettings m91965(AdPayload.AdUnit adUnit) {
        f97424 = (f97425 + 33) % 128;
        AdPayload.TemplateSettings templateSettingsM91958 = m91958(adUnit);
        f97425 = (f97424 + 55) % 128;
        return templateSettingsM91958;
    }

    /* JADX INFO: renamed from: ﾇ */
    private static AdPayload.AdUnit m91966(AdPayload adPayload) {
        f97425 = (f97424 + 59) % 128;
        AdPayload.AdUnit adUnit = adPayload.adUnit();
        int i3 = f97425 + 29;
        f97424 = i3 % 128;
        if (i3 % 2 == 0) {
            return adUnit;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ String m91967(AdPayload.AdUnit adUnit) {
        f97425 = (f97424 + 23) % 128;
        String strM91962 = m91962(adUnit);
        int i3 = f97424 + 75;
        f97425 = i3 % 128;
        if (i3 % 2 != 0) {
            return strM91962;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ String m91968(AdPayload.CacheableReplacement cacheableReplacement) {
        f97424 = (f97425 + 83) % 128;
        String strM91963 = m91963(cacheableReplacement);
        int i3 = f97424 + 47;
        f97425 = i3 % 128;
        if (i3 % 2 != 0) {
            return strM91963;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ String m91969(Placement placement) {
        int i3 = f97424 + 87;
        f97425 = i3 % 128;
        if (i3 % 2 == 0) {
            m91972(placement);
            throw null;
        }
        String strM91972 = m91972(placement);
        int i4 = f97425 + 31;
        f97424 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 53 / 0;
        }
        return strM91972;
    }

    /* JADX INFO: renamed from: ﾒ */
    static /* synthetic */ AdPayload.AdUnit m91970(AdPayload adPayload) {
        int i3 = f97424 + 117;
        f97425 = i3 % 128;
        if (i3 % 2 == 0) {
            m91966(adPayload);
            throw null;
        }
        AdPayload.AdUnit adUnitM91966 = m91966(adPayload);
        f97425 = (f97424 + 125) % 128;
        return adUnitM91966;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static String m91971(AppNode appNode) {
        f97425 = (f97424 + 99) % 128;
        String appId = appNode.getAppId();
        f97425 = (f97424 + 41) % 128;
        return appId;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static String m91972(Placement placement) {
        int i3 = f97425 + 107;
        f97424 = i3 % 128;
        int i4 = i3 % 2;
        String referenceId = placement.getReferenceId();
        if (i4 != 0) {
            int i5 = 51 / 0;
        }
        return referenceId;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static String m91973(String str, int[] iArr, int i3, String str2) throws UnsupportedEncodingException {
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
                char[] cArr2 = f97428;
                int i4 = f97427;
                if (f97430) {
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
                if (f97429) {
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
        map.put(m91960(false, "\u0010\uffdd\u0000\ufff1\n\u0005\u0010\u0003\u0001", 105 - (ViewConfiguration.getTapTimeout() >> 16), 9 - TextUtils.indexOf("", "", 0, 0), 6 - ExpandableListView.getPackedPositionChild(0L)).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.ce.5
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13055ce.m91970((AdPayload) list.get(0));
            }
        });
        map.put(m91960(true, "\u0003￨\u000f\u000f￠\u0013\u0004\u0006", 102 - (ViewConfiguration.getLongPressTimeout() >> 16), 8 - KeyEvent.normalizeMetaState(0), 8 - (KeyEvent.getMaxKeyCode() >> 16)).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.ce.3
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13055ce.m91959((AppNode) list.get(0));
            }
        });
        map.put(m91973(null, null, 126 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), "\u0089\u0087¤\u0085\u0084\u0086\u009b\u0086\u0097\u0088\u0089\u008d\u0086\u0099\u0086\u0089£\u0088\u0086¢\u0097\u0088¡\u0085\u0086\u009f").intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.ce.1
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13055ce.m91968((AdPayload.CacheableReplacement) list.get(0));
            }
        });
        map.put(m91973(null, null, 175 - AndroidCharacter.getMirror('0'), "\u0084\u009f\u0091\u0088\u008d\u009b\u0088¡\u0085\u0086\u009f").intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.ce.4
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13055ce.m91967((AdPayload.AdUnit) list.get(0));
            }
        });
        map.put(m91960(true, "\ufffe￼\u0007￫\u000f\u0000\u0002\uffff￤\u000f\t\u0000\b\u0000", 107 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), 15 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), '7' - AndroidCharacter.getMirror('0')).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.ce.2
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13055ce.m91969((Placement) list.get(0));
            }
        });
        map.put(m91960(false, "\u000b\u0000\u0005\ufffe\n\ufffe￼\u000b￫￼\u0004\u0007\u0003\ufff8\u000b￼￪￼\u000b", (ViewConfiguration.getTouchSlop() >> 8) + InterfaceC13347c3.d.b.f99517h, 19 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), (Process.myTid() >> 22) + 5).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.ce.7
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13055ce.m91965((AdPayload.AdUnit) list.get(0));
            }
        });
        map.put(m91960(false, "\u0003\ufffe\uffff\t\u0003\r￬\uffff\u0011\ufffb\f\ufffe\uffff\ufffe\ufff0", 108 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), 15 - Color.alpha(0), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 4).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.ce.8
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return Boolean.valueOf(C13055ce.m91964((Placement) list.get(0)));
            }
        });
        f97425 = (f97424 + 83) % 128;
        return map;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ｋ */
    public final String mo91213() {
        f97424 = (f97425 + 15) % 128;
        try {
            String strM92851 = C13203hr.m92755().m92757().m92851(BuildConfig.class, m91960(true, "\uffdf\u0011￢\u0018\u0010\u000f\u0018\u0010\u0012\uffd8\uffde￢\u0018\u0010", 81 - TextUtils.getCapsMode("", 0, 0), 14 - View.MeasureSpec.makeMeasureSpec(0, 0), 9 - (ViewConfiguration.getTapTimeout() >> 16)).intern());
            int i3 = f97424 + 87;
            f97425 = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 24 / 0;
            }
            return strM92851;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:108:0x0437  */
    /* JADX WARN: Code duplicated, block: B:29:0x011b  */
    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﾇ */
    final Class mo91187(String str) {
        byte b3;
        switch (str.hashCode()) {
            case -1836618638:
                if (!str.equals(m91960(false, "\u0004\u0011\u0004\u000f\u0014ￜ\uffffￜ\ufffe\u000f", 106 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), (Process.myPid() >> 22) + 10, View.resolveSize(0, 0) + 5).intern())) {
                    b3 = -1;
                } else {
                    b3 = 0;
                }
                break;
            case -1791176561:
                if (!str.equals(m91960(true, "￢\u0013\u0006\u000f\u000f\u0002￣\u0005", 100 - Color.alpha(0), View.resolveSizeAndState(0, 0, 0) + 8, 7 - (ViewConfiguration.getPressedStateDuration() >> 16)).intern())) {
                    b3 = -1;
                } else {
                    int i3 = f97425 + 9;
                    f97424 = i3 % 128;
                    b3 = i3 % 2 == 0 ? (byte) 6 : (byte) 92;
                }
                break;
            case -1560947009:
                if (!str.equals(m91960(false, "\u000b\u0004ￍ\u0000\u0003\u0012ￍ￡\u0000\r\r\u0004\u0011\ufff5\b\u0004\u0016\u0002\u000e\fￍ\u0015\u0014\r\u0006", ExpandableListView.getPackedPositionType(0L) + 102, 25 - (ViewConfiguration.getKeyRepeatDelay() >> 16), 17 - Color.green(0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 10;
                }
                break;
            case -1494265129:
                if (!str.equals(m91973(null, null, (ViewConfiguration.getPressedStateDuration() >> 16) + 127, "\u008b\u0085\u0091\u009e\u0091\u0085\u0097\u0081\u0086\u0089\u009f\u0084\u0096 \u009d\u0091\u0096\u009d\u0089\u0088\u0084\u0087\u0086\u0085\u0084\u0091\u009d\u0093\u0082\u0088\u009d\u0086\u0089\u009f\u0084\u0096\u009e\u009d\u009b\u008c\u0097").intern())) {
                    b3 = -1;
                } else {
                    f97425 = (f97424 + 49) % 128;
                    b3 = Ascii.CAN;
                }
                break;
            case -1435839138:
                if (!str.equals(m91973(null, null, 127 - View.resolveSize(0, 0), "\u0082\u0081\u0084\u0086\u0086\u0087\u0097\u0093\u0089\u0089\u0096\u0095").intern())) {
                    b3 = -1;
                } else {
                    int i4 = f97424 + 3;
                    f97425 = i4 % 128;
                    if (i4 % 2 != 0) {
                        b3 = Ascii.f52489SI;
                    } else {
                        b3 = Ascii.ESC;
                    }
                }
                break;
            case -1179107681:
                if (!str.equals(m91973(null, null, 127 - (ViewConfiguration.getScrollBarSize() >> 8), "\u0093\u0082\u0081\u0086\u0089\u009f\u0084\u0096 ").intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52481EM;
                }
                break;
            case -609786639:
                if (!str.equals(m91960(false, "\u0003\ufff1\u0004\u0016\u0000\u0011\u0003\u0004\u0003￠", 102 - View.combineMeasuredStates(0, 0), 9 - Process.getGidForName(""), ((Process.getThreadPriority(0) + 20) >> 6) + 1).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.NAK;
                }
                break;
            case -498709917:
                if (!str.equals(m91960(true, "\r\u0007￢\u000b\ufffe\u0007\ufffe\r\f\u0002￥�ￚ\u0005\ufffa\u0002\r\u0002\r\f\u000b\ufffe", 108 - (ViewConfiguration.getTapTimeout() >> 16), ((byte) KeyEvent.getModifierMetaStateMask()) + Ascii.ETB, (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 2).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DC2;
                }
                break;
            case -498060603:
                if (!str.equals(m91973(null, null, 127 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), "\u0085\u0084\u0086\u009b\u0086\u0097\u0088\u0089\u008a").intern())) {
                    b3 = -1;
                } else {
                    int i5 = f97424 + 33;
                    f97425 = i5 % 128;
                    b3 = i5 % 2 != 0 ? Ascii.DC4 : (byte) 104;
                }
                break;
            case -486531311:
                if (!str.equals(m91973(null, null, 127 - (ViewConfiguration.getScrollDefaultDelay() >> 16), "\u0087\u0086\u0085\u0084\u0086\u0093\u0086\u0087\u008a\u009a\u0083\u0081\u0099\u0098").intern())) {
                    b3 = -1;
                } else {
                    b3 = 19;
                }
                break;
            case -393802555:
                if (!str.equals(m91973(null, null, TextUtils.lastIndexOf("", '0') + 128, "\u0087\u0086\u0084\u0086\u0085\u0093\u0091\u0094\u0082\u0081\u0082\u0086\u0082\u0087\u0088\u009c\u0086\u0099").intern())) {
                    b3 = -1;
                } else {
                    f97424 = (f97425 + 83) % 128;
                    b3 = Ascii.SYN;
                }
                break;
            case -43797322:
                if (!str.equals(m91960(true, "\u0001\u0004\uffff�\uffdf\u0010\n\u0001\t\u0001\uffff�\b\f\u0001￮\u0001\b\ufffe�", View.MeasureSpec.getSize(0) + 105, View.MeasureSpec.makeMeasureSpec(0, 0) + 20, 4 - TextUtils.lastIndexOf("", '0', 0)).intern())) {
                    b3 = -1;
                } else {
                    int i6 = f97425 + 61;
                    f97424 = i6 % 128;
                    b3 = i6 % 2 == 0 ? Ascii.f52490SO : (byte) 65;
                }
                break;
            case 307971376:
                if (!str.equals(m91973(null, null, (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 127, "\u0086\u0092\u0091\u0090\u0082\u0081\u0087\u0086\u0084\u0084\u0088\u008f").intern())) {
                    b3 = -1;
                } else {
                    b3 = 8;
                }
                break;
            case 320151695:
                if (!str.equals(m91973(null, null, 127 - (Process.myPid() >> 22), "\u0082\u0081\u0089\u0088\u0091\u0085\u0091\u0085\u0093\u0087\u0086\u0085\u0084\u0083").intern())) {
                    b3 = -1;
                } else {
                    b3 = 17;
                }
                break;
            case 324239304:
                if (!str.equals(m91973(null, null, (ViewConfiguration.getEdgeSlop() >> 16) + 127, "\u0087\u0086\u0084\u0086\u0085\u0093\u0091\u0094\u0082\u0081\u0086\u0093\u0088\u008f").intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52482FF;
                }
                break;
            case 389759008:
                if (!str.equals(m91973(null, null, 126 - TextUtils.indexOf((CharSequence) "", '0'), "\u0089\u0088\u0084\u0087\u0086\u0085\u0084\u0083\u0082\u0081").intern())) {
                    b3 = -1;
                } else {
                    int i7 = f97425 + 121;
                    f97424 = i7 % 128;
                    b3 = i7 % 2 == 0 ? (byte) 3 : (byte) 4;
                }
                break;
            case 484680813:
                if (!str.equals(m91960(true, "￡\u0014\u0005\u0013\u0013￡\u0004", 102 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), 7 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    b3 = 2;
                }
                break;
            case 870529955:
                if (!str.equals(m91973(null, null, 127 - Color.argb(0, 0, 0, 0), "\u0086\u0082\u008c\u008e\u008d\u008d\u0081").intern())) {
                    b3 = -1;
                } else {
                    b3 = 5;
                }
                break;
            case 961844241:
                if (!str.equals(m91960(true, "\u0013\u0001\u0005\ufff2\u000e\u0001\n\n�\uffde", Color.green(0) + 105, (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 9, (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 9).intern())) {
                    b3 = -1;
                } else {
                    b3 = 9;
                }
                break;
            case 989853769:
                if (!str.equals(m91960(false, "\u0004\u0011\r\u0000\u000bￍ\u0014\bￍ￠\u0003￠\u0002\u0013\b\u0015\b\u0013\u0018\u0002\u000e\fￍ\u0015\u0014\r\u0006\u000b\u0004ￍ\u0000\u0003\u0012ￍ\b\r\u0013", 102 - (Process.myPid() >> 22), 37 - (ViewConfiguration.getJumpTapTimeout() >> 16), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 18).intern())) {
                    b3 = -1;
                } else {
                    b3 = 1;
                }
                break;
            case 1205766784:
                if (!str.equals(m91960(true, "\uffd8￼\u0003\ufffe\u0005\f￭\u0010\u000b\u0000\r\u0000\u000b\ufffa", 110 - TextUtils.indexOf("", "", 0), TextUtils.indexOf("", "", 0) + 14, (KeyEvent.getMaxKeyCode() >> 16) + 7).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.ETB;
                }
                break;
            case 1208038126:
                if (!str.equals(m91960(false, "\u0010\t\u0002\u0007\u0000\ufff2\u0000�\uffde\u0007\u0004\u0000\t\u000f\ufff1", 105 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), 15 - TextUtils.indexOf("", "", 0, 0), View.MeasureSpec.getMode(0) + 14).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.ESC;
                }
                break;
            case 1442693170:
                if (!str.equals(m91973(null, null, View.combineMeasuredStates(0, 0) + 127, "\u0087\u0086\u0084\u0086\u0085\u0093\u0091\u0094\u0082\u0081\u0084\u0086\u0086\u0087\u0097\u0093\u0089\u0089\u0096\u0095").intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DLE;
                }
                break;
            case 1505622627:
                if (!str.equals(m91960(false, "￨\u0005\u000f\u0010\u0001\n\u0001\u000e\uffde�\n\n\u0001\u000e\uffdd\u0000", 105 - Color.alpha(0), 16 - (ViewConfiguration.getPressedStateDuration() >> 16), TextUtils.getOffsetAfter("", 0) + 8).intern())) {
                    b3 = -1;
                } else {
                    b3 = 7;
                }
                break;
            case 1839869899:
                if (!str.equals(m91973(null, null, (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 127, "\u0082\u0088\u008c\u0089\u008b\u0088\u008a\u0082\u0081").intern())) {
                    b3 = -1;
                } else {
                    f97425 = (f97424 + 119) % 128;
                }
                break;
            case 1853648591:
                if (!str.equals(m91973(null, null, KeyEvent.keyCodeFromString("") + 127, "\u0082\u0081\u0084\u0086\u0086\u0087\u0097\u0093\u0089\u0089\u0096\u0095\u0086\u0093\u0088\u008f").intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52480CR;
                }
                break;
            case 1930966324:
                if (!str.equals(m91960(false, "\n\u0003\b\u0001\uffdd\f\u0005\uffdf\b\u0005\u0001\n\u0010\ufff2\u0011", Color.red(0) + 105, 15 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 14).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.SUB;
                }
                break;
            case 1982630644:
                if (!str.equals(m91960(false, "\n￨\u0007\u0019\u000b\uffe7", 95 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), (ViewConfiguration.getScrollDefaultDelay() >> 16) + 6, (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    int i8 = f97424 + 125;
                    f97425 = i8 % 128;
                    b3 = i8 % 2 != 0 ? Ascii.f52493VT : (byte) 91;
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
                return AdAsset.class;
            case 3:
                return AdInternal.class;
            case 4:
                return AdPayload.class;
            case 5:
                return AppNode.class;
            case 6:
                return BannerAd.class;
            case 7:
                return BannerAdListener.class;
            case 8:
                int i9 = f97424 + 35;
                f97425 = i9 % 128;
                if (i9 % 2 != 0) {
                    return BannerAdSize.class;
                }
                throw null;
            case 9:
            case 10:
                return BannerView.class;
            case 11:
                return BaseAd.class;
            case 12:
                return BaseAdListener.class;
            case 13:
                return BaseFullscreenAd.class;
            case 14:
                return AdPayload.CacheableReplacement.class;
            case 15:
                return FullscreenAd.class;
            case 16:
                return FullscreenAdListener.class;
            case 17:
                return InterstitialAd.class;
            case 18:
                return InterstitialAdListener.class;
            case 19:
                return MRAIDPresenter.class;
            case 20:
                return Placement.class;
            case 21:
                return RewardedAd.class;
            case 22:
                return RewardedAdListener.class;
            case 23:
            case 24:
                return VungleActivity.class;
            case 25:
                return VungleAds.class;
            case 26:
                return VungleApiClient.class;
            case 27:
                return VungleWebClient.class;
            default:
                return null;
        }
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﾇ */
    final String mo91188() {
        int i3 = f97425 + 79;
        f97424 = i3 % 128;
        try {
            String str = i3 % 2 != 0 ? mo91213().split(m91960(false, "\u0000", 118 << TextUtils.lastIndexOf("", (char) 2, 0, 0), 16777217 >> Color.rgb(0, 1, 1), (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))).intern())[0] : mo91213().split(m91960(true, "\u0000", TextUtils.lastIndexOf("", '0', 0, 0) + 51, Color.rgb(0, 0, 0) + 16777217, (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))).intern())[0];
            int i4 = f97425 + 125;
            f97424 = i4 % 128;
            if (i4 % 2 == 0) {
                return str;
            }
            throw null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
