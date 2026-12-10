package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes12.dex */
public final class zzfpp {
    public static final /* synthetic */ int zza = 0;
    private static volatile int zzf = 1;
    private final Context zzb;
    private final Executor zzc;
    private final Task zzd;
    private final boolean zze;

    public zzfpp(@NonNull Context context, @NonNull Executor executor, @NonNull Task task, boolean z2) {
        this.zzb = context;
        this.zzc = executor;
        this.zzd = task;
        this.zze = z2;
    }

    public static zzfpp zza(@NonNull final Context context, @NonNull Executor executor, boolean z2) {
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        if (z2) {
            executor.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfpn
                @Override // java.lang.Runnable
                public final void run() {
                    taskCompletionSource.setResult(zzfrr.zzb(context, "GLAS", null));
                }
            });
        } else {
            executor.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfpo
                @Override // java.lang.Runnable
                public final void run() {
                    taskCompletionSource.setResult(zzfrr.zzc());
                }
            });
        }
        return new zzfpp(context, executor, taskCompletionSource.getTask(), z2);
    }

    static void zzg(int i3) {
        zzf = i3;
    }

    private final Task zzh(final int i3, long j3, Exception exc, String str, Map map, String str2) {
        if (!this.zze) {
            return this.zzd.continueWith(this.zzc, new Continuation() { // from class: com.google.android.gms.internal.ads.zzfpl
                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    return Boolean.valueOf(task.isSuccessful());
                }
            });
        }
        Context context = this.zzb;
        final zzarl zzarlVarZza = zzarp.zza();
        zzarlVarZza.zza(context.getPackageName());
        zzarlVarZza.zze(j3);
        zzarlVarZza.zzg(zzf);
        if (exc != null) {
            StringWriter stringWriter = new StringWriter();
            exc.printStackTrace(new PrintWriter(stringWriter));
            zzarlVarZza.zzf(stringWriter.toString());
            zzarlVarZza.zzd(exc.getClass().getName());
        }
        if (str2 != null) {
            zzarlVarZza.zzb(str2);
        }
        if (str != null) {
            zzarlVarZza.zzc(str);
        }
        return this.zzd.continueWith(this.zzc, new Continuation() { // from class: com.google.android.gms.internal.ads.zzfpm
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                int i4 = zzfpp.zza;
                if (!task.isSuccessful()) {
                    return Boolean.FALSE;
                }
                int i5 = i3;
                zzfrp zzfrpVarZza = ((zzfrr) task.getResult()).zza(((zzarp) zzarlVarZza.zzbr()).zzaV());
                zzfrpVarZza.zza(i5);
                zzfrpVarZza.zzc();
                return Boolean.TRUE;
            }
        });
    }

    public final Task zzb(int i3, String str) {
        return zzh(i3, 0L, null, null, null, str);
    }

    public final Task zzc(int i3, long j3, Exception exc) {
        return zzh(i3, j3, exc, null, null, null);
    }

    public final Task zzd(int i3, long j3) {
        return zzh(i3, j3, null, null, null, null);
    }

    public final Task zze(int i3, long j3, String str) {
        return zzh(i3, j3, null, null, null, str);
    }

    public final Task zzf(int i3, long j3, String str, Map map) {
        return zzh(i3, j3, null, str, null, null);
    }
}
