package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.util.Base64;
import androidx.annotation.Nullable;
import com.facebook.ads.AdError;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.IOException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgb extends zzfw {

    @Nullable
    private zzgi zza;

    @Nullable
    private byte[] zzb;
    private int zzc;
    private int zzd;

    public zzgb() {
        super(false);
    }

    @Override // com.google.android.gms.internal.ads.zzn
    public final int zza(byte[] bArr, int i3, int i4) {
        if (i4 == 0) {
            return 0;
        }
        int i5 = this.zzd;
        if (i5 == 0) {
            return -1;
        }
        int iMin = Math.min(i4, i5);
        byte[] bArr2 = this.zzb;
        int i6 = zzen.zza;
        System.arraycopy(bArr2, this.zzc, bArr, i3, iMin);
        this.zzc += iMin;
        this.zzd -= iMin;
        zzg(iMin);
        return iMin;
    }

    @Override // com.google.android.gms.internal.ads.zzgd
    public final long zzb(zzgi zzgiVar) throws IOException {
        zzi(zzgiVar);
        this.zza = zzgiVar;
        Uri uriNormalizeScheme = zzgiVar.zza.normalizeScheme();
        String scheme = uriNormalizeScheme.getScheme();
        zzdb.zze("data".equals(scheme), "Unsupported scheme: ".concat(String.valueOf(scheme)));
        String schemeSpecificPart = uriNormalizeScheme.getSchemeSpecificPart();
        int i3 = zzen.zza;
        String[] strArrSplit = schemeSpecificPart.split(StringUtils.COMMA, -1);
        if (strArrSplit.length != 2) {
            throw zzbh.zzb("Unexpected URI format: ".concat(String.valueOf(uriNormalizeScheme)), null);
        }
        String str = strArrSplit[1];
        if (strArrSplit[0].contains(";base64")) {
            try {
                this.zzb = Base64.decode(str, 0);
            } catch (IllegalArgumentException e3) {
                throw zzbh.zzb("Error while parsing Base64 encoded string: ".concat(String.valueOf(str)), e3);
            }
        } else {
            this.zzb = URLDecoder.decode(str, StandardCharsets.US_ASCII.name()).getBytes(StandardCharsets.UTF_8);
        }
        long j3 = zzgiVar.zze;
        int length = this.zzb.length;
        if (j3 > length) {
            this.zzb = null;
            throw new zzge(AdError.REMOTE_ADS_SERVICE_ERROR);
        }
        int i4 = (int) j3;
        this.zzc = i4;
        int i5 = length - i4;
        this.zzd = i5;
        long j4 = zzgiVar.zzf;
        if (j4 != -1) {
            this.zzd = (int) Math.min(i5, j4);
        }
        zzj(zzgiVar);
        long j5 = zzgiVar.zzf;
        return j5 != -1 ? j5 : this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzgd
    @Nullable
    public final Uri zzc() {
        zzgi zzgiVar = this.zza;
        if (zzgiVar != null) {
            return zzgiVar.zza;
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzgd
    public final void zzd() {
        if (this.zzb != null) {
            this.zzb = null;
            zzh();
        }
        this.zza = null;
    }
}
