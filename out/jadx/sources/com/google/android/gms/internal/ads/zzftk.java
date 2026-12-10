package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
class zzftk {
    static final String zza = new UUID(0, 0).toString();
    final zzftj zzb;
    final zzfti zzc;
    private final String zzd;
    private final String zze;
    private final String zzf;
    private final String zzg;
    private final String zzh;

    zzftk(Context context, String str, String str2, String str3) {
        this.zzb = zzftj.zzb(context);
        this.zzc = zzfti.zza(context);
        this.zzd = str;
        this.zze = str.concat("_3p");
        this.zzf = str2;
        this.zzg = str2.concat("_3p");
        this.zzh = str3;
    }

    private final String zzh(String str, String str2, String str3) {
        if (str2 != null && str3 != null) {
            return UUID.nameUUIDFromBytes((str + str2 + str3).getBytes(StandardCharsets.UTF_8)).toString();
        }
        String str4 = this.zzh;
        StringBuilder sb = new StringBuilder();
        sb.append(str4);
        sb.append(": Invalid argument to generate PAIDv1 on 3p traffic, Ad ID is not null, package name is ");
        sb.append(str2 == null ? "null" : "not null");
        sb.append(", hashKey is ");
        sb.append(str3 == null ? "null" : "not null");
        throw new IllegalArgumentException(sb.toString());
    }

    final long zza(boolean z2) {
        return this.zzb.zza(z2 ? this.zzg : this.zzf, -1L);
    }

    final zzfth zzb(@Nullable String str, @Nullable String str2, long j3, boolean z2) throws IOException {
        if (str != null) {
            try {
                UUID.fromString(str);
                if (!str.equals(zza)) {
                    String strZze = zze(true);
                    String strZzc = this.zzb.zzc("paid_3p_hash_key", null);
                    if (strZze != null && strZzc != null && !strZze.equals(zzh(str, str2, strZzc))) {
                        return zzc(str, str2);
                    }
                }
            } catch (IllegalArgumentException unused) {
            }
            return new zzfth();
        }
        boolean z3 = str != null;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis < 0) {
            throw new IllegalStateException(this.zzh.concat(": Invalid negative current timestamp. Updating PAID failed"));
        }
        long jZza = zza(z3);
        if (jZza != -1) {
            if (jCurrentTimeMillis < jZza) {
                this.zzb.zzd(z3 ? this.zzg : this.zzf, Long.valueOf(jCurrentTimeMillis));
            } else if (jCurrentTimeMillis >= jZza + j3) {
                return zzc(str, str2);
            }
        }
        String strZze2 = zze(z3);
        return (strZze2 != null || z2) ? new zzfth(strZze2, Instant.ofEpochMilli(zza(z3))) : zzc(str, str2);
    }

    final zzfth zzc(String str, String str2) throws IOException {
        if (str == null) {
            return zzd(UUID.randomUUID().toString(), false);
        }
        String string = UUID.randomUUID().toString();
        this.zzb.zzd("paid_3p_hash_key", string);
        return zzd(zzh(str, str2, string), true);
    }

    final zzfth zzd(String str, boolean z2) throws IOException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis < 0) {
            throw new IllegalStateException(this.zzh.concat(": Invalid negative current timestamp. Updating PAID failed"));
        }
        this.zzb.zzd(z2 ? this.zzg : this.zzf, Long.valueOf(jCurrentTimeMillis));
        this.zzb.zzd(z2 ? this.zze : this.zzd, str);
        return new zzfth(str, Instant.ofEpochMilli(jCurrentTimeMillis));
    }

    final String zze(boolean z2) {
        return this.zzb.zzc(z2 ? this.zze : this.zzd, null);
    }

    final void zzf(boolean z2) throws IOException {
        this.zzb.zze(z2 ? this.zzg : this.zzf);
        this.zzb.zze(z2 ? this.zze : this.zzd);
    }

    final boolean zzg(boolean z2) {
        return this.zzb.zzg(this.zzd);
    }
}
