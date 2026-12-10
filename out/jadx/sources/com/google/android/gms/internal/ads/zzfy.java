package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.facebook.ads.AdError;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfy extends zzfw {

    @Nullable
    private Uri zza;

    @Nullable
    private byte[] zzb;
    private int zzc;
    private int zzd;
    private boolean zze;
    private final zzfx zzf;

    public zzfy(byte[] bArr) {
        zzfx zzfxVar = new zzfx(bArr);
        super(false);
        this.zzf = zzfxVar;
        zzdb.zzd(bArr.length > 0);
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
        zzdb.zzb(bArr2);
        System.arraycopy(bArr2, this.zzc, bArr, i3, iMin);
        this.zzc += iMin;
        this.zzd -= iMin;
        zzg(iMin);
        return iMin;
    }

    @Override // com.google.android.gms.internal.ads.zzgd
    public final long zzb(zzgi zzgiVar) throws IOException {
        zzi(zzgiVar);
        this.zza = zzgiVar.zza;
        byte[] bArr = this.zzf.zza;
        this.zzb = bArr;
        long j3 = zzgiVar.zze;
        int length = bArr.length;
        if (j3 > length) {
            throw new zzge(AdError.REMOTE_ADS_SERVICE_ERROR);
        }
        int i3 = (int) j3;
        this.zzc = i3;
        int i4 = length - i3;
        this.zzd = i4;
        long j4 = zzgiVar.zzf;
        if (j4 != -1) {
            this.zzd = (int) Math.min(i4, j4);
        }
        this.zze = true;
        zzj(zzgiVar);
        long j5 = zzgiVar.zzf;
        return j5 != -1 ? j5 : this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzgd
    @Nullable
    public final Uri zzc() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzgd
    public final void zzd() {
        if (this.zze) {
            this.zze = false;
            zzh();
        }
        this.zza = null;
        this.zzb = null;
    }
}
