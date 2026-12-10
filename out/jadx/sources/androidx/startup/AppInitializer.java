package androidx.startup;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import androidx.tracing.Trace;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class AppInitializer {

    /* JADX INFO: renamed from: d */
    private static volatile AppInitializer f47513d;

    /* JADX INFO: renamed from: e */
    private static final Object f47514e = new Object();

    /* JADX INFO: renamed from: c */
    final Context f47517c;

    /* JADX INFO: renamed from: b */
    final Set f47516b = new HashSet();

    /* JADX INFO: renamed from: a */
    final Map f47515a = new HashMap();

    AppInitializer(Context context) {
        this.f47517c = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: d */
    private Object m40763d(Class cls, Set set) {
        Object objCreate;
        if (Trace.m40838d()) {
            try {
                Trace.m40835a(cls.getSimpleName());
            } catch (Throwable th) {
                Trace.m40836b();
                throw th;
            }
        }
        if (set.contains(cls)) {
            throw new IllegalStateException(String.format("Cannot initialize %s. Cycle detected.", cls.getName()));
        }
        if (this.f47515a.containsKey(cls)) {
            objCreate = this.f47515a.get(cls);
        } else {
            set.add(cls);
            try {
                Initializer initializer = (Initializer) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> listDependencies = initializer.dependencies();
                if (!listDependencies.isEmpty()) {
                    for (Class cls2 : listDependencies) {
                        if (!this.f47515a.containsKey(cls2)) {
                            m40763d(cls2, set);
                        }
                    }
                }
                objCreate = initializer.create(this.f47517c);
                set.remove(cls);
                this.f47515a.put(cls, objCreate);
            } catch (Throwable th2) {
                throw new StartupException(th2);
            }
        }
        Trace.m40836b();
        return objCreate;
    }

    /* JADX INFO: renamed from: e */
    public static AppInitializer m40764e(Context context) {
        if (f47513d == null) {
            synchronized (f47514e) {
                try {
                    if (f47513d == null) {
                        f47513d = new AppInitializer(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f47513d;
    }

    /* JADX INFO: renamed from: a */
    void m40765a(Bundle bundle) {
        String string = this.f47517c.getString(R.string.f47518a);
        if (bundle != null) {
            try {
                HashSet hashSet = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (Initializer.class.isAssignableFrom(cls)) {
                            this.f47516b.add(cls);
                        }
                    }
                }
                Iterator it = this.f47516b.iterator();
                while (it.hasNext()) {
                    m40763d((Class) it.next(), hashSet);
                }
            } catch (ClassNotFoundException e3) {
                throw new StartupException(e3);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    void m40766b(Class cls) {
        try {
            try {
                Trace.m40835a("Startup");
                m40765a(this.f47517c.getPackageManager().getProviderInfo(new ComponentName(this.f47517c, (Class<?>) cls), 128).metaData);
                Trace.m40836b();
            } catch (PackageManager.NameNotFoundException e3) {
                throw new StartupException(e3);
            }
        } catch (Throwable th) {
            Trace.m40836b();
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    Object m40767c(Class cls) {
        Object objM40763d;
        synchronized (f47514e) {
            try {
                objM40763d = this.f47515a.get(cls);
                if (objM40763d == null) {
                    objM40763d = m40763d(cls, new HashSet());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return objM40763d;
    }

    /* JADX INFO: renamed from: f */
    public Object m40768f(Class cls) {
        return m40767c(cls);
    }

    /* JADX INFO: renamed from: g */
    public boolean m40769g(Class cls) {
        return this.f47516b.contains(cls);
    }
}
