package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes8.dex */
public abstract class zzfzo<E> extends zzfzj<E> implements List<E>, RandomAccess {
    private static final zzgbv zza = new zzfzm(zzgba.zza, 0);
    public static final /* synthetic */ int zzd = 0;

    zzfzo() {
    }

    public static zzfzl zzi(int i3) {
        zzfyl.zza(i3, "expectedSize");
        return new zzfzl(i3);
    }

    static zzfzo zzj(Object[] objArr, int i3) {
        return i3 == 0 ? zzgba.zza : new zzgba(objArr, i3);
    }

    public static zzfzo zzk(Iterable iterable) {
        iterable.getClass();
        return zzl((Collection) iterable);
    }

    public static zzfzo zzl(Collection collection) {
        if (!(collection instanceof zzfzj)) {
            Object[] array = collection.toArray();
            int length = array.length;
            zzgay.zzb(array, length);
            return zzj(array, length);
        }
        zzfzo zzfzoVarZzd = ((zzfzj) collection).zzd();
        if (!zzfzoVarZzd.zzf()) {
            return zzfzoVarZzd;
        }
        Object[] array2 = zzfzoVarZzd.toArray();
        return zzj(array2, array2.length);
    }

    public static zzfzo zzm(Object[] objArr) {
        if (objArr.length == 0) {
            return zzgba.zza;
        }
        Object[] objArr2 = (Object[]) objArr.clone();
        int length = objArr2.length;
        zzgay.zzb(objArr2, length);
        return zzj(objArr2, length);
    }

    public static zzfzo zzn() {
        return zzgba.zza;
    }

    public static zzfzo zzo(Object obj) {
        Object[] objArr = {obj};
        zzgay.zzb(objArr, 1);
        return zzj(objArr, 1);
    }

    public static zzfzo zzp(Object obj, Object obj2) {
        Object[] objArr = {obj, obj2};
        zzgay.zzb(objArr, 2);
        return zzj(objArr, 2);
    }

    public static zzfzo zzq(Object obj, Object obj2, Object obj3) {
        Object[] objArr = {obj, obj2, obj3};
        zzgay.zzb(objArr, 3);
        return zzj(objArr, 3);
    }

    public static zzfzo zzr(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        Object[] objArr = {obj, obj2, obj3, obj4, obj5};
        zzgay.zzb(objArr, 5);
        return zzj(objArr, 5);
    }

    public static zzfzo zzs(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        Object[] objArr = {"3010", "3008", "1005", "1009", "2011", "2007"};
        zzgay.zzb(objArr, 6);
        return zzj(objArr, 6);
    }

    @SafeVarargs
    public static zzfzo zzt(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object... objArr) {
        int length = objArr.length;
        int i3 = length + 12;
        Object[] objArr2 = new Object[i3];
        objArr2[0] = obj;
        objArr2[1] = obj2;
        objArr2[2] = obj3;
        objArr2[3] = obj4;
        objArr2[4] = obj5;
        objArr2[5] = obj6;
        objArr2[6] = obj7;
        objArr2[7] = obj8;
        objArr2[8] = obj9;
        objArr2[9] = obj10;
        objArr2[10] = obj11;
        objArr2[11] = obj12;
        System.arraycopy(objArr, 0, objArr2, 12, length);
        zzgay.zzb(objArr2, i3);
        return zzj(objArr2, i3);
    }

    @Override // java.util.List
    @Deprecated
    public final void add(int i3, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final boolean addAll(int i3, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.ads.zzfzj, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(@CheckForNull Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(@CheckForNull Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            int size = size();
            if (size == list.size()) {
                if (list instanceof RandomAccess) {
                    for (int i3 = 0; i3 < size; i3++) {
                        if (zzfwn.zza(get(i3), list.get(i3))) {
                        }
                    }
                    return true;
                }
                Iterator<E> it = iterator();
                Iterator<E> it2 = list.iterator();
                while (it.hasNext()) {
                    if (it2.hasNext() && zzfwn.zza(it.next(), it2.next())) {
                    }
                }
                if (!it2.hasNext()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int iHashCode = 1;
        for (int i3 = 0; i3 < size; i3++) {
            iHashCode = (iHashCode * 31) + get(i3).hashCode();
        }
        return iHashCode;
    }

    @Override // java.util.List
    public final int indexOf(@CheckForNull Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i3 = 0; i3 < size; i3++) {
            if (obj.equals(get(i3))) {
                return i3;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzfzj, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(@CheckForNull Object obj) {
        if (obj == null) {
            return -1;
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (obj.equals(get(size))) {
                return size;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final /* synthetic */ ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    @Deprecated
    public final Object remove(int i3) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final Object set(int i3, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.ads.zzfzj
    int zza(Object[] objArr, int i3) {
        int size = size();
        for (int i4 = 0; i4 < size; i4++) {
            objArr[i3 + i4] = get(i4);
        }
        return i3 + size;
    }

    @Override // com.google.android.gms.internal.ads.zzfzj
    @Deprecated
    public final zzfzo zzd() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfzj
    /* JADX INFO: renamed from: zze */
    public final zzgbu iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: zzh, reason: merged with bridge method [inline-methods] */
    public zzfzo subList(int i3, int i4) {
        zzfwq.zzj(i3, i4, size());
        int i5 = i4 - i3;
        if (i5 == size()) {
            return this;
        }
        return i5 == 0 ? zzgba.zza : new zzfzn(this, i3, i5);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: zzu, reason: merged with bridge method [inline-methods] */
    public final zzgbv listIterator(int i3) {
        zzfwq.zzb(i3, size(), "index");
        return isEmpty() ? zza : new zzfzm(this, i3);
    }
}
