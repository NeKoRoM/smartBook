package com.iab.omid.library.bytedance2.walking;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.annotation.VisibleForTesting;
import com.iab.omid.library.bytedance2.adsession.C12673a;
import com.iab.omid.library.bytedance2.internal.C12683c;
import com.iab.omid.library.bytedance2.processor.C12690b;
import com.iab.omid.library.bytedance2.processor.InterfaceC12689a;
import com.iab.omid.library.bytedance2.utils.C12698c;
import com.iab.omid.library.bytedance2.utils.C12701f;
import com.iab.omid.library.bytedance2.utils.C12703h;
import com.iab.omid.library.bytedance2.walking.async.C12710c;
import com.iab.omid.library.bytedance2.weakreference.C12716a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class TreeWalker implements InterfaceC12689a.a {

    /* JADX INFO: renamed from: i */
    private static TreeWalker f94748i = new TreeWalker();

    /* JADX INFO: renamed from: j */
    private static Handler f94749j = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: k */
    private static Handler f94750k = null;

    /* JADX INFO: renamed from: l */
    private static final Runnable f94751l = new RunnableC12705b();

    /* JADX INFO: renamed from: m */
    private static final Runnable f94752m = new RunnableC12706c();

    /* JADX INFO: renamed from: b */
    private int f94754b;

    /* JADX INFO: renamed from: h */
    private long f94760h;

    /* JADX INFO: renamed from: a */
    private List<TreeWalkerTimeLogger> f94753a = new ArrayList();

    /* JADX INFO: renamed from: c */
    private boolean f94755c = false;

    /* JADX INFO: renamed from: d */
    private final List<C12716a> f94756d = new ArrayList();

    /* JADX INFO: renamed from: f */
    private C12707a f94758f = new C12707a();

    /* JADX INFO: renamed from: e */
    private C12690b f94757e = new C12690b();

    /* JADX INFO: renamed from: g */
    private C12714b f94759g = new C12714b(new C12710c());

    public interface TreeWalkerNanoTimeLogger extends TreeWalkerTimeLogger {
        void onTreeProcessedNano(int i3, long j3);
    }

    /* JADX INFO: loaded from: classes4.dex */
    public interface TreeWalkerTimeLogger {
        void onTreeProcessed(int i3, long j3);
    }

    /* JADX INFO: renamed from: com.iab.omid.library.bytedance2.walking.TreeWalker$a */
    /* JADX INFO: loaded from: classes4.dex */
    class RunnableC12704a implements Runnable {
        RunnableC12704a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TreeWalker.this.f94759g.m89676b();
        }
    }

    /* JADX INFO: renamed from: com.iab.omid.library.bytedance2.walking.TreeWalker$b */
    class RunnableC12705b implements Runnable {
        RunnableC12705b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TreeWalker.getInstance().m89639l();
        }
    }

    /* JADX INFO: renamed from: com.iab.omid.library.bytedance2.walking.TreeWalker$c */
    /* JADX INFO: loaded from: classes6.dex */
    class RunnableC12706c implements Runnable {
        RunnableC12706c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TreeWalker.f94750k != null) {
                TreeWalker.f94750k.post(TreeWalker.f94751l);
                TreeWalker.f94750k.postDelayed(TreeWalker.f94752m, 200L);
            }
        }
    }

    TreeWalker() {
    }

    /* JADX INFO: renamed from: a */
    private void m89627a(long j3) {
        if (this.f94753a.size() > 0) {
            for (TreeWalkerTimeLogger treeWalkerTimeLogger : this.f94753a) {
                treeWalkerTimeLogger.onTreeProcessed(this.f94754b, TimeUnit.NANOSECONDS.toMillis(j3));
                if (treeWalkerTimeLogger instanceof TreeWalkerNanoTimeLogger) {
                    ((TreeWalkerNanoTimeLogger) treeWalkerTimeLogger).onTreeProcessedNano(this.f94754b, j3);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m89628a(View view, InterfaceC12689a interfaceC12689a, JSONObject jSONObject, EnumC12715c enumC12715c, boolean z2) {
        interfaceC12689a.mo89540a(view, jSONObject, this, enumC12715c == EnumC12715c.PARENT_VIEW, z2);
    }

    /* JADX INFO: renamed from: a */
    private void m89629a(String str, View view, JSONObject jSONObject) {
        InterfaceC12689a interfaceC12689aM89543b = this.f94757e.m89543b();
        String strM89650b = this.f94758f.m89650b(str);
        if (strM89650b != null) {
            JSONObject jSONObjectMo89539a = interfaceC12689aM89543b.mo89539a(view);
            C12698c.m89586a(jSONObjectMo89539a, str);
            C12698c.m89592b(jSONObjectMo89539a, strM89650b);
            C12698c.m89588a(jSONObject, jSONObjectMo89539a);
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m89630a(View view, JSONObject jSONObject) {
        C12707a.a aVarM89652c = this.f94758f.m89652c(view);
        if (aVarM89652c == null) {
            return false;
        }
        C12698c.m89584a(jSONObject, aVarM89652c);
        return true;
    }

    /* JADX INFO: renamed from: b */
    private boolean m89633b(View view, JSONObject jSONObject) {
        String strM89654d = this.f94758f.m89654d(view);
        if (strM89654d == null) {
            return false;
        }
        C12698c.m89586a(jSONObject, strM89654d);
        C12698c.m89585a(jSONObject, Boolean.valueOf(this.f94758f.m89658f(view)));
        this.f94758f.m89655d();
        return true;
    }

    /* JADX INFO: renamed from: d */
    private void m89635d() {
        m89627a(C12701f.m89605b() - this.f94760h);
    }

    /* JADX INFO: renamed from: e */
    private void m89636e() {
        this.f94754b = 0;
        this.f94756d.clear();
        this.f94755c = false;
        Iterator<C12673a> it = C12683c.m89493c().m89494a().iterator();
        while (it.hasNext()) {
            if (it.next().m89454e()) {
                this.f94755c = true;
                break;
            }
        }
        this.f94760h = C12701f.m89605b();
    }

    public static TreeWalker getInstance() {
        return f94748i;
    }

    /* JADX INFO: renamed from: i */
    private void m89637i() {
        if (f94750k == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            f94750k = handler;
            handler.post(f94751l);
            f94750k.postDelayed(f94752m, 200L);
        }
    }

    /* JADX INFO: renamed from: k */
    private void m89638k() {
        Handler handler = f94750k;
        if (handler != null) {
            handler.removeCallbacks(f94752m);
            f94750k = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public void m89639l() {
        m89636e();
        m89640f();
        m89635d();
    }

    @Override // com.iab.omid.library.bytedance2.processor.InterfaceC12689a.a
    /* JADX INFO: renamed from: a */
    public void mo89541a(View view, InterfaceC12689a interfaceC12689a, JSONObject jSONObject, boolean z2) {
        EnumC12715c enumC12715cM89656e;
        if (C12703h.m89623d(view) && (enumC12715cM89656e = this.f94758f.m89656e(view)) != EnumC12715c.UNDERLYING_VIEW) {
            JSONObject jSONObjectMo89539a = interfaceC12689a.mo89539a(view);
            C12698c.m89588a(jSONObject, jSONObjectMo89539a);
            if (!m89633b(view, jSONObjectMo89539a)) {
                boolean z3 = z2 || m89630a(view, jSONObjectMo89539a);
                if (this.f94755c && enumC12715cM89656e == EnumC12715c.OBSTRUCTION_VIEW && !z3) {
                    this.f94756d.add(new C12716a(view));
                }
                m89628a(view, interfaceC12689a, jSONObjectMo89539a, enumC12715cM89656e, z3);
            }
            this.f94754b++;
        }
    }

    public void addTimeLogger(TreeWalkerTimeLogger treeWalkerTimeLogger) {
        if (this.f94753a.contains(treeWalkerTimeLogger)) {
            return;
        }
        this.f94753a.add(treeWalkerTimeLogger);
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: f */
    void m89640f() {
        this.f94758f.m89657e();
        long jM89605b = C12701f.m89605b();
        InterfaceC12689a interfaceC12689aM89542a = this.f94757e.m89542a();
        if (this.f94758f.m89651b().size() > 0) {
            for (String str : this.f94758f.m89651b()) {
                JSONObject jSONObjectMo89539a = interfaceC12689aM89542a.mo89539a(null);
                m89629a(str, this.f94758f.m89648a(str), jSONObjectMo89539a);
                C12698c.m89591b(jSONObjectMo89539a);
                HashSet<String> hashSet = new HashSet<>();
                hashSet.add(str);
                this.f94759g.m89675a(jSONObjectMo89539a, hashSet, jM89605b);
            }
        }
        if (this.f94758f.m89653c().size() > 0) {
            JSONObject jSONObjectMo89539a2 = interfaceC12689aM89542a.mo89539a(null);
            m89628a(null, interfaceC12689aM89542a, jSONObjectMo89539a2, EnumC12715c.PARENT_VIEW, false);
            C12698c.m89591b(jSONObjectMo89539a2);
            this.f94759g.m89677b(jSONObjectMo89539a2, this.f94758f.m89653c(), jM89605b);
            if (this.f94755c) {
                Iterator<C12673a> it = C12683c.m89493c().m89494a().iterator();
                while (it.hasNext()) {
                    it.next().m89450a(this.f94756d);
                }
            }
        } else {
            this.f94759g.m89676b();
        }
        this.f94758f.m89649a();
    }

    /* JADX INFO: renamed from: g */
    public void m89641g() {
        m89638k();
    }

    /* JADX INFO: renamed from: h */
    public void m89642h() {
        m89637i();
    }

    /* JADX INFO: renamed from: j */
    public void m89643j() {
        m89641g();
        this.f94753a.clear();
        f94749j.post(new RunnableC12704a());
    }

    public void removeTimeLogger(TreeWalkerTimeLogger treeWalkerTimeLogger) {
        if (this.f94753a.contains(treeWalkerTimeLogger)) {
            this.f94753a.remove(treeWalkerTimeLogger);
        }
    }
}
