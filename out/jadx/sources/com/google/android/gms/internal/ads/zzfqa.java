package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ShowFirstParty;

/* JADX INFO: loaded from: classes2.dex */
@ShowFirstParty
public final class zzfqa {
    private final Context zza;
    private final Looper zzb;

    public zzfqa(@NonNull Context context, @NonNull Looper looper) {
        this.zza = context;
        this.zzb = looper;
    }

    public final void zza(@NonNull String str) {
        zzfqn zzfqnVarZza = zzfqq.zza();
        zzfqnVarZza.zza(this.zza.getPackageName());
        zzfqnVarZza.zzc(2);
        zzfqk zzfqkVarZza = zzfqm.zza();
        zzfqkVarZza.zza(str);
        zzfqkVarZza.zzb(2);
        zzfqnVarZza.zzb(zzfqkVarZza);
        new zzfqb(this.zza, this.zzb, (zzfqq) zzfqnVarZza.zzbr()).zza();
    }
}
