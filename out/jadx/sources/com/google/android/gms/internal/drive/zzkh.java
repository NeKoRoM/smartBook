package com.google.android.gms.internal.drive;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
final class zzkh extends zziw<Float> implements zzkp<Float>, zzmc, RandomAccess {
    private static final zzkh zzrm;
    private int size;
    private float[] zzrn;

    static {
        zzkh zzkhVar = new zzkh(new float[0], 0);
        zzrm = zzkhVar;
        zzkhVar.zzbp();
    }

    zzkh() {
        this(new float[10], 0);
    }

    private zzkh(float[] fArr, int i3) {
        this.zzrn = fArr;
        this.size = i3;
    }

    private final void zzc(int i3, float f3) {
        int i4;
        zzbq();
        if (i3 < 0 || i3 > (i4 = this.size)) {
            throw new IndexOutOfBoundsException(zzq(i3));
        }
        float[] fArr = this.zzrn;
        if (i4 < fArr.length) {
            System.arraycopy(fArr, i3, fArr, i3 + 1, i4 - i3);
        } else {
            float[] fArr2 = new float[((i4 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i3);
            System.arraycopy(this.zzrn, i3, fArr2, i3 + 1, this.size - i3);
            this.zzrn = fArr2;
        }
        this.zzrn[i3] = f3;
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
        zzc(i3, ((Float) obj).floatValue());
    }

    @Override // com.google.android.gms.internal.drive.zziw, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Float> collection) {
        zzbq();
        zzkm.checkNotNull(collection);
        if (!(collection instanceof zzkh)) {
            return super.addAll(collection);
        }
        zzkh zzkhVar = (zzkh) collection;
        int i3 = zzkhVar.size;
        if (i3 == 0) {
            return false;
        }
        int i4 = this.size;
        if (Integer.MAX_VALUE - i4 < i3) {
            throw new OutOfMemoryError();
        }
        int i5 = i4 + i3;
        float[] fArr = this.zzrn;
        if (i5 > fArr.length) {
            this.zzrn = Arrays.copyOf(fArr, i5);
        }
        System.arraycopy(zzkhVar.zzrn, 0, this.zzrn, this.size, zzkhVar.size);
        this.size = i5;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.android.gms.internal.drive.zziw, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzkh)) {
            return super.equals(obj);
        }
        zzkh zzkhVar = (zzkh) obj;
        if (this.size != zzkhVar.size) {
            return false;
        }
        float[] fArr = zzkhVar.zzrn;
        for (int i3 = 0; i3 < this.size; i3++) {
            if (Float.floatToIntBits(this.zzrn[i3]) != Float.floatToIntBits(fArr[i3])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i3) {
        zzp(i3);
        return Float.valueOf(this.zzrn[i3]);
    }

    @Override // com.google.android.gms.internal.drive.zziw, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iFloatToIntBits = 1;
        for (int i3 = 0; i3 < this.size; i3++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.zzrn[i3]);
        }
        return iFloatToIntBits;
    }

    @Override // com.google.android.gms.internal.drive.zziw, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i3) {
        zzbq();
        zzp(i3);
        float[] fArr = this.zzrn;
        float f3 = fArr[i3];
        int i4 = this.size;
        if (i3 < i4 - 1) {
            System.arraycopy(fArr, i3 + 1, fArr, i3, (i4 - i3) - 1);
        }
        this.size--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f3);
    }

    @Override // com.google.android.gms.internal.drive.zziw, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        zzbq();
        for (int i3 = 0; i3 < this.size; i3++) {
            if (obj.equals(Float.valueOf(this.zzrn[i3]))) {
                float[] fArr = this.zzrn;
                System.arraycopy(fArr, i3 + 1, fArr, i3, (this.size - i3) - 1);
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
        float[] fArr = this.zzrn;
        System.arraycopy(fArr, i4, fArr, i3, this.size - i4);
        this.size -= i4 - i3;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.drive.zziw, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i3, Object obj) {
        float fFloatValue = ((Float) obj).floatValue();
        zzbq();
        zzp(i3);
        float[] fArr = this.zzrn;
        float f3 = fArr[i3];
        fArr[i3] = fFloatValue;
        return Float.valueOf(f3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.size;
    }

    public final void zzc(float f3) {
        zzc(this.size, f3);
    }

    @Override // com.google.android.gms.internal.drive.zzkp
    public final /* synthetic */ zzkp<Float> zzr(int i3) {
        if (i3 >= this.size) {
            return new zzkh(Arrays.copyOf(this.zzrn, i3), this.size);
        }
        throw new IllegalArgumentException();
    }
}
