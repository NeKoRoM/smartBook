package com.google.firebase.remoteconfig.internal;

import android.util.Log;
import androidx.annotation.AnyThread;
import androidx.privacysandbox.ads.adservices.adid.ExecutorC3173e;
import com.google.android.gms.tasks.OnCanceledListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes6.dex */
@AnyThread
public class ConfigCacheClient {

    /* JADX INFO: renamed from: d */
    private static final Map f91907d = new HashMap();

    /* JADX INFO: renamed from: e */
    private static final Executor f91908e = new ExecutorC3173e();

    /* JADX INFO: renamed from: a */
    private final Executor f91909a;

    /* JADX INFO: renamed from: b */
    private final ConfigStorageClient f91910b;

    /* JADX INFO: renamed from: c */
    private Task f91911c = null;

    /* JADX INFO: loaded from: classes7.dex */
    private static class AwaitListener<TResult> implements OnSuccessListener<TResult>, OnFailureListener, OnCanceledListener {

        /* JADX INFO: renamed from: a */
        private final CountDownLatch f91912a;

        private AwaitListener() {
            this.f91912a = new CountDownLatch(1);
        }

        /* JADX INFO: renamed from: a */
        public boolean m86478a(long j3, TimeUnit timeUnit) {
            return this.f91912a.await(j3, timeUnit);
        }

        @Override // com.google.android.gms.tasks.OnCanceledListener
        public void onCanceled() {
            this.f91912a.countDown();
        }

        @Override // com.google.android.gms.tasks.OnFailureListener
        public void onFailure(Exception exc) {
            this.f91912a.countDown();
        }

        @Override // com.google.android.gms.tasks.OnSuccessListener
        public void onSuccess(Object obj) {
            this.f91912a.countDown();
        }
    }

    private ConfigCacheClient(Executor executor, ConfigStorageClient configStorageClient) {
        this.f91909a = executor;
        this.f91910b = configStorageClient;
    }

    /* JADX INFO: renamed from: c */
    private static Object m86467c(Task task, long j3, TimeUnit timeUnit) throws ExecutionException, TimeoutException {
        AwaitListener awaitListener = new AwaitListener();
        Executor executor = f91908e;
        task.addOnSuccessListener(executor, awaitListener);
        task.addOnFailureListener(executor, awaitListener);
        task.addOnCanceledListener(executor, awaitListener);
        if (!awaitListener.m86478a(j3, timeUnit)) {
            throw new TimeoutException("Task await timed out.");
        }
        if (task.isSuccessful()) {
            return task.getResult();
        }
        throw new ExecutionException(task.getException());
    }

    /* JADX INFO: renamed from: h */
    public static synchronized ConfigCacheClient m86468h(Executor executor, ConfigStorageClient configStorageClient) {
        String strM86621b;
        Map map;
        try {
            strM86621b = configStorageClient.m86621b();
            map = f91907d;
            if (!map.containsKey(strM86621b)) {
                map.put(strM86621b, new ConfigCacheClient(executor, configStorageClient));
            }
        } catch (Throwable th) {
            throw th;
        }
        return (ConfigCacheClient) map.get(strM86621b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public /* synthetic */ Void m86469i(ConfigContainer configContainer) {
        return this.f91910b.m86623e(configContainer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public /* synthetic */ Task m86470j(boolean z2, ConfigContainer configContainer, Void r3) {
        if (z2) {
            m86471m(configContainer);
        }
        return Tasks.forResult(configContainer);
    }

    /* JADX INFO: renamed from: m */
    private synchronized void m86471m(ConfigContainer configContainer) {
        this.f91911c = Tasks.forResult(configContainer);
    }

    /* JADX INFO: renamed from: d */
    public void m86472d() {
        synchronized (this) {
            this.f91911c = Tasks.forResult(null);
        }
        this.f91910b.m86620a();
    }

    /* JADX INFO: renamed from: e */
    public synchronized Task m86473e() {
        try {
            Task task = this.f91911c;
            if (task == null || (task.isComplete() && !this.f91911c.isSuccessful())) {
                Executor executor = this.f91909a;
                final ConfigStorageClient configStorageClient = this.f91910b;
                Objects.requireNonNull(configStorageClient);
                this.f91911c = Tasks.call(executor, new Callable() { // from class: com.google.firebase.remoteconfig.internal.b
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return configStorageClient.m86622d();
                    }
                });
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f91911c;
    }

    /* JADX INFO: renamed from: f */
    public ConfigContainer m86474f() {
        return m86475g(5L);
    }

    /* JADX INFO: renamed from: g */
    ConfigContainer m86475g(long j3) {
        synchronized (this) {
            try {
                Task task = this.f91911c;
                if (task != null && task.isSuccessful()) {
                    return (ConfigContainer) this.f91911c.getResult();
                }
                try {
                    return (ConfigContainer) m86467c(m86473e(), j3, TimeUnit.SECONDS);
                } catch (InterruptedException | ExecutionException | TimeoutException e3) {
                    Log.d("FirebaseRemoteConfig", "Reading from storage file failed.", e3);
                    return null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public Task m86476k(ConfigContainer configContainer) {
        return m86477l(configContainer, true);
    }

    /* JADX INFO: renamed from: l */
    public Task m86477l(final ConfigContainer configContainer, final boolean z2) {
        return Tasks.call(this.f91909a, new Callable() { // from class: com.google.firebase.remoteconfig.internal.c
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f92022b.m86469i(configContainer);
            }
        }).onSuccessTask(this.f91909a, new SuccessContinuation() { // from class: com.google.firebase.remoteconfig.internal.d
            @Override // com.google.android.gms.tasks.SuccessContinuation
            public final Task then(Object obj) {
                return this.f92024a.m86470j(z2, configContainer, (Void) obj);
            }
        });
    }
}
