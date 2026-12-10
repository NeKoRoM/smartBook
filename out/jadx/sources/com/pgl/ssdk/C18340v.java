package com.pgl.ssdk;

import android.content.Context;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Base64;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.pgl.ssdk.ces.C18316a;
import com.pgl.ssdk.ces.out.DungeonFlag;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.pgl.ssdk.v */
/* JADX INFO: loaded from: classes3.dex */
public class C18340v {

    /* JADX INFO: renamed from: a */
    private static Context f130553a;

    /* JADX INFO: renamed from: com.pgl.ssdk.v$a */
    static class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C18341w.m119341b(C18340v.m119335b());
            C18316a.meta(226, C18340v.m119335b(), null);
        }
    }

    @DungeonFlag
    /* JADX INFO: renamed from: a */
    public static String m119333a(Context context) {
        TelephonyManager telephonyManager;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status", 0);
            jSONObject.put("envcode", ((Long) C18316a.meta(154, context, null)).longValue());
            jSONObject.put("bootcount", C18337s.m119314a(context));
            Object objMeta = C18316a.meta(155, context, null);
            jSONObject.put("usb_debug", objMeta instanceof Boolean ? ((Boolean) objMeta).booleanValue() : false);
            JSONArray[] jSONArrayArrM119318b = C18337s.m119318b(context);
            if (jSONArrayArrM119318b != null) {
                jSONObject.put("sdata", jSONArrayArrM119318b[0]);
                jSONObject.put("sdmta", jSONArrayArrM119318b[1]);
                jSONObject.put("curtime", System.currentTimeMillis() / 1000);
            }
            jSONObject.put("camera_count", C18338t.m119321a());
            if (C18338t.f130541a == -1 && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
                C18338t.f130541a = telephonyManager.getSimState();
            }
            jSONObject.put("sim", C18338t.f130541a);
            jSONObject.put("virtual_display", C18341w.m119340a(context));
            jSONObject.put("acbs", C18335q.m119300a(context));
            Object objMeta2 = C18316a.meta(156, context, null);
            jSONObject.put("bl_unlock", objMeta2 instanceof Boolean ? ((Boolean) objMeta2).booleanValue() : false);
            C18339u.m119332g();
            C18339u.m119326a(jSONObject);
            String strM119310e = C18336r.m119310e();
            jSONObject.put("romtype", C18337s.m119319c());
            jSONObject.put("root", ((Integer) C18316a.meta(162, null, null)).intValue());
            if (!TextUtils.isEmpty(strM119310e)) {
                jSONObject.put("sign", strM119310e);
            }
            return (String) C18316a.meta(227, context, jSONObject.toString());
        } catch (Throwable th) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("status", 3);
                jSONObject2.put("exception", th.toString());
                jSONObject2.put("stacktrace", Arrays.toString(th.getStackTrace()));
                jSONObject2.put("cause", String.valueOf(th.getCause()));
                return Base64.encodeToString(jSONObject2.toString().getBytes(C16907C.UTF8_NAME), 0);
            } catch (Throwable unused) {
                return "eyJzdGF0dXMiOjN9";
            }
        }
    }

    @DungeonFlag
    /* JADX INFO: renamed from: a */
    public static void m119334a() {
        AbstractC18315c.m119253a(new a());
    }

    /* JADX INFO: renamed from: b */
    public static Context m119335b() {
        return f130553a;
    }

    /* JADX INFO: renamed from: b */
    public static void m119336b(Context context) {
        f130553a = context;
    }

    /* JADX INFO: renamed from: c */
    public static String m119337c() {
        String strM119333a = m119333a(f130553a);
        m119334a();
        return strM119333a;
    }
}
