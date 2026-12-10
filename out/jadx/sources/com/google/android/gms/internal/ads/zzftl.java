package com.google.android.gms.internal.ads;

import android.content.Context;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public final class zzftl extends zzftk {
    private static zzftl zzd;

    private zzftl(Context context) {
        super(context, "paidv1_id", "paidv1_creation_time", "PaidV1LifecycleImpl");
    }

    public static final zzftl zzj(Context context) {
        zzftl zzftlVar;
        synchronized (zzftl.class) {
            try {
                if (zzd == null) {
                    zzd = new zzftl(context);
                }
                zzftlVar = zzd;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzftlVar;
    }

    public final zzfth zzh(long j3, boolean z2) throws IOException {
        zzfth zzfthVarZzb;
        synchronized (zzftl.class) {
            zzfthVarZzb = zzb(null, null, j3, z2);
        }
        return zzfthVarZzb;
    }

    public final zzfth zzi(String str, String str2, long j3, boolean z2) throws IOException {
        zzfth zzfthVarZzb;
        synchronized (zzftl.class) {
            zzfthVarZzb = zzb(str, str2, j3, z2);
        }
        return zzfthVarZzb;
    }

    public final void zzk() throws IOException {
        synchronized (zzftl.class) {
            zzf(false);
        }
    }

    public final void zzl() throws IOException {
        synchronized (zzftl.class) {
            zzf(true);
        }
    }
}
