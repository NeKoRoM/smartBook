package com.google.android.gms.internal.mlkit_language_id;

import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.encoders.json.JsonDataEncoderBuilder;
import com.json.C13832nb;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes6.dex */
public final class zzli implements zzkz {
    private final zzhw zza;
    private zzjt zzb = new zzjt();

    private zzli(zzhw zzhwVar, int i3) {
        this.zza = zzhwVar;
        zzlr.zza();
    }

    public static zzkz zze(zzhw zzhwVar) {
        return new zzli(zzhwVar, 0);
    }

    @Override // com.google.android.gms.internal.mlkit_language_id.zzkz
    public final zzkz zza(zzhv zzhvVar) {
        this.zza.zzd(zzhvVar);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_language_id.zzkz
    public final zzkz zzb(zzjt zzjtVar) {
        this.zzb = zzjtVar;
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_language_id.zzkz
    public final String zzc() {
        zzjv zzjvVarZzd = this.zza.zzg().zzd();
        return (zzjvVarZzd == null || zzj.zzb(zzjvVarZzd.zzk())) ? "NA" : (String) Preconditions.checkNotNull(zzjvVarZzd.zzk());
    }

    @Override // com.google.android.gms.internal.mlkit_language_id.zzkz
    public final byte[] zzd(int i3, boolean z2) {
        this.zzb.zzf(Boolean.valueOf(1 == (i3 ^ 1)));
        this.zzb.zze(Boolean.FALSE);
        this.zza.zzf(this.zzb.zzm());
        try {
            zzlr.zza();
            if (i3 == 0) {
                return new JsonDataEncoderBuilder().m84971i(zzgk.zza).m84972j(true).m84970h().mo84952a(this.zza.zzg()).getBytes(C13832nb.f102272N);
            }
            zzhy zzhyVarZzg = this.zza.zzg();
            zzap zzapVar = new zzap();
            zzgk.zza.configure(zzapVar);
            return zzapVar.zza().zza(zzhyVarZzg);
        } catch (UnsupportedEncodingException e3) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e3);
        }
    }
}
