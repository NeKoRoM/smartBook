package com.google.android.gms.internal.mlkit_language_id_common;

import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.encoders.json.JsonDataEncoderBuilder;
import com.json.C13832nb;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes6.dex */
public final class zzll implements zzla {
    private final zzhz zza;
    private zzkc zzb = new zzkc();
    private final int zzc;

    private zzll(zzhz zzhzVar, int i3) {
        this.zza = zzhzVar;
        zzlu.zza();
        this.zzc = i3;
    }

    public static zzla zzf(zzhz zzhzVar) {
        return new zzll(zzhzVar, 0);
    }

    public static zzla zzg(zzhz zzhzVar, int i3) {
        return new zzll(zzhzVar, 1);
    }

    @Override // com.google.android.gms.internal.mlkit_language_id_common.zzla
    public final int zza() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.mlkit_language_id_common.zzla
    public final zzla zzb(zzhy zzhyVar) {
        this.zza.zzd(zzhyVar);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_language_id_common.zzla
    public final zzla zzc(zzkc zzkcVar) {
        this.zzb = zzkcVar;
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_language_id_common.zzla
    public final String zzd() {
        zzke zzkeVarZzd = this.zza.zzg().zzd();
        return (zzkeVarZzd == null || zzl.zzb(zzkeVarZzd.zzk())) ? "NA" : (String) Preconditions.checkNotNull(zzkeVarZzd.zzk());
    }

    @Override // com.google.android.gms.internal.mlkit_language_id_common.zzla
    public final byte[] zze(int i3, boolean z2) {
        this.zzb.zzf(Boolean.valueOf(1 == (i3 ^ 1)));
        this.zzb.zze(Boolean.FALSE);
        this.zza.zzf(this.zzb.zzm());
        try {
            zzlu.zza();
            if (i3 == 0) {
                return new JsonDataEncoderBuilder().m84971i(zzgl.zza).m84972j(true).m84970h().mo84952a(this.zza.zzg()).getBytes(C13832nb.f102272N);
            }
            zzib zzibVarZzg = this.zza.zzg();
            zzaq zzaqVar = new zzaq();
            zzgl.zza.configure(zzaqVar);
            return zzaqVar.zza().zza(zzibVarZzg);
        } catch (UnsupportedEncodingException e3) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e3);
        }
    }
}
