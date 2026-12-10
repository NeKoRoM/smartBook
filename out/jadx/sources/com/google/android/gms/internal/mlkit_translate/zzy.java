package com.google.android.gms.internal.mlkit_translate;

import java.util.Arrays;
import java.util.Objects;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class zzy extends zzp implements Set {

    @CheckForNull
    private transient zzt zza;

    zzy() {
    }

    static int zzf(int i3) {
        int iMax = Math.max(i3, 2);
        if (iMax >= 751619276) {
            if (iMax < 1073741824) {
                return 1073741824;
            }
            throw new IllegalArgumentException("collection too large");
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1);
        do {
            iHighestOneBit += iHighestOneBit;
        } while (((double) iHighestOneBit) * 0.7d < iMax);
        return iHighestOneBit;
    }

    public static zzy zzj() {
        return zzah.zza;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static zzy zzl(int i3, Object... objArr) {
        if (i3 == 0) {
            return zzah.zza;
        }
        if (i3 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new zzaj(obj);
        }
        int iZzf = zzf(i3);
        Object[] objArr2 = new Object[iZzf];
        int i4 = iZzf - 1;
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < i3; i7++) {
            Object obj2 = objArr[i7];
            zzaa.zza(obj2, i7);
            int iHashCode = obj2.hashCode();
            int iZza = zzm.zza(iHashCode);
            while (true) {
                int i8 = iZza & i4;
                Object obj3 = objArr2[i8];
                if (obj3 == null) {
                    objArr[i6] = obj2;
                    objArr2[i8] = obj2;
                    i5 += iHashCode;
                    i6++;
                    break;
                }
                if (obj3.equals(obj2)) {
                    break;
                }
                iZza++;
            }
        }
        Arrays.fill(objArr, i6, i3, (Object) null);
        if (i6 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new zzaj(obj4);
        }
        if (zzf(i6) < iZzf / 2) {
            return zzl(i6, objArr);
        }
        int length = objArr.length;
        if (i6 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i6);
        }
        return new zzah(objArr, i5, objArr2, i4, i6);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(@CheckForNull Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof zzy) && zzk() && ((zzy) obj).zzk() && hashCode() != obj.hashCode()) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                if (size() == set.size() && containsAll(set)) {
                    return true;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return zzai.zza(this);
    }

    @Override // com.google.android.gms.internal.mlkit_translate.zzp, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: zzd */
    public abstract zzak iterator();

    public final zzt zzg() {
        zzt zztVar = this.zza;
        if (zztVar != null) {
            return zztVar;
        }
        zzt zztVarZzh = zzh();
        this.zza = zztVarZzh;
        return zztVarZzh;
    }

    zzt zzh() {
        Object[] array = toArray();
        int i3 = zzt.zzd;
        return zzt.zzg(array, array.length);
    }

    boolean zzk() {
        return false;
    }
}
