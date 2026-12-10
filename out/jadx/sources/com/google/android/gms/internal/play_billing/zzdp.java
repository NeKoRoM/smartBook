package com.google.android.gms.internal.play_billing;

import java.util.Arrays;
import java.util.Objects;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes6.dex */
final class zzdp extends zzcr {
    static final zzcr zza = new zzdp(null, new Object[0], 0);
    final transient Object[] zzb;

    @CheckForNull
    private final transient Object zzc;
    private final transient int zzd;

    private zzdp(@CheckForNull Object obj, Object[] objArr, int i3) {
        this.zzc = obj;
        this.zzb = objArr;
        this.zzd = i3;
    }

    /* JADX WARN: Code duplicated, block: B:73:0x0194  */
    /* JADX WARN: Code duplicated, block: B:75:0x019c  */
    /* JADX WARN: Code duplicated, block: B:76:0x01b1  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v2, types: [int[]] */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r6v7 */
    static zzdp zzg(int i3, Object[] objArr, zzcq zzcqVar) {
        short[] sArr;
        char c3;
        char c4;
        ?? r6;
        ?? r3;
        boolean z2;
        ?? r4;
        Object[] objArr2;
        zzcp zzcpVar;
        int i4 = i3;
        Object[] objArrCopyOf = objArr;
        if (i4 == 0) {
            return (zzdp) zza;
        }
        zzcp zzcpVar2 = null;
        ?? r5 = 0;
        zzcp zzcpVar3 = null;
        zzcp zzcpVar4 = null;
        int i5 = 1;
        if (i4 == 1) {
            Object obj = objArrCopyOf[0];
            Objects.requireNonNull(obj);
            Object obj2 = objArrCopyOf[1];
            Objects.requireNonNull(obj2);
            zzbw.zzb(obj, obj2);
            return new zzdp(null, objArrCopyOf, 1);
        }
        zzbe.zzb(i4, objArrCopyOf.length >> 1, "index");
        int iZzh = zzcv.zzh(i3);
        if (i4 == 1) {
            Object obj3 = objArrCopyOf[0];
            Objects.requireNonNull(obj3);
            Object obj4 = objArrCopyOf[1];
            Objects.requireNonNull(obj4);
            zzbw.zzb(obj3, obj4);
            i4 = 1;
        } else {
            int i6 = iZzh - 1;
            byte b3 = -1;
            if (iZzh > 128) {
                if (iZzh <= 32768) {
                    sArr = new short[iZzh];
                    Arrays.fill(sArr, (short) -1);
                    int i7 = 0;
                    for (int i8 = 0; i8 < i4; i8++) {
                        int i9 = i7 + i7;
                        int i10 = i8 + i8;
                        Object obj5 = objArrCopyOf[i10];
                        Objects.requireNonNull(obj5);
                        Object obj6 = objArrCopyOf[i10 ^ 1];
                        Objects.requireNonNull(obj6);
                        zzbw.zzb(obj5, obj6);
                        int iZza = zzcg.zza(obj5.hashCode());
                        while (true) {
                            int i11 = iZza & i6;
                            char c5 = (char) sArr[i11];
                            if (c5 == 65535) {
                                sArr[i11] = (short) i9;
                                if (i7 < i8) {
                                    objArrCopyOf[i9] = obj5;
                                    objArrCopyOf[i9 ^ 1] = obj6;
                                }
                                i7++;
                                break;
                            }
                            if (obj5.equals(objArrCopyOf[c5])) {
                                int i12 = c5 ^ 1;
                                Object obj7 = objArrCopyOf[i12 == true ? 1 : 0];
                                Objects.requireNonNull(obj7);
                                zzcp zzcpVar5 = new zzcp(obj5, obj6, obj7);
                                objArrCopyOf[i12 == true ? 1 : 0] = obj6;
                                zzcpVar4 = zzcpVar5;
                                break;
                            }
                            iZza = i11 + 1;
                        }
                    }
                    if (i7 != i4) {
                        Integer numValueOf = Integer.valueOf(i7);
                        c3 = 1;
                        c4 = 2;
                        r6 = new Object[]{sArr, numValueOf, zzcpVar4};
                        r3 = r6;
                    }
                } else {
                    int i13 = 1;
                    sArr = new int[iZzh];
                    Arrays.fill((int[]) sArr, -1);
                    int i14 = 0;
                    int i15 = 0;
                    while (i14 < i4) {
                        int i16 = i15 + i15;
                        int i17 = i14 + i14;
                        Object obj8 = objArrCopyOf[i17];
                        Objects.requireNonNull(obj8);
                        Object obj9 = objArrCopyOf[i17 ^ i13];
                        Objects.requireNonNull(obj9);
                        zzbw.zzb(obj8, obj9);
                        int iZza2 = zzcg.zza(obj8.hashCode());
                        while (true) {
                            int i18 = iZza2 & i6;
                            ?? r15 = sArr[i18];
                            if (r15 == b3) {
                                sArr[i18] = i16;
                                if (i15 < i14) {
                                    objArrCopyOf[i16] = obj8;
                                    objArrCopyOf[i16 ^ 1] = obj9;
                                }
                                i15++;
                                break;
                            }
                            if (obj8.equals(objArrCopyOf[r15])) {
                                int i19 = r15 ^ 1;
                                Object obj10 = objArrCopyOf[i19 == true ? 1 : 0];
                                Objects.requireNonNull(obj10);
                                zzcp zzcpVar6 = new zzcp(obj8, obj9, obj10);
                                objArrCopyOf[i19 == true ? 1 : 0] = obj9;
                                zzcpVar2 = zzcpVar6;
                                break;
                            }
                            iZza2 = i18 + 1;
                            b3 = -1;
                        }
                        i14++;
                        i13 = 1;
                        b3 = -1;
                    }
                    if (i15 != i4) {
                        c3 = 1;
                        c4 = 2;
                        r6 = new Object[]{sArr, Integer.valueOf(i15), zzcpVar2};
                        r3 = r6;
                    }
                }
                z2 = r3 instanceof Object[];
                r4 = r3;
                if (z2) {
                    objArr2 = (Object[]) r3;
                    zzcpVar = (zzcp) objArr2[c4];
                    if (zzcqVar != null) {
                        throw zzcpVar.zza();
                    }
                    zzcqVar.zzc = zzcpVar;
                    Object obj11 = objArr2[0];
                    int iIntValue = ((Integer) objArr2[c3]).intValue();
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, iIntValue + iIntValue);
                    r4 = obj11;
                    i4 = iIntValue;
                }
                return new zzdp(r4, objArrCopyOf, i4);
            }
            byte[] bArr = new byte[iZzh];
            Arrays.fill(bArr, (byte) -1);
            int i20 = 0;
            int i21 = 0;
            while (i20 < i4) {
                int i22 = i21 + i21;
                int i23 = i20 + i20;
                Object obj12 = objArrCopyOf[i23];
                Objects.requireNonNull(obj12);
                Object obj13 = objArrCopyOf[i23 ^ i5];
                Objects.requireNonNull(obj13);
                zzbw.zzb(obj12, obj13);
                int iZza3 = zzcg.zza(obj12.hashCode());
                while (true) {
                    int i24 = iZza3 & i6;
                    int i25 = bArr[i24] & 255;
                    if (i25 == 255) {
                        bArr[i24] = (byte) i22;
                        if (i21 < i20) {
                            objArrCopyOf[i22] = obj12;
                            objArrCopyOf[i22 ^ 1] = obj13;
                        }
                        i21++;
                        break;
                    }
                    if (obj12.equals(objArrCopyOf[i25 == true ? 1 : 0])) {
                        int i26 = ~i25;
                        Object obj14 = objArrCopyOf[i26 == true ? 1 : 0];
                        Objects.requireNonNull(obj14);
                        zzcp zzcpVar7 = new zzcp(obj12, obj13, obj14);
                        objArrCopyOf[i26 == true ? 1 : 0] = obj13;
                        zzcpVar3 = zzcpVar7;
                        break;
                    }
                    iZza3 = i24 + 1;
                }
                i20++;
                i5 = 1;
            }
            if (i21 == i4) {
                r5 = bArr;
            } else {
                sArr = new Object[]{bArr, Integer.valueOf(i21), zzcpVar3};
            }
            r5 = sArr;
        }
        c4 = 2;
        c3 = 1;
        r3 = r5;
        z2 = r3 instanceof Object[];
        r4 = r3;
        if (z2) {
            objArr2 = (Object[]) r3;
            zzcpVar = (zzcp) objArr2[c4];
            if (zzcqVar != null) {
                throw zzcpVar.zza();
            }
            zzcqVar.zzc = zzcpVar;
            Object obj15 = objArr2[0];
            int iIntValue2 = ((Integer) objArr2[c3]).intValue();
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, iIntValue2 + iIntValue2);
            r4 = obj15;
            i4 = iIntValue2;
        }
        return new zzdp(r4, objArrCopyOf, i4);
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0003  */
    @Override // com.google.android.gms.internal.play_billing.zzcr, java.util.Map
    @CheckForNull
    public final Object get(@CheckForNull Object obj) {
        Object obj2;
        if (obj == null) {
            obj2 = null;
        } else {
            int i3 = this.zzd;
            Object[] objArr = this.zzb;
            if (i3 == 1) {
                Object obj3 = objArr[0];
                Objects.requireNonNull(obj3);
                if (obj3.equals(obj)) {
                    obj2 = objArr[1];
                    Objects.requireNonNull(obj2);
                } else {
                    obj2 = null;
                }
            } else {
                Object obj4 = this.zzc;
                if (obj4 == null) {
                    obj2 = null;
                } else if (obj4 instanceof byte[]) {
                    byte[] bArr = (byte[]) obj4;
                    int length = bArr.length - 1;
                    int iZza = zzcg.zza(obj.hashCode());
                    while (true) {
                        int i4 = iZza & length;
                        int i5 = bArr[i4] & 255;
                        if (i5 == 255) {
                            break;
                        }
                        if (obj.equals(objArr[i5])) {
                            obj2 = objArr[i5 ^ 1];
                        } else {
                            iZza = i4 + 1;
                        }
                    }
                    obj2 = null;
                } else if (obj4 instanceof short[]) {
                    short[] sArr = (short[]) obj4;
                    int length2 = sArr.length - 1;
                    int iZza2 = zzcg.zza(obj.hashCode());
                    while (true) {
                        int i6 = iZza2 & length2;
                        char c3 = (char) sArr[i6];
                        if (c3 == 65535) {
                            break;
                        }
                        if (obj.equals(objArr[c3])) {
                            obj2 = objArr[c3 ^ 1];
                        } else {
                            iZza2 = i6 + 1;
                        }
                    }
                    obj2 = null;
                } else {
                    int[] iArr = (int[]) obj4;
                    int length3 = iArr.length - 1;
                    int iZza3 = zzcg.zza(obj.hashCode());
                    while (true) {
                        int i7 = iZza3 & length3;
                        int i8 = iArr[i7];
                        if (i8 == -1) {
                            break;
                        }
                        if (obj.equals(objArr[i8])) {
                            obj2 = objArr[i8 ^ 1];
                        } else {
                            iZza3 = i7 + 1;
                        }
                    }
                    obj2 = null;
                }
            }
        }
        if (obj2 == null) {
            return null;
        }
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.play_billing.zzcr
    final zzcj zza() {
        return new zzdo(this.zzb, 1, this.zzd);
    }

    @Override // com.google.android.gms.internal.play_billing.zzcr
    final zzcv zzd() {
        return new zzdm(this, this.zzb, 0, this.zzd);
    }

    @Override // com.google.android.gms.internal.play_billing.zzcr
    final zzcv zze() {
        return new zzdn(this, new zzdo(this.zzb, 0, this.zzd));
    }
}
