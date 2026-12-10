package com.iab.omid.library.ironsrc.walking;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.annotation.VisibleForTesting;
import com.iab.omid.library.ironsrc.adsession.C12761a;
import com.iab.omid.library.ironsrc.internal.C12771c;
import com.iab.omid.library.ironsrc.processor.C12778b;
import com.iab.omid.library.ironsrc.processor.InterfaceC12777a;
import com.iab.omid.library.ironsrc.utils.C12786c;
import com.iab.omid.library.ironsrc.utils.C12789f;
import com.iab.omid.library.ironsrc.utils.C12791h;
import com.iab.omid.library.ironsrc.walking.async.C12798c;
import com.iab.omid.library.ironsrc.weakreference.C12804a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class TreeWalker implements InterfaceC12777a.a {

    /* JADX INFO: renamed from: i */
    private static TreeWalker f94986i = new TreeWalker();

    /* JADX INFO: renamed from: j */
    private static Handler f94987j = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: k */
    private static Handler f94988k = null;

    /* JADX INFO: renamed from: l */
    private static final Runnable f94989l = new RunnableC12793b();

    /* JADX INFO: renamed from: m */
    private static final Runnable f94990m = new RunnableC12794c();

    /* JADX INFO: renamed from: b */
    private int f94992b;

    /* JADX INFO: renamed from: h */
    private long f94998h;

    /* JADX INFO: renamed from: a */
    private List<TreeWalkerTimeLogger> f94991a = new ArrayList();

    /* JADX INFO: renamed from: c */
    private boolean f94993c = false;

    /* JADX INFO: renamed from: d */
    private final List<C12804a> f94994d = new ArrayList();

    /* JADX INFO: renamed from: f */
    private C12795a f94996f = new C12795a();

    /* JADX INFO: renamed from: e */
    private C12778b f94995e = new C12778b();

    /* JADX INFO: renamed from: g */
    private C12802b f94997g = new C12802b(new C12798c());

    /* JADX INFO: loaded from: classes5.dex */
    public interface TreeWalkerNanoTimeLogger extends TreeWalkerTimeLogger {
        void onTreeProcessedNano(int i3, long j3);
    }

    public interface TreeWalkerTimeLogger {
        void onTreeProcessed(int i3, long j3);
    }

    /* JADX INFO: renamed from: com.iab.omid.library.ironsrc.walking.TreeWalker$a */
    class RunnableC12792a implements Runnable {
        RunnableC12792a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TreeWalker.this.f94997g.m90120b();
        }
    }

    /* JADX INFO: renamed from: com.iab.omid.library.ironsrc.walking.TreeWalker$b */
    /* JADX INFO: loaded from: classes5.dex */
    class RunnableC12793b implements Runnable {
        RunnableC12793b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TreeWalker.getInstance().m90083l();
        }
    }

    /* JADX INFO: renamed from: com.iab.omid.library.ironsrc.walking.TreeWalker$c */
    /* JADX INFO: loaded from: classes7.dex */
    class RunnableC12794c implements Runnable {
        RunnableC12794c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TreeWalker.f94988k != null) {
                TreeWalker.f94988k.post(TreeWalker.f94989l);
                TreeWalker.f94988k.postDelayed(TreeWalker.f94990m, 200L);
            }
        }
    }

    TreeWalker() {
    }

    /* JADX INFO: renamed from: a */
    private void m90071a(long j3) {
        if (this.f94991a.size() > 0) {
            for (TreeWalkerTimeLogger treeWalkerTimeLogger : this.f94991a) {
                treeWalkerTimeLogger.onTreeProcessed(this.f94992b, TimeUnit.NANOSECONDS.toMillis(j3));
                if (treeWalkerTimeLogger instanceof TreeWalkerNanoTimeLogger) {
                    ((TreeWalkerNanoTimeLogger) treeWalkerTimeLogger).onTreeProcessedNano(this.f94992b, j3);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m90072a(View view, InterfaceC12777a interfaceC12777a, JSONObject jSONObject, EnumC12803c enumC12803c, boolean z2) {
        interfaceC12777a.mo89984a(view, jSONObject, this, enumC12803c == EnumC12803c.PARENT_VIEW, z2);
    }

    /* JADX INFO: renamed from: a */
    private void m90073a(String str, View view, JSONObject jSONObject) {
        InterfaceC12777a interfaceC12777aM89987b = this.f94995e.m89987b();
        String strM90094b = this.f94996f.m90094b(str);
        if (strM90094b != null) {
            JSONObject jSONObjectMo89983a = interfaceC12777aM89987b.mo89983a(view);
            C12786c.m90030a(jSONObjectMo89983a, str);
            C12786c.m90036b(jSONObjectMo89983a, strM90094b);
            C12786c.m90032a(jSONObject, jSONObjectMo89983a);
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m90074a(View view, JSONObject jSONObject) {
        C12795a.a aVarM90096c = this.f94996f.m90096c(view);
        if (aVarM90096c == null) {
            return false;
        }
        C12786c.m90028a(jSONObject, aVarM90096c);
        return true;
    }

    /* JADX INFO: renamed from: b */
    private boolean m90077b(View view, JSONObject jSONObject) {
        String strM90098d = this.f94996f.m90098d(view);
        if (strM90098d == null) {
            return false;
        }
        C12786c.m90030a(jSONObject, strM90098d);
        C12786c.m90029a(jSONObject, Boolean.valueOf(this.f94996f.m90102f(view)));
        this.f94996f.m90099d();
        return true;
    }

    /* JADX INFO: renamed from: d */
    private void m90079d() {
        m90071a(C12789f.m90049b() - this.f94998h);
    }

    /* JADX INFO: renamed from: e */
    private void m90080e() {
        this.f94992b = 0;
        this.f94994d.clear();
        this.f94993c = false;
        Iterator<C12761a> it = C12771c.m89937c().m89938a().iterator();
        while (it.hasNext()) {
            if (it.next().m89898e()) {
                this.f94993c = true;
                break;
            }
        }
        this.f94998h = C12789f.m90049b();
    }

    public static TreeWalker getInstance() {
        return f94986i;
    }

    /* JADX INFO: renamed from: i */
    private void m90081i() {
        if (f94988k == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            f94988k = handler;
            handler.post(f94989l);
            f94988k.postDelayed(f94990m, 200L);
        }
    }

    /* JADX INFO: renamed from: k */
    private void m90082k() {
        Handler handler = f94988k;
        if (handler != null) {
            handler.removeCallbacks(f94990m);
            f94988k = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public void m90083l() {
        m90080e();
        m90084f();
        m90079d();
    }

    @Override // com.iab.omid.library.ironsrc.processor.InterfaceC12777a.a
    /* JADX INFO: renamed from: a */
    public void mo89985a(View view, InterfaceC12777a interfaceC12777a, JSONObject jSONObject, boolean z2) {
        EnumC12803c enumC12803cM90100e;
        if (C12791h.m90067d(view) && (enumC12803cM90100e = this.f94996f.m90100e(view)) != EnumC12803c.UNDERLYING_VIEW) {
            JSONObject jSONObjectMo89983a = interfaceC12777a.mo89983a(view);
            C12786c.m90032a(jSONObject, jSONObjectMo89983a);
            if (!m90077b(view, jSONObjectMo89983a)) {
                boolean z3 = z2 || m90074a(view, jSONObjectMo89983a);
                if (this.f94993c && enumC12803cM90100e == EnumC12803c.OBSTRUCTION_VIEW && !z3) {
                    this.f94994d.add(new C12804a(view));
                }
                m90072a(view, interfaceC12777a, jSONObjectMo89983a, enumC12803cM90100e, z3);
            }
            this.f94992b++;
        }
    }

    public void addTimeLogger(TreeWalkerTimeLogger treeWalkerTimeLogger) {
        if (this.f94991a.contains(treeWalkerTimeLogger)) {
            return;
        }
        this.f94991a.add(treeWalkerTimeLogger);
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: f */
    void m90084f() {
        this.f94996f.m90101e();
        long jM90049b = C12789f.m90049b();
        InterfaceC12777a interfaceC12777aM89986a = this.f94995e.m89986a();
        if (this.f94996f.m90095b().size() > 0) {
            for (String str : this.f94996f.m90095b()) {
                JSONObject jSONObjectMo89983a = interfaceC12777aM89986a.mo89983a(null);
                m90073a(str, this.f94996f.m90092a(str), jSONObjectMo89983a);
                C12786c.m90035b(jSONObjectMo89983a);
                HashSet<String> hashSet = new HashSet<>();
                hashSet.add(str);
                this.f94997g.m90119a(jSONObjectMo89983a, hashSet, jM90049b);
            }
        }
        if (this.f94996f.m90097c().size() > 0) {
            JSONObject jSONObjectMo89983a2 = interfaceC12777aM89986a.mo89983a(null);
            m90072a(null, interfaceC12777aM89986a, jSONObjectMo89983a2, EnumC12803c.PARENT_VIEW, false);
            C12786c.m90035b(jSONObjectMo89983a2);
            this.f94997g.m90121b(jSONObjectMo89983a2, this.f94996f.m90097c(), jM90049b);
            if (this.f94993c) {
                Iterator<C12761a> it = C12771c.m89937c().m89938a().iterator();
                while (it.hasNext()) {
                    it.next().m89894a(this.f94994d);
                }
            }
        } else {
            this.f94997g.m90120b();
        }
        this.f94996f.m90093a();
    }

    /* JADX INFO: renamed from: g */
    public void m90085g() {
        m90082k();
    }

    /* JADX INFO: renamed from: h */
    public void m90086h() {
        m90081i();
    }

    /* JADX INFO: renamed from: j */
    public void m90087j() {
        m90085g();
        this.f94991a.clear();
        f94987j.post(new RunnableC12792a());
    }

    public void removeTimeLogger(TreeWalkerTimeLogger treeWalkerTimeLogger) {
        if (this.f94991a.contains(treeWalkerTimeLogger)) {
            this.f94991a.remove(treeWalkerTimeLogger);
        }
    }
}
