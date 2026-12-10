package com.p346my.tracker.obfuscated;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.my.tracker.obfuscated.a */
/* JADX INFO: loaded from: classes10.dex */
public final class C18151a {

    /* JADX INFO: renamed from: d */
    final C18226p f129714d;

    /* JADX INFO: renamed from: e */
    final C18153a1 f129715e;

    /* JADX INFO: renamed from: f */
    final C18262w0 f129716f;

    /* JADX INFO: renamed from: g */
    final Application f129717g;

    /* JADX INFO: renamed from: a */
    final Map<Activity, Boolean> f129711a = new WeakHashMap();

    /* JADX INFO: renamed from: b */
    final Handler f129712b = C18181g.f129834a;

    /* JADX INFO: renamed from: c */
    final AtomicBoolean f129713c = new AtomicBoolean();

    /* JADX INFO: renamed from: k */
    long f129721k = 0;

    /* JADX INFO: renamed from: l */
    long f129722l = 0;

    /* JADX INFO: renamed from: h */
    final Runnable f129718h = new Runnable() { // from class: com.my.tracker.obfuscated.d1
        @Override // java.lang.Runnable
        public final void run() {
            this.f129797b.m118426b();
        }
    };

    /* JADX INFO: renamed from: i */
    final Runnable f129719i = new Runnable() { // from class: com.my.tracker.obfuscated.e1
        @Override // java.lang.Runnable
        public final void run() {
            this.f129805b.m118428c();
        }
    };

    /* JADX INFO: renamed from: j */
    final Runnable f129720j = new Runnable() { // from class: com.my.tracker.obfuscated.f1
        @Override // java.lang.Runnable
        public final void run() {
            this.f129822b.m118430d();
        }
    };

    /* JADX INFO: renamed from: com.my.tracker.obfuscated.a$b */
    /* JADX INFO: loaded from: classes5.dex */
    private final class b implements Application.ActivityLifecycleCallbacks {
        private b() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            C18151a.this.m118424a(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            C18151a.this.m118435c(activity);
        }
    }

    private C18151a(C18226p c18226p, C18153a1 c18153a1, C18262w0 c18262w0, Application application) {
        this.f129714d = c18226p;
        this.f129715e = c18153a1;
        this.f129716f = c18262w0;
        this.f129717g = application;
    }

    /* JADX INFO: renamed from: a */
    public static C18151a m118423a(C18226p c18226p, C18153a1 c18153a1, C18262w0 c18262w0, Application application) {
        return new C18151a(c18226p, c18153a1, c18262w0, application);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m118426b() {
        if (this.f129713c.get()) {
            m118438f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public /* synthetic */ void m118428c() {
        m118433a(C18272y0.m119105a(this.f129715e.m118466e()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public /* synthetic */ void m118430d() {
        C18237r0.m118877a(this.f129717g).m118892d(C18272y0.m119106b(this.f129721k));
    }

    /* JADX INFO: renamed from: a */
    public void m118432a() {
        this.f129717g.registerActivityLifecycleCallbacks(new b());
    }

    /* JADX INFO: renamed from: a */
    void m118433a(long j3) {
        this.f129712b.removeCallbacks(this.f129718h);
        this.f129713c.set(true);
        this.f129712b.postDelayed(this.f129718h, j3);
        this.f129722l = System.currentTimeMillis() + j3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void m118424a(Activity activity) {
        if (this.f129711a.put(activity, Boolean.TRUE) != null || this.f129711a.size() > 1) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f129721k >= C18272y0.m119105a(this.f129715e.m118472i())) {
            this.f129716f.m119098c();
            if (this.f129715e.m118479p()) {
                this.f129714d.m118850e();
                m118433a(C18272y0.m119105a(this.f129715e.m118466e()));
                return;
            }
        }
        long j3 = this.f129722l - jCurrentTimeMillis;
        if (j3 > 0) {
            m118433a(j3);
        } else {
            m118438f();
        }
    }

    /* JADX INFO: renamed from: c */
    void m118435c(Activity activity) {
        if (this.f129711a.remove(activity) == null || !this.f129711a.isEmpty()) {
            return;
        }
        this.f129713c.set(false);
        this.f129712b.removeCallbacks(this.f129718h);
        this.f129721k = System.currentTimeMillis();
        C18181g.m118569a(this.f129720j);
    }

    /* JADX INFO: renamed from: d */
    public void m118436d(final Activity activity) {
        C18181g.m118571c(new Runnable() { // from class: com.my.tracker.obfuscated.c1
            @Override // java.lang.Runnable
            public final void run() {
                this.f129776b.m118424a(activity);
            }
        });
    }

    /* JADX INFO: renamed from: e */
    public void m118437e() {
        if (this.f129713c.get()) {
            C18181g.m118571c(this.f129719i);
        }
    }

    /* JADX INFO: renamed from: f */
    void m118438f() {
        C18276z0.m119114a("ActivityHandler: timer tick for buffering period");
        this.f129714d.m118816a();
        m118437e();
    }
}
