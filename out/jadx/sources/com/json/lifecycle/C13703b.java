package com.json.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.json.EnumC13628jj;
import com.json.InterfaceC13592ij;
import com.json.environment.thread.IronSourceThreadManager;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.ironsource.lifecycle.b */
/* JADX INFO: loaded from: classes8.dex */
public class C13703b implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: m */
    private static final C13703b f101114m = new C13703b();

    /* JADX INFO: renamed from: n */
    private static AtomicBoolean f101115n = new AtomicBoolean(false);

    /* JADX INFO: renamed from: o */
    static final long f101116o = 700;

    /* JADX INFO: renamed from: a */
    private int f101117a = 0;

    /* JADX INFO: renamed from: b */
    private int f101118b = 0;

    /* JADX INFO: renamed from: c */
    private boolean f101119c = true;

    /* JADX INFO: renamed from: d */
    private boolean f101120d = true;

    /* JADX INFO: renamed from: e */
    private EnumC13628jj f101121e = EnumC13628jj.NONE;

    /* JADX INFO: renamed from: f */
    private final List<InterfaceC13592ij> f101122f = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: g */
    private final Runnable f101123g = new Runnable() { // from class: com.ironsource.lifecycle.c
        @Override // java.lang.Runnable
        public final void run() {
            this.f101130b.m95890f();
        }
    };

    /* JADX INFO: renamed from: h */
    private final Runnable f101124h = new Runnable() { // from class: com.ironsource.lifecycle.d
        @Override // java.lang.Runnable
        public final void run() {
            this.f101131b.m95891g();
        }
    };

    /* JADX INFO: renamed from: i */
    private final Runnable f101125i = new Runnable() { // from class: com.ironsource.lifecycle.e
        @Override // java.lang.Runnable
        public final void run() {
            this.f101132b.m95892h();
        }
    };

    /* JADX INFO: renamed from: j */
    private final Runnable f101126j = new Runnable() { // from class: com.ironsource.lifecycle.f
        @Override // java.lang.Runnable
        public final void run() {
            this.f101133b.m95893i();
        }
    };

    /* JADX INFO: renamed from: k */
    private final Runnable f101127k = new Runnable() { // from class: com.ironsource.lifecycle.g
        @Override // java.lang.Runnable
        public final void run() {
            this.f101134b.m95894j();
        }
    };

    /* JADX INFO: renamed from: l */
    private final FragmentC13702a.a f101128l = new a();

    /* JADX INFO: renamed from: com.ironsource.lifecycle.b$a */
    /* JADX INFO: loaded from: classes7.dex */
    class a implements FragmentC13702a.a {
        a() {
        }

        @Override // com.json.lifecycle.FragmentC13702a.a
        /* JADX INFO: renamed from: a */
        public void mo95880a(Activity activity) {
            C13703b.this.m95901c(activity);
        }

        @Override // com.json.lifecycle.FragmentC13702a.a
        /* JADX INFO: renamed from: b */
        public void mo95881b(Activity activity) {
        }

        @Override // com.json.lifecycle.FragmentC13702a.a
        public void onResume(Activity activity) {
            C13703b.this.m95898b(activity);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m95882a() {
        if (this.f101118b == 0) {
            this.f101119c = true;
            IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(this.f101124h);
            this.f101121e = EnumC13628jj.PAUSED;
        }
    }

    /* JADX INFO: renamed from: b */
    private void m95884b() {
        if (this.f101117a == 0 && this.f101119c) {
            IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(this.f101125i);
            this.f101120d = true;
            this.f101121e = EnumC13628jj.STOPPED;
        }
    }

    /* JADX INFO: renamed from: d */
    public static C13703b m95887d() {
        return f101114m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public /* synthetic */ void m95890f() {
        m95882a();
        m95884b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public /* synthetic */ void m95891g() {
        Iterator<InterfaceC13592ij> it = this.f101122f.iterator();
        while (it.hasNext()) {
            it.next().mo95364d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public /* synthetic */ void m95892h() {
        Iterator<InterfaceC13592ij> it = this.f101122f.iterator();
        while (it.hasNext()) {
            it.next().mo95362b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public /* synthetic */ void m95893i() {
        Iterator<InterfaceC13592ij> it = this.f101122f.iterator();
        while (it.hasNext()) {
            it.next().mo95361a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public /* synthetic */ void m95894j() {
        Iterator<InterfaceC13592ij> it = this.f101122f.iterator();
        while (it.hasNext()) {
            it.next().mo95363c();
        }
    }

    /* JADX INFO: renamed from: a */
    void m95895a(Activity activity) {
        int i3 = this.f101118b - 1;
        this.f101118b = i3;
        if (i3 == 0) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(this.f101123g, f101116o);
        }
    }

    /* JADX INFO: renamed from: a */
    void m95896a(Context context) {
        Application application;
        if (!f101115n.compareAndSet(false, true) || (application = (Application) context.getApplicationContext()) == null) {
            return;
        }
        application.registerActivityLifecycleCallbacks(this);
    }

    /* JADX INFO: renamed from: a */
    public void m95897a(InterfaceC13592ij interfaceC13592ij) {
        if (!IronsourceLifecycleProvider.m95873a() || interfaceC13592ij == null || this.f101122f.contains(interfaceC13592ij)) {
            return;
        }
        this.f101122f.add(interfaceC13592ij);
    }

    /* JADX INFO: renamed from: b */
    void m95898b(Activity activity) {
        int i3 = this.f101118b + 1;
        this.f101118b = i3;
        if (i3 == 1) {
            if (!this.f101119c) {
                IronSourceThreadManager.INSTANCE.removeUiThreadTask(this.f101123g);
                return;
            }
            IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(this.f101126j);
            this.f101119c = false;
            this.f101121e = EnumC13628jj.RESUMED;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m95899b(InterfaceC13592ij interfaceC13592ij) {
        if (this.f101122f.contains(interfaceC13592ij)) {
            this.f101122f.remove(interfaceC13592ij);
        }
    }

    /* JADX INFO: renamed from: c */
    public EnumC13628jj m95900c() {
        return this.f101121e;
    }

    /* JADX INFO: renamed from: c */
    void m95901c(Activity activity) {
        int i3 = this.f101117a + 1;
        this.f101117a = i3;
        if (i3 == 1 && this.f101120d) {
            IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(this.f101127k);
            this.f101120d = false;
            this.f101121e = EnumC13628jj.STARTED;
        }
    }

    /* JADX INFO: renamed from: d */
    void m95902d(Activity activity) {
        this.f101117a--;
        m95884b();
    }

    /* JADX INFO: renamed from: e */
    public boolean m95903e() {
        return this.f101121e == EnumC13628jj.STOPPED;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        FragmentC13702a.m95876b(activity);
        FragmentC13702a fragmentC13702aM95874a = FragmentC13702a.m95874a(activity);
        if (fragmentC13702aM95874a != null) {
            fragmentC13702aM95874a.m95879d(this.f101128l);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        m95895a(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        m95902d(activity);
    }
}
