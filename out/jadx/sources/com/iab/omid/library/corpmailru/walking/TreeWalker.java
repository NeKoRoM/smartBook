package com.iab.omid.library.corpmailru.walking;

import android.os.Handler;
import android.os.Looper;
import android.support.annotation.VisibleForTesting;
import android.view.View;
import com.iab.omid.library.corpmailru.p205c.C12734b;
import com.iab.omid.library.corpmailru.p205c.InterfaceC12733a;
import com.iab.omid.library.corpmailru.p206d.C12738b;
import com.iab.omid.library.corpmailru.p206d.C12740d;
import com.iab.omid.library.corpmailru.p206d.C12742f;
import com.iab.omid.library.corpmailru.walking.p208a.C12754c;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes12.dex */
public class TreeWalker implements InterfaceC12733a.a {

    /* JADX INFO: renamed from: a */
    private static TreeWalker f94864a = new TreeWalker();

    /* JADX INFO: renamed from: b */
    private static Handler f94865b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: c */
    private static Handler f94866c = null;

    /* JADX INFO: renamed from: j */
    private static final Runnable f94867j = new Runnable() { // from class: com.iab.omid.library.corpmailru.walking.TreeWalker.2
        @Override // java.lang.Runnable
        public void run() {
            TreeWalker.getInstance().m89846h();
        }
    };

    /* JADX INFO: renamed from: k */
    private static final Runnable f94868k = new Runnable() { // from class: com.iab.omid.library.corpmailru.walking.TreeWalker.3
        @Override // java.lang.Runnable
        public void run() {
            if (TreeWalker.f94866c != null) {
                TreeWalker.f94866c.post(TreeWalker.f94867j);
                TreeWalker.f94866c.postDelayed(TreeWalker.f94868k, 200L);
            }
        }
    };

    /* JADX INFO: renamed from: e */
    private int f94870e;

    /* JADX INFO: renamed from: i */
    private long f94874i;

    /* JADX INFO: renamed from: d */
    private List<TreeWalkerTimeLogger> f94869d = new ArrayList();

    /* JADX INFO: renamed from: g */
    private C12751a f94872g = new C12751a();

    /* JADX INFO: renamed from: f */
    private C12734b f94871f = new C12734b();

    /* JADX INFO: renamed from: h */
    private C12758b f94873h = new C12758b(new C12754c());

    /* JADX INFO: loaded from: classes9.dex */
    public interface TreeWalkerNanoTimeLogger extends TreeWalkerTimeLogger {
        void onTreeProcessedNano(int i3, long j3);
    }

    /* JADX INFO: loaded from: classes14.dex */
    public interface TreeWalkerTimeLogger {
        void onTreeProcessed(int i3, long j3);
    }

    /* JADX INFO: renamed from: a */
    private void m89837a(long j3) {
        if (this.f94869d.size() > 0) {
            for (TreeWalkerTimeLogger treeWalkerTimeLogger : this.f94869d) {
                treeWalkerTimeLogger.onTreeProcessed(this.f94870e, TimeUnit.NANOSECONDS.toMillis(j3));
                if (treeWalkerTimeLogger instanceof TreeWalkerNanoTimeLogger) {
                    ((TreeWalkerNanoTimeLogger) treeWalkerTimeLogger).onTreeProcessedNano(this.f94870e, j3);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m89838a(View view, InterfaceC12733a interfaceC12733a, JSONObject jSONObject, EnumC12759c enumC12759c) {
        interfaceC12733a.mo89763a(view, jSONObject, this, enumC12759c == EnumC12759c.PARENT_VIEW);
    }

    /* JADX INFO: renamed from: a */
    private void m89839a(String str, View view, JSONObject jSONObject) {
        InterfaceC12733a interfaceC12733aM89766b = this.f94871f.m89766b();
        String strM89859a = this.f94872g.m89859a(str);
        if (strM89859a != null) {
            JSONObject jSONObjectMo89762a = interfaceC12733aM89766b.mo89762a(view);
            C12738b.m89779a(jSONObjectMo89762a, str);
            C12738b.m89784b(jSONObjectMo89762a, strM89859a);
            C12738b.m89781a(jSONObject, jSONObjectMo89762a);
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m89840a(View view, JSONObject jSONObject) {
        String strM89858a = this.f94872g.m89858a(view);
        if (strM89858a == null) {
            return false;
        }
        C12738b.m89779a(jSONObject, strM89858a);
        this.f94872g.m89867e();
        return true;
    }

    /* JADX INFO: renamed from: b */
    private void m89841b(View view, JSONObject jSONObject) {
        C12751a.a aVarM89862b = this.f94872g.m89862b(view);
        if (aVarM89862b != null) {
            C12738b.m89778a(jSONObject, aVarM89862b);
        }
    }

    public static TreeWalker getInstance() {
        return f94864a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public void m89846h() {
        m89847i();
        m89854d();
        m89848j();
    }

    /* JADX INFO: renamed from: i */
    private void m89847i() {
        this.f94870e = 0;
        this.f94874i = C12740d.m89792a();
    }

    /* JADX INFO: renamed from: j */
    private void m89848j() {
        m89837a(C12740d.m89792a() - this.f94874i);
    }

    /* JADX INFO: renamed from: k */
    private void m89849k() {
        if (f94866c == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            f94866c = handler;
            handler.post(f94867j);
            f94866c.postDelayed(f94868k, 200L);
        }
    }

    /* JADX INFO: renamed from: l */
    private void m89850l() {
        Handler handler = f94866c;
        if (handler != null) {
            handler.removeCallbacks(f94868k);
            f94866c = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m89851a() {
        m89849k();
    }

    @Override // com.iab.omid.library.corpmailru.p205c.InterfaceC12733a.a
    /* JADX INFO: renamed from: a */
    public void mo89764a(View view, InterfaceC12733a interfaceC12733a, JSONObject jSONObject) {
        EnumC12759c enumC12759cM89864c;
        if (C12742f.m89809d(view) && (enumC12759cM89864c = this.f94872g.m89864c(view)) != EnumC12759c.UNDERLYING_VIEW) {
            JSONObject jSONObjectMo89762a = interfaceC12733a.mo89762a(view);
            C12738b.m89781a(jSONObject, jSONObjectMo89762a);
            if (!m89840a(view, jSONObjectMo89762a)) {
                m89841b(view, jSONObjectMo89762a);
                m89838a(view, interfaceC12733a, jSONObjectMo89762a, enumC12759cM89864c);
            }
            this.f94870e++;
        }
    }

    public void addTimeLogger(TreeWalkerTimeLogger treeWalkerTimeLogger) {
        if (this.f94869d.contains(treeWalkerTimeLogger)) {
            return;
        }
        this.f94869d.add(treeWalkerTimeLogger);
    }

    /* JADX INFO: renamed from: b */
    public void m89852b() {
        m89853c();
        this.f94869d.clear();
        f94865b.post(new Runnable() { // from class: com.iab.omid.library.corpmailru.walking.TreeWalker.1
            @Override // java.lang.Runnable
            public void run() {
                TreeWalker.this.f94873h.m89884a();
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public void m89853c() {
        m89850l();
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: d */
    public void m89854d() {
        this.f94872g.m89865c();
        long jM89792a = C12740d.m89792a();
        InterfaceC12733a interfaceC12733aM89765a = this.f94871f.m89765a();
        if (this.f94872g.m89863b().size() > 0) {
            for (String str : this.f94872g.m89863b()) {
                JSONObject jSONObjectMo89762a = interfaceC12733aM89765a.mo89762a(null);
                m89839a(str, this.f94872g.m89861b(str), jSONObjectMo89762a);
                C12738b.m89777a(jSONObjectMo89762a);
                HashSet<String> hashSet = new HashSet<>();
                hashSet.add(str);
                this.f94873h.m89886b(jSONObjectMo89762a, hashSet, jM89792a);
            }
        }
        if (this.f94872g.m89860a().size() > 0) {
            JSONObject jSONObjectMo89762a2 = interfaceC12733aM89765a.mo89762a(null);
            m89838a(null, interfaceC12733aM89765a, jSONObjectMo89762a2, EnumC12759c.PARENT_VIEW);
            C12738b.m89777a(jSONObjectMo89762a2);
            this.f94873h.m89885a(jSONObjectMo89762a2, this.f94872g.m89860a(), jM89792a);
        } else {
            this.f94873h.m89884a();
        }
        this.f94872g.m89866d();
    }

    public void removeTimeLogger(TreeWalkerTimeLogger treeWalkerTimeLogger) {
        if (this.f94869d.contains(treeWalkerTimeLogger)) {
            this.f94869d.remove(treeWalkerTimeLogger);
        }
    }
}
