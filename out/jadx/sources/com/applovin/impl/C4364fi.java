package com.applovin.impl;

import androidx.privacysandbox.ads.adservices.adid.ExecutorC3173e;
import com.applovin.impl.sdk.C5018j;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.applovin.impl.fi */
/* JADX INFO: loaded from: classes5.dex */
public final class C4364fi {

    /* JADX INFO: renamed from: h */
    public static final Executor f54451h = new Executor() { // from class: com.applovin.impl.ex
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            AppLovinSdkUtils.runOnUiThread(runnable);
        }
    };

    /* JADX INFO: renamed from: i */
    public static final Executor f54452i = new ExecutorC3173e();

    /* JADX INFO: renamed from: b */
    private final String f54454b;

    /* JADX INFO: renamed from: f */
    private volatile Object f54458f;

    /* JADX INFO: renamed from: g */
    private volatile Object f54459g;

    /* JADX INFO: renamed from: a */
    private final Object f54453a = new Object();

    /* JADX INFO: renamed from: c */
    private final List f54455c = new ArrayList();

    /* JADX INFO: renamed from: d */
    private volatile boolean f54456d = false;

    /* JADX INFO: renamed from: e */
    private volatile boolean f54457e = false;

    /* JADX INFO: renamed from: com.applovin.impl.fi$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo48044a(Object obj);
    }

    /* JADX INFO: renamed from: com.applovin.impl.fi$b */
    /* JADX INFO: loaded from: classes11.dex */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo47028a(boolean z2, Object obj, Object obj2);
    }

    public C4364fi(String str) {
        this.f54454b = str;
    }

    /* JADX INFO: renamed from: a */
    public static C4364fi m48023a(String str, Object obj) {
        return new C4364fi(str).m48040b(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m48024a(a aVar, boolean z2, Object obj, Object obj2) {
        if (z2) {
            return;
        }
        aVar.mo48044a(obj2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m48025a(b bVar) {
        try {
            bVar.mo47028a(this.f54457e, this.f54458f, this.f54459g);
        } catch (Throwable th) {
            m48027a(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m48026a(Runnable runnable, boolean z2, Object obj, Object obj2) {
        if (z2) {
            runnable.run();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m48027a(Throwable th) {
        AbstractC4822p6.m50637a(th);
        C5018j c5018j = C5018j.f58287u0;
        if (c5018j != null) {
            c5018j.m51997D().m49517a("Promise", "PromiseCallback: " + m48041b(), th);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m48028a(boolean z2, Object obj, Object obj2) {
        synchronized (this.f54453a) {
            try {
                if (this.f54456d) {
                    return;
                }
                this.f54458f = obj;
                this.f54459g = obj2;
                this.f54457e = z2;
                this.f54456d = true;
                Iterator it = this.f54455c.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                this.f54455c.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m48030b(Executor executor, final b bVar) {
        try {
            executor.execute(new Runnable() { // from class: com.applovin.impl.ax
                @Override // java.lang.Runnable
                public final void run() {
                    this.f53205b.m48025a(bVar);
                }
            });
        } catch (Throwable th) {
            m48027a(th);
        }
    }

    /* JADX INFO: renamed from: c */
    private Runnable m48031c(final Executor executor, final b bVar) {
        return new Runnable() { // from class: com.applovin.impl.bx
            @Override // java.lang.Runnable
            public final void run() {
                this.f53496b.m48030b(executor, bVar);
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public C4364fi m48035a(Object obj) {
        m48028a(false, null, obj);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public Object m48036a() {
        AbstractC4822p6.m50641a(m48043d());
        return this.f54459g;
    }

    /* JADX INFO: renamed from: a */
    public void m48037a(Executor executor, final a aVar) {
        m48038a(executor, new b() { // from class: com.applovin.impl.dx
            @Override // com.applovin.impl.C4364fi.b
            /* JADX INFO: renamed from: a */
            public final void mo47028a(boolean z2, Object obj, Object obj2) {
                C4364fi.m48024a(aVar, z2, obj, obj2);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m48038a(Executor executor, b bVar) {
        Runnable runnableM48031c = m48031c(executor, bVar);
        synchronized (this.f54453a) {
            try {
                if (this.f54456d) {
                    runnableM48031c.run();
                } else {
                    this.f54455c.add(runnableM48031c);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m48039a(Executor executor, final Runnable runnable) {
        m48038a(executor, new b() { // from class: com.applovin.impl.cx
            @Override // com.applovin.impl.C4364fi.b
            /* JADX INFO: renamed from: a */
            public final void mo47028a(boolean z2, Object obj, Object obj2) {
                C4364fi.m48026a(runnable, z2, obj, obj2);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public C4364fi m48040b(Object obj) {
        m48028a(true, obj, null);
        return this;
    }

    /* JADX INFO: renamed from: b */
    public String m48041b() {
        String str = this.f54454b;
        return str != null ? str : super.toString();
    }

    /* JADX INFO: renamed from: c */
    public boolean m48042c() {
        return this.f54456d;
    }

    /* JADX INFO: renamed from: d */
    public boolean m48043d() {
        return this.f54456d && !this.f54457e;
    }

    public String toString() {
        String str;
        if (!this.f54456d) {
            str = "Waiting";
        } else if (this.f54457e) {
            str = "Success -> " + this.f54458f;
        } else {
            str = "Failed -> " + this.f54459g;
        }
        return "Promise(" + m48041b() + ": " + str + ")";
    }
}
