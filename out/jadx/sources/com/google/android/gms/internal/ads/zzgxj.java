package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzgxj extends zzgxm {
    private final int zzc;
    private final int zzd;

    zzgxj(byte[] bArr, int i3, int i4) {
        super(bArr);
        zzgxp.zzq(i3, i3 + i4, bArr.length);
        this.zzc = i3;
        this.zzd = i4;
    }

    @Override // com.google.android.gms.internal.ads.zzgxm, com.google.android.gms.internal.ads.zzgxp
    public final byte zza(int i3) {
        zzgxp.zzy(i3, this.zzd);
        return ((zzgxm) this).zza[this.zzc + i3];
    }

    @Override // com.google.android.gms.internal.ads.zzgxm, com.google.android.gms.internal.ads.zzgxp
    final byte zzb(int i3) {
        return ((zzgxm) this).zza[this.zzc + i3];
    }

    @Override // com.google.android.gms.internal.ads.zzgxm
    protected final int zzc() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzgxm, com.google.android.gms.internal.ads.zzgxp
    public final int zzd() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzgxm, com.google.android.gms.internal.ads.zzgxp
    protected final void zze(byte[] bArr, int i3, int i4, int i5) {
        System.arraycopy(((zzgxm) this).zza, this.zzc + i3, bArr, i4, i5);
    }
}
