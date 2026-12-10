package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.graphics.PointF;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.dp */
/* JADX INFO: loaded from: classes7.dex */
public class C13093dp {

    /* JADX INFO: renamed from: ﱡ */
    private static int f97944 = 1;

    /* JADX INFO: renamed from: ﻏ */
    private static int f97945;

    /* JADX INFO: renamed from: ｋ */
    private static char[] f97946 = {34058, 48220, 63366, 11991, 'b', 14634, 29422, 43958, 24522, 26296, 11639, 62511, 47849, 16886, 2145, 53005, 38357, 23697, 25428, 10774, 61652, 46894, 32292, 1249, 52139, 37490, 22842, 8180, 9931, 'M', 14624, 29438, 43943, 58747, 7741, 22462, ' ', 14637, 29419, 43964, 58676, 7735, 22507, 37007, 51780, 845, 15568, 30104, 44888, 59640, ' ', 14632, 29423, 43963, 58748, 7734, 22522, 37059, 51789, 789, 15554, 30098, 44895, 59637, 8611, 23407, 38000, 25447, 23139, 4543, 51439, 34342, 32115, 13500, 62410, 43291, 24665, 24533, 5842, 52238, 35762, 17057, 14398, 63346, 44721, 26104, 9009, 6741, 53643, 35021, 18004};

    /* JADX INFO: renamed from: ﾒ */
    private static long f97947 = 885438351616719173L;

    /* JADX INFO: renamed from: ﻐ */
    private AbstractC13149fr f97948;

    /* JADX INFO: renamed from: ﻛ */
    private String[] f97949;

    /* JADX INFO: renamed from: ﾇ */
    private String f97950;

    public C13093dp(String str, String str2, JSONObject jSONObject) {
        this.f97950 = C13096ds.m92512(str2);
        List listM93211 = C13263jx.m93211(jSONObject.optJSONArray(m92500((char) ((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 34155), 5 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern()), new C13263jx.d<String>() { // from class: com.ironsource.adqualitysdk.sdk.i.dp.3
            @Override // com.json.adqualitysdk.sdk.p209i.C13263jx.d
            /* JADX INFO: renamed from: ﾇ */
            public final /* synthetic */ String mo91018(JSONArray jSONArray, int i3) {
                return C13096ds.m92512(jSONArray.optString(i3));
            }
        });
        String[] strArr = new String[listM93211.size()];
        this.f97949 = strArr;
        listM93211.toArray(strArr);
        try {
            this.f97948 = new C13089dl(str, str2).m92477(C13092do.m92498(str, str2, jSONObject.optString(m92500((char) ((Process.getThreadPriority(0) + 20) >> 6), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 4, (ViewConfiguration.getWindowTouchSlop() >> 8) + 4).intern())));
        } catch (Throwable th) {
            StringBuilder sb = new StringBuilder();
            sb.append(m92500((char) ((ViewConfiguration.getFadingEdgeLength() >> 16) + 24463), Color.green(0) + 21, 8 - Color.alpha(0)).intern());
            sb.append(this.f97950);
            C13066cp.m92184(str, sb.toString(), th);
        }
    }

    /* JADX INFO: renamed from: ｋ */
    private Map<String, Object> m92499(C13059ci c13059ci, List<Object> list, List<String> list2) {
        int i3 = 0;
        if (list.size() != list2.size()) {
            String strM92050 = c13059ci.m92050();
            StringBuilder sb = new StringBuilder();
            sb.append(this.f97950);
            sb.append(m92500((char) (TextUtils.indexOf((CharSequence) "", '0') + 1), TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 18, 51 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))).intern());
            sb.append(list2.size());
            sb.append(m92500((char) ((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 25415), Color.argb(0, 0, 0, 0) + 24, 66 - ExpandableListView.getPackedPositionChild(0L)).intern());
            sb.append(list.size());
            C13066cp.m92184(strM92050, sb.toString(), null);
            return null;
        }
        HashMap map = new HashMap();
        f97945 = (f97944 + 95) % 128;
        while (i3 < list.size()) {
            int i4 = f97944 + 23;
            f97945 = i4 % 128;
            if (i4 % 2 != 0) {
                map.put(list2.get(i3), list.get(i3));
                i3 += 48;
            } else {
                map.put(list2.get(i3), list.get(i3));
                i3++;
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: ﾇ */
    private static String m92500(char c3, int i3, int i4) {
        String str;
        synchronized (C13077d.f97765) {
            try {
                char[] cArr = new char[i3];
                C13077d.f97764 = 0;
                while (true) {
                    int i5 = C13077d.f97764;
                    if (i5 < i3) {
                        cArr[i5] = (char) ((((long) f97946[i4 + i5]) ^ (((long) i5) * f97947)) ^ ((long) c3));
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

    /* JADX INFO: renamed from: ｋ */
    public final String m92501() {
        int i3 = f97945;
        String str = this.f97950;
        f97944 = (i3 + 15) % 128;
        return str;
    }

    /* JADX INFO: renamed from: ﾇ */
    public final C13098du m92502(C13094dq c13094dq, C13059ci c13059ci, List<Object> list) {
        C13094dq c13094dq2 = new C13094dq(m92499(c13059ci, list, Arrays.asList(this.f97949)), c13094dq.m92506());
        AbstractC13149fr abstractC13149fr = this.f97948;
        if (abstractC13149fr != null) {
            C13098du c13098duMo92596 = abstractC13149fr.mo92596(c13094dq2, c13059ci);
            f97944 = (f97945 + 83) % 128;
            return c13098duMo92596;
        }
        String strM92050 = c13059ci.m92050();
        StringBuilder sb = new StringBuilder();
        sb.append(m92500((char) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) - 1), 8 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), 29 - KeyEvent.getDeadChar(0, 0)).intern());
        sb.append(this.f97950);
        sb.append(m92500((char) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), 14 - TextUtils.indexOf("", "", 0, 0), 35 - TextUtils.indexOf((CharSequence) "", '0', 0, 0)).intern());
        C13066cp.m92184(strM92050, sb.toString(), null);
        f97944 = (f97945 + 47) % 128;
        return null;
    }
}
