package com.google.android.gms.internal.ads;

import com.json.C14170v8;
import java.nio.ByteBuffer;
import java.util.Date;

/* JADX INFO: loaded from: classes5.dex */
public final class zzarf extends zzhfg {
    private Date zzg;
    private Date zzh;
    private long zzi;
    private long zzj;
    private double zzk;
    private float zzl;
    private zzhfq zzm;
    private long zzn;

    public zzarf() {
        super("mvhd");
        this.zzk = 1.0d;
        this.zzl = 1.0f;
        this.zzm = zzhfq.zza;
    }

    public final String toString() {
        return "MovieHeaderBox[creationTime=" + this.zzg + ";modificationTime=" + this.zzh + ";timescale=" + this.zzi + ";duration=" + this.zzj + ";rate=" + this.zzk + ";volume=" + this.zzl + ";matrix=" + this.zzm + ";nextTrackId=" + this.zzn + C14170v8.i.f104248e;
    }

    public final long zzc() {
        return this.zzj;
    }

    public final long zzd() {
        return this.zzi;
    }

    @Override // com.google.android.gms.internal.ads.zzhfe
    public final void zze(ByteBuffer byteBuffer) {
        zzh(byteBuffer);
        if (zzg() == 1) {
            this.zzg = zzhfl.zza(zzarb.zzf(byteBuffer));
            this.zzh = zzhfl.zza(zzarb.zzf(byteBuffer));
            this.zzi = zzarb.zze(byteBuffer);
            this.zzj = zzarb.zzf(byteBuffer);
        } else {
            this.zzg = zzhfl.zza(zzarb.zze(byteBuffer));
            this.zzh = zzhfl.zza(zzarb.zze(byteBuffer));
            this.zzi = zzarb.zze(byteBuffer);
            this.zzj = zzarb.zze(byteBuffer);
        }
        this.zzk = zzarb.zzb(byteBuffer);
        byte[] bArr = new byte[2];
        byteBuffer.get(bArr);
        this.zzl = ((short) ((bArr[1] & 255) | ((short) (65280 & (bArr[0] << 8))))) / 256.0f;
        zzarb.zzd(byteBuffer);
        zzarb.zze(byteBuffer);
        zzarb.zze(byteBuffer);
        this.zzm = new zzhfq(zzarb.zzb(byteBuffer), zzarb.zzb(byteBuffer), zzarb.zzb(byteBuffer), zzarb.zzb(byteBuffer), zzarb.zza(byteBuffer), zzarb.zza(byteBuffer), zzarb.zza(byteBuffer), zzarb.zzb(byteBuffer), zzarb.zzb(byteBuffer));
        byteBuffer.getInt();
        byteBuffer.getInt();
        byteBuffer.getInt();
        byteBuffer.getInt();
        byteBuffer.getInt();
        byteBuffer.getInt();
        this.zzn = zzarb.zze(byteBuffer);
    }
}
