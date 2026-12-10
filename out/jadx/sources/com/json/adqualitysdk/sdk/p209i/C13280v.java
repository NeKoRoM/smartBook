package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import okhttp3.internal.http2.Settings;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.v */
/* JADX INFO: loaded from: classes6.dex */
public final class C13280v {

    /* JADX INFO: renamed from: ﮐ */
    private static char f99138 = 0;

    /* JADX INFO: renamed from: ﺙ */
    private static int f99139 = 1;

    /* JADX INFO: renamed from: ﻏ */
    private static int f99140 = 0;

    /* JADX INFO: renamed from: ﻛ */
    private static long f99141 = 0;

    /* JADX INFO: renamed from: ﾒ */
    private static int f99142 = 493005877;

    /* JADX INFO: renamed from: ﾇ */
    private Map<String, C13282x> f99145 = new HashMap();

    /* JADX INFO: renamed from: ｋ */
    private Map<String, ViewOnLayoutChangeListenerC12998ab> f99144 = new HashMap();

    /* JADX INFO: renamed from: ﻐ */
    private Map<String, C13284z> f99143 = new HashMap();

    /* JADX INFO: renamed from: ﻛ */
    private static String m93397(int i3, String str, char c3, String str2, String str3) {
        String str4;
        Object charArray = str3;
        if (str3 != null) {
            charArray = str3.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        Object charArray2 = str2;
        if (str2 != null) {
            charArray2 = str2.toCharArray();
        }
        char[] cArr2 = (char[]) charArray2;
        Object charArray3 = str;
        if (str != null) {
            charArray3 = str.toCharArray();
        }
        char[] cArr3 = (char[]) charArray3;
        synchronized (C13239j.f98781) {
            try {
                char[] cArr4 = (char[]) cArr.clone();
                char[] cArr5 = (char[]) cArr2.clone();
                cArr4[0] = (char) (c3 ^ cArr4[0]);
                cArr5[2] = (char) (cArr5[2] + ((char) i3));
                int length = cArr3.length;
                char[] cArr6 = new char[length];
                C13239j.f98779 = 0;
                while (true) {
                    int i4 = C13239j.f98779;
                    if (i4 < length) {
                        int i5 = (i4 + 2) % 4;
                        int i6 = (i4 + 3) % 4;
                        int i7 = cArr4[i4 % 4] * 32718;
                        char c4 = cArr5[i5];
                        char c5 = (char) ((i7 + c4) % Settings.DEFAULT_INITIAL_WINDOW_SIZE);
                        C13239j.f98780 = c5;
                        cArr5[i6] = (char) (((cArr4[i6] * 32718) + c4) / Settings.DEFAULT_INITIAL_WINDOW_SIZE);
                        cArr4[i6] = c5;
                        int i8 = C13239j.f98779;
                        cArr6[i8] = (char) (((((long) (c5 ^ cArr3[i8])) ^ f99141) ^ ((long) f99142)) ^ ((long) f99138));
                        C13239j.f98779 = i8 + 1;
                    } else {
                        str4 = new String(cArr6);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str4;
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ Map m93398(C13280v c13280v) {
        int i3 = (f99139 + 65) % 128;
        f99140 = i3;
        Map<String, C13284z> map = c13280v.f99143;
        f99139 = (i3 + 17) % 128;
        return map;
    }

    /* JADX INFO: renamed from: ｋ */
    private static String m93399(JSONObject jSONObject) {
        StringBuilder sb = new StringBuilder();
        sb.append(jSONObject.optString(m93397((-16777216) - Color.rgb(0, 0, 0), "닾噍\udead\ue7c7昌竕\uf34d둍Єⷺ梓ห圧\ueb75", (char) (32331 - (ViewConfiguration.getWindowTouchSlop() >> 8)), "\u0000\u0000\u0000\u0000", "仈瀍䮾䥾").intern()));
        sb.append(m93397((-618168878) - TextUtils.indexOf((CharSequence) "", '0'), "乍", (char) (KeyEvent.keyCodeFromString("") + 45509), "\u0000\u0000\u0000\u0000", "팔❽엛墱").intern());
        sb.append(jSONObject.optString(m93397(ViewConfiguration.getEdgeSlop() >> 16, "簈꺶昭滏뉶毴䳴ꄁ橅럄\ue254訐ᾂ棥", (char) (43867 - (ViewConfiguration.getEdgeSlop() >> 16)), "\u0000\u0000\u0000\u0000", "뒥ᤣ審뺫").intern()));
        sb.append(jSONObject.optString(m93397(1563720790 - KeyEvent.keyCodeFromString(""), "泐勉⇴\uf1e3샨傋䠱\uea53\ue7b4\u20fd\udd4f滴媨", (char) (20557 - ExpandableListView.getPackedPositionGroup(0L)), "\u0000\u0000\u0000\u0000", "嘬㑼䵝䥐").intern()));
        sb.append(jSONObject.optString(m93397((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 847669623, "ᩘ것\u2d73ꏹ蠰쩰했鮁\ue944휵쫰为ᅘ\uea6d决", (char) (54426 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)), "\u0000\u0000\u0000\u0000", "睨虩騲ﳔ").intern()));
        String string = sb.toString();
        f99139 = (f99140 + 45) % 128;
        return string;
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ Map m93400(C13280v c13280v) {
        int i3 = (f99139 + 67) % 128;
        f99140 = i3;
        Map<String, C13282x> map = c13280v.f99145;
        int i4 = i3 + 99;
        f99139 = i4 % 128;
        if (i4 % 2 != 0) {
            return map;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ Map m93401(C13280v c13280v) {
        int i3 = f99140 + 71;
        int i4 = i3 % 128;
        f99139 = i4;
        int i5 = i3 % 2;
        Map<String, ViewOnLayoutChangeListenerC12998ab> map = c13280v.f99144;
        if (i5 == 0) {
            throw null;
        }
        f99140 = (i4 + 11) % 128;
        return map;
    }

    /* JADX INFO: renamed from: ﾒ */
    static /* synthetic */ String m93402(JSONObject jSONObject) {
        f99140 = (f99139 + 93) % 128;
        String strM93399 = m93399(jSONObject);
        int i3 = f99140 + 75;
        f99139 = i3 % 128;
        if (i3 % 2 != 0) {
            return strM93399;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ */
    public final void m93403() {
        C13278t.m93389(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.v.5
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ｋ */
            public final void mo90808() {
                ArrayList arrayList = new ArrayList(C13280v.m93400(C13280v.this).values());
                C13280v.m93400(C13280v.this).clear();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((C13282x) it.next()).m93436();
                }
            }
        });
        int i3 = f99140 + 1;
        f99139 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    public final void m93404(final JSONObject jSONObject, final C13272n c13272n, final AbstractC13249jj abstractC13249jj, final InterfaceC13228ip interfaceC13228ip) {
        C13278t.m93389(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.v.4
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ｋ */
            public final void mo90808() {
                String strM93402 = C13280v.m93402(jSONObject);
                C13282x c13282x = (C13282x) C13280v.m93400(C13280v.this).get(strM93402);
                if (c13282x == null) {
                    c13282x = new C13282x(jSONObject, interfaceC13228ip);
                    C13280v.m93400(C13280v.this).put(strM93402, c13282x);
                } else {
                    c13282x.m93457(interfaceC13228ip);
                    c13282x.m93435(jSONObject);
                }
                c13282x.m93396((InterfaceC13275q) c13272n);
                c13282x.m93437((InterfaceC13245jf) abstractC13249jj);
            }
        });
        int i3 = f99139 + 63;
        f99140 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 28 / 0;
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    public final void m93405(final JSONObject jSONObject, final C13281w c13281w) {
        C13278t.m93389(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.v.2
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ｋ */
            public final void mo90808() {
                String strM93402 = C13280v.m93402(jSONObject);
                ViewOnLayoutChangeListenerC12998ab viewOnLayoutChangeListenerC12998ab = (ViewOnLayoutChangeListenerC12998ab) C13280v.m93401(C13280v.this).get(strM93402);
                if (viewOnLayoutChangeListenerC12998ab == null) {
                    viewOnLayoutChangeListenerC12998ab = new ViewOnLayoutChangeListenerC12998ab(jSONObject);
                    C13280v.m93401(C13280v.this).put(strM93402, viewOnLayoutChangeListenerC12998ab);
                } else {
                    viewOnLayoutChangeListenerC12998ab.m90755(jSONObject);
                }
                viewOnLayoutChangeListenerC12998ab.m93396((InterfaceC13275q) c13281w);
            }
        });
        int i3 = f99139 + 15;
        f99140 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ */
    public final void m93406() {
        C13278t.m93389(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.v.3
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ｋ */
            public final void mo90808() {
                ArrayList arrayList = new ArrayList(C13280v.m93401(C13280v.this).values());
                C13280v.m93401(C13280v.this).clear();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((ViewOnLayoutChangeListenerC12998ab) it.next()).m90758();
                }
            }
        });
        int i3 = f99140 + 71;
        f99139 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 25 / 0;
        }
    }

    /* JADX INFO: renamed from: ｋ */
    public final void m93407(final JSONObject jSONObject, final C13277s c13277s, final InterfaceC13224il interfaceC13224il) {
        C13278t.m93389(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.v.1
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ｋ */
            public final void mo90808() {
                String strM93402 = C13280v.m93402(jSONObject);
                C13284z c13284z = (C13284z) C13280v.m93398(C13280v.this).get(strM93402);
                if (c13284z == null) {
                    c13284z = new C13284z(jSONObject, interfaceC13224il);
                    C13280v.m93398(C13280v.this).put(strM93402, c13284z);
                } else {
                    c13284z.m93498(jSONObject, interfaceC13224il);
                }
                c13284z.m93396(c13277s);
            }
        });
        f99140 = (f99139 + 73) % 128;
    }

    /* JADX INFO: renamed from: ﾇ */
    public final void m93408(JSONObject jSONObject, C13277s c13277s) {
        int i3 = f99140 + 101;
        f99139 = i3 % 128;
        int i4 = i3 % 2;
        m93407(jSONObject, c13277s, null);
        if (i4 == 0) {
            int i5 = 90 / 0;
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    public final void m93409() {
        C13278t.m93389(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.v.10
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ｋ */
            public final void mo90808() {
                ArrayList arrayList = new ArrayList(C13280v.m93398(C13280v.this).values());
                C13280v.m93398(C13280v.this).clear();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((C13284z) it.next()).m93500();
                }
            }
        });
        int i3 = f99139 + 61;
        f99140 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 88 / 0;
        }
    }
}
