package com.iab.omid.library.unity3d.walking;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.annotation.VisibleForTesting;
import com.iab.omid.library.unity3d.adsession.C12858a;
import com.iab.omid.library.unity3d.internal.C12868c;
import com.iab.omid.library.unity3d.processor.C12875b;
import com.iab.omid.library.unity3d.processor.InterfaceC12874a;
import com.iab.omid.library.unity3d.utils.C12883c;
import com.iab.omid.library.unity3d.utils.C12886f;
import com.iab.omid.library.unity3d.utils.C12888h;
import com.iab.omid.library.unity3d.walking.async.C12895c;
import com.iab.omid.library.unity3d.weakreference.C12901a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class TreeWalker implements InterfaceC12874a.a {

    /* JADX INFO: renamed from: i */
    private static TreeWalker f95249i = new TreeWalker();

    /* JADX INFO: renamed from: j */
    private static Handler f95250j = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: k */
    private static Handler f95251k = null;

    /* JADX INFO: renamed from: l */
    private static final Runnable f95252l = new RunnableC12890b();

    /* JADX INFO: renamed from: m */
    private static final Runnable f95253m = new RunnableC12891c();

    /* JADX INFO: renamed from: b */
    private int f95255b;

    /* JADX INFO: renamed from: h */
    private long f95261h;

    /* JADX INFO: renamed from: a */
    private List<TreeWalkerTimeLogger> f95254a = new ArrayList();

    /* JADX INFO: renamed from: c */
    private boolean f95256c = false;

    /* JADX INFO: renamed from: d */
    private final List<C12901a> f95257d = new ArrayList();

    /* JADX INFO: renamed from: f */
    private C12892a f95259f = new C12892a();

    /* JADX INFO: renamed from: e */
    private C12875b f95258e = new C12875b();

    /* JADX INFO: renamed from: g */
    private C12899b f95260g = new C12899b(new C12895c());

    /* JADX INFO: loaded from: classes4.dex */
    public interface TreeWalkerNanoTimeLogger extends TreeWalkerTimeLogger {
        void onTreeProcessedNano(int i3, long j3);
    }

    /* JADX INFO: loaded from: classes2.dex */
    public interface TreeWalkerTimeLogger {
        void onTreeProcessed(int i3, long j3);
    }

    /* JADX INFO: renamed from: com.iab.omid.library.unity3d.walking.TreeWalker$a */
    /* JADX INFO: loaded from: classes7.dex */
    class RunnableC12889a implements Runnable {
        RunnableC12889a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TreeWalker.this.f95260g.m90607b();
        }
    }

    /* JADX INFO: renamed from: com.iab.omid.library.unity3d.walking.TreeWalker$b */
    /* JADX INFO: loaded from: classes2.dex */
    class RunnableC12890b implements Runnable {
        RunnableC12890b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TreeWalker.getInstance().m90570l();
        }
    }

    /* JADX INFO: renamed from: com.iab.omid.library.unity3d.walking.TreeWalker$c */
    /* JADX INFO: loaded from: classes4.dex */
    class RunnableC12891c implements Runnable {
        RunnableC12891c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TreeWalker.f95251k != null) {
                TreeWalker.f95251k.post(TreeWalker.f95252l);
                TreeWalker.f95251k.postDelayed(TreeWalker.f95253m, 200L);
            }
        }
    }

    TreeWalker() {
    }

    /* JADX INFO: renamed from: a */
    private void m90558a(long j3) {
        if (this.f95254a.size() > 0) {
            for (TreeWalkerTimeLogger treeWalkerTimeLogger : this.f95254a) {
                treeWalkerTimeLogger.onTreeProcessed(this.f95255b, TimeUnit.NANOSECONDS.toMillis(j3));
                if (treeWalkerTimeLogger instanceof TreeWalkerNanoTimeLogger) {
                    ((TreeWalkerNanoTimeLogger) treeWalkerTimeLogger).onTreeProcessedNano(this.f95255b, j3);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m90559a(View view, InterfaceC12874a interfaceC12874a, JSONObject jSONObject, EnumC12900c enumC12900c, boolean z2) {
        interfaceC12874a.mo90471a(view, jSONObject, this, enumC12900c == EnumC12900c.PARENT_VIEW, z2);
    }

    /* JADX INFO: renamed from: a */
    private void m90560a(String str, View view, JSONObject jSONObject) {
        InterfaceC12874a interfaceC12874aM90474b = this.f95258e.m90474b();
        String strM90581b = this.f95259f.m90581b(str);
        if (strM90581b != null) {
            JSONObject jSONObjectMo90470a = interfaceC12874aM90474b.mo90470a(view);
            C12883c.m90517a(jSONObjectMo90470a, str);
            C12883c.m90523b(jSONObjectMo90470a, strM90581b);
            C12883c.m90519a(jSONObject, jSONObjectMo90470a);
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m90561a(View view, JSONObject jSONObject) {
        C12892a.a aVarM90583c = this.f95259f.m90583c(view);
        if (aVarM90583c == null) {
            return false;
        }
        C12883c.m90515a(jSONObject, aVarM90583c);
        return true;
    }

    /* JADX INFO: renamed from: b */
    private boolean m90564b(View view, JSONObject jSONObject) {
        String strM90585d = this.f95259f.m90585d(view);
        if (strM90585d == null) {
            return false;
        }
        C12883c.m90517a(jSONObject, strM90585d);
        C12883c.m90516a(jSONObject, Boolean.valueOf(this.f95259f.m90589f(view)));
        this.f95259f.m90586d();
        return true;
    }

    /* JADX INFO: renamed from: d */
    private void m90566d() {
        m90558a(C12886f.m90536b() - this.f95261h);
    }

    /* JADX INFO: renamed from: e */
    private void m90567e() {
        this.f95255b = 0;
        this.f95257d.clear();
        this.f95256c = false;
        Iterator<C12858a> it = C12868c.m90425c().m90426a().iterator();
        while (it.hasNext()) {
            if (it.next().m90386e()) {
                this.f95256c = true;
                break;
            }
        }
        this.f95261h = C12886f.m90536b();
    }

    public static TreeWalker getInstance() {
        return f95249i;
    }

    /* JADX INFO: renamed from: i */
    private void m90568i() {
        if (f95251k == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            f95251k = handler;
            handler.post(f95252l);
            f95251k.postDelayed(f95253m, 200L);
        }
    }

    /* JADX INFO: renamed from: k */
    private void m90569k() {
        Handler handler = f95251k;
        if (handler != null) {
            handler.removeCallbacks(f95253m);
            f95251k = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public void m90570l() {
        m90567e();
        m90571f();
        m90566d();
    }

    @Override // com.iab.omid.library.unity3d.processor.InterfaceC12874a.a
    /* JADX INFO: renamed from: a */
    public void mo90472a(View view, InterfaceC12874a interfaceC12874a, JSONObject jSONObject, boolean z2) {
        EnumC12900c enumC12900cM90587e;
        if (C12888h.m90554d(view) && (enumC12900cM90587e = this.f95259f.m90587e(view)) != EnumC12900c.UNDERLYING_VIEW) {
            JSONObject jSONObjectMo90470a = interfaceC12874a.mo90470a(view);
            C12883c.m90519a(jSONObject, jSONObjectMo90470a);
            if (!m90564b(view, jSONObjectMo90470a)) {
                boolean z3 = z2 || m90561a(view, jSONObjectMo90470a);
                if (this.f95256c && enumC12900cM90587e == EnumC12900c.OBSTRUCTION_VIEW && !z3) {
                    this.f95257d.add(new C12901a(view));
                }
                m90559a(view, interfaceC12874a, jSONObjectMo90470a, enumC12900cM90587e, z3);
            }
            this.f95255b++;
        }
    }

    public void addTimeLogger(TreeWalkerTimeLogger treeWalkerTimeLogger) {
        if (this.f95254a.contains(treeWalkerTimeLogger)) {
            return;
        }
        this.f95254a.add(treeWalkerTimeLogger);
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: f */
    void m90571f() {
        this.f95259f.m90588e();
        long jM90536b = C12886f.m90536b();
        InterfaceC12874a interfaceC12874aM90473a = this.f95258e.m90473a();
        if (this.f95259f.m90582b().size() > 0) {
            for (String str : this.f95259f.m90582b()) {
                JSONObject jSONObjectMo90470a = interfaceC12874aM90473a.mo90470a(null);
                m90560a(str, this.f95259f.m90579a(str), jSONObjectMo90470a);
                C12883c.m90522b(jSONObjectMo90470a);
                HashSet<String> hashSet = new HashSet<>();
                hashSet.add(str);
                this.f95260g.m90606a(jSONObjectMo90470a, hashSet, jM90536b);
            }
        }
        if (this.f95259f.m90584c().size() > 0) {
            JSONObject jSONObjectMo90470a2 = interfaceC12874aM90473a.mo90470a(null);
            m90559a(null, interfaceC12874aM90473a, jSONObjectMo90470a2, EnumC12900c.PARENT_VIEW, false);
            C12883c.m90522b(jSONObjectMo90470a2);
            this.f95260g.m90608b(jSONObjectMo90470a2, this.f95259f.m90584c(), jM90536b);
            if (this.f95256c) {
                Iterator<C12858a> it = C12868c.m90425c().m90426a().iterator();
                while (it.hasNext()) {
                    it.next().m90382a(this.f95257d);
                }
            }
        } else {
            this.f95260g.m90607b();
        }
        this.f95259f.m90580a();
    }

    /* JADX INFO: renamed from: g */
    public void m90572g() {
        m90569k();
    }

    /* JADX INFO: renamed from: h */
    public void m90573h() {
        m90568i();
    }

    /* JADX INFO: renamed from: j */
    public void m90574j() {
        m90572g();
        this.f95254a.clear();
        f95250j.post(new RunnableC12889a());
    }

    public void removeTimeLogger(TreeWalkerTimeLogger treeWalkerTimeLogger) {
        if (this.f95254a.contains(treeWalkerTimeLogger)) {
            this.f95254a.remove(treeWalkerTimeLogger);
        }
    }
}
