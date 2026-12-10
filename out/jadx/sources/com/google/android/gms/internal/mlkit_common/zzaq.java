package com.google.android.gms.internal.mlkit_common;

import java.util.Arrays;
import java.util.Objects;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes7.dex */
final class zzaq extends zzai {
    static final zzai zza = new zzaq(null, new Object[0], 0);
    final transient Object[] zzb;

    @CheckForNull
    private final transient Object zzc;
    private final transient int zzd;

    private zzaq(@CheckForNull Object obj, Object[] objArr, int i3) {
        this.zzc = obj;
        this.zzb = objArr;
        this.zzd = i3;
    }

    /* JADX WARN: Code duplicated, block: B:80:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:82:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:83:0x01d4  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v35 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v2, types: [int[]] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object[]] */
    static zzaq zzg(int i3, Object[] objArr, zzah zzahVar) {
        int iHighestOneBit;
        short[] sArr;
        char c3;
        char c4;
        ?? r3;
        ?? r4;
        boolean z2;
        ?? r5;
        Object[] objArr2;
        zzag zzagVar;
        int i4 = i3;
        Object[] objArrCopyOf = objArr;
        if (i4 == 0) {
            return (zzaq) zza;
        }
        zzag zzagVar2 = null;
        ?? r6 = 0;
        zzag zzagVar3 = null;
        zzag zzagVar4 = null;
        int i5 = 1;
        if (i4 == 1) {
            Object obj = objArrCopyOf[0];
            Objects.requireNonNull(obj);
            Object obj2 = objArrCopyOf[1];
            Objects.requireNonNull(obj2);
            zzw.zza(obj, obj2);
            return new zzaq(null, objArrCopyOf, 1);
        }
        zzt.zzb(i4, objArrCopyOf.length >> 1, "index");
        int iMax = Math.max(i4, 2);
        if (iMax < 751619276) {
            iHighestOneBit = Integer.highestOneBit(iMax - 1);
            do {
                iHighestOneBit += iHighestOneBit;
            } while (((double) iHighestOneBit) * 0.7d < iMax);
        } else {
            iHighestOneBit = 1073741824;
            if (iMax >= 1073741824) {
                throw new IllegalArgumentException("collection too large");
            }
        }
        if (i4 == 1) {
            Object obj3 = objArrCopyOf[0];
            Objects.requireNonNull(obj3);
            Object obj4 = objArrCopyOf[1];
            Objects.requireNonNull(obj4);
            zzw.zza(obj3, obj4);
            i4 = 1;
        } else {
            int i6 = iHighestOneBit - 1;
            byte b3 = -1;
            if (iHighestOneBit > 128) {
                if (iHighestOneBit <= 32768) {
                    sArr = new short[iHighestOneBit];
                    Arrays.fill(sArr, (short) -1);
                    int i7 = 0;
                    for (int i8 = 0; i8 < i4; i8++) {
                        int i9 = i7 + i7;
                        int i10 = i8 + i8;
                        Object obj5 = objArrCopyOf[i10];
                        Objects.requireNonNull(obj5);
                        Object obj6 = objArrCopyOf[i10 ^ 1];
                        Objects.requireNonNull(obj6);
                        zzw.zza(obj5, obj6);
                        int iZza = zzy.zza(obj5.hashCode());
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
                                zzag zzagVar5 = new zzag(obj5, obj6, obj7);
                                objArrCopyOf[i12 == true ? 1 : 0] = obj6;
                                zzagVar4 = zzagVar5;
                                break;
                            }
                            iZza = i11 + 1;
                        }
                    }
                    if (i7 != i4) {
                        c4 = 2;
                        r4 = new Object[]{sArr, Integer.valueOf(i7), zzagVar4};
                    }
                    c3 = 1;
                    r3 = r4;
                    z2 = r3 instanceof Object[];
                    r5 = r3;
                    if (z2) {
                        objArr2 = (Object[]) r3;
                        zzagVar = (zzag) objArr2[c4];
                        if (zzahVar == null) {
                            throw zzagVar.zza();
                        }
                        zzahVar.zzc = zzagVar;
                        Object obj8 = objArr2[0];
                        int iIntValue = ((Integer) objArr2[c3]).intValue();
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, iIntValue + iIntValue);
                        r5 = obj8;
                        i4 = iIntValue;
                    }
                    return new zzaq(r5, objArrCopyOf, i4);
                }
                int i13 = 1;
                sArr = new int[iHighestOneBit];
                Arrays.fill((int[]) sArr, -1);
                int i14 = 0;
                int i15 = 0;
                while (i14 < i4) {
                    int i16 = i15 + i15;
                    int i17 = i14 + i14;
                    Object obj9 = objArrCopyOf[i17];
                    Objects.requireNonNull(obj9);
                    Object obj10 = objArrCopyOf[i17 ^ i13];
                    Objects.requireNonNull(obj10);
                    zzw.zza(obj9, obj10);
                    int iZza2 = zzy.zza(obj9.hashCode());
                    while (true) {
                        int i18 = iZza2 & i6;
                        ?? r15 = sArr[i18];
                        if (r15 == b3) {
                            sArr[i18] = i16;
                            if (i15 < i14) {
                                objArrCopyOf[i16] = obj9;
                                objArrCopyOf[i16 ^ 1] = obj10;
                            }
                            i15++;
                            break;
                        }
                        if (obj9.equals(objArrCopyOf[r15])) {
                            int i19 = r15 ^ 1;
                            Object obj11 = objArrCopyOf[i19 == true ? 1 : 0];
                            Objects.requireNonNull(obj11);
                            zzag zzagVar6 = new zzag(obj9, obj10, obj11);
                            objArrCopyOf[i19 == true ? 1 : 0] = obj10;
                            zzagVar2 = zzagVar6;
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
                    r3 = new Object[]{sArr, Integer.valueOf(i15), zzagVar2};
                }
                z2 = r3 instanceof Object[];
                r5 = r3;
                if (z2) {
                    objArr2 = (Object[]) r3;
                    zzagVar = (zzag) objArr2[c4];
                    if (zzahVar == null) {
                        throw zzagVar.zza();
                    }
                    zzahVar.zzc = zzagVar;
                    Object obj12 = objArr2[0];
                    int iIntValue2 = ((Integer) objArr2[c3]).intValue();
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, iIntValue2 + iIntValue2);
                    r5 = obj12;
                    i4 = iIntValue2;
                }
                return new zzaq(r5, objArrCopyOf, i4);
            }
            byte[] bArr = new byte[iHighestOneBit];
            Arrays.fill(bArr, (byte) -1);
            int i20 = 0;
            int i21 = 0;
            while (i20 < i4) {
                int i22 = i21 + i21;
                int i23 = i20 + i20;
                Object obj13 = objArrCopyOf[i23];
                Objects.requireNonNull(obj13);
                Object obj14 = objArrCopyOf[i23 ^ i5];
                Objects.requireNonNull(obj14);
                zzw.zza(obj13, obj14);
                int iZza3 = zzy.zza(obj13.hashCode());
                while (true) {
                    int i24 = iZza3 & i6;
                    int i25 = bArr[i24] & 255;
                    if (i25 == 255) {
                        bArr[i24] = (byte) i22;
                        if (i21 < i20) {
                            objArrCopyOf[i22] = obj13;
                            objArrCopyOf[i22 ^ 1] = obj14;
                        }
                        i21++;
                        break;
                    }
                    if (obj13.equals(objArrCopyOf[i25 == true ? 1 : 0])) {
                        int i26 = ~i25;
                        Object obj15 = objArrCopyOf[i26 == true ? 1 : 0];
                        Objects.requireNonNull(obj15);
                        zzag zzagVar7 = new zzag(obj13, obj14, obj15);
                        objArrCopyOf[i26 == true ? 1 : 0] = obj14;
                        zzagVar3 = zzagVar7;
                        break;
                    }
                    iZza3 = i24 + 1;
                }
                i20++;
                i5 = 1;
            }
            if (i21 == i4) {
                r6 = bArr;
            } else {
                sArr = new Object[]{bArr, Integer.valueOf(i21), zzagVar3};
            }
            r6 = sArr;
        }
        c4 = 2;
        r4 = r6;
        c3 = 1;
        r3 = r4;
        z2 = r3 instanceof Object[];
        r5 = r3;
        if (z2) {
            objArr2 = (Object[]) r3;
            zzagVar = (zzag) objArr2[c4];
            if (zzahVar == null) {
                throw zzagVar.zza();
            }
            zzahVar.zzc = zzagVar;
            Object obj16 = objArr2[0];
            int iIntValue3 = ((Integer) objArr2[c3]).intValue();
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, iIntValue3 + iIntValue3);
            r5 = obj16;
            i4 = iIntValue3;
        }
        return new zzaq(r5, objArrCopyOf, i4);
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0003  */
    @Override // com.google.android.gms.internal.mlkit_common.zzai, java.util.Map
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
                    int iZza = zzy.zza(obj.hashCode());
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
                    int iZza2 = zzy.zza(obj.hashCode());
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
                    int iZza3 = zzy.zza(obj.hashCode());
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

    @Override // com.google.android.gms.internal.mlkit_common.zzai
    final zzab zza() {
        return new zzap(this.zzb, 1, this.zzd);
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzai
    final zzaj zzd() {
        return new zzan(this, this.zzb, 0, this.zzd);
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzai
    final zzaj zze() {
        return new zzao(this, new zzap(this.zzb, 0, this.zzd));
    }
}
