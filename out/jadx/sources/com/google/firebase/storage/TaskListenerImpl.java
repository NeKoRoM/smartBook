package com.google.firebase.storage;

import android.app.Activity;
import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.storage.StorageTask.ProvideError;
import com.google.firebase.storage.internal.ActivityLifecycleListener;
import com.google.firebase.storage.internal.SmartHandler;
import java.util.HashMap;
import java.util.Queue;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
class TaskListenerImpl<ListenerTypeT, ResultT extends StorageTask.ProvideError> {

    /* JADX INFO: renamed from: a */
    private final Queue f92488a;

    /* JADX INFO: renamed from: b */
    private final HashMap f92489b;

    /* JADX INFO: renamed from: c */
    private StorageTask f92490c;

    /* JADX INFO: renamed from: d */
    private int f92491d;

    /* JADX INFO: renamed from: e */
    private OnRaise f92492e;

    interface OnRaise<ListenerTypeT, ResultT> {
        /* JADX INFO: renamed from: a */
        void m86988a(Object obj, Object obj2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public /* synthetic */ void m86983f(Object obj, StorageTask.ProvideError provideError) {
        this.f92492e.m86988a(obj, provideError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public /* synthetic */ void m86984g(Object obj, StorageTask.ProvideError provideError) {
        this.f92492e.m86988a(obj, provideError);
    }

    /* JADX INFO: renamed from: d */
    public void m86985d(Activity activity, Executor executor, final Object obj) {
        boolean z2;
        SmartHandler smartHandler;
        Preconditions.checkNotNull(obj);
        synchronized (this.f92490c.m86932A()) {
            try {
                z2 = (this.f92490c.m86958u() & this.f92491d) != 0;
                this.f92488a.add(obj);
                smartHandler = new SmartHandler(executor);
                this.f92489b.put(obj, smartHandler);
                if (activity != null) {
                    Preconditions.checkArgument(!activity.isDestroyed(), "Activity is already destroyed!");
                    ActivityLifecycleListener.m86993a().m86995c(activity, obj, new Runnable() { // from class: com.google.firebase.storage.l
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f92566b.m86982e(obj);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z2) {
            final StorageTask.ProvideError provideErrorM86941N = this.f92490c.m86941N();
            smartHandler.m87011a(new Runnable() { // from class: com.google.firebase.storage.m
                @Override // java.lang.Runnable
                public final void run() {
                    this.f92568b.m86983f(obj, provideErrorM86941N);
                }
            });
        }
    }

    /* JADX INFO: renamed from: h */
    public void m86986h() {
        if ((this.f92490c.m86958u() & this.f92491d) != 0) {
            final StorageTask.ProvideError provideErrorM86941N = this.f92490c.m86941N();
            for (final Object obj : this.f92488a) {
                SmartHandler smartHandler = (SmartHandler) this.f92489b.get(obj);
                if (smartHandler != null) {
                    smartHandler.m87011a(new Runnable() { // from class: com.google.firebase.storage.k
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f92555b.m86984g(obj, provideErrorM86941N);
                        }
                    });
                }
            }
        }
    }

    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public void m86982e(Object obj) {
        Preconditions.checkNotNull(obj);
        synchronized (this.f92490c.m86932A()) {
            this.f92489b.remove(obj);
            this.f92488a.remove(obj);
            ActivityLifecycleListener.m86993a().m86994b(obj);
        }
    }
}
