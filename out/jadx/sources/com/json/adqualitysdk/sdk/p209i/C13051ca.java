package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.InterfaceC13347c3;
import com.tapjoy.TJActionRequest;
import com.tapjoy.TJAdUnit;
import com.tapjoy.TJAdUnitActivity;
import com.tapjoy.TJAdUnitJSBridge;
import com.tapjoy.TJAwardCurrencyListener;
import com.tapjoy.TJContentActivity;
import com.tapjoy.TJCurrency;
import com.tapjoy.TJPlacement;
import com.tapjoy.TJPlacementData;
import com.tapjoy.TJPlacementListener;
import com.tapjoy.TJPlacementVideoListener;
import com.tapjoy.TJSplitWebView;
import com.tapjoy.TJVideoListener;
import com.tapjoy.TJWebView;
import com.tapjoy.Tapjoy;
import com.tapjoy.mraid.view.ActionHandler;
import com.tapjoy.mraid.view.Browser;
import com.tapjoy.mraid.view.MraidView;
import io.appmetrica.analytics.BuildConfig;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ca */
/* JADX INFO: loaded from: classes6.dex */
public final class C13051ca extends AbstractC13025bb {

    /* JADX INFO: renamed from: ﺙ */
    private static int f97361 = 0;

    /* JADX INFO: renamed from: ﻏ */
    private static int f97362 = 1;

    /* JADX INFO: renamed from: ﻐ */
    private static char f97363 = 34538;

    /* JADX INFO: renamed from: ﻛ */
    private static char f97364 = 36155;

    /* JADX INFO: renamed from: ｋ */
    private static char f97365 = 47474;

    /* JADX INFO: renamed from: ﾇ */
    private static char f97366 = 32777;

    /* JADX INFO: renamed from: ﾒ */
    private static int f97367 = 12;

    public C13051ca(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﮐ */
    private static TJPlacementVideoListener m91892(TJPlacement tJPlacement) {
        int i3 = f97361 + InterfaceC13347c3.d.b.f99513d;
        f97362 = i3 % 128;
        int i4 = i3 % 2;
        TJPlacementVideoListener videoListener = tJPlacement.getVideoListener();
        if (i4 == 0) {
            int i5 = 71 / 0;
        }
        return videoListener;
    }

    /* JADX INFO: renamed from: ﺙ */
    private static String m91893(TJPlacementData tJPlacementData) {
        f97361 = (f97362 + 89) % 128;
        String httpResponse = tJPlacementData.getHttpResponse();
        f97361 = (f97362 + 19) % 128;
        return httpResponse;
    }

    /* JADX INFO: renamed from: ﻐ */
    static /* synthetic */ String m91894(TJPlacement tJPlacement) {
        f97361 = (f97362 + 51) % 128;
        String strM91898 = m91898(tJPlacement);
        int i3 = f97362 + 87;
        f97361 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 31 / 0;
        }
        return strM91898;
    }

    /* JADX INFO: renamed from: ﻐ */
    static /* synthetic */ String m91895(TJPlacementData tJPlacementData) {
        f97361 = (f97362 + 77) % 128;
        String strM91899 = m91899(tJPlacementData);
        f97362 = (f97361 + 45) % 128;
        return strM91899;
    }

    /* JADX INFO: renamed from: ﻐ */
    static /* synthetic */ String m91896(TJSplitWebView tJSplitWebView) {
        int i3 = f97361 + 51;
        f97362 = i3 % 128;
        int i4 = i3 % 2;
        String strM91909 = m91909(tJSplitWebView);
        if (i4 == 0) {
            int i5 = 74 / 0;
        }
        int i6 = f97362 + 89;
        f97361 = i6 % 128;
        if (i6 % 2 == 0) {
            return strM91909;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static void m91897(TJPlacement tJPlacement, TJPlacementVideoListener tJPlacementVideoListener) {
        int i3 = f97361 + 79;
        f97362 = i3 % 128;
        int i4 = i3 % 2;
        tJPlacement.setVideoListener(tJPlacementVideoListener);
        if (i4 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    private static String m91898(TJPlacement tJPlacement) {
        f97362 = (f97361 + 51) % 128;
        String name = tJPlacement.getName();
        int i3 = f97362 + 37;
        f97361 = i3 % 128;
        if (i3 % 2 == 0) {
            return name;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ */
    private static String m91899(TJPlacementData tJPlacementData) {
        int i3 = f97362 + 9;
        f97361 = i3 % 128;
        int i4 = i3 % 2;
        String placementName = tJPlacementData.getPlacementName();
        if (i4 != 0) {
            int i5 = 97 / 0;
        }
        return placementName;
    }

    /* JADX INFO: renamed from: ﻛ */
    private static String m91900(String str, int i3) {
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
                            char c5 = (char) (c3 - (((c4 + i5) ^ ((c4 << 4) + f97363)) ^ ((c4 >>> 5) + f97364)));
                            cArr3[1] = c5;
                            cArr3[0] = (char) (c4 - (((c5 >>> 5) + f97365) ^ ((c5 + i5) ^ ((c5 << 4) + f97366))));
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

    /* JADX INFO: renamed from: ｋ */
    private static TJPlacementListener m91901(TJPlacement tJPlacement) {
        f97361 = (f97362 + 123) % 128;
        TJPlacementListener listener = tJPlacement.getListener();
        int i3 = f97362 + 37;
        f97361 = i3 % 128;
        if (i3 % 2 == 0) {
            return listener;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ String m91902(TJPlacementData tJPlacementData) {
        f97362 = (f97361 + 55) % 128;
        String strM91893 = m91893(tJPlacementData);
        int i3 = f97362 + 25;
        f97361 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 59 / 0;
        }
        return strM91893;
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ void m91903(TJPlacement tJPlacement, TJPlacementVideoListener tJPlacementVideoListener) {
        int i3 = f97361 + 71;
        f97362 = i3 % 128;
        int i4 = i3 % 2;
        m91897(tJPlacement, tJPlacementVideoListener);
        if (i4 == 0) {
            int i5 = 84 / 0;
        }
        int i6 = f97361 + BuildConfig.API_LEVEL;
        f97362 = i6 % 128;
        if (i6 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ TJPlacementListener m91904(TJPlacement tJPlacement) {
        f97361 = (f97362 + 85) % 128;
        TJPlacementListener tJPlacementListenerM91901 = m91901(tJPlacement);
        f97362 = (f97361 + 61) % 128;
        return tJPlacementListenerM91901;
    }

    /* JADX INFO: renamed from: ﾇ */
    private static String m91905(TJPlacementData tJPlacementData) {
        int i3 = f97361 + 113;
        f97362 = i3 % 128;
        int i4 = i3 % 2;
        String url = tJPlacementData.getUrl();
        if (i4 == 0) {
            int i5 = 75 / 0;
        }
        f97361 = (f97362 + 91) % 128;
        return url;
    }

    /* JADX INFO: renamed from: ﾇ */
    private static String m91906(boolean z2, String str, int i3, int i4, int i5) {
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
                    cArr2[i7] = (char) (cArr2[i7] - f97367);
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

    /* JADX INFO: renamed from: ﾒ */
    static /* synthetic */ TJPlacementVideoListener m91907(TJPlacement tJPlacement) {
        int i3 = f97362 + 73;
        f97361 = i3 % 128;
        int i4 = i3 % 2;
        TJPlacementVideoListener tJPlacementVideoListenerM91892 = m91892(tJPlacement);
        if (i4 != 0) {
            int i5 = 10 / 0;
        }
        return tJPlacementVideoListenerM91892;
    }

    /* JADX INFO: renamed from: ﾒ */
    static /* synthetic */ String m91908(TJPlacementData tJPlacementData) {
        int i3 = f97362 + 59;
        f97361 = i3 % 128;
        int i4 = i3 % 2;
        String strM91905 = m91905(tJPlacementData);
        if (i4 != 0) {
            int i5 = 27 / 0;
        }
        return strM91905;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static String m91909(TJSplitWebView tJSplitWebView) {
        f97362 = (f97361 + 23) % 128;
        String lastUrl = tJSplitWebView.getLastUrl();
        f97362 = (f97361 + 45) % 128;
        return lastUrl;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﻐ */
    final Map<String, AbstractC13025bb.a> mo91186() {
        HashMap map = new HashMap();
        map.put(m91900("秋閫隿啪젥縂쬓ꁅ䚽남ໃ㙦⛘ᎆ䚽남", 16 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.ca.4
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13051ca.m91895((TJPlacementData) list.get(0));
            }
        });
        map.put(m91900("秋閫믏\uf10dᄄ룰", View.MeasureSpec.getMode(0) + 6).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.ca.5
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13051ca.m91908((TJPlacementData) list.get(0));
            }
        });
        map.put(m91900("秋閫㐶㹷봑ﱑ컽닔﵇꼘\uf604읂᱀䖥\ue399萩", TextUtils.getOffsetAfter("", 0) + 15).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.ca.3
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13051ca.m91902((TJPlacementData) list.get(0));
            }
        });
        map.put(m91906(true, "￪\u0010\u0001\u0003\u0001\t�", TextUtils.getOffsetBefore("", 0) + InterfaceC13347c3.d.b.f99519j, 7 - (Process.myPid() >> 22), 4 - Gravity.getAbsoluteGravity(0, 0)).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.ca.2
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13051ca.m91894((TJPlacement) list.get(0));
            }
        });
        map.put(m91906(true, "\u0000￣\u000b￼\ufffe\t￼\u0005￼\u000b\n", (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 116, 11 - View.combineMeasuredStates(0, 0), TextUtils.getOffsetAfter("", 0) + 5).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.ca.1
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13051ca.m91904((TJPlacement) list.get(0));
            }
        });
        map.put(m91906(false, "\ufffe\u000b\u0000\ufffe\r\uffef\u0002�\ufffe\b￥\u0002\f\r\ufffe\u0007", View.MeasureSpec.getSize(0) + BuildConfig.API_LEVEL, 16 - Color.red(0), 2 - (Process.myPid() >> 22)).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.ca.8
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13051ca.m91907((TJPlacement) list.get(0));
            }
        });
        map.put(m91906(true, "\f�\u000b\n�\u0006�\f\u000b\u0001￤\u0007�￼\u0001￮", Process.getGidForName("") + 117, 16 - TextUtils.getOffsetAfter("", 0), Color.red(0) + 3).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.ca.6
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                C13051ca.m91903((TJPlacement) list.get(0), (TJPlacementVideoListener) list.get(1));
                return null;
            }
        });
        map.put(m91906(false, "\r￥\ufffa\f\r￮\u000b\u0005\u0000\ufffe", 115 - View.resolveSize(0, 0), Drawable.resolveOpacity(0, 0) + 10, View.MeasureSpec.getMode(0) + 8).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.ca.9
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13051ca.m91896((TJSplitWebView) list.get(0));
            }
        });
        f97362 = (f97361 + 89) % 128;
        return map;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:93:0x03fd  */
    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﾇ */
    final Class mo91187(String str) {
        byte b3 = 1;
        switch (str.hashCode()) {
            case -1983375197:
                if (!str.equals(m91906(true, "\u0010\uffff\uffdd￦\ufff0\u0010\u000f\u0001\u0011\r\u0001￮\n\u000b\u0005", (ViewConfiguration.getEdgeSlop() >> 16) + InterfaceC13347c3.d.b.f99519j, 15 - (ViewConfiguration.getLongPressTimeout() >> 16), Drawable.resolveOpacity(0, 0) + 5).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.SYN;
                }
                break;
            case -1687314074:
                if (!str.equals(m91906(true, "\u0001\u0006\ufffe\u000f\nￋ\u0016\f\u0007\r\ufffe\u0011ￋ\n\f\u0000\u000f\u0002\u0010\u0014\f\u000f\uffdfￋ\u0014\u0002\u0006\u0013ￋ", (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + InterfaceC13347c3.d.b.f99517h, (ViewConfiguration.getDoubleTapTimeout() >> 16) + 29, (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 16).intern())) {
                    b3 = -1;
                } else {
                    b3 = 8;
                }
                break;
            case -1640254126:
                if (!str.equals(m91900("멎뚵㗀\ue086ໃ㙦뷼㫯弗㋤羄㗛流ꃵ왵㜙太崧", 17 - (ViewConfiguration.getWindowTouchSlop() >> 8)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 2;
                }
                break;
            case -1628534628:
                if (!str.equals(m91906(false, "\u0005\u0001\u0013￩\u000e�\u0005\u0000\ufff2", 112 - Color.red(0), 9 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), 3 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    b3 = 9;
                }
                break;
            case -1429063965:
                if (!str.equals(m91906(true, "\b￬￦\ufff0\u000e\u0001\n\u0001\u0010\u000f\u0005￨\u0010\n\u0001\t\u0001\uffff�", (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + InterfaceC13347c3.d.b.f99518i, 20 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), 3 - ExpandableListView.getPackedPositionChild(0L)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52490SO;
                }
                break;
            case -1414965228:
                if (!str.equals(m91906(false, "￤�\n\u0000\b\u0001\u000e\uffdd\uffff\u0010\u0005\u000b\n", TextUtils.lastIndexOf("", '0', 0) + 113, 13 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), 7 - KeyEvent.normalizeMetaState(0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 5;
                }
                break;
            case -1147119309:
                if (!str.equals(m91900("䔿⪙ʂ眜섴ஒ䣪䢆\uf2cb\uf8d0籠ޤ徃ꋺ⸇役擻똚ࢮ括", 20 - Color.argb(0, 0, 0, 0)).intern())) {
                    b3 = -1;
                } else {
                    int i3 = f97362 + 45;
                    f97361 = i3 % 128;
                    b3 = i3 % 2 == 0 ? Ascii.f52482FF : (byte) 117;
                }
                break;
            case -872754855:
                if (!str.equals(m91900("멎뚵\ue595죴\ufdec㺋═蒪뷼㫯ᡸḲꍃ鉶ᝉ췬", Process.getGidForName("") + 16).intern())) {
                    b3 = -1;
                } else {
                    b3 = 4;
                }
                break;
            case -721136035:
                if (!str.equals(m91900("멎뚵ꭚ䀋좺\ued1d왵㜙", ExpandableListView.getPackedPositionGroup(0L) + 8).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52480CR;
                }
                break;
            case -668579974:
                if (!str.equals(m91906(false, "\u0010\uffff\u0007\u0002ￌ\u0014\u0007\u0003\u0015ￌ￫\u0010\uffff\u0007\u0002\ufff4\u0007\u0003\u0015\u0001\r\u000bￌ\u0012\uffff\u000e\b\r\u0017ￌ\u000b", 110 - KeyEvent.keyCodeFromString(""), 30 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), (ViewConfiguration.getWindowTouchSlop() >> 8) + 19).intern())) {
                    b3 = -1;
                } else {
                    b3 = 10;
                }
                break;
            case -593336436:
                if (!str.equals(m91906(false, "\r\r\u0000\t\ufffe\u0014\uffe7\u0004\u000e\u000f\u0000\t\u0000\r\uffef￥ￜ\u0012￼\r\uffff\uffde\u0010", (ViewConfiguration.getDoubleTapTimeout() >> 16) + 113, 23 - Color.red(0), TextUtils.lastIndexOf("", '0', 0) + 15).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.ETB;
                }
                break;
            case -217417742:
                if (!str.equals(m91906(false, "\r\f￦\uffff\f\u0002\n\u0003\u0010\u0001\r\u000bￌ\u0012\uffff\u000e\b\r\u0017ￌ\u000b\u0010\uffff\u0007\u0002ￌ\u0014\u0007\u0003\u0015ￌ\uffdf\u0001\u0012\u0007", 110 - (Process.myPid() >> 22), View.MeasureSpec.makeMeasureSpec(0, 0) + 35, TextUtils.indexOf("", "", 0, 0) + 9).intern())) {
                    b3 = -1;
                } else {
                    b3 = 6;
                }
                break;
            case 178410181:
                if (!str.equals(m91906(false, "\r\u000bￌ\u0012\uffff\u000e\b\r\u0017ￌ\ufff2￨\ufff1\u000e\n\u0007\u0012\ufff5\u0003\u0000\ufff4\u0007\u0003\u0015\u0001", 111 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), KeyEvent.getDeadChar(0, 0) + 25, ImageFormat.getBitsPerPixel(0) + 25).intern())) {
                    b3 = -1;
                } else {
                    f97361 = (f97362 + 95) % 128;
                    b3 = Ascii.f52481EM;
                }
                break;
            case 206635148:
                if (!str.equals(m91900("멎뚵ꭚ䀋좺\ued1d왵㜙\u0a46Ꚏ\uea31\ue94b휊缸\ude0a蒤", 16 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    f97362 = (f97361 + 125) % 128;
                    b3 = 0;
                }
                break;
            case 268330895:
                if (!str.equals(m91906(true, "￦\ufff7￮\u0018\r\u0012\ufff9\b￥￮\ufff8\t\u000b\b\r\u0016", 104 - View.MeasureSpec.getMode(0), TextUtils.getCapsMode("", 0, 0) + 16, TextUtils.indexOf((CharSequence) "", '0') + 12).intern())) {
                    b3 = -1;
                } else {
                    f97361 = (f97362 + 71) % 128;
                    b3 = 19;
                }
                break;
            case 327820672:
                if (!str.equals(m91906(false, "\t\u0001\n\u0010\ufff2\u0005\u0000\u0001\u000b￨\u0005\u000f\u0010\u0001\n\u0001\u000e\ufff0￦￬\b�\uffff\u0001", 112 - (ViewConfiguration.getWindowTouchSlop() >> 8), 24 - TextUtils.getCapsMode("", 0, 0), 17 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DC2;
                }
                break;
            case 705136807:
                if (!str.equals(m91906(false, "\u0011\u000e\u000e\u0001\n\uffff\u0015\ufff0￦\uffdf", 112 - Gravity.getAbsoluteGravity(0, 0), 10 - View.getDefaultSize(0, 0), 7 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    int i4 = f97362 + 123;
                    f97361 = i4 % 128;
                    if (i4 % 2 == 0) {
                        b3 = Ascii.DC4;
                    }
                }
                break;
            case 741045788:
                if (!str.equals(m91900("䔿⪙ʂ眜섴ஒ䣪䢆\uf2cb\uf8d0籠ޤ줲\udf21緱疰⥭刋弗㋤羄㗛流ꃵ왵㜙太崧", KeyEvent.getDeadChar(0, 0) + 27).intern())) {
                    b3 = -1;
                }
                break;
            case 832039888:
                if (!str.equals(m91900("멎뚵ꭚ䀋좺\ued1d왵㜙䨻셏萗齌jⷻ⪎Ȣ⯄닕陼縭娲篆꣐貆", Color.green(0) + 23).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DLE;
                }
                break;
            case 906946425:
                if (!str.equals(m91906(false, "\uffe7\ufff3\u0006\u0001\u0002\f￩\u0006\u0010\u0011\u0002\u000b\u0002\u000f\ufff1", 111 - View.getDefaultSize(0, 0), Color.red(0) + 15, 13 - MotionEvent.axisFromString("")).intern())) {
                    b3 = -1;
                } else {
                    f97361 = (f97362 + 43) % 128;
                    b3 = Ascii.f52489SI;
                }
                break;
            case 1317517621:
                if (!str.equals(m91900("멎뚵忖飛齄张뫝ꍴ⸇役擻똚ࢮ括", View.MeasureSpec.getSize(0) + 14).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.CAN;
                }
                break;
            case 1504750787:
                if (!str.equals(m91900("멎뚵䨻셏萗齌jⷻ庐蕳", '9' - AndroidCharacter.getMirror('0')).intern())) {
                    b3 = -1;
                } else {
                    int i5 = f97361 + 125;
                    f97362 = i5 % 128;
                    b3 = i5 % 2 != 0 ? Ascii.f52493VT : (byte) 93;
                }
                break;
            case 1519750415:
                if (!str.equals(m91906(false, "\u0001\u0003\u000b\u0003\f\u0012\ufff2￨￮\n\uffff", ExpandableListView.getPackedPositionGroup(0L) + InterfaceC13347c3.d.b.f99517h, 11 - Drawable.resolveOpacity(0, 0), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 5).intern())) {
                    b3 = -1;
                } else {
                    f97362 = (f97361 + 41) % 128;
                    b3 = Ascii.NAK;
                }
                break;
            case 1815593736:
                if (!str.equals(m91900("읔\uf80e잧\ue3fc攦쮨꣐貆", 7 - (ViewConfiguration.getTouchSlop() >> 8)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 7;
                }
                break;
            case 1891461874:
                if (!str.equals(m91906(false, "\u000b\u0002\u000f\ufff1\uffe7\uffde\u0001\ufff2\u000b\u0006\u0011\ufff3\u0006\u0001\u0002\f￩\u0006\u0010\u0011\u0002", 111 - View.resolveSizeAndState(0, 0, 0), 21 - TextUtils.indexOf("", "", 0), TextUtils.getOffsetBefore("", 0) + 3).intern())) {
                    b3 = -1;
                } else {
                    f97362 = (f97361 + 43) % 128;
                    b3 = 17;
                }
                break;
            case 2041573826:
                if (!str.equals(m91906(true, "\u000b\uffdf￦\ufff0ￊ\u0015\u000b\u0006\f�\u0010ￊ\t\u000b\uffff\u0015\u0010\u0005\u0012\u0005\u0010\uffff\uffdd\u0010\n\u0001\u0010\n", (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + InterfaceC13347c3.d.b.f99518i, 28 - (KeyEvent.getMaxKeyCode() >> 16), (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 14).intern())) {
                    b3 = -1;
                } else {
                    b3 = 3;
                }
                break;
            default:
                b3 = -1;
                break;
        }
        switch (b3) {
            case 0:
            case 1:
                return TJAdUnitActivity.class;
            case 2:
            case 3:
                return TJContentActivity.class;
            case 4:
                int i6 = f97362 + 15;
                f97361 = i6 % 128;
                if (i6 % 2 == 0) {
                    return TJPlacementData.class;
                }
                throw null;
            case 5:
            case 6:
                return ActionHandler.class;
            case 7:
            case 8:
                return Browser.class;
            case 9:
            case 10:
                return MraidView.class;
            case 11:
            case 12:
                return TJWebView.class;
            case 13:
                return TJAdUnit.class;
            case 14:
                return TJPlacementListener.class;
            case 15:
                return TJVideoListener.class;
            case 16:
                return TJAdUnit.TJAdUnitWebViewListener.class;
            case 17:
                return TJAdUnit.TJAdUnitVideoListener.class;
            case 18:
                return TJPlacementVideoListener.class;
            case 19:
                return TJAdUnitJSBridge.class;
            case 20:
                return TJCurrency.class;
            case 21:
                return TJPlacement.class;
            case 22:
                return TJActionRequest.class;
            case 23:
                return TJAwardCurrencyListener.class;
            case 24:
            case 25:
                return TJSplitWebView.class;
            default:
                return null;
        }
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﾇ */
    public final String mo91188() {
        String version;
        int i3 = f97362 + 123;
        f97361 = i3 % 128;
        if (i3 % 2 != 0) {
            version = Tapjoy.getVersion();
            int i4 = 79 / 0;
        } else {
            version = Tapjoy.getVersion();
        }
        int i5 = f97362 + 119;
        f97361 = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 94 / 0;
        }
        return version;
    }
}
