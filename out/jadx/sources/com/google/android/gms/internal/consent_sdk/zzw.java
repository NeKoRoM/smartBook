package com.google.android.gms.internal.consent_sdk;

import com.google.android.ump.ConsentInformation;
import java.util.HashSet;

/* JADX INFO: loaded from: classes2.dex */
final class zzw {
    private final zzx zza;
    private final zzch zzb;
    private int zzc = 0;
    private ConsentInformation.PrivacyOptionsRequirementStatus zzd = ConsentInformation.PrivacyOptionsRequirementStatus.UNKNOWN;

    zzw(zzx zzxVar, zzch zzchVar) {
        this.zza = zzxVar;
        this.zzb = zzchVar;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00b0  */
    final zzz zza() throws zzg {
        String str;
        int i3 = this.zzb.zzf;
        this.zza.zzc.zzh(i3 == 8);
        int i4 = i3 - 1;
        if (i3 == 0) {
            throw null;
        }
        switch (i4) {
            case 1:
            case 2:
            case 3:
                this.zzc = 3;
                break;
            case 4:
                this.zzc = 2;
                break;
            case 5:
                this.zzc = 1;
                break;
            case 6:
                throw new zzg(1, "Invalid response from server: ".concat(String.valueOf(this.zzb.zzc)));
            case 7:
                throw new zzg(3, "Publisher misconfiguration: ".concat(String.valueOf(this.zzb.zzc)));
            default:
                throw new zzg(1, "Invalid response from server.");
        }
        zzch zzchVar = this.zzb;
        int i5 = zzchVar.zzg;
        int i6 = i5 - 1;
        if (i5 == 0) {
            throw null;
        }
        if (i6 == 1) {
            this.zzd = ConsentInformation.PrivacyOptionsRequirementStatus.REQUIRED;
        } else {
            if (i6 != 2) {
                throw new zzg(1, "Invalid response from server.");
            }
            this.zzd = ConsentInformation.PrivacyOptionsRequirementStatus.NOT_REQUIRED;
        }
        String str2 = zzchVar.zza;
        zzbm zzbmVar = str2 == null ? null : new zzbm(zzchVar.zzb, str2);
        this.zza.zzc.zzj(new HashSet(zzchVar.zzd));
        for (zzcg zzcgVar : this.zzb.zze) {
            int i7 = zzcgVar.zzb;
            int i8 = i7 - 1;
            if (i7 == 0) {
                throw null;
            }
            if (i8 == 0) {
                str = null;
            } else if (i8 == 1) {
                str = "write";
            } else if (i8 != 2) {
                str = null;
            } else {
                str = "clear";
            }
            if (str != null) {
                zzx zzxVar = this.zza;
                zzxVar.zza.zzb(str, zzcgVar.zza, zzxVar.zzb);
            }
        }
        return new zzz(this.zzc, this.zzd, zzbmVar, null);
    }
}
