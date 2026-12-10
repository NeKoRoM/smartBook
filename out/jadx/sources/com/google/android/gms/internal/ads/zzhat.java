package com.google.android.gms.internal.ads;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes6.dex */
final class zzhat extends zzgxb implements RandomAccess {
    private static final zzhat zza = new zzhat(new Object[0], 0, false);
    private Object[] zzb;
    private int zzc;

    zzhat() {
        this(new Object[10], 0, true);
    }

    private zzhat(Object[] objArr, int i3, boolean z2) {
        super(z2);
        this.zzb = objArr;
        this.zzc = i3;
    }

    public static zzhat zzd() {
        return zza;
    }

    private static int zzg(int i3) {
        return ((i3 * 3) / 2) + 1;
    }

    private final String zzh(int i3) {
        return "Index:" + i3 + ", Size:" + this.zzc;
    }

    private final void zzi(int i3) {
        if (i3 < 0 || i3 >= this.zzc) {
            throw new IndexOutOfBoundsException(zzh(i3));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgxb, java.util.AbstractList, java.util.List
    public final void add(int i3, Object obj) {
        int i4;
        zzdJ();
        if (i3 < 0 || i3 > (i4 = this.zzc)) {
            throw new IndexOutOfBoundsException(zzh(i3));
        }
        int i5 = i3 + 1;
        Object[] objArr = this.zzb;
        if (i4 < objArr.length) {
            System.arraycopy(objArr, i3, objArr, i5, i4 - i3);
        } else {
            Object[] objArr2 = new Object[zzg(i4)];
            System.arraycopy(objArr, 0, objArr2, 0, i3);
            System.arraycopy(this.zzb, i3, objArr2, i5, this.zzc - i3);
            this.zzb = objArr2;
        }
        this.zzb[i3] = obj;
        this.zzc++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.ads.zzgxb, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        zzdJ();
        int i3 = this.zzc;
        Object[] objArr = this.zzb;
        if (i3 == objArr.length) {
            this.zzb = Arrays.copyOf(objArr, zzg(i3));
        }
        Object[] objArr2 = this.zzb;
        int i4 = this.zzc;
        this.zzc = i4 + 1;
        objArr2[i4] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i3) {
        zzi(i3);
        return this.zzb[i3];
    }

    @Override // com.google.android.gms.internal.ads.zzgxb, java.util.AbstractList, java.util.List
    public final Object remove(int i3) {
        zzdJ();
        zzi(i3);
        Object[] objArr = this.zzb;
        Object obj = objArr[i3];
        int i4 = this.zzc;
        if (i3 < i4 - 1) {
            System.arraycopy(objArr, i3 + 1, objArr, i3, (i4 - i3) - 1);
        }
        this.zzc--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // com.google.android.gms.internal.ads.zzgxb, java.util.AbstractList, java.util.List
    public final Object set(int i3, Object obj) {
        zzdJ();
        zzi(i3);
        Object[] objArr = this.zzb;
        Object obj2 = objArr[i3];
        objArr[i3] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    final void zze(int i3) {
        int length = this.zzb.length;
        if (i3 > length) {
            while (length < i3) {
                length = zzg(length);
            }
            this.zzb = Arrays.copyOf(this.zzb, length);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgzj
    public final /* bridge */ /* synthetic */ zzgzj zzf(int i3) {
        if (i3 >= this.zzc) {
            return new zzhat(Arrays.copyOf(this.zzb, i3), this.zzc, true);
        }
        throw new IllegalArgumentException();
    }
}
