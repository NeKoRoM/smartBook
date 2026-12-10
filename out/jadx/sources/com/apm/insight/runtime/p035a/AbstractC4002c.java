package com.apm.insight.runtime.p035a;

import android.content.Context;
import android.os.Process;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.apm.insight.AttachUserData;
import com.apm.insight.C3944i;
import com.apm.insight.CrashType;
import com.apm.insight.ICommonParams;
import com.apm.insight.entity.C3926a;
import com.apm.insight.p034l.C3966a;
import com.apm.insight.p034l.C3972g;
import com.apm.insight.p034l.C3986u;
import com.apm.insight.p034l.C3987v;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.apm.insight.runtime.a.c */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC4002c {

    /* JADX INFO: renamed from: a */
    protected CrashType f52351a;

    /* JADX INFO: renamed from: b */
    protected Context f52352b;

    /* JADX INFO: renamed from: c */
    protected ICommonParams f52353c = C3944i.m44736a().m45319c();

    /* JADX INFO: renamed from: d */
    protected C4001b f52354d;

    /* JADX INFO: renamed from: e */
    protected C4003d f52355e;

    /* JADX INFO: renamed from: com.apm.insight.runtime.a.c$a */
    /* JADX INFO: loaded from: classes10.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        C3926a mo44695a(int i3, C3926a c3926a);

        /* JADX INFO: renamed from: a */
        C3926a mo44696a(int i3, C3926a c3926a, boolean z2);

        /* JADX INFO: renamed from: a */
        void mo44697a(Throwable th);
    }

    AbstractC4002c(CrashType crashType, Context context, C4001b c4001b, C4003d c4003d) {
        this.f52351a = crashType;
        this.f52352b = context;
        this.f52354d = c4001b;
        this.f52355e = c4003d;
    }

    /* JADX INFO: renamed from: i */
    private void m45280i(C3926a c3926a) {
        List<AttachUserData> listM44411a = C3944i.m44746b().m44411a(this.f52351a);
        HashMap map = new HashMap();
        JSONObject jSONObjectOptJSONObject = c3926a.m44613h().optJSONObject("custom");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
            c3926a.m44599a("custom", jSONObjectOptJSONObject);
        }
        if (listM44411a != null) {
            for (int i3 = 0; i3 < listM44411a.size(); i3++) {
                try {
                    AttachUserData attachUserData = listM44411a.get(i3);
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    C3926a.m44583a(jSONObjectOptJSONObject, attachUserData.getUserData(this.f52351a));
                    map.put("custom_cost_" + attachUserData.getClass().getName() + "_" + map.size(), Long.valueOf(SystemClock.uptimeMillis() - jUptimeMillis));
                } catch (Throwable th) {
                    C3926a.m44582a(jSONObjectOptJSONObject, th);
                }
            }
        }
        try {
            jSONObjectOptJSONObject.put("fd_count", C3972g.m44931a());
        } catch (Throwable unused) {
        }
        List<AttachUserData> listM44418b = C3944i.m44746b().m44418b(this.f52351a);
        if (listM44418b != null) {
            JSONObject jSONObjectOptJSONObject2 = c3926a.m44613h().optJSONObject("custom_long");
            if (jSONObjectOptJSONObject2 == null) {
                jSONObjectOptJSONObject2 = new JSONObject();
                c3926a.m44599a("custom_long", jSONObjectOptJSONObject2);
            }
            for (int i4 = 0; i4 < listM44418b.size(); i4++) {
                try {
                    AttachUserData attachUserData2 = listM44418b.get(i4);
                    long jUptimeMillis2 = SystemClock.uptimeMillis();
                    C3926a.m44583a(jSONObjectOptJSONObject2, attachUserData2.getUserData(this.f52351a));
                    map.put("custom_cost_" + attachUserData2.getClass().getName() + "_" + map.size(), Long.valueOf(SystemClock.uptimeMillis() - jUptimeMillis2));
                } catch (Throwable th2) {
                    C3926a.m44582a(jSONObjectOptJSONObject2, th2);
                }
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            try {
                jSONObjectOptJSONObject.put((String) entry.getKey(), entry.getValue());
            } catch (Throwable unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public C3926a mo45281a(int i3, C3926a c3926a) {
        if (c3926a == null) {
            c3926a = new C3926a();
        }
        if (i3 == 0) {
            m45284b(c3926a);
        } else if (i3 == 1) {
            m45285c(c3926a);
            m45280i(c3926a);
        } else if (i3 == 2) {
            m45289e(c3926a);
        } else if (i3 == 4) {
            m45290f(c3926a);
        } else if (i3 == 5) {
            m45287d(c3926a);
        }
        return c3926a;
    }

    /* JADX INFO: renamed from: a */
    public C3926a mo45223a(C3926a c3926a) {
        return c3926a;
    }

    /* JADX INFO: renamed from: a */
    public C3926a m45282a(@Nullable C3926a c3926a, @Nullable a aVar, boolean z2) {
        if (c3926a == null) {
            c3926a = new C3926a();
        }
        C3926a c3926aMo44695a = c3926a;
        for (int i3 = 0; i3 < mo45283b(); i3++) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            if (aVar != null) {
                try {
                    c3926aMo44695a = aVar.mo44695a(i3, c3926aMo44695a);
                } catch (Throwable th) {
                    aVar.mo44697a(th);
                }
            }
            try {
                c3926aMo44695a = mo45281a(i3, c3926aMo44695a);
            } catch (Throwable th2) {
                if (aVar != null) {
                    aVar.mo44697a(th2);
                }
            }
            if (aVar != null) {
                try {
                    boolean z3 = true;
                    if (i3 != mo45283b() - 1) {
                        z3 = false;
                    }
                    c3926aMo44695a = aVar.mo44696a(i3, c3926aMo44695a, z3);
                } catch (Throwable th3) {
                    aVar.mo44697a(th3);
                }
                if (z2) {
                    if (i3 != 0) {
                        c3926a.m44607c(c3926aMo44695a.m44613h());
                    } else {
                        c3926a = c3926aMo44695a;
                    }
                    c3926aMo44695a = new C3926a();
                }
            }
            c3926a.m44601b("step_cost_" + i3, String.valueOf(SystemClock.uptimeMillis() - jUptimeMillis));
        }
        return mo45223a(c3926a);
    }

    /* JADX INFO: renamed from: a */
    protected boolean mo45224a() {
        return false;
    }

    /* JADX INFO: renamed from: b */
    public int mo45283b() {
        return 6;
    }

    /* JADX INFO: renamed from: b */
    public C3926a m45284b(C3926a c3926a) {
        c3926a.m44590a(C3944i.m44765p(), C3944i.m44766q());
        if (C3944i.m44762m()) {
            c3926a.m44599a("is_mp", (Object) 1);
        }
        try {
            c3926a.m44597a(this.f52353c.getPluginInfo());
        } catch (Throwable th) {
            try {
                HashMap map = new HashMap();
                map.put("Data fetch failed since source misstake:\n" + C3986u.m45074a(th), 0);
                c3926a.m44597a(map);
            } catch (Throwable unused) {
            }
        }
        c3926a.m44602b(C3944i.m44764o());
        c3926a.m44599a("process_name", C3966a.m44902c(C3944i.m44756g()));
        return c3926a;
    }

    /* JADX INFO: renamed from: c */
    public C3926a m45285c(C3926a c3926a) {
        C4001b c4001b;
        if (!C3966a.m44901b(C3944i.m44756g())) {
            c3926a.m44599a("remote_process", (Object) 1);
        }
        c3926a.m44599a("pid", Integer.valueOf(Process.myPid()));
        c3926a.m44591a(C3944i.m44759j());
        if (mo45286c() && (c4001b = this.f52354d) != null) {
            c3926a.m44593a(c4001b);
        }
        try {
            c3926a.m44596a(this.f52353c.getPatchInfo());
        } catch (Throwable th) {
            try {
                c3926a.m44596a(Arrays.asList("Data fetch failed since source misstake:\n" + C3986u.m45074a(th)));
            } catch (Throwable unused) {
            }
        }
        String strM44760k = C3944i.m44760k();
        if (strM44760k != null) {
            c3926a.m44599a("business", (Object) strM44760k);
        }
        c3926a.m44599a("is_background", Boolean.valueOf(!C3966a.m44899a(this.f52352b)));
        return c3926a;
    }

    /* JADX INFO: renamed from: c */
    protected boolean mo45286c() {
        return true;
    }

    /* JADX INFO: renamed from: d */
    public C3926a m45287d(C3926a c3926a) {
        if (mo45288d()) {
            c3926a.m44603b(C3987v.m45099a(this.f52352b));
        }
        return c3926a;
    }

    /* JADX INFO: renamed from: d */
    protected boolean mo45288d() {
        return true;
    }

    /* JADX INFO: renamed from: e */
    public C3926a m45289e(C3926a c3926a) {
        C4003d c4003d = this.f52355e;
        c3926a.m44599a("battery", Integer.valueOf(c4003d == null ? 0 : c4003d.m45296a()));
        c3926a.m44605c(C3944i.m44746b().m44412a());
        return c3926a;
    }

    /* JADX INFO: renamed from: f */
    public C3926a m45290f(C3926a c3926a) {
        if (mo45224a()) {
            mo45292h(c3926a);
        }
        return c3926a;
    }

    /* JADX INFO: renamed from: g */
    void m45291g(C3926a c3926a) {
    }

    /* JADX INFO: renamed from: h */
    protected void mo45292h(C3926a c3926a) {
    }
}
