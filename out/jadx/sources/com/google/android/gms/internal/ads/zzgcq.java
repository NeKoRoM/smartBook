package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes13.dex */
final class zzgcq extends AbstractList implements RandomAccess, Serializable {
    final int[] zza;
    final int zzb;
    final int zzc;

    zzgcq(int[] iArr, int i3, int i4) {
        this.zza = iArr;
        this.zzb = i3;
        this.zzc = i4;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(@CheckForNull Object obj) {
        return (obj instanceof Integer) && zzgcr.zza(this.zza, ((Integer) obj).intValue(), this.zzb, this.zzc) != -1;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(@CheckForNull Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzgcq)) {
            return super.equals(obj);
        }
        zzgcq zzgcqVar = (zzgcq) obj;
        int i3 = this.zzc - this.zzb;
        if (zzgcqVar.zzc - zzgcqVar.zzb != i3) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (this.zza[this.zzb + i4] != zzgcqVar.zza[zzgcqVar.zzb + i4]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i3) {
        zzfwq.zza(i3, this.zzc - this.zzb, "index");
        return Integer.valueOf(this.zza[this.zzb + i3]);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i3 = 1;
        for (int i4 = this.zzb; i4 < this.zzc; i4++) {
            i3 = (i3 * 31) + this.zza[i4];
        }
        return i3;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(@CheckForNull Object obj) {
        int iZza;
        if (!(obj instanceof Integer) || (iZza = zzgcr.zza(this.zza, ((Integer) obj).intValue(), this.zzb, this.zzc)) < 0) {
            return -1;
        }
        return iZza - this.zzb;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001f  */
    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(@CheckForNull Object obj) {
        if (obj instanceof Integer) {
            int[] iArr = this.zza;
            int iIntValue = ((Integer) obj).intValue();
            int i3 = this.zzb;
            int i4 = this.zzc - 1;
            while (i4 >= i3) {
                if (iArr[i4] != iIntValue) {
                    i4--;
                } else if (i4 >= 0) {
                    return i4 - this.zzb;
                }
            }
            i4 = -1;
            if (i4 >= 0) {
                return i4 - this.zzb;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i3, Object obj) {
        Integer num = (Integer) obj;
        zzfwq.zza(i3, this.zzc - this.zzb, "index");
        int[] iArr = this.zza;
        int i4 = this.zzb + i3;
        int i5 = iArr[i4];
        num.getClass();
        iArr[i4] = num.intValue();
        return Integer.valueOf(i5);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc - this.zzb;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i3, int i4) {
        zzfwq.zzj(i3, i4, this.zzc - this.zzb);
        if (i3 == i4) {
            return Collections.emptyList();
        }
        int[] iArr = this.zza;
        int i5 = this.zzb;
        return new zzgcq(iArr, i5 + i3, i4 + i5);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        StringBuilder sb = new StringBuilder((this.zzc - this.zzb) * 5);
        sb.append('[');
        sb.append(this.zza[this.zzb]);
        int i3 = this.zzb;
        while (true) {
            i3++;
            if (i3 >= this.zzc) {
                sb.append(']');
                return sb.toString();
            }
            sb.append(", ");
            sb.append(this.zza[i3]);
        }
    }
}
