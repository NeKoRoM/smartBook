package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.json.adqualitysdk.sdk.ISAdQualityAdType;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.dg */
/* JADX INFO: loaded from: classes12.dex */
public final class C13084dg {

    /* JADX INFO: renamed from: ﮐ */
    private static int f97821 = 1;

    /* JADX INFO: renamed from: ﱡ */
    private static int f97822 = 0;

    /* JADX INFO: renamed from: ﻏ */
    private static int f97823 = 104;

    /* JADX INFO: renamed from: ﺙ */
    private String f97824;

    /* JADX INFO: renamed from: ﻐ */
    private JSONObject f97825;

    /* JADX INFO: renamed from: ﻛ */
    private String f97826;

    /* JADX INFO: renamed from: ｋ */
    private ISAdQualityAdType f97827;

    /* JADX INFO: renamed from: ﾇ */
    private List<String> f97828;

    /* JADX INFO: renamed from: ﾒ */
    private String f97829;

    public C13084dg(JSONObject jSONObject) {
        this.f97827 = ISAdQualityAdType.UNKNOWN;
        this.f97826 = C13096ds.m92512(jSONObject.optString(m92384(true, "\u0000\t\u0004\ufff5", (ViewConfiguration.getEdgeSlop() >> 16) + 216, 4 - TextUtils.indexOf("", "", 0, 0), Color.red(0) + 3).intern()));
        String strM92512 = C13096ds.m92512(jSONObject.optString(m92384(false, "\uffff\ufffb\ufffe￮\u0013\n", 206 - KeyEvent.keyCodeFromString(""), 5 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), -(ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))).intern()));
        if (!TextUtils.isEmpty(strM92512)) {
            this.f97827 = ISAdQualityAdType.fromInt(Integer.parseInt(strM92512));
        }
        this.f97825 = jSONObject.optJSONObject(m92384(true, "\u0002\ufff6\u0007\ufff6\u0005\b", 211 - View.getDefaultSize(0, 0), 6 - (ViewConfiguration.getScrollBarSize() >> 8), (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 4).intern());
        this.f97828 = C13263jx.m93206(jSONObject, m92384(true, "\t\ufffe\u000b\ufffe\t\ufff8\ufff6\b\ufffa\ufffe", View.resolveSize(0, 0) + 211, TextUtils.getOffsetBefore("", 0) + 10, (ViewConfiguration.getWindowTouchSlop() >> 8) + 7).intern(), new ArrayList());
        this.f97829 = C13096ds.m92512(jSONObject.optString(m92384(true, "\uffdd\u000e￼\u0000\r\t￼\u000b\u0003\u0000", 209 - KeyEvent.getDeadChar(0, 0), 10 - Gravity.getAbsoluteGravity(0, 0), (ViewConfiguration.getPressedStateDuration() >> 16) + 5).intern()));
        this.f97824 = C13096ds.m92512(jSONObject.optString(m92384(true, "\f�\uffdf\u000b\u000f�\u0001￮\ufffa�\u000f\n�\f", (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 209, (ViewConfiguration.getKeyRepeatDelay() >> 16) + 14, KeyEvent.keyCodeFromString("") + 11).intern()));
    }

    /* JADX INFO: renamed from: ﻐ */
    private static String m92384(boolean z2, String str, int i3, int i4, int i5) {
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
                    cArr2[i7] = (char) (cArr2[i7] - f97823);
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

    /* JADX INFO: renamed from: ﺙ */
    public final String m92385() {
        int i3 = f97821 + 81;
        f97822 = i3 % 128;
        if (i3 % 2 == 0) {
            return this.f97824;
        }
        int i4 = 24 / 0;
        return this.f97824;
    }

    /* JADX INFO: renamed from: ﻐ */
    public final String m92386() {
        int i3 = f97821 + 39;
        f97822 = i3 % 128;
        if (i3 % 2 == 0) {
            return this.f97829;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ */
    public final List<String> m92387() {
        int i3 = f97821 + 23;
        int i4 = i3 % 128;
        f97822 = i4;
        if (i3 % 2 != 0) {
            throw null;
        }
        List<String> list = this.f97828;
        f97821 = (i4 + 63) % 128;
        return list;
    }

    /* JADX INFO: renamed from: ｋ */
    public final ISAdQualityAdType m92388() {
        int i3 = f97822;
        ISAdQualityAdType iSAdQualityAdType = this.f97827;
        int i4 = i3 + 57;
        f97821 = i4 % 128;
        if (i4 % 2 != 0) {
            return iSAdQualityAdType;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ */
    public final JSONObject m92389() {
        int i3 = (f97822 + 71) % 128;
        f97821 = i3;
        JSONObject jSONObject = this.f97825;
        f97822 = (i3 + 11) % 128;
        return jSONObject;
    }

    /* JADX INFO: renamed from: ﾒ */
    public final String m92390() {
        String str;
        int i3 = f97821;
        int i4 = i3 + 107;
        f97822 = i4 % 128;
        if (i4 % 2 != 0) {
            str = this.f97826;
            int i5 = 69 / 0;
        } else {
            str = this.f97826;
        }
        int i6 = i3 + 57;
        f97822 = i6 % 128;
        if (i6 % 2 == 0) {
            return str;
        }
        throw null;
    }
}
