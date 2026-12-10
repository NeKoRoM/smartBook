package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.applovin.exoplayer2.common.base.Ascii;
import com.five_corp.ad.AdActivity;
import com.five_corp.ad.CreativeType;
import com.five_corp.ad.FiveAd;
import com.five_corp.ad.FiveAdConfig;
import com.five_corp.ad.FiveAdCustomLayout;
import com.five_corp.ad.FiveAdFormat;
import com.five_corp.ad.FiveAdInterface;
import com.five_corp.ad.FiveAdInterstitial;
import com.five_corp.ad.FiveAdInterstitialEventListener;
import com.five_corp.ad.FiveAdListener;
import com.five_corp.ad.FiveAdLoadListener;
import com.five_corp.ad.FiveAdState;
import com.five_corp.ad.FiveAdVideoReward;
import com.five_corp.ad.FiveAdVideoRewardEventListener;
import com.five_corp.ad.FiveAdViewEventListener;
import com.json.InterfaceC13347c3;
import io.appmetrica.analytics.BuildConfig;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import okhttp3.internal.p420ws.WebSocketProtocol;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.bp */
/* JADX INFO: loaded from: classes5.dex */
public final class C13039bp extends AbstractC13025bb {

    /* JADX INFO: renamed from: ﺙ */
    private static int f97118 = 1;

    /* JADX INFO: renamed from: ﻏ */
    private static int f97119 = 0;

    /* JADX INFO: renamed from: ﻛ */
    private static char f97121 = 6;

    /* JADX INFO: renamed from: ﾇ */
    private static char[] f97123 = {'F', 'i', 'v', 'e', 'A', 'd', 'C', 'r', 'a', 't', 'T', 'y', 'p', 'o', 'n', 'f', 'g', 'u', 's', 'm', 'L', 'I', 'c', 'V', 'R', 'w', 'E', 'S', 'l', 'G', 'H', 'J', 'K', 'M', 'N', 'O'};

    /* JADX INFO: renamed from: ﻐ */
    private static boolean f97120 = true;

    /* JADX INFO: renamed from: ﱡ */
    private static boolean f97117 = true;

    /* JADX INFO: renamed from: ｋ */
    private static int f97122 = 299;

    /* JADX INFO: renamed from: ﾒ */
    private static char[] f97124 = {398, 410, 408, 345, 401, 404, 417, 400, 394, 413, 411, 396, 399, 369, 364, 366, 416, 414, 415, 375, 420, 372, 409, 407, 382, 368, 385, 381, 418, 402, 379, 377};

    public C13039bp(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﮐ */
    private static FiveAd m91560() {
        int i3 = f97119 + 57;
        f97118 = i3 % 128;
        if (i3 % 2 == 0) {
            FiveAd.getSingleton();
            throw null;
        }
        FiveAd singleton = FiveAd.getSingleton();
        f97118 = (f97119 + 95) % 128;
        return singleton;
    }

    /* JADX INFO: renamed from: ﮐ */
    private static String m91561(FiveAdInterface fiveAdInterface) {
        f97119 = (f97118 + 71) % 128;
        String slotId = fiveAdInterface.getSlotId();
        f97118 = (f97119 + 73) % 128;
        return slotId;
    }

    /* JADX INFO: renamed from: ﱟ */
    private static FiveAdListener m91562(FiveAdInterface fiveAdInterface) {
        int i3 = f97118 + 119;
        f97119 = i3 % 128;
        if (i3 % 2 == 0) {
            return fiveAdInterface.getListener();
        }
        fiveAdInterface.getListener();
        throw null;
    }

    /* JADX INFO: renamed from: ﱡ */
    private static CreativeType m91563(FiveAdInterface fiveAdInterface) {
        int i3 = f97119 + 79;
        f97118 = i3 % 128;
        if (i3 % 2 != 0) {
            return fiveAdInterface.getCreativeType();
        }
        fiveAdInterface.getCreativeType();
        throw null;
    }

    /* JADX INFO: renamed from: ﱡ */
    static /* synthetic */ FiveAd m91564() {
        f97119 = (f97118 + 29) % 128;
        FiveAd fiveAdM91560 = m91560();
        f97119 = (f97118 + 125) % 128;
        return fiveAdM91560;
    }

    /* JADX INFO: renamed from: ﺙ */
    private static String m91565(FiveAdInterface fiveAdInterface) {
        int i3 = f97119 + 31;
        f97118 = i3 % 128;
        if (i3 % 2 == 0) {
            fiveAdInterface.getAdParameter();
            throw null;
        }
        String adParameter = fiveAdInterface.getAdParameter();
        int i4 = f97118 + 3;
        f97119 = i4 % 128;
        if (i4 % 2 == 0) {
            return adParameter;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻏ */
    private static String m91566(FiveAdInterface fiveAdInterface) {
        f97118 = (f97119 + 75) % 128;
        String fiveAdTag = fiveAdInterface.getFiveAdTag();
        f97118 = (f97119 + 105) % 128;
        return fiveAdTag;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static String m91567(int i3, byte b3, String str) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13185h.f98353) {
            try {
                char[] cArr2 = f97123;
                char c3 = f97121;
                char[] cArr3 = new char[i3];
                if (i3 % 2 != 0) {
                    i3--;
                    cArr3[i3] = (char) (cArr[i3] - b3);
                }
                if (i3 > 1) {
                    C13185h.f98356 = 0;
                    while (true) {
                        int i4 = C13185h.f98356;
                        if (i4 >= i3) {
                            break;
                        }
                        C13185h.f98355 = cArr[i4];
                        C13185h.f98358 = cArr[C13185h.f98356 + 1];
                        if (C13185h.f98355 == C13185h.f98358) {
                            cArr3[C13185h.f98356] = (char) (C13185h.f98355 - b3);
                            cArr3[C13185h.f98356 + 1] = (char) (C13185h.f98358 - b3);
                        } else {
                            C13185h.f98359 = C13185h.f98355 / c3;
                            C13185h.f98354 = C13185h.f98355 % c3;
                            C13185h.f98357 = C13185h.f98358 / c3;
                            C13185h.f98352 = C13185h.f98358 % c3;
                            if (C13185h.f98354 == C13185h.f98352) {
                                C13185h.f98359 = ((C13185h.f98359 + c3) - 1) % c3;
                                C13185h.f98357 = ((C13185h.f98357 + c3) - 1) % c3;
                                int i5 = (C13185h.f98359 * c3) + C13185h.f98354;
                                int i6 = (C13185h.f98357 * c3) + C13185h.f98352;
                                int i7 = C13185h.f98356;
                                cArr3[i7] = cArr2[i5];
                                cArr3[i7 + 1] = cArr2[i6];
                            } else if (C13185h.f98359 == C13185h.f98357) {
                                C13185h.f98354 = ((C13185h.f98354 + c3) - 1) % c3;
                                C13185h.f98352 = ((C13185h.f98352 + c3) - 1) % c3;
                                int i8 = (C13185h.f98359 * c3) + C13185h.f98354;
                                int i9 = (C13185h.f98357 * c3) + C13185h.f98352;
                                int i10 = C13185h.f98356;
                                cArr3[i10] = cArr2[i8];
                                cArr3[i10 + 1] = cArr2[i9];
                            } else {
                                int i11 = (C13185h.f98359 * c3) + C13185h.f98352;
                                int i12 = (C13185h.f98357 * c3) + C13185h.f98354;
                                int i13 = C13185h.f98356;
                                cArr3[i13] = cArr2[i11];
                                cArr3[i13 + 1] = cArr2[i12];
                            }
                        }
                        C13185h.f98356 += 2;
                    }
                }
                str2 = new String(cArr3);
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﻐ */
    static /* synthetic */ String m91568(FiveAdInterface fiveAdInterface) {
        int i3 = f97119 + InterfaceC13347c3.d.b.f99513d;
        f97118 = i3 % 128;
        if (i3 % 2 == 0) {
            m91561(fiveAdInterface);
            throw null;
        }
        String strM91561 = m91561(fiveAdInterface);
        int i4 = f97119 + 61;
        f97118 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 40 / 0;
        }
        return strM91561;
    }

    /* JADX INFO: renamed from: ﻐ */
    static /* synthetic */ void m91569(FiveAdInterface fiveAdInterface, FiveAdListener fiveAdListener) {
        int i3 = f97119 + 117;
        f97118 = i3 % 128;
        int i4 = i3 % 2;
        m91576(fiveAdInterface, fiveAdListener);
        if (i4 == 0) {
            int i5 = 96 / 0;
        }
    }

    /* JADX INFO: renamed from: ﻐ */
    static /* synthetic */ void m91570(FiveAdInterface fiveAdInterface, FiveAdLoadListener fiveAdLoadListener) {
        int i3 = f97118 + 23;
        f97119 = i3 % 128;
        int i4 = i3 % 2;
        m91583(fiveAdInterface, fiveAdLoadListener);
        if (i4 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻐ */
    static /* synthetic */ void m91571(FiveAdInterface fiveAdInterface, FiveAdViewEventListener fiveAdViewEventListener) {
        f97119 = (f97118 + 1) % 128;
        m91577(fiveAdInterface, fiveAdViewEventListener);
        int i3 = f97118 + InterfaceC13347c3.d.b.f99513d;
        f97119 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 24 / 0;
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ FiveAdListener m91572(FiveAdInterface fiveAdInterface) {
        int i3 = f97119 + BuildConfig.API_LEVEL;
        f97118 = i3 % 128;
        if (i3 % 2 != 0) {
            return m91562(fiveAdInterface);
        }
        m91562(fiveAdInterface);
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ String m91573(FiveAdConfig fiveAdConfig) {
        f97118 = (f97119 + 13) % 128;
        String strM91581 = m91581(fiveAdConfig);
        int i3 = f97119 + 97;
        f97118 = i3 % 128;
        if (i3 % 2 != 0) {
            return strM91581;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ */
    private static String m91574(FiveAdCustomLayout fiveAdCustomLayout) {
        int i3 = f97119 + 85;
        f97118 = i3 % 128;
        if (i3 % 2 == 0) {
            fiveAdCustomLayout.getAdvertiserName();
            throw null;
        }
        String advertiserName = fiveAdCustomLayout.getAdvertiserName();
        int i4 = f97118 + 55;
        f97119 = i4 % 128;
        if (i4 % 2 == 0) {
            return advertiserName;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ String m91575(FiveAdInterface fiveAdInterface) {
        int i3 = f97118 + 83;
        f97119 = i3 % 128;
        int i4 = i3 % 2;
        String strM91565 = m91565(fiveAdInterface);
        if (i4 != 0) {
            int i5 = 0 / 0;
        }
        return strM91565;
    }

    /* JADX INFO: renamed from: ｋ */
    private static void m91576(FiveAdInterface fiveAdInterface, FiveAdListener fiveAdListener) {
        int i3 = f97119 + 37;
        f97118 = i3 % 128;
        int i4 = i3 % 2;
        fiveAdInterface.setListener(fiveAdListener);
        if (i4 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ */
    private static void m91577(FiveAdInterface fiveAdInterface, FiveAdViewEventListener fiveAdViewEventListener) {
        int i3 = f97118 + 23;
        f97119 = i3 % 128;
        int i4 = i3 % 2;
        fiveAdInterface.setViewEventListener(fiveAdViewEventListener);
        if (i4 != 0) {
            int i5 = 66 / 0;
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ String m91578(FiveAdInterface fiveAdInterface) {
        int i3 = f97118 + 91;
        f97119 = i3 % 128;
        if (i3 % 2 == 0) {
            return m91566(fiveAdInterface);
        }
        m91566(fiveAdInterface);
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ */
    private static String m91579(String str, int[] iArr, int i3, String str2) throws UnsupportedEncodingException {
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
                char[] cArr2 = f97124;
                int i4 = f97122;
                if (f97117) {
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
                if (f97120) {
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
    static /* synthetic */ CreativeType m91580(FiveAdInterface fiveAdInterface) {
        int i3 = f97118 + 17;
        f97119 = i3 % 128;
        int i4 = i3 % 2;
        CreativeType creativeTypeM91563 = m91563(fiveAdInterface);
        if (i4 != 0) {
            int i5 = 39 / 0;
        }
        f97118 = (f97119 + 97) % 128;
        return creativeTypeM91563;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static String m91581(FiveAdConfig fiveAdConfig) {
        int i3 = f97118 + 65;
        f97119 = i3 % 128;
        int i4 = i3 % 2;
        String str = fiveAdConfig.appId;
        if (i4 != 0) {
            throw null;
        }
        f97118 = (f97119 + 3) % 128;
        return str;
    }

    /* JADX INFO: renamed from: ﾒ */
    static /* synthetic */ String m91582(FiveAdCustomLayout fiveAdCustomLayout) {
        f97119 = (f97118 + 93) % 128;
        String strM91574 = m91574(fiveAdCustomLayout);
        int i3 = f97118 + 9;
        f97119 = i3 % 128;
        if (i3 % 2 == 0) {
            return strM91574;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static void m91583(FiveAdInterface fiveAdInterface, FiveAdLoadListener fiveAdLoadListener) {
        f97118 = (f97119 + 117) % 128;
        fiveAdInterface.setLoadListener(fiveAdLoadListener);
        int i3 = f97118 + 91;
        f97119 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﻐ */
    final Map<String, AbstractC13025bb.a> mo91186() {
        HashMap map = new HashMap();
        map.put(m91579(null, null, TextUtils.indexOf("", "", 0) + 127, "\u009e\u0086\u0085\u0097\u0082\u0090\u008d\u008f\u0083\u0082\u008a\u008e\u008d\u0096\u008b\u008b\u008f\u0093\u0088\u009e").intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bp.4
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13039bp.m91573((FiveAdConfig) list.get(0));
            }
        });
        map.put(m91579(null, null, Color.argb(0, 0, 0, 0) + 127, "\u008d\u0096\u0093\u0082\u0098\u0099\u0088\u0081\u008c\u0085\u008a\u0088\u0093\u0097\u0096\u008d\u008f\u0088\u0087\u0086\u008e\u0093\u0088\u009e").intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bp.3
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13039bp.m91568((FiveAdInterface) list.get(0));
            }
        });
        map.put(m91567(20 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), (byte) (73 - (ViewConfiguration.getKeyRepeatDelay() >> 16)), "\u000f\u0004\u0006\u0003\u0002\u0003\u0004\u0005\u0003\u0017\u000f\b\u0001\t\u000e\t\u0015\u0004\u000b\t°").intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bp.1
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13039bp.m91578((FiveAdInterface) list.get(0));
            }
        });
        map.put(m91567(30 - KeyEvent.getDeadChar(0, 0), (byte) (KeyEvent.keyCodeFromString("") + InterfaceC13347c3.d.b.f99516g), "\u000f\u0004\u0006\u0003\u0002\u0003\u0004\u0005\u0003\u0017\u000f\b\u0001\t\u000e\t\u0015\u0004\u0007\b\u0002\t\u0007\u0003\u0003\u0004\u000b\u0006\u000f\u0000").intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bp.9
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13039bp.m91580((FiveAdInterface) list.get(0));
            }
        });
        map.put(m91579(null, null, 126 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), "\u008a\u0088\u0093\u0088\u0083\u008c\u008a\u008c\u009f\u008d\u008f\u0088\u0081\u008c\u0085\u008a\u0088\u0093\u0097\u0096\u008d\u008f\u0088\u0087\u0086\u008e\u0093\u0088\u009e").intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bp.8
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13039bp.m91575((FiveAdInterface) list.get(0));
            }
        });
        map.put(m91567(TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 27, (byte) ((ViewConfiguration.getScrollDefaultDelay() >> 16) + 4), "\u000f\u0004\u0006\u0003\u0002\u0003\u0004\u0005\u0003\u0017\u000f\b\u0001\t\u000e\t\u0015\u0004\u0013\u0002\u0015\u0006\u0002\u000f\u0001\t").intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bp.6
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13039bp.m91572((FiveAdInterface) list.get(0));
            }
        });
        map.put(m91567((ViewConfiguration.getWindowTouchSlop() >> 8) + 26, (byte) (115 - KeyEvent.getDeadChar(0, 0)), "\u0015\u0000\u0006\u0003\u0002\u0003\u0004\u0005\u0003\u0017\u000f\b\u0001\t\u000e\t\u0015\u0004\u0013\u0002\u0015\u0006\u0002\u000f\u0001\t").intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bp.7
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                C13039bp.m91569((FiveAdInterface) list.get(0), (FiveAdListener) list.get(1));
                return null;
            }
        });
        map.put(m91567(Drawable.resolveOpacity(0, 0) + 18, (byte) (View.getDefaultSize(0, 0) + 84), "\u000f\u0004\u0006\u0003\u0002\u0003\u0004\u0005\u0003\u001d\u0002\r\u0016\"\t\u000f\u000e\u000f").intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bp.10
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13039bp.m91564();
            }
        });
        map.put(m91579(null, null, (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + WebSocketProtocol.PAYLOAD_SHORT, "\u0088\u0083\u008c \u008a\u0088\u0092\u0086\u0093\u008a\u0088\u0087\u008d\u008f\u0093\u0091\u0082\u0095\u008c\u0094\u0083\u0082\u0093\u0092\u0091\u0090\u008d\u008f\u0088\u0087\u0086\u008e\u0093\u0088\u009e").intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bp.15
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13039bp.m91582((FiveAdCustomLayout) list.get(0));
            }
        });
        map.put(m91579(null, null, (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 127, "\u008a\u0088\u0097\u0088\u0093\u0092\u0086\u0094\u008d\u008c\u0082\u0094\u0093\u0088\u0092").intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bp.5
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                C13039bp.m91570((FiveAdInterface) list.get(0), (FiveAdLoadListener) list.get(1));
                return null;
            }
        });
        map.put(m91567((ViewConfiguration.getEdgeSlop() >> 16) + 20, (byte) (ImageFormat.getBitsPerPixel(0) + 91), "\u0015\u0000\u000b\u0015\u0002\u0004\u001a\u001b\u0003\u0004\u000f\b\u0013\u0002\u0015\u0006\u0002\u000f\u0001\t").intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bp.2
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                C13039bp.m91571((FiveAdInterface) list.get(0), (FiveAdViewEventListener) list.get(1));
                return null;
            }
        });
        f97119 = (f97118 + 11) % 128;
        return map;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:39:0x0167  */
    /* JADX WARN: Code duplicated, block: B:72:0x0280  */
    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﾇ */
    final Class mo91187(String str) {
        int iHashCode = str.hashCode();
        byte b3 = Ascii.f52482FF;
        switch (iHashCode) {
            case -1836618638:
                if (!str.equals(m91567(TextUtils.getCapsMode("", 0, 0) + 10, (byte) (70 - (KeyEvent.getMaxKeyCode() >> 16)), "\u0005\u0000\n\u001c\u0007\u0003\u0003\u0002\n\u0006").intern())) {
                    b3 = -1;
                } else {
                    int i3 = f97119 + 35;
                    f97118 = i3 % 128;
                    if (i3 % 2 != 0) {
                        b3 = Ascii.f52480CR;
                    } else {
                        b3 = 77;
                    }
                }
                break;
            case -1782131271:
                if (!str.equals(m91579(null, null, (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 127, "\u008a\u0088\u0097\u0088\u0093\u0092\u0086\u0094\u0093\u0097\u0088\u0087\u009a\u008d\u008a\u008c\u009d\u0088\u009c\u0082\u0088\u008d\u0086\u009b\u008d\u008f\u0088\u0087\u0086\u008e").intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DLE;
                }
                break;
            case -962125644:
                if (!str.equals(m91567(23 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), (byte) (119 - MotionEvent.axisFromString("")), "\u0001\u0002\u0003\u0004\u0005\u0000\u0013\u0005\u0001\u001b \b\u0002\u000f\b\u0015\u0000\u0013\u000f\t\u000f\u0002ê").intern())) {
                    b3 = -1;
                }
                break;
            case -939888073:
                if (!str.equals(m91567(View.resolveSizeAndState(0, 0, 0) + 12, (byte) (112 - TextUtils.getTrimmedLength("")), "\u0001\u0002\u0003\u0004\u0005\u0000\u0007\f\u000f\u0010\u0004\r").intern())) {
                    b3 = -1;
                } else {
                    f97118 = (f97119 + 23) % 128;
                    b3 = 2;
                }
                break;
            case -853874964:
                if (!str.equals(m91579(null, null, 127 - Drawable.resolveOpacity(0, 0), "\u0093\u008c\u0083\u008a\u0082\u008e\u008d\u008f\u0088\u0087\u0086\u008e").intern())) {
                    b3 = -1;
                } else {
                    b3 = 5;
                }
                break;
            case -735613671:
                if (!str.equals(m91579(null, null, TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 128, "\u0095\u0093\u0086\u0087\u0086\u0093\u0081\u008f\u008d\u008f\u0084\u008d\u008c\u0084\u008b\u008a\u0082\u0081\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081").intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52490SO;
                }
                break;
            case -624329424:
                if (!str.equals(m91567(ExpandableListView.getPackedPositionChild(0L) + 19, (byte) ((ViewConfiguration.getDoubleTapTimeout() >> 16) + 89), "\u0001\u0002\u0003\u0004\u0005\u0000\u000b\f\u0015\u0006\u0013\u0019\u001a\u000e\u0007\u0011\u000f\u000b").intern())) {
                    b3 = -1;
                } else {
                    b3 = 3;
                }
                break;
            case -295916403:
                if (!str.equals(m91579(null, null, 126 - TextUtils.indexOf((CharSequence) "", '0'), "\u008a\u0088\u0097\u0088\u0093\u0092\u0086\u0094\u0093\u0097\u0088\u0087\u009a\u0098\u008c\u0086\u0093\u0086\u0093\u0092\u008a\u0088\u0093\u0097\u0096\u008d\u008f\u0088\u0087\u0086\u008e").intern())) {
                    b3 = -1;
                } else {
                    int i4 = f97119 + 61;
                    f97118 = i4 % 128;
                    b3 = i4 % 2 != 0 ? Ascii.f52489SI : (byte) 107;
                }
                break;
            case -189625759:
                if (!str.equals(m91579(null, null, 127 - (Process.myPid() >> 22), "\u0098\u008c\u0086\u0093\u0086\u0093\u0092\u008a\u0088\u0093\u0097\u0096\u008d\u008f\u0088\u0087\u0086\u008e").intern())) {
                    b3 = -1;
                } else {
                    int i5 = f97119 + 1;
                    f97118 = i5 % 128;
                    if (i5 % 2 != 0) {
                        b3 = 7;
                    } else {
                        b3 = 77;
                    }
                }
                break;
            case -6611420:
                if (!str.equals(m91567(View.MeasureSpec.getMode(0) + 15, (byte) (72 - (ViewConfiguration.getEdgeSlop() >> 16)), "\u0001\u0002\u0003\u0004\u0005\u0000\u0014\u000f\u000f\t\t\r\n\u0014\u00ad").intern())) {
                    b3 = -1;
                } else {
                    int i6 = f97118 + 3;
                    f97119 = i6 % 128;
                    b3 = i6 % 2 == 0 ? (byte) 6 : Ascii.f52481EM;
                }
                break;
            case 636996201:
                if (!str.equals(m91567((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 15, (byte) (116 - Drawable.resolveOpacity(0, 0)), "\u0001\u0002\u0003\u0004\u0005\u0000\u0013\u0002\u0015\u0006\u0002\u000f\u0001\t").intern())) {
                    b3 = -1;
                } else {
                    b3 = 8;
                }
                break;
            case 890103511:
                if (!str.equals(m91579(null, null, 126 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), "\u0093\u0091\u0082\u0095\u008c\u0094\u0083\u0082\u0093\u0092\u0091\u0090\u008d\u008f\u0088\u0087\u0086\u008e\u0084\u008d\u008c\u0084\u008b\u008a\u0082\u0081\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081").intern())) {
                    b3 = -1;
                } else {
                    f97118 = (f97119 + 101) % 128;
                    b3 = 4;
                }
                break;
            case 1252059573:
                if (!str.equals(m91567(17 - TextUtils.getOffsetBefore("", 0), (byte) (ImageFormat.getBitsPerPixel(0) + 93), "\u0001\u0002\u0003\u0004\u0005\u0000\u0013\u0005\u0000\u0004\f\u0019\u0001\u001b\t\bÀ").intern())) {
                    b3 = -1;
                } else {
                    b3 = 9;
                }
                break;
            case 1508614908:
                if (!str.equals(m91579(null, null, 127 - View.getDefaultSize(0, 0), "\u0088\u0093\u008c\u0093\u0099\u008d\u008f\u0088\u0087\u0086\u008e").intern())) {
                    b3 = -1;
                } else {
                    b3 = 10;
                }
                break;
            case 1835584239:
                if (!str.equals(m91567(KeyEvent.getDeadChar(0, 0) + 18, (byte) (Color.red(0) + 92), "\u0001\u0002\u0003\u0004\u0005\u0000\u0013\u000e\u000b\u0002\u0013\u0002\u0015\u0006\u0002\u000f\u0001\t").intern())) {
                    b3 = -1;
                } else {
                    int i7 = f97119 + 113;
                    f97118 = i7 % 128;
                    b3 = i7 % 2 != 0 ? Ascii.f52493VT : (byte) 118;
                }
                break;
            case 1942443945:
                if (!str.equals(m91567((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 11, (byte) (Color.argb(0, 0, 0, 0) + 50), "\u0007\b\u0002\t\u0007\u0003\u0003\u0004\u000b\u0006\u000f\u0000").intern())) {
                    b3 = -1;
                } else {
                    b3 = 1;
                }
                break;
            case 2104624789:
                if (!str.equals(m91567(6 - (ViewConfiguration.getScrollDefaultDelay() >> 16), (byte) (122 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), "\u0001\u0002\u0003\u0004\u0005\u0000").intern())) {
                    b3 = -1;
                } else {
                    b3 = 0;
                }
                break;
            default:
                b3 = -1;
                break;
        }
        switch (b3) {
            case 0:
                return FiveAd.class;
            case 1:
                int i8 = f97119 + 75;
                f97118 = i8 % 128;
                if (i8 % 2 != 0) {
                    return CreativeType.class;
                }
                throw null;
            case 2:
                return FiveAdConfig.class;
            case 3:
            case 4:
                return FiveAdCustomLayout.class;
            case 5:
                return FiveAdFormat.class;
            case 6:
                return FiveAdInterface.class;
            case 7:
                return FiveAdInterstitial.class;
            case 8:
                return FiveAdListener.class;
            case 9:
                return FiveAdVideoReward.class;
            case 10:
                return FiveAdState.class;
            case 11:
                return FiveAdLoadListener.class;
            case 12:
                return FiveAdViewEventListener.class;
            case 13:
            case 14:
                return AdActivity.class;
            case 15:
                return FiveAdInterstitialEventListener.class;
            case 16:
                return FiveAdVideoRewardEventListener.class;
            default:
                return null;
        }
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﾇ */
    public final String mo91188() {
        f97119 = (f97118 + 47) % 128;
        String sdkSemanticVersion = FiveAd.getSdkSemanticVersion();
        int i3 = f97118 + 97;
        f97119 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 67 / 0;
        }
        return sdkSemanticVersion;
    }
}
