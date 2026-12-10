package com.iab.omid.library.applovin.walking;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.annotation.VisibleForTesting;
import com.iab.omid.library.applovin.adsession.C12625a;
import com.iab.omid.library.applovin.internal.C12635c;
import com.iab.omid.library.applovin.processor.C12643b;
import com.iab.omid.library.applovin.processor.InterfaceC12642a;
import com.iab.omid.library.applovin.utils.C12651c;
import com.iab.omid.library.applovin.utils.C12654f;
import com.iab.omid.library.applovin.utils.C12656h;
import com.iab.omid.library.applovin.walking.async.C12664c;
import com.iab.omid.library.applovin.weakreference.C12670a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes12.dex */
public class TreeWalker implements InterfaceC12642a.a {

    /* JADX INFO: renamed from: i */
    private static TreeWalker f94622i = new TreeWalker();

    /* JADX INFO: renamed from: j */
    private static Handler f94623j = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: k */
    private static Handler f94624k = null;

    /* JADX INFO: renamed from: l */
    private static final Runnable f94625l = new RunnableC12659b();

    /* JADX INFO: renamed from: m */
    private static final Runnable f94626m = new RunnableC12660c();

    /* JADX INFO: renamed from: b */
    private int f94628b;

    /* JADX INFO: renamed from: h */
    private long f94634h;

    /* JADX INFO: renamed from: a */
    private List<TreeWalkerTimeLogger> f94627a = new ArrayList();

    /* JADX INFO: renamed from: c */
    private boolean f94629c = false;

    /* JADX INFO: renamed from: d */
    private final List<C12670a> f94630d = new ArrayList();

    /* JADX INFO: renamed from: f */
    private C12661a f94632f = new C12661a();

    /* JADX INFO: renamed from: e */
    private C12643b f94631e = new C12643b();

    /* JADX INFO: renamed from: g */
    private C12668b f94633g = new C12668b(new C12664c());

    public interface TreeWalkerNanoTimeLogger extends TreeWalkerTimeLogger {
        void onTreeProcessedNano(int i3, long j3);
    }

    /* JADX INFO: loaded from: classes3.dex */
    public interface TreeWalkerTimeLogger {
        void onTreeProcessed(int i3, long j3);
    }

    /* JADX INFO: renamed from: com.iab.omid.library.applovin.walking.TreeWalker$a */
    /* JADX INFO: loaded from: classes3.dex */
    class RunnableC12658a implements Runnable {
        RunnableC12658a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TreeWalker.this.f94633g.m89441b();
        }
    }

    /* JADX INFO: renamed from: com.iab.omid.library.applovin.walking.TreeWalker$b */
    class RunnableC12659b implements Runnable {
        RunnableC12659b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TreeWalker.getInstance().m89404l();
        }
    }

    /* JADX INFO: renamed from: com.iab.omid.library.applovin.walking.TreeWalker$c */
    /* JADX INFO: loaded from: classes5.dex */
    class RunnableC12660c implements Runnable {
        RunnableC12660c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TreeWalker.f94624k != null) {
                TreeWalker.f94624k.post(TreeWalker.f94625l);
                TreeWalker.f94624k.postDelayed(TreeWalker.f94626m, 200L);
            }
        }
    }

    TreeWalker() {
    }

    /* JADX INFO: renamed from: a */
    private void m89392a(long j3) {
        if (this.f94627a.size() > 0) {
            for (TreeWalkerTimeLogger treeWalkerTimeLogger : this.f94627a) {
                treeWalkerTimeLogger.onTreeProcessed(this.f94628b, TimeUnit.NANOSECONDS.toMillis(j3));
                if (treeWalkerTimeLogger instanceof TreeWalkerNanoTimeLogger) {
                    ((TreeWalkerNanoTimeLogger) treeWalkerTimeLogger).onTreeProcessedNano(this.f94628b, j3);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m89393a(View view, InterfaceC12642a interfaceC12642a, JSONObject jSONObject, EnumC12669c enumC12669c, boolean z2) {
        interfaceC12642a.mo89302a(view, jSONObject, this, enumC12669c == EnumC12669c.PARENT_VIEW, z2);
    }

    /* JADX INFO: renamed from: a */
    private void m89394a(String str, View view, JSONObject jSONObject) {
        InterfaceC12642a interfaceC12642aM89305b = this.f94631e.m89305b();
        String strM89415b = this.f94632f.m89415b(str);
        if (strM89415b != null) {
            JSONObject jSONObjectMo89301a = interfaceC12642aM89305b.mo89301a(view);
            C12651c.m89348a(jSONObjectMo89301a, str);
            C12651c.m89354b(jSONObjectMo89301a, strM89415b);
            C12651c.m89350a(jSONObject, jSONObjectMo89301a);
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m89395a(View view, JSONObject jSONObject) {
        C12661a.a aVarM89417c = this.f94632f.m89417c(view);
        if (aVarM89417c == null) {
            return false;
        }
        C12651c.m89346a(jSONObject, aVarM89417c);
        return true;
    }

    /* JADX INFO: renamed from: b */
    private boolean m89398b(View view, JSONObject jSONObject) {
        String strM89419d = this.f94632f.m89419d(view);
        if (strM89419d == null) {
            return false;
        }
        C12651c.m89348a(jSONObject, strM89419d);
        C12651c.m89347a(jSONObject, Boolean.valueOf(this.f94632f.m89423f(view)));
        this.f94632f.m89420d();
        return true;
    }

    /* JADX INFO: renamed from: d */
    private void m89400d() {
        m89392a(C12654f.m89368b() - this.f94634h);
    }

    /* JADX INFO: renamed from: e */
    private void m89401e() {
        this.f94628b = 0;
        this.f94630d.clear();
        this.f94629c = false;
        Iterator<C12625a> it = C12635c.m89249c().m89250a().iterator();
        while (it.hasNext()) {
            if (it.next().m89210e()) {
                this.f94629c = true;
                break;
            }
        }
        this.f94634h = C12654f.m89368b();
    }

    public static TreeWalker getInstance() {
        return f94622i;
    }

    /* JADX INFO: renamed from: i */
    private void m89402i() {
        if (f94624k == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            f94624k = handler;
            handler.post(f94625l);
            f94624k.postDelayed(f94626m, 200L);
        }
    }

    /* JADX INFO: renamed from: k */
    private void m89403k() {
        Handler handler = f94624k;
        if (handler != null) {
            handler.removeCallbacks(f94626m);
            f94624k = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public void m89404l() {
        m89401e();
        m89405f();
        m89400d();
    }

    @Override // com.iab.omid.library.applovin.processor.InterfaceC12642a.a
    /* JADX INFO: renamed from: a */
    public void mo89303a(View view, InterfaceC12642a interfaceC12642a, JSONObject jSONObject, boolean z2) {
        EnumC12669c enumC12669cM89421e;
        if (C12656h.m89386d(view) && (enumC12669cM89421e = this.f94632f.m89421e(view)) != EnumC12669c.UNDERLYING_VIEW) {
            JSONObject jSONObjectMo89301a = interfaceC12642a.mo89301a(view);
            C12651c.m89350a(jSONObject, jSONObjectMo89301a);
            if (!m89398b(view, jSONObjectMo89301a)) {
                boolean z3 = z2 || m89395a(view, jSONObjectMo89301a);
                if (this.f94629c && enumC12669cM89421e == EnumC12669c.OBSTRUCTION_VIEW && !z3) {
                    this.f94630d.add(new C12670a(view));
                }
                m89393a(view, interfaceC12642a, jSONObjectMo89301a, enumC12669cM89421e, z3);
            }
            this.f94628b++;
        }
    }

    public void addTimeLogger(TreeWalkerTimeLogger treeWalkerTimeLogger) {
        if (this.f94627a.contains(treeWalkerTimeLogger)) {
            return;
        }
        this.f94627a.add(treeWalkerTimeLogger);
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: f */
    void m89405f() {
        this.f94632f.m89422e();
        long jM89368b = C12654f.m89368b();
        InterfaceC12642a interfaceC12642aM89304a = this.f94631e.m89304a();
        if (this.f94632f.m89416b().size() > 0) {
            for (String str : this.f94632f.m89416b()) {
                JSONObject jSONObjectMo89301a = interfaceC12642aM89304a.mo89301a(null);
                m89394a(str, this.f94632f.m89413a(str), jSONObjectMo89301a);
                C12651c.m89353b(jSONObjectMo89301a);
                HashSet<String> hashSet = new HashSet<>();
                hashSet.add(str);
                this.f94633g.m89440a(jSONObjectMo89301a, hashSet, jM89368b);
            }
        }
        if (this.f94632f.m89418c().size() > 0) {
            JSONObject jSONObjectMo89301a2 = interfaceC12642aM89304a.mo89301a(null);
            m89393a(null, interfaceC12642aM89304a, jSONObjectMo89301a2, EnumC12669c.PARENT_VIEW, false);
            C12651c.m89353b(jSONObjectMo89301a2);
            this.f94633g.m89442b(jSONObjectMo89301a2, this.f94632f.m89418c(), jM89368b);
            if (this.f94629c) {
                Iterator<C12625a> it = C12635c.m89249c().m89250a().iterator();
                while (it.hasNext()) {
                    it.next().m89206a(this.f94630d);
                }
            }
        } else {
            this.f94633g.m89441b();
        }
        this.f94632f.m89414a();
    }

    /* JADX INFO: renamed from: g */
    public void m89406g() {
        m89403k();
    }

    /* JADX INFO: renamed from: h */
    public void m89407h() {
        m89402i();
    }

    /* JADX INFO: renamed from: j */
    public void m89408j() {
        m89406g();
        this.f94627a.clear();
        f94623j.post(new RunnableC12658a());
    }

    public void removeTimeLogger(TreeWalkerTimeLogger treeWalkerTimeLogger) {
        if (this.f94627a.contains(treeWalkerTimeLogger)) {
            this.f94627a.remove(treeWalkerTimeLogger);
        }
    }
}
