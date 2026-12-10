package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.webkit.WebView;
import android.widget.ExpandableListView;
import com.json.InterfaceC13347c3;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ac */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractViewOnLayoutChangeListenerC12999ac<T> extends AbstractC13279u<WebView, T> implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: ﭴ */
    private static int f96269 = 0;

    /* JADX INFO: renamed from: ﭸ */
    private static int f96270 = 1;

    /* JADX INFO: renamed from: ﱟ */
    private C13251jl f96274;

    /* JADX INFO: renamed from: ﻐ */
    private boolean f96276;

    /* JADX INFO: renamed from: ﻛ */
    private String f96277;

    /* JADX INFO: renamed from: ｋ */
    private C13250jk f96278;

    /* JADX INFO: renamed from: ﾇ */
    private List<String> f96279;

    /* JADX INFO: renamed from: ﾒ */
    private boolean f96280;

    /* JADX INFO: renamed from: ﺙ */
    private static char[] f96272 = {36178, 60714, 19882, 44072, 3237, 28457, 53223, 11895, 36596, 50552, 42295, 1463, 58382, 17586, 10043, 34742, 26117, 50851, 41218, 428, 57374, 16535, 8986, 33692, 25102, 'E', 24591, 49288, 8472, 33158, 57937, 17031, 41733, 968, 25610, 50316, 9491, 34237, 58912, 18105, 42790, 1956, 26638, 51362, 10534, 35242, 59942, 19163, 'U', 24617, 49340, 8538, 33228, 47367, 55629, 31178, 39002, 14532, 23315, 64459, 6732, 47838, 56659, 32201, 40051, 15609, 24379, 65520, 7792, 48870, 53614};

    /* JADX INFO: renamed from: ﱡ */
    private static long f96271 = 5169313090636767357L;

    /* JADX INFO: renamed from: ﮐ */
    private Map<WebView, C13250jk> f96273 = new WeakHashMap();

    /* JADX INFO: renamed from: ﻏ */
    private List<InterfaceC13252jm> f96275 = new ArrayList();

    /* JADX INFO: renamed from: ﻐ */
    static /* synthetic */ List m90767(AbstractViewOnLayoutChangeListenerC12999ac abstractViewOnLayoutChangeListenerC12999ac) {
        int i3 = (f96269 + 51) % 128;
        f96270 = i3;
        List<String> list = abstractViewOnLayoutChangeListenerC12999ac.f96279;
        f96269 = (i3 + 79) % 128;
        return list;
    }

    /* JADX INFO: renamed from: ﻛ */
    private static void m90768(JSONObject jSONObject, WebView webView) {
        boolean z2;
        if (webView != null) {
            f96270 = (f96269 + InterfaceC13347c3.d.b.f99513d) % 128;
            try {
                String str = C13223ik.f98593;
                if (webView.getWindowToken() != null) {
                    int i3 = (f96270 + 93) % 128;
                    f96269 = i3;
                    f96270 = (i3 + 27) % 128;
                    z2 = true;
                } else {
                    z2 = false;
                }
                jSONObject.put(str, z2);
            } catch (JSONException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    private void m90769(JSONObject jSONObject, WebView webView, T t2) {
        int i3 = f96269 + 23;
        f96270 = i3 % 128;
        if (i3 % 2 == 0) {
            jSONObject.remove(C13223ik.f98631);
            super.mo90789(jSONObject, webView, t2);
            throw null;
        }
        jSONObject.remove(C13223ik.f98631);
        super.mo90789(jSONObject, webView, t2);
        f96270 = (f96269 + 121) % 128;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0021, code lost:
    
        if ((r0 % 2) == 0) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
    
        r1 = 37 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002d, code lost:
    
        return r3.f96278.m93106();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
    
        return r3.f96278.m93106();
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0035, code lost:
    
        com.json.adqualitysdk.sdk.p209i.AbstractViewOnLayoutChangeListenerC12999ac.f96269 = (r0 + 125) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003c, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
    
        if (r3.f96278 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
    
        if (r3.f96278 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0019, code lost:
    
        r0 = r0 + 105;
        com.json.adqualitysdk.sdk.p209i.AbstractViewOnLayoutChangeListenerC12999ac.f96269 = r0 % 128;
     */
    /* JADX INFO: renamed from: ｋ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private C13017au.c m90770() {
        int i3 = f96270;
        int i4 = i3 + 3;
        f96269 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 15 / 0;
        }
    }

    /* JADX INFO: renamed from: ｋ */
    private void m90771(WebView webView) {
        C13250jk c13250jk = this.f96273.get(webView);
        if (this.f96276) {
            int i3 = f96269 + 9;
            f96270 = i3 % 128;
            if (i3 % 2 == 0) {
                c13250jk.m93105();
                throw null;
            }
            if (c13250jk.m93105()) {
                if (!C13268kc.m93264(webView)) {
                    f96269 = (f96270 + 47) % 128;
                    c13250jk.m93109();
                    f96269 = (f96270 + 5) % 128;
                }
                m90774(webView);
            }
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    private static String m90772(char c3, int i3, int i4) {
        String str;
        synchronized (C13077d.f97765) {
            try {
                char[] cArr = new char[i4];
                C13077d.f97764 = 0;
                while (true) {
                    int i5 = C13077d.f97764;
                    if (i5 < i4) {
                        cArr[i5] = (char) ((((long) f96272[i3 + i5]) ^ (((long) i5) * f96271)) ^ ((long) c3));
                        C13077d.f97764 = i5 + 1;
                    } else {
                        str = new String(cArr);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ JSONObject m90773(String str) {
        int i3 = f96269 + 105;
        f96270 = i3 % 128;
        int i4 = i3 % 2;
        JSONObject jSONObjectM90778 = m90778(str);
        if (i4 == 0) {
            int i5 = 91 / 0;
        }
        return jSONObjectM90778;
    }

    /* JADX INFO: renamed from: ﾇ */
    private void m90774(WebView webView) {
        f96270 = (f96269 + 57) % 128;
        this.f96274.m93117(webView);
        f96269 = (f96270 + 23) % 128;
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ boolean m90775(AbstractViewOnLayoutChangeListenerC12999ac abstractViewOnLayoutChangeListenerC12999ac) {
        int i3 = f96270;
        f96269 = (i3 + 5) % 128;
        boolean z2 = abstractViewOnLayoutChangeListenerC12999ac.f96280;
        f96269 = (i3 + 27) % 128;
        return z2;
    }

    /* JADX INFO: renamed from: ﾒ */
    static /* synthetic */ C13017au.c m90776(AbstractViewOnLayoutChangeListenerC12999ac abstractViewOnLayoutChangeListenerC12999ac) {
        int i3 = f96270 + 21;
        f96269 = i3 % 128;
        if (i3 % 2 == 0) {
            return abstractViewOnLayoutChangeListenerC12999ac.m90770();
        }
        abstractViewOnLayoutChangeListenerC12999ac.m90770();
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ */
    private InterfaceC13252jm m90777() {
        InterfaceC13252jm interfaceC13252jm = new InterfaceC13252jm() { // from class: com.ironsource.adqualitysdk.sdk.i.ac.2

            /* JADX INFO: renamed from: ﺙ */
            private static int f96282 = 1;

            /* JADX INFO: renamed from: ﻏ */
            private static int f96283 = 0;

            /* JADX INFO: renamed from: ﻐ */
            private static boolean f96284 = true;

            /* JADX INFO: renamed from: ｋ */
            private static int f96285 = 253;

            /* JADX INFO: renamed from: ﾒ */
            private static boolean f96287 = true;

            /* JADX INFO: renamed from: ﾇ */
            private static char[] f96286 = {368, 369, 351, 352, 350, 354, 372, 371, 322, 367, 364, 285, 358, 363, 356, 361, 360, 359, 311};

            /* JADX INFO: renamed from: ﱟ */
            private static int f96281 = 144;

            /* JADX INFO: renamed from: ｋ */
            private static String m90790(boolean z2, int i3, int i4, int i5, String str) {
                String str2;
                Object charArray = str;
                if (str != null) {
                    charArray = str.toCharArray();
                }
                char[] cArr = (char[]) charArray;
                synchronized (C12995a.f96254) {
                    try {
                        char[] cArr2 = new char[i5];
                        C12995a.f96253 = 0;
                        while (true) {
                            int i6 = C12995a.f96253;
                            if (i6 >= i5) {
                                break;
                            }
                            C12995a.f96251 = cArr[i6];
                            cArr2[C12995a.f96253] = (char) (C12995a.f96251 + i3);
                            int i7 = C12995a.f96253;
                            cArr2[i7] = (char) (cArr2[i7] - f96281);
                            C12995a.f96253 = i7 + 1;
                        }
                        if (i4 > 0) {
                            C12995a.f96252 = i4;
                            char[] cArr3 = new char[i5];
                            System.arraycopy(cArr2, 0, cArr3, 0, i5);
                            int i8 = C12995a.f96252;
                            System.arraycopy(cArr3, 0, cArr2, i5 - i8, i8);
                            int i9 = C12995a.f96252;
                            System.arraycopy(cArr3, i9, cArr2, 0, i5 - i9);
                        }
                        if (z2) {
                            char[] cArr4 = new char[i5];
                            C12995a.f96253 = 0;
                            while (true) {
                                int i10 = C12995a.f96253;
                                if (i10 >= i5) {
                                    break;
                                }
                                cArr4[i10] = cArr2[(i5 - i10) - 1];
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

            /* JADX INFO: renamed from: ﾇ */
            private static String m90791(int i3, int[] iArr, String str, String str2) throws UnsupportedEncodingException {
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
                        char[] cArr2 = f96286;
                        int i4 = f96285;
                        if (f96284) {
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
                        if (f96287) {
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

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: ﾇ */
            private void m90792(WebView webView, String str, boolean z2) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(C13223ik.f98622, str);
                    jSONObject.put(C13223ik.f98621, m90791((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 127, null, null, "\u0084\u0088\u0087").intern());
                    jSONObject.put(C13223ik.f98632, webView.getOriginalUrl());
                    if (z2) {
                        f96283 = (f96282 + 59) % 128;
                        jSONObject.put(C13223ik.f98630, true);
                    }
                } catch (JSONException e3) {
                    String strIntern = m90790(false, 240 - Process.getGidForName(""), 7 - Color.alpha(0), View.combineMeasuredStates(0, 0) + 16, "\uffe7\u0000\r\u0003\u000b\u0004\u0011\ufff6\u0004\u0001\ufff5\b\u0004\u0016￠\u0003").intern();
                    StringBuilder sb = new StringBuilder();
                    sb.append(m90791(TextUtils.indexOf((CharSequence) "", '0', 0) + 128, null, null, "\u008c\u0093\u008e\u008b\u0081\u0092\u008c\u0091\u0084\u008d\u0090\u0084\u008c\u008f\u008e\u008d\u0082\u0085\u0086\u008a\u0084\u008c\u008a\u008b\u008a\u008a\u0089").intern());
                    sb.append(e3.getLocalizedMessage());
                    C13270l.m93301(strIntern, sb.toString());
                }
                AbstractViewOnLayoutChangeListenerC12999ac abstractViewOnLayoutChangeListenerC12999ac = AbstractViewOnLayoutChangeListenerC12999ac.this;
                abstractViewOnLayoutChangeListenerC12999ac.mo92077(jSONObject, webView, AbstractViewOnLayoutChangeListenerC12999ac.m90776(abstractViewOnLayoutChangeListenerC12999ac), AbstractViewOnLayoutChangeListenerC12999ac.this.mo90744(webView));
                int i3 = f96282 + 107;
                f96283 = i3 % 128;
                if (i3 % 2 != 0) {
                    throw null;
                }
            }

            @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13252jm
            /* JADX INFO: renamed from: ﻛ */
            public final void mo90793(WebView webView, String str, boolean z2) {
                f96283 = (f96282 + 119) % 128;
                if (AbstractViewOnLayoutChangeListenerC12999ac.m90775(AbstractViewOnLayoutChangeListenerC12999ac.this)) {
                    int i3 = f96283 + 69;
                    f96282 = i3 % 128;
                    if (i3 % 2 == 0) {
                        AbstractViewOnLayoutChangeListenerC12999ac.m90767(AbstractViewOnLayoutChangeListenerC12999ac.this);
                        throw null;
                    }
                    if (AbstractViewOnLayoutChangeListenerC12999ac.m90767(AbstractViewOnLayoutChangeListenerC12999ac.this) == null || AbstractViewOnLayoutChangeListenerC12999ac.m90767(AbstractViewOnLayoutChangeListenerC12999ac.this).isEmpty()) {
                        m90792(webView, str, z2);
                        return;
                    }
                    Iterator it = AbstractViewOnLayoutChangeListenerC12999ac.m90767(AbstractViewOnLayoutChangeListenerC12999ac.this).iterator();
                    while (it.hasNext()) {
                        if (str.startsWith((String) it.next())) {
                            m90792(webView, str, z2);
                            return;
                        }
                    }
                }
            }

            /* JADX WARN: Code restructure failed: missing block: B:5:0x003a, code lost:
            
                if (r13.equals(m90791(21 - (android.view.ViewConfiguration.getMaximumFlingVelocity() + 102), null, null, "\u0086\u0085\u0084\u0083\u0082\u0081").intern()) != false) goto L9;
             */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13252jm
            /* JADX INFO: renamed from: ｋ */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void mo90794(WebView webView, String str, String str2) {
                String strSubstring;
                String strSubstring2;
                int i3 = f96283 + 45;
                f96282 = i3 % 128;
                if (i3 % 2 != 0) {
                    String strSubstring3 = str2.substring(0, str2.indexOf(63));
                    strSubstring = str2.substring(str2.indexOf(63) + 1);
                    if (!strSubstring3.equals(m90791((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 127, null, null, "\u0086\u0085\u0084\u0083\u0082\u0081").intern())) {
                        strSubstring2 = strSubstring3;
                        if (strSubstring2.equals(m90791(126 - TextUtils.lastIndexOf("", '0'), null, null, "\u0083\u0085\u0084\u0083\u0082\u0081").intern())) {
                            JSONObject jSONObjectM90773 = AbstractViewOnLayoutChangeListenerC12999ac.m90773(strSubstring);
                            AbstractViewOnLayoutChangeListenerC12999ac abstractViewOnLayoutChangeListenerC12999ac = AbstractViewOnLayoutChangeListenerC12999ac.this;
                            abstractViewOnLayoutChangeListenerC12999ac.m90787(jSONObjectM90773, webView, abstractViewOnLayoutChangeListenerC12999ac.mo90744(webView));
                            int i4 = f96282 + 31;
                            f96283 = i4 % 128;
                            if (i4 % 2 != 0) {
                                throw null;
                            }
                            return;
                        }
                        if (!strSubstring2.equals(m90790(true, 247 - (ViewConfiguration.getLongPressTimeout() >> 16), 4 - (ViewConfiguration.getFadingEdgeLength() >> 16), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 6, "￼\ufffb\r\f\ufffa\ufffa").intern())) {
                            if (strSubstring2.equals(m90790(false, 249 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), Color.alpha(0) + 5, (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 6, "\f\ufffa\ufffb\ufff9\ufffb\u000b").intern())) {
                                JSONObject jSONObjectM90774 = AbstractViewOnLayoutChangeListenerC12999ac.m90773(strSubstring);
                                jSONObjectM90774.remove(C13223ik.f98631);
                                AbstractViewOnLayoutChangeListenerC12999ac abstractViewOnLayoutChangeListenerC12999ac2 = AbstractViewOnLayoutChangeListenerC12999ac.this;
                                abstractViewOnLayoutChangeListenerC12999ac2.mo92071(jSONObjectM90774, webView, abstractViewOnLayoutChangeListenerC12999ac2.mo90744(webView));
                                return;
                            }
                            if (strSubstring2.equals(m90790(true, (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 248, (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 2, Color.blue(0) + 6, "\f\u000b￼\ufff9\ufffb\ufffa").intern())) {
                                f96283 = (f96282 + 47) % 128;
                                JSONObject jSONObjectM90775 = AbstractViewOnLayoutChangeListenerC12999ac.m90773(strSubstring);
                                C13262jw.m93188(jSONObjectM90775.optString(m90790(true, Color.blue(0) + 249, 2 - View.getDefaultSize(0, 0), 3 - (ViewConfiguration.getWindowTouchSlop() >> 8), "\ufff8\u000b\ufffe").intern()), jSONObjectM90775.optString(m90790(true, 300 - AndroidCharacter.getMirror('0'), View.resolveSizeAndState(0, 0, 0) + 5, 4 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), "\ufffb\u0007\u0001\u0006\ufff9").intern()), jSONObjectM90775.optString(m90790(false, 248 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 3, Color.alpha(0) + 6, "\ufffb\u0007￼��\n").intern()), jSONObjectM90775.optString(m90790(false, 254 - (ViewConfiguration.getTapTimeout() >> 16), Color.rgb(0, 0, 0) + 16777220, (ViewConfiguration.getWindowTouchSlop() >> 8) + 5, "\u0004\u0005\u0006�\ufff7").intern()));
                                f96282 = (f96283 + 21) % 128;
                                return;
                            }
                            return;
                        }
                        int i5 = f96282 + 57;
                        f96283 = i5 % 128;
                        if (i5 % 2 != 0) {
                            JSONObject jSONObjectM90776 = AbstractViewOnLayoutChangeListenerC12999ac.m90773(strSubstring);
                            AbstractViewOnLayoutChangeListenerC12999ac abstractViewOnLayoutChangeListenerC12999ac3 = AbstractViewOnLayoutChangeListenerC12999ac.this;
                            abstractViewOnLayoutChangeListenerC12999ac3.mo92072(jSONObjectM90776, webView, AbstractViewOnLayoutChangeListenerC12999ac.m90776(abstractViewOnLayoutChangeListenerC12999ac3), AbstractViewOnLayoutChangeListenerC12999ac.this.mo90744(webView));
                            throw null;
                        }
                        JSONObject jSONObjectM90777 = AbstractViewOnLayoutChangeListenerC12999ac.m90773(strSubstring);
                        AbstractViewOnLayoutChangeListenerC12999ac abstractViewOnLayoutChangeListenerC12999ac4 = AbstractViewOnLayoutChangeListenerC12999ac.this;
                        abstractViewOnLayoutChangeListenerC12999ac4.mo92072(jSONObjectM90777, webView, AbstractViewOnLayoutChangeListenerC12999ac.m90776(abstractViewOnLayoutChangeListenerC12999ac4), AbstractViewOnLayoutChangeListenerC12999ac.this.mo90744(webView));
                        int i6 = f96283 + 77;
                        f96282 = i6 % 128;
                        if (i6 % 2 == 0) {
                            int i7 = 14 / 0;
                            return;
                        }
                        return;
                    }
                    AbstractViewOnLayoutChangeListenerC12999ac.m90779(AbstractViewOnLayoutChangeListenerC12999ac.this, webView);
                    return;
                }
                strSubstring2 = str2.substring(1, str2.indexOf(122));
                strSubstring = str2.substring(str2.indexOf(38) << 1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13252jm
            /* JADX INFO: renamed from: ﾇ */
            public final void mo90795(WebView webView, String str) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(C13223ik.f98633, str);
                    jSONObject.put(C13223ik.f98626, C13223ik.f98624);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(C13223ik.f98629, jSONObject);
                    AbstractViewOnLayoutChangeListenerC12999ac abstractViewOnLayoutChangeListenerC12999ac = AbstractViewOnLayoutChangeListenerC12999ac.this;
                    abstractViewOnLayoutChangeListenerC12999ac.mo92069(jSONObject2, webView, this, abstractViewOnLayoutChangeListenerC12999ac.mo90744(webView));
                    int i3 = f96282 + 43;
                    f96283 = i3 % 128;
                    if (i3 % 2 != 0) {
                        throw null;
                    }
                } catch (Exception e3) {
                    C13262jw.m93190(m90790(false, 241 - TextUtils.indexOf("", "", 0, 0), 8 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), 16 - View.MeasureSpec.getMode(0), "\uffe7\u0000\r\u0003\u000b\u0004\u0011\ufff6\u0004\u0001\ufff5\b\u0004\u0016￠\u0003").intern(), m90790(false, (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 241, TextUtils.indexOf("", "") + 15, (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 29, "\uffc0\u0017\u0003\u0003\uffc0\u0005\u0016\u0005\u000e\u0014\uffc0\n\u0013\u000f\u000e￥\u0012\u0012\u000f\u0012\uffc0\u0003\u0012\u0005\u0001\u0014\t\u000e\u0007").intern(), (Throwable) e3, false);
                }
            }

            @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13252jm
            /* JADX INFO: renamed from: ﾒ */
            public final void mo90796(WebView webView) {
                f96283 = (f96282 + 125) % 128;
                AbstractViewOnLayoutChangeListenerC12999ac.m90779(AbstractViewOnLayoutChangeListenerC12999ac.this, webView);
                int i3 = f96283 + 43;
                f96282 = i3 % 128;
                if (i3 % 2 == 0) {
                    int i4 = 41 / 0;
                }
            }
        };
        int i3 = f96270 + 55;
        f96269 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 14 / 0;
        }
        return interfaceC13252jm;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static JSONObject m90778(String str) {
        try {
            String strDecode = URLDecoder.decode(str, m90772((char) (ExpandableListView.getPackedPositionChild(0L) + 1), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 48, 4 - TextUtils.indexOf((CharSequence) "", '0', 0, 0)).intern());
            if (!TextUtils.isEmpty(strDecode)) {
                JSONObject jSONObject = new JSONObject(strDecode);
                int i3 = f96270 + 105;
                f96269 = i3 % 128;
                if (i3 % 2 != 0) {
                    int i4 = 74 / 0;
                }
                return jSONObject;
            }
            f96270 = (f96269 + 77) % 128;
        } catch (Exception e3) {
            C13270l.m93303(m90772((char) (Process.getGidForName("") + 50480), View.MeasureSpec.getSize(0) + 9, 17 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))).intern(), m90772((char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 47425), 53 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (KeyEvent.getMaxKeyCode() >> 16) + 18).intern(), e3);
        }
        return new JSONObject();
    }

    /* JADX INFO: renamed from: ﾒ */
    static /* synthetic */ void m90779(AbstractViewOnLayoutChangeListenerC12999ac abstractViewOnLayoutChangeListenerC12999ac, WebView webView) {
        int i3 = f96270 + InterfaceC13347c3.d.b.f99513d;
        f96269 = i3 % 128;
        int i4 = i3 % 2;
        abstractViewOnLayoutChangeListenerC12999ac.m90771(webView);
        if (i4 != 0) {
            int i5 = 31 / 0;
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        int i11 = (f96270 + 41) % 128;
        f96269 = i11;
        try {
            if (view instanceof WebView) {
                int i12 = i11 + 63;
                f96270 = i12 % 128;
                if (i12 % 2 == 0) {
                    this.f96273.containsKey((WebView) view);
                    throw null;
                }
                WebView webView = (WebView) view;
                if (this.f96273.containsKey(webView)) {
                    m90771(webView);
                }
            }
        } catch (Throwable th) {
            C13262jw.m93190(m90772((char) ((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 50479), Color.blue(0) + 9, ExpandableListView.getPackedPositionType(0L) + 16).intern(), m90772((char) (ViewConfiguration.getPressedStateDuration() >> 16), (ViewConfiguration.getFadingEdgeLength() >> 16) + 25, 24 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))).intern(), th, false);
        }
    }

    /* JADX INFO: renamed from: ﻐ */
    public final WebView m90780() {
        int i3 = (f96269 + 105) % 128;
        f96270 = i3;
        C13250jk c13250jk = this.f96278;
        if (c13250jk == null) {
            return null;
        }
        int i4 = i3 + 119;
        f96269 = i4 % 128;
        if (i4 % 2 == 0) {
            return c13250jk.m93108();
        }
        c13250jk.m93108();
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ */
    abstract T mo90744(WebView webView);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13279u, com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
    /* JADX INFO: renamed from: ﻐ */
    public final /* synthetic */ void mo90781(JSONObject jSONObject, Object obj, Object obj2) {
        f96269 = (f96270 + 97) % 128;
        m90787(jSONObject, (WebView) obj, obj2);
        f96270 = (f96269 + 11) % 128;
    }

    /* JADX INFO: renamed from: ﻛ */
    public final void m90782() {
        f96269 = (f96270 + 39) % 128;
        for (WebView webView : this.f96273.keySet()) {
            f96269 = (f96270 + 105) % 128;
            webView.removeOnLayoutChangeListener(this);
            C13250jk c13250jk = this.f96273.get(webView);
            Iterator<InterfaceC13252jm> it = this.f96275.iterator();
            while (!(!it.hasNext())) {
                int i3 = f96270 + 83;
                f96269 = i3 % 128;
                if (i3 % 2 != 0) {
                    c13250jk.m93104(it.next());
                    throw null;
                }
                c13250jk.m93104(it.next());
            }
        }
        this.f96275.clear();
        this.f96278 = null;
        this.f96273.clear();
    }

    /* JADX INFO: renamed from: ﻛ */
    final void m90783(String str, List<String> list, boolean z2, boolean z3, boolean z4) {
        this.f96276 = z2;
        this.f96274 = new C13251jl(str, z4);
        this.f96280 = z3;
        this.f96279 = list;
        f96269 = (f96270 + 33) % 128;
    }

    /* JADX INFO: renamed from: ﻛ */
    public final void m90784(List<WebView> list) {
        int i3 = f96269 + 33;
        f96270 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        if (list != null) {
            Iterator<WebView> it = list.iterator();
            while (it.hasNext()) {
                f96270 = (f96269 + 45) % 128;
                m90788(it.next());
            }
        }
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13279u
    /* JADX INFO: renamed from: ｋ */
    public final String mo90785(T t2) {
        int i3 = f96269;
        String str = this.f96277;
        int i4 = i3 + 31;
        f96270 = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ */
    public final void m90786(String str) {
        int i3 = f96269;
        this.f96277 = str;
        int i4 = i3 + 97;
        f96270 = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    public final void m90787(JSONObject jSONObject, WebView webView, T t2) {
        f96270 = (f96269 + 119) % 128;
        m90768(jSONObject, webView);
        super.mo90781(jSONObject, webView, t2);
        f96270 = (f96269 + 101) % 128;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0069 A[PHI: r0
      0x0069: PHI (r0v13 com.ironsource.adqualitysdk.sdk.i.jk) = (r0v12 com.ironsource.adqualitysdk.sdk.i.jk), (r0v19 com.ironsource.adqualitysdk.sdk.i.jk) binds: [B:12:0x0067, B:9:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: ﾒ */
    public final void m90788(WebView webView) {
        C13250jk c13250jkM93101;
        f96270 = (f96269 + 25) % 128;
        if (webView == null || this.f96273.containsKey(webView)) {
            return;
        }
        int i3 = f96269 + 69;
        f96270 = i3 % 128;
        if (i3 % 2 == 0) {
            c13250jkM93101 = C13250jk.m93101(webView, m90772((char) (36147 / KeyEvent.getDeadChar(0, 0)), ViewConfiguration.getFadingEdgeLength() >>> 23, 49 >> KeyEvent.getDeadChar(0, 0)).intern());
            if (this.f96278 == null) {
                this.f96278 = c13250jkM93101;
            }
        } else {
            c13250jkM93101 = C13250jk.m93101(webView, m90772((char) (36147 - KeyEvent.getDeadChar(0, 0)), ViewConfiguration.getFadingEdgeLength() >> 16, KeyEvent.getDeadChar(0, 0) + 9).intern());
            if (this.f96278 == null) {
                this.f96278 = c13250jkM93101;
            }
        }
        this.f96273.put(webView, c13250jkM93101);
        InterfaceC13252jm interfaceC13252jmM90777 = m90777();
        this.f96275.add(interfaceC13252jmM90777);
        c13250jkM93101.m93107(interfaceC13252jmM90777);
        m90771(webView);
        webView.addOnLayoutChangeListener(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13279u, com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
    /* JADX INFO: renamed from: ﾒ */
    public final /* synthetic */ void mo90789(JSONObject jSONObject, Object obj, Object obj2) {
        int i3 = f96270 + 91;
        f96269 = i3 % 128;
        int i4 = i3 % 2;
        m90769(jSONObject, (WebView) obj, obj2);
        if (i4 != 0) {
            throw null;
        }
    }
}
