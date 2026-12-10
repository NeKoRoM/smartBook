package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class zzghu {

    @Nullable
    private zzgie zza = null;

    @Nullable
    private zzgwv zzb = null;

    @Nullable
    private Integer zzc = null;

    private zzghu() {
    }

    /* synthetic */ zzghu(zzghv zzghvVar) {
    }

    public final zzghu zza(@Nullable Integer num) {
        this.zzc = num;
        return this;
    }

    public final zzghu zzb(zzgwv zzgwvVar) {
        this.zzb = zzgwvVar;
        return this;
    }

    public final zzghu zzc(zzgie zzgieVar) {
        this.zza = zzgieVar;
        return this;
    }

    public final zzghw zzd() throws GeneralSecurityException {
        zzgwv zzgwvVar;
        zzgwu zzgwuVarZzb;
        zzgie zzgieVar = this.zza;
        if (zzgieVar == null || (zzgwvVar = this.zzb) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }
        if (zzgieVar.zzb() != zzgwvVar.zza()) {
            throw new GeneralSecurityException("Key size mismatch");
        }
        if (zzgieVar.zza() && this.zzc == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (!this.zza.zza() && this.zzc != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (this.zza.zzd() == zzgic.zzc) {
            zzgwuVarZzb = zzgoa.zza;
        } else if (this.zza.zzd() == zzgic.zzb) {
            zzgwuVarZzb = zzgoa.zza(this.zzc.intValue());
        } else {
            if (this.zza.zzd() != zzgic.zza) {
                throw new IllegalStateException("Unknown AesGcmParameters.Variant: ".concat(String.valueOf(this.zza.zzd())));
            }
            zzgwuVarZzb = zzgoa.zzb(this.zzc.intValue());
        }
        return new zzghw(this.zza, this.zzb, zzgwuVarZzb, this.zzc, null);
    }
}
