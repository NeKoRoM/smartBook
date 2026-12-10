package com.google.firebase.storage.internal;

import android.app.Activity;
import android.util.Log;
import com.google.android.gms.common.api.internal.LifecycleActivity;
import com.google.android.gms.common.api.internal.LifecycleCallback;
import com.google.android.gms.common.api.internal.LifecycleFragment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes11.dex */
public class ActivityLifecycleListener {

    /* JADX INFO: renamed from: c */
    private static final ActivityLifecycleListener f92533c = new ActivityLifecycleListener();

    /* JADX INFO: renamed from: a */
    private final Map f92534a = new HashMap();

    /* JADX INFO: renamed from: b */
    private final Object f92535b = new Object();

    /* JADX INFO: loaded from: classes7.dex */
    private static class LifecycleEntry {

        /* JADX INFO: renamed from: a */
        private final Activity f92536a;

        /* JADX INFO: renamed from: b */
        private final Runnable f92537b;

        /* JADX INFO: renamed from: c */
        private final Object f92538c;

        public LifecycleEntry(Activity activity, Runnable runnable, Object obj) {
            this.f92536a = activity;
            this.f92537b = runnable;
            this.f92538c = obj;
        }

        /* JADX INFO: renamed from: a */
        public Activity m86996a() {
            return this.f92536a;
        }

        /* JADX INFO: renamed from: b */
        public Object m86997b() {
            return this.f92538c;
        }

        /* JADX INFO: renamed from: c */
        public Runnable m86998c() {
            return this.f92537b;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof LifecycleEntry)) {
                return false;
            }
            LifecycleEntry lifecycleEntry = (LifecycleEntry) obj;
            return lifecycleEntry.f92538c.equals(this.f92538c) && lifecycleEntry.f92537b == this.f92537b && lifecycleEntry.f92536a == this.f92536a;
        }

        public int hashCode() {
            return this.f92538c.hashCode();
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    private static class OnStopCallback extends LifecycleCallback {

        /* JADX INFO: renamed from: b */
        private final List f92539b;

        private OnStopCallback(LifecycleFragment lifecycleFragment) {
            super(lifecycleFragment);
            this.f92539b = new ArrayList();
            this.mLifecycleFragment.addCallback("StorageOnStopCallback", this);
        }

        /* JADX INFO: renamed from: b */
        public static OnStopCallback m86999b(Activity activity) {
            LifecycleFragment fragment = LifecycleCallback.getFragment(new LifecycleActivity(activity));
            OnStopCallback onStopCallback = (OnStopCallback) fragment.getCallbackOrNull("StorageOnStopCallback", OnStopCallback.class);
            return onStopCallback == null ? new OnStopCallback(fragment) : onStopCallback;
        }

        /* JADX INFO: renamed from: a */
        public void m87000a(LifecycleEntry lifecycleEntry) {
            synchronized (this.f92539b) {
                this.f92539b.add(lifecycleEntry);
            }
        }

        /* JADX INFO: renamed from: c */
        public void m87001c(LifecycleEntry lifecycleEntry) {
            synchronized (this.f92539b) {
                this.f92539b.remove(lifecycleEntry);
            }
        }

        @Override // com.google.android.gms.common.api.internal.LifecycleCallback
        public void onStop() {
            ArrayList<LifecycleEntry> arrayList;
            synchronized (this.f92539b) {
                arrayList = new ArrayList(this.f92539b);
                this.f92539b.clear();
            }
            for (LifecycleEntry lifecycleEntry : arrayList) {
                if (lifecycleEntry != null) {
                    Log.d("StorageOnStopCallback", "removing subscription from activity.");
                    lifecycleEntry.m86998c().run();
                    ActivityLifecycleListener.m86993a().m86994b(lifecycleEntry.m86997b());
                }
            }
        }
    }

    private ActivityLifecycleListener() {
    }

    /* JADX INFO: renamed from: a */
    public static ActivityLifecycleListener m86993a() {
        return f92533c;
    }

    /* JADX INFO: renamed from: b */
    public void m86994b(Object obj) {
        synchronized (this.f92535b) {
            try {
                LifecycleEntry lifecycleEntry = (LifecycleEntry) this.f92534a.get(obj);
                if (lifecycleEntry != null) {
                    OnStopCallback.m86999b(lifecycleEntry.m86996a()).m87001c(lifecycleEntry);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m86995c(Activity activity, Object obj, Runnable runnable) {
        synchronized (this.f92535b) {
            LifecycleEntry lifecycleEntry = new LifecycleEntry(activity, runnable, obj);
            OnStopCallback.m86999b(activity).m87000a(lifecycleEntry);
            this.f92534a.put(obj, lifecycleEntry);
        }
    }
}
