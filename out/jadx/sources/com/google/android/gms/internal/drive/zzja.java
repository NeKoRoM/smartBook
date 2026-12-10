package com.google.android.gms.internal.drive;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
final class zzja extends zziw<Boolean> implements zzkp<Boolean>, zzmc, RandomAccess {
    private static final zzja zzno;
    private int size;
    private boolean[] zznp;

    static {
        zzja zzjaVar = new zzja(new boolean[0], 0);
        zzno = zzjaVar;
        zzjaVar.zzbp();
    }

    zzja() {
        this(new boolean[10], 0);
    }

    private zzja(boolean[] zArr, int i3) {
        this.zznp = zArr;
        this.size = i3;
    }

    private final void zza(int i3, boolean z2) {
        int i4;
        zzbq();
        if (i3 < 0 || i3 > (i4 = this.size)) {
            throw new IndexOutOfBoundsException(zzq(i3));
        }
        boolean[] zArr = this.zznp;
        if (i4 < zArr.length) {
            System.arraycopy(zArr, i3, zArr, i3 + 1, i4 - i3);
        } else {
            boolean[] zArr2 = new boolean[((i4 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i3);
            System.arraycopy(this.zznp, i3, zArr2, i3 + 1, this.size - i3);
            this.zznp = zArr2;
        }
        this.zznp[i3] = z2;
        this.size++;
        ((AbstractList) this).modCount++;
    }

    private final void zzp(int i3) {
        if (i3 < 0 || i3 >= this.size) {
            throw new IndexOutOfBoundsException(zzq(i3));
        }
    }

    private final String zzq(int i3) {
        int i4 = this.size;
        StringBuilder sb = new StringBuilder(35);
        sb.append("Index:");
        sb.append(i3);
        sb.append(", Size:");
        sb.append(i4);
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.drive.zziw, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i3, Object obj) {
        zza(i3, ((Boolean) obj).booleanValue());
    }

    @Override // com.google.android.gms.internal.drive.zziw, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Boolean> collection) {
        zzbq();
        zzkm.checkNotNull(collection);
        if (!(collection instanceof zzja)) {
            return super.addAll(collection);
        }
        zzja zzjaVar = (zzja) collection;
        int i3 = zzjaVar.size;
        if (i3 == 0) {
            return false;
        }
        int i4 = this.size;
        if (Integer.MAX_VALUE - i4 < i3) {
            throw new OutOfMemoryError();
        }
        int i5 = i4 + i3;
        boolean[] zArr = this.zznp;
        if (i5 > zArr.length) {
            this.zznp = Arrays.copyOf(zArr, i5);
        }
        System.arraycopy(zzjaVar.zznp, 0, this.zznp, this.size, zzjaVar.size);
        this.size = i5;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void addBoolean(boolean z2) {
        zza(this.size, z2);
    }

    @Override // com.google.android.gms.internal.drive.zziw, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzja)) {
            return super.equals(obj);
        }
        zzja zzjaVar = (zzja) obj;
        if (this.size != zzjaVar.size) {
            return false;
        }
        boolean[] zArr = zzjaVar.zznp;
        for (int i3 = 0; i3 < this.size; i3++) {
            if (this.zznp[i3] != zArr[i3]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i3) {
        zzp(i3);
        return Boolean.valueOf(this.zznp[i3]);
    }

    @Override // com.google.android.gms.internal.drive.zziw, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iZze = 1;
        for (int i3 = 0; i3 < this.size; i3++) {
            iZze = (iZze * 31) + zzkm.zze(this.zznp[i3]);
        }
        return iZze;
    }

    @Override // com.google.android.gms.internal.drive.zziw, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i3) {
        zzbq();
        zzp(i3);
        boolean[] zArr = this.zznp;
        boolean z2 = zArr[i3];
        int i4 = this.size;
        if (i3 < i4 - 1) {
            System.arraycopy(zArr, i3 + 1, zArr, i3, (i4 - i3) - 1);
        }
        this.size--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z2);
    }

    @Override // com.google.android.gms.internal.drive.zziw, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        zzbq();
        for (int i3 = 0; i3 < this.size; i3++) {
            if (obj.equals(Boolean.valueOf(this.zznp[i3]))) {
                boolean[] zArr = this.zznp;
                System.arraycopy(zArr, i3 + 1, zArr, i3, (this.size - i3) - 1);
                this.size--;
                ((AbstractList) this).modCount++;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i3, int i4) {
        zzbq();
        if (i4 < i3) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.zznp;
        System.arraycopy(zArr, i4, zArr, i3, this.size - i4);
        this.size -= i4 - i3;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.drive.zziw, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i3, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        zzbq();
        zzp(i3);
        boolean[] zArr = this.zznp;
        boolean z2 = zArr[i3];
        zArr[i3] = zBooleanValue;
        return Boolean.valueOf(z2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.size;
    }

    @Override // com.google.android.gms.internal.drive.zzkp
    public final /* synthetic */ zzkp<Boolean> zzr(int i3) {
        if (i3 >= this.size) {
            return new zzja(Arrays.copyOf(this.zznp, i3), this.size);
        }
        throw new IllegalArgumentException();
    }
}
