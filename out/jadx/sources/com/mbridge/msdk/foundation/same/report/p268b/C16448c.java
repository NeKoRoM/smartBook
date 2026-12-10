package com.mbridge.msdk.foundation.same.report.p268b;

import android.text.TextUtils;
import com.kursx.smartbook.p211db.model.Word;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.same.p259f.C16416a;
import com.mbridge.msdk.foundation.same.report.C16450c;
import com.mbridge.msdk.foundation.same.report.C16463f;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16491ah;
import com.mbridge.msdk.tracker.C17130e;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.report.b.c */
/* JADX INFO: loaded from: classes10.dex */
public final class C16448c {

    /* JADX INFO: renamed from: a */
    private static long f123332a;

    /* JADX INFO: renamed from: b */
    private static long f123333b;

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.report.b.c$a */
    /* JADX INFO: loaded from: classes13.dex */
    private static final class a implements InterfaceC16446a {
        @Override // com.mbridge.msdk.foundation.same.report.p268b.InterfaceC16446a
        /* JADX INFO: renamed from: a */
        public final void mo112634a() {
        }

        @Override // com.mbridge.msdk.foundation.same.report.p268b.InterfaceC16446a
        /* JADX INFO: renamed from: a */
        public final void mo112635a(final String str, final StackTraceElement[] stackTraceElementArr) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112964a("AnrMonitorManager", "onAnrHappened: " + str);
            }
            if (!C16448c.m112650b(str)) {
                C16489af.m112964a("AnrMonitorManager", "onAnrHappened: can track false");
                return;
            }
            long unused = C16448c.f123333b = System.currentTimeMillis();
            C16416a.m112556e().execute(new Runnable() { // from class: com.mbridge.msdk.foundation.same.report.b.c.a.1
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        C16448c.m112646a(str, stackTraceElementArr);
                    } catch (Exception e3) {
                        C16489af.m112968b("AnrMonitorManager", "handler anr failed", e3);
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m112644a(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr != null && stackTraceElementArr.length != 0) {
            try {
                StringBuilder sb = new StringBuilder();
                for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                    if (stackTraceElement != null) {
                        sb.append(stackTraceElement.toString());
                        sb.append("\r\n");
                    }
                }
                return sb.toString();
            } catch (Exception unused) {
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: a */
    public static void m112645a() {
        if (!m112649b()) {
            C16489af.m112964a("AnrMonitorManager", "anr monitor is not available");
            return;
        }
        try {
            C16447b.m112637a().m112639a(m112651c(), new a()).start();
        } catch (Exception e3) {
            C16489af.m112968b("AnrMonitorManager", "start anr monitor failed", e3);
        }
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m112646a(String str, StackTraceElement[] stackTraceElementArr) throws JSONException {
        try {
            JSONObject jSONObjectM112666b = C16449d.m112653a(C16315c.m112030m().m111984c()).m112666b(new SimpleDateFormat(Word.DATE_YYYY_MM_DD_HH_MM_SS).format(new Date(System.currentTimeMillis())));
            jSONObjectM112666b.put("crashinfo", str);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("exception", jSONObjectM112666b.toString());
            jSONObject.put("crash_first_index_from_mtg", m112648b(stackTraceElementArr));
            C17130e c17130e = new C17130e("m_anr_report");
            c17130e.m114572a(jSONObject);
            c17130e.m114570a(C16450c.m112672c());
            c17130e.m114568a(0);
            c17130e.m114575b(1);
            C16463f.m112791a().m112795d().m114640a(c17130e);
        } catch (JSONException e3) {
            C16489af.m112968b("AnrMonitorManager", "reportANRByEventLibrary anr failed", e3);
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m112648b(StackTraceElement[] stackTraceElementArr) {
        return m112652c(stackTraceElementArr) ? "1" : "0";
    }

    /* JADX INFO: renamed from: b */
    private static boolean m112649b() {
        try {
            return C16491ah.m112977a().m112988a("anr_monitor_available", false);
        } catch (Exception e3) {
            C16489af.m112968b("AnrMonitorManager", "get anr monitor available failed", e3);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static boolean m112650b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            for (String str2 : C16449d.m112658a(C16449d.m112654a())) {
                if (!TextUtils.isEmpty(str2) && str.contains(str2)) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    private static int m112651c() {
        try {
            int iM112986a = C16491ah.m112977a().m112986a("anr_check_timeout", 5000);
            if (iM112986a <= 0) {
                return 5000;
            }
            return iM112986a;
        } catch (Exception e3) {
            C16489af.m112968b("AnrMonitorManager", "get anr check timeout failed", e3);
            return 5000;
        }
    }

    /* JADX INFO: renamed from: c */
    private static boolean m112652c(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr != null && stackTraceElementArr.length != 0) {
            try {
                ArrayList arrayList = new ArrayList();
                for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                    if (stackTraceElement != null && !TextUtils.isEmpty(stackTraceElement.toString())) {
                        String string = stackTraceElement.toString();
                        if (TextUtils.isEmpty(string) || (!string.contains(MBridgeConstans.APPLICATION_STACK_COM_ANDROID) && !string.contains("com.google") && !string.contains("java.lang") && !string.contains(MBridgeConstans.APPLICATION_STACK_ANDROID_OS) && !string.contains(MBridgeConstans.APPLICATION_STACK_ANDROID_APP))) {
                            arrayList.add(string);
                        }
                    }
                }
                if (arrayList.size() == 0) {
                    return false;
                }
                return m112650b((String) arrayList.get(0));
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    C16489af.m112968b("AnrMonitorManager", "isMBridgeFirst exception", e3);
                }
            }
        }
        return false;
    }
}
