package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.json.C14170v8;

/* JADX INFO: loaded from: classes14.dex */
public final class zzado {
    public final zzadr zza;
    public final zzadr zzb;

    public zzado(zzadr zzadrVar, zzadr zzadrVar2) {
        this.zza = zzadrVar;
        this.zzb = zzadrVar2;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzado.class == obj.getClass()) {
            zzado zzadoVar = (zzado) obj;
            if (this.zza.equals(zzadoVar.zza) && this.zzb.equals(zzadoVar.zzb)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.zza.hashCode() * 31) + this.zzb.hashCode();
    }

    public final String toString() {
        zzadr zzadrVar = this.zza;
        zzadr zzadrVar2 = this.zzb;
        return C14170v8.i.f104246d + zzadrVar.toString() + (zzadrVar.equals(zzadrVar2) ? "" : ", ".concat(this.zzb.toString())) + C14170v8.i.f104248e;
    }
}
