package com.iab.omid.library.mmadbridge.walking;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.annotation.VisibleForTesting;
import com.iab.omid.library.mmadbridge.adsession.C12809a;
import com.iab.omid.library.mmadbridge.internal.C12819c;
import com.iab.omid.library.mmadbridge.internal.C12826j;
import com.iab.omid.library.mmadbridge.processor.C12828b;
import com.iab.omid.library.mmadbridge.processor.InterfaceC12827a;
import com.iab.omid.library.mmadbridge.utils.C12836c;
import com.iab.omid.library.mmadbridge.utils.C12839f;
import com.iab.omid.library.mmadbridge.utils.C12841h;
import com.iab.omid.library.mmadbridge.walking.async.C12849c;
import com.iab.omid.library.mmadbridge.weakreference.C12855a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes12.dex */
public class TreeWalker implements InterfaceC12827a.a {

    /* JADX INFO: renamed from: i */
    private static TreeWalker f95120i = new TreeWalker();

    /* JADX INFO: renamed from: j */
    private static Handler f95121j = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: k */
    private static Handler f95122k = null;

    /* JADX INFO: renamed from: l */
    private static final Runnable f95123l = new RunnableC12844b();

    /* JADX INFO: renamed from: m */
    private static final Runnable f95124m = new RunnableC12845c();

    /* JADX INFO: renamed from: b */
    private int f95126b;

    /* JADX INFO: renamed from: h */
    private long f95132h;

    /* JADX INFO: renamed from: a */
    private List<TreeWalkerTimeLogger> f95125a = new ArrayList();

    /* JADX INFO: renamed from: c */
    private boolean f95127c = false;

    /* JADX INFO: renamed from: d */
    private final List<C12855a> f95128d = new ArrayList();

    /* JADX INFO: renamed from: f */
    private C12846a f95130f = new C12846a();

    /* JADX INFO: renamed from: e */
    private C12828b f95129e = new C12828b();

    /* JADX INFO: renamed from: g */
    private C12853b f95131g = new C12853b(new C12849c());

    /* JADX INFO: loaded from: classes3.dex */
    public interface TreeWalkerNanoTimeLogger extends TreeWalkerTimeLogger {
        void onTreeProcessedNano(int i3, long j3);
    }

    public interface TreeWalkerTimeLogger {
        void onTreeProcessed(int i3, long j3);
    }

    /* JADX INFO: renamed from: com.iab.omid.library.mmadbridge.walking.TreeWalker$a */
    class RunnableC12843a implements Runnable {
        RunnableC12843a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TreeWalker.this.f95131g.m90373b();
        }
    }

    /* JADX INFO: renamed from: com.iab.omid.library.mmadbridge.walking.TreeWalker$b */
    /* JADX INFO: loaded from: classes3.dex */
    class RunnableC12844b implements Runnable {
        RunnableC12844b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TreeWalker.getInstance().m90335l();
        }
    }

    /* JADX INFO: renamed from: com.iab.omid.library.mmadbridge.walking.TreeWalker$c */
    /* JADX INFO: loaded from: classes7.dex */
    class RunnableC12845c implements Runnable {
        RunnableC12845c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TreeWalker.f95122k != null) {
                TreeWalker.f95122k.post(TreeWalker.f95123l);
                TreeWalker.f95122k.postDelayed(TreeWalker.f95124m, 200L);
            }
        }
    }

    TreeWalker() {
    }

    /* JADX INFO: renamed from: a */
    private void m90323a(long j3) {
        if (this.f95125a.size() > 0) {
            for (TreeWalkerTimeLogger treeWalkerTimeLogger : this.f95125a) {
                treeWalkerTimeLogger.onTreeProcessed(this.f95126b, TimeUnit.NANOSECONDS.toMillis(j3));
                if (treeWalkerTimeLogger instanceof TreeWalkerNanoTimeLogger) {
                    ((TreeWalkerNanoTimeLogger) treeWalkerTimeLogger).onTreeProcessedNano(this.f95126b, j3);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m90324a(View view, InterfaceC12827a interfaceC12827a, JSONObject jSONObject, EnumC12854c enumC12854c, boolean z2) {
        interfaceC12827a.mo90229a(view, jSONObject, this, enumC12854c == EnumC12854c.PARENT_VIEW, z2);
    }

    /* JADX INFO: renamed from: a */
    private void m90325a(String str, View view, JSONObject jSONObject) {
        InterfaceC12827a interfaceC12827aM90232b = this.f95129e.m90232b();
        String strM90347b = this.f95130f.m90347b(str);
        if (strM90347b != null) {
            JSONObject jSONObjectMo90228a = interfaceC12827aM90232b.mo90228a(view);
            C12836c.m90276a(jSONObjectMo90228a, str);
            C12836c.m90283b(jSONObjectMo90228a, strM90347b);
            C12836c.m90278a(jSONObject, jSONObjectMo90228a);
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m90326a(View view, JSONObject jSONObject) {
        C12846a.a aVarM90346b = this.f95130f.m90346b(view);
        if (aVarM90346b == null) {
            return false;
        }
        C12836c.m90274a(jSONObject, aVarM90346b);
        return true;
    }

    /* JADX INFO: renamed from: b */
    private boolean m90329b(View view, JSONObject jSONObject) {
        String strM90349c = this.f95130f.m90349c(view);
        if (strM90349c == null) {
            return false;
        }
        C12836c.m90276a(jSONObject, strM90349c);
        C12836c.m90275a(jSONObject, Boolean.valueOf(this.f95130f.m90355e(view)));
        C12836c.m90282b(jSONObject, Boolean.valueOf(this.f95130f.m90351c(strM90349c)));
        this.f95130f.m90353d();
        return true;
    }

    /* JADX INFO: renamed from: d */
    private void m90331d() {
        m90323a(C12839f.m90297b() - this.f95132h);
    }

    /* JADX INFO: renamed from: e */
    private void m90332e() {
        this.f95126b = 0;
        this.f95128d.clear();
        this.f95127c = false;
        Iterator<C12809a> it = C12819c.m90169c().m90170a().iterator();
        while (it.hasNext()) {
            if (it.next().m90130e()) {
                this.f95127c = true;
                break;
            }
        }
        this.f95132h = C12839f.m90297b();
    }

    public static TreeWalker getInstance() {
        return f95120i;
    }

    /* JADX INFO: renamed from: i */
    private void m90333i() {
        if (f95122k == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            f95122k = handler;
            handler.post(f95123l);
            f95122k.postDelayed(f95124m, 200L);
        }
    }

    /* JADX INFO: renamed from: k */
    private void m90334k() {
        Handler handler = f95122k;
        if (handler != null) {
            handler.removeCallbacks(f95124m);
            f95122k = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public void m90335l() {
        m90332e();
        m90336f();
        m90331d();
        C12826j.m90224b().m90225a();
    }

    @Override // com.iab.omid.library.mmadbridge.processor.InterfaceC12827a.a
    /* JADX INFO: renamed from: a */
    public void mo90230a(View view, InterfaceC12827a interfaceC12827a, JSONObject jSONObject, boolean z2) {
        EnumC12854c enumC12854cM90352d;
        if (C12841h.m90317f(view) && (enumC12854cM90352d = this.f95130f.m90352d(view)) != EnumC12854c.UNDERLYING_VIEW) {
            JSONObject jSONObjectMo90228a = interfaceC12827a.mo90228a(view);
            C12836c.m90278a(jSONObject, jSONObjectMo90228a);
            if (!m90329b(view, jSONObjectMo90228a)) {
                boolean z3 = z2 || m90326a(view, jSONObjectMo90228a);
                if (this.f95127c && enumC12854cM90352d == EnumC12854c.OBSTRUCTION_VIEW && !z3) {
                    this.f95128d.add(new C12855a(view));
                }
                m90324a(view, interfaceC12827a, jSONObjectMo90228a, enumC12854cM90352d, z3);
            }
            this.f95126b++;
        }
    }

    public void addTimeLogger(TreeWalkerTimeLogger treeWalkerTimeLogger) {
        if (this.f95125a.contains(treeWalkerTimeLogger)) {
            return;
        }
        this.f95125a.add(treeWalkerTimeLogger);
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: f */
    void m90336f() {
        this.f95130f.m90354e();
        long jM90297b = C12839f.m90297b();
        InterfaceC12827a interfaceC12827aM90231a = this.f95129e.m90231a();
        if (this.f95130f.m90348b().size() > 0) {
            for (String str : this.f95130f.m90348b()) {
                JSONObject jSONObjectMo90228a = interfaceC12827aM90231a.mo90228a(null);
                m90325a(str, this.f95130f.m90344a(str), jSONObjectMo90228a);
                C12836c.m90281b(jSONObjectMo90228a);
                HashSet<String> hashSet = new HashSet<>();
                hashSet.add(str);
                this.f95131g.m90372a(jSONObjectMo90228a, hashSet, jM90297b);
            }
        }
        if (this.f95130f.m90350c().size() > 0) {
            JSONObject jSONObjectMo90228a2 = interfaceC12827aM90231a.mo90228a(null);
            m90324a(null, interfaceC12827aM90231a, jSONObjectMo90228a2, EnumC12854c.PARENT_VIEW, false);
            C12836c.m90281b(jSONObjectMo90228a2);
            this.f95131g.m90374b(jSONObjectMo90228a2, this.f95130f.m90350c(), jM90297b);
            if (this.f95127c) {
                Iterator<C12809a> it = C12819c.m90169c().m90170a().iterator();
                while (it.hasNext()) {
                    it.next().m90126a(this.f95128d);
                }
            }
        } else {
            this.f95131g.m90373b();
        }
        this.f95130f.m90345a();
    }

    /* JADX INFO: renamed from: g */
    public void m90337g() {
        m90334k();
    }

    /* JADX INFO: renamed from: h */
    public void m90338h() {
        m90333i();
    }

    /* JADX INFO: renamed from: j */
    public void m90339j() {
        m90337g();
        this.f95125a.clear();
        f95121j.post(new RunnableC12843a());
    }

    public void removeTimeLogger(TreeWalkerTimeLogger treeWalkerTimeLogger) {
        if (this.f95125a.contains(treeWalkerTimeLogger)) {
            this.f95125a.remove(treeWalkerTimeLogger);
        }
    }
}
