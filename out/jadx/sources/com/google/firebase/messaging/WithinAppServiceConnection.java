package com.google.firebase.messaging;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
class WithinAppServiceConnection implements ServiceConnection {

    /* JADX INFO: renamed from: b */
    private final Context f91263b;

    /* JADX INFO: renamed from: c */
    private final Intent f91264c;

    /* JADX INFO: renamed from: d */
    private final ScheduledExecutorService f91265d;

    /* JADX INFO: renamed from: f */
    private final Queue f91266f;

    /* JADX INFO: renamed from: g */
    private WithinAppServiceBinder f91267g;

    /* JADX INFO: renamed from: h */
    private boolean f91268h;

    /* JADX INFO: loaded from: classes12.dex */
    static class BindRequest {

        /* JADX INFO: renamed from: a */
        final Intent f91269a;

        /* JADX INFO: renamed from: b */
        private final TaskCompletionSource f91270b = new TaskCompletionSource();

        BindRequest(Intent intent) {
            this.f91269a = intent;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f */
        public /* synthetic */ void m85545f() {
            Log.w("FirebaseMessaging", "Service took too long to process intent: " + this.f91269a.getAction() + " finishing.");
            m85548d();
        }

        /* JADX INFO: renamed from: c */
        void m85547c(ScheduledExecutorService scheduledExecutorService) {
            final ScheduledFuture<?> scheduledFutureSchedule = scheduledExecutorService.schedule(new Runnable() { // from class: com.google.firebase.messaging.g0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f91293b.m85545f();
                }
            }, 20L, TimeUnit.SECONDS);
            m85549e().addOnCompleteListener(scheduledExecutorService, new OnCompleteListener() { // from class: com.google.firebase.messaging.h0
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    scheduledFutureSchedule.cancel(false);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX INFO: renamed from: d */
        public void m85548d() {
            this.f91270b.trySetResult(null);
        }

        /* JADX INFO: renamed from: e */
        Task m85549e() {
            return this.f91270b.getTask();
        }
    }

    WithinAppServiceConnection(Context context, String str) {
        this(context, str, m85538a());
    }

    WithinAppServiceConnection(Context context, String str, ScheduledExecutorService scheduledExecutorService) {
        this.f91266f = new ArrayDeque();
        this.f91268h = false;
        Context applicationContext = context.getApplicationContext();
        this.f91263b = applicationContext;
        this.f91264c = new Intent(str).setPackage(applicationContext.getPackageName());
        this.f91265d = scheduledExecutorService;
    }

    /* JADX INFO: renamed from: a */
    private static ScheduledThreadPoolExecutor m85538a() {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
        scheduledThreadPoolExecutor.setKeepAliveTime(40L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        return scheduledThreadPoolExecutor;
    }

    /* JADX INFO: renamed from: b */
    private void m85539b() {
        while (!this.f91266f.isEmpty()) {
            ((BindRequest) this.f91266f.poll()).m85548d();
        }
    }

    /* JADX INFO: renamed from: c */
    private synchronized void m85540c() {
        try {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "flush queue called");
            }
            while (!this.f91266f.isEmpty()) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "found intent to be delivered");
                }
                WithinAppServiceBinder withinAppServiceBinder = this.f91267g;
                if (withinAppServiceBinder == null || !withinAppServiceBinder.isBinderAlive()) {
                    m85541e();
                    return;
                }
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "binder is alive, sending the intent.");
                }
                this.f91267g.m85537c((BindRequest) this.f91266f.poll());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: e */
    private void m85541e() {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            StringBuilder sb = new StringBuilder();
            sb.append("binder is dead. start connection? ");
            sb.append(!this.f91268h);
            Log.d("FirebaseMessaging", sb.toString());
        }
        if (this.f91268h) {
            return;
        }
        this.f91268h = true;
        try {
            if (ConnectionTracker.getInstance().bindService(this.f91263b, this.f91264c, this, 65)) {
                return;
            } else {
                Log.e("FirebaseMessaging", "binding to the service failed");
            }
        } catch (SecurityException e3) {
            Log.e("FirebaseMessaging", "Exception while binding the service", e3);
        }
        this.f91268h = false;
        m85539b();
    }

    /* JADX INFO: renamed from: d */
    synchronized Task m85542d(Intent intent) {
        BindRequest bindRequest;
        try {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "new intent queued in the bind-strategy delivery");
            }
            bindRequest = new BindRequest(intent);
            bindRequest.m85547c(this.f91265d);
            this.f91266f.add(bindRequest);
            m85540c();
        } catch (Throwable th) {
            throw th;
        }
        return bindRequest.m85549e();
    }

    @Override // android.content.ServiceConnection
    public synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "onServiceConnected: " + componentName);
            }
            this.f91268h = false;
            if (iBinder instanceof WithinAppServiceBinder) {
                this.f91267g = (WithinAppServiceBinder) iBinder;
                m85540c();
                return;
            }
            Log.e("FirebaseMessaging", "Invalid service connection: " + iBinder);
            m85539b();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "onServiceDisconnected: " + componentName);
        }
        m85540c();
    }
}
