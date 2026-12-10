package com.google.android.gms.internal.ads;

import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class zzacg implements zzacs {
    private final zzn zzb;
    private final long zzc;
    private long zzd;
    private int zzf;
    private int zzg;
    private byte[] zze = new byte[65536];
    private final byte[] zza = new byte[4096];

    static {
        zzax.zzb("media3.extractor");
    }

    public zzacg(zzn zznVar, long j3, long j4) {
        this.zzb = zznVar;
        this.zzd = j3;
        this.zzc = j4;
    }

    private final int zzp(byte[] bArr, int i3, int i4) {
        int i5 = this.zzg;
        if (i5 == 0) {
            return 0;
        }
        int iMin = Math.min(i5, i4);
        System.arraycopy(this.zze, 0, bArr, i3, iMin);
        zzu(iMin);
        return iMin;
    }

    private final int zzq(byte[] bArr, int i3, int i4, int i5, boolean z2) throws IOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int iZza = this.zzb.zza(bArr, i3 + i5, i4 - i5);
        if (iZza != -1) {
            return i5 + iZza;
        }
        if (i5 == 0 && z2) {
            return -1;
        }
        throw new EOFException();
    }

    private final int zzr(int i3) {
        int iMin = Math.min(this.zzg, i3);
        zzu(iMin);
        return iMin;
    }

    private final void zzs(int i3) {
        if (i3 != -1) {
            this.zzd += (long) i3;
        }
    }

    private final void zzt(int i3) {
        int i4 = this.zzf + i3;
        int length = this.zze.length;
        if (i4 > length) {
            this.zze = Arrays.copyOf(this.zze, Math.max(65536 + i4, Math.min(length + length, i4 + 524288)));
        }
    }

    private final void zzu(int i3) {
        int i4 = this.zzg - i3;
        this.zzg = i4;
        this.zzf = 0;
        byte[] bArr = this.zze;
        byte[] bArr2 = i4 < bArr.length + (-524288) ? new byte[65536 + i4] : bArr;
        System.arraycopy(bArr, i3, bArr2, 0, i4);
        this.zze = bArr2;
    }

    @Override // com.google.android.gms.internal.ads.zzacs, com.google.android.gms.internal.ads.zzn
    public final int zza(byte[] bArr, int i3, int i4) throws IOException {
        int iZzp = zzp(bArr, i3, i4);
        if (iZzp == 0) {
            iZzp = zzq(bArr, i3, i4, 0, true);
        }
        zzs(iZzp);
        return iZzp;
    }

    @Override // com.google.android.gms.internal.ads.zzacs
    public final int zzb(byte[] bArr, int i3, int i4) throws IOException {
        int iMin;
        zzt(i4);
        int i5 = this.zzg;
        int i6 = this.zzf;
        int i7 = i5 - i6;
        if (i7 == 0) {
            iMin = zzq(this.zze, i6, i4, 0, true);
            if (iMin == -1) {
                return -1;
            }
            this.zzg += iMin;
        } else {
            iMin = Math.min(i4, i7);
        }
        System.arraycopy(this.zze, this.zzf, bArr, i3, iMin);
        this.zzf += iMin;
        return iMin;
    }

    @Override // com.google.android.gms.internal.ads.zzacs
    public final int zzc(int i3) throws IOException {
        int iZzr = zzr(1);
        if (iZzr == 0) {
            iZzr = zzq(this.zza, 0, Math.min(1, 4096), 0, true);
        }
        zzs(iZzr);
        return iZzr;
    }

    @Override // com.google.android.gms.internal.ads.zzacs
    public final long zzd() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzacs
    public final long zze() {
        return this.zzd + ((long) this.zzf);
    }

    @Override // com.google.android.gms.internal.ads.zzacs
    public final long zzf() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzacs
    public final void zzg(int i3) throws IOException {
        zzl(i3, false);
    }

    @Override // com.google.android.gms.internal.ads.zzacs
    public final void zzh(byte[] bArr, int i3, int i4) throws IOException {
        zzm(bArr, i3, i4, false);
    }

    @Override // com.google.android.gms.internal.ads.zzacs
    public final void zzi(byte[] bArr, int i3, int i4) throws IOException {
        zzn(bArr, i3, i4, false);
    }

    @Override // com.google.android.gms.internal.ads.zzacs
    public final void zzj() {
        this.zzf = 0;
    }

    @Override // com.google.android.gms.internal.ads.zzacs
    public final void zzk(int i3) throws IOException {
        zzo(i3, false);
    }

    public final boolean zzl(int i3, boolean z2) throws IOException {
        zzt(i3);
        int iZzq = this.zzg - this.zzf;
        while (iZzq < i3) {
            iZzq = zzq(this.zze, this.zzf, i3, iZzq, z2);
            if (iZzq == -1) {
                return false;
            }
            this.zzg = this.zzf + iZzq;
        }
        this.zzf += i3;
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzacs
    public final boolean zzm(byte[] bArr, int i3, int i4, boolean z2) throws IOException {
        if (!zzl(i4, z2)) {
            return false;
        }
        System.arraycopy(this.zze, this.zzf - i4, bArr, i3, i4);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzacs
    public final boolean zzn(byte[] bArr, int i3, int i4, boolean z2) throws IOException {
        int iZzp = zzp(bArr, i3, i4);
        while (iZzp < i4 && iZzp != -1) {
            iZzp = zzq(bArr, i3, i4, iZzp, z2);
        }
        zzs(iZzp);
        return iZzp != -1;
    }

    public final boolean zzo(int i3, boolean z2) throws IOException {
        int iZzr = zzr(i3);
        while (iZzr < i3 && iZzr != -1) {
            iZzr = zzq(this.zza, -iZzr, Math.min(i3, iZzr + 4096), iZzr, false);
        }
        zzs(iZzr);
        return iZzr != -1;
    }
}
