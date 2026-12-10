package dagger.android;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ComponentCallbacks2;
import android.content.ContentProvider;
import android.content.Context;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes9.dex */
public final class AndroidInjection {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    private static HasAndroidInjector m143708a(Fragment fragment) {
        Fragment parentFragment = fragment;
        do {
            parentFragment = parentFragment.getParentFragment();
            if (parentFragment == 0) {
                Activity activity = fragment.getActivity();
                if (activity instanceof HasAndroidInjector) {
                    return (HasAndroidInjector) activity;
                }
                if (activity.getApplication() instanceof HasAndroidInjector) {
                    return (HasAndroidInjector) activity.getApplication();
                }
                throw new IllegalArgumentException(String.format("No injector was found for %s", fragment.getClass().getCanonicalName()));
            }
        } while (!(parentFragment instanceof HasAndroidInjector));
        return (HasAndroidInjector) parentFragment;
    }

    /* JADX INFO: renamed from: b */
    public static void m143709b(Activity activity) {
        Preconditions.m143818c(activity, "activity");
        ComponentCallbacks2 application = activity.getApplication();
        if (!(application instanceof HasAndroidInjector)) {
            throw new RuntimeException(String.format("%s does not implement %s", application.getClass().getCanonicalName(), HasAndroidInjector.class.getCanonicalName()));
        }
        m143714g(activity, (HasAndroidInjector) application);
    }

    /* JADX INFO: renamed from: c */
    public static void m143710c(Fragment fragment) {
        Preconditions.m143818c(fragment, "fragment");
        HasAndroidInjector hasAndroidInjectorM143708a = m143708a(fragment);
        if (Log.isLoggable("dagger.android", 3)) {
            Log.d("dagger.android", String.format("An injector for %s was found in %s", fragment.getClass().getCanonicalName(), hasAndroidInjectorM143708a.getClass().getCanonicalName()));
        }
        m143714g(fragment, hasAndroidInjectorM143708a);
    }

    /* JADX INFO: renamed from: d */
    public static void m143711d(Service service) {
        Preconditions.m143818c(service, NotificationCompat.CATEGORY_SERVICE);
        ComponentCallbacks2 application = service.getApplication();
        if (!(application instanceof HasAndroidInjector)) {
            throw new RuntimeException(String.format("%s does not implement %s", application.getClass().getCanonicalName(), HasAndroidInjector.class.getCanonicalName()));
        }
        m143714g(service, (HasAndroidInjector) application);
    }

    /* JADX INFO: renamed from: e */
    public static void m143712e(BroadcastReceiver broadcastReceiver, Context context) {
        Preconditions.m143818c(broadcastReceiver, "broadcastReceiver");
        Preconditions.m143818c(context, "context");
        ComponentCallbacks2 componentCallbacks2 = (Application) context.getApplicationContext();
        if (!(componentCallbacks2 instanceof HasAndroidInjector)) {
            throw new RuntimeException(String.format("%s does not implement %s", componentCallbacks2.getClass().getCanonicalName(), HasAndroidInjector.class.getCanonicalName()));
        }
        m143714g(broadcastReceiver, (HasAndroidInjector) componentCallbacks2);
    }

    /* JADX INFO: renamed from: f */
    public static void m143713f(ContentProvider contentProvider) {
        Preconditions.m143818c(contentProvider, "contentProvider");
        ComponentCallbacks2 componentCallbacks2 = (Application) contentProvider.getContext().getApplicationContext();
        if (!(componentCallbacks2 instanceof HasAndroidInjector)) {
            throw new RuntimeException(String.format("%s does not implement %s", componentCallbacks2.getClass().getCanonicalName(), HasAndroidInjector.class.getCanonicalName()));
        }
        m143714g(contentProvider, (HasAndroidInjector) componentCallbacks2);
    }

    /* JADX INFO: renamed from: g */
    private static void m143714g(Object obj, HasAndroidInjector hasAndroidInjector) {
        AndroidInjector androidInjectorMo143719a = hasAndroidInjector.mo143719a();
        Preconditions.m143819d(androidInjectorMo143719a, "%s.androidInjector() returned null", hasAndroidInjector.getClass());
        androidInjectorMo143719a.mo143715a(obj);
    }
}
