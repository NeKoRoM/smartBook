package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
final class zzhba extends zzgxp {
    static final int[] zza = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};
    private final int zzc;
    private final zzgxp zzd;
    private final zzgxp zze;
    private final int zzf;
    private final int zzg;

    private zzhba(zzgxp zzgxpVar, zzgxp zzgxpVar2) {
        this.zzd = zzgxpVar;
        this.zze = zzgxpVar2;
        int iZzd = zzgxpVar.zzd();
        this.zzf = iZzd;
        this.zzc = iZzd + zzgxpVar2.zzd();
        this.zzg = Math.max(zzgxpVar.zzf(), zzgxpVar2.zzf()) + 1;
    }

    static zzgxp zzC(zzgxp zzgxpVar, zzgxp zzgxpVar2) {
        if (zzgxpVar2.zzd() == 0) {
            return zzgxpVar;
        }
        if (zzgxpVar.zzd() == 0) {
            return zzgxpVar2;
        }
        int iZzd = zzgxpVar.zzd() + zzgxpVar2.zzd();
        if (iZzd < 128) {
            return zzD(zzgxpVar, zzgxpVar2);
        }
        if (zzgxpVar instanceof zzhba) {
            zzhba zzhbaVar = (zzhba) zzgxpVar;
            if (zzhbaVar.zze.zzd() + zzgxpVar2.zzd() < 128) {
                return new zzhba(zzhbaVar.zzd, zzD(zzhbaVar.zze, zzgxpVar2));
            }
            if (zzhbaVar.zzd.zzf() > zzhbaVar.zze.zzf() && zzhbaVar.zzg > zzgxpVar2.zzf()) {
                return new zzhba(zzhbaVar.zzd, new zzhba(zzhbaVar.zze, zzgxpVar2));
            }
        }
        return iZzd >= zzc(Math.max(zzgxpVar.zzf(), zzgxpVar2.zzf()) + 1) ? new zzhba(zzgxpVar, zzgxpVar2) : zzhax.zza(new zzhax(null), zzgxpVar, zzgxpVar2);
    }

    private static zzgxp zzD(zzgxp zzgxpVar, zzgxp zzgxpVar2) {
        int iZzd = zzgxpVar.zzd();
        int iZzd2 = zzgxpVar2.zzd();
        byte[] bArr = new byte[iZzd + iZzd2];
        zzgxpVar.zzz(bArr, 0, 0, iZzd);
        zzgxpVar2.zzz(bArr, 0, iZzd, iZzd2);
        return new zzgxm(bArr);
    }

    static int zzc(int i3) {
        int[] iArr = zza;
        int length = iArr.length;
        if (i3 >= 47) {
            return Integer.MAX_VALUE;
        }
        return iArr[i3];
    }

    @Override // com.google.android.gms.internal.ads.zzgxp
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzgxp)) {
            return false;
        }
        zzgxp zzgxpVar = (zzgxp) obj;
        if (this.zzc != zzgxpVar.zzd()) {
            return false;
        }
        if (this.zzc == 0) {
            return true;
        }
        int iZzr = zzr();
        int iZzr2 = zzgxpVar.zzr();
        if (iZzr != 0 && iZzr2 != 0 && iZzr != iZzr2) {
            return false;
        }
        zzhaz zzhazVar = null;
        zzhay zzhayVar = new zzhay(this, zzhazVar);
        zzgxl zzgxlVarZza = zzhayVar.next();
        zzhay zzhayVar2 = new zzhay(zzgxpVar, zzhazVar);
        zzgxl zzgxlVarZza2 = zzhayVar2.next();
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            int iZzd = zzgxlVarZza.zzd() - i3;
            int iZzd2 = zzgxlVarZza2.zzd() - i4;
            int iMin = Math.min(iZzd, iZzd2);
            if (!(i3 == 0 ? zzgxlVarZza.zzg(zzgxlVarZza2, i4, iMin) : zzgxlVarZza2.zzg(zzgxlVarZza, i3, iMin))) {
                return false;
            }
            i5 += iMin;
            int i6 = this.zzc;
            if (i5 >= i6) {
                if (i5 == i6) {
                    return true;
                }
                throw new IllegalStateException();
            }
            if (iMin == iZzd) {
                zzgxlVarZza = zzhayVar.next();
                i3 = 0;
            } else {
                i3 += iMin;
                zzgxlVarZza = zzgxlVarZza;
            }
            if (iMin == iZzd2) {
                zzgxlVarZza2 = zzhayVar2.next();
                i4 = 0;
            } else {
                i4 += iMin;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgxp, java.lang.Iterable
    public final /* synthetic */ Iterator<Byte> iterator() {
        return new zzhaw(this);
    }

    @Override // com.google.android.gms.internal.ads.zzgxp
    public final byte zza(int i3) {
        zzgxp.zzy(i3, this.zzc);
        return zzb(i3);
    }

    @Override // com.google.android.gms.internal.ads.zzgxp
    final byte zzb(int i3) {
        int i4 = this.zzf;
        return i3 < i4 ? this.zzd.zzb(i3) : this.zze.zzb(i3 - i4);
    }

    @Override // com.google.android.gms.internal.ads.zzgxp
    public final int zzd() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzgxp
    protected final void zze(byte[] bArr, int i3, int i4, int i5) {
        int i6 = i3 + i5;
        int i7 = this.zzf;
        if (i6 <= i7) {
            this.zzd.zze(bArr, i3, i4, i5);
        } else {
            if (i3 >= i7) {
                this.zze.zze(bArr, i3 - i7, i4, i5);
                return;
            }
            int i8 = i7 - i3;
            this.zzd.zze(bArr, i3, i4, i8);
            this.zze.zze(bArr, 0, i4 + i8, i5 - i8);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgxp
    protected final int zzf() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.ads.zzgxp
    protected final boolean zzh() {
        return this.zzc >= zzc(this.zzg);
    }

    @Override // com.google.android.gms.internal.ads.zzgxp
    protected final int zzi(int i3, int i4, int i5) {
        int i6 = i4 + i5;
        int i7 = this.zzf;
        if (i6 <= i7) {
            return this.zzd.zzi(i3, i4, i5);
        }
        if (i4 >= i7) {
            return this.zze.zzi(i3, i4 - i7, i5);
        }
        int i8 = i7 - i4;
        return this.zze.zzi(this.zzd.zzi(i3, i4, i8), 0, i5 - i8);
    }

    @Override // com.google.android.gms.internal.ads.zzgxp
    protected final int zzj(int i3, int i4, int i5) {
        int i6 = i4 + i5;
        int i7 = this.zzf;
        if (i6 <= i7) {
            return this.zzd.zzj(i3, i4, i5);
        }
        if (i4 >= i7) {
            return this.zze.zzj(i3, i4 - i7, i5);
        }
        int i8 = i7 - i4;
        return this.zze.zzj(this.zzd.zzj(i3, i4, i8), 0, i5 - i8);
    }

    @Override // com.google.android.gms.internal.ads.zzgxp
    public final zzgxp zzk(int i3, int i4) {
        int iZzq = zzgxp.zzq(i3, i4, this.zzc);
        if (iZzq == 0) {
            return zzgxp.zzb;
        }
        if (iZzq == this.zzc) {
            return this;
        }
        int i5 = this.zzf;
        if (i4 <= i5) {
            return this.zzd.zzk(i3, i4);
        }
        if (i3 >= i5) {
            return this.zze.zzk(i3 - i5, i4 - i5);
        }
        zzgxp zzgxpVar = this.zzd;
        return new zzhba(zzgxpVar.zzk(i3, zzgxpVar.zzd()), this.zze.zzk(0, i4 - this.zzf));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzgxp
    public final zzgxv zzl() {
        boolean z2 = true;
        ArrayList<ByteBuffer> arrayList = new ArrayList();
        Object[] objArr = 0;
        zzhay zzhayVar = new zzhay(this, null);
        while (zzhayVar.hasNext()) {
            arrayList.add(zzhayVar.next().zzn());
        }
        int i3 = zzgxv.zzd;
        int i4 = 0;
        int iRemaining = 0;
        for (ByteBuffer byteBuffer : arrayList) {
            iRemaining += byteBuffer.remaining();
            i4 = byteBuffer.hasArray() ? i4 | 1 : byteBuffer.isDirect() ? i4 | 2 : i4 | 4;
        }
        return i4 == 2 ? new zzgxr(arrayList, iRemaining, z2, objArr == true ? 1 : 0) : zzgxv.zzG(new zzgzn(arrayList), 4096);
    }

    @Override // com.google.android.gms.internal.ads.zzgxp
    protected final String zzm(Charset charset) {
        return new String(zzA(), charset);
    }

    @Override // com.google.android.gms.internal.ads.zzgxp
    public final ByteBuffer zzn() {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzgxp
    final void zzo(zzgxg zzgxgVar) throws IOException {
        this.zzd.zzo(zzgxgVar);
        this.zze.zzo(zzgxgVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgxp
    public final boolean zzp() {
        zzgxp zzgxpVar = this.zzd;
        zzgxp zzgxpVar2 = this.zze;
        return zzgxpVar2.zzj(zzgxpVar.zzj(0, 0, this.zzf), 0, zzgxpVar2.zzd()) == 0;
    }

    @Override // com.google.android.gms.internal.ads.zzgxp
    /* JADX INFO: renamed from: zzs */
    public final zzgxk iterator() {
        return new zzhaw(this);
    }
}
