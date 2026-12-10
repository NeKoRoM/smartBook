package com.yandex.metrica.impl.p356ob;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.AnyThread;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.y */
/* JADX INFO: loaded from: classes8.dex */
public class C21143y extends C20982s0 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private Application f149220a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private volatile c f149221b = c.NOT_WATCHING_YET;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C20490Zm<a, b> f149222c = new C20490Zm<>(true);

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.y$a */
    /* JADX INFO: loaded from: classes4.dex */
    public enum a {
        CREATED,
        RESUMED,
        PAUSED,
        STARTED,
        STOPPED,
        DESTROYED
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.y$b */
    /* JADX INFO: loaded from: classes10.dex */
    interface b {
        @MainThread
        /* JADX INFO: renamed from: a */
        void mo130118a(@NonNull Activity activity, @NonNull a aVar);
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.y$c */
    /* JADX INFO: loaded from: classes9.dex */
    public enum c {
        WATCHING(null),
        NO_APPLICATION("Bad application object"),
        NOT_WATCHING_YET("Internal inconsistency");


        /* JADX INFO: renamed from: a */
        public final String f149234a;

        c(String str) {
            this.f149234a = str;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m133397a(@NonNull a aVar, @NonNull Activity activity) {
        Collection<b> collectionM131740a;
        synchronized (this) {
            collectionM131740a = this.f149222c.m131740a(aVar);
        }
        if (collectionM131740a != null) {
            Iterator<b> it = collectionM131740a.iterator();
            while (it.hasNext()) {
                it.next().mo130118a(activity, aVar);
            }
        }
    }

    @AnyThread
    /* JADX INFO: renamed from: b */
    private synchronized void m133398b() {
        c cVar = this.f149221b;
        c cVar2 = c.WATCHING;
        if (cVar != cVar2 && !this.f149222c.m131745b()) {
            if (this.f149220a == null) {
                this.f149221b = c.NO_APPLICATION;
            } else {
                this.f149221b = cVar2;
                this.f149220a.registerActivityLifecycleCallbacks(this);
            }
        }
    }

    @NonNull
    @AnyThread
    /* JADX INFO: renamed from: a */
    public c m133399a() {
        return this.f149221b;
    }

    @AnyThread
    /* JADX INFO: renamed from: a */
    public synchronized void m133400a(@NonNull Application application) {
        try {
            if (this.f149220a == null) {
                this.f149220a = application;
            }
            m133398b();
        } catch (Throwable th) {
            throw th;
        }
    }

    @AnyThread
    /* JADX INFO: renamed from: a */
    public synchronized void m133401a(@NonNull Context context) {
        if (this.f149220a == null) {
            try {
                this.f149220a = (Application) context.getApplicationContext();
            } catch (Throwable unused) {
            }
        }
        m133398b();
    }

    @AnyThread
    /* JADX INFO: renamed from: a */
    public synchronized void m133402a(@NonNull b bVar, @Nullable a... aVarArr) {
        try {
            if (C20345U2.m131421a((Object[]) aVarArr)) {
                aVarArr = a.values();
            }
            for (a aVar : aVarArr) {
                this.f149222c.m131741a(aVar, bVar);
            }
            m133398b();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    @MainThread
    public void onActivityCreated(@NonNull Activity activity, @Nullable Bundle bundle) {
        m133397a(a.CREATED, activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@NonNull Activity activity) {
        m133397a(a.DESTROYED, activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    @MainThread
    public void onActivityPaused(@NonNull Activity activity) {
        m133397a(a.PAUSED, activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    @MainThread
    public void onActivityResumed(@NonNull Activity activity) {
        m133397a(a.RESUMED, activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(@NonNull Activity activity) {
        m133397a(a.STARTED, activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(@NonNull Activity activity) {
        m133397a(a.STOPPED, activity);
    }
}
