package com.google.firebase.messaging;

import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import android.util.Log;
import androidx.privacysandbox.ads.adservices.adid.ExecutorC3173e;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.drive.DriveFile;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public class FcmBroadcastProcessor {

    /* JADX INFO: renamed from: c */
    private static final Object f91163c = new Object();

    /* JADX INFO: renamed from: d */
    private static WithinAppServiceConnection f91164d;

    /* JADX INFO: renamed from: a */
    private final Context f91165a;

    /* JADX INFO: renamed from: b */
    private final Executor f91166b = new ExecutorC3173e();

    public FcmBroadcastProcessor(Context context) {
        this.f91165a = context;
    }

    /* JADX INFO: renamed from: e */
    private static Task m85276e(Context context, Intent intent, boolean z2) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Binding to service");
        }
        WithinAppServiceConnection withinAppServiceConnectionM85277f = m85277f(context, "com.google.firebase.MESSAGING_EVENT");
        if (!z2) {
            return withinAppServiceConnectionM85277f.m85542d(intent).continueWith(new ExecutorC3173e(), new Continuation() { // from class: com.google.firebase.messaging.g
                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    return FcmBroadcastProcessor.m85278g(task);
                }
            });
        }
        if (ServiceStarter.m85460b().m85464e(context)) {
            WakeLockHolder.m85532f(context, withinAppServiceConnectionM85277f, intent);
        } else {
            withinAppServiceConnectionM85277f.m85542d(intent);
        }
        return Tasks.forResult(-1);
    }

    /* JADX INFO: renamed from: f */
    private static WithinAppServiceConnection m85277f(Context context, String str) {
        WithinAppServiceConnection withinAppServiceConnection;
        synchronized (f91163c) {
            try {
                if (f91164d == null) {
                    f91164d = new WithinAppServiceConnection(context, str);
                }
                withinAppServiceConnection = f91164d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return withinAppServiceConnection;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static /* synthetic */ Integer m85278g(Task task) {
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static /* synthetic */ Integer m85279h(Context context, Intent intent) {
        return Integer.valueOf(ServiceStarter.m85460b().m85465g(context, intent));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static /* synthetic */ Integer m85280i(Task task) {
        return 403;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static /* synthetic */ Task m85281j(Context context, Intent intent, boolean z2, Task task) {
        return (PlatformVersion.isAtLeastO() && ((Integer) task.getResult()).intValue() == 402) ? m85276e(context, intent, z2).continueWith(new ExecutorC3173e(), new Continuation() { // from class: com.google.firebase.messaging.f
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task2) {
                return FcmBroadcastProcessor.m85280i(task2);
            }
        }) : task;
    }

    /* JADX INFO: renamed from: k */
    public Task m85282k(Intent intent) {
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        return m85283l(this.f91165a, intent);
    }

    /* JADX INFO: renamed from: l */
    public Task m85283l(final Context context, final Intent intent) {
        boolean z2 = PlatformVersion.isAtLeastO() && context.getApplicationInfo().targetSdkVersion >= 26;
        final boolean z3 = (intent.getFlags() & DriveFile.MODE_READ_ONLY) != 0;
        return (!z2 || z3) ? Tasks.call(this.f91166b, new Callable() { // from class: com.google.firebase.messaging.d
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return FcmBroadcastProcessor.m85279h(context, intent);
            }
        }).continueWithTask(this.f91166b, new Continuation() { // from class: com.google.firebase.messaging.e
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                return FcmBroadcastProcessor.m85281j(context, intent, z3, task);
            }
        }) : m85276e(context, intent, z3);
    }
}
