package com.google.android.gms.internal.drive;

import com.json.mediationsdk.logger.IronSourceError;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes12.dex */
public final class zzmy {
    private static final zzmy zzvr = new zzmy(0, new int[0], new Object[0], false);
    private int count;
    private boolean zznh;
    private int zzrr;
    private Object[] zzue;
    private int[] zzvs;

    private zzmy() {
        this(0, new int[8], new Object[8], true);
    }

    private zzmy(int i3, int[] iArr, Object[] objArr, boolean z2) {
        this.zzrr = -1;
        this.count = i3;
        this.zzvs = iArr;
        this.zzue = objArr;
        this.zznh = z2;
    }

    static zzmy zza(zzmy zzmyVar, zzmy zzmyVar2) {
        int i3 = zzmyVar.count + zzmyVar2.count;
        int[] iArrCopyOf = Arrays.copyOf(zzmyVar.zzvs, i3);
        System.arraycopy(zzmyVar2.zzvs, 0, iArrCopyOf, zzmyVar.count, zzmyVar2.count);
        Object[] objArrCopyOf = Arrays.copyOf(zzmyVar.zzue, i3);
        System.arraycopy(zzmyVar2.zzue, 0, objArrCopyOf, zzmyVar.count, zzmyVar2.count);
        return new zzmy(i3, iArrCopyOf, objArrCopyOf, true);
    }

    private static void zzb(int i3, Object obj, zzns zznsVar) throws IOException {
        int i4 = i3 >>> 3;
        int i5 = i3 & 7;
        if (i5 == 0) {
            zznsVar.zzi(i4, ((Long) obj).longValue());
            return;
        }
        if (i5 == 1) {
            zznsVar.zzc(i4, ((Long) obj).longValue());
            return;
        }
        if (i5 == 2) {
            zznsVar.zza(i4, (zzjc) obj);
            return;
        }
        if (i5 != 3) {
            if (i5 != 5) {
                throw new RuntimeException(zzkq.zzdl());
            }
            zznsVar.zzf(i4, ((Integer) obj).intValue());
        } else if (zznsVar.zzcd() == zzkk.zze.zzsi) {
            zznsVar.zzak(i4);
            ((zzmy) obj).zzb(zznsVar);
            zznsVar.zzal(i4);
        } else {
            zznsVar.zzal(i4);
            ((zzmy) obj).zzb(zznsVar);
            zznsVar.zzak(i4);
        }
    }

    public static zzmy zzfa() {
        return zzvr;
    }

    static zzmy zzfb() {
        return new zzmy();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zzmy)) {
            return false;
        }
        zzmy zzmyVar = (zzmy) obj;
        int i3 = this.count;
        if (i3 == zzmyVar.count) {
            int[] iArr = this.zzvs;
            int[] iArr2 = zzmyVar.zzvs;
            for (int i4 = 0; i4 < i3; i4++) {
                if (iArr[i4] == iArr2[i4]) {
                }
            }
            Object[] objArr = this.zzue;
            Object[] objArr2 = zzmyVar.zzue;
            int i5 = this.count;
            for (int i6 = 0; i6 < i5; i6++) {
                if (objArr[i6].equals(objArr2[i6])) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i3 = this.count;
        int i4 = (i3 + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31;
        int[] iArr = this.zzvs;
        int iHashCode = 17;
        int i5 = 17;
        for (int i6 = 0; i6 < i3; i6++) {
            i5 = (i5 * 31) + iArr[i6];
        }
        int i7 = (i4 + i5) * 31;
        Object[] objArr = this.zzue;
        int i8 = this.count;
        for (int i9 = 0; i9 < i8; i9++) {
            iHashCode = (iHashCode * 31) + objArr[i9].hashCode();
        }
        return i7 + iHashCode;
    }

    final void zza(zzns zznsVar) throws IOException {
        if (zznsVar.zzcd() == zzkk.zze.zzsj) {
            for (int i3 = this.count - 1; i3 >= 0; i3--) {
                zznsVar.zza(this.zzvs[i3] >>> 3, this.zzue[i3]);
            }
            return;
        }
        for (int i4 = 0; i4 < this.count; i4++) {
            zznsVar.zza(this.zzvs[i4] >>> 3, this.zzue[i4]);
        }
    }

    final void zza(StringBuilder sb, int i3) {
        for (int i4 = 0; i4 < this.count; i4++) {
            zzlt.zza(sb, i3, String.valueOf(this.zzvs[i4] >>> 3), this.zzue[i4]);
        }
    }

    final void zzb(int i3, Object obj) {
        if (!this.zznh) {
            throw new UnsupportedOperationException();
        }
        int i4 = this.count;
        int[] iArr = this.zzvs;
        if (i4 == iArr.length) {
            int i5 = i4 + (i4 < 4 ? 8 : i4 >> 1);
            this.zzvs = Arrays.copyOf(iArr, i5);
            this.zzue = Arrays.copyOf(this.zzue, i5);
        }
        int[] iArr2 = this.zzvs;
        int i6 = this.count;
        iArr2[i6] = i3;
        this.zzue[i6] = obj;
        this.count = i6 + 1;
    }

    public final void zzb(zzns zznsVar) throws IOException {
        if (this.count == 0) {
            return;
        }
        if (zznsVar.zzcd() == zzkk.zze.zzsi) {
            for (int i3 = 0; i3 < this.count; i3++) {
                zzb(this.zzvs[i3], this.zzue[i3], zznsVar);
            }
            return;
        }
        for (int i4 = this.count - 1; i4 >= 0; i4--) {
            zzb(this.zzvs[i4], this.zzue[i4], zznsVar);
        }
    }

    public final void zzbp() {
        this.zznh = false;
    }

    public final int zzcx() {
        int iZze;
        int i3 = this.zzrr;
        if (i3 != -1) {
            return i3;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < this.count; i5++) {
            int i6 = this.zzvs[i5];
            int i7 = i6 >>> 3;
            int i8 = i6 & 7;
            if (i8 == 0) {
                iZze = zzjr.zze(i7, ((Long) this.zzue[i5]).longValue());
            } else if (i8 == 1) {
                iZze = zzjr.zzg(i7, ((Long) this.zzue[i5]).longValue());
            } else if (i8 == 2) {
                iZze = zzjr.zzc(i7, (zzjc) this.zzue[i5]);
            } else if (i8 == 3) {
                iZze = (zzjr.zzab(i7) << 1) + ((zzmy) this.zzue[i5]).zzcx();
            } else {
                if (i8 != 5) {
                    throw new IllegalStateException(zzkq.zzdl());
                }
                iZze = zzjr.zzj(i7, ((Integer) this.zzue[i5]).intValue());
            }
            i4 += iZze;
        }
        this.zzrr = i4;
        return i4;
    }

    public final int zzfc() {
        int i3 = this.zzrr;
        if (i3 != -1) {
            return i3;
        }
        int iZzd = 0;
        for (int i4 = 0; i4 < this.count; i4++) {
            iZzd += zzjr.zzd(this.zzvs[i4] >>> 3, (zzjc) this.zzue[i4]);
        }
        this.zzrr = iZzd;
        return iZzd;
    }
}
