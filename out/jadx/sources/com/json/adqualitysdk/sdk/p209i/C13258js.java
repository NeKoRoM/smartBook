package com.json.adqualitysdk.sdk.p209i;

import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.json.InterfaceC13347c3;
import com.json.adqualitysdk.sdk.IronSourceAdQuality;
import java.io.UnsupportedEncodingException;
import java.util.Calendar;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.js */
/* JADX INFO: loaded from: classes10.dex */
public class C13258js {

    /* JADX INFO: renamed from: ﱟ */
    private static int f98951 = 1;

    /* JADX INFO: renamed from: ﻏ */
    private static int f98952;

    /* JADX INFO: renamed from: ﻐ */
    private long f98955;

    /* JADX INFO: renamed from: ﾇ */
    private Context f98956;

    /* JADX INFO: renamed from: ﾒ */
    private C13008al f98957;

    /* JADX INFO: renamed from: ｋ */
    private static char[] f98954 = {'l', 223, 231, 212, 207, 230, '9', 'r', 'n', 'f', 't', 229, 235, ':', 'l', ':', 'w', '6', 'n', 'i', 'd', 'h', '_', 193, 194, 188, 191, 188, 184, 192, '2', 'f', 'l', 'p', 'k', 'i', 'g', ';', 'r', 'q', '6', 'p', 'l', 'l', '\"', '[', 'r', 'p', 'p', 'I', '@', 'b', 'd', 'f', 'k', 'j', 'C', 'F', 'i', 'l', 'j', '@', 'B', 'b', 'j', 'j', '@', 'E', 'n', 'q', 'n', 'G', 'J', 'q', 'G', 'B', 'm', 'm', 'i', 'q'};

    /* JADX INFO: renamed from: ﻛ */
    private static int f98953 = 87;

    public C13258js(Context context, C13008al c13008al, long j3) {
        this.f98956 = context;
        this.f98957 = c13008al;
        this.f98955 = j3;
        new C13167gi(context);
    }

    /* JADX INFO: renamed from: ﻛ */
    private static String m93150(String str, boolean z2, int[] iArr) throws UnsupportedEncodingException {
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
                System.arraycopy(f98954, i3, cArr, 0, i4);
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
    private static String m93151(boolean z2, String str, int i3, int i4, int i5) {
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
                    cArr2[i7] = (char) (cArr2[i7] - f98953);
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

    /* JADX INFO: renamed from: ﻛ */
    public final C13008al m93152() {
        int i3 = f98952 + 27;
        f98951 = i3 % 128;
        if (i3 % 2 != 0) {
            return this.f98957;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ */
    public JSONObject mo90806(JSONObject jSONObject, boolean z2, boolean z3, boolean z4) throws JSONException {
        JSONObject jSONObjectM93199 = C13263jx.m93199(jSONObject == null ? new JSONObject() : jSONObject);
        jSONObjectM93199.put(m93150("\u0000\u0001\u0000\u0001\u0000\u0000", false, new int[]{0, 6, 119, 0}).intern(), this.f98957.m90939());
        String strM90945 = this.f98957.m90945();
        if (!TextUtils.isEmpty(strM90945)) {
            int i3 = f98951 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL;
            f98952 = i3 % 128;
            jSONObjectM93199.put((i3 % 2 != 0 ? m93150("\u0000\u0001\u0000\u0000", true, new int[]{6, 4, 0, 3}) : m93150("\u0000\u0001\u0000\u0000", true, new int[]{6, 4, 0, 3})).intern(), strM90945);
        }
        if (z3) {
            int i4 = f98951;
            int i5 = i4 + 23;
            f98952 = i5 % 128;
            if (i5 % 2 == 0 ? this.f98955 > 0 : this.f98955 > 1) {
                f98952 = (i4 + 25) % 128;
                jSONObjectM93199.put(m93151(true, "\u0007\ufff6\uffff\u0006", 196 - (ViewConfiguration.getTapTimeout() >> 16), 4 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), (ViewConfiguration.getLongPressTimeout() >> 16) + 3).intern(), this.f98955);
            }
            jSONObjectM93199.put(m93151(true, "\ufff9\ufff7\u0006\u0006\u0005", ExpandableListView.getPackedPositionType(0L) + 193, Color.argb(0, 0, 0, 0) + 5, 1 - (ViewConfiguration.getScrollDefaultDelay() >> 16)).intern(), this.f98957.m90947());
            jSONObjectM93199.put(m93151(false, "\ufffe\t\ufff9", (ViewConfiguration.getTouchSlop() >> 8) + 194, (ViewConfiguration.getKeyRepeatDelay() >> 16) + 3, 2 - (ViewConfiguration.getPressedStateDuration() >> 16)).intern(), this.f98957.m90936());
            jSONObjectM93199.put(m93150("\u0000\u0001\u0001", false, new int[]{10, 3, 127, 2}).intern(), this.f98957.m90941());
            jSONObjectM93199.put(m93150("\u0001\u0000", false, new int[]{13, 2, 0, 2}).intern(), this.f98957.m90950());
            jSONObjectM93199.put(m93150("\u0000\u0000", true, new int[]{15, 2, 0, 1}).intern(), ((double) Calendar.getInstance().getTimeZone().getRawOffset()) / 3600000.0d);
            jSONObjectM93199.put(m93151(true, "\t￼￭\u0007\u000b", 192 - (ViewConfiguration.getJumpTapTimeout() >> 16), 4 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), 5 - (Process.myTid() >> 22)).intern(), IronSourceAdQuality.getSDKVersion());
            jSONObjectM93199.put(m93151(false, "\u0000", ((byte) KeyEvent.getModifierMetaStateMask()) + 204, 1 - Gravity.getAbsoluteGravity(0, 0), (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))).intern(), C13259jt.m93155());
            jSONObjectM93199.put(m93150("\u0001\u0000\u0001\u0001\u0001", false, new int[]{17, 5, 0, 5}).intern(), Build.MODEL);
            jSONObjectM93199.put(m93151(true, "\n\u0003\ufff6\u0002\u0007\ufffa\u0007\n\t\ufff8\ufff6\ufffb", (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 193, 12 - TextUtils.indexOf("", ""), KeyEvent.normalizeMetaState(0) + 4).intern(), Build.MANUFACTURER);
            jSONObjectM93199.put(m93150("\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000", true, new int[]{22, 8, 82, 0}).intern(), m93150("\u0000\u0001\u0000\u0001\u0000\u0000\u0001", true, new int[]{30, 7, 0, 0}).intern());
            jSONObjectM93199.put(m93150("\u0000\u0001\u0000", false, new int[]{37, 3, 0, 1}).intern(), C13260ju.m93180());
            C13259jt.m93153(this.f98956, jSONObjectM93199);
            C13260ju.m93171(this.f98956, jSONObjectM93199);
            C13260ju.m93173(this.f98956, jSONObjectM93199, z4);
            C13260ju.m93175(jSONObjectM93199);
            C13260ju.m93178(jSONObjectM93199);
            jSONObjectM93199.put(m93151(false, "\uffff\b\ufff2\u0007", 197 - Process.getGidForName(""), TextUtils.indexOf((CharSequence) "", '0') + 5, 4 - ExpandableListView.getPackedPositionGroup(0L)).intern(), z2);
            C13260ju.m93166(this.f98956, jSONObjectM93199);
            C13260ju.m93167(jSONObjectM93199);
            try {
                JSONObject jSONObject2 = new JSONObject(this.f98957.m90938());
                if (jSONObject2.length() > 0) {
                    jSONObjectM93199.putOpt(m93150("\u0001\u0001\u0000\u0000", false, new int[]{40, 4, 0, 0}).intern(), jSONObject2);
                }
            } catch (Exception e3) {
                C13270l.m93303(m93151(true, "\u0012\r\u0002\u0005\ufffa\u000e￪�ￚ\u000b\b\r\ufffa\u000b\ufffe\u0007\ufffe￠\r\f\ufffe\u000e\n\ufffe￫", View.combineMeasuredStates(0, 0) + 190, 25 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), 8 - TextUtils.indexOf((CharSequence) "", '0', 0, 0)).intern(), m93150("\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000", false, new int[]{44, 36, 0, 0}).intern(), e3);
            }
        }
        return jSONObjectM93199;
    }
}
