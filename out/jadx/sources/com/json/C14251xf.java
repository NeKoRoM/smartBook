package com.json;

import android.util.Log;
import com.json.mediationsdk.logger.IronLog;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.ironsource.xf */
/* JADX INFO: loaded from: classes4.dex */
public class C14251xf {

    /* JADX INFO: renamed from: b */
    private static C14251xf f104599b;

    /* JADX INFO: renamed from: a */
    private C14173vb f104600a;

    private C14251xf() {
    }

    /* JADX INFO: renamed from: a */
    private static C14251xf m98938a() {
        if (f104599b == null) {
            f104599b = new C14251xf();
        }
        return f104599b;
    }

    /* JADX INFO: renamed from: a */
    public static void m98939a(C13906pb c13906pb, C14177vf c14177vf) {
        if (c13906pb != null) {
            try {
                m98938a().f104600a = new C14173vb(c13906pb, c14177vf);
            } catch (Exception e3) {
                C13582i9.m95343d().m95345a(e3);
                IronLog.INTERNAL.error(e3.toString());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m98940a(C14187vp.a aVar) {
        m98941a(aVar, new HashMap());
    }

    /* JADX INFO: renamed from: a */
    public static void m98941a(C14187vp.a aVar, Map<String, Object> map) {
        C14173vb c14173vb = m98938a().f104600a;
        if (c14173vb == null) {
            Log.d(C13832nb.f102280a, C13832nb.f102279U);
            return;
        }
        if (map != null) {
            map.put("eventid", Integer.valueOf(aVar.f104371b));
        }
        c14173vb.m98640a(aVar.f104370a, map);
    }
}
