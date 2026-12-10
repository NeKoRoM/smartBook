package com.apm.insight.runtime.p035a;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.apm.insight.C3944i;
import com.apm.insight.p034l.C3967b;
import com.json.C14170v8;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.apm.insight.runtime.a.b */
/* JADX INFO: loaded from: classes10.dex */
public class C4001b {

    /* JADX INFO: renamed from: a */
    private static boolean f52319a = true;

    /* JADX INFO: renamed from: b */
    private static boolean f52320b = false;

    /* JADX INFO: renamed from: c */
    private static boolean f52321c = false;

    /* JADX INFO: renamed from: d */
    private static int f52322d = 1;

    /* JADX INFO: renamed from: e */
    private static boolean f52323e = false;

    /* JADX INFO: renamed from: f */
    private static long f52324f = -1;

    /* JADX INFO: renamed from: z */
    private static volatile C4001b f52325z;

    /* JADX INFO: renamed from: B */
    private int f52327B;

    /* JADX INFO: renamed from: g */
    private Application f52328g;

    /* JADX INFO: renamed from: h */
    private Context f52329h;

    /* JADX INFO: renamed from: n */
    private String f52335n;

    /* JADX INFO: renamed from: o */
    private long f52336o;

    /* JADX INFO: renamed from: p */
    private String f52337p;

    /* JADX INFO: renamed from: q */
    private long f52338q;

    /* JADX INFO: renamed from: r */
    private String f52339r;

    /* JADX INFO: renamed from: s */
    private long f52340s;

    /* JADX INFO: renamed from: t */
    private String f52341t;

    /* JADX INFO: renamed from: u */
    private long f52342u;

    /* JADX INFO: renamed from: v */
    private String f52343v;

    /* JADX INFO: renamed from: w */
    private long f52344w;

    /* JADX INFO: renamed from: i */
    private List<String> f52330i = new ArrayList();

    /* JADX INFO: renamed from: j */
    private List<Long> f52331j = new ArrayList();

    /* JADX INFO: renamed from: k */
    private List<String> f52332k = new ArrayList();

    /* JADX INFO: renamed from: l */
    private List<Long> f52333l = new ArrayList();

    /* JADX INFO: renamed from: m */
    private LinkedList<a> f52334m = new LinkedList<>();

    /* JADX INFO: renamed from: x */
    private boolean f52345x = false;

    /* JADX INFO: renamed from: y */
    private long f52346y = -1;

    /* JADX INFO: renamed from: A */
    private int f52326A = 50;

    /* JADX INFO: renamed from: com.apm.insight.runtime.a.b$a */
    private static class a {

        /* JADX INFO: renamed from: a */
        String f52348a;

        /* JADX INFO: renamed from: b */
        String f52349b;

        /* JADX INFO: renamed from: c */
        long f52350c;

        a(String str, String str2, long j3) {
            this.f52349b = str2;
            this.f52350c = j3;
            this.f52348a = str;
        }

        public String toString() {
            return C3967b.m44907a().format(new Date(this.f52350c)) + " : " + this.f52348a + ' ' + this.f52349b;
        }
    }

    private C4001b(@NonNull Application application) {
        this.f52329h = application;
        this.f52328g = application;
        try {
            m45267m();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private a m45229a(String str, String str2, long j3) {
        a aVarPoll;
        if (this.f52334m.size() >= this.f52326A) {
            aVarPoll = this.f52334m.poll();
            if (aVarPoll != null) {
                this.f52334m.add(aVarPoll);
            }
        } else {
            aVarPoll = null;
        }
        if (aVarPoll != null) {
            return aVarPoll;
        }
        a aVar = new a(str, str2, j3);
        this.f52334m.add(aVar);
        return aVar;
    }

    /* JADX INFO: renamed from: a */
    private JSONObject m45232a(String str, long j3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", str);
            jSONObject.put("time", j3);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public static void m45233a() {
        f52323e = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m45235a(String str, long j3, String str2) {
        try {
            a aVarM45229a = m45229a(str, str2, j3);
            aVarM45229a.f52349b = str2;
            aVarM45229a.f52348a = str;
            aVarM45229a.f52350c = j3;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m45238b() {
        int i3 = f52322d;
        if (i3 == 1) {
            return f52323e ? 2 : 1;
        }
        return i3;
    }

    /* JADX INFO: renamed from: c */
    public static long m45243c() {
        return f52324f;
    }

    /* JADX INFO: renamed from: d */
    public static C4001b m45249d() {
        if (f52325z == null) {
            synchronized (C4001b.class) {
                try {
                    if (f52325z == null) {
                        f52325z = new C4001b(C3944i.m44757h());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f52325z;
    }

    /* JADX INFO: renamed from: g */
    static /* synthetic */ int m45257g(C4001b c4001b) {
        int i3 = c4001b.f52327B;
        c4001b.f52327B = i3 + 1;
        return i3;
    }

    /* JADX INFO: renamed from: l */
    static /* synthetic */ int m45264l(C4001b c4001b) {
        int i3 = c4001b.f52327B;
        c4001b.f52327B = i3 - 1;
        return i3;
    }

    /* JADX INFO: renamed from: m */
    private void m45267m() {
        if (this.f52328g != null) {
            this.f52328g.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.apm.insight.runtime.a.b.1
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityCreated(Activity activity, Bundle bundle) {
                    C4001b.this.f52335n = activity.getClass().getName();
                    C4001b.this.f52336o = System.currentTimeMillis();
                    boolean unused = C4001b.f52320b = bundle != null;
                    boolean unused2 = C4001b.f52321c = true;
                    C4001b.this.f52330i.add(C4001b.this.f52335n);
                    C4001b.this.f52331j.add(Long.valueOf(C4001b.this.f52336o));
                    C4001b c4001b = C4001b.this;
                    c4001b.m45235a(c4001b.f52335n, C4001b.this.f52336o, "onCreate");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityDestroyed(Activity activity) {
                    String name = activity.getClass().getName();
                    int iIndexOf = C4001b.this.f52330i.indexOf(name);
                    if (iIndexOf > -1 && iIndexOf < C4001b.this.f52330i.size()) {
                        C4001b.this.f52330i.remove(iIndexOf);
                        C4001b.this.f52331j.remove(iIndexOf);
                    }
                    C4001b.this.f52332k.add(name);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C4001b.this.f52333l.add(Long.valueOf(jCurrentTimeMillis));
                    C4001b.this.m45235a(name, jCurrentTimeMillis, "onDestroy");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityPaused(Activity activity) {
                    C4001b.this.f52341t = activity.getClass().getName();
                    C4001b.this.f52342u = System.currentTimeMillis();
                    C4001b.m45264l(C4001b.this);
                    if (C4001b.this.f52327B == 0) {
                        C4001b.this.f52345x = false;
                        boolean unused = C4001b.f52321c = false;
                        C4001b.this.f52346y = SystemClock.uptimeMillis();
                    } else if (C4001b.this.f52327B < 0) {
                        C4001b.this.f52327B = 0;
                        C4001b.this.f52345x = false;
                        boolean unused2 = C4001b.f52321c = false;
                        C4001b.this.f52346y = SystemClock.uptimeMillis();
                    }
                    C4001b c4001b = C4001b.this;
                    c4001b.m45235a(c4001b.f52341t, C4001b.this.f52342u, C14170v8.h.f104201t0);
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityResumed(Activity activity) {
                    C4001b.this.f52339r = activity.getClass().getName();
                    C4001b.this.f52340s = System.currentTimeMillis();
                    C4001b.m45257g(C4001b.this);
                    if (!C4001b.this.f52345x) {
                        if (C4001b.f52319a) {
                            boolean unused = C4001b.f52319a = false;
                            int unused2 = C4001b.f52322d = 1;
                            long unused3 = C4001b.f52324f = C4001b.this.f52340s;
                        }
                        if (!C4001b.this.f52339r.equals(C4001b.this.f52341t)) {
                            return;
                        }
                        if (C4001b.f52321c && !C4001b.f52320b) {
                            int unused4 = C4001b.f52322d = 4;
                            long unused5 = C4001b.f52324f = C4001b.this.f52340s;
                            return;
                        } else if (!C4001b.f52321c) {
                            int unused6 = C4001b.f52322d = 3;
                            long unused7 = C4001b.f52324f = C4001b.this.f52340s;
                            return;
                        }
                    }
                    C4001b.this.f52345x = true;
                    C4001b c4001b = C4001b.this;
                    c4001b.m45235a(c4001b.f52339r, C4001b.this.f52340s, C14170v8.h.f104203u0);
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityStarted(Activity activity) {
                    C4001b.this.f52337p = activity.getClass().getName();
                    C4001b.this.f52338q = System.currentTimeMillis();
                    C4001b c4001b = C4001b.this;
                    c4001b.m45235a(c4001b.f52337p, C4001b.this.f52338q, "onStart");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityStopped(Activity activity) {
                    C4001b.this.f52343v = activity.getClass().getName();
                    C4001b.this.f52344w = System.currentTimeMillis();
                    C4001b c4001b = C4001b.this;
                    c4001b.m45235a(c4001b.f52343v, C4001b.this.f52344w, "onStop");
                }
            });
        }
    }

    /* JADX INFO: renamed from: n */
    private JSONArray m45269n() {
        JSONArray jSONArray = new JSONArray();
        List<String> list = this.f52330i;
        if (list != null && !list.isEmpty()) {
            for (int i3 = 0; i3 < this.f52330i.size(); i3++) {
                try {
                    jSONArray.put(m45232a(this.f52330i.get(i3), this.f52331j.get(i3).longValue()));
                } catch (Throwable unused) {
                }
            }
        }
        return jSONArray;
    }

    /* JADX INFO: renamed from: o */
    private JSONArray m45271o() {
        JSONArray jSONArray = new JSONArray();
        List<String> list = this.f52332k;
        if (list != null && !list.isEmpty()) {
            for (int i3 = 0; i3 < this.f52332k.size(); i3++) {
                try {
                    jSONArray.put(m45232a(this.f52332k.get(i3), this.f52333l.get(i3).longValue()));
                } catch (Throwable unused) {
                }
            }
        }
        return jSONArray;
    }

    /* JADX INFO: renamed from: e */
    public long m45275e() {
        return SystemClock.uptimeMillis() - this.f52346y;
    }

    /* JADX INFO: renamed from: f */
    public boolean m45276f() {
        return this.f52345x;
    }

    /* JADX INFO: renamed from: g */
    public JSONObject m45277g() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("last_create_activity", m45232a(this.f52335n, this.f52336o));
            jSONObject.put("last_start_activity", m45232a(this.f52337p, this.f52338q));
            jSONObject.put("last_resume_activity", m45232a(this.f52339r, this.f52340s));
            jSONObject.put("last_pause_activity", m45232a(this.f52341t, this.f52342u));
            jSONObject.put("last_stop_activity", m45232a(this.f52343v, this.f52344w));
            jSONObject.put("alive_activities", m45269n());
            jSONObject.put("finish_activities", m45271o());
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    @NonNull
    /* JADX INFO: renamed from: h */
    public String m45278h() {
        return String.valueOf(this.f52339r);
    }

    /* JADX INFO: renamed from: i */
    public JSONArray m45279i() {
        JSONArray jSONArray = new JSONArray();
        Iterator it = new ArrayList(this.f52334m).iterator();
        while (it.hasNext()) {
            jSONArray.put(((a) it.next()).toString());
        }
        return jSONArray;
    }
}
