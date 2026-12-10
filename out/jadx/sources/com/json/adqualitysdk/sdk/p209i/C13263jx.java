package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.jx */
/* JADX INFO: loaded from: classes6.dex */
public final class C13263jx {

    /* JADX INFO: renamed from: ﻐ */
    private static int f98984 = 72;

    /* JADX INFO: renamed from: ﾇ */
    private static int f98985 = 0;

    /* JADX INFO: renamed from: ﾒ */
    private static int f98986 = 1;

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.jx$d */
    /* JADX INFO: loaded from: classes7.dex */
    public interface d<T> {
        /* JADX INFO: renamed from: ﾇ */
        T mo91018(JSONArray jSONArray, int i3);
    }

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.jx$e */
    /* JADX INFO: loaded from: classes13.dex */
    public interface e<T> {
        /* JADX INFO: renamed from: ｋ */
        T mo91014(JSONObject jSONObject, String str);
    }

    /* JADX INFO: renamed from: ﻐ */
    public static <T> Map<String, T> m93197(JSONObject jSONObject, e<T> eVar) {
        int i3 = f98986 + 75;
        f98985 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        if (jSONObject == null) {
            return null;
        }
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (!(!itKeys.hasNext())) {
            f98986 = (f98985 + 41) % 128;
            String next = itKeys.next();
            map.put(next, eVar.mo91014(jSONObject, next));
        }
        int i4 = f98985 + 85;
        f98986 = i4 % 128;
        if (i4 % 2 != 0) {
            return map;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static void m93198(JSONArray jSONArray, int i3, int i4) throws JSONException {
        f98986 = (f98985 + 9) % 128;
        String strM93203 = m93203(jSONArray.opt(i3), i4);
        if (strM93203 != null) {
            jSONArray.put(i3, strM93203);
            f98985 = (f98986 + 11) % 128;
        }
        int i5 = f98986 + 105;
        f98985 = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    public static JSONObject m93199(JSONObject jSONObject) {
        f98986 = (f98985 + 25) % 128;
        JSONObject jSONObjectM93200 = m93200(jSONObject, false);
        f98985 = (f98986 + 29) % 128;
        return jSONObjectM93200;
    }

    /* JADX INFO: renamed from: ﻛ */
    public static JSONObject m93200(JSONObject jSONObject, boolean z2) {
        f98985 = (f98986 + 55) % 128;
        if (jSONObject != null) {
            try {
                JSONObject jSONObject2 = new JSONObject(jSONObject.toString());
                if (z2) {
                    jSONObject2.remove(C13223ik.f98631);
                    f98986 = (f98985 + 51) % 128;
                }
                return jSONObject2;
            } catch (JSONException unused) {
            }
        }
        return new JSONObject();
    }

    /* JADX INFO: renamed from: ﻛ */
    private static void m93201(JSONArray jSONArray, int i3) throws JSONException {
        for (int i4 = 0; i4 < jSONArray.length(); i4++) {
            f98986 = (f98985 + 121) % 128;
            m93198(jSONArray, i4, i3);
        }
        f98986 = (f98985 + 73) % 128;
    }

    /* JADX INFO: renamed from: ﻛ */
    public static void m93202(JSONObject jSONObject, int i3, List<String> list) {
        int i4 = f98986 + 27;
        f98985 = i4 % 128;
        try {
            if (i4 % 2 != 0) {
                jSONObject.names();
                throw null;
            }
            JSONArray jSONArrayNames = jSONObject.names();
            if (jSONArrayNames != null) {
                f98986 = (f98985 + 3) % 128;
                for (int i5 = 0; i5 < jSONArrayNames.length(); i5++) {
                    String strOptString = jSONArrayNames.optString(i5);
                    if (list == null || (!list.contains(strOptString))) {
                        m93209(jSONObject, strOptString, i3);
                    }
                }
            }
        } catch (JSONException e3) {
            C13270l.m93303(m93204(false, "\ufff2\ufff1\ufff8\u0017\f\u000f\u0016￭\ufff6", 164 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), ((Process.getThreadPriority(0) + 20) >> 6) + 9, (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 6).intern(), m93204(true, "ﾽ\u000f\f\u000f\u000f￢\u000b\f\u0010\u0007ﾽ\u0004\u000b\u0006\u0011\ufffe\u0001\u0006\t\ufffe\u0013", (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 171, 21 - Color.green(0), 6 - View.MeasureSpec.getSize(0)).intern(), e3);
        }
    }

    /* JADX INFO: renamed from: ｋ */
    private static String m93203(Object obj, int i3) throws JSONException {
        int i4 = (f98985 + 87) % 128;
        f98986 = i4;
        if (obj instanceof JSONObject) {
            int i5 = i4 + 85;
            f98985 = i5 % 128;
            if (i5 % 2 != 0) {
                m93214((JSONObject) obj, i3);
                throw null;
            }
            m93214((JSONObject) obj, i3);
        } else if (obj instanceof JSONArray) {
            m93201((JSONArray) obj, i3);
            f98986 = (f98985 + 107) % 128;
        } else if (obj instanceof String) {
            String str = (String) obj;
            if (str.length() <= i3) {
                f98985 = (f98986 + 75) % 128;
                return str;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(str.substring(0, i3));
            sb.append(m93204(true, "ￚￚￚￕ\u0010\u0011 \r\u000f\u001a!\u001e ￔ", TextUtils.getOffsetBefore("", 0) + 156, ExpandableListView.getPackedPositionChild(0L) + 15, View.MeasureSpec.getSize(0) + 3).intern());
            return sb.toString();
        }
        return null;
    }

    /* JADX INFO: renamed from: ｋ */
    private static String m93204(boolean z2, String str, int i3, int i4, int i5) {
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
                    cArr2[i7] = (char) (cArr2[i7] - f98984);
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

    /* JADX INFO: renamed from: ｋ */
    public static <T> List<T> m93205(JSONArray jSONArray) {
        List<T> listM93211 = m93211(jSONArray, new d<T>() { // from class: com.ironsource.adqualitysdk.sdk.i.jx.4
            @Override // com.json.adqualitysdk.sdk.p209i.C13263jx.d
            /* JADX INFO: renamed from: ﾇ */
            public final T mo91018(JSONArray jSONArray2, int i3) {
                return (T) jSONArray2.opt(i3);
            }
        });
        f98985 = (f98986 + 59) % 128;
        return listM93211;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0027, code lost:
    
        if ((r2 % 2) == 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0029, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002b, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002c, code lost:
    
        r2 = m93208(r2);
        com.json.adqualitysdk.sdk.p209i.C13263jx.f98986 = (com.json.adqualitysdk.sdk.p209i.C13263jx.f98985 + 57) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0038, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0014, code lost:
    
        if (r2 == null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001b, code lost:
    
        if (r2 == null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001d, code lost:
    
        r2 = com.json.adqualitysdk.sdk.p209i.C13263jx.f98985 + 113;
        com.json.adqualitysdk.sdk.p209i.C13263jx.f98986 = r2 % 128;
     */
    /* JADX INFO: renamed from: ｋ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List<String> m93206(JSONObject jSONObject, String str, List<String> list) {
        JSONArray jSONArrayOptJSONArray;
        int i3 = f98985 + InterfaceC13347c3.d.b.f99516g;
        f98986 = i3 % 128;
        if (i3 % 2 == 0) {
            jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
            int i4 = 94 / 0;
        } else {
            jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        }
    }

    /* JADX INFO: renamed from: ｋ */
    public static void m93207(JSONObject jSONObject, JSONObject jSONObject2, boolean z2) {
        if (jSONObject == null || jSONObject2 == null) {
            return;
        }
        int i3 = f98986 + 119;
        f98985 = i3 % 128;
        if (i3 % 2 != 0) {
            jSONObject2.keys();
            throw null;
        }
        Iterator<String> itKeys = jSONObject2.keys();
        while (itKeys.hasNext()) {
            f98986 = (f98985 + 113) % 128;
            String next = itKeys.next();
            try {
                jSONObject.put(next, jSONObject2.opt(next));
                f98986 = (f98985 + 83) % 128;
            } catch (JSONException unused) {
            }
        }
        if (z2) {
            jSONObject.remove(C13223ik.f98631);
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    public static List<String> m93208(JSONArray jSONArray) {
        if (jSONArray != null) {
            List<String> listM93205 = m93205(jSONArray);
            f98985 = (f98986 + 77) % 128;
            return listM93205;
        }
        int i3 = f98985 + 21;
        f98986 = i3 % 128;
        if (i3 % 2 != 0) {
            return null;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ */
    private static void m93209(JSONObject jSONObject, String str, int i3) throws JSONException {
        f98985 = (f98986 + 87) % 128;
        String strM93203 = m93203(jSONObject.opt(str), i3);
        if (strM93203 != null) {
            f98986 = (f98985 + 113) % 128;
            if (strM93203.equals("")) {
                int i4 = f98986 + 75;
                f98985 = i4 % 128;
                if (i4 % 2 != 0) {
                    throw null;
                }
                strM93203 = null;
            }
            jSONObject.put(str, strM93203);
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    public static void m93210(JSONObject jSONObject, JSONObject jSONObject2) {
        f98986 = (f98985 + 33) % 128;
        m93207(jSONObject, jSONObject2, false);
        f98985 = (f98986 + 73) % 128;
    }

    /* JADX INFO: renamed from: ﾒ */
    public static <T> List<T> m93211(JSONArray jSONArray, d<T> dVar) {
        if (jSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        while (i3 < jSONArray.length()) {
            T tMo91018 = dVar.mo91018(jSONArray, i3);
            if (tMo91018 != null) {
                int i4 = f98985 + 43;
                f98986 = i4 % 128;
                if (i4 % 2 == 0) {
                    arrayList.add(tMo91018);
                    int i5 = 49 / 0;
                } else {
                    arrayList.add(tMo91018);
                }
            }
            i3++;
            f98985 = (f98986 + 67) % 128;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ﾒ */
    public static Map<String, String> m93212(JSONObject jSONObject) {
        Map<String, String> mapM93197 = m93197(jSONObject, new e<String>() { // from class: com.ironsource.adqualitysdk.sdk.i.jx.1
            @Override // com.json.adqualitysdk.sdk.p209i.C13263jx.e
            /* JADX INFO: renamed from: ｋ */
            public final /* synthetic */ String mo91014(JSONObject jSONObject2, String str) {
                return jSONObject2.optString(str, null);
            }
        });
        f98986 = (f98985 + 53) % 128;
        return mapM93197;
    }

    /* JADX INFO: renamed from: ﾒ */
    public static JSONObject m93213(int i3, int i4, long j3, long j4) {
        JSONObject jSONObject = new JSONObject();
        try {
            if (j3 > -1) {
                f98986 = (f98985 + 37) % 128;
                jSONObject.put(m93204(true, "\u0000", 192 - TextUtils.getOffsetBefore("", 0), -TextUtils.lastIndexOf("", '0', 0, 0), -TextUtils.lastIndexOf("", '0', 0)).intern(), i3);
                jSONObject.put(m93204(true, "\u0000", 193 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), AndroidCharacter.getMirror('0') - '/', KeyEvent.getDeadChar(0, 0) + 1).intern(), i4);
                jSONObject.put(m93204(true, "\u0000", 188 - View.combineMeasuredStates(0, 0), 1 - (ViewConfiguration.getTapTimeout() >> 16), 1 - View.resolveSize(0, 0)).intern(), j3);
                jSONObject.put(m93204(false, "\u0000", (ViewConfiguration.getWindowTouchSlop() >> 8) + PsExtractor.PRIVATE_STREAM_1, -ExpandableListView.getPackedPositionChild(0L), (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))).intern(), j4);
            } else {
                jSONObject.put(m93204(true, "\u0000", 193 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), 1 - (ViewConfiguration.getMaximumFlingVelocity() >> 16)).intern(), -1);
                jSONObject.put(m93204(true, "\u0000", 192 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), 1 - (ViewConfiguration.getJumpTapTimeout() >> 16), -ExpandableListView.getPackedPositionChild(0L)).intern(), -1);
                jSONObject.put(m93204(true, "\u0000", ((byte) KeyEvent.getModifierMetaStateMask()) + 189, (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), 1 - (ViewConfiguration.getTapTimeout() >> 16)).intern(), -1);
                jSONObject.put(m93204(false, "\u0000", (Process.myPid() >> 22) + PsExtractor.PRIVATE_STREAM_1, (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), Color.alpha(0) + 1).intern(), -1);
            }
        } catch (JSONException e3) {
            C13270l.m93303(m93204(false, "\ufff2\ufff1\ufff8\u0017\f\u000f\u0016￭\ufff6", 165 - (Process.myPid() >> 22), 9 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), Color.green(0) + 7).intern(), m93204(false, "\ufff2\r\u0013\u0001\u0006ﾾ\b\u0011\r\f￣\u0010\u0010\r\u0010ﾾ\u0001\u0010\u0003\uffff\u0012\u0007\f\u0005ﾾ\n\uffff\u0011\u0012", View.MeasureSpec.getMode(0) + 170, KeyEvent.getDeadChar(0, 0) + 29, 10 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))).intern(), e3);
        }
        f98986 = (f98985 + 27) % 128;
        return jSONObject;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static void m93214(JSONObject jSONObject, int i3) {
        int i4 = f98986 + 105;
        f98985 = i4 % 128;
        int i5 = i4 % 2;
        m93202(jSONObject, i3, null);
        if (i5 != 0) {
            int i6 = 28 / 0;
        }
        int i7 = f98985 + 7;
        f98986 = i7 % 128;
        if (i7 % 2 == 0) {
            throw null;
        }
    }
}
