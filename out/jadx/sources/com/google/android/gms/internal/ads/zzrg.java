package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
final class zzrg extends zzcn {
    private int zzd;
    private int zze;
    private boolean zzf;
    private int zzg;
    private byte[] zzh = zzen.zzf;
    private int zzi;
    private long zzj;

    @Override // com.google.android.gms.internal.ads.zzcn, com.google.android.gms.internal.ads.zzcm
    public final ByteBuffer zzb() {
        int i3;
        if (super.zzh() && (i3 = this.zzi) > 0) {
            zzj(i3).put(this.zzh, 0, this.zzi).flip();
            this.zzi = 0;
        }
        return super.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzcm
    public final void zze(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i3 = iLimit - iPosition;
        if (i3 == 0) {
            return;
        }
        int iMin = Math.min(i3, this.zzg);
        this.zzj += (long) (iMin / this.zzb.zze);
        this.zzg -= iMin;
        byteBuffer.position(iPosition + iMin);
        if (this.zzg <= 0) {
            int i4 = i3 - iMin;
            int length = (this.zzi + i4) - this.zzh.length;
            ByteBuffer byteBufferZzj = zzj(length);
            int iMax = Math.max(0, Math.min(length, this.zzi));
            byteBufferZzj.put(this.zzh, 0, iMax);
            int iMax2 = Math.max(0, Math.min(length - iMax, i4));
            byteBuffer.limit(byteBuffer.position() + iMax2);
            byteBufferZzj.put(byteBuffer);
            byteBuffer.limit(iLimit);
            int i5 = i4 - iMax2;
            int i6 = this.zzi - iMax;
            this.zzi = i6;
            byte[] bArr = this.zzh;
            System.arraycopy(bArr, iMax, bArr, 0, i6);
            byteBuffer.get(this.zzh, this.zzi, i5);
            this.zzi += i5;
            byteBufferZzj.flip();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcn, com.google.android.gms.internal.ads.zzcm
    public final boolean zzh() {
        return super.zzh() && this.zzi == 0;
    }

    @Override // com.google.android.gms.internal.ads.zzcn
    public final zzck zzi(zzck zzckVar) throws zzcl {
        if (zzckVar.zzd != 2) {
            throw new zzcl("Unhandled input format:", zzckVar);
        }
        this.zzf = true;
        return (this.zzd == 0 && this.zze == 0) ? zzck.zza : zzckVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcn
    protected final void zzk() {
        if (this.zzf) {
            this.zzf = false;
            int i3 = this.zze;
            int i4 = this.zzb.zze;
            this.zzh = new byte[i3 * i4];
            this.zzg = this.zzd * i4;
        }
        this.zzi = 0;
    }

    @Override // com.google.android.gms.internal.ads.zzcn
    protected final void zzl() {
        if (this.zzf) {
            int i3 = this.zzi;
            if (i3 > 0) {
                this.zzj += (long) (i3 / this.zzb.zze);
            }
            this.zzi = 0;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcn
    protected final void zzm() {
        this.zzh = zzen.zzf;
    }

    public final long zzo() {
        return this.zzj;
    }

    public final void zzp() {
        this.zzj = 0L;
    }

    public final void zzq(int i3, int i4) {
        this.zzd = i3;
        this.zze = i4;
    }
}
