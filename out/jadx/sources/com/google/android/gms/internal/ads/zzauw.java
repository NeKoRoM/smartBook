package com.google.android.gms.internal.ads;

import android.os.ConditionVariable;
import androidx.annotation.VisibleForTesting;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

/* JADX INFO: loaded from: classes9.dex */
public final class zzauw {

    @VisibleForTesting
    protected volatile Boolean zzb;
    private final zzawf zze;
    private static final ConditionVariable zzc = new ConditionVariable();

    @VisibleForTesting
    protected static volatile zzfrr zza = null;
    private static volatile Random zzd = null;

    public zzauw(zzawf zzawfVar) {
        this.zze = zzawfVar;
        zzawfVar.zzk().execute(new zzauv(this));
    }

    public static final int zzd() {
        try {
            return ThreadLocalRandom.current().nextInt();
        } catch (RuntimeException unused) {
            if (zzd == null) {
                synchronized (zzauw.class) {
                    try {
                        if (zzd == null) {
                            zzd = new Random();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return zzd.nextInt();
        }
    }

    public final void zzc(int i3, int i4, long j3, String str, Exception exc) {
        try {
            zzc.block();
            if (!this.zzb.booleanValue() || zza == null) {
                return;
            }
            zzarl zzarlVarZza = zzarp.zza();
            zzarlVarZza.zza(this.zze.zza.getPackageName());
            zzarlVarZza.zze(j3);
            if (str != null) {
                zzarlVarZza.zzb(str);
            }
            if (exc != null) {
                StringWriter stringWriter = new StringWriter();
                exc.printStackTrace(new PrintWriter(stringWriter));
                zzarlVarZza.zzf(stringWriter.toString());
                zzarlVarZza.zzd(exc.getClass().getName());
            }
            zzfrp zzfrpVarZza = zza.zza(((zzarp) zzarlVarZza.zzbr()).zzaV());
            zzfrpVarZza.zza(i3);
            if (i4 != -1) {
                zzfrpVarZza.zzb(i4);
            }
            zzfrpVarZza.zzc();
        } catch (Exception unused) {
        }
    }
}
