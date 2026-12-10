package com.yandex.mobile.ads.impl;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.VisibleForTesting;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.i0 */
/* JADX INFO: loaded from: classes14.dex */
public final class C21759i0 implements InterfaceC21634g0 {

    /* JADX INFO: renamed from: f */
    @NotNull
    private static final Object f153395f = new Object();

    /* JADX INFO: renamed from: g */
    @Nullable
    private static volatile C21759i0 f153396g;

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Object f153397a = new Object();

    /* JADX INFO: renamed from: b */
    @NotNull
    private final WeakHashMap f153398b = new WeakHashMap();

    /* JADX INFO: renamed from: c */
    @NotNull
    private final WeakHashMap f153399c = new WeakHashMap();

    /* JADX INFO: renamed from: d */
    @NotNull
    private final a f153400d = new a();

    /* JADX INFO: renamed from: e */
    private boolean f153401e;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.i0$a */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class a implements Application.ActivityLifecycleCallbacks {
        a() {
        }

        /* JADX INFO: renamed from: a */
        private final HashSet m137166a(WeakHashMap weakHashMap) {
            HashSet hashSet;
            synchronized (C21759i0.this.f153397a) {
                Set setKeySet = weakHashMap.keySet();
                hashSet = new HashSet(setKeySet.size());
                for (Object obj : setKeySet) {
                    if (obj != null) {
                        hashSet.add(obj);
                    }
                }
            }
            return hashSet;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(@NotNull Activity activity, @Nullable Bundle bundle) {
            Intrinsics.m151744j(activity, "activity");
            Iterator it = m137166a(C21759i0.this.f153399c).iterator();
            while (it.hasNext()) {
                ((yk1) it.next()).mo138348a(activity, bundle);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(@NotNull Activity activity) {
            Intrinsics.m151744j(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(@NotNull Activity activity) {
            Intrinsics.m151744j(activity, "activity");
            Iterator it = m137166a(C21759i0.this.f153398b).iterator();
            while (it.hasNext()) {
                ((InterfaceC22347r0) it.next()).mo138347a(activity);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(@NotNull Activity activity) {
            Intrinsics.m151744j(activity, "activity");
            Iterator it = m137166a(C21759i0.this.f153398b).iterator();
            while (it.hasNext()) {
                ((InterfaceC22347r0) it.next()).mo138349b(activity);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle outState) {
            Intrinsics.m151744j(activity, "activity");
            Intrinsics.m151744j(outState, "outState");
            Iterator it = m137166a(C21759i0.this.f153399c).iterator();
            while (it.hasNext()) {
                ((yk1) it.next()).mo138350b(activity, outState);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(@NotNull Activity activity) {
            Intrinsics.m151744j(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(@NotNull Activity activity) {
            Intrinsics.m151744j(activity, "activity");
            C21759i0.this.m137161b(activity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public final void m137161b(Context context) {
        synchronized (this.f153397a) {
            try {
                if (this.f153398b.isEmpty() && this.f153399c.isEmpty()) {
                    Intrinsics.m151744j(context, "context");
                    try {
                        if (m137165c()) {
                            Context applicationContext = context.getApplicationContext();
                            Intrinsics.m151742h(applicationContext, "null cannot be cast to non-null type android.app.Application");
                            ((Application) applicationContext).unregisterActivityLifecycleCallbacks(this.f153400d);
                            this.f153401e = false;
                        }
                    } catch (Throwable unused) {
                        Object[] args = new Object[0];
                        int i3 = dl0.f151601b;
                        Intrinsics.m151744j(args, "args");
                    }
                }
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    public final void m137164a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        try {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.m151742h(applicationContext, "null cannot be cast to non-null type android.app.Application");
            ((Application) applicationContext).registerActivityLifecycleCallbacks(this.f153400d);
            this.f153401e = true;
        } catch (Throwable unused) {
            Object[] args = new Object[0];
            int i3 = dl0.f151601b;
            Intrinsics.m151744j(args, "args");
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21634g0
    /* JADX INFO: renamed from: a */
    public final void mo136501a(@NotNull Context context, @NotNull C21963l0.a listener) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(listener, "listener");
        synchronized (this.f153397a) {
            this.f153399c.remove(listener);
            m137161b(context);
            Unit unit = Unit.f175455a;
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21634g0
    /* JADX INFO: renamed from: a */
    public final void mo136502a(@NotNull Context context, @NotNull InterfaceC22347r0 listener) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(listener, "listener");
        synchronized (this.f153397a) {
            this.f153398b.remove(listener);
            m137161b(context);
            Unit unit = Unit.f175455a;
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21634g0
    /* JADX INFO: renamed from: b */
    public final void mo136503b(@NotNull Context context, @NotNull C21963l0.a listener) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(listener, "listener");
        synchronized (this.f153397a) {
            try {
                this.f153399c.put(listener, null);
                if (!m137165c()) {
                    m137164a(context);
                }
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21634g0
    /* JADX INFO: renamed from: b */
    public final void mo136504b(@NotNull Context context, @NotNull InterfaceC22347r0 listener) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(listener, "listener");
        synchronized (this.f153397a) {
            try {
                this.f153398b.put(listener, null);
                if (!m137165c()) {
                    m137164a(context);
                }
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m137165c() {
        boolean z2;
        synchronized (this.f153397a) {
            z2 = this.f153401e;
        }
        return z2;
    }
}
