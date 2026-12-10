package com.apm.insight.runtime;

import android.content.Context;
import com.apm.insight.C3915c;
import com.apm.insight.p034l.C3973h;
import com.apm.insight.p034l.C3976k;
import com.apm.insight.p034l.C3979n;
import com.apm.insight.p034l.C3982q;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.apm.insight.runtime.h */
/* JADX INFO: loaded from: classes9.dex */
public class C4018h {

    /* JADX INFO: renamed from: a */
    private Context f52390a;

    /* JADX INFO: renamed from: b */
    private HashMap<String, Long> f52391b;

    /* JADX INFO: renamed from: c */
    private int f52392c = 50;

    /* JADX INFO: renamed from: d */
    private int f52393d = 100;

    public C4018h(Context context) {
        this.f52391b = null;
        this.f52390a = context;
        this.f52391b = m45342c();
        m45341b();
    }

    /* JADX INFO: renamed from: a */
    private void m45340a(File file) {
        File fileM45023g = C3979n.m45023g(this.f52390a);
        file.renameTo(new File(fileM45023g, String.valueOf(System.currentTimeMillis())));
        String[] list = fileM45023g.list();
        if (list != null && list.length > 5) {
            Arrays.sort(list);
            new File(fileM45023g, list[0]).delete();
        }
    }

    /* JADX INFO: renamed from: b */
    private void m45341b() {
        this.f52392c = C3999a.m45203a(this.f52392c, "custom_event_settings", "npth_simple_setting", "crash_limit_issue");
        this.f52393d = C3999a.m45203a(this.f52393d, "custom_event_settings", "npth_simple_setting", "crash_limit_all");
    }

    /* JADX INFO: renamed from: c */
    private HashMap<String, Long> m45342c() {
        File fileM45026h = C3979n.m45026h(this.f52390a);
        HashMap<String, Long> map = new HashMap<>();
        map.put("time", Long.valueOf(System.currentTimeMillis()));
        try {
            JSONArray jSONArrayM44952b = C3973h.m44952b(fileM45026h.getAbsolutePath());
            if (C3976k.m44975a(jSONArrayM44952b)) {
                return map;
            }
            Long lDecode = Long.decode(jSONArrayM44952b.optString(0, null));
            if (System.currentTimeMillis() - lDecode.longValue() > 86400000) {
                m45340a(fileM45026h);
                return map;
            }
            map.put("time", lDecode);
            for (int i3 = 1; i3 < jSONArrayM44952b.length(); i3++) {
                String[] strArrSplit = jSONArrayM44952b.optString(i3, "").split(" ");
                if (strArrSplit.length == 2) {
                    map.put(strArrSplit[0], Long.decode(strArrSplit[1]));
                }
            }
            return map;
        } catch (IOException unused) {
        } catch (Throwable th) {
            C3915c.m44529a().m44537a("NPTH_CATCH", th);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m45343a() throws Throwable {
        HashMap<String, Long> map = this.f52391b;
        Long lRemove = map.remove("time");
        if (lRemove == null) {
            C3915c.m44529a().m44537a("NPTH_CATCH", new RuntimeException("err times, no time"));
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(lRemove);
        sb.append('\n');
        for (Map.Entry<String, Long> entry : map.entrySet()) {
            sb.append(entry.getKey());
            sb.append(' ');
            sb.append(entry.getValue());
            sb.append('\n');
        }
        try {
            C3973h.m44941a(C3979n.m45026h(this.f52390a), sb.toString(), false);
        } catch (IOException unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m45344a(String str) {
        if (str == null) {
            str = "default";
        }
        return C3982q.m45051a(this.f52391b, str, 1L).longValue() < ((long) this.f52392c) && C3982q.m45051a(this.f52391b, "all", 1L).longValue() < ((long) this.f52393d);
    }
}
