package com.google.firebase.messaging;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.stats.WakeLock;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
final class WakeLockHolder {

    /* JADX INFO: renamed from: a */
    static final long f91259a = TimeUnit.MINUTES.toMillis(1);

    /* JADX INFO: renamed from: b */
    private static final Object f91260b = new Object();

    /* JADX INFO: renamed from: c */
    private static WakeLock f91261c;

    /* JADX INFO: renamed from: b */
    private static void m85528b(Context context) {
        if (f91261c == null) {
            WakeLock wakeLock = new WakeLock(context, 1, "wake:com.google.firebase.iid.WakeLockHolder");
            f91261c = wakeLock;
            wakeLock.setReferenceCounted(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: c */
    public static void m85529c(Intent intent) {
        synchronized (f91260b) {
            try {
                if (f91261c != null && m85530d(intent)) {
                    m85533g(intent, false);
                    f91261c.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    static boolean m85530d(Intent intent) {
        return intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
    }

    /* JADX INFO: renamed from: f */
    static void m85532f(Context context, WithinAppServiceConnection withinAppServiceConnection, final Intent intent) {
        synchronized (f91260b) {
            try {
                m85528b(context);
                boolean zM85530d = m85530d(intent);
                m85533g(intent, true);
                if (!zM85530d) {
                    f91261c.acquire(f91259a);
                }
                withinAppServiceConnection.m85542d(intent).addOnCompleteListener(new OnCompleteListener() { // from class: com.google.firebase.messaging.e0
                    @Override // com.google.android.gms.tasks.OnCompleteListener
                    public final void onComplete(Task task) {
                        WakeLockHolder.m85529c(intent);
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    private static void m85533g(Intent intent, boolean z2) {
        intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", z2);
    }

    /* JADX INFO: renamed from: h */
    static ComponentName m85534h(Context context, Intent intent) {
        synchronized (f91260b) {
            try {
                m85528b(context);
                boolean zM85530d = m85530d(intent);
                m85533g(intent, true);
                ComponentName componentNameStartService = context.startService(intent);
                if (componentNameStartService == null) {
                    return null;
                }
                if (!zM85530d) {
                    f91261c.acquire(f91259a);
                }
                return componentNameStartService;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
