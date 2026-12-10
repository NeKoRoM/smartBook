package com.google.mlkit.p202nl.translate.internal;

import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.mlkit_translate.zzbm;
import com.google.android.gms.internal.mlkit_translate.zze;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.model.DownloadConditions;
import com.google.mlkit.common.sdkinternal.MLTaskExecutor;

/* JADX INFO: loaded from: classes10.dex */
public final class zzab {

    /* JADX INFO: renamed from: e */
    private static final GmsLogger f93551e = new GmsLogger("TranslateModelLoader", "");

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f93552f = 0;

    /* JADX INFO: renamed from: a */
    private final zzh f93553a;

    /* JADX INFO: renamed from: b */
    private final zzy f93554b;

    /* JADX INFO: renamed from: c */
    private Task f93555c;

    /* JADX INFO: renamed from: d */
    private CancellationTokenSource f93556d;

    /* synthetic */ zzab(zzh zzhVar, zzy zzyVar, zzaa zzaaVar) {
        this.f93553a = zzhVar;
        this.f93554b = zzyVar;
    }

    /* JADX INFO: renamed from: g */
    private final void m87900g() throws MlKitException {
        if (this.f93553a.m87940j()) {
            return;
        }
        f93551e.m74616d("TranslateModelLoader", "No existing model file");
        throw new MlKitException("No existing model file", 13);
    }

    /* JADX INFO: renamed from: a */
    final /* synthetic */ Task m87901a(DownloadConditions downloadConditions, Task task) {
        return task.isCanceled() ? Tasks.forResult(zze.zzb()) : this.f93553a.m87931a(downloadConditions);
    }

    /* JADX INFO: renamed from: b */
    public final Task m87902b(final DownloadConditions downloadConditions) {
        Preconditions.checkHandlerThread(MLTaskExecutor.m87742b().m87745a());
        if (this.f93555c == null) {
            f93551e.m74616d("TranslateModelLoader", "Initial loading, check for model updates.");
            CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
            this.f93556d = cancellationTokenSource;
            final TaskCompletionSource taskCompletionSource = new TaskCompletionSource(cancellationTokenSource.getToken());
            MLTaskExecutor.m87742b().m87748e(new Runnable() { // from class: com.google.mlkit.nl.translate.internal.zzu
                @Override // java.lang.Runnable
                public final void run() {
                    int i3 = zzab.f93552f;
                    taskCompletionSource.trySetResult(null);
                }
            }, (long) (this.f93554b.f93633a * 1000.0d));
            this.f93555c = taskCompletionSource.getTask().continueWithTask(zzbm.zza(), new Continuation() { // from class: com.google.mlkit.nl.translate.internal.zzv
                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    return this.f93629a.m87901a(downloadConditions, task);
                }
            }).continueWith(zzbm.zza(), new Continuation() { // from class: com.google.mlkit.nl.translate.internal.zzw
                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) throws MlKitException {
                    this.f93631a.m87903c(task);
                    return null;
                }
            });
        }
        return this.f93555c.continueWith(zzbm.zza(), new Continuation() { // from class: com.google.mlkit.nl.translate.internal.zzx
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                return this.f93632a.m87904d(task);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    final /* synthetic */ Void m87903c(Task task) throws MlKitException {
        this.f93555c = null;
        Exception exception = task.getException();
        if (exception != null) {
            zzy.m87978b(this.f93554b);
        }
        if (exception != null || !((zze) task.getResult()).zza()) {
            throw new MlKitException("Model not downloaded.", 13, exception);
        }
        this.f93554b.f93633a = 0.0d;
        m87900g();
        return null;
    }

    /* JADX INFO: renamed from: d */
    final /* synthetic */ Void m87904d(Task task) throws MlKitException {
        if (task.isSuccessful()) {
            return (Void) task.getResult();
        }
        try {
            f93551e.m74616d("TranslateModelLoader", "Try to load newly downloaded model file.");
            if (this.f93553a.m87932b() != null) {
                return null;
            }
            throw new MlKitException("Newly downloaded model file could not be loaded.", 13);
        } catch (MlKitException unused) {
            f93551e.m74616d("TranslateModelLoader", "Loading existing model file.");
            m87900g();
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m87905e() {
        CancellationTokenSource cancellationTokenSource = this.f93556d;
        if (cancellationTokenSource != null) {
            cancellationTokenSource.cancel();
        }
        this.f93553a.m87936f();
        this.f93555c = null;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m87906f() {
        return this.f93553a.m87940j();
    }
}
