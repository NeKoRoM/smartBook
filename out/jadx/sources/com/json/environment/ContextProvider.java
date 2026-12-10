package com.json.environment;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import com.json.C13608j;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public class ContextProvider {

    /* JADX INFO: renamed from: d */
    @SuppressLint({"StaticFieldLeak"})
    private static volatile ContextProvider f100026d;

    /* JADX INFO: renamed from: a */
    private Activity f100027a;

    /* JADX INFO: renamed from: b */
    private Context f100028b;

    /* JADX INFO: renamed from: c */
    private ConcurrentHashMap<String, InterfaceC13442a> f100029c = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: com.ironsource.environment.ContextProvider$a */
    /* JADX INFO: loaded from: classes4.dex */
    public interface InterfaceC13442a {
        void onPause(Activity activity);

        void onResume(Activity activity);
    }

    private ContextProvider() {
    }

    public static ContextProvider getInstance() {
        if (f100026d == null) {
            synchronized (ContextProvider.class) {
                try {
                    if (f100026d == null) {
                        f100026d = new ContextProvider();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f100026d;
    }

    public Context getApplicationContext() {
        Activity activity;
        Context context = this.f100028b;
        return (context != null || (activity = this.f100027a) == null) ? context : activity.getApplicationContext();
    }

    public Activity getCurrentActiveActivity() {
        Activity activity = this.f100027a;
        return activity != null ? activity : C13608j.f100763a.m95423b();
    }

    public void onPause(Activity activity) {
        if (activity != null) {
            Iterator<InterfaceC13442a> it = this.f100029c.values().iterator();
            while (it.hasNext()) {
                it.next().onPause(activity);
            }
        }
    }

    public void onResume(Activity activity) {
        if (activity != null) {
            this.f100027a = activity;
            Iterator<InterfaceC13442a> it = this.f100029c.values().iterator();
            while (it.hasNext()) {
                it.next().onResume(this.f100027a);
            }
        }
    }

    public void registerLifeCycleListener(InterfaceC13442a interfaceC13442a) {
        this.f100029c.put(interfaceC13442a.getClass().getSimpleName(), interfaceC13442a);
    }

    public void updateActivity(Activity activity) {
        if (activity != null) {
            this.f100027a = activity;
        }
    }

    public void updateAppContext(Context context) {
        if (context != null) {
            this.f100028b = context;
        }
    }
}
