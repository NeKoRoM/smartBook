package androidx.core.app;

import android.app.Activity;
import android.app.Application;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.RestrictTo;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo
final class ActivityRecreator {

    /* JADX INFO: renamed from: a */
    protected static final Class f35109a;

    /* JADX INFO: renamed from: b */
    protected static final Field f35110b;

    /* JADX INFO: renamed from: c */
    protected static final Field f35111c;

    /* JADX INFO: renamed from: d */
    protected static final Method f35112d;

    /* JADX INFO: renamed from: e */
    protected static final Method f35113e;

    /* JADX INFO: renamed from: f */
    protected static final Method f35114f;

    /* JADX INFO: renamed from: g */
    private static final Handler f35115g = new Handler(Looper.getMainLooper());

    /* JADX INFO: loaded from: classes12.dex */
    private static final class LifecycleCheckCallbacks implements Application.ActivityLifecycleCallbacks {

        /* JADX INFO: renamed from: b */
        Object f35122b;

        /* JADX INFO: renamed from: c */
        private Activity f35123c;

        /* JADX INFO: renamed from: d */
        private final int f35124d;

        /* JADX INFO: renamed from: f */
        private boolean f35125f = false;

        /* JADX INFO: renamed from: g */
        private boolean f35126g = false;

        /* JADX INFO: renamed from: h */
        private boolean f35127h = false;

        LifecycleCheckCallbacks(Activity activity) {
            this.f35123c = activity;
            this.f35124d = activity.hashCode();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (this.f35123c == activity) {
                this.f35123c = null;
                this.f35126g = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            if (!this.f35126g || this.f35127h || this.f35125f || !ActivityRecreator.m26391h(this.f35122b, this.f35124d, activity)) {
                return;
            }
            this.f35127h = true;
            this.f35122b = null;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            if (this.f35123c == activity) {
                this.f35125f = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }
    }

    static {
        Class clsM26384a = m26384a();
        f35109a = clsM26384a;
        f35110b = m26385b();
        f35111c = m26389f();
        f35112d = m26387d(clsM26384a);
        f35113e = m26386c(clsM26384a);
        f35114f = m26388e(clsM26384a);
    }

    /* JADX INFO: renamed from: a */
    private static Class m26384a() {
        try {
            return Class.forName("android.app.ActivityThread");
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    private static Field m26385b() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mMainThread");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    private static Method m26386c(Class cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    private static Method m26387d(Class cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE, String.class);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    private static Method m26388e(Class cls) {
        if (m26390g() && cls != null) {
            try {
                Class<?> cls2 = Boolean.TYPE;
                Method declaredMethod = cls.getDeclaredMethod("requestRelaunchActivity", IBinder.class, List.class, List.class, Integer.TYPE, cls2, Configuration.class, Configuration.class, cls2, cls2);
                declaredMethod.setAccessible(true);
                return declaredMethod;
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    private static Field m26389f() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mToken");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    private static boolean m26390g() {
        int i3 = Build.VERSION.SDK_INT;
        return i3 == 26 || i3 == 27;
    }

    /* JADX INFO: renamed from: h */
    protected static boolean m26391h(Object obj, int i3, Activity activity) {
        try {
            final Object obj2 = f35111c.get(activity);
            if (obj2 == obj && activity.hashCode() == i3) {
                final Object obj3 = f35110b.get(activity);
                f35115g.postAtFrontOfQueue(new Runnable() { // from class: androidx.core.app.ActivityRecreator.3
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            Method method = ActivityRecreator.f35112d;
                            if (method != null) {
                                method.invoke(obj3, obj2, Boolean.FALSE, "AppCompat recreation");
                            } else {
                                ActivityRecreator.f35113e.invoke(obj3, obj2, Boolean.FALSE);
                            }
                        } catch (RuntimeException e3) {
                            if (e3.getClass() == RuntimeException.class && e3.getMessage() != null && e3.getMessage().startsWith("Unable to stop")) {
                                throw e3;
                            }
                        } catch (Throwable th) {
                            Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th);
                        }
                    }
                });
                return true;
            }
            return false;
        } catch (Throwable th) {
            Log.e("ActivityRecreator", "Exception while fetching field values", th);
            return false;
        }
    }

    /* JADX INFO: renamed from: i */
    static boolean m26392i(Activity activity) {
        Object obj;
        if (Build.VERSION.SDK_INT >= 28) {
            activity.recreate();
            return true;
        }
        if (m26390g() && f35114f == null) {
            return false;
        }
        if (f35113e == null && f35112d == null) {
            return false;
        }
        try {
            final Object obj2 = f35111c.get(activity);
            if (obj2 == null || (obj = f35110b.get(activity)) == null) {
                return false;
            }
            final Application application = activity.getApplication();
            final LifecycleCheckCallbacks lifecycleCheckCallbacks = new LifecycleCheckCallbacks(activity);
            application.registerActivityLifecycleCallbacks(lifecycleCheckCallbacks);
            f35115g.post(new Runnable() { // from class: androidx.core.app.ActivityRecreator.1
                @Override // java.lang.Runnable
                public void run() {
                    lifecycleCheckCallbacks.f35122b = obj2;
                }
            });
            try {
                if (m26390g()) {
                    Method method = f35114f;
                    Boolean bool = Boolean.FALSE;
                    method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                } else {
                    activity.recreate();
                }
                return true;
            } finally {
                f35115g.post(new Runnable() { // from class: androidx.core.app.ActivityRecreator.2
                    @Override // java.lang.Runnable
                    public void run() {
                        application.unregisterActivityLifecycleCallbacks(lifecycleCheckCallbacks);
                    }
                });
            }
        } catch (Throwable unused) {
            return false;
        }
    }
}
