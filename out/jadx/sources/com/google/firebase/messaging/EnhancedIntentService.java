package com.google.firebase.messaging;

import android.annotation.SuppressLint;
import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.util.Log;
import androidx.privacysandbox.ads.adservices.adid.ExecutorC3173e;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes9.dex */
@SuppressLint({"UnwrappedWakefulBroadcastReceiver"})
public abstract class EnhancedIntentService extends Service {

    /* JADX INFO: renamed from: c */
    private Binder f91158c;

    /* JADX INFO: renamed from: f */
    private int f91160f;

    /* JADX INFO: renamed from: b */
    final ExecutorService f91157b = FcmExecutors.m85287d();

    /* JADX INFO: renamed from: d */
    private final Object f91159d = new Object();

    /* JADX INFO: renamed from: g */
    private int f91161g = 0;

    /* JADX INFO: renamed from: d */
    private void m85263d(Intent intent) {
        if (intent != null) {
            WakeLockHolder.m85529c(intent);
        }
        synchronized (this.f91159d) {
            try {
                int i3 = this.f91161g - 1;
                this.f91161g = i3;
                if (i3 == 0) {
                    m85270k(this.f91160f);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public /* synthetic */ void m85264h(Intent intent, Task task) {
        m85263d(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public /* synthetic */ void m85265i(Intent intent, TaskCompletionSource taskCompletionSource) {
        try {
            mo85268f(intent);
        } finally {
            taskCompletionSource.setResult(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public Task m85266j(final Intent intent) {
        if (m85269g(intent)) {
            return Tasks.forResult(null);
        }
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f91157b.execute(new Runnable() { // from class: com.google.firebase.messaging.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f91277b.m85265i(intent, taskCompletionSource);
            }
        });
        return taskCompletionSource.getTask();
    }

    /* JADX INFO: renamed from: e */
    protected Intent mo85267e(Intent intent) {
        return intent;
    }

    /* JADX INFO: renamed from: f */
    public abstract void mo85268f(Intent intent);

    /* JADX INFO: renamed from: g */
    public boolean m85269g(Intent intent) {
        return false;
    }

    /* JADX INFO: renamed from: k */
    boolean m85270k(int i3) {
        return stopSelfResult(i3);
    }

    @Override // android.app.Service
    public final synchronized IBinder onBind(Intent intent) {
        try {
            if (Log.isLoggable("EnhancedIntentService", 3)) {
                Log.d("EnhancedIntentService", "Service received bind request");
            }
            if (this.f91158c == null) {
                this.f91158c = new WithinAppServiceBinder(new WithinAppServiceBinder.IntentHandler() { // from class: com.google.firebase.messaging.EnhancedIntentService.1
                    @Override // com.google.firebase.messaging.WithinAppServiceBinder.IntentHandler
                    /* JADX INFO: renamed from: a */
                    public Task mo85271a(Intent intent2) {
                        return EnhancedIntentService.this.m85266j(intent2);
                    }
                });
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f91158c;
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.f91157b.shutdown();
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(final Intent intent, int i3, int i4) {
        synchronized (this.f91159d) {
            this.f91160f = i4;
            this.f91161g++;
        }
        Intent intentMo85267e = mo85267e(intent);
        if (intentMo85267e == null) {
            m85263d(intent);
            return 2;
        }
        Task taskM85266j = m85266j(intentMo85267e);
        if (taskM85266j.isComplete()) {
            m85263d(intent);
            return 2;
        }
        taskM85266j.addOnCompleteListener(new ExecutorC3173e(), new OnCompleteListener() { // from class: com.google.firebase.messaging.b
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                this.f91273a.m85264h(intent, task);
            }
        });
        return 3;
    }
}
