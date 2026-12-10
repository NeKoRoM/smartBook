package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class xz1 implements sf2.InterfaceC22444a {

    /* JADX INFO: renamed from: h */
    private static xz1 f161154h = new xz1();

    /* JADX INFO: renamed from: i */
    private static Handler f161155i = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: j */
    private static Handler f161156j = null;

    /* JADX INFO: renamed from: k */
    private static final Runnable f161157k = new RunnableC22796b();

    /* JADX INFO: renamed from: l */
    private static final Runnable f161158l = new RunnableC22797c();

    /* JADX INFO: renamed from: b */
    private int f161160b;

    /* JADX INFO: renamed from: g */
    private long f161165g;

    /* JADX INFO: renamed from: a */
    private ArrayList f161159a = new ArrayList();

    /* JADX INFO: renamed from: c */
    private final ArrayList f161161c = new ArrayList();

    /* JADX INFO: renamed from: e */
    private wf2 f161163e = new wf2();

    /* JADX INFO: renamed from: d */
    private cg2 f161162d = new cg2();

    /* JADX INFO: renamed from: f */
    private fg2 f161164f = new fg2(new kg2());

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xz1$a */
    /* JADX INFO: loaded from: classes12.dex */
    final class RunnableC22795a implements Runnable {
        RunnableC22795a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            xz1.this.f161164f.m136175a();
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xz1$b */
    /* JADX INFO: loaded from: classes5.dex */
    static class RunnableC22796b implements Runnable {
        RunnableC22796b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            xz1.m142926b(xz1.m142931g());
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xz1$c */
    /* JADX INFO: loaded from: classes9.dex */
    static class RunnableC22797c implements Runnable {
        RunnableC22797c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (xz1.f161156j != null) {
                xz1.f161156j.post(xz1.f161157k);
                xz1.f161156j.postDelayed(xz1.f161158l, 200L);
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xz1$d */
    /* JADX INFO: loaded from: classes3.dex */
    public interface InterfaceC22798d extends InterfaceC22799e {
        /* JADX INFO: renamed from: a */
        void m142934a();
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xz1$e */
    /* JADX INFO: loaded from: classes13.dex */
    public interface InterfaceC22799e {
        /* JADX INFO: renamed from: b */
        void m142935b();
    }

    xz1() {
    }

    /* JADX INFO: renamed from: a */
    public static void m142925a() {
        if (f161156j == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            f161156j = handler;
            handler.post(f161157k);
            f161156j.postDelayed(f161158l, 200L);
        }
    }

    /* JADX INFO: renamed from: b */
    static void m142926b(xz1 xz1Var) {
        xz1Var.f161160b = 0;
        xz1Var.f161161c.clear();
        Iterator<qf2> it = rf2.m140302a().m140306c().iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
        xz1Var.f161165g = System.nanoTime();
        xz1Var.f161163e.m142420c();
        long jNanoTime = System.nanoTime();
        jg2 jg2VarM134927a = xz1Var.f161162d.m134927a();
        if (xz1Var.f161163e.m142418b().size() > 0) {
            for (String str : xz1Var.f161163e.m142418b()) {
                JSONObject jSONObjectMo137776a = jg2VarM134927a.mo137776a(null);
                View viewM142416b = xz1Var.f161163e.m142416b(str);
                ng2 ng2VarM134928b = xz1Var.f161162d.m134928b();
                String strM142414a = xz1Var.f161163e.m142414a(str);
                if (strM142414a != null) {
                    JSONObject jSONObjectMo137776a2 = ng2VarM134928b.mo137776a(viewM142416b);
                    try {
                        jSONObjectMo137776a2.put("adSessionId", str);
                    } catch (JSONException e3) {
                        Log.e("OMIDLIB", "Error with setting ad session id", e3);
                    }
                    try {
                        jSONObjectMo137776a2.put("notVisibleReason", strM142414a);
                    } catch (JSONException e4) {
                        Log.e("OMIDLIB", "Error with setting not visible reason", e4);
                    }
                    dg2.m135464a(jSONObjectMo137776a, jSONObjectMo137776a2);
                }
                dg2.m135462a(jSONObjectMo137776a);
                HashSet<String> hashSet = new HashSet<>();
                hashSet.add(str);
                xz1Var.f161164f.m136179b(jSONObjectMo137776a, hashSet, jNanoTime);
            }
        }
        if (xz1Var.f161163e.m142415a().size() > 0) {
            JSONObject jSONObjectMo137776a3 = jg2VarM134927a.mo137776a(null);
            jg2VarM134927a.mo137777a(null, jSONObjectMo137776a3, xz1Var, true, false);
            dg2.m135462a(jSONObjectMo137776a3);
            xz1Var.f161164f.m136177a(jSONObjectMo137776a3, xz1Var.f161163e.m142415a(), jNanoTime);
        } else {
            xz1Var.f161164f.m136175a();
        }
        xz1Var.f161163e.m142421d();
        long jNanoTime2 = System.nanoTime() - xz1Var.f161165g;
        if (xz1Var.f161159a.size() > 0) {
            for (InterfaceC22799e interfaceC22799e : xz1Var.f161159a) {
                TimeUnit.NANOSECONDS.toMillis(jNanoTime2);
                interfaceC22799e.m142935b();
                if (interfaceC22799e instanceof InterfaceC22798d) {
                    ((InterfaceC22798d) interfaceC22799e).m142934a();
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m142927c() {
        Handler handler = f161156j;
        if (handler != null) {
            handler.removeCallbacks(f161158l);
            f161156j = null;
        }
    }

    /* JADX INFO: renamed from: g */
    public static xz1 m142931g() {
        return f161154h;
    }

    /* JADX INFO: renamed from: a */
    public final void m142932a(View view, sf2 sf2Var, JSONObject jSONObject, boolean z2) {
        int iM142419c;
        boolean z3;
        if (vg2.m142000c(view) != null || (iM142419c = this.f161163e.m142419c(view)) == 3) {
            return;
        }
        JSONObject jSONObjectMo137776a = sf2Var.mo137776a(view);
        dg2.m135464a(jSONObject, jSONObjectMo137776a);
        Object objM142413a = this.f161163e.m142413a(view);
        if (objM142413a != null) {
            try {
                jSONObjectMo137776a.put("adSessionId", objM142413a);
            } catch (JSONException e3) {
                Log.e("OMIDLIB", "Error with setting ad session id", e3);
            }
            try {
                jSONObjectMo137776a.put("hasWindowFocus", Boolean.valueOf(this.f161163e.m142422d(view)));
            } catch (JSONException e4) {
                Log.e("OMIDLIB", "Error with setting not visible reason", e4);
            }
            this.f161163e.m142423e();
        } else {
            wf2.C22692a c22692aM142417b = this.f161163e.m142417b(view);
            if (c22692aM142417b != null) {
                ig2 ig2VarM142424a = c22692aM142417b.m142424a();
                JSONArray jSONArray = new JSONArray();
                Iterator<String> it = c22692aM142417b.m142426b().iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
                try {
                    jSONObjectMo137776a.put("isFriendlyObstructionFor", jSONArray);
                    jSONObjectMo137776a.put("friendlyObstructionClass", ig2VarM142424a.m137477b());
                    jSONObjectMo137776a.put("friendlyObstructionPurpose", ig2VarM142424a.m137478c());
                    jSONObjectMo137776a.put("friendlyObstructionReason", ig2VarM142424a.m137479d());
                } catch (JSONException e5) {
                    Log.e("OMIDLIB", "Error with setting friendly obstruction", e5);
                }
                z3 = true;
            } else {
                z3 = false;
            }
            sf2Var.mo137777a(view, jSONObjectMo137776a, this, iM142419c == 1, z2 || z3);
        }
        this.f161160b++;
    }

    /* JADX INFO: renamed from: b */
    public final void m142933b() {
        m142927c();
        this.f161159a.clear();
        f161155i.post(new RunnableC22795a());
    }
}
