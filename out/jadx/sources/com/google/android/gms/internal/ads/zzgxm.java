package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes14.dex */
class zzgxm extends zzgxl {
    protected final byte[] zza;

    zzgxm(byte[] bArr) {
        super(null);
        bArr.getClass();
        this.zza = bArr;
    }

    @Override // com.google.android.gms.internal.ads.zzgxp
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzgxp) || zzd() != ((zzgxp) obj).zzd()) {
            return false;
        }
        if (zzd() == 0) {
            return true;
        }
        if (!(obj instanceof zzgxm)) {
            return obj.equals(this);
        }
        zzgxm zzgxmVar = (zzgxm) obj;
        int iZzr = zzr();
        int iZzr2 = zzgxmVar.zzr();
        if (iZzr == 0 || iZzr2 == 0 || iZzr == iZzr2) {
            return zzg(zzgxmVar, 0, zzd());
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzgxp
    public byte zza(int i3) {
        return this.zza[i3];
    }

    @Override // com.google.android.gms.internal.ads.zzgxp
    byte zzb(int i3) {
        return this.zza[i3];
    }

    protected int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzgxp
    public int zzd() {
        return this.zza.length;
    }

    @Override // com.google.android.gms.internal.ads.zzgxp
    protected void zze(byte[] bArr, int i3, int i4, int i5) {
        System.arraycopy(this.zza, i3, bArr, i4, i5);
    }

    @Override // com.google.android.gms.internal.ads.zzgxl
    final boolean zzg(zzgxp zzgxpVar, int i3, int i4) {
        if (i4 > zzgxpVar.zzd()) {
            throw new IllegalArgumentException("Length too large: " + i4 + zzd());
        }
        int i5 = i3 + i4;
        if (i5 > zzgxpVar.zzd()) {
            throw new IllegalArgumentException("Ran off end of other: " + i3 + ", " + i4 + ", " + zzgxpVar.zzd());
        }
        if (!(zzgxpVar instanceof zzgxm)) {
            return zzgxpVar.zzk(i3, i5).equals(zzk(0, i4));
        }
        zzgxm zzgxmVar = (zzgxm) zzgxpVar;
        byte[] bArr = this.zza;
        byte[] bArr2 = zzgxmVar.zza;
        int iZzc = zzc() + i4;
        int iZzc2 = zzc();
        int iZzc3 = zzgxmVar.zzc() + i3;
        while (iZzc2 < iZzc) {
            if (bArr[iZzc2] != bArr2[iZzc3]) {
                return false;
            }
            iZzc2++;
            iZzc3++;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzgxp
    protected final int zzi(int i3, int i4, int i5) {
        return zzgzk.zzb(i3, this.zza, zzc() + i4, i5);
    }

    @Override // com.google.android.gms.internal.ads.zzgxp
    protected final int zzj(int i3, int i4, int i5) {
        int iZzc = zzc() + i4;
        return zzhbz.zzf(i3, this.zza, iZzc, i5 + iZzc);
    }

    @Override // com.google.android.gms.internal.ads.zzgxp
    public final zzgxp zzk(int i3, int i4) {
        int iZzq = zzgxp.zzq(i3, i4, zzd());
        return iZzq == 0 ? zzgxp.zzb : new zzgxj(this.zza, zzc() + i3, iZzq);
    }

    @Override // com.google.android.gms.internal.ads.zzgxp
    public final zzgxv zzl() {
        return zzgxv.zzH(this.zza, zzc(), zzd(), true);
    }

    @Override // com.google.android.gms.internal.ads.zzgxp
    protected final String zzm(Charset charset) {
        return new String(this.zza, zzc(), zzd(), charset);
    }

    @Override // com.google.android.gms.internal.ads.zzgxp
    public final ByteBuffer zzn() {
        return ByteBuffer.wrap(this.zza, zzc(), zzd()).asReadOnlyBuffer();
    }

    @Override // com.google.android.gms.internal.ads.zzgxp
    final void zzo(zzgxg zzgxgVar) throws IOException {
        zzgxgVar.zza(this.zza, zzc(), zzd());
    }

    @Override // com.google.android.gms.internal.ads.zzgxp
    public final boolean zzp() {
        int iZzc = zzc();
        return zzhbz.zzi(this.zza, iZzc, zzd() + iZzc);
    }
}
