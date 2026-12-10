package com.google.android.gms.internal.mlkit_common;

import androidx.annotation.Nullable;
import com.google.firebase.encoders.annotations.Encodable;
import com.google.protobuf.DescriptorProtos;
import com.json.mediationsdk.utils.IronSourceConstants;

/* JADX INFO: loaded from: classes4.dex */
@Encodable
public final class zzmy {
    private final zzqv zza;
    private final zzmv zzb;
    private final zznc zzc;
    private final zzmj zzd;
    private final zzlo zze;
    private final zzmp zzf;

    /* synthetic */ zzmy(zzmw zzmwVar, zzmx zzmxVar) {
        this.zza = zzmwVar.zza;
        this.zzb = zzmwVar.zzb;
        this.zzc = zzmwVar.zzc;
        this.zzd = zzmwVar.zzd;
        this.zze = zzmwVar.zze;
        this.zzf = zzmwVar.zzf;
    }

    @Nullable
    @zzbc(zza = 40)
    public final zzlo zza() {
        return this.zze;
    }

    @Nullable
    @zzbc(zza = DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER)
    public final zzmj zzb() {
        return this.zzd;
    }

    @Nullable
    @zzbc(zza = IronSourceConstants.SET_META_DATA_AFTER_INIT)
    public final zzmp zzc() {
        return this.zzf;
    }

    @Nullable
    @zzbc(zza = 2)
    public final zzmv zzd() {
        return this.zzb;
    }

    @Nullable
    @zzbc(zza = 3)
    public final zznc zze() {
        return this.zzc;
    }

    @Nullable
    @zzbc(zza = 1)
    public final zzqv zzf() {
        return this.zza;
    }
}
