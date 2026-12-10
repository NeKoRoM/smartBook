package com.apm.insight.p022b;

import android.content.Context;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.apm.insight.C3902b;
import com.apm.insight.C3915c;
import com.apm.insight.C3944i;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.Npth;
import com.apm.insight.entity.C3926a;
import com.apm.insight.entity.C3927b;
import com.apm.insight.entity.C3929d;
import com.apm.insight.entity.Header;
import com.apm.insight.nativecrash.C3993c;
import com.apm.insight.nativecrash.C3994d;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.p021a.C3899a;
import com.apm.insight.p023c.C3917b;
import com.apm.insight.p033k.C3956d;
import com.apm.insight.p033k.C3957e;
import com.apm.insight.p034l.C3966a;
import com.apm.insight.p034l.C3967b;
import com.apm.insight.p034l.C3969d;
import com.apm.insight.p034l.C3971f;
import com.apm.insight.p034l.C3973h;
import com.apm.insight.p034l.C3976k;
import com.apm.insight.p034l.C3979n;
import com.apm.insight.p034l.C3982q;
import com.apm.insight.p034l.C3986u;
import com.apm.insight.runtime.C3999a;
import com.apm.insight.runtime.C4021k;
import com.apm.insight.runtime.C4025o;
import com.apm.insight.runtime.C4027q;
import com.apm.insight.runtime.C4028r;
import com.apm.insight.runtime.p035a.C4001b;
import com.apm.insight.runtime.p035a.C4005f;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.json.C14107tj;
import com.json.C14170v8;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import com.unity3d.services.UnityAdsConstants;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.apm.insight.b.b */
/* JADX INFO: loaded from: classes7.dex */
public class C3904b {

    /* JADX INFO: renamed from: a */
    static volatile boolean f51881a = true;

    /* JADX INFO: renamed from: f */
    private static volatile boolean f51882f;

    /* JADX INFO: renamed from: c */
    private C3905c f51889c;

    /* JADX INFO: renamed from: d */
    private final Context f51890d;

    /* JADX INFO: renamed from: e */
    private volatile boolean f51891e;

    /* JADX INFO: renamed from: j */
    private JSONObject f51895j;

    /* JADX INFO: renamed from: k */
    private JSONObject f51896k;

    /* JADX INFO: renamed from: p */
    private JSONArray f51901p;

    /* JADX INFO: renamed from: q */
    private JSONObject f51902q;

    /* JADX INFO: renamed from: t */
    private JSONArray f51905t;

    /* JADX INFO: renamed from: u */
    private JSONArray f51906u;

    /* JADX INFO: renamed from: v */
    private JSONObject f51907v;

    /* JADX INFO: renamed from: w */
    private boolean f51908w;

    /* JADX INFO: renamed from: y */
    private volatile boolean f51910y;

    /* JADX INFO: renamed from: g */
    private long f51892g = -1;

    /* JADX INFO: renamed from: h */
    private File f51893h = null;

    /* JADX INFO: renamed from: i */
    private boolean f51894i = true;

    /* JADX INFO: renamed from: l */
    private String f51897l = "unknown";

    /* JADX INFO: renamed from: m */
    private String f51898m = "unknown";

    /* JADX INFO: renamed from: n */
    private String f51899n = "unknown";

    /* JADX INFO: renamed from: o */
    private String f51900o = "npth_inner_default";

    /* JADX INFO: renamed from: r */
    private int f51903r = 0;

    /* JADX INFO: renamed from: s */
    private long f51904s = -1;

    /* JADX INFO: renamed from: x */
    private final Object f51909x = new Object();

    /* JADX INFO: renamed from: z */
    private long f51911z = -1;

    /* JADX INFO: renamed from: A */
    private long f51883A = 0;

    /* JADX INFO: renamed from: B */
    private final Runnable f51884B = new Runnable() { // from class: com.apm.insight.b.b.1
        @Override // java.lang.Runnable
        public void run() {
            try {
                C3904b.this.m44450a(200, 25);
            } catch (Throwable th) {
                C3915c.m44529a().m44537a("NPTH_CATCH", th);
            }
        }
    };

    /* JADX INFO: renamed from: C */
    private int f51885C = 0;

    /* JADX INFO: renamed from: D */
    private List<Pattern> f51886D = null;

    /* JADX INFO: renamed from: b */
    Pattern f51888b = null;

    /* JADX INFO: renamed from: E */
    private File f51887E = null;

    public C3904b(Context context) {
        this.f51890d = context;
    }

    /* JADX INFO: renamed from: a */
    private static String m44431a(float f3) {
        if (f3 <= 0.0f) {
            return "0%";
        }
        if (f3 <= 0.1f) {
            return "0% - 10%";
        }
        if (f3 <= 0.3f) {
            return "10% - 30%";
        }
        if (f3 <= 0.6f) {
            return "30% - 60%";
        }
        return f3 <= 0.9f ? "60% - 90%" : "90% - 100%";
    }

    /* JADX INFO: renamed from: a */
    private static String m44432a(float f3, float f4) {
        if (f4 > 0.0f) {
            return m44431a(f3 / f4);
        }
        return f3 > 0.0f ? "100%" : "0%";
    }

    /* JADX INFO: renamed from: a */
    private JSONObject m44433a(String str, JSONArray jSONArray) {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArrayM44971a = C3976k.m44971a(256, 128, jSONArray);
        if (jSONArrayM44971a.length() != jSONArray.length()) {
            this.f51903r++;
        }
        try {
            jSONObject.put("thread_name", str);
            jSONObject.put("thread_stack", jSONArrayM44971a);
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:107:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:109:0x0201  */
    /* JADX WARN: Code duplicated, block: B:111:0x0204  */
    /* JADX WARN: Code duplicated, block: B:113:0x0207  */
    /* JADX WARN: Code duplicated, block: B:115:0x020a  */
    /* JADX WARN: Code duplicated, block: B:118:0x0211  */
    /* JADX WARN: Code duplicated, block: B:119:0x0214  */
    /* JADX WARN: Code duplicated, block: B:120:0x0217  */
    /* JADX WARN: Code duplicated, block: B:121:0x021a  */
    /* JADX WARN: Code duplicated, block: B:122:0x021d  */
    /* JADX WARN: Code duplicated, block: B:124:0x0229  */
    /* JADX WARN: Code duplicated, block: B:127:0x0236  */
    /* JADX WARN: Code duplicated, block: B:128:0x0239 A[PHI: r27
      0x0239: PHI (r27v2 char) = (r3v26 char), (r27v15 char) binds: [B:126:0x0234, B:120:0x0217] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:130:0x0243  */
    /* JADX WARN: Code duplicated, block: B:131:0x0246 A[PHI: r27
      0x0246: PHI (r27v3 char) = (r27v2 char), (r27v16 char) binds: [B:129:0x0241, B:119:0x0214] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:133:0x0250  */
    /* JADX WARN: Code duplicated, block: B:134:0x0253 A[PHI: r27
      0x0253: PHI (r27v4 char) = (r27v3 char), (r27v17 char) binds: [B:132:0x024e, B:118:0x0211] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:136:0x025b  */
    /* JADX WARN: Code duplicated, block: B:137:0x025d A[PHI: r27
      0x025d: PHI (r27v13 char) = (r27v4 char), (r27v18 char) binds: [B:135:0x0259, B:116:0x020d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:139:0x0265  */
    /* JADX WARN: Code duplicated, block: B:140:0x0267 A[PHI: r27
      0x0267: PHI (r27v5 char) = (r27v13 char), (r27v18 char) binds: [B:138:0x0263, B:116:0x020d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:142:0x026c  */
    /* JADX WARN: Code duplicated, block: B:147:0x028f  */
    /* JADX WARN: Code duplicated, block: B:148:0x0292  */
    /* JADX WARN: Code duplicated, block: B:155:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:158:0x02c5 A[LOOP:2: B:103:0x01f7->B:158:0x02c5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:185:0x0361  */
    /* JADX WARN: Code duplicated, block: B:188:0x0370  */
    /* JADX WARN: Code duplicated, block: B:190:0x0382  */
    /* JADX WARN: Code duplicated, block: B:193:0x0386 A[LOOP:4: B:191:0x0383->B:193:0x0386, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:196:0x0398  */
    /* JADX WARN: Code duplicated, block: B:204:0x03d1 A[PHI: r15 r22 r23 r24 r25
      0x03d1: PHI (r15v4 java.lang.String) = (r15v3 java.lang.String), (r15v5 java.lang.String), (r15v23 java.lang.String) binds: [B:202:0x03c3, B:199:0x03a5, B:17:0x0077] A[DONT_GENERATE, DONT_INLINE]
      0x03d1: PHI (r22v2 char) = (r22v0 char), (r22v3 char), (r22v7 char) binds: [B:202:0x03c3, B:199:0x03a5, B:17:0x0077] A[DONT_GENERATE, DONT_INLINE]
      0x03d1: PHI (r23v4 java.lang.String) = (r23v0 java.lang.String), (r23v5 java.lang.String), (r23v10 java.lang.String) binds: [B:202:0x03c3, B:199:0x03a5, B:17:0x0077] A[DONT_GENERATE, DONT_INLINE]
      0x03d1: PHI (r24v6 java.util.HashMap) = (r24v2 java.util.HashMap), (r24v7 java.util.HashMap), (r24v21 java.util.HashMap) binds: [B:202:0x03c3, B:199:0x03a5, B:17:0x0077] A[DONT_GENERATE, DONT_INLINE]
      0x03d1: PHI (r25v6 java.util.HashMap) = (r25v2 java.util.HashMap), (r25v7 java.util.HashMap), (r25v20 java.util.HashMap) binds: [B:202:0x03c3, B:199:0x03a5, B:17:0x0077] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:20:0x008a  */
    /* JADX WARN: Code duplicated, block: B:211:0x0419  */
    /* JADX WARN: Code duplicated, block: B:212:0x041f  */
    /* JADX WARN: Code duplicated, block: B:215:0x0436  */
    /* JADX WARN: Code duplicated, block: B:216:0x043c  */
    /* JADX WARN: Code duplicated, block: B:219:0x0453  */
    /* JADX WARN: Code duplicated, block: B:220:0x0459  */
    /* JADX WARN: Code duplicated, block: B:239:0x03d6 A[EDGE_INSN: B:239:0x03d6->B:206:0x03d6 BREAK  A[LOOP:0: B:3:0x0044->B:207:0x03db], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:241:0x03db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:243:0x0077 A[EDGE_INSN: B:243:0x0077->B:17:0x0077 BREAK  A[LOOP:2: B:103:0x01f7->B:158:0x02c5], SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    private void m44434a(String str, JSONObject jSONObject) throws JSONException {
        HashMap map;
        char c3;
        String str2;
        String str3;
        char c4;
        char c5;
        boolean z2;
        String str4;
        String str5;
        String strTrim;
        String[] strArrSplit;
        int i3;
        String string;
        HashMap map2;
        String str6;
        int i4;
        char c6;
        String str7;
        String[] strArr;
        float fFloatValue;
        SystemClock.uptimeMillis();
        String[] strArrSplit2 = str.split("\n");
        float[] fArr = new float[3];
        int i5 = 0;
        Float fValueOf = Float.valueOf(-1.0f);
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        fArr[2] = -1.0f;
        HashMap map3 = new HashMap();
        HashMap map4 = new HashMap();
        HashMap map5 = new HashMap();
        HashMap map6 = new HashMap();
        HashMap map7 = new HashMap();
        int length = strArrSplit2.length;
        String str8 = "unknown";
        String strTrim2 = "unknown";
        String str9 = strTrim2;
        char c7 = 0;
        boolean z3 = false;
        while (true) {
            if (i5 >= length) {
                map = map6;
                map7 = map7;
                break;
            }
            String strTrim3 = strArrSplit2[i5];
            if (!TextUtils.isEmpty(strTrim3)) {
                if (c7 == 0) {
                    c3 = c7;
                    map = map6;
                    map7 = map7;
                    str2 = str8;
                    str3 = strTrim2;
                    String strTrim4 = strTrim3.trim();
                    if (strTrim4.startsWith("tag:")) {
                        strTrim2 = strTrim4.replace("tag:", "").trim();
                        c4 = 1;
                    } else {
                        strTrim2 = str3;
                        c4 = c3;
                    }
                    c5 = 4;
                } else if (c7 == 1) {
                    c3 = c7;
                    map = map6;
                    map7 = map7;
                    str2 = str8;
                    strTrim3 = strTrim3.trim();
                    String lowerCase = strTrim3.toLowerCase();
                    if (lowerCase.startsWith("shortmsg")) {
                        strTrim3.substring(strTrim3.indexOf(58));
                        z2 = false;
                    } else {
                        if (lowerCase.startsWith("reason:")) {
                            strTrim3.substring(strTrim3.indexOf(58));
                            z2 = true;
                        } else {
                            str3 = strTrim2;
                            if (lowerCase.contains("appfreeze")) {
                                str9 = "AppFreeze";
                                c4 = '\n';
                                strTrim2 = str3;
                            } else {
                                strTrim2 = str3;
                                c4 = c3;
                            }
                        }
                        c5 = 4;
                    }
                    if (lowerCase.contains("input dispatch")) {
                        str5 = "Input dispatching timed out";
                    } else {
                        if (lowerCase.contains("broadcast of intent")) {
                            str5 = "Broadcast of Intent";
                        } else if (lowerCase.contains("executing service")) {
                            str4 = strTrim2;
                            if ("null".equalsIgnoreCase(str4)) {
                                strTrim2 = strTrim3.substring(strTrim3.indexOf("service ") + 8).trim();
                                str9 = "executing service";
                            } else {
                                str9 = "executing service";
                                strTrim2 = str4;
                            }
                        } else {
                            str4 = strTrim2;
                            if (lowerCase.contains("service.startforeground")) {
                                str9 = "not call Service.startForeground";
                                strTrim2 = str4;
                            } else {
                                strTrim2 = str4;
                                str9 = str2;
                            }
                        }
                        if (z2) {
                            c4 = 2;
                            c5 = 4;
                        }
                        strTrim = strTrim3.trim();
                        if (strTrim.startsWith("Load:")) {
                            strArrSplit = strTrim.replace("Load:", "").trim().split(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);
                            if (3 == strArrSplit.length) {
                                for (i3 = 0; i3 < strArrSplit.length; i3++) {
                                    fArr[i3] = Float.valueOf(strArrSplit[i3]).floatValue();
                                }
                            }
                            c4 = 3;
                        } else {
                            c4 = c3;
                        }
                        c5 = 4;
                    }
                    str9 = str5;
                    if (z2) {
                        c4 = 2;
                        c5 = 4;
                    }
                    strTrim = strTrim3.trim();
                    if (strTrim.startsWith("Load:")) {
                        strArrSplit = strTrim.replace("Load:", "").trim().split(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);
                        if (3 == strArrSplit.length) {
                            while (i3 < strArrSplit.length) {
                                fArr[i3] = Float.valueOf(strArrSplit[i3]).floatValue();
                            }
                        }
                        c4 = 3;
                    } else {
                        c4 = c3;
                    }
                    c5 = 4;
                } else if (c7 != 2) {
                    if (c7 != 3) {
                        c3 = c7;
                        map = map6;
                        map7 = map7;
                        str2 = str8;
                    } else {
                        String[] strArrSplit3 = strTrim3.split("\\s");
                        c3 = c7;
                        str2 = str8;
                        if (strArrSplit3.length >= 2) {
                            if ("CPU".equalsIgnoreCase(strArrSplit3[0]) && "usage".equalsIgnoreCase(strArrSplit3[1])) {
                                if (strTrim3.contains("ago")) {
                                    z3 = true;
                                }
                                if (map3.isEmpty() && map4.isEmpty() && map5.isEmpty() && map7.isEmpty() && map6.isEmpty()) {
                                    map = map6;
                                    map7 = map7;
                                    c4 = c3;
                                }
                                c5 = 4;
                            } else if (map3.isEmpty() || map4.isEmpty() || map5.isEmpty() || map7.isEmpty() || map6.isEmpty()) {
                                if (map3.isEmpty() && strArrSplit3[1].equalsIgnoreCase("TOTAL:")) {
                                    string = "";
                                    map2 = map3;
                                } else if (strTrim3.contains(this.f51890d.getPackageName())) {
                                    string = "";
                                    int i6 = 0;
                                    while (i6 < strArrSplit3.length) {
                                        if (strArrSplit3[i6].contains(this.f51890d.getPackageName())) {
                                            StringBuilder sb = new StringBuilder();
                                            String str10 = strArrSplit3[i6];
                                            sb.append(str10.substring(str10.indexOf(47) + 1, strArrSplit3[i6].length() - 1));
                                            sb.append('_');
                                            string = sb.toString();
                                        }
                                        i6++;
                                        this = this;
                                    }
                                    map2 = map5;
                                } else if (map4.isEmpty() && strTrim3.contains("system_server:")) {
                                    string = "";
                                    map2 = map4;
                                } else if (map7.isEmpty() && strTrim3.contains("kswapd")) {
                                    string = "";
                                    map2 = map7;
                                } else if (map6.isEmpty() && strTrim3.contains("dex2oat")) {
                                    string = "";
                                    map2 = map6;
                                } else {
                                    string = "";
                                    map2 = null;
                                }
                                if (map2 != null) {
                                    int i7 = 0;
                                    do {
                                        str6 = "%";
                                        if (strArrSplit3[i7].contains("%")) {
                                            break;
                                        } else {
                                            i7++;
                                        }
                                    } while (i7 < strArrSplit3.length);
                                    try {
                                        float fFloatValue2 = Float.valueOf(strArrSplit3[i7].replace("%", "")).floatValue();
                                        map = map6;
                                        try {
                                            String str11 = string + C14170v8.h.f104184l;
                                            if (map2 != map3) {
                                                fFloatValue2 /= C3969d.m44922e();
                                            }
                                            try {
                                                map2.put(str11, Float.valueOf(fFloatValue2));
                                            } catch (Throwable unused) {
                                                map2.put(string + C14170v8.h.f104184l, fValueOf);
                                            }
                                        } catch (Throwable unused2) {
                                            map7 = map7;
                                            map2.put(string + C14170v8.h.f104184l, fValueOf);
                                            i4 = i7 + 3;
                                            c6 = 0;
                                            while (i4 < strArrSplit3.length) {
                                                str7 = "softirq";
                                                if (c6 != 0) {
                                                    if (c6 != 1) {
                                                        if (c6 != 2) {
                                                            c6 = c6;
                                                            if ("iowait".equalsIgnoreCase(strArrSplit3[i4])) {
                                                                str7 = "iowait";
                                                                c6 = 3;
                                                            } else if ("irq".equalsIgnoreCase(strArrSplit3[i4])) {
                                                                str7 = "irq";
                                                                c6 = 4;
                                                            } else if ("softirq".equalsIgnoreCase(strArrSplit3[i4])) {
                                                                c6 = 5;
                                                            } else if ("softirq".equalsIgnoreCase(strArrSplit3[i4])) {
                                                                c6 = 6;
                                                            }
                                                            if (str7 != null) {
                                                                fFloatValue = Float.valueOf(strArrSplit3[i4 - 1].replace(str6, "")).floatValue();
                                                                strArr = strArrSplit3;
                                                                String str12 = string + str7;
                                                                if (map2 == map3) {
                                                                    fFloatValue /= C3969d.m44922e();
                                                                }
                                                                map2.put(str12, Float.valueOf(fFloatValue));
                                                            } else {
                                                                strArr = strArrSplit3;
                                                                str6 = str6;
                                                            }
                                                            if (c6 >= 6) {
                                                                break;
                                                                break;
                                                            } else {
                                                                i4 += 3;
                                                                strArrSplit3 = strArr;
                                                                str6 = str6;
                                                            }
                                                        } else if (c6 != 3) {
                                                            c6 = c6;
                                                            if ("irq".equalsIgnoreCase(strArrSplit3[i4])) {
                                                                str7 = "irq";
                                                                c6 = 4;
                                                            } else if ("softirq".equalsIgnoreCase(strArrSplit3[i4])) {
                                                                c6 = 5;
                                                            } else if ("softirq".equalsIgnoreCase(strArrSplit3[i4])) {
                                                                c6 = 6;
                                                            }
                                                            if (str7 != null) {
                                                                fFloatValue = Float.valueOf(strArrSplit3[i4 - 1].replace(str6, "")).floatValue();
                                                                strArr = strArrSplit3;
                                                                String str13 = string + str7;
                                                                if (map2 == map3) {
                                                                    fFloatValue /= C3969d.m44922e();
                                                                }
                                                                map2.put(str13, Float.valueOf(fFloatValue));
                                                            } else {
                                                                strArr = strArrSplit3;
                                                                str6 = str6;
                                                            }
                                                            if (c6 >= 6) {
                                                                break;
                                                                break;
                                                            } else {
                                                                i4 += 3;
                                                                strArrSplit3 = strArr;
                                                                str6 = str6;
                                                            }
                                                        } else if (c6 != 4) {
                                                            c6 = c6;
                                                            if (c6 != 5) {
                                                                if ("softirq".equalsIgnoreCase(strArrSplit3[i4])) {
                                                                    c6 = 6;
                                                                }
                                                            }
                                                            if (str7 != null) {
                                                                try {
                                                                    fFloatValue = Float.valueOf(strArrSplit3[i4 - 1].replace(str6, "")).floatValue();
                                                                    strArr = strArrSplit3;
                                                                    try {
                                                                        String str14 = string + str7;
                                                                        if (map2 == map3) {
                                                                            fFloatValue /= C3969d.m44922e();
                                                                        }
                                                                        try {
                                                                            map2.put(str14, Float.valueOf(fFloatValue));
                                                                        } catch (Throwable unused3) {
                                                                            map2.put(string + str7, fValueOf);
                                                                        }
                                                                    } catch (Throwable unused4) {
                                                                        str6 = str6;
                                                                        map2.put(string + str7, fValueOf);
                                                                        if (c6 >= 6) {
                                                                            break;
                                                                            str3 = strTrim2;
                                                                            strTrim2 = str3;
                                                                            c4 = c3;
                                                                            c5 = 4;
                                                                            if (c4 >= c5) {
                                                                                break;
                                                                                String str15 = str9;
                                                                                jSONObject.put("anr_tag", strTrim2);
                                                                                jSONObject.put("anr_has_ago", String.valueOf(z3));
                                                                                jSONObject.put("anr_reason", str15);
                                                                                m44435a(map5, jSONObject, MBridgeConstans.DYNAMIC_VIEW_WX_APP);
                                                                                m44435a(map3, jSONObject, C14170v8.h.f104184l);
                                                                                if (map4.isEmpty()) {
                                                                                    jSONObject.put("npth_anr_systemserver_total", "not found");
                                                                                } else {
                                                                                    jSONObject.put("npth_anr_systemserver_total", m44440b(C3982q.m45050a(map4).floatValue()));
                                                                                }
                                                                                if (map7.isEmpty()) {
                                                                                    jSONObject.put("npth_anr_kswapd_total", "not found");
                                                                                } else {
                                                                                    jSONObject.put("npth_anr_kswapd_total", m44440b(C3982q.m45050a(map7).floatValue()));
                                                                                }
                                                                                if (map.isEmpty()) {
                                                                                    jSONObject.put("npth_anr_dex2oat_total", "not found");
                                                                                } else {
                                                                                    jSONObject.put("npth_anr_dex2oat_total", m44440b(C3982q.m45050a(map).floatValue()));
                                                                                }
                                                                            }
                                                                            i5++;
                                                                            c7 = c4;
                                                                            strArrSplit2 = strArrSplit2;
                                                                            length = length;
                                                                            str8 = str2;
                                                                            map6 = map;
                                                                            map7 = map7;
                                                                        } else {
                                                                            i4 += 3;
                                                                            strArrSplit3 = strArr;
                                                                            str6 = str6;
                                                                        }
                                                                    }
                                                                } catch (Throwable unused5) {
                                                                    strArr = strArrSplit3;
                                                                }
                                                            } else {
                                                                strArr = strArrSplit3;
                                                                str6 = str6;
                                                            }
                                                            if (c6 >= 6) {
                                                                break;
                                                            }
                                                            i4 += 3;
                                                            strArrSplit3 = strArr;
                                                            str6 = str6;
                                                        } else {
                                                            c6 = c6;
                                                            if ("softirq".equalsIgnoreCase(strArrSplit3[i4])) {
                                                                c6 = 5;
                                                            } else if ("softirq".equalsIgnoreCase(strArrSplit3[i4])) {
                                                                c6 = 6;
                                                            }
                                                            if (str7 != null) {
                                                                fFloatValue = Float.valueOf(strArrSplit3[i4 - 1].replace(str6, "")).floatValue();
                                                                strArr = strArrSplit3;
                                                                String str16 = string + str7;
                                                                if (map2 == map3) {
                                                                    fFloatValue /= C3969d.m44922e();
                                                                }
                                                                map2.put(str16, Float.valueOf(fFloatValue));
                                                            } else {
                                                                strArr = strArrSplit3;
                                                                str6 = str6;
                                                            }
                                                            if (c6 >= 6) {
                                                                break;
                                                                break;
                                                            } else {
                                                                i4 += 3;
                                                                strArrSplit3 = strArr;
                                                                str6 = str6;
                                                            }
                                                        }
                                                    }
                                                    c6 = c6;
                                                    str7 = null;
                                                    if (str7 != null) {
                                                        fFloatValue = Float.valueOf(strArrSplit3[i4 - 1].replace(str6, "")).floatValue();
                                                        strArr = strArrSplit3;
                                                        String str17 = string + str7;
                                                        if (map2 == map3) {
                                                            fFloatValue /= C3969d.m44922e();
                                                        }
                                                        map2.put(str17, Float.valueOf(fFloatValue));
                                                    } else {
                                                        strArr = strArrSplit3;
                                                        str6 = str6;
                                                    }
                                                    if (c6 >= 6) {
                                                        break;
                                                        break;
                                                    } else {
                                                        i4 += 3;
                                                        strArrSplit3 = strArr;
                                                        str6 = str6;
                                                    }
                                                } else {
                                                    if ("user".equalsIgnoreCase(strArrSplit3[i4])) {
                                                        str7 = "user";
                                                        c6 = 1;
                                                    }
                                                    if (str7 != null) {
                                                        fFloatValue = Float.valueOf(strArrSplit3[i4 - 1].replace(str6, "")).floatValue();
                                                        strArr = strArrSplit3;
                                                        String str18 = string + str7;
                                                        if (map2 == map3) {
                                                            fFloatValue /= C3969d.m44922e();
                                                        }
                                                        map2.put(str18, Float.valueOf(fFloatValue));
                                                    } else {
                                                        strArr = strArrSplit3;
                                                        str6 = str6;
                                                    }
                                                    if (c6 >= 6) {
                                                        break;
                                                        break;
                                                    } else {
                                                        i4 += 3;
                                                        strArrSplit3 = strArr;
                                                        str6 = str6;
                                                    }
                                                }
                                                if ("kernel".equalsIgnoreCase(strArrSplit3[i4])) {
                                                    str7 = "kernel";
                                                    c6 = 2;
                                                } else if ("iowait".equalsIgnoreCase(strArrSplit3[i4])) {
                                                    str7 = "iowait";
                                                    c6 = 3;
                                                } else if ("irq".equalsIgnoreCase(strArrSplit3[i4])) {
                                                    str7 = "irq";
                                                    c6 = 4;
                                                } else if ("softirq".equalsIgnoreCase(strArrSplit3[i4])) {
                                                    c6 = 5;
                                                } else if ("softirq".equalsIgnoreCase(strArrSplit3[i4])) {
                                                    c6 = 6;
                                                } else {
                                                    c6 = c6;
                                                    str7 = null;
                                                }
                                                if (str7 != null) {
                                                    fFloatValue = Float.valueOf(strArrSplit3[i4 - 1].replace(str6, "")).floatValue();
                                                    strArr = strArrSplit3;
                                                    String str19 = string + str7;
                                                    if (map2 == map3) {
                                                        fFloatValue /= C3969d.m44922e();
                                                    }
                                                    map2.put(str19, Float.valueOf(fFloatValue));
                                                } else {
                                                    strArr = strArrSplit3;
                                                    str6 = str6;
                                                }
                                                if (c6 >= 6) {
                                                    break;
                                                    break;
                                                } else {
                                                    i4 += 3;
                                                    strArrSplit3 = strArr;
                                                    str6 = str6;
                                                }
                                            }
                                            str3 = strTrim2;
                                            strTrim2 = str3;
                                            c4 = c3;
                                            c5 = 4;
                                            if (c4 >= c5) {
                                                break;
                                                String str110 = str9;
                                                jSONObject.put("anr_tag", strTrim2);
                                                jSONObject.put("anr_has_ago", String.valueOf(z3));
                                                jSONObject.put("anr_reason", str110);
                                                m44435a(map5, jSONObject, MBridgeConstans.DYNAMIC_VIEW_WX_APP);
                                                m44435a(map3, jSONObject, C14170v8.h.f104184l);
                                                if (map4.isEmpty()) {
                                                    jSONObject.put("npth_anr_systemserver_total", "not found");
                                                } else {
                                                    jSONObject.put("npth_anr_systemserver_total", m44440b(C3982q.m45050a(map4).floatValue()));
                                                }
                                                if (map7.isEmpty()) {
                                                    jSONObject.put("npth_anr_kswapd_total", "not found");
                                                } else {
                                                    jSONObject.put("npth_anr_kswapd_total", m44440b(C3982q.m45050a(map7).floatValue()));
                                                }
                                                if (map.isEmpty()) {
                                                    jSONObject.put("npth_anr_dex2oat_total", "not found");
                                                } else {
                                                    jSONObject.put("npth_anr_dex2oat_total", m44440b(C3982q.m45050a(map).floatValue()));
                                                }
                                            }
                                            i5++;
                                            c7 = c4;
                                            strArrSplit2 = strArrSplit2;
                                            length = length;
                                            str8 = str2;
                                            map6 = map;
                                            map7 = map7;
                                        }
                                    } catch (Throwable unused6) {
                                        map = map6;
                                    }
                                    i4 = i7 + 3;
                                    c6 = 0;
                                    while (i4 < strArrSplit3.length) {
                                        str7 = "softirq";
                                        if (c6 != 0) {
                                            if (c6 != 1) {
                                                if (c6 != 2) {
                                                    c6 = c6;
                                                    if ("iowait".equalsIgnoreCase(strArrSplit3[i4])) {
                                                        str7 = "iowait";
                                                        c6 = 3;
                                                    } else if ("irq".equalsIgnoreCase(strArrSplit3[i4])) {
                                                        str7 = "irq";
                                                        c6 = 4;
                                                    } else if ("softirq".equalsIgnoreCase(strArrSplit3[i4])) {
                                                        c6 = 5;
                                                    } else if ("softirq".equalsIgnoreCase(strArrSplit3[i4])) {
                                                        c6 = 6;
                                                    }
                                                    if (str7 != null) {
                                                        fFloatValue = Float.valueOf(strArrSplit3[i4 - 1].replace(str6, "")).floatValue();
                                                        strArr = strArrSplit3;
                                                        String str111 = string + str7;
                                                        if (map2 == map3) {
                                                            fFloatValue /= C3969d.m44922e();
                                                        }
                                                        map2.put(str111, Float.valueOf(fFloatValue));
                                                    } else {
                                                        strArr = strArrSplit3;
                                                        str6 = str6;
                                                    }
                                                    if (c6 >= 6) {
                                                        break;
                                                        break;
                                                    } else {
                                                        i4 += 3;
                                                        strArrSplit3 = strArr;
                                                        str6 = str6;
                                                    }
                                                } else if (c6 != 3) {
                                                    c6 = c6;
                                                    if ("irq".equalsIgnoreCase(strArrSplit3[i4])) {
                                                        str7 = "irq";
                                                        c6 = 4;
                                                    } else if ("softirq".equalsIgnoreCase(strArrSplit3[i4])) {
                                                        c6 = 5;
                                                    } else if ("softirq".equalsIgnoreCase(strArrSplit3[i4])) {
                                                        c6 = 6;
                                                    }
                                                    if (str7 != null) {
                                                        fFloatValue = Float.valueOf(strArrSplit3[i4 - 1].replace(str6, "")).floatValue();
                                                        strArr = strArrSplit3;
                                                        String str112 = string + str7;
                                                        if (map2 == map3) {
                                                            fFloatValue /= C3969d.m44922e();
                                                        }
                                                        map2.put(str112, Float.valueOf(fFloatValue));
                                                    } else {
                                                        strArr = strArrSplit3;
                                                        str6 = str6;
                                                    }
                                                    if (c6 >= 6) {
                                                        break;
                                                        break;
                                                    } else {
                                                        i4 += 3;
                                                        strArrSplit3 = strArr;
                                                        str6 = str6;
                                                    }
                                                } else if (c6 != 4) {
                                                    c6 = c6;
                                                    if (c6 != 5) {
                                                        if ("softirq".equalsIgnoreCase(strArrSplit3[i4])) {
                                                            c6 = 6;
                                                        }
                                                    }
                                                    if (str7 != null) {
                                                        fFloatValue = Float.valueOf(strArrSplit3[i4 - 1].replace(str6, "")).floatValue();
                                                        strArr = strArrSplit3;
                                                        String str113 = string + str7;
                                                        if (map2 == map3) {
                                                            fFloatValue /= C3969d.m44922e();
                                                        }
                                                        map2.put(str113, Float.valueOf(fFloatValue));
                                                    } else {
                                                        strArr = strArrSplit3;
                                                        str6 = str6;
                                                    }
                                                    if (c6 >= 6) {
                                                        break;
                                                        break;
                                                    } else {
                                                        i4 += 3;
                                                        strArrSplit3 = strArr;
                                                        str6 = str6;
                                                    }
                                                } else {
                                                    c6 = c6;
                                                    if ("softirq".equalsIgnoreCase(strArrSplit3[i4])) {
                                                        c6 = 5;
                                                    } else if ("softirq".equalsIgnoreCase(strArrSplit3[i4])) {
                                                        c6 = 6;
                                                    }
                                                    if (str7 != null) {
                                                        fFloatValue = Float.valueOf(strArrSplit3[i4 - 1].replace(str6, "")).floatValue();
                                                        strArr = strArrSplit3;
                                                        String str114 = string + str7;
                                                        if (map2 == map3) {
                                                            fFloatValue /= C3969d.m44922e();
                                                        }
                                                        map2.put(str114, Float.valueOf(fFloatValue));
                                                    } else {
                                                        strArr = strArrSplit3;
                                                        str6 = str6;
                                                    }
                                                    if (c6 >= 6) {
                                                        break;
                                                        break;
                                                    } else {
                                                        i4 += 3;
                                                        strArrSplit3 = strArr;
                                                        str6 = str6;
                                                    }
                                                }
                                            }
                                            c6 = c6;
                                            str7 = null;
                                            if (str7 != null) {
                                                fFloatValue = Float.valueOf(strArrSplit3[i4 - 1].replace(str6, "")).floatValue();
                                                strArr = strArrSplit3;
                                                String str115 = string + str7;
                                                if (map2 == map3) {
                                                    fFloatValue /= C3969d.m44922e();
                                                }
                                                map2.put(str115, Float.valueOf(fFloatValue));
                                            } else {
                                                strArr = strArrSplit3;
                                                str6 = str6;
                                            }
                                            if (c6 >= 6) {
                                                break;
                                                break;
                                            } else {
                                                i4 += 3;
                                                strArrSplit3 = strArr;
                                                str6 = str6;
                                            }
                                        } else {
                                            if ("user".equalsIgnoreCase(strArrSplit3[i4])) {
                                                str7 = "user";
                                                c6 = 1;
                                            }
                                            if (str7 != null) {
                                                fFloatValue = Float.valueOf(strArrSplit3[i4 - 1].replace(str6, "")).floatValue();
                                                strArr = strArrSplit3;
                                                String str116 = string + str7;
                                                if (map2 == map3) {
                                                    fFloatValue /= C3969d.m44922e();
                                                }
                                                map2.put(str116, Float.valueOf(fFloatValue));
                                            } else {
                                                strArr = strArrSplit3;
                                                str6 = str6;
                                            }
                                            if (c6 >= 6) {
                                                break;
                                                break;
                                            } else {
                                                i4 += 3;
                                                strArrSplit3 = strArr;
                                                str6 = str6;
                                            }
                                        }
                                        if ("kernel".equalsIgnoreCase(strArrSplit3[i4])) {
                                            str7 = "kernel";
                                            c6 = 2;
                                        } else if ("iowait".equalsIgnoreCase(strArrSplit3[i4])) {
                                            str7 = "iowait";
                                            c6 = 3;
                                        } else if ("irq".equalsIgnoreCase(strArrSplit3[i4])) {
                                            str7 = "irq";
                                            c6 = 4;
                                        } else if ("softirq".equalsIgnoreCase(strArrSplit3[i4])) {
                                            c6 = 5;
                                        } else if ("softirq".equalsIgnoreCase(strArrSplit3[i4])) {
                                            c6 = 6;
                                        } else {
                                            c6 = c6;
                                            str7 = null;
                                        }
                                        if (str7 != null) {
                                            fFloatValue = Float.valueOf(strArrSplit3[i4 - 1].replace(str6, "")).floatValue();
                                            strArr = strArrSplit3;
                                            String str117 = string + str7;
                                            if (map2 == map3) {
                                                fFloatValue /= C3969d.m44922e();
                                            }
                                            map2.put(str117, Float.valueOf(fFloatValue));
                                        } else {
                                            strArr = strArrSplit3;
                                            str6 = str6;
                                        }
                                        if (c6 >= 6) {
                                            break;
                                            break;
                                        } else {
                                            i4 += 3;
                                            strArrSplit3 = strArr;
                                            str6 = str6;
                                        }
                                    }
                                } else {
                                    map = map6;
                                    map7 = map7;
                                }
                            }
                            map = map6;
                            map7 = map7;
                            c4 = 4;
                            c5 = 4;
                        } else {
                            map = map6;
                            map7 = map7;
                        }
                    }
                    str3 = strTrim2;
                    strTrim2 = str3;
                    c4 = c3;
                    c5 = 4;
                } else {
                    c3 = c7;
                    map = map6;
                    map7 = map7;
                    str2 = str8;
                    strTrim = strTrim3.trim();
                    if (strTrim.startsWith("Load:")) {
                        strArrSplit = strTrim.replace("Load:", "").trim().split(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);
                        if (3 == strArrSplit.length) {
                            while (i3 < strArrSplit.length) {
                                fArr[i3] = Float.valueOf(strArrSplit[i3]).floatValue();
                            }
                        }
                        c4 = 3;
                    } else {
                        c4 = c3;
                    }
                    c5 = 4;
                }
                if (c4 >= c5) {
                    break;
                }
            } else {
                c4 = c7;
                map = map6;
                map7 = map7;
                str2 = str8;
            }
            i5++;
            c7 = c4;
            strArrSplit2 = strArrSplit2;
            length = length;
            str8 = str2;
            map6 = map;
            map7 = map7;
        }
        String str118 = str9;
        jSONObject.put("anr_tag", strTrim2);
        jSONObject.put("anr_has_ago", String.valueOf(z3));
        jSONObject.put("anr_reason", str118);
        m44435a(map5, jSONObject, MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        m44435a(map3, jSONObject, C14170v8.h.f104184l);
        if (map4.isEmpty()) {
            jSONObject.put("npth_anr_systemserver_total", "not found");
        } else {
            jSONObject.put("npth_anr_systemserver_total", m44440b(C3982q.m45050a(map4).floatValue()));
        }
        if (map7.isEmpty()) {
            jSONObject.put("npth_anr_kswapd_total", "not found");
        } else {
            jSONObject.put("npth_anr_kswapd_total", m44440b(C3982q.m45050a(map7).floatValue()));
        }
        if (map.isEmpty()) {
            jSONObject.put("npth_anr_dex2oat_total", "not found");
        } else {
            jSONObject.put("npth_anr_dex2oat_total", m44440b(C3982q.m45050a(map).floatValue()));
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m44435a(HashMap<String, Float> map, JSONObject jSONObject, String str) throws JSONException {
        String str2;
        String strM44432a;
        String str3 = "npth_anr_" + str;
        if (map.isEmpty()) {
            str2 = str3 + "_total";
            strM44432a = "not found";
        } else {
            float fFloatValue = 0.0f;
            float fFloatValue2 = 0.0f;
            float fFloatValue3 = 0.0f;
            float fFloatValue4 = 0.0f;
            float fFloatValue5 = 0.0f;
            for (Map.Entry<String, Float> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key.endsWith("user")) {
                    fFloatValue += entry.getValue().floatValue();
                } else if (key.endsWith("kernel")) {
                    fFloatValue2 += entry.getValue().floatValue();
                } else if (key.endsWith("iowait")) {
                    fFloatValue3 += entry.getValue().floatValue();
                } else if (key.endsWith("irq")) {
                    fFloatValue4 += entry.getValue().floatValue();
                } else if (key.endsWith("softirq")) {
                    fFloatValue5 += entry.getValue().floatValue();
                }
            }
            float f3 = fFloatValue + fFloatValue2 + fFloatValue3 + fFloatValue4 + fFloatValue5;
            jSONObject.put(str3 + "_total", m44440b(f3));
            jSONObject.put(str3 + "_kernel_user_ratio", m44432a(fFloatValue2, f3));
            str2 = str3 + "_iowait_user_ratio";
            strM44432a = m44432a(fFloatValue3, f3);
        }
        jSONObject.put(str2, strM44432a);
    }

    /* JADX INFO: renamed from: a */
    private void m44436a(JSONArray jSONArray) {
        int[] iArrM44443b;
        int[] iArrM44443b2;
        if (jSONArray == null) {
            return;
        }
        this.f51895j = null;
        this.f51902q = null;
        this.f51903r = 0;
        JSONArray jSONArray2 = new JSONArray();
        JSONArray jSONArray3 = new JSONArray();
        JSONArray jSONArray4 = new JSONArray();
        this.f51897l = "unknown";
        this.f51898m = "unknown";
        this.f51899n = "unknown";
        int[] iArr = {0, 0, 0};
        JSONArray jSONArray5 = jSONArray4;
        String strTrim = null;
        boolean z2 = false;
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            String strOptString = jSONArray.optString(i3);
            if (TextUtils.isEmpty(strOptString)) {
                if (jSONArray5.length() > 0 && !TextUtils.isEmpty(strTrim)) {
                    if (this.f51895j == null && C14170v8.h.f104162Z.equals(strTrim)) {
                        this.f51895j = m44445c(jSONArray5);
                    } else {
                        jSONArray2.put(m44433a(strTrim, jSONArray5));
                    }
                    try {
                        if (!C14170v8.h.f104162Z.equals(strTrim)) {
                            strTrim = strTrim.substring(0, strTrim.indexOf(40)).trim();
                        }
                    } catch (Throwable unused) {
                    }
                    String str = strTrim;
                    if (!m44439a(str)) {
                        try {
                            iArrM44443b2 = m44443b(jSONArray5);
                        } catch (IllegalArgumentException e3) {
                            C3915c.m44529a().m44537a("NPTH_CATCH", e3);
                            iArrM44443b2 = null;
                        } catch (Throwable unused2) {
                            iArrM44443b2 = null;
                        }
                        if (iArrM44443b2 != null) {
                            int i4 = iArrM44443b2[0];
                            if (i4 > iArr[0]) {
                                iArr[0] = i4;
                                this.f51897l = str;
                            }
                            int i5 = iArrM44443b2[1];
                            if (i5 > iArr[1]) {
                                iArr[1] = i5;
                                this.f51898m = str;
                            }
                            int i6 = iArrM44443b2[2];
                            if (i6 > iArr[2]) {
                                iArr[2] = i6;
                                this.f51899n = str;
                            }
                        }
                    }
                }
                if (jSONArray5.length() > 0) {
                    jSONArray5 = new JSONArray();
                }
                strTrim = null;
            } else {
                if (z2) {
                    if (z2) {
                        if (strOptString.contains(" prio=")) {
                            if (jSONArray5.length() > 0 && !TextUtils.isEmpty(strTrim)) {
                                if (this.f51895j == null && C14170v8.h.f104162Z.equals(strTrim)) {
                                    this.f51895j = m44445c(jSONArray5);
                                } else {
                                    jSONArray2.put(m44433a(strTrim, jSONArray5));
                                }
                                try {
                                    if (!C14170v8.h.f104162Z.equals(strTrim)) {
                                        strTrim = strTrim.substring(0, strTrim.indexOf(40)).trim();
                                    }
                                } catch (Throwable unused3) {
                                }
                                String str2 = strTrim;
                                if (!m44439a(str2)) {
                                    try {
                                        iArrM44443b = m44443b(jSONArray5);
                                    } catch (IllegalArgumentException e4) {
                                        C3915c.m44529a().m44537a("NPTH_CATCH", e4);
                                        iArrM44443b = null;
                                    } catch (Throwable unused4) {
                                        iArrM44443b = null;
                                    }
                                    if (iArrM44443b != null) {
                                        int i7 = iArrM44443b[0];
                                        if (i7 > iArr[0]) {
                                            iArr[0] = i7;
                                            this.f51897l = str2;
                                        }
                                        int i8 = iArrM44443b[1];
                                        if (i8 > iArr[1]) {
                                            iArr[1] = i8;
                                            this.f51898m = str2;
                                        }
                                        int i9 = iArrM44443b[2];
                                        if (i9 > iArr[2]) {
                                            iArr[2] = i9;
                                            this.f51899n = str2;
                                        }
                                    }
                                }
                            }
                            String strSubstring = strOptString.substring(1, strOptString.indexOf(34, 1));
                            strTrim = C14170v8.h.f104162Z.equals(strSubstring) ? strSubstring : strSubstring + "  (" + strOptString.substring(strOptString.indexOf(34, 2) + 1) + " )";
                            if (jSONArray5.length() > 0) {
                                jSONArray5 = new JSONArray();
                            }
                        } else if (TextUtils.isEmpty(strTrim)) {
                        }
                        jSONArray5.put(strOptString);
                    }
                } else if (strOptString.startsWith("DALVIK THREADS") || strOptString.startsWith("suspend") || strOptString.startsWith("\"")) {
                    z2 = true;
                }
                jSONArray3.put(strOptString);
            }
        }
        if (jSONArray2.length() > 0) {
            this.f51901p = jSONArray3;
            try {
                JSONObject jSONObject = new JSONObject();
                this.f51902q = jSONObject;
                jSONObject.put("thread_all_count", jSONArray2.length());
                this.f51902q.put("thread_stacks", jSONArray2);
            } catch (JSONException e5) {
                e5.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m44437a(long j3) {
        if (this.f51910y) {
            this.f51910y = false;
            m44441b(j3);
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private boolean m44439a(String str) {
        if (this.f51886D == null) {
            JSONArray jSONArrayM45214c = C3999a.m45214c();
            if (jSONArrayM45214c != null) {
                this.f51886D = new LinkedList();
                this.f51900o = jSONArrayM45214c.optString(0);
                for (int i3 = 1; i3 < jSONArrayM45214c.length(); i3++) {
                    try {
                        this.f51886D.add(Pattern.compile(jSONArrayM45214c.optString(i3)));
                    } catch (Throwable unused) {
                    }
                }
            }
            if (this.f51886D == null) {
                LinkedList linkedList = new LinkedList();
                this.f51886D = linkedList;
                linkedList.add(Pattern.compile("^main$"));
                this.f51886D.add(Pattern.compile("^default_npth_thread$"));
                this.f51886D.add(Pattern.compile("^RenderThread$"));
                this.f51886D.add(Pattern.compile("^Jit thread pool worker thread.*$"));
            }
        }
        Iterator<Pattern> it = this.f51886D.iterator();
        while (it.hasNext()) {
            if (it.next().matcher(str).matches()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    private static String m44440b(float f3) {
        return m44431a(f3 / 100.0f);
    }

    /* JADX INFO: renamed from: b */
    private void m44441b(long j3) {
        if (this.f51883A != this.f51911z) {
            try {
                this.f51904s = System.currentTimeMillis();
                this.f51906u = C3909g.m44478b().m44503c();
                this.f51905t = C3913k.m44526a(100, j3);
                this.f51896k = C3909g.m44478b().m44500a(j3).m44508a();
                JSONObject jSONObject = new JSONObject();
                this.f51907v = jSONObject;
                C3966a.m44895a(this.f51890d, jSONObject);
                this.f51908w = m44446g();
                this.f51894i = !Npth.hasCrash();
            } catch (Throwable unused) {
            }
            try {
                this.f51892g = this.f51904s;
                String strM45009b = C3979n.m45009b();
                File file = new File(new File(C3979n.m45020f(this.f51890d), strM45009b), "trace_" + C3966a.m44902c(this.f51890d).replace(':', '_') + ".txt");
                file.getParentFile().mkdirs();
                C3973h.m44941a(file, C3967b.m44907a().format(new Date(System.currentTimeMillis())) + "\n", false);
                C4028r.m45425a("anr_trace", strM45009b);
                NativeImpl.m45138i(file.getAbsolutePath());
                try {
                    JSONArray jSONArrayM44952b = C3973h.m44952b(file.getAbsolutePath());
                    this.f51901p = jSONArrayM44952b;
                    m44436a(jSONArrayM44952b);
                } catch (IOException unused2) {
                } catch (Throwable th) {
                    C3915c.m44529a().m44537a("NPTH_CATCH", th);
                }
                if (this.f51895j == null) {
                    this.f51895j = C3906d.m44467a(true);
                }
            } catch (Throwable th2) {
                C3915c.m44529a().m44537a("NPTH_CATCH", th2);
            }
            C3971f.m44925a();
        } else {
            try {
                this.f51892g = this.f51904s;
                String strM45009b2 = C3979n.m45009b();
                File file2 = new File(new File(C3979n.m45020f(this.f51890d), strM45009b2), "trace" + C3966a.m44902c(this.f51890d).replace(':', '_') + ".txt");
                file2.getParentFile().mkdirs();
                C3973h.m44941a(file2, C3967b.m44907a().format(new Date(System.currentTimeMillis())) + "\n", false);
                C4028r.m45425a("anr_trace", strM45009b2);
                NativeImpl.m45138i(file2.getAbsolutePath());
                try {
                    JSONArray jSONArrayM44952b2 = C3973h.m44952b(file2.getAbsolutePath());
                    this.f51901p = jSONArrayM44952b2;
                    m44436a(jSONArrayM44952b2);
                } catch (IOException unused3) {
                } catch (Throwable th3) {
                    C3915c.m44529a().m44537a("NPTH_CATCH", th3);
                }
                if (this.f51895j == null) {
                    this.f51895j = C3906d.m44467a(true);
                }
            } catch (Throwable th4) {
                C3915c.m44529a().m44537a("NPTH_CATCH", th4);
            }
        }
        long j4 = this.f51911z;
        this.f51883A = j4;
        this.f51911z = -1L;
        if (j4 == -1) {
            this.f51883A = (-1) - 1;
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m44442b(String str, JSONArray jSONArray) {
        for (ICrashCallback iCrashCallback : C4025o.m45367a().m45314e()) {
            try {
                if (iCrashCallback instanceof C3902b) {
                    ((C3902b) iCrashCallback).m44427a(CrashType.ANR, str, (Thread) null, jSONArray);
                } else {
                    iCrashCallback.onCrash(CrashType.ANR, str, null);
                }
            } catch (Throwable th) {
                C3915c.m44529a().m44537a("NPTH_CATCH", th);
            }
        }
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    private int[] m44443b(@NonNull JSONArray jSONArray) {
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            String strOptString = jSONArray.optString(i3);
            int iIndexOf = (strOptString == null || strOptString.isEmpty()) ? -1 : strOptString.indexOf("utm=");
            if (iIndexOf > 0) {
                if (this.f51888b == null) {
                    this.f51888b = Pattern.compile("[^0-9]+");
                }
                String[] strArrSplit = this.f51888b.split(strOptString.substring(iIndexOf));
                if (strArrSplit == null || strArrSplit.length < 2) {
                    return null;
                }
                try {
                    int iIntValue = Integer.decode(strArrSplit[1]).intValue();
                    int iIntValue2 = Integer.decode(strArrSplit[2]).intValue();
                    return new int[]{iIntValue, iIntValue2, iIntValue + iIntValue2};
                } catch (Throwable unused) {
                    throw new IllegalArgumentException("Err stack line: " + strOptString);
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    private String m44444c(long j3) {
        long jM44759j = j3 - C3944i.m44759j();
        if (jM44759j < 30000) {
            return "0 - 30s";
        }
        if (jM44759j < ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS) {
            return "30s - 1min";
        }
        if (jM44759j < UnityAdsConstants.Timeout.INIT_TIMEOUT_MS) {
            return "1min - 2min";
        }
        if (jM44759j < 300000) {
            return "2min - 5min";
        }
        if (jM44759j < TTAdConstant.AD_MAX_EVENT_TIME) {
            return "5min - 10min";
        }
        if (jM44759j < 1800000) {
            return "10min - 30min";
        }
        return jM44759j < 3600000 ? "30min - 1h" : "1h - ";
    }

    /* JADX INFO: renamed from: c */
    private JSONObject m44445c(@NonNull JSONArray jSONArray) {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArrayM44971a = C3976k.m44971a(256, 128, jSONArray);
        if (jSONArrayM44971a.length() != jSONArray.length()) {
            this.f51903r++;
        }
        try {
            jSONObject.put("thread_number", 1);
            StringBuilder sb = new StringBuilder();
            for (int i3 = 0; i3 < jSONArrayM44971a.length(); i3++) {
                sb.append(jSONArrayM44971a.getString(i3));
                sb.append('\n');
            }
            jSONObject.put("mainStackFromTrace", sb.toString());
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    private boolean m44446g() {
        boolean zM44899a = C3966a.m44899a(this.f51890d);
        boolean z2 = !zM44899a;
        if (zM44899a || C4001b.m45249d().m45275e() > 2000) {
            return z2;
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    private File m44447h() {
        if (this.f51887E == null) {
            this.f51887E = new File(this.f51890d.getFilesDir(), "has_anr_signal_" + C3966a.m44902c(this.f51890d).replaceAll(StringUtils.PROCESS_POSTFIX_DELIMITER, "_"));
        }
        return this.f51887E;
    }

    /* JADX INFO: renamed from: i */
    private boolean m44448i() {
        return C3999a.m45221i();
    }

    /* JADX INFO: renamed from: a */
    public void m44449a() {
        if (this.f51891e) {
            return;
        }
        this.f51889c = new C3905c(this);
        this.f51892g = C3944i.m44759j();
        this.f51891e = true;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0287  */
    /* JADX WARN: Code duplicated, block: B:104:0x033f  */
    /* JADX WARN: Code duplicated, block: B:105:0x0342  */
    /* JADX WARN: Code duplicated, block: B:108:0x0365  */
    /* JADX WARN: Code duplicated, block: B:109:0x0368  */
    /* JADX WARN: Code duplicated, block: B:112:0x039b A[Catch: all -> 0x0280, TRY_LEAVE, TryCatch #1 {all -> 0x0280, blocks: (B:98:0x027a, B:102:0x0288, B:106:0x0344, B:110:0x036a, B:112:0x039b, B:119:0x03ae, B:120:0x03b8, B:122:0x03be, B:115:0x03a8), top: B:149:0x027a, inners: #7 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:120:0x03b8 A[Catch: all -> 0x0280, TryCatch #1 {all -> 0x0280, blocks: (B:98:0x027a, B:102:0x0288, B:106:0x0344, B:110:0x036a, B:112:0x039b, B:119:0x03ae, B:120:0x03b8, B:122:0x03be, B:115:0x03a8), top: B:149:0x027a, inners: #7 }] */
    /* JADX WARN: Code duplicated, block: B:122:0x03be A[Catch: all -> 0x0280, TRY_LEAVE, TryCatch #1 {all -> 0x0280, blocks: (B:98:0x027a, B:102:0x0288, B:106:0x0344, B:110:0x036a, B:112:0x039b, B:119:0x03ae, B:120:0x03b8, B:122:0x03be, B:115:0x03a8), top: B:149:0x027a, inners: #7 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x03e8 A[Catch: all -> 0x01fc, TRY_ENTER, TryCatch #8 {all -> 0x01fc, blocks: (B:78:0x0181, B:84:0x0201, B:86:0x0206, B:89:0x020f, B:91:0x0213, B:93:0x0219, B:95:0x0221, B:126:0x03e8, B:127:0x0411, B:129:0x0415, B:130:0x041b, B:137:0x0470, B:94:0x021f), top: B:162:0x0181 }] */
    /* JADX WARN: Code duplicated, block: B:127:0x0411 A[Catch: all -> 0x01fc, TryCatch #8 {all -> 0x01fc, blocks: (B:78:0x0181, B:84:0x0201, B:86:0x0206, B:89:0x020f, B:91:0x0213, B:93:0x0219, B:95:0x0221, B:126:0x03e8, B:127:0x0411, B:129:0x0415, B:130:0x041b, B:137:0x0470, B:94:0x021f), top: B:162:0x0181 }] */
    /* JADX WARN: Code duplicated, block: B:129:0x0415 A[Catch: all -> 0x01fc, TryCatch #8 {all -> 0x01fc, blocks: (B:78:0x0181, B:84:0x0201, B:86:0x0206, B:89:0x020f, B:91:0x0213, B:93:0x0219, B:95:0x0221, B:126:0x03e8, B:127:0x0411, B:129:0x0415, B:130:0x041b, B:137:0x0470, B:94:0x021f), top: B:162:0x0181 }] */
    /* JADX WARN: Code duplicated, block: B:133:0x0436 A[Catch: all -> 0x043d, TRY_LEAVE, TryCatch #9 {all -> 0x043d, blocks: (B:131:0x0428, B:133:0x0436), top: B:163:0x0428 }] */
    /* JADX WARN: Code duplicated, block: B:136:0x0464 A[Catch: all -> 0x0470, TRY_LEAVE, TryCatch #0 {all -> 0x0470, blocks: (B:134:0x043d, B:136:0x0464), top: B:147:0x043d }] */
    /* JADX WARN: Code duplicated, block: B:152:0x0275 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x0098  */
    /* JADX WARN: Code duplicated, block: B:75:0x0179  */
    /* JADX WARN: Code duplicated, block: B:80:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:83:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:86:0x0206 A[Catch: all -> 0x01fc, TryCatch #8 {all -> 0x01fc, blocks: (B:78:0x0181, B:84:0x0201, B:86:0x0206, B:89:0x020f, B:91:0x0213, B:93:0x0219, B:95:0x0221, B:126:0x03e8, B:127:0x0411, B:129:0x0415, B:130:0x041b, B:137:0x0470, B:94:0x021f), top: B:162:0x0181 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x020f A[Catch: all -> 0x01fc, TryCatch #8 {all -> 0x01fc, blocks: (B:78:0x0181, B:84:0x0201, B:86:0x0206, B:89:0x020f, B:91:0x0213, B:93:0x0219, B:95:0x0221, B:126:0x03e8, B:127:0x0411, B:129:0x0415, B:130:0x041b, B:137:0x0470, B:94:0x021f), top: B:162:0x0181 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x021f A[Catch: all -> 0x01fc, TryCatch #8 {all -> 0x01fc, blocks: (B:78:0x0181, B:84:0x0201, B:86:0x0206, B:89:0x020f, B:91:0x0213, B:93:0x0219, B:95:0x0221, B:126:0x03e8, B:127:0x0411, B:129:0x0415, B:130:0x041b, B:137:0x0470, B:94:0x021f), top: B:162:0x0181 }] */
    /* JADX INFO: renamed from: a */
    boolean m44450a(int i3, int i4) {
        boolean z2;
        boolean z3;
        JSONObject jSONObjectM44508a;
        boolean z4;
        JSONObject jSONObjectM44467a;
        JSONArray jSONArrayM44526a;
        String str;
        String str2;
        String str3;
        String str4;
        boolean z5;
        final long j3;
        JSONArray jSONArray;
        JSONArray jSONArrayM44503c;
        JSONObject jSONObject;
        JSONArray jSONArray2;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        C3926a c3926a;
        JSONObject jSONObject4;
        String str5;
        JSONObject jSONObjectM45090b;
        C3926a c3926aM45299a;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObject5;
        File file;
        JSONArray jSONArrayM45189a;
        String str6;
        String str7;
        int i5;
        JSONObject jSONObject6;
        JSONObject jSONObject7;
        boolean zM44475a = C3908f.m44475a();
        long jUptimeMillis = SystemClock.uptimeMillis();
        boolean zM44437a = m44437a(jUptimeMillis);
        String strM44465a = C3906d.m44465a(this.f51890d, 1);
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str8 = "normal";
        boolean z6 = TextUtils.isEmpty(strM44465a) && zM44437a;
        if (zM44437a || !TextUtils.isEmpty(strM44465a)) {
            synchronized (this.f51909x) {
                z2 = !z6;
            }
            if (this.f51895j != null) {
                z3 = z2;
                if (System.currentTimeMillis() - this.f51892g <= 20000) {
                    str8 = z6 ? "trace_only" : "trace_last";
                }
                JSONObject jSONObject8 = this.f51895j;
                String str9 = this.f51897l;
                String str10 = this.f51898m;
                String str11 = this.f51899n;
                JSONArray jSONArray3 = this.f51901p;
                JSONArray jSONArray4 = this.f51906u;
                JSONArray jSONArray5 = this.f51905t;
                JSONObject jSONObject9 = this.f51907v;
                jSONObjectM44508a = this.f51896k;
                boolean z7 = this.f51908w;
                long j4 = this.f51904s;
                z4 = z7;
                if (!z6) {
                    this.f51895j = null;
                    this.f51901p = null;
                    this.f51905t = null;
                    this.f51896k = null;
                    this.f51906u = null;
                    this.f51897l = "unknown";
                    this.f51898m = "unknown";
                    this.f51899n = "unknown";
                    this.f51903r = 0;
                }
                jSONObjectM44467a = jSONObject8;
                jSONArrayM44526a = jSONArray5;
                str = str11;
                str2 = str10;
                str3 = str9;
                str4 = str8;
                z5 = z3;
                j3 = j4;
                jSONArray = jSONArray3;
                jSONArrayM44503c = jSONArray4;
                jSONObject = jSONObject9;
            } else {
                z3 = z2;
            }
            if (this.f51910y) {
                this.f51910y = false;
                str8 = "trace_after";
            }
            m44441b(jUptimeMillis);
            JSONObject jSONObject10 = this.f51895j;
            String str12 = this.f51897l;
            String str13 = this.f51898m;
            String str14 = this.f51899n;
            JSONArray jSONArray6 = this.f51901p;
            JSONArray jSONArray7 = this.f51906u;
            JSONArray jSONArray8 = this.f51905t;
            JSONObject jSONObject11 = this.f51907v;
            jSONObjectM44508a = this.f51896k;
            boolean z8 = this.f51908w;
            long j5 = this.f51904s;
            z4 = z8;
            if (!z6) {
                this.f51895j = null;
                this.f51901p = null;
                this.f51905t = null;
                this.f51896k = null;
                this.f51906u = null;
                this.f51897l = "unknown";
                this.f51898m = "unknown";
                this.f51899n = "unknown";
                this.f51903r = 0;
            }
            jSONObjectM44467a = jSONObject10;
            jSONArrayM44526a = jSONArray8;
            str = str14;
            str2 = str13;
            str3 = str12;
            str4 = str8;
            z5 = z3;
            j3 = j5;
            jSONArray = jSONArray6;
            jSONArrayM44503c = jSONArray7;
            jSONObject = jSONObject11;
        } else {
            str = "unknown";
            jSONObjectM44467a = null;
            jSONArray = null;
            z5 = false;
            jSONArrayM44526a = null;
            jSONObjectM44508a = null;
            jSONObject = null;
            z4 = false;
            str2 = "unknown";
            str3 = "unknown";
            str4 = "normal";
            j3 = jCurrentTimeMillis;
            jSONArrayM44503c = null;
        }
        if (!z6 && TextUtils.isEmpty(strM44465a)) {
            if (this.f51895j == null || System.currentTimeMillis() - this.f51892g <= 20000) {
                if (this.f51895j == null || System.currentTimeMillis() - this.f51892g <= 2000 || !NativeImpl.m45134g()) {
                    return false;
                }
                C3973h.m44949a(m44447h());
                return false;
            }
            this.f51895j = null;
            this.f51901p = null;
            this.f51905t = null;
            this.f51896k = null;
            this.f51906u = null;
            this.f51897l = "unknown";
            this.f51898m = "unknown";
            this.f51899n = "unknown";
            this.f51903r = 0;
            File file2 = this.f51893h;
            if (file2 != null) {
                C3973h.m44949a(file2);
            }
            this.f51893h = null;
            return false;
        }
        if (jSONObjectM44467a == null) {
            if (jSONArrayM44526a == null) {
                try {
                    jSONArrayM44503c = C3909g.m44478b().m44503c();
                    jSONObject7 = jSONObjectM44467a;
                    try {
                        jSONArrayM44526a = C3913k.m44526a(100, jUptimeMillis);
                        jSONObjectM44508a = C3909g.m44478b().m44500a(jUptimeMillis).m44508a();
                        JSONObject jSONObject12 = new JSONObject();
                        try {
                            C3966a.m44895a(this.f51890d, jSONObject12);
                            jSONObject = jSONObject12;
                        } catch (Throwable unused) {
                            jSONObject = jSONObject12;
                            jSONObjectM44467a = jSONObject7;
                            jSONArray2 = jSONArrayM44526a;
                            jSONObject2 = jSONObjectM44508a;
                        }
                    } catch (Throwable unused2) {
                        jSONObjectM44467a = jSONObject7;
                        jSONArray2 = jSONArrayM44526a;
                        jSONObject2 = jSONObjectM44508a;
                        jSONObject3 = jSONObject;
                        if (jSONObjectM44467a != null) {
                            try {
                                jSONObjectM44467a.put("pid", Process.myPid());
                                jSONObjectM44467a.put("package", this.f51890d.getPackageName());
                                jSONObjectM44467a.put("is_remote_process", 0);
                                jSONObjectM44467a.put("is_new_stack", 10);
                                c3926a = new C3926a(new JSONObject());
                                String str15 = str;
                                c3926a.m44599a("data", (Object) jSONObjectM44467a.toString());
                                jSONObject4 = jSONObjectM44467a;
                                c3926a.m44599a("is_anr", (Object) 1);
                                c3926a.m44599a("anrType", (Object) str4);
                                c3926a.m44599a("history_message", (Object) jSONArrayM44503c);
                                c3926a.m44599a("current_message", jSONObject2);
                                c3926a.m44599a("pending_messages", (Object) jSONArray2);
                                c3926a.m44599a("anr_time", Long.valueOf(System.currentTimeMillis()));
                                c3926a.m44599a("crash_time", Long.valueOf(j3));
                                C3917b.m44534b();
                                c3926a.m44607c(jSONObject3);
                                if (z6) {
                                    str5 = "Resons for no ANR_INFO:\n1. User click close button too quickly as soon as the ANR dialog appear.\n2. User close the app since can not stand the carton.\n3. Some OS force stop the process group without any hint dialog.\n\nThe ANR will be upload by the follow ways only:\n1. Receive the ANR signal(SIGQUIT).\n2. The app is forground or was forground last 2s.\n3. Happens in main process.\n4. Process was killed exactly.";
                                } else {
                                    str5 = strM44465a;
                                }
                                c3926a.m44599a("anr_info", (Object) str5);
                                if (jSONArray != null) {
                                    c3926a.m44599a("dump_trace", (Object) jSONArray);
                                }
                                if (z6) {
                                    jSONObjectM45090b = this.f51902q;
                                } else {
                                    jSONObjectM45090b = this.f51902q;
                                }
                                c3926a.m44599a("all_thread_stacks", jSONObjectM45090b);
                                C4005f c4005fM45298a = C4005f.m45298a();
                                CrashType crashType = CrashType.ANR;
                                c3926aM45299a = c4005fM45298a.m45299a(crashType, c3926a);
                                c3926aM45299a.m44599a("is_background", Boolean.valueOf(z4));
                                c3926aM45299a.m44599a("logcat", (Object) C4021k.m45349b(C3944i.m44755f()));
                                c3926aM45299a.m44599a("has_dump", (Object) C13781a.f101796g);
                                c3926aM45299a.m44599a("crash_uuid", (Object) C3944i.m44737a(j3, crashType, false, false));
                                c3926aM45299a.m44599a("jiffy", Long.valueOf(C4027q.a.m45418a()));
                                jSONObjectOptJSONObject = c3926aM45299a.m44613h().optJSONObject("filters");
                                C3929d.m44632b(c3926aM45299a.m44613h());
                                if (jSONObjectOptJSONObject == null) {
                                    try {
                                        jSONObject5 = new JSONObject();
                                        try {
                                            c3926aM45299a.m44599a("filters", jSONObject5);
                                        } catch (Throwable unused3) {
                                            jSONObjectOptJSONObject = jSONObject5;
                                            jSONObject5 = jSONObjectOptJSONObject;
                                        }
                                    } catch (Throwable unused4) {
                                        jSONObject5 = jSONObjectOptJSONObject;
                                    }
                                } else {
                                    jSONObject5 = jSONObjectOptJSONObject;
                                }
                                jSONObject5.put("anrType", str4);
                                jSONObject5.put("max_utm_thread", str3);
                                jSONObject5.put("max_stm_thread", str2);
                                jSONObject5.put("max_utm_stm_thread", str15);
                                jSONObject5.put("max_utm_thread_version", this.f51900o);
                                jSONObject5.put("crash_length", m44444c(j3));
                                jSONObject5.put("disable_looper_monitor", String.valueOf(C3999a.m45216d()));
                                jSONObject5.put("npth_force_apm_crash", String.valueOf(C3917b.m44534b()));
                                jSONObject5.put("sdk_version", "1.3.8.nourl-alpha.22");
                                jSONObject5.put("has_logcat", String.valueOf(c3926aM45299a.m44600a()));
                                jSONObject5.put("memory_leak", String.valueOf(c3926aM45299a.m44611f()));
                                jSONObject5.put("fd_leak", String.valueOf(c3926aM45299a.m44608d()));
                                jSONObject5.put("threads_leak", String.valueOf(c3926aM45299a.m44610e()));
                                jSONObject5.put("is_64_devices", String.valueOf(Header.m44558a()));
                                jSONObject5.put("is_64_runtime", String.valueOf(NativeImpl.m45130e()));
                                jSONObject5.put("is_x86_devices", String.valueOf(Header.m44561b()));
                                jSONObject5.put("has_meminfo_file", String.valueOf(c3926aM45299a.m44612g()));
                                if (C3993c.m45161m()) {
                                    str6 = C13781a.f101796g;
                                } else {
                                    str6 = "false";
                                }
                                jSONObject5.put("is_root", str6);
                                jSONObject5.put("anr_normal_trace", String.valueOf(!this.f51910y));
                                jSONObject5.put("anr_no_run", String.valueOf(zM44475a));
                                if (Npth.hasCrash()) {
                                    str7 = C13781a.f101796g;
                                } else {
                                    str7 = "false";
                                }
                                jSONObject5.put("crash_after_crash", str7);
                                jSONObject5.put("from_file", String.valueOf(C3906d.m44469a()));
                                jSONObject5.put("has_dump", C13781a.f101796g);
                                jSONObject5.put("from_kill", String.valueOf(z6));
                                jSONObject5.put("last_resume_activity", C4001b.m45249d().m45278h());
                                i5 = this.f51903r;
                                if (i5 > 0) {
                                    jSONObject5.put("may_have_stack_overflow", String.valueOf(i5));
                                }
                                if (!z6) {
                                    try {
                                        m44434a(strM44465a, jSONObject5);
                                    } catch (Throwable th) {
                                        C3915c.m44529a().m44537a("NPTH_CATCH", th);
                                    }
                                } else if (!m44448i()) {
                                    jSONObject5.put(C14107tj.SESSION_HISTORY_KEY_AD_ID, String.valueOf(c3926aM45299a.m44614i().m44578f().opt(C14107tj.SESSION_HISTORY_KEY_AD_ID)));
                                    c3926aM45299a.m44614i().m44578f().put(C14107tj.SESSION_HISTORY_KEY_AD_ID, IronSourceError.ERROR_OLD_INIT_API_APP_KEY_IS_NULL);
                                }
                                if (z6) {
                                    String strM44848c = C3957e.m44848c();
                                    File file3 = new File(C3979n.m45001a(this.f51890d), C3944i.m44737a(j3, CrashType.ANR, false, false));
                                    this.f51893h = file3;
                                    C3973h.m44937a(file3, file3.getName(), strM44848c, c3926aM45299a.m44613h(), C3957e.m44845b());
                                } else {
                                    file = this.f51893h;
                                    if (file != null) {
                                        C3973h.m44949a(file);
                                        this.f51893h = null;
                                    }
                                    C3899a.m44421a().m44422a(CrashType.ANR, j3, C3944i.m44753e());
                                    try {
                                        if (C3971f.m44930f().length() > 1024) {
                                            c3926aM45299a.m44594a("has_system_traces", C13781a.f101796g);
                                        }
                                    } catch (Throwable unused5) {
                                    }
                                    try {
                                        jSONArrayM45189a = C3994d.m45189a(C3979n.m45019e(C3944i.m44755f()), C3979n.m45022f(C3944i.m44755f()));
                                        jSONObject5.put("leak_threads_count", String.valueOf(jSONArrayM45189a.length()));
                                        if (jSONArrayM45189a.length() > 0) {
                                            C3973h.m44943a(C3979n.m45025g(C3944i.m44755f()), jSONArrayM45189a, false);
                                        }
                                    } catch (Throwable unused6) {
                                    }
                                    String strOptString = jSONObject4.optString("mainStackFromTrace");
                                    JSONArray jSONArrayM44619a = C3927b.m44619a(strOptString);
                                    C3927b.m44623a(c3926aM45299a.m44613h(), jSONArrayM44619a, new C3927b.a() { // from class: com.apm.insight.b.b.2
                                        @Override // com.apm.insight.entity.C3927b.a
                                        /* JADX INFO: renamed from: a */
                                        public void mo44456a(JSONObject jSONObject13) {
                                            C3956d.m44824a().m44826a(jSONObject13, j3, C3904b.this.f51894i);
                                        }
                                    });
                                    m44442b(strOptString, jSONArrayM44619a);
                                }
                            } catch (Throwable th2) {
                                C3915c.m44529a().m44537a("NPTH_CATCH", th2);
                            }
                        }
                        return z5;
                    }
                } catch (Throwable unused7) {
                    jSONObject7 = jSONObjectM44467a;
                    jSONObjectM44467a = jSONObject7;
                    jSONArray2 = jSONArrayM44526a;
                    jSONObject2 = jSONObjectM44508a;
                    jSONObject3 = jSONObject;
                    if (jSONObjectM44467a != null) {
                        jSONObjectM44467a.put("pid", Process.myPid());
                        jSONObjectM44467a.put("package", this.f51890d.getPackageName());
                        jSONObjectM44467a.put("is_remote_process", 0);
                        jSONObjectM44467a.put("is_new_stack", 10);
                        c3926a = new C3926a(new JSONObject());
                        String str16 = str;
                        c3926a.m44599a("data", (Object) jSONObjectM44467a.toString());
                        jSONObject4 = jSONObjectM44467a;
                        c3926a.m44599a("is_anr", (Object) 1);
                        c3926a.m44599a("anrType", (Object) str4);
                        c3926a.m44599a("history_message", (Object) jSONArrayM44503c);
                        c3926a.m44599a("current_message", jSONObject2);
                        c3926a.m44599a("pending_messages", (Object) jSONArray2);
                        c3926a.m44599a("anr_time", Long.valueOf(System.currentTimeMillis()));
                        c3926a.m44599a("crash_time", Long.valueOf(j3));
                        C3917b.m44534b();
                        c3926a.m44607c(jSONObject3);
                        if (z6) {
                            str5 = "Resons for no ANR_INFO:\n1. User click close button too quickly as soon as the ANR dialog appear.\n2. User close the app since can not stand the carton.\n3. Some OS force stop the process group without any hint dialog.\n\nThe ANR will be upload by the follow ways only:\n1. Receive the ANR signal(SIGQUIT).\n2. The app is forground or was forground last 2s.\n3. Happens in main process.\n4. Process was killed exactly.";
                        } else {
                            str5 = strM44465a;
                        }
                        c3926a.m44599a("anr_info", (Object) str5);
                        if (jSONArray != null) {
                            c3926a.m44599a("dump_trace", (Object) jSONArray);
                        }
                        if (z6) {
                            jSONObjectM45090b = this.f51902q;
                        } else {
                            jSONObjectM45090b = this.f51902q;
                        }
                        c3926a.m44599a("all_thread_stacks", jSONObjectM45090b);
                        C4005f c4005fM45298a2 = C4005f.m45298a();
                        CrashType crashType2 = CrashType.ANR;
                        c3926aM45299a = c4005fM45298a2.m45299a(crashType2, c3926a);
                        c3926aM45299a.m44599a("is_background", Boolean.valueOf(z4));
                        c3926aM45299a.m44599a("logcat", (Object) C4021k.m45349b(C3944i.m44755f()));
                        c3926aM45299a.m44599a("has_dump", (Object) C13781a.f101796g);
                        c3926aM45299a.m44599a("crash_uuid", (Object) C3944i.m44737a(j3, crashType2, false, false));
                        c3926aM45299a.m44599a("jiffy", Long.valueOf(C4027q.a.m45418a()));
                        jSONObjectOptJSONObject = c3926aM45299a.m44613h().optJSONObject("filters");
                        C3929d.m44632b(c3926aM45299a.m44613h());
                        if (jSONObjectOptJSONObject == null) {
                            jSONObject5 = new JSONObject();
                            c3926aM45299a.m44599a("filters", jSONObject5);
                        } else {
                            jSONObject5 = jSONObjectOptJSONObject;
                        }
                        jSONObject5.put("anrType", str4);
                        jSONObject5.put("max_utm_thread", str3);
                        jSONObject5.put("max_stm_thread", str2);
                        jSONObject5.put("max_utm_stm_thread", str16);
                        jSONObject5.put("max_utm_thread_version", this.f51900o);
                        jSONObject5.put("crash_length", m44444c(j3));
                        jSONObject5.put("disable_looper_monitor", String.valueOf(C3999a.m45216d()));
                        jSONObject5.put("npth_force_apm_crash", String.valueOf(C3917b.m44534b()));
                        jSONObject5.put("sdk_version", "1.3.8.nourl-alpha.22");
                        jSONObject5.put("has_logcat", String.valueOf(c3926aM45299a.m44600a()));
                        jSONObject5.put("memory_leak", String.valueOf(c3926aM45299a.m44611f()));
                        jSONObject5.put("fd_leak", String.valueOf(c3926aM45299a.m44608d()));
                        jSONObject5.put("threads_leak", String.valueOf(c3926aM45299a.m44610e()));
                        jSONObject5.put("is_64_devices", String.valueOf(Header.m44558a()));
                        jSONObject5.put("is_64_runtime", String.valueOf(NativeImpl.m45130e()));
                        jSONObject5.put("is_x86_devices", String.valueOf(Header.m44561b()));
                        jSONObject5.put("has_meminfo_file", String.valueOf(c3926aM45299a.m44612g()));
                        if (C3993c.m45161m()) {
                            str6 = C13781a.f101796g;
                        } else {
                            str6 = "false";
                        }
                        jSONObject5.put("is_root", str6);
                        jSONObject5.put("anr_normal_trace", String.valueOf(!this.f51910y));
                        jSONObject5.put("anr_no_run", String.valueOf(zM44475a));
                        if (Npth.hasCrash()) {
                            str7 = C13781a.f101796g;
                        } else {
                            str7 = "false";
                        }
                        jSONObject5.put("crash_after_crash", str7);
                        jSONObject5.put("from_file", String.valueOf(C3906d.m44469a()));
                        jSONObject5.put("has_dump", C13781a.f101796g);
                        jSONObject5.put("from_kill", String.valueOf(z6));
                        jSONObject5.put("last_resume_activity", C4001b.m45249d().m45278h());
                        i5 = this.f51903r;
                        if (i5 > 0) {
                            jSONObject5.put("may_have_stack_overflow", String.valueOf(i5));
                        }
                        if (!z6) {
                            m44434a(strM44465a, jSONObject5);
                        } else if (!m44448i()) {
                            jSONObject5.put(C14107tj.SESSION_HISTORY_KEY_AD_ID, String.valueOf(c3926aM45299a.m44614i().m44578f().opt(C14107tj.SESSION_HISTORY_KEY_AD_ID)));
                            c3926aM45299a.m44614i().m44578f().put(C14107tj.SESSION_HISTORY_KEY_AD_ID, IronSourceError.ERROR_OLD_INIT_API_APP_KEY_IS_NULL);
                        }
                        if (z6) {
                            String strM44848c2 = C3957e.m44848c();
                            File file4 = new File(C3979n.m45001a(this.f51890d), C3944i.m44737a(j3, CrashType.ANR, false, false));
                            this.f51893h = file4;
                            C3973h.m44937a(file4, file4.getName(), strM44848c2, c3926aM45299a.m44613h(), C3957e.m44845b());
                        } else {
                            file = this.f51893h;
                            if (file != null) {
                                C3973h.m44949a(file);
                                this.f51893h = null;
                            }
                            C3899a.m44421a().m44422a(CrashType.ANR, j3, C3944i.m44753e());
                            if (C3971f.m44930f().length() > 1024) {
                                c3926aM45299a.m44594a("has_system_traces", C13781a.f101796g);
                            }
                            jSONArrayM45189a = C3994d.m45189a(C3979n.m45019e(C3944i.m44755f()), C3979n.m45022f(C3944i.m44755f()));
                            jSONObject5.put("leak_threads_count", String.valueOf(jSONArrayM45189a.length()));
                            if (jSONArrayM45189a.length() > 0) {
                                C3973h.m44943a(C3979n.m45025g(C3944i.m44755f()), jSONArrayM45189a, false);
                            }
                            String strOptString2 = jSONObject4.optString("mainStackFromTrace");
                            JSONArray jSONArrayM44619a2 = C3927b.m44619a(strOptString2);
                            C3927b.m44623a(c3926aM45299a.m44613h(), jSONArrayM44619a2, new C3927b.a() { // from class: com.apm.insight.b.b.2
                                @Override // com.apm.insight.entity.C3927b.a
                                /* JADX INFO: renamed from: a */
                                public void mo44456a(JSONObject jSONObject13) {
                                    C3956d.m44824a().m44826a(jSONObject13, j3, C3904b.this.f51894i);
                                }
                            });
                            m44442b(strOptString2, jSONArrayM44619a2);
                        }
                    }
                    return z5;
                }
            } else {
                jSONObject7 = jSONObjectM44467a;
            }
            jSONObjectM44467a = C3906d.m44467a(f51881a);
            jSONArray2 = jSONArrayM44526a;
            jSONObject2 = jSONObjectM44508a;
            jSONObject3 = jSONObject;
            if (jSONObjectM44467a != null && jSONObjectM44467a.length() > 0) {
                jSONObjectM44467a.put("pid", Process.myPid());
                jSONObjectM44467a.put("package", this.f51890d.getPackageName());
                jSONObjectM44467a.put("is_remote_process", 0);
                jSONObjectM44467a.put("is_new_stack", 10);
                c3926a = new C3926a(new JSONObject());
                String str17 = str;
                c3926a.m44599a("data", (Object) jSONObjectM44467a.toString());
                jSONObject4 = jSONObjectM44467a;
                c3926a.m44599a("is_anr", (Object) 1);
                c3926a.m44599a("anrType", (Object) str4);
                c3926a.m44599a("history_message", (Object) jSONArrayM44503c);
                c3926a.m44599a("current_message", jSONObject2);
                c3926a.m44599a("pending_messages", (Object) jSONArray2);
                c3926a.m44599a("anr_time", Long.valueOf(System.currentTimeMillis()));
                c3926a.m44599a("crash_time", Long.valueOf(j3));
                C3917b.m44534b();
                c3926a.m44607c(jSONObject3);
                if (z6) {
                    str5 = "Resons for no ANR_INFO:\n1. User click close button too quickly as soon as the ANR dialog appear.\n2. User close the app since can not stand the carton.\n3. Some OS force stop the process group without any hint dialog.\n\nThe ANR will be upload by the follow ways only:\n1. Receive the ANR signal(SIGQUIT).\n2. The app is forground or was forground last 2s.\n3. Happens in main process.\n4. Process was killed exactly.";
                } else {
                    str5 = strM44465a;
                }
                c3926a.m44599a("anr_info", (Object) str5);
                if (jSONArray != null) {
                    c3926a.m44599a("dump_trace", (Object) jSONArray);
                }
                if (z6 || !((jSONObject6 = this.f51902q) == null || jSONObject6.length() == 0)) {
                    jSONObjectM45090b = this.f51902q;
                } else {
                    jSONObjectM45090b = C3986u.m45090b((String) null);
                }
                c3926a.m44599a("all_thread_stacks", jSONObjectM45090b);
                C4005f c4005fM45298a3 = C4005f.m45298a();
                CrashType crashType3 = CrashType.ANR;
                c3926aM45299a = c4005fM45298a3.m45299a(crashType3, c3926a);
                c3926aM45299a.m44599a("is_background", Boolean.valueOf(z4));
                c3926aM45299a.m44599a("logcat", (Object) C4021k.m45349b(C3944i.m44755f()));
                c3926aM45299a.m44599a("has_dump", (Object) C13781a.f101796g);
                c3926aM45299a.m44599a("crash_uuid", (Object) C3944i.m44737a(j3, crashType3, false, false));
                c3926aM45299a.m44599a("jiffy", Long.valueOf(C4027q.a.m45418a()));
                jSONObjectOptJSONObject = c3926aM45299a.m44613h().optJSONObject("filters");
                C3929d.m44632b(c3926aM45299a.m44613h());
                if (jSONObjectOptJSONObject == null) {
                    jSONObject5 = new JSONObject();
                    c3926aM45299a.m44599a("filters", jSONObject5);
                } else {
                    jSONObject5 = jSONObjectOptJSONObject;
                }
                jSONObject5.put("anrType", str4);
                jSONObject5.put("max_utm_thread", str3);
                jSONObject5.put("max_stm_thread", str2);
                jSONObject5.put("max_utm_stm_thread", str17);
                jSONObject5.put("max_utm_thread_version", this.f51900o);
                jSONObject5.put("crash_length", m44444c(j3));
                jSONObject5.put("disable_looper_monitor", String.valueOf(C3999a.m45216d()));
                jSONObject5.put("npth_force_apm_crash", String.valueOf(C3917b.m44534b()));
                jSONObject5.put("sdk_version", "1.3.8.nourl-alpha.22");
                jSONObject5.put("has_logcat", String.valueOf(c3926aM45299a.m44600a()));
                jSONObject5.put("memory_leak", String.valueOf(c3926aM45299a.m44611f()));
                jSONObject5.put("fd_leak", String.valueOf(c3926aM45299a.m44608d()));
                jSONObject5.put("threads_leak", String.valueOf(c3926aM45299a.m44610e()));
                jSONObject5.put("is_64_devices", String.valueOf(Header.m44558a()));
                jSONObject5.put("is_64_runtime", String.valueOf(NativeImpl.m45130e()));
                jSONObject5.put("is_x86_devices", String.valueOf(Header.m44561b()));
                jSONObject5.put("has_meminfo_file", String.valueOf(c3926aM45299a.m44612g()));
                if (C3993c.m45161m()) {
                    str6 = C13781a.f101796g;
                } else {
                    str6 = "false";
                }
                jSONObject5.put("is_root", str6);
                jSONObject5.put("anr_normal_trace", String.valueOf(!this.f51910y));
                jSONObject5.put("anr_no_run", String.valueOf(zM44475a));
                if (Npth.hasCrash()) {
                    str7 = C13781a.f101796g;
                } else {
                    str7 = "false";
                }
                jSONObject5.put("crash_after_crash", str7);
                jSONObject5.put("from_file", String.valueOf(C3906d.m44469a()));
                jSONObject5.put("has_dump", C13781a.f101796g);
                jSONObject5.put("from_kill", String.valueOf(z6));
                jSONObject5.put("last_resume_activity", C4001b.m45249d().m45278h());
                i5 = this.f51903r;
                if (i5 > 0) {
                    jSONObject5.put("may_have_stack_overflow", String.valueOf(i5));
                }
                if (!z6) {
                    m44434a(strM44465a, jSONObject5);
                } else if (!m44448i()) {
                    jSONObject5.put(C14107tj.SESSION_HISTORY_KEY_AD_ID, String.valueOf(c3926aM45299a.m44614i().m44578f().opt(C14107tj.SESSION_HISTORY_KEY_AD_ID)));
                    c3926aM45299a.m44614i().m44578f().put(C14107tj.SESSION_HISTORY_KEY_AD_ID, IronSourceError.ERROR_OLD_INIT_API_APP_KEY_IS_NULL);
                }
                if (z6) {
                    String strM44848c3 = C3957e.m44848c();
                    File file5 = new File(C3979n.m45001a(this.f51890d), C3944i.m44737a(j3, CrashType.ANR, false, false));
                    this.f51893h = file5;
                    C3973h.m44937a(file5, file5.getName(), strM44848c3, c3926aM45299a.m44613h(), C3957e.m44845b());
                } else {
                    file = this.f51893h;
                    if (file != null) {
                        C3973h.m44949a(file);
                        this.f51893h = null;
                    }
                    C3899a.m44421a().m44422a(CrashType.ANR, j3, C3944i.m44753e());
                    if (C3971f.m44930f().length() > 1024) {
                        c3926aM45299a.m44594a("has_system_traces", C13781a.f101796g);
                    }
                    jSONArrayM45189a = C3994d.m45189a(C3979n.m45019e(C3944i.m44755f()), C3979n.m45022f(C3944i.m44755f()));
                    jSONObject5.put("leak_threads_count", String.valueOf(jSONArrayM45189a.length()));
                    if (jSONArrayM45189a.length() > 0) {
                        C3973h.m44943a(C3979n.m45025g(C3944i.m44755f()), jSONArrayM45189a, false);
                    }
                    String strOptString3 = jSONObject4.optString("mainStackFromTrace");
                    JSONArray jSONArrayM44619a3 = C3927b.m44619a(strOptString3);
                    C3927b.m44623a(c3926aM45299a.m44613h(), jSONArrayM44619a3, new C3927b.a() { // from class: com.apm.insight.b.b.2
                        @Override // com.apm.insight.entity.C3927b.a
                        /* JADX INFO: renamed from: a */
                        public void mo44456a(JSONObject jSONObject13) {
                            C3956d.m44824a().m44826a(jSONObject13, j3, C3904b.this.f51894i);
                        }
                    });
                    m44442b(strOptString3, jSONArrayM44619a3);
                }
            }
            return z5;
        }
        jSONArray2 = jSONArrayM44526a;
        jSONObject2 = jSONObjectM44508a;
        jSONObject3 = jSONObject;
        if (jSONObjectM44467a != null) {
            jSONObjectM44467a.put("pid", Process.myPid());
            jSONObjectM44467a.put("package", this.f51890d.getPackageName());
            jSONObjectM44467a.put("is_remote_process", 0);
            jSONObjectM44467a.put("is_new_stack", 10);
            c3926a = new C3926a(new JSONObject());
            String str18 = str;
            c3926a.m44599a("data", (Object) jSONObjectM44467a.toString());
            jSONObject4 = jSONObjectM44467a;
            c3926a.m44599a("is_anr", (Object) 1);
            c3926a.m44599a("anrType", (Object) str4);
            c3926a.m44599a("history_message", (Object) jSONArrayM44503c);
            c3926a.m44599a("current_message", jSONObject2);
            c3926a.m44599a("pending_messages", (Object) jSONArray2);
            c3926a.m44599a("anr_time", Long.valueOf(System.currentTimeMillis()));
            c3926a.m44599a("crash_time", Long.valueOf(j3));
            C3917b.m44534b();
            c3926a.m44607c(jSONObject3);
            if (z6) {
                str5 = "Resons for no ANR_INFO:\n1. User click close button too quickly as soon as the ANR dialog appear.\n2. User close the app since can not stand the carton.\n3. Some OS force stop the process group without any hint dialog.\n\nThe ANR will be upload by the follow ways only:\n1. Receive the ANR signal(SIGQUIT).\n2. The app is forground or was forground last 2s.\n3. Happens in main process.\n4. Process was killed exactly.";
            } else {
                str5 = strM44465a;
            }
            c3926a.m44599a("anr_info", (Object) str5);
            if (jSONArray != null) {
                c3926a.m44599a("dump_trace", (Object) jSONArray);
            }
            if (z6) {
                jSONObjectM45090b = this.f51902q;
            } else {
                jSONObjectM45090b = this.f51902q;
            }
            c3926a.m44599a("all_thread_stacks", jSONObjectM45090b);
            C4005f c4005fM45298a4 = C4005f.m45298a();
            CrashType crashType4 = CrashType.ANR;
            c3926aM45299a = c4005fM45298a4.m45299a(crashType4, c3926a);
            c3926aM45299a.m44599a("is_background", Boolean.valueOf(z4));
            c3926aM45299a.m44599a("logcat", (Object) C4021k.m45349b(C3944i.m44755f()));
            c3926aM45299a.m44599a("has_dump", (Object) C13781a.f101796g);
            c3926aM45299a.m44599a("crash_uuid", (Object) C3944i.m44737a(j3, crashType4, false, false));
            c3926aM45299a.m44599a("jiffy", Long.valueOf(C4027q.a.m45418a()));
            jSONObjectOptJSONObject = c3926aM45299a.m44613h().optJSONObject("filters");
            C3929d.m44632b(c3926aM45299a.m44613h());
            if (jSONObjectOptJSONObject == null) {
                jSONObject5 = new JSONObject();
                c3926aM45299a.m44599a("filters", jSONObject5);
            } else {
                jSONObject5 = jSONObjectOptJSONObject;
            }
            jSONObject5.put("anrType", str4);
            jSONObject5.put("max_utm_thread", str3);
            jSONObject5.put("max_stm_thread", str2);
            jSONObject5.put("max_utm_stm_thread", str18);
            jSONObject5.put("max_utm_thread_version", this.f51900o);
            jSONObject5.put("crash_length", m44444c(j3));
            jSONObject5.put("disable_looper_monitor", String.valueOf(C3999a.m45216d()));
            jSONObject5.put("npth_force_apm_crash", String.valueOf(C3917b.m44534b()));
            jSONObject5.put("sdk_version", "1.3.8.nourl-alpha.22");
            jSONObject5.put("has_logcat", String.valueOf(c3926aM45299a.m44600a()));
            jSONObject5.put("memory_leak", String.valueOf(c3926aM45299a.m44611f()));
            jSONObject5.put("fd_leak", String.valueOf(c3926aM45299a.m44608d()));
            jSONObject5.put("threads_leak", String.valueOf(c3926aM45299a.m44610e()));
            jSONObject5.put("is_64_devices", String.valueOf(Header.m44558a()));
            jSONObject5.put("is_64_runtime", String.valueOf(NativeImpl.m45130e()));
            jSONObject5.put("is_x86_devices", String.valueOf(Header.m44561b()));
            jSONObject5.put("has_meminfo_file", String.valueOf(c3926aM45299a.m44612g()));
            if (C3993c.m45161m()) {
                str6 = C13781a.f101796g;
            } else {
                str6 = "false";
            }
            jSONObject5.put("is_root", str6);
            jSONObject5.put("anr_normal_trace", String.valueOf(!this.f51910y));
            jSONObject5.put("anr_no_run", String.valueOf(zM44475a));
            if (Npth.hasCrash()) {
                str7 = C13781a.f101796g;
            } else {
                str7 = "false";
            }
            jSONObject5.put("crash_after_crash", str7);
            jSONObject5.put("from_file", String.valueOf(C3906d.m44469a()));
            jSONObject5.put("has_dump", C13781a.f101796g);
            jSONObject5.put("from_kill", String.valueOf(z6));
            jSONObject5.put("last_resume_activity", C4001b.m45249d().m45278h());
            i5 = this.f51903r;
            if (i5 > 0) {
                jSONObject5.put("may_have_stack_overflow", String.valueOf(i5));
            }
            if (!z6) {
                m44434a(strM44465a, jSONObject5);
            } else if (!m44448i()) {
                jSONObject5.put(C14107tj.SESSION_HISTORY_KEY_AD_ID, String.valueOf(c3926aM45299a.m44614i().m44578f().opt(C14107tj.SESSION_HISTORY_KEY_AD_ID)));
                c3926aM45299a.m44614i().m44578f().put(C14107tj.SESSION_HISTORY_KEY_AD_ID, IronSourceError.ERROR_OLD_INIT_API_APP_KEY_IS_NULL);
            }
            if (z6) {
                String strM44848c4 = C3957e.m44848c();
                File file6 = new File(C3979n.m45001a(this.f51890d), C3944i.m44737a(j3, CrashType.ANR, false, false));
                this.f51893h = file6;
                C3973h.m44937a(file6, file6.getName(), strM44848c4, c3926aM45299a.m44613h(), C3957e.m44845b());
            } else {
                file = this.f51893h;
                if (file != null) {
                    C3973h.m44949a(file);
                    this.f51893h = null;
                }
                C3899a.m44421a().m44422a(CrashType.ANR, j3, C3944i.m44753e());
                if (C3971f.m44930f().length() > 1024) {
                    c3926aM45299a.m44594a("has_system_traces", C13781a.f101796g);
                }
                jSONArrayM45189a = C3994d.m45189a(C3979n.m45019e(C3944i.m44755f()), C3979n.m45022f(C3944i.m44755f()));
                jSONObject5.put("leak_threads_count", String.valueOf(jSONArrayM45189a.length()));
                if (jSONArrayM45189a.length() > 0) {
                    C3973h.m44943a(C3979n.m45025g(C3944i.m44755f()), jSONArrayM45189a, false);
                }
                String strOptString4 = jSONObject4.optString("mainStackFromTrace");
                JSONArray jSONArrayM44619a4 = C3927b.m44619a(strOptString4);
                C3927b.m44623a(c3926aM45299a.m44613h(), jSONArrayM44619a4, new C3927b.a() { // from class: com.apm.insight.b.b.2
                    @Override // com.apm.insight.entity.C3927b.a
                    /* JADX INFO: renamed from: a */
                    public void mo44456a(JSONObject jSONObject13) {
                        C3956d.m44824a().m44826a(jSONObject13, j3, C3904b.this.f51894i);
                    }
                });
                m44442b(strOptString4, jSONArrayM44619a4);
            }
        }
        return z5;
    }

    /* JADX INFO: renamed from: b */
    public void m44451b() {
        if (this.f51891e) {
            this.f51891e = false;
            C3905c c3905c = this.f51889c;
            if (c3905c != null) {
                c3905c.m44464b();
            }
            this.f51889c = null;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m44452c() {
        C3905c c3905c = this.f51889c;
        if (c3905c != null) {
            c3905c.m44463a();
        }
    }

    /* JADX INFO: renamed from: d */
    public void m44453d() {
        if (f51882f) {
            return;
        }
        synchronized (this.f51909x) {
            try {
                if (f51882f) {
                    return;
                }
                this.f51884B.run();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public void m44454e() {
        if (NativeImpl.m45134g()) {
            try {
                C3973h.m44941a(m44447h(), String.valueOf(this.f51885C + 1), false);
            } catch (Throwable th) {
                C3915c.m44529a().m44537a("NPTH_CATCH", th);
            }
        }
        this.f51911z = SystemClock.uptimeMillis();
        this.f51910y = true;
    }

    /* JADX INFO: renamed from: f */
    public void m44455f() {
        File fileM44447h = m44447h();
        try {
            int iIntValue = Integer.decode(C3973h.m44957c(fileM44447h.getAbsolutePath())).intValue();
            this.f51885C = iIntValue;
            if (iIntValue >= 2) {
                NativeImpl.m45116a(false);
            } else {
                NativeImpl.m45116a(true);
            }
        } catch (IOException unused) {
            NativeImpl.m45116a(true);
        } catch (Throwable unused2) {
            C3973h.m44949a(fileM44447h);
        }
    }
}
