package com.google.firebase.messaging;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import androidx.collection.ArrayMap;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes9.dex */
class TopicsSubscriber {

    /* JADX INFO: renamed from: i */
    private static final long f91240i = TimeUnit.HOURS.toSeconds(8);

    /* JADX INFO: renamed from: a */
    private final Context f91241a;

    /* JADX INFO: renamed from: b */
    private final Metadata f91242b;

    /* JADX INFO: renamed from: c */
    private final GmsRpc f91243c;

    /* JADX INFO: renamed from: d */
    private final FirebaseMessaging f91244d;

    /* JADX INFO: renamed from: f */
    private final ScheduledExecutorService f91246f;

    /* JADX INFO: renamed from: h */
    private final TopicsStore f91248h;

    /* JADX INFO: renamed from: e */
    private final Map f91245e = new ArrayMap();

    /* JADX INFO: renamed from: g */
    private boolean f91247g = false;

    private TopicsSubscriber(FirebaseMessaging firebaseMessaging, Metadata metadata, TopicsStore topicsStore, GmsRpc gmsRpc, Context context, ScheduledExecutorService scheduledExecutorService) {
        this.f91244d = firebaseMessaging;
        this.f91242b = metadata;
        this.f91248h = topicsStore;
        this.f91243c = gmsRpc;
        this.f91241a = context;
        this.f91246f = scheduledExecutorService;
    }

    /* JADX INFO: renamed from: b */
    private static void m85500b(Task task) throws IOException {
        try {
            Tasks.await(task, 30L, TimeUnit.SECONDS);
        } catch (InterruptedException e3) {
            e = e3;
            throw new IOException("SERVICE_NOT_AVAILABLE", e);
        } catch (ExecutionException e4) {
            Throwable cause = e4.getCause();
            if (cause instanceof IOException) {
                throw ((IOException) cause);
            }
            if (!(cause instanceof RuntimeException)) {
                throw new IOException(e4);
            }
            throw ((RuntimeException) cause);
        } catch (TimeoutException e5) {
            e = e5;
            throw new IOException("SERVICE_NOT_AVAILABLE", e);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m85501c(String str) throws IOException {
        m85500b(this.f91243c.m85361m(this.f91244d.m85325k(), str));
    }

    /* JADX INFO: renamed from: d */
    private void m85502d(String str) throws IOException {
        m85500b(this.f91243c.m85362n(this.f91244d.m85325k(), str));
    }

    /* JADX INFO: renamed from: e */
    static Task m85503e(final FirebaseMessaging firebaseMessaging, final Metadata metadata, final GmsRpc gmsRpc, final Context context, final ScheduledExecutorService scheduledExecutorService) {
        return Tasks.call(scheduledExecutorService, new Callable() { // from class: com.google.firebase.messaging.d0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return TopicsSubscriber.m85505i(context, scheduledExecutorService, firebaseMessaging, metadata, gmsRpc);
            }
        });
    }

    /* JADX INFO: renamed from: g */
    static boolean m85504g() {
        return Log.isLoggable("FirebaseMessaging", 3) || (Build.VERSION.SDK_INT == 23 && Log.isLoggable("FirebaseMessaging", 3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static /* synthetic */ TopicsSubscriber m85505i(Context context, ScheduledExecutorService scheduledExecutorService, FirebaseMessaging firebaseMessaging, Metadata metadata, GmsRpc gmsRpc) {
        return new TopicsSubscriber(firebaseMessaging, metadata, TopicsStore.m85495a(context, scheduledExecutorService), gmsRpc, context, scheduledExecutorService);
    }

    /* JADX INFO: renamed from: j */
    private void m85506j(TopicOperation topicOperation) {
        synchronized (this.f91245e) {
            try {
                String strM85494e = topicOperation.m85494e();
                if (this.f91245e.containsKey(strM85494e)) {
                    ArrayDeque arrayDeque = (ArrayDeque) this.f91245e.get(strM85494e);
                    TaskCompletionSource taskCompletionSource = (TaskCompletionSource) arrayDeque.poll();
                    if (taskCompletionSource != null) {
                        taskCompletionSource.setResult(null);
                    }
                    if (arrayDeque.isEmpty()) {
                        this.f91245e.remove(strM85494e);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    private void m85507n() {
        if (m85509h()) {
            return;
        }
        m85515q(0L);
    }

    /* JADX INFO: renamed from: f */
    boolean m85508f() {
        return this.f91248h.m85497b() != null;
    }

    /* JADX INFO: renamed from: h */
    synchronized boolean m85509h() {
        return this.f91247g;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002c  */
    /* JADX INFO: renamed from: k */
    boolean m85510k(TopicOperation topicOperation) throws IOException {
        byte b3;
        try {
            String strM85492b = topicOperation.m85492b();
            int iHashCode = strM85492b.hashCode();
            if (iHashCode != 83) {
                if (iHashCode == 85 && strM85492b.equals("U")) {
                    b3 = 1;
                } else {
                    b3 = -1;
                }
            } else if (strM85492b.equals("S")) {
                b3 = 0;
            } else {
                b3 = -1;
            }
            if (b3 == 0) {
                m85501c(topicOperation.m85493c());
                if (m85504g()) {
                    Log.d("FirebaseMessaging", "Subscribe to topic: " + topicOperation.m85493c() + " succeeded.");
                }
            } else if (b3 == 1) {
                m85502d(topicOperation.m85493c());
                if (m85504g()) {
                    Log.d("FirebaseMessaging", "Unsubscribe from topic: " + topicOperation.m85493c() + " succeeded.");
                }
            } else if (m85504g()) {
                Log.d("FirebaseMessaging", "Unknown topic operation" + topicOperation + ".");
            }
            return true;
        } catch (IOException e3) {
            if (!"SERVICE_NOT_AVAILABLE".equals(e3.getMessage()) && !"INTERNAL_SERVER_ERROR".equals(e3.getMessage()) && !"TOO_MANY_SUBSCRIBERS".equals(e3.getMessage())) {
                if (e3.getMessage() != null) {
                    throw e3;
                }
                Log.e("FirebaseMessaging", "Topic operation failed without exception message. Will retry Topic operation.");
                return false;
            }
            Log.e("FirebaseMessaging", "Topic operation failed: " + e3.getMessage() + ". Will retry Topic operation.");
            return false;
        }
    }

    /* JADX INFO: renamed from: l */
    void m85511l(Runnable runnable, long j3) {
        this.f91246f.schedule(runnable, j3, TimeUnit.SECONDS);
    }

    /* JADX INFO: renamed from: m */
    synchronized void m85512m(boolean z2) {
        this.f91247g = z2;
    }

    /* JADX INFO: renamed from: o */
    void m85513o() {
        if (m85508f()) {
            m85507n();
        }
    }

    /* JADX INFO: renamed from: p */
    boolean m85514p() {
        while (true) {
            synchronized (this) {
                try {
                    TopicOperation topicOperationM85497b = this.f91248h.m85497b();
                    if (topicOperationM85497b == null) {
                        if (m85504g()) {
                            Log.d("FirebaseMessaging", "topic sync succeeded");
                        }
                        return true;
                    }
                    if (!m85510k(topicOperationM85497b)) {
                        return false;
                    }
                    this.f91248h.m85498d(topicOperationM85497b);
                    m85506j(topicOperationM85497b);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: q */
    void m85515q(long j3) {
        m85511l(new TopicsSyncTask(this, this.f91241a, this.f91242b, Math.min(Math.max(30L, 2 * j3), f91240i)), j3);
        m85512m(true);
    }
}
