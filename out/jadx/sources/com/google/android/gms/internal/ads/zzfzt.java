package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class zzfzt<E> extends zzfzj<E> implements Set<E> {

    @CheckForNull
    private transient zzfzo zza;

    zzfzt() {
    }

    static int zzh(int i3) {
        int iMax = Math.max(i3, 2);
        if (iMax >= 751619276) {
            zzfwq.zzf(iMax < 1073741824, "collection too large");
            return 1073741824;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1);
        do {
            iHighestOneBit += iHighestOneBit;
        } while (((double) iHighestOneBit) * 0.7d < iMax);
        return iHighestOneBit;
    }

    public static zzfzs zzj(int i3) {
        return new zzfzs(i3, true);
    }

    public static zzfzt zzl(Collection collection) {
        if ((collection instanceof zzfzt) && !(collection instanceof SortedSet)) {
            zzfzt zzfztVar = (zzfzt) collection;
            if (!zzfztVar.zzf()) {
                return zzfztVar;
            }
        }
        Object[] array = collection.toArray();
        return zzv(array.length, array);
    }

    public static zzfzt zzm(Object[] objArr) {
        int length = objArr.length;
        if (length != 0) {
            return length != 1 ? zzv(length, (Object[]) objArr.clone()) : new zzgbr(objArr[0]);
        }
        return zzgbg.zza;
    }

    public static zzfzt zzn() {
        return zzgbg.zza;
    }

    public static zzfzt zzo(Object obj) {
        return new zzgbr(obj);
    }

    public static zzfzt zzp(Object obj, Object obj2) {
        return zzv(2, obj, obj2);
    }

    public static zzfzt zzq(Object obj, Object obj2, Object obj3) {
        return zzv(3, obj, obj2, obj3);
    }

    public static zzfzt zzr(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return zzv(5, obj, obj2, obj3, obj4, obj5);
    }

    @SafeVarargs
    public static zzfzt zzs(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object... objArr) {
        Object[] objArr2 = new Object[10];
        objArr2[0] = obj;
        objArr2[1] = obj2;
        objArr2[2] = obj3;
        objArr2[3] = obj4;
        objArr2[4] = obj5;
        objArr2[5] = obj6;
        System.arraycopy(objArr, 0, objArr2, 6, 4);
        return zzv(10, objArr2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static zzfzt zzv(int i3, Object... objArr) {
        if (i3 == 0) {
            return zzgbg.zza;
        }
        if (i3 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new zzgbr(obj);
        }
        int iZzh = zzh(i3);
        Object[] objArr2 = new Object[iZzh];
        int i4 = iZzh - 1;
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < i3; i7++) {
            Object obj2 = objArr[i7];
            zzgay.zza(obj2, i7);
            int iHashCode = obj2.hashCode();
            int iZza = zzfzg.zza(iHashCode);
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
            return new zzgbr(obj4);
        }
        if (zzh(i6) < iZzh / 2) {
            return zzv(i6, objArr);
        }
        if (zzw(i6, objArr.length)) {
            objArr = Arrays.copyOf(objArr, i6);
        }
        return new zzgbg(objArr, i5, objArr2, i4, i6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean zzw(int i3, int i4) {
        return i3 < (i4 >> 1) + (i4 >> 2);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(@CheckForNull Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof zzfzt) && zzu() && ((zzfzt) obj).zzu() && hashCode() != obj.hashCode()) {
            return false;
        }
        return zzgbq.zzd(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return zzgbq.zza(this);
    }

    @Override // com.google.android.gms.internal.ads.zzfzj
    public zzfzo zzd() {
        zzfzo zzfzoVar = this.zza;
        if (zzfzoVar != null) {
            return zzfzoVar;
        }
        zzfzo zzfzoVarZzi = zzi();
        this.zza = zzfzoVarZzi;
        return zzfzoVarZzi;
    }

    @Override // com.google.android.gms.internal.ads.zzfzj, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: zze */
    public abstract zzgbu iterator();

    zzfzo zzi() {
        Object[] array = toArray();
        int i3 = zzfzo.zzd;
        return zzfzo.zzj(array, array.length);
    }

    boolean zzu() {
        return false;
    }
}
