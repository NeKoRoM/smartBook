package io.appmetrica.analytics.impl;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.AnyThread;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C24354p extends AbstractC23337A7 {

    /* JADX INFO: renamed from: a */
    public Application f165498a;

    /* JADX INFO: renamed from: b */
    public volatile EnumC24328o f165499b = EnumC24328o.f165442d;

    /* JADX INFO: renamed from: c */
    public final C24287ma f165500c = new C24287ma(true);

    @NonNull
    @AnyThread
    /* JADX INFO: renamed from: a */
    public final EnumC24328o m145644a() {
        return this.f165499b;
    }

    /* JADX INFO: renamed from: a */
    public final void m145645a(Activity activity, EnumC24276m enumC24276m) {
        Collection collection;
        synchronized (this) {
            collection = (Collection) this.f165500c.f165318a.get(enumC24276m);
        }
        if (collection != null) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                ((InterfaceC24302n) it.next()).mo144576a(activity, enumC24276m);
            }
        }
    }

    @AnyThread
    /* JADX INFO: renamed from: a */
    public final synchronized void m145646a(@NonNull Application application) {
        try {
            if (this.f165498a == null) {
                this.f165498a = application;
            }
            m145649b();
        } catch (Throwable th) {
            throw th;
        }
    }

    @AnyThread
    /* JADX INFO: renamed from: a */
    public final synchronized void m145647a(@NonNull Context context) {
        if (this.f165498a == null) {
            try {
                this.f165498a = (Application) context.getApplicationContext();
            } catch (Throwable unused) {
            }
        }
        m145649b();
    }

    @AnyThread
    /* JADX INFO: renamed from: a */
    public final synchronized void m145648a(@NonNull InterfaceC24302n interfaceC24302n, @Nullable EnumC24276m... enumC24276mArr) {
        if (enumC24276mArr != null) {
            try {
                if (enumC24276mArr.length == 0) {
                    enumC24276mArr = EnumC24276m.values();
                }
            } catch (Throwable th) {
                throw th;
            }
        } else {
            enumC24276mArr = EnumC24276m.values();
        }
        for (EnumC24276m enumC24276m : enumC24276mArr) {
            this.f165500c.m145459a(enumC24276m, interfaceC24302n);
        }
        m145649b();
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m145649b() {
        EnumC24328o enumC24328o = this.f165499b;
        EnumC24328o enumC24328o2 = EnumC24328o.f165440b;
        if (enumC24328o != enumC24328o2 && !this.f165500c.f165318a.isEmpty()) {
            if (this.f165498a == null) {
                this.f165499b = EnumC24328o.f165441c;
            } else {
                this.f165499b = enumC24328o2;
                this.f165498a.registerActivityLifecycleCallbacks(this);
            }
        }
    }

    @AnyThread
    /* JADX INFO: renamed from: b */
    public final synchronized void m145650b(@NonNull InterfaceC24302n interfaceC24302n, EnumC24276m... enumC24276mArr) {
        if (enumC24276mArr != null) {
            try {
                if (enumC24276mArr.length == 0) {
                    enumC24276mArr = EnumC24276m.values();
                }
            } catch (Throwable th) {
                throw th;
            }
        } else {
            enumC24276mArr = EnumC24276m.values();
        }
        for (EnumC24276m enumC24276m : enumC24276mArr) {
            C24287ma c24287ma = this.f165500c;
            Collection collection = (Collection) c24287ma.f165318a.get(enumC24276m);
            if (collection != null && collection.remove(interfaceC24302n)) {
                if (collection.isEmpty() && c24287ma.f165319b) {
                    c24287ma.f165318a.remove(enumC24276m);
                }
                new ArrayList(collection);
            }
        }
        m145651c();
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m145651c() {
        if (this.f165499b == EnumC24328o.f165440b && this.f165500c.f165318a.isEmpty()) {
            this.f165499b = EnumC24328o.f165442d;
            Application application = this.f165498a;
            if (application != null) {
                application.unregisterActivityLifecycleCallbacks(this);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    @MainThread
    public final void onActivityCreated(@NonNull Activity activity, @Nullable Bundle bundle) {
        m145645a(activity, EnumC24276m.CREATED);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(@NonNull Activity activity) {
        m145645a(activity, EnumC24276m.DESTROYED);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    @MainThread
    public final void onActivityPaused(@NonNull Activity activity) {
        m145645a(activity, EnumC24276m.PAUSED);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    @MainThread
    public final void onActivityResumed(@NonNull Activity activity) {
        m145645a(activity, EnumC24276m.RESUMED);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(@NonNull Activity activity) {
        m145645a(activity, EnumC24276m.STARTED);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(@NonNull Activity activity) {
        m145645a(activity, EnumC24276m.STOPPED);
    }
}
