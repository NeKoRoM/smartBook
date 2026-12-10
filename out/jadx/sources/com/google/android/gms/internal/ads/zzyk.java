package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class zzyk {
    public final int zza;
    public final zzlr[] zzb;
    public final zzyd[] zzc;
    public final zzcd zzd;

    @Nullable
    public final Object zze;

    public zzyk(zzlr[] zzlrVarArr, zzyd[] zzydVarArr, zzcd zzcdVar, @Nullable Object obj) {
        int length = zzlrVarArr.length;
        zzdb.zzd(length == zzydVarArr.length);
        this.zzb = zzlrVarArr;
        this.zzc = (zzyd[]) zzydVarArr.clone();
        this.zzd = zzcdVar;
        this.zze = obj;
        this.zza = length;
    }

    public final boolean zza(@Nullable zzyk zzykVar, int i3) {
        return zzykVar != null && Objects.equals(this.zzb[i3], zzykVar.zzb[i3]) && Objects.equals(this.zzc[i3], zzykVar.zzc[i3]);
    }

    public final boolean zzb(int i3) {
        return this.zzb[i3] != null;
    }
}
