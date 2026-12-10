package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class zzgib {

    @Nullable
    private Integer zza = null;

    @Nullable
    private Integer zzb = null;

    @Nullable
    private Integer zzc = null;
    private zzgic zzd = zzgic.zzc;

    private zzgib() {
    }

    /* synthetic */ zzgib(zzgid zzgidVar) {
    }

    public final zzgib zza(int i3) throws GeneralSecurityException {
        this.zzb = 12;
        return this;
    }

    public final zzgib zzb(int i3) throws GeneralSecurityException {
        if (i3 != 16 && i3 != 24 && i3 != 32) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(i3)));
        }
        this.zza = Integer.valueOf(i3);
        return this;
    }

    public final zzgib zzc(int i3) throws GeneralSecurityException {
        this.zzc = 16;
        return this;
    }

    public final zzgib zzd(zzgic zzgicVar) {
        this.zzd = zzgicVar;
        return this;
    }

    public final zzgie zze() throws GeneralSecurityException {
        Integer num = this.zza;
        if (num == null) {
            throw new GeneralSecurityException("Key size is not set");
        }
        if (this.zzd == null) {
            throw new GeneralSecurityException("Variant is not set");
        }
        if (this.zzb == null) {
            throw new GeneralSecurityException("IV size is not set");
        }
        if (this.zzc == null) {
            throw new GeneralSecurityException("Tag size is not set");
        }
        int iIntValue = num.intValue();
        this.zzb.intValue();
        this.zzc.intValue();
        return new zzgie(iIntValue, 12, 16, this.zzd, null);
    }
}
