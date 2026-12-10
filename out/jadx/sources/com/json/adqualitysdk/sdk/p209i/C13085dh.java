package com.json.adqualitysdk.sdk.p209i;

import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.dh */
/* JADX INFO: loaded from: classes.dex */
public final class C13085dh {

    /* JADX INFO: renamed from: ﮉ */
    private static int f97830 = 1;

    /* JADX INFO: renamed from: ﮐ */
    private static char f97831 = 4;

    /* JADX INFO: renamed from: ﱟ */
    private static int f97832;

    /* JADX INFO: renamed from: ﱡ */
    private static char[] f97833 = {'s', 'u', 'p', 'e', 'r', 'a', 'b', 't', 'c', 'm', 'v', 'n', 'h', 'o', 'd', 'w'};

    /* JADX INFO: renamed from: ﺙ */
    private Map<String, C13088dk> f97834;

    /* JADX INFO: renamed from: ﻏ */
    private Map<String, C13093dp> f97835;

    /* JADX INFO: renamed from: ﻐ */
    private List<String> f97836;

    /* JADX INFO: renamed from: ﻛ */
    private String f97837;

    /* JADX INFO: renamed from: ｋ */
    private String f97838;

    /* JADX INFO: renamed from: ﾇ */
    private boolean f97839;

    /* JADX INFO: renamed from: ﾒ */
    private List<C13084dg> f97840;

    public C13085dh(final String str, String str2, JSONObject jSONObject) {
        this.f97837 = C13096ds.m92512(str2);
        this.f97838 = C13096ds.m92512(jSONObject.optString(m92392(ExpandableListView.getPackedPositionChild(0L) + 6, (byte) (76 - ExpandableListView.getPackedPositionChild(0L)), "\u0001\u0002\u0003\u0000¿").intern()));
        this.f97839 = jSONObject.optBoolean(m92392(8 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (byte) (View.getDefaultSize(0, 0) + 75), "\u0006\u0007\u0003\u0004\u0005\u0006\u000b\u0004").intern());
        this.f97836 = m92393(C13263jx.m93211(jSONObject.optJSONArray(m92392((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 7, (byte) (7 - TextUtils.indexOf("", "")), "\u000b\u0001\n\u0005\u0000\u0007z").intern()), new C13263jx.d<String>() { // from class: com.ironsource.adqualitysdk.sdk.i.dh.3
            @Override // com.json.adqualitysdk.sdk.p209i.C13263jx.d
            /* JADX INFO: renamed from: ﾇ */
            public final /* synthetic */ String mo91018(JSONArray jSONArray, int i3) {
                return C13096ds.m92512(jSONArray.optString(i3));
            }
        }));
        this.f97840 = m92393(C13263jx.m93211(jSONObject.optJSONArray(m92392((ViewConfiguration.getScrollBarSize() >> 8) + 5, (byte) (View.MeasureSpec.makeMeasureSpec(0, 0) + 106), "\u0001\u0000\u0005\u0003Ú").intern()), new C13263jx.d<C13084dg>() { // from class: com.ironsource.adqualitysdk.sdk.i.dh.1
            @Override // com.json.adqualitysdk.sdk.p209i.C13263jx.d
            /* JADX INFO: renamed from: ﾇ */
            public final /* synthetic */ C13084dg mo91018(JSONArray jSONArray, int i3) {
                return new C13084dg(jSONArray.optJSONObject(i3));
            }
        }));
        this.f97834 = m92391(C13263jx.m93197(jSONObject.optJSONObject(m92392((ViewConfiguration.getLongPressTimeout() >> 16) + 6, (byte) (44 - KeyEvent.getDeadChar(0, 0)), "\u0002\u000b\u0007\u000f\u0004\u0003").intern()), new C13263jx.e<C13088dk>() { // from class: com.ironsource.adqualitysdk.sdk.i.dh.4
            @Override // com.json.adqualitysdk.sdk.p209i.C13263jx.e
            /* JADX INFO: renamed from: ｋ */
            public final /* synthetic */ C13088dk mo91014(JSONObject jSONObject2, String str3) {
                return new C13088dk(jSONObject2.optJSONObject(str3));
            }
        }));
        this.f97835 = m92391(C13263jx.m93197(jSONObject.optJSONObject(m92392(7 - (ViewConfiguration.getTouchSlop() >> 8), (byte) ((ViewConfiguration.getFadingEdgeLength() >> 16) + 67), "\u000b\u0001\u0004\u000f\u000e\u000f¶").intern()), new C13263jx.e<C13093dp>() { // from class: com.ironsource.adqualitysdk.sdk.i.dh.5
            @Override // com.json.adqualitysdk.sdk.p209i.C13263jx.e
            /* JADX INFO: renamed from: ｋ */
            public final /* synthetic */ C13093dp mo91014(JSONObject jSONObject2, String str3) {
                return new C13093dp(str, str3, jSONObject2.optJSONObject(str3));
            }
        }));
    }

    /* JADX INFO: renamed from: ﻛ */
    private static <K, V> Map<K, V> m92391(Map<K, V> map) {
        int i3 = (f97832 + 37) % 128;
        f97830 = i3;
        if (map == null) {
            return new HashMap();
        }
        f97832 = (i3 + 57) % 128;
        return map;
    }

    /* JADX INFO: renamed from: ﾇ */
    private static String m92392(int i3, byte b3, String str) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13185h.f98353) {
            try {
                char[] cArr2 = f97833;
                char c3 = f97831;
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

    /* JADX INFO: renamed from: ﾒ */
    private static <T> List<T> m92393(List<T> list) {
        int i3 = f97830 + 43;
        int i4 = i3 % 128;
        f97832 = i4;
        if (i3 % 2 != 0) {
            throw null;
        }
        if (list == null) {
            ArrayList arrayList = new ArrayList();
            f97832 = (f97830 + 83) % 128;
            return arrayList;
        }
        int i5 = i4 + 23;
        f97830 = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﱟ */
    public final List<C13084dg> m92394() {
        int i3 = f97832;
        List<C13084dg> list = this.f97840;
        f97830 = (i3 + 53) % 128;
        return list;
    }

    /* JADX INFO: renamed from: ﱡ */
    public final Map<String, C13088dk> m92395() {
        int i3 = f97830 + 7;
        f97832 = i3 % 128;
        if (i3 % 2 == 0) {
            return this.f97834;
        }
        int i4 = 16 / 0;
        return this.f97834;
    }

    /* JADX INFO: renamed from: ﻐ */
    public final String m92396() {
        int i3 = (f97830 + 53) % 128;
        f97832 = i3;
        String str = this.f97837;
        f97830 = (i3 + 113) % 128;
        return str;
    }

    /* JADX INFO: renamed from: ﻛ */
    public final Map<String, C13093dp> m92397() {
        int i3 = f97830 + 41;
        f97832 = i3 % 128;
        if (i3 % 2 == 0) {
            return this.f97835;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ */
    public final String m92398() {
        int i3 = f97832;
        String str = this.f97838;
        f97830 = (i3 + 31) % 128;
        return str;
    }

    /* JADX INFO: renamed from: ﾇ */
    public final boolean m92399() {
        int i3 = f97830 + 43;
        f97832 = i3 % 128;
        if (i3 % 2 == 0) {
            return this.f97839;
        }
        int i4 = 93 / 0;
        return this.f97839;
    }

    /* JADX INFO: renamed from: ﾒ */
    public final List<String> m92400() {
        int i3 = f97830;
        int i4 = i3 + 11;
        f97832 = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
        List<String> list = this.f97836;
        int i5 = i3 + 41;
        f97832 = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        throw null;
    }
}
