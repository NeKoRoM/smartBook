package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.text.TextUtils;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.tracker.C17130e;
import com.mbridge.msdk.tracker.C17138m;
import java.net.URLEncoder;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.report.f */
/* JADX INFO: loaded from: classes10.dex */
public class C16463f {

    /* JADX INFO: renamed from: a */
    private static volatile C16463f f123429a;

    /* JADX INFO: renamed from: b */
    private volatile C17138m f123430b;

    /* JADX INFO: renamed from: a */
    public static C16463f m112791a() {
        if (f123429a == null) {
            synchronized (C16463f.class) {
                try {
                    if (f123429a == null) {
                        f123429a = new C16463f();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f123429a;
    }

    /* JADX INFO: renamed from: a */
    public final void m112792a(Context context, String str, String str2, String str3, String str4, int i3) {
        C17138m c17138mM112795d = m112791a().m112795d();
        if (c17138mM112795d == null) {
            return;
        }
        if (!c17138mM112795d.m114642a("2000105")) {
            C16489af.m112964a("MetricsReportUtil", "reportClickImpException can not track");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            if (TextUtils.isEmpty(str2)) {
                jSONObject.put("url", "");
            } else {
                jSONObject.put("url", URLEncoder.encode(str2, C13832nb.f102272N));
            }
            jSONObject.put("type", i3);
            if (!TextUtils.isEmpty(str3)) {
                jSONObject.put("rid", str3);
            }
            if (!TextUtils.isEmpty(str4)) {
                jSONObject.put("rid_n", str4);
            }
            try {
                long[] jArrM114648h = c17138mM112795d.m114648h();
                jSONObject.put("track_time", jArrM114648h[0]);
                jSONObject.put("track_count", jArrM114648h[1]);
                jSONObject.put("session_id", c17138mM112795d.m114643b());
            } catch (Exception unused) {
            }
            jSONObject.put("reason", URLEncoder.encode(str, C13832nb.f102272N));
            C17130e c17130e = new C17130e("2000105");
            c17130e.m114572a(jSONObject);
            c17130e.m114575b(0);
            c17130e.m114568a(0);
            c17130e.m114570a(C16450c.m112672c());
            c17138mM112795d.m114640a(c17130e);
        } catch (Exception e3) {
            C16489af.m112967b("MetricsReportUtil", e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m112793b() {
        if (this.f123430b != null) {
            this.f123430b.m114646f();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m112794c() {
        m112795d().m114646f();
    }

    /* JADX INFO: renamed from: d */
    public final C17138m m112795d() {
        if (this.f123430b == null) {
            this.f123430b = C16457d.m112733a().m112754c();
        }
        return this.f123430b;
    }
}
