package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes5.dex */
final class zzfyx extends AbstractMap implements Serializable {
    private static final Object zzd = new Object();

    @CheckForNull
    transient int[] zza;

    @CheckForNull
    transient Object[] zzb;

    @CheckForNull
    transient Object[] zzc;

    @CheckForNull
    private transient Object zze;
    private transient int zzf;
    private transient int zzg;

    @CheckForNull
    private transient Set zzh;

    @CheckForNull
    private transient Set zzi;

    @CheckForNull
    private transient Collection zzj;

    zzfyx() {
        zzp(3);
    }

    zzfyx(int i3) {
        zzp(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int[] zzA() {
        int[] iArr = this.zza;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object[] zzB() {
        Object[] objArr = this.zzb;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object[] zzC() {
        Object[] objArr = this.zzc;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    static /* synthetic */ Object zzg(zzfyx zzfyxVar, int i3) {
        return zzfyxVar.zzB()[i3];
    }

    static /* synthetic */ Object zzi(zzfyx zzfyxVar) {
        Object obj = zzfyxVar.zze;
        Objects.requireNonNull(obj);
        return obj;
    }

    static /* synthetic */ Object zzj(zzfyx zzfyxVar, int i3) {
        return zzfyxVar.zzC()[i3];
    }

    static /* synthetic */ void zzn(zzfyx zzfyxVar, int i3, Object obj) {
        zzfyxVar.zzC()[i3] = obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int zzv() {
        return (1 << (this.zzf & 31)) - 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int zzw(@CheckForNull Object obj) {
        if (zzr()) {
            return -1;
        }
        int iZzb = zzfzg.zzb(obj);
        int iZzv = zzv();
        Object obj2 = this.zze;
        Objects.requireNonNull(obj2);
        int iZzc = zzfyy.zzc(obj2, iZzb & iZzv);
        if (iZzc != 0) {
            int i3 = ~iZzv;
            int i4 = iZzb & i3;
            do {
                int i5 = iZzc - 1;
                int i6 = zzA()[i5];
                if ((i6 & i3) == i4 && zzfwn.zza(obj, zzB()[i5])) {
                    return i5;
                }
                iZzc = i6 & iZzv;
            } while (iZzc != 0);
        }
        return -1;
    }

    private final int zzx(int i3, int i4, int i5, int i6) {
        int i7 = i4 - 1;
        Object objZzd = zzfyy.zzd(i4);
        if (i6 != 0) {
            zzfyy.zze(objZzd, i5 & i7, i6 + 1);
        }
        Object obj = this.zze;
        Objects.requireNonNull(obj);
        int[] iArrZzA = zzA();
        for (int i8 = 0; i8 <= i3; i8++) {
            int iZzc = zzfyy.zzc(obj, i8);
            while (iZzc != 0) {
                int i9 = iZzc - 1;
                int i10 = iArrZzA[i9];
                int i11 = ((~i3) & i10) | i8;
                int i12 = i11 & i7;
                int iZzc2 = zzfyy.zzc(objZzd, i12);
                zzfyy.zze(objZzd, i12, iZzc);
                iArrZzA[i9] = ((~i7) & i11) | (iZzc2 & i7);
                iZzc = i10 & i3;
            }
        }
        this.zze = objZzd;
        zzz(i7);
        return i7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzy(@CheckForNull Object obj) {
        if (!zzr()) {
            int iZzv = zzv();
            Object obj2 = this.zze;
            Objects.requireNonNull(obj2);
            int iZzb = zzfyy.zzb(obj, null, iZzv, obj2, zzA(), zzB(), null);
            if (iZzb != -1) {
                Object obj3 = zzC()[iZzb];
                zzq(iZzb, iZzv);
                this.zzg--;
                zzo();
                return obj3;
            }
        }
        return zzd;
    }

    private final void zzz(int i3) {
        this.zzf = ((32 - Integer.numberOfLeadingZeros(i3)) & 31) | (this.zzf & (-32));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (zzr()) {
            return;
        }
        zzo();
        Map mapZzl = zzl();
        if (mapZzl != null) {
            this.zzf = zzgcr.zzc(size(), 3, 1073741823);
            mapZzl.clear();
            this.zze = null;
            this.zzg = 0;
            return;
        }
        Arrays.fill(zzB(), 0, this.zzg, (Object) null);
        Arrays.fill(zzC(), 0, this.zzg, (Object) null);
        Object obj = this.zze;
        Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(zzA(), 0, this.zzg, 0);
        this.zzg = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(@CheckForNull Object obj) {
        Map mapZzl = zzl();
        if (mapZzl != null) {
            return mapZzl.containsKey(obj);
        }
        return zzw(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(@CheckForNull Object obj) {
        Map mapZzl = zzl();
        if (mapZzl != null) {
            return mapZzl.containsValue(obj);
        }
        for (int i3 = 0; i3 < this.zzg; i3++) {
            if (zzfwn.zza(obj, zzC()[i3])) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        Set set = this.zzi;
        if (set != null) {
            return set;
        }
        zzfyr zzfyrVar = new zzfyr(this);
        this.zzi = zzfyrVar;
        return zzfyrVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CheckForNull
    public final Object get(@CheckForNull Object obj) {
        Map mapZzl = zzl();
        if (mapZzl != null) {
            return mapZzl.get(obj);
        }
        int iZzw = zzw(obj);
        if (iZzw == -1) {
            return null;
        }
        return zzC()[iZzw];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        Set set = this.zzh;
        if (set != null) {
            return set;
        }
        zzfyt zzfytVar = new zzfyt(this);
        this.zzh = zzfytVar;
        return zzfytVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CheckForNull
    public final Object put(Object obj, Object obj2) {
        int iMin;
        if (zzr()) {
            zzfwq.zzl(zzr(), "Arrays already allocated");
            int i3 = this.zzf;
            int iMax = Math.max(i3 + 1, 2);
            int iHighestOneBit = Integer.highestOneBit(iMax);
            if (iMax > iHighestOneBit && (iHighestOneBit = iHighestOneBit + iHighestOneBit) <= 0) {
                iHighestOneBit = 1073741824;
            }
            int iMax2 = Math.max(4, iHighestOneBit);
            this.zze = zzfyy.zzd(iMax2);
            zzz(iMax2 - 1);
            this.zza = new int[i3];
            this.zzb = new Object[i3];
            this.zzc = new Object[i3];
        }
        Map mapZzl = zzl();
        if (mapZzl != null) {
            return mapZzl.put(obj, obj2);
        }
        int[] iArrZzA = zzA();
        Object[] objArrZzB = zzB();
        Object[] objArrZzC = zzC();
        int i4 = this.zzg;
        int i5 = i4 + 1;
        int iZzb = zzfzg.zzb(obj);
        int iZzv = zzv();
        int i6 = iZzb & iZzv;
        Object obj3 = this.zze;
        Objects.requireNonNull(obj3);
        int iZzc = zzfyy.zzc(obj3, i6);
        if (iZzc != 0) {
            int i7 = ~iZzv;
            int i8 = iZzb & i7;
            int i9 = 0;
            while (true) {
                int i10 = iZzc - 1;
                int i11 = iArrZzA[i10];
                int i12 = i11 & i7;
                if (i12 == i8 && zzfwn.zza(obj, objArrZzB[i10])) {
                    Object obj4 = objArrZzC[i10];
                    objArrZzC[i10] = obj2;
                    return obj4;
                }
                int i13 = i11 & iZzv;
                i9++;
                if (i13 == 0) {
                    if (i9 < 9) {
                        if (i5 <= iZzv) {
                            iArrZzA[i10] = (i5 & iZzv) | i12;
                            break;
                        }
                        iZzv = zzx(iZzv, zzfyy.zza(iZzv), iZzb, i4);
                        break;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(zzv() + 1, 1.0f);
                    int iZze = zze();
                    while (iZze >= 0) {
                        linkedHashMap.put(zzB()[iZze], zzC()[iZze]);
                        iZze = zzf(iZze);
                    }
                    this.zze = linkedHashMap;
                    this.zza = null;
                    this.zzb = null;
                    this.zzc = null;
                    zzo();
                    return linkedHashMap.put(obj, obj2);
                }
                iZzc = i13;
            }
        } else if (i5 > iZzv) {
            iZzv = zzx(iZzv, zzfyy.zza(iZzv), iZzb, i4);
        } else {
            Object obj5 = this.zze;
            Objects.requireNonNull(obj5);
            zzfyy.zze(obj5, i6, i5);
        }
        int length = zzA().length;
        if (i5 > length && (iMin = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) != length) {
            this.zza = Arrays.copyOf(zzA(), iMin);
            this.zzb = Arrays.copyOf(zzB(), iMin);
            this.zzc = Arrays.copyOf(zzC(), iMin);
        }
        zzA()[i4] = (~iZzv) & iZzb;
        zzB()[i4] = obj;
        zzC()[i4] = obj2;
        this.zzg = i5;
        zzo();
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CheckForNull
    public final Object remove(@CheckForNull Object obj) {
        Map mapZzl = zzl();
        if (mapZzl != null) {
            return mapZzl.remove(obj);
        }
        Object objZzy = zzy(obj);
        if (objZzy == zzd) {
            return null;
        }
        return objZzy;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map mapZzl = zzl();
        return mapZzl != null ? mapZzl.size() : this.zzg;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        Collection collection = this.zzj;
        if (collection != null) {
            return collection;
        }
        zzfyv zzfyvVar = new zzfyv(this);
        this.zzj = zzfyvVar;
        return zzfyvVar;
    }

    final int zze() {
        return isEmpty() ? -1 : 0;
    }

    final int zzf(int i3) {
        int i4 = i3 + 1;
        if (i4 < this.zzg) {
            return i4;
        }
        return -1;
    }

    @CheckForNull
    final Map zzl() {
        Object obj = this.zze;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    final void zzo() {
        this.zzf += 32;
    }

    final void zzp(int i3) {
        this.zzf = zzgcr.zzc(i3, 1, 1073741823);
    }

    final void zzq(int i3, int i4) {
        Object obj = this.zze;
        Objects.requireNonNull(obj);
        int[] iArrZzA = zzA();
        Object[] objArrZzB = zzB();
        Object[] objArrZzC = zzC();
        int size = size();
        int i5 = size - 1;
        if (i3 >= i5) {
            objArrZzB[i3] = null;
            objArrZzC[i3] = null;
            iArrZzA[i3] = 0;
            return;
        }
        int i6 = i3 + 1;
        Object obj2 = objArrZzB[i5];
        objArrZzB[i3] = obj2;
        objArrZzC[i3] = objArrZzC[i5];
        objArrZzB[i5] = null;
        objArrZzC[i5] = null;
        iArrZzA[i3] = iArrZzA[i5];
        iArrZzA[i5] = 0;
        int iZzb = zzfzg.zzb(obj2) & i4;
        int iZzc = zzfyy.zzc(obj, iZzb);
        if (iZzc == size) {
            zzfyy.zze(obj, iZzb, i6);
            return;
        }
        while (true) {
            int i7 = iZzc - 1;
            int i8 = iArrZzA[i7];
            int i9 = i8 & i4;
            if (i9 == size) {
                iArrZzA[i7] = (i8 & (~i4)) | (i4 & i6);
                return;
            }
            iZzc = i9;
        }
    }

    final boolean zzr() {
        return this.zze == null;
    }
}
