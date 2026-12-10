package com.google.android.gms.internal.ads;

import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: loaded from: classes12.dex */
public final class zzftq {
    public static ListenableFuture zza(Task task, CancellationTokenSource cancellationTokenSource) {
        final zzftp zzftpVar = new zzftp(task, null);
        task.addOnCompleteListener(zzgey.zzb(), new OnCompleteListener() { // from class: com.google.android.gms.internal.ads.zzfto
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task2) {
                zzftp zzftpVar2 = zzftpVar;
                if (task2.isCanceled()) {
                    zzftpVar2.cancel(false);
                    return;
                }
                if (task2.isSuccessful()) {
                    zzftpVar2.zzc(task2.getResult());
                    return;
                }
                Exception exception = task2.getException();
                if (exception == null) {
                    throw new IllegalStateException();
                }
                zzftpVar2.zzd(exception);
            }
        });
        return zzftpVar;
    }
}
