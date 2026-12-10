package com.yandex.metrica.impl.p356ob;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.dd */
/* JADX INFO: loaded from: classes.dex */
public class C20590dd {

    /* JADX INFO: renamed from: n */
    @SuppressLint({"StaticFieldLeak"})
    private static volatile C20590dd f147186n;

    /* JADX INFO: renamed from: o */
    public static final long f147187o = TimeUnit.MINUTES.toMillis(1);

    /* JADX INFO: renamed from: p */
    private static final Object f147188p = new Object();

    /* JADX INFO: renamed from: q */
    public static final /* synthetic */ int f147189q = 0;

    /* JADX INFO: renamed from: c */
    @Nullable
    private C20355Uc f147192c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private C20262Qi f147193d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private C21049ud f147194e;

    /* JADX INFO: renamed from: f */
    @NonNull
    private c f147195f;

    /* JADX INFO: renamed from: g */
    private Runnable f147196g;

    /* JADX INFO: renamed from: h */
    @NonNull
    private final C21183zc f147197h;

    /* JADX INFO: renamed from: i */
    @NonNull
    private final C19877B8 f147198i;

    /* JADX INFO: renamed from: j */
    @NonNull
    private final C19852A8 f147199j;

    /* JADX INFO: renamed from: k */
    @NonNull
    private final C20807le f147200k;

    /* JADX INFO: renamed from: b */
    private boolean f147191b = false;

    /* JADX INFO: renamed from: l */
    private boolean f147201l = false;

    /* JADX INFO: renamed from: m */
    private final Object f147202m = new Object();

    /* JADX INFO: renamed from: a */
    @NonNull
    private final WeakHashMap<Object, Object> f147190a = new WeakHashMap<>();

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.dd$a */
    class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C20262Qi f147203a;

        a(C20262Qi c20262Qi) {
            this.f147203a = c20262Qi;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C20590dd.this.f147194e != null) {
                C20590dd.this.f147194e.m133107a(this.f147203a);
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.dd$b */
    /* JADX INFO: loaded from: classes11.dex */
    class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C20355Uc f147205a;

        b(C20355Uc c20355Uc) {
            this.f147205a = c20355Uc;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C20590dd.this.f147194e != null) {
                C20590dd.this.f147194e.m133108a(this.f147205a);
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.dd$c */
    /* JADX INFO: loaded from: classes3.dex */
    static class c {
        c() {
        }
    }

    @VisibleForTesting
    C20590dd(@NonNull Context context, @NonNull C20617ed c20617ed, @NonNull c cVar, @NonNull C20262Qi c20262Qi) {
        this.f147197h = new C21183zc(context, c20617ed.m132027a(), c20617ed.m132030d());
        this.f147198i = c20617ed.m132029c();
        this.f147199j = c20617ed.m132028b();
        this.f147200k = c20617ed.m132031e();
        this.f147195f = cVar;
        this.f147193d = c20262Qi;
    }

    /* JADX INFO: renamed from: a */
    public static C20590dd m131930a(Context context) {
        if (f147186n == null) {
            synchronized (f147188p) {
                try {
                    if (f147186n == null) {
                        Context applicationContext = context.getApplicationContext();
                        f147186n = new C20590dd(applicationContext, new C20617ed(applicationContext), new c(), new C20262Qi.b(applicationContext).m131124a());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f147186n;
    }

    /* JADX INFO: renamed from: b */
    private void m131932b() {
        if (this.f147201l) {
            if (!this.f147191b || this.f147190a.isEmpty()) {
                this.f147197h.f149374b.execute(new RunnableC20506ad(this));
                Runnable runnable = this.f147196g;
                if (runnable != null) {
                    this.f147197h.f149374b.m132897a(runnable);
                }
                this.f147201l = false;
                return;
            }
            return;
        }
        if (!this.f147191b || this.f147190a.isEmpty()) {
            return;
        }
        if (this.f147194e == null) {
            c cVar = this.f147195f;
            C21076vd c21076vd = new C21076vd(this.f147197h, this.f147198i, this.f147199j, this.f147193d, this.f147192c);
            cVar.getClass();
            this.f147194e = new C21049ud(c21076vd);
        }
        this.f147197h.f149374b.execute(new RunnableC20534bd(this));
        if (this.f147196g == null) {
            RunnableC20562cd runnableC20562cd = new RunnableC20562cd(this);
            this.f147196g = runnableC20562cd;
            this.f147197h.f149374b.m132898a(runnableC20562cd, f147187o);
        }
        this.f147197h.f149374b.execute(new RunnableC20480Zc(this));
        this.f147201l = true;
    }

    /* JADX INFO: renamed from: b */
    static void m131933b(C20590dd c20590dd) {
        c20590dd.f147197h.f149374b.m132898a(c20590dd.f147196g, f147187o);
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public Location m131934a() {
        C21049ud c21049ud = this.f147194e;
        if (c21049ud == null) {
            return null;
        }
        return c21049ud.m133109b();
    }

    @AnyThread
    /* JADX INFO: renamed from: a */
    public void m131935a(@NonNull C20262Qi c20262Qi, @Nullable C20355Uc c20355Uc) {
        synchronized (this.f147202m) {
            try {
                this.f147193d = c20262Qi;
                this.f147200k.m132576a(c20262Qi);
                this.f147197h.f149375c.m132113a(this.f147200k.m132575a());
                this.f147197h.f149374b.execute(new a(c20262Qi));
                if (!C20345U2.m131419a(this.f147192c, c20355Uc)) {
                    m131936a(c20355Uc);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @AnyThread
    /* JADX INFO: renamed from: a */
    public void m131936a(@Nullable C20355Uc c20355Uc) {
        synchronized (this.f147202m) {
            this.f147192c = c20355Uc;
        }
        this.f147197h.f149374b.execute(new b(c20355Uc));
    }

    /* JADX INFO: renamed from: a */
    public void m131937a(@Nullable Object obj) {
        synchronized (this.f147202m) {
            this.f147190a.put(obj, null);
            m131932b();
        }
    }

    @AnyThread
    /* JADX INFO: renamed from: a */
    public void m131938a(boolean z2) {
        synchronized (this.f147202m) {
            try {
                if (this.f147191b != z2) {
                    this.f147191b = z2;
                    this.f147200k.m132577a(z2);
                    this.f147197h.f149375c.m132113a(this.f147200k.m132575a());
                    m131932b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m131939b(@Nullable Object obj) {
        synchronized (this.f147202m) {
            this.f147190a.remove(obj);
            m131932b();
        }
    }
}
