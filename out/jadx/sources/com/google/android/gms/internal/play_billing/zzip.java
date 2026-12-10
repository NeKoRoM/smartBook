package com.google.android.gms.internal.play_billing;

import com.google.android.gms.drive.DriveFile;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import com.google.api.Service;
import com.google.protobuf.DescriptorProtos;
import com.json.C13864o6;
import com.json.mediationsdk.metadata.C13781a;
import com.json.mediationsdk.utils.IronSourceConstants;
import io.appmetrica.analytics.impl.C24020c9;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes10.dex */
final class zzip<T> implements zzix<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzjq.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzim zzg;
    private final boolean zzh;
    private final int[] zzi;
    private final int zzj;
    private final int zzk;
    private final zzjj zzl;
    private final zzgx zzm;

    private zzip(int[] iArr, Object[] objArr, int i3, int i4, zzim zzimVar, boolean z2, int[] iArr2, int i5, int i6, zzir zzirVar, zzhz zzhzVar, zzjj zzjjVar, zzgx zzgxVar, zzih zzihVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i3;
        this.zzf = i4;
        boolean z3 = false;
        if (zzgxVar != null && (zzimVar instanceof zzhh)) {
            z3 = true;
        }
        this.zzh = z3;
        this.zzi = iArr2;
        this.zzj = i5;
        this.zzk = i6;
        this.zzl = zzjjVar;
        this.zzm = zzgxVar;
        this.zzg = zzimVar;
    }

    private static void zzA(Object obj) {
        if (!zzL(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    private final void zzB(Object obj, Object obj2, int i3) {
        if (zzI(obj2, i3)) {
            int iZzs = zzs(i3) & 1048575;
            Unsafe unsafe = zzb;
            long j3 = iZzs;
            Object object = unsafe.getObject(obj2, j3);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i3] + " is present but null: " + obj2.toString());
            }
            zzix zzixVarZzv = zzv(i3);
            if (!zzI(obj, i3)) {
                if (zzL(object)) {
                    Object objZze = zzixVarZzv.zze();
                    zzixVarZzv.zzg(objZze, object);
                    unsafe.putObject(obj, j3, objZze);
                } else {
                    unsafe.putObject(obj, j3, object);
                }
                zzD(obj, i3);
                return;
            }
            Object object2 = unsafe.getObject(obj, j3);
            if (!zzL(object2)) {
                Object objZze2 = zzixVarZzv.zze();
                zzixVarZzv.zzg(objZze2, object2);
                unsafe.putObject(obj, j3, objZze2);
                object2 = objZze2;
            }
            zzixVarZzv.zzg(object2, object);
        }
    }

    private final void zzC(Object obj, Object obj2, int i3) {
        int i4 = this.zzc[i3];
        if (zzM(obj2, i4, i3)) {
            int iZzs = zzs(i3) & 1048575;
            Unsafe unsafe = zzb;
            long j3 = iZzs;
            Object object = unsafe.getObject(obj2, j3);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i3] + " is present but null: " + obj2.toString());
            }
            zzix zzixVarZzv = zzv(i3);
            if (!zzM(obj, i4, i3)) {
                if (zzL(object)) {
                    Object objZze = zzixVarZzv.zze();
                    zzixVarZzv.zzg(objZze, object);
                    unsafe.putObject(obj, j3, objZze);
                } else {
                    unsafe.putObject(obj, j3, object);
                }
                zzE(obj, i4, i3);
                return;
            }
            Object object2 = unsafe.getObject(obj, j3);
            if (!zzL(object2)) {
                Object objZze2 = zzixVarZzv.zze();
                zzixVarZzv.zzg(objZze2, object2);
                unsafe.putObject(obj, j3, objZze2);
                object2 = objZze2;
            }
            zzixVarZzv.zzg(object2, object);
        }
    }

    private final void zzD(Object obj, int i3) {
        int iZzp = zzp(i3);
        long j3 = 1048575 & iZzp;
        if (j3 == 1048575) {
            return;
        }
        zzjq.zzq(obj, j3, (1 << (iZzp >>> 20)) | zzjq.zzc(obj, j3));
    }

    private final void zzE(Object obj, int i3, int i4) {
        zzjq.zzq(obj, zzp(i4) & 1048575, i3);
    }

    private final void zzF(Object obj, int i3, Object obj2) {
        zzb.putObject(obj, zzs(i3) & 1048575, obj2);
        zzD(obj, i3);
    }

    private final void zzG(Object obj, int i3, int i4, Object obj2) {
        zzb.putObject(obj, zzs(i4) & 1048575, obj2);
        zzE(obj, i3, i4);
    }

    private final boolean zzH(Object obj, Object obj2, int i3) {
        return zzI(obj, i3) == zzI(obj2, i3);
    }

    private final boolean zzI(Object obj, int i3) {
        int iZzp = zzp(i3);
        long j3 = iZzp & 1048575;
        if (j3 != 1048575) {
            return (zzjq.zzc(obj, j3) & (1 << (iZzp >>> 20))) != 0;
        }
        int iZzs = zzs(i3);
        long j4 = iZzs & 1048575;
        switch (zzr(iZzs)) {
            case 0:
                return Double.doubleToRawLongBits(zzjq.zza(obj, j4)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzjq.zzb(obj, j4)) != 0;
            case 2:
                return zzjq.zzd(obj, j4) != 0;
            case 3:
                return zzjq.zzd(obj, j4) != 0;
            case 4:
                return zzjq.zzc(obj, j4) != 0;
            case 5:
                return zzjq.zzd(obj, j4) != 0;
            case 6:
                return zzjq.zzc(obj, j4) != 0;
            case 7:
                return zzjq.zzw(obj, j4);
            case 8:
                Object objZzf = zzjq.zzf(obj, j4);
                if (objZzf instanceof String) {
                    return !((String) objZzf).isEmpty();
                }
                if (objZzf instanceof zzgk) {
                    return !zzgk.zzb.equals(objZzf);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzjq.zzf(obj, j4) != null;
            case 10:
                return !zzgk.zzb.equals(zzjq.zzf(obj, j4));
            case 11:
                return zzjq.zzc(obj, j4) != 0;
            case 12:
                return zzjq.zzc(obj, j4) != 0;
            case 13:
                return zzjq.zzc(obj, j4) != 0;
            case 14:
                return zzjq.zzd(obj, j4) != 0;
            case 15:
                return zzjq.zzc(obj, j4) != 0;
            case 16:
                return zzjq.zzd(obj, j4) != 0;
            case 17:
                return zzjq.zzf(obj, j4) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zzJ(Object obj, int i3, int i4, int i5, int i6) {
        if (i4 == 1048575) {
            return zzI(obj, i3);
        }
        return (i5 & i6) != 0;
    }

    private static boolean zzK(Object obj, int i3, zzix zzixVar) {
        return zzixVar.zzk(zzjq.zzf(obj, i3 & 1048575));
    }

    private static boolean zzL(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzhk) {
            return ((zzhk) obj).zzA();
        }
        return true;
    }

    private final boolean zzM(Object obj, int i3, int i4) {
        return zzjq.zzc(obj, (long) (zzp(i4) & 1048575)) == i3;
    }

    private static boolean zzN(Object obj, long j3) {
        return ((Boolean) zzjq.zzf(obj, j3)).booleanValue();
    }

    private static final void zzO(int i3, Object obj, zzjw zzjwVar) throws IOException {
        if (obj instanceof String) {
            zzjwVar.zzG(i3, (String) obj);
        } else {
            zzjwVar.zzd(i3, (zzgk) obj);
        }
    }

    static zzjk zzd(Object obj) {
        zzhk zzhkVar = (zzhk) obj;
        zzjk zzjkVar = zzhkVar.zzc;
        if (zzjkVar != zzjk.zzc()) {
            return zzjkVar;
        }
        zzjk zzjkVarZzf = zzjk.zzf();
        zzhkVar.zzc = zzjkVarZzf;
        return zzjkVarZzf;
    }

    /* JADX WARN: Code duplicated, block: B:125:0x0265  */
    /* JADX WARN: Code duplicated, block: B:126:0x0268  */
    /* JADX WARN: Code duplicated, block: B:129:0x027f  */
    /* JADX WARN: Code duplicated, block: B:131:0x0283  */
    /* JADX WARN: Code duplicated, block: B:170:0x0345  */
    /* JADX WARN: Code duplicated, block: B:186:0x0394  */
    /* JADX WARN: Code duplicated, block: B:189:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:193:0x03af  */
    static zzip zzl(Class cls, zzij zzijVar, zzir zzirVar, zzhz zzhzVar, zzjj zzjjVar, zzgx zzgxVar, zzih zzihVar) {
        int i3;
        int iCharAt;
        int iCharAt2;
        int i4;
        int i5;
        int i6;
        int[] iArr;
        int i7;
        int i8;
        int i9;
        char cCharAt;
        int i10;
        char cCharAt2;
        int i11;
        char cCharAt3;
        int i12;
        char cCharAt4;
        int i13;
        char cCharAt5;
        int i14;
        char cCharAt6;
        int i15;
        char cCharAt7;
        int i16;
        char cCharAt8;
        int i17;
        int i18;
        int i19;
        int iObjectFieldOffset;
        int i20;
        int i21;
        int iObjectFieldOffset2;
        int i22;
        int i23;
        Field fieldZzz;
        int i24;
        char cCharAt9;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        Object obj;
        Field fieldZzz2;
        int i30;
        Object obj2;
        Field fieldZzz3;
        int i31;
        char cCharAt10;
        int i32;
        char cCharAt11;
        int i33;
        char cCharAt12;
        int i34;
        char cCharAt13;
        if (!(zzijVar instanceof zziw)) {
            throw null;
        }
        zziw zziwVar = (zziw) zzijVar;
        String strZzd = zziwVar.zzd();
        int length = strZzd.length();
        char c3 = 55296;
        if (strZzd.charAt(0) >= 55296) {
            int i35 = 1;
            while (true) {
                i3 = i35 + 1;
                if (strZzd.charAt(i35) < 55296) {
                    break;
                }
                i35 = i3;
            }
        } else {
            i3 = 1;
        }
        int i36 = i3 + 1;
        int iCharAt3 = strZzd.charAt(i3);
        if (iCharAt3 >= 55296) {
            int i37 = iCharAt3 & 8191;
            int i38 = 13;
            while (true) {
                i34 = i36 + 1;
                cCharAt13 = strZzd.charAt(i36);
                if (cCharAt13 < 55296) {
                    break;
                }
                i37 |= (cCharAt13 & 8191) << i38;
                i38 += 13;
                i36 = i34;
            }
            iCharAt3 = i37 | (cCharAt13 << i38);
            i36 = i34;
        }
        if (iCharAt3 == 0) {
            iArr = zza;
            i8 = 0;
            i6 = 0;
            iCharAt = 0;
            iCharAt2 = 0;
            i4 = 0;
            i7 = 0;
            i5 = 0;
        } else {
            int i39 = i36 + 1;
            int iCharAt4 = strZzd.charAt(i36);
            if (iCharAt4 >= 55296) {
                int i40 = iCharAt4 & 8191;
                int i41 = 13;
                while (true) {
                    i16 = i39 + 1;
                    cCharAt8 = strZzd.charAt(i39);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i40 |= (cCharAt8 & 8191) << i41;
                    i41 += 13;
                    i39 = i16;
                }
                iCharAt4 = i40 | (cCharAt8 << i41);
                i39 = i16;
            }
            int i42 = i39 + 1;
            int iCharAt5 = strZzd.charAt(i39);
            if (iCharAt5 >= 55296) {
                int i43 = iCharAt5 & 8191;
                int i44 = 13;
                while (true) {
                    i15 = i42 + 1;
                    cCharAt7 = strZzd.charAt(i42);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i43 |= (cCharAt7 & 8191) << i44;
                    i44 += 13;
                    i42 = i15;
                }
                iCharAt5 = i43 | (cCharAt7 << i44);
                i42 = i15;
            }
            int i45 = i42 + 1;
            int iCharAt6 = strZzd.charAt(i42);
            if (iCharAt6 >= 55296) {
                int i46 = iCharAt6 & 8191;
                int i47 = 13;
                while (true) {
                    i14 = i45 + 1;
                    cCharAt6 = strZzd.charAt(i45);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i46 |= (cCharAt6 & 8191) << i47;
                    i47 += 13;
                    i45 = i14;
                }
                iCharAt6 = i46 | (cCharAt6 << i47);
                i45 = i14;
            }
            int i48 = i45 + 1;
            int iCharAt7 = strZzd.charAt(i45);
            if (iCharAt7 >= 55296) {
                int i49 = iCharAt7 & 8191;
                int i50 = 13;
                while (true) {
                    i13 = i48 + 1;
                    cCharAt5 = strZzd.charAt(i48);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i49 |= (cCharAt5 & 8191) << i50;
                    i50 += 13;
                    i48 = i13;
                }
                iCharAt7 = i49 | (cCharAt5 << i50);
                i48 = i13;
            }
            int i51 = i48 + 1;
            iCharAt = strZzd.charAt(i48);
            if (iCharAt >= 55296) {
                int i52 = iCharAt & 8191;
                int i53 = 13;
                while (true) {
                    i12 = i51 + 1;
                    cCharAt4 = strZzd.charAt(i51);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i52 |= (cCharAt4 & 8191) << i53;
                    i53 += 13;
                    i51 = i12;
                }
                iCharAt = i52 | (cCharAt4 << i53);
                i51 = i12;
            }
            int i54 = i51 + 1;
            iCharAt2 = strZzd.charAt(i51);
            if (iCharAt2 >= 55296) {
                int i55 = iCharAt2 & 8191;
                int i56 = 13;
                while (true) {
                    i11 = i54 + 1;
                    cCharAt3 = strZzd.charAt(i54);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i55 |= (cCharAt3 & 8191) << i56;
                    i56 += 13;
                    i54 = i11;
                }
                iCharAt2 = i55 | (cCharAt3 << i56);
                i54 = i11;
            }
            int i57 = i54 + 1;
            int iCharAt8 = strZzd.charAt(i54);
            if (iCharAt8 >= 55296) {
                int i58 = iCharAt8 & 8191;
                int i59 = 13;
                while (true) {
                    i10 = i57 + 1;
                    cCharAt2 = strZzd.charAt(i57);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i58 |= (cCharAt2 & 8191) << i59;
                    i59 += 13;
                    i57 = i10;
                }
                iCharAt8 = i58 | (cCharAt2 << i59);
                i57 = i10;
            }
            int i60 = i57 + 1;
            int iCharAt9 = strZzd.charAt(i57);
            if (iCharAt9 >= 55296) {
                int i61 = iCharAt9 & 8191;
                int i62 = 13;
                while (true) {
                    i9 = i60 + 1;
                    cCharAt = strZzd.charAt(i60);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i61 |= (cCharAt & 8191) << i62;
                    i62 += 13;
                    i60 = i9;
                }
                iCharAt9 = i61 | (cCharAt << i62);
                i60 = i9;
            }
            int i63 = iCharAt4 + iCharAt4 + iCharAt5;
            int[] iArr2 = new int[iCharAt9 + iCharAt2 + iCharAt8];
            i4 = iCharAt6;
            i5 = iCharAt9;
            i6 = i63;
            iArr = iArr2;
            i7 = iCharAt7;
            i8 = iCharAt4;
            i36 = i60;
        }
        Unsafe unsafe = zzb;
        Object[] objArrZze = zziwVar.zze();
        Class<?> cls2 = zziwVar.zza().getClass();
        int i64 = i5 + iCharAt2;
        int i65 = iCharAt + iCharAt;
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr = new Object[i65];
        int i66 = i5;
        int i67 = i64;
        int i68 = 0;
        int i69 = 0;
        while (i36 < length) {
            int i70 = i36 + 1;
            int iCharAt10 = strZzd.charAt(i36);
            if (iCharAt10 >= c3) {
                int i71 = iCharAt10 & 8191;
                int i72 = i70;
                int i73 = 13;
                while (true) {
                    i33 = i72 + 1;
                    cCharAt12 = strZzd.charAt(i72);
                    if (cCharAt12 < c3) {
                        break;
                    }
                    i71 |= (cCharAt12 & 8191) << i73;
                    i73 += 13;
                    i72 = i33;
                }
                iCharAt10 = i71 | (cCharAt12 << i73);
                i17 = i33;
            } else {
                i17 = i70;
            }
            int i74 = i17 + 1;
            int iCharAt11 = strZzd.charAt(i17);
            if (iCharAt11 >= c3) {
                int i75 = iCharAt11 & 8191;
                int i76 = i74;
                int i77 = 13;
                while (true) {
                    i32 = i76 + 1;
                    cCharAt11 = strZzd.charAt(i76);
                    if (cCharAt11 < c3) {
                        break;
                    }
                    i75 |= (cCharAt11 & 8191) << i77;
                    i77 += 13;
                    i76 = i32;
                }
                iCharAt11 = i75 | (cCharAt11 << i77);
                i18 = i32;
            } else {
                i18 = i74;
            }
            if ((iCharAt11 & 1024) != 0) {
                iArr[i68] = i69;
                i68++;
            }
            int i78 = iCharAt11 & 255;
            int i79 = length;
            int i80 = iCharAt11 & C13781a.f101803n;
            int i81 = i7;
            if (i78 >= 51) {
                int i82 = i18 + 1;
                int iCharAt12 = strZzd.charAt(i18);
                if (iCharAt12 >= 55296) {
                    int i83 = iCharAt12 & 8191;
                    int i84 = i82;
                    int i85 = 13;
                    while (true) {
                        i31 = i84 + 1;
                        cCharAt10 = strZzd.charAt(i84);
                        i19 = i4;
                        if (cCharAt10 < 55296) {
                            break;
                        }
                        i83 |= (cCharAt10 & 8191) << i85;
                        i85 += 13;
                        i84 = i31;
                        i4 = i19;
                    }
                    iCharAt12 = i83 | (cCharAt10 << i85);
                    i27 = i31;
                } else {
                    i19 = i4;
                    i27 = i82;
                }
                int i86 = i78 - 51;
                int i87 = i27;
                if (i86 == 9 || i86 == 17) {
                    i28 = i6 + 1;
                    int i88 = i69 / 3;
                    objArr[i88 + i88 + 1] = objArrZze[i6];
                } else {
                    if (i86 == 12) {
                        if (zziwVar.zzc() == 1 || i80 != 0) {
                            i28 = i6 + 1;
                            int i89 = i69 / 3;
                            objArr[i89 + i89 + 1] = objArrZze[i6];
                        } else {
                            i80 = 0;
                        }
                    }
                    i29 = iCharAt12 + iCharAt12;
                    obj = objArrZze[i29];
                    if (obj instanceof Field) {
                        fieldZzz2 = (Field) obj;
                    } else {
                        fieldZzz2 = zzz(cls2, (String) obj);
                        objArrZze[i29] = fieldZzz2;
                    }
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZzz2);
                    i30 = i29 + 1;
                    obj2 = objArrZze[i30];
                    int i90 = i80;
                    if (obj2 instanceof Field) {
                        fieldZzz3 = (Field) obj2;
                    } else {
                        fieldZzz3 = zzz(cls2, (String) obj2);
                        objArrZze[i30] = fieldZzz3;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzz3);
                    iObjectFieldOffset = iObjectFieldOffset3;
                    i22 = i90;
                    zziwVar = zziwVar;
                    cls2 = cls2;
                    i20 = i87;
                    strZzd = strZzd;
                    i21 = 0;
                }
                i6 = i28;
                i29 = iCharAt12 + iCharAt12;
                obj = objArrZze[i29];
                if (obj instanceof Field) {
                    fieldZzz2 = (Field) obj;
                } else {
                    fieldZzz2 = zzz(cls2, (String) obj);
                    objArrZze[i29] = fieldZzz2;
                }
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldZzz2);
                i30 = i29 + 1;
                obj2 = objArrZze[i30];
                int i91 = i80;
                if (obj2 instanceof Field) {
                    fieldZzz3 = (Field) obj2;
                } else {
                    fieldZzz3 = zzz(cls2, (String) obj2);
                    objArrZze[i30] = fieldZzz3;
                }
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzz3);
                iObjectFieldOffset = iObjectFieldOffset4;
                i22 = i91;
                zziwVar = zziwVar;
                cls2 = cls2;
                i20 = i87;
                strZzd = strZzd;
                i21 = 0;
            } else {
                i19 = i4;
                i6++;
                Field fieldZzz4 = zzz(cls2, (String) objArrZze[i6]);
                if (i78 == 9 || i78 == 17) {
                    int i92 = i69 / 3;
                    objArr[i92 + i92 + 1] = fieldZzz4.getType();
                } else {
                    if (i78 != 27) {
                        if (i78 == 49) {
                            i26 = i6 + 2;
                            i25 = 1;
                        } else if (i78 == 12 || i78 == 30 || i78 == 44) {
                            zziwVar = zziwVar;
                            if (zziwVar.zzc() == 1 || i80 != 0) {
                                i26 = i6 + 2;
                                int i93 = i69 / 3;
                                objArr[i93 + i93 + 1] = objArrZze[i6];
                                i6 = i26;
                            } else {
                                i80 = 0;
                            }
                        } else if (i78 == 50) {
                            int i94 = i6 + 2;
                            int i95 = i66 + 1;
                            iArr[i66] = i69;
                            int i96 = i69 / 3;
                            int i97 = i96 + i96;
                            objArr[i97] = objArrZze[i6];
                            if (i80 != 0) {
                                i6 += 3;
                                objArr[i97 + 1] = objArrZze[i94];
                                i66 = i95;
                                zziwVar = zziwVar;
                            } else {
                                i6 = i94;
                                i66 = i95;
                                i80 = 0;
                            }
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzz4);
                        if ((iCharAt11 & 4096) != 0 || i78 > 17) {
                            i20 = i18;
                            i21 = 0;
                            iObjectFieldOffset2 = 1048575;
                        } else {
                            int i98 = i18 + 1;
                            int iCharAt13 = strZzd.charAt(i18);
                            if (iCharAt13 >= 55296) {
                                int i99 = iCharAt13 & 8191;
                                int i100 = 13;
                                while (true) {
                                    i24 = i98 + 1;
                                    cCharAt9 = strZzd.charAt(i98);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i99 |= (cCharAt9 & 8191) << i100;
                                    i100 += 13;
                                    i98 = i24;
                                }
                                iCharAt13 = i99 | (cCharAt9 << i100);
                                i23 = i24;
                            } else {
                                i23 = i98;
                            }
                            int i101 = i8 + i8 + (iCharAt13 / 32);
                            Object obj3 = objArrZze[i101];
                            if (obj3 instanceof Field) {
                                fieldZzz = (Field) obj3;
                            } else {
                                fieldZzz = zzz(cls2, (String) obj3);
                                objArrZze[i101] = fieldZzz;
                            }
                            i21 = iCharAt13 % 32;
                            i20 = i23;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzz);
                        }
                        if (i78 < 18 && i78 <= 49) {
                            iArr[i67] = iObjectFieldOffset;
                            i67++;
                        }
                        i22 = i80;
                    } else {
                        i25 = 1;
                        i26 = i6 + 2;
                    }
                    int i102 = i69 / 3;
                    objArr[i102 + i102 + i25] = objArrZze[i6];
                    i6 = i26;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzz4);
                    if ((iCharAt11 & 4096) != 0) {
                        i20 = i18;
                        i21 = 0;
                        iObjectFieldOffset2 = 1048575;
                    } else {
                        i20 = i18;
                        i21 = 0;
                        iObjectFieldOffset2 = 1048575;
                    }
                    if (i78 < 18) {
                    }
                    i22 = i80;
                }
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzz4);
                if ((iCharAt11 & 4096) != 0) {
                    i20 = i18;
                    i21 = 0;
                    iObjectFieldOffset2 = 1048575;
                } else {
                    i20 = i18;
                    i21 = 0;
                    iObjectFieldOffset2 = 1048575;
                }
                if (i78 < 18) {
                }
                i22 = i80;
            }
            int i103 = i69 + 1;
            iArr3[i69] = iCharAt10;
            int i104 = i69 + 2;
            Class<?> cls3 = cls2;
            iArr3[i103] = ((iCharAt11 & 512) != 0 ? DriveFile.MODE_WRITE_ONLY : 0) | ((iCharAt11 & 256) != 0 ? DriveFile.MODE_READ_ONLY : 0) | (i22 != 0 ? Integer.MIN_VALUE : 0) | (i78 << 20) | iObjectFieldOffset;
            i69 += 3;
            iArr3[i104] = (i21 << 20) | iObjectFieldOffset2;
            strZzd = strZzd;
            length = i79;
            i7 = i81;
            zziwVar = zziwVar;
            i4 = i19;
            c3 = 55296;
            i36 = i20;
            cls2 = cls3;
        }
        return new zzip(iArr3, objArr, i4, i7, zziwVar.zza(), false, iArr, i5, i64, zzirVar, zzhzVar, zzjjVar, zzgxVar, zzihVar);
    }

    private static double zzm(Object obj, long j3) {
        return ((Double) zzjq.zzf(obj, j3)).doubleValue();
    }

    private static float zzn(Object obj, long j3) {
        return ((Float) zzjq.zzf(obj, j3)).floatValue();
    }

    private static int zzo(Object obj, long j3) {
        return ((Integer) zzjq.zzf(obj, j3)).intValue();
    }

    private final int zzp(int i3) {
        return this.zzc[i3 + 2];
    }

    private final int zzq(int i3, int i4) {
        int length = (this.zzc.length / 3) - 1;
        while (i4 <= length) {
            int i5 = (length + i4) >>> 1;
            int i6 = i5 * 3;
            int i7 = this.zzc[i6];
            if (i3 == i7) {
                return i6;
            }
            if (i3 < i7) {
                length = i5 - 1;
            } else {
                i4 = i5 + 1;
            }
        }
        return -1;
    }

    private static int zzr(int i3) {
        return (i3 >>> 20) & 255;
    }

    private final int zzs(int i3) {
        return this.zzc[i3 + 1];
    }

    private static long zzt(Object obj, long j3) {
        return ((Long) zzjq.zzf(obj, j3)).longValue();
    }

    private final zzhm zzu(int i3) {
        int i4 = i3 / 3;
        return (zzhm) this.zzd[i4 + i4 + 1];
    }

    private final zzix zzv(int i3) {
        Object[] objArr = this.zzd;
        int i4 = i3 / 3;
        int i5 = i4 + i4;
        zzix zzixVar = (zzix) objArr[i5];
        if (zzixVar != null) {
            return zzixVar;
        }
        zzix zzixVarZzb = zziu.zza().zzb((Class) objArr[i5 + 1]);
        this.zzd[i5] = zzixVarZzb;
        return zzixVarZzb;
    }

    private final Object zzw(int i3) {
        int i4 = i3 / 3;
        return this.zzd[i4 + i4];
    }

    private final Object zzx(Object obj, int i3) {
        zzix zzixVarZzv = zzv(i3);
        int iZzs = zzs(i3) & 1048575;
        if (!zzI(obj, i3)) {
            return zzixVarZzv.zze();
        }
        Object object = zzb.getObject(obj, iZzs);
        if (zzL(object)) {
            return object;
        }
        Object objZze = zzixVarZzv.zze();
        if (object != null) {
            zzixVarZzv.zzg(objZze, object);
        }
        return objZze;
    }

    private final Object zzy(Object obj, int i3, int i4) {
        zzix zzixVarZzv = zzv(i4);
        if (!zzM(obj, i3, i4)) {
            return zzixVarZzv.zze();
        }
        Object object = zzb.getObject(obj, zzs(i4) & 1048575);
        if (zzL(object)) {
            return object;
        }
        Object objZze = zzixVarZzv.zze();
        if (object != null) {
            zzixVarZzv.zzg(objZze, object);
        }
        return objZze;
    }

    private static Field zzz(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    /* JADX WARN: Code duplicated, block: B:143:0x038f  */
    /* JADX WARN: Code duplicated, block: B:180:0x0486  */
    @Override // com.google.android.gms.internal.play_billing.zzix
    public final int zza(Object obj) {
        int i3;
        int i4;
        int i5;
        int iZzz;
        int iZzz2;
        int iZzz3;
        int iZzA;
        int iZzz4;
        int iZzz5;
        int iZzd;
        int iZzz6;
        int iZzh;
        int iZzg;
        int size;
        int iZzz7;
        int iZzz8;
        int iZzz9;
        int iZze;
        int iZzz10;
        int iZzz11;
        int iZzw;
        Unsafe unsafe = zzb;
        boolean z2 = false;
        int i6 = 1048575;
        int i7 = 1048575;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        while (i9 < this.zzc.length) {
            int iZzs = zzs(i9);
            int iZzr = zzr(iZzs);
            int[] iArr = this.zzc;
            int i11 = iArr[i9];
            int i12 = iArr[i9 + 2];
            int i13 = i12 & i6;
            if (iZzr <= 17) {
                if (i13 != i7) {
                    i8 = i13 == i6 ? 0 : unsafe.getInt(obj, i13);
                    i7 = i13;
                }
                i3 = i7;
                i4 = i8;
                i5 = 1 << (i12 >>> 20);
            } else {
                i3 = i7;
                i4 = i8;
                i5 = 0;
            }
            int i14 = iZzs & i6;
            if (iZzr >= zzhc.zzJ.zza()) {
                zzhc.zzW.zza();
            }
            long j3 = i14;
            switch (iZzr) {
                case 0:
                    if (zzJ(obj, i9, i3, i4, i5)) {
                        iZzz = zzgr.zzz(i11 << 3);
                        iZzh = iZzz + 8;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 1:
                    if (zzJ(obj, i9, i3, i4, i5)) {
                        iZzz2 = zzgr.zzz(i11 << 3);
                        iZzh = iZzz2 + 4;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 2:
                    if (zzJ(obj, i9, i3, i4, i5)) {
                        long j4 = unsafe.getLong(obj, j3);
                        iZzz3 = zzgr.zzz(i11 << 3);
                        iZzA = zzgr.zzA(j4);
                        iZzh = iZzz3 + iZzA;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 3:
                    if (zzJ(obj, i9, i3, i4, i5)) {
                        long j5 = unsafe.getLong(obj, j3);
                        iZzz3 = zzgr.zzz(i11 << 3);
                        iZzA = zzgr.zzA(j5);
                        iZzh = iZzz3 + iZzA;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 4:
                    if (zzJ(obj, i9, i3, i4, i5)) {
                        long j6 = unsafe.getInt(obj, j3);
                        iZzz3 = zzgr.zzz(i11 << 3);
                        iZzA = zzgr.zzA(j6);
                        iZzh = iZzz3 + iZzA;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 5:
                    if (zzJ(obj, i9, i3, i4, i5)) {
                        iZzz = zzgr.zzz(i11 << 3);
                        iZzh = iZzz + 8;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 6:
                    if (zzJ(obj, i9, i3, i4, i5)) {
                        iZzz2 = zzgr.zzz(i11 << 3);
                        iZzh = iZzz2 + 4;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 7:
                    if (zzJ(obj, i9, i3, i4, i5)) {
                        iZzz4 = zzgr.zzz(i11 << 3);
                        iZzh = iZzz4 + 1;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 8:
                    if (zzJ(obj, i9, i3, i4, i5)) {
                        int i15 = i11 << 3;
                        Object object = unsafe.getObject(obj, j3);
                        if (object instanceof zzgk) {
                            iZzz5 = zzgr.zzz(i15);
                            iZzd = ((zzgk) object).zzd();
                            iZzz6 = zzgr.zzz(iZzd);
                            iZzh = iZzz5 + iZzz6 + iZzd;
                            i10 += iZzh;
                        } else {
                            iZzz3 = zzgr.zzz(i15);
                            iZzA = zzgr.zzy((String) object);
                            iZzh = iZzz3 + iZzA;
                            i10 += iZzh;
                        }
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 9:
                    if (zzJ(obj, i9, i3, i4, i5)) {
                        iZzh = zziz.zzh(i11, unsafe.getObject(obj, j3), zzv(i9));
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 10:
                    if (zzJ(obj, i9, i3, i4, i5)) {
                        zzgk zzgkVar = (zzgk) unsafe.getObject(obj, j3);
                        iZzz5 = zzgr.zzz(i11 << 3);
                        iZzd = zzgkVar.zzd();
                        iZzz6 = zzgr.zzz(iZzd);
                        iZzh = iZzz5 + iZzz6 + iZzd;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 11:
                    if (zzJ(obj, i9, i3, i4, i5)) {
                        int i16 = unsafe.getInt(obj, j3);
                        iZzz3 = zzgr.zzz(i11 << 3);
                        iZzA = zzgr.zzz(i16);
                        iZzh = iZzz3 + iZzA;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 12:
                    if (zzJ(obj, i9, i3, i4, i5)) {
                        long j7 = unsafe.getInt(obj, j3);
                        iZzz3 = zzgr.zzz(i11 << 3);
                        iZzA = zzgr.zzA(j7);
                        iZzh = iZzz3 + iZzA;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 13:
                    if (zzJ(obj, i9, i3, i4, i5)) {
                        iZzz2 = zzgr.zzz(i11 << 3);
                        iZzh = iZzz2 + 4;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 14:
                    if (zzJ(obj, i9, i3, i4, i5)) {
                        iZzz = zzgr.zzz(i11 << 3);
                        iZzh = iZzz + 8;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 15:
                    if (zzJ(obj, i9, i3, i4, i5)) {
                        int i17 = unsafe.getInt(obj, j3);
                        iZzz3 = zzgr.zzz(i11 << 3);
                        iZzA = zzgr.zzz((i17 >> 31) ^ (i17 + i17));
                        iZzh = iZzz3 + iZzA;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 16:
                    if (zzJ(obj, i9, i3, i4, i5)) {
                        long j8 = unsafe.getLong(obj, j3);
                        iZzz3 = zzgr.zzz(i11 << 3);
                        iZzA = zzgr.zzA((j8 >> 63) ^ (j8 + j8));
                        iZzh = iZzz3 + iZzA;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 17:
                    if (zzJ(obj, i9, i3, i4, i5)) {
                        iZzh = zzgr.zzw(i11, (zzim) unsafe.getObject(obj, j3), zzv(i9));
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 18:
                    iZzh = zziz.zzd(i11, (List) unsafe.getObject(obj, j3), z2);
                    i10 += iZzh;
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 19:
                    iZzh = zziz.zzb(i11, (List) unsafe.getObject(obj, j3), z2);
                    i10 += iZzh;
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(obj, j3);
                    int i18 = zziz.zza;
                    if (list.size() == 0) {
                        iZzg = 0;
                    } else {
                        iZzg = zziz.zzg(list) + (list.size() * zzgr.zzz(i11 << 3));
                    }
                    i10 += iZzg;
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(obj, j3);
                    int i19 = zziz.zza;
                    size = list2.size();
                    if (size == 0) {
                        iZzh = 0;
                    } else {
                        iZzz3 = zziz.zzl(list2);
                        iZzz7 = zzgr.zzz(i11 << 3);
                        iZzA = size * iZzz7;
                        iZzh = iZzz3 + iZzA;
                    }
                    i10 += iZzh;
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(obj, j3);
                    int i20 = zziz.zza;
                    size = list3.size();
                    if (size == 0) {
                        iZzh = 0;
                    } else {
                        iZzz3 = zziz.zzf(list3);
                        iZzz7 = zzgr.zzz(i11 << 3);
                        iZzA = size * iZzz7;
                        iZzh = iZzz3 + iZzA;
                    }
                    i10 += iZzh;
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 23:
                    iZzh = zziz.zzd(i11, (List) unsafe.getObject(obj, j3), z2);
                    i10 += iZzh;
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 24:
                    iZzh = zziz.zzb(i11, (List) unsafe.getObject(obj, j3), z2);
                    i10 += iZzh;
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(obj, j3);
                    int i21 = zziz.zza;
                    int size2 = list4.size();
                    if (size2 == 0) {
                        iZzh = 0;
                    } else {
                        iZzh = size2 * (zzgr.zzz(i11 << 3) + 1);
                    }
                    i10 += iZzh;
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(obj, j3);
                    int i22 = zziz.zza;
                    int size3 = list5.size();
                    if (size3 == 0) {
                        iZzg = 0;
                    } else {
                        iZzg = zzgr.zzz(i11 << 3) * size3;
                        if (list5 instanceof zzhy) {
                            zzhy zzhyVar = (zzhy) list5;
                            for (int i23 = 0; i23 < size3; i23++) {
                                Object objZzc = zzhyVar.zzc();
                                if (objZzc instanceof zzgk) {
                                    int iZzd2 = ((zzgk) objZzc).zzd();
                                    iZzg += zzgr.zzz(iZzd2) + iZzd2;
                                } else {
                                    iZzg += zzgr.zzy((String) objZzc);
                                }
                            }
                        } else {
                            for (int i24 = 0; i24 < size3; i24++) {
                                Object obj2 = list5.get(i24);
                                if (obj2 instanceof zzgk) {
                                    int iZzd3 = ((zzgk) obj2).zzd();
                                    iZzg += zzgr.zzz(iZzd3) + iZzd3;
                                } else {
                                    iZzg += zzgr.zzy((String) obj2);
                                }
                            }
                        }
                    }
                    i10 += iZzg;
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 27:
                    List list6 = (List) unsafe.getObject(obj, j3);
                    zzix zzixVarZzv = zzv(i9);
                    int i25 = zziz.zza;
                    int size4 = list6.size();
                    if (size4 == 0) {
                        iZzz8 = 0;
                    } else {
                        iZzz8 = zzgr.zzz(i11 << 3) * size4;
                        for (int i26 = 0; i26 < size4; i26++) {
                            Object obj3 = list6.get(i26);
                            if (obj3 instanceof zzhx) {
                                int iZza = ((zzhx) obj3).zza();
                                iZzz8 += zzgr.zzz(iZza) + iZza;
                            } else {
                                iZzz8 += zzgr.zzx((zzim) obj3, zzixVarZzv);
                            }
                        }
                    }
                    i10 += iZzz8;
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case Service.MONITORING_FIELD_NUMBER /* 28 */:
                    List list7 = (List) unsafe.getObject(obj, j3);
                    int i27 = zziz.zza;
                    int size5 = list7.size();
                    if (size5 == 0) {
                        iZzz9 = 0;
                    } else {
                        iZzz9 = size5 * zzgr.zzz(i11 << 3);
                        for (int i28 = 0; i28 < list7.size(); i28++) {
                            int iZzd4 = ((zzgk) list7.get(i28)).zzd();
                            iZzz9 += zzgr.zzz(iZzd4) + iZzd4;
                        }
                    }
                    i10 += iZzz9;
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 29:
                    List list8 = (List) unsafe.getObject(obj, j3);
                    int i29 = zziz.zza;
                    size = list8.size();
                    if (size == 0) {
                        iZzh = 0;
                    } else {
                        iZzz3 = zziz.zzk(list8);
                        iZzz7 = zzgr.zzz(i11 << 3);
                        iZzA = size * iZzz7;
                        iZzh = iZzz3 + iZzA;
                    }
                    i10 += iZzh;
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 30:
                    List list9 = (List) unsafe.getObject(obj, j3);
                    int i30 = zziz.zza;
                    size = list9.size();
                    if (size == 0) {
                        iZzh = 0;
                    } else {
                        iZzz3 = zziz.zza(list9);
                        iZzz7 = zzgr.zzz(i11 << 3);
                        iZzA = size * iZzz7;
                        iZzh = iZzz3 + iZzA;
                    }
                    i10 += iZzh;
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                    iZzh = zziz.zzb(i11, (List) unsafe.getObject(obj, j3), z2);
                    i10 += iZzh;
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 32:
                    iZzh = zziz.zzd(i11, (List) unsafe.getObject(obj, j3), z2);
                    i10 += iZzh;
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(obj, j3);
                    int i31 = zziz.zza;
                    size = list10.size();
                    if (size == 0) {
                        iZzh = 0;
                    } else {
                        iZzz3 = zziz.zzi(list10);
                        iZzz7 = zzgr.zzz(i11 << 3);
                        iZzA = size * iZzz7;
                        iZzh = iZzz3 + iZzA;
                    }
                    i10 += iZzh;
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                    List list11 = (List) unsafe.getObject(obj, j3);
                    int i32 = zziz.zza;
                    size = list11.size();
                    if (size == 0) {
                        iZzh = 0;
                    } else {
                        iZzz3 = zziz.zzj(list11);
                        iZzz7 = zzgr.zzz(i11 << 3);
                        iZzA = size * iZzz7;
                        iZzh = iZzz3 + iZzA;
                    }
                    i10 += iZzh;
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case C24020c9.f164483J /* 35 */:
                    iZze = zziz.zze((List) unsafe.getObject(obj, j3));
                    if (iZze > 0) {
                        iZzz10 = zzgr.zzz(i11 << 3);
                        iZzz11 = zzgr.zzz(iZze);
                        iZzz9 = iZzz10 + iZzz11 + iZze;
                        i10 += iZzz9;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 36:
                    iZze = zziz.zzc((List) unsafe.getObject(obj, j3));
                    if (iZze > 0) {
                        iZzz10 = zzgr.zzz(i11 << 3);
                        iZzz11 = zzgr.zzz(iZze);
                        iZzz9 = iZzz10 + iZzz11 + iZze;
                        i10 += iZzz9;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 37:
                    iZze = zziz.zzg((List) unsafe.getObject(obj, j3));
                    if (iZze > 0) {
                        iZzz10 = zzgr.zzz(i11 << 3);
                        iZzz11 = zzgr.zzz(iZze);
                        iZzz9 = iZzz10 + iZzz11 + iZze;
                        i10 += iZzz9;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case C24020c9.f164484K /* 38 */:
                    iZze = zziz.zzl((List) unsafe.getObject(obj, j3));
                    if (iZze > 0) {
                        iZzz10 = zzgr.zzz(i11 << 3);
                        iZzz11 = zzgr.zzz(iZze);
                        iZzz9 = iZzz10 + iZzz11 + iZze;
                        i10 += iZzz9;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                    iZze = zziz.zzf((List) unsafe.getObject(obj, j3));
                    if (iZze > 0) {
                        iZzz10 = zzgr.zzz(i11 << 3);
                        iZzz11 = zzgr.zzz(iZze);
                        iZzz9 = iZzz10 + iZzz11 + iZze;
                        i10 += iZzz9;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 40:
                    iZze = zziz.zze((List) unsafe.getObject(obj, j3));
                    if (iZze > 0) {
                        iZzz10 = zzgr.zzz(i11 << 3);
                        iZzz11 = zzgr.zzz(iZze);
                        iZzz9 = iZzz10 + iZzz11 + iZze;
                        i10 += iZzz9;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 41:
                    iZze = zziz.zzc((List) unsafe.getObject(obj, j3));
                    if (iZze > 0) {
                        iZzz10 = zzgr.zzz(i11 << 3);
                        iZzz11 = zzgr.zzz(iZze);
                        iZzz9 = iZzz10 + iZzz11 + iZze;
                        i10 += iZzz9;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 42:
                    List list12 = (List) unsafe.getObject(obj, j3);
                    int i33 = zziz.zza;
                    iZze = list12.size();
                    if (iZze > 0) {
                        iZzz10 = zzgr.zzz(i11 << 3);
                        iZzz11 = zzgr.zzz(iZze);
                        iZzz9 = iZzz10 + iZzz11 + iZze;
                        i10 += iZzz9;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 43:
                    iZze = zziz.zzk((List) unsafe.getObject(obj, j3));
                    if (iZze > 0) {
                        iZzz10 = zzgr.zzz(i11 << 3);
                        iZzz11 = zzgr.zzz(iZze);
                        iZzz9 = iZzz10 + iZzz11 + iZze;
                        i10 += iZzz9;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 44:
                    iZze = zziz.zza((List) unsafe.getObject(obj, j3));
                    if (iZze > 0) {
                        iZzz10 = zzgr.zzz(i11 << 3);
                        iZzz11 = zzgr.zzz(iZze);
                        iZzz9 = iZzz10 + iZzz11 + iZze;
                        i10 += iZzz9;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 45:
                    iZze = zziz.zzc((List) unsafe.getObject(obj, j3));
                    if (iZze > 0) {
                        iZzz10 = zzgr.zzz(i11 << 3);
                        iZzz11 = zzgr.zzz(iZze);
                        iZzz9 = iZzz10 + iZzz11 + iZze;
                        i10 += iZzz9;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 46:
                    iZze = zziz.zze((List) unsafe.getObject(obj, j3));
                    if (iZze > 0) {
                        iZzz10 = zzgr.zzz(i11 << 3);
                        iZzz11 = zzgr.zzz(iZze);
                        iZzz9 = iZzz10 + iZzz11 + iZze;
                        i10 += iZzz9;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 47:
                    iZze = zziz.zzi((List) unsafe.getObject(obj, j3));
                    if (iZze > 0) {
                        iZzz10 = zzgr.zzz(i11 << 3);
                        iZzz11 = zzgr.zzz(iZze);
                        iZzz9 = iZzz10 + iZzz11 + iZze;
                        i10 += iZzz9;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 48:
                    iZze = zziz.zzj((List) unsafe.getObject(obj, j3));
                    if (iZze > 0) {
                        iZzz10 = zzgr.zzz(i11 << 3);
                        iZzz11 = zzgr.zzz(iZze);
                        iZzz9 = iZzz10 + iZzz11 + iZze;
                        i10 += iZzz9;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 49:
                    List list13 = (List) unsafe.getObject(obj, j3);
                    zzix zzixVarZzv2 = zzv(i9);
                    int i34 = zziz.zza;
                    int size6 = list13.size();
                    if (size6 == 0) {
                        iZzw = 0;
                    } else {
                        iZzw = 0;
                        for (int i35 = 0; i35 < size6; i35++) {
                            iZzw += zzgr.zzw(i11, (zzim) list13.get(i35), zzixVarZzv2);
                        }
                    }
                    i10 += iZzw;
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 50:
                    zzig zzigVar = (zzig) unsafe.getObject(obj, j3);
                    if (zzigVar.isEmpty()) {
                        continue;
                    } else {
                        Iterator it = zzigVar.entrySet().iterator();
                        if (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            entry.getKey();
                            entry.getValue();
                            throw null;
                        }
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                    if (zzM(obj, i11, i9)) {
                        iZzz = zzgr.zzz(i11 << 3);
                        iZzh = iZzz + 8;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case IronSourceConstants.SET_USER_ID /* 52 */:
                    if (zzM(obj, i11, i9)) {
                        iZzz2 = zzgr.zzz(i11 << 3);
                        iZzh = iZzz2 + 4;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                    if (zzM(obj, i11, i9)) {
                        long jZzt = zzt(obj, j3);
                        iZzz3 = zzgr.zzz(i11 << 3);
                        iZzA = zzgr.zzA(jZzt);
                        iZzh = iZzz3 + iZzA;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                    if (zzM(obj, i11, i9)) {
                        long jZzt2 = zzt(obj, j3);
                        iZzz3 = zzgr.zzz(i11 << 3);
                        iZzA = zzgr.zzA(jZzt2);
                        iZzh = iZzz3 + iZzA;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                    if (zzM(obj, i11, i9)) {
                        long jZzo = zzo(obj, j3);
                        iZzz3 = zzgr.zzz(i11 << 3);
                        iZzA = zzgr.zzA(jZzo);
                        iZzh = iZzz3 + iZzA;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                    if (zzM(obj, i11, i9)) {
                        iZzz = zzgr.zzz(i11 << 3);
                        iZzh = iZzz + 8;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                    if (zzM(obj, i11, i9)) {
                        iZzz2 = zzgr.zzz(i11 << 3);
                        iZzh = iZzz2 + 4;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 58:
                    if (zzM(obj, i11, i9)) {
                        iZzz4 = zzgr.zzz(i11 << 3);
                        iZzh = iZzz4 + 1;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 59:
                    if (zzM(obj, i11, i9)) {
                        int i36 = i11 << 3;
                        Object object2 = unsafe.getObject(obj, j3);
                        if (object2 instanceof zzgk) {
                            iZzz5 = zzgr.zzz(i36);
                            iZzd = ((zzgk) object2).zzd();
                            iZzz6 = zzgr.zzz(iZzd);
                            iZzh = iZzz5 + iZzz6 + iZzd;
                            i10 += iZzh;
                        } else {
                            iZzz3 = zzgr.zzz(i36);
                            iZzA = zzgr.zzy((String) object2);
                            iZzh = iZzz3 + iZzA;
                            i10 += iZzh;
                        }
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case C13864o6.f102389f /* 60 */:
                    if (zzM(obj, i11, i9)) {
                        iZzh = zziz.zzh(i11, unsafe.getObject(obj, j3), zzv(i9));
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 61:
                    if (zzM(obj, i11, i9)) {
                        zzgk zzgkVar2 = (zzgk) unsafe.getObject(obj, j3);
                        iZzz5 = zzgr.zzz(i11 << 3);
                        iZzd = zzgkVar2.zzd();
                        iZzz6 = zzgr.zzz(iZzd);
                        iZzh = iZzz5 + iZzz6 + iZzd;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case IronSourceConstants.RETRY_LIMIT /* 62 */:
                    if (zzM(obj, i11, i9)) {
                        int iZzo = zzo(obj, j3);
                        iZzz3 = zzgr.zzz(i11 << 3);
                        iZzA = zzgr.zzz(iZzo);
                        iZzh = iZzz3 + iZzA;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 63:
                    if (zzM(obj, i11, i9)) {
                        long jZzo2 = zzo(obj, j3);
                        iZzz3 = zzgr.zzz(i11 << 3);
                        iZzA = zzgr.zzA(jZzo2);
                        iZzh = iZzz3 + iZzA;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 64:
                    if (zzM(obj, i11, i9)) {
                        iZzz2 = zzgr.zzz(i11 << 3);
                        iZzh = iZzz2 + 4;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (zzM(obj, i11, i9)) {
                        iZzz = zzgr.zzz(i11 << 3);
                        iZzh = iZzz + 8;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 66:
                    if (zzM(obj, i11, i9)) {
                        int iZzo2 = zzo(obj, j3);
                        iZzz3 = zzgr.zzz(i11 << 3);
                        iZzA = zzgr.zzz((iZzo2 >> 31) ^ (iZzo2 + iZzo2));
                        iZzh = iZzz3 + iZzA;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 67:
                    if (zzM(obj, i11, i9)) {
                        long jZzt3 = zzt(obj, j3);
                        iZzz3 = zzgr.zzz(i11 << 3);
                        iZzA = zzgr.zzA((jZzt3 >> 63) ^ (jZzt3 + jZzt3));
                        iZzh = iZzz3 + iZzA;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 68:
                    if (zzM(obj, i11, i9)) {
                        iZzh = zzgr.zzw(i11, (zzim) unsafe.getObject(obj, j3), zzv(i9));
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                default:
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
            }
        }
        int iZza2 = i10 + ((zzhk) obj).zzc.zza();
        if (!this.zzh) {
            return iZza2;
        }
        zzhb zzhbVar = ((zzhh) obj).zzb;
        int iZzc = zzhbVar.zza.zzc();
        int iZzb = 0;
        for (int i37 = 0; i37 < iZzc; i37++) {
            Map.Entry entryZzg = zzhbVar.zza.zzg(i37);
            iZzb += zzhb.zzb((zzha) ((zzjb) entryZzg).zza(), entryZzg.getValue());
        }
        for (Map.Entry entry2 : zzhbVar.zza.zzd()) {
            iZzb += zzhb.zzb((zzha) entry2.getKey(), entry2.getValue());
        }
        return iZza2 + iZzb;
    }

    @Override // com.google.android.gms.internal.play_billing.zzix
    public final int zzb(Object obj) {
        int i3;
        long jDoubleToLongBits;
        int i4;
        int iFloatToIntBits;
        int i5;
        int i6 = 0;
        for (int i7 = 0; i7 < this.zzc.length; i7 += 3) {
            int iZzs = zzs(i7);
            int[] iArr = this.zzc;
            int i8 = 1048575 & iZzs;
            int iZzr = zzr(iZzs);
            int i9 = iArr[i7];
            long j3 = i8;
            int iHashCode = 37;
            switch (iZzr) {
                case 0:
                    i3 = i6 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(zzjq.zza(obj, j3));
                    byte[] bArr = zzhp.zzb;
                    i6 = i3 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 1:
                    i4 = i6 * 53;
                    iFloatToIntBits = Float.floatToIntBits(zzjq.zzb(obj, j3));
                    i6 = i4 + iFloatToIntBits;
                    break;
                case 2:
                    i3 = i6 * 53;
                    jDoubleToLongBits = zzjq.zzd(obj, j3);
                    byte[] bArr2 = zzhp.zzb;
                    i6 = i3 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 3:
                    i3 = i6 * 53;
                    jDoubleToLongBits = zzjq.zzd(obj, j3);
                    byte[] bArr3 = zzhp.zzb;
                    i6 = i3 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 4:
                    i4 = i6 * 53;
                    iFloatToIntBits = zzjq.zzc(obj, j3);
                    i6 = i4 + iFloatToIntBits;
                    break;
                case 5:
                    i3 = i6 * 53;
                    jDoubleToLongBits = zzjq.zzd(obj, j3);
                    byte[] bArr4 = zzhp.zzb;
                    i6 = i3 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 6:
                    i4 = i6 * 53;
                    iFloatToIntBits = zzjq.zzc(obj, j3);
                    i6 = i4 + iFloatToIntBits;
                    break;
                case 7:
                    i4 = i6 * 53;
                    iFloatToIntBits = zzhp.zza(zzjq.zzw(obj, j3));
                    i6 = i4 + iFloatToIntBits;
                    break;
                case 8:
                    i4 = i6 * 53;
                    iFloatToIntBits = ((String) zzjq.zzf(obj, j3)).hashCode();
                    i6 = i4 + iFloatToIntBits;
                    break;
                case 9:
                    i5 = i6 * 53;
                    Object objZzf = zzjq.zzf(obj, j3);
                    if (objZzf != null) {
                        iHashCode = objZzf.hashCode();
                    }
                    i6 = i5 + iHashCode;
                    break;
                case 10:
                    i4 = i6 * 53;
                    iFloatToIntBits = zzjq.zzf(obj, j3).hashCode();
                    i6 = i4 + iFloatToIntBits;
                    break;
                case 11:
                    i4 = i6 * 53;
                    iFloatToIntBits = zzjq.zzc(obj, j3);
                    i6 = i4 + iFloatToIntBits;
                    break;
                case 12:
                    i4 = i6 * 53;
                    iFloatToIntBits = zzjq.zzc(obj, j3);
                    i6 = i4 + iFloatToIntBits;
                    break;
                case 13:
                    i4 = i6 * 53;
                    iFloatToIntBits = zzjq.zzc(obj, j3);
                    i6 = i4 + iFloatToIntBits;
                    break;
                case 14:
                    i3 = i6 * 53;
                    jDoubleToLongBits = zzjq.zzd(obj, j3);
                    byte[] bArr5 = zzhp.zzb;
                    i6 = i3 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 15:
                    i4 = i6 * 53;
                    iFloatToIntBits = zzjq.zzc(obj, j3);
                    i6 = i4 + iFloatToIntBits;
                    break;
                case 16:
                    i3 = i6 * 53;
                    jDoubleToLongBits = zzjq.zzd(obj, j3);
                    byte[] bArr6 = zzhp.zzb;
                    i6 = i3 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 17:
                    i5 = i6 * 53;
                    Object objZzf2 = zzjq.zzf(obj, j3);
                    if (objZzf2 != null) {
                        iHashCode = objZzf2.hashCode();
                    }
                    i6 = i5 + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case Service.MONITORING_FIELD_NUMBER /* 28 */:
                case 29:
                case 30:
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                case 32:
                case 33:
                case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                case C24020c9.f164483J /* 35 */:
                case 36:
                case 37:
                case C24020c9.f164484K /* 38 */:
                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i4 = i6 * 53;
                    iFloatToIntBits = zzjq.zzf(obj, j3).hashCode();
                    i6 = i4 + iFloatToIntBits;
                    break;
                case 50:
                    i4 = i6 * 53;
                    iFloatToIntBits = zzjq.zzf(obj, j3).hashCode();
                    i6 = i4 + iFloatToIntBits;
                    break;
                case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                    if (zzM(obj, i9, i7)) {
                        i3 = i6 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(zzm(obj, j3));
                        byte[] bArr7 = zzhp.zzb;
                        i6 = i3 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case IronSourceConstants.SET_USER_ID /* 52 */:
                    if (zzM(obj, i9, i7)) {
                        i4 = i6 * 53;
                        iFloatToIntBits = Float.floatToIntBits(zzn(obj, j3));
                        i6 = i4 + iFloatToIntBits;
                    }
                    break;
                case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                    if (zzM(obj, i9, i7)) {
                        i3 = i6 * 53;
                        jDoubleToLongBits = zzt(obj, j3);
                        byte[] bArr8 = zzhp.zzb;
                        i6 = i3 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                    if (zzM(obj, i9, i7)) {
                        i3 = i6 * 53;
                        jDoubleToLongBits = zzt(obj, j3);
                        byte[] bArr9 = zzhp.zzb;
                        i6 = i3 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                    if (zzM(obj, i9, i7)) {
                        i4 = i6 * 53;
                        iFloatToIntBits = zzo(obj, j3);
                        i6 = i4 + iFloatToIntBits;
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                    if (zzM(obj, i9, i7)) {
                        i3 = i6 * 53;
                        jDoubleToLongBits = zzt(obj, j3);
                        byte[] bArr10 = zzhp.zzb;
                        i6 = i3 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                    if (zzM(obj, i9, i7)) {
                        i4 = i6 * 53;
                        iFloatToIntBits = zzo(obj, j3);
                        i6 = i4 + iFloatToIntBits;
                    }
                    break;
                case 58:
                    if (zzM(obj, i9, i7)) {
                        i4 = i6 * 53;
                        iFloatToIntBits = zzhp.zza(zzN(obj, j3));
                        i6 = i4 + iFloatToIntBits;
                    }
                    break;
                case 59:
                    if (zzM(obj, i9, i7)) {
                        i4 = i6 * 53;
                        iFloatToIntBits = ((String) zzjq.zzf(obj, j3)).hashCode();
                        i6 = i4 + iFloatToIntBits;
                    }
                    break;
                case C13864o6.f102389f /* 60 */:
                    if (zzM(obj, i9, i7)) {
                        i4 = i6 * 53;
                        iFloatToIntBits = zzjq.zzf(obj, j3).hashCode();
                        i6 = i4 + iFloatToIntBits;
                    }
                    break;
                case 61:
                    if (zzM(obj, i9, i7)) {
                        i4 = i6 * 53;
                        iFloatToIntBits = zzjq.zzf(obj, j3).hashCode();
                        i6 = i4 + iFloatToIntBits;
                    }
                    break;
                case IronSourceConstants.RETRY_LIMIT /* 62 */:
                    if (zzM(obj, i9, i7)) {
                        i4 = i6 * 53;
                        iFloatToIntBits = zzo(obj, j3);
                        i6 = i4 + iFloatToIntBits;
                    }
                    break;
                case 63:
                    if (zzM(obj, i9, i7)) {
                        i4 = i6 * 53;
                        iFloatToIntBits = zzo(obj, j3);
                        i6 = i4 + iFloatToIntBits;
                    }
                    break;
                case 64:
                    if (zzM(obj, i9, i7)) {
                        i4 = i6 * 53;
                        iFloatToIntBits = zzo(obj, j3);
                        i6 = i4 + iFloatToIntBits;
                    }
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (zzM(obj, i9, i7)) {
                        i3 = i6 * 53;
                        jDoubleToLongBits = zzt(obj, j3);
                        byte[] bArr11 = zzhp.zzb;
                        i6 = i3 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 66:
                    if (zzM(obj, i9, i7)) {
                        i4 = i6 * 53;
                        iFloatToIntBits = zzo(obj, j3);
                        i6 = i4 + iFloatToIntBits;
                    }
                    break;
                case 67:
                    if (zzM(obj, i9, i7)) {
                        i3 = i6 * 53;
                        jDoubleToLongBits = zzt(obj, j3);
                        byte[] bArr12 = zzhp.zzb;
                        i6 = i3 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 68:
                    if (zzM(obj, i9, i7)) {
                        i4 = i6 * 53;
                        iFloatToIntBits = zzjq.zzf(obj, j3).hashCode();
                        i6 = i4 + iFloatToIntBits;
                    }
                    break;
            }
        }
        int iHashCode2 = (i6 * 53) + ((zzhk) obj).zzc.hashCode();
        return this.zzh ? (iHashCode2 * 53) + ((zzhh) obj).zzb.zza.hashCode() : iHashCode2;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0288  */
    /* JADX WARN: Code duplicated, block: B:104:0x0290  */
    /* JADX WARN: Code duplicated, block: B:106:0x0294  */
    /* JADX WARN: Code duplicated, block: B:110:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:112:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:121:0x0314  */
    /* JADX WARN: Code duplicated, block: B:123:0x0324  */
    /* JADX WARN: Code duplicated, block: B:125:0x0328  */
    /* JADX WARN: Code duplicated, block: B:127:0x032e  */
    /* JADX WARN: Code duplicated, block: B:137:0x036f  */
    /* JADX WARN: Code duplicated, block: B:138:0x0371  */
    /* JADX WARN: Code duplicated, block: B:162:0x0462  */
    /* JADX WARN: Code duplicated, block: B:166:0x0471  */
    /* JADX WARN: Code duplicated, block: B:168:0x0477  */
    /* JADX WARN: Code duplicated, block: B:169:0x047a  */
    /* JADX WARN: Code duplicated, block: B:174:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:176:0x04da  */
    /* JADX WARN: Code duplicated, block: B:178:0x04f1  */
    /* JADX WARN: Code duplicated, block: B:180:0x0502  */
    /* JADX WARN: Code duplicated, block: B:183:0x050a  */
    /* JADX WARN: Code duplicated, block: B:185:0x050d  */
    /* JADX WARN: Code duplicated, block: B:187:0x052d  */
    /* JADX WARN: Code duplicated, block: B:189:0x0535 A[LOOP:2: B:186:0x052b->B:189:0x0535, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:192:0x0557  */
    /* JADX WARN: Code duplicated, block: B:194:0x0563  */
    /* JADX WARN: Code duplicated, block: B:196:0x0568  */
    /* JADX WARN: Code duplicated, block: B:198:0x0577 A[LOOP:3: B:197:0x0575->B:198:0x0577, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:205:0x059b  */
    /* JADX WARN: Code duplicated, block: B:207:0x059f  */
    /* JADX WARN: Code duplicated, block: B:209:0x05b2  */
    /* JADX WARN: Code duplicated, block: B:211:0x05ba A[LOOP:4: B:208:0x05b0->B:211:0x05ba, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:215:0x05d9  */
    /* JADX WARN: Code duplicated, block: B:217:0x05e0  */
    /* JADX WARN: Code duplicated, block: B:219:0x05ed A[LOOP:5: B:218:0x05eb->B:219:0x05ed, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:224:0x0604 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:225:0x0606  */
    /* JADX WARN: Code duplicated, block: B:227:0x0619  */
    /* JADX WARN: Code duplicated, block: B:229:0x0621 A[LOOP:6: B:226:0x0617->B:229:0x0621, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:230:0x062f  */
    /* JADX WARN: Code duplicated, block: B:232:0x0636  */
    /* JADX WARN: Code duplicated, block: B:233:0x063b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:234:0x063d  */
    /* JADX WARN: Code duplicated, block: B:237:0x0654  */
    /* JADX WARN: Code duplicated, block: B:239:0x0658  */
    /* JADX WARN: Code duplicated, block: B:241:0x0662  */
    /* JADX WARN: Code duplicated, block: B:243:0x0676 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:244:0x0678  */
    /* JADX WARN: Code duplicated, block: B:247:0x0681  */
    /* JADX WARN: Code duplicated, block: B:251:0x0697  */
    /* JADX WARN: Code duplicated, block: B:252:0x069f  */
    /* JADX WARN: Code duplicated, block: B:255:0x06b0  */
    /* JADX WARN: Code duplicated, block: B:258:0x06c8  */
    /* JADX WARN: Code duplicated, block: B:25:0x0066  */
    /* JADX WARN: Code duplicated, block: B:261:0x06d9  */
    /* JADX WARN: Code duplicated, block: B:263:0x06e2  */
    /* JADX WARN: Code duplicated, block: B:265:0x06ed  */
    /* JADX WARN: Code duplicated, block: B:267:0x06f5  */
    /* JADX WARN: Code duplicated, block: B:269:0x06f9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:270:0x06fb  */
    /* JADX WARN: Code duplicated, block: B:271:0x0701  */
    /* JADX WARN: Code duplicated, block: B:274:0x070b  */
    /* JADX WARN: Code duplicated, block: B:276:0x0713  */
    /* JADX WARN: Code duplicated, block: B:278:0x071b  */
    /* JADX WARN: Code duplicated, block: B:280:0x071f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:292:0x074f  */
    /* JADX WARN: Code duplicated, block: B:293:0x0754  */
    /* JADX WARN: Code duplicated, block: B:295:0x075e  */
    /* JADX WARN: Code duplicated, block: B:296:0x0786  */
    /* JADX WARN: Code duplicated, block: B:297:0x0795  */
    /* JADX WARN: Code duplicated, block: B:299:0x07a3  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:301:0x07ab  */
    /* JADX WARN: Code duplicated, block: B:303:0x07b5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:304:0x07b7  */
    /* JADX WARN: Code duplicated, block: B:306:0x07bf  */
    /* JADX WARN: Code duplicated, block: B:308:0x07cf  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:310:0x07d7  */
    /* JADX WARN: Code duplicated, block: B:312:0x07df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:321:0x0804  */
    /* JADX WARN: Code duplicated, block: B:323:0x0812 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:324:0x0814  */
    /* JADX WARN: Code duplicated, block: B:325:0x081a  */
    /* JADX WARN: Code duplicated, block: B:327:0x0822  */
    /* JADX WARN: Code duplicated, block: B:329:0x0831  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:331:0x0839  */
    /* JADX WARN: Code duplicated, block: B:333:0x0841 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:337:0x084f  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:347:0x0879  */
    /* JADX WARN: Code duplicated, block: B:349:0x0883  */
    /* JADX WARN: Code duplicated, block: B:351:0x0892  */
    /* JADX WARN: Code duplicated, block: B:353:0x08a0  */
    /* JADX WARN: Code duplicated, block: B:355:0x08aa  */
    /* JADX WARN: Code duplicated, block: B:356:0x08ac  */
    /* JADX WARN: Code duplicated, block: B:35:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:362:0x08bc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:363:0x08be  */
    /* JADX WARN: Code duplicated, block: B:365:0x08cd  */
    /* JADX WARN: Code duplicated, block: B:366:0x08cf  */
    /* JADX WARN: Code duplicated, block: B:369:0x08d5  */
    /* JADX WARN: Code duplicated, block: B:371:0x08dd  */
    /* JADX WARN: Code duplicated, block: B:373:0x08e7  */
    /* JADX WARN: Code duplicated, block: B:374:0x08e9  */
    /* JADX WARN: Code duplicated, block: B:377:0x08f1  */
    /* JADX WARN: Code duplicated, block: B:379:0x0900  */
    /* JADX WARN: Code duplicated, block: B:381:0x0910  */
    /* JADX WARN: Code duplicated, block: B:383:0x091c A[LOOP:14: B:382:0x091a->B:383:0x091c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:390:0x0935  */
    /* JADX WARN: Code duplicated, block: B:392:0x0938  */
    /* JADX WARN: Code duplicated, block: B:394:0x0948  */
    /* JADX WARN: Code duplicated, block: B:396:0x0950 A[LOOP:15: B:393:0x0946->B:396:0x0950, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:397:0x095a  */
    /* JADX WARN: Code duplicated, block: B:399:0x0969  */
    /* JADX WARN: Code duplicated, block: B:401:0x0979  */
    /* JADX WARN: Code duplicated, block: B:403:0x0985 A[LOOP:16: B:402:0x0983->B:403:0x0985, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:410:0x099f  */
    /* JADX WARN: Code duplicated, block: B:412:0x09a2  */
    /* JADX WARN: Code duplicated, block: B:414:0x09b2  */
    /* JADX WARN: Code duplicated, block: B:416:0x09ba A[LOOP:17: B:413:0x09b0->B:416:0x09ba, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:420:0x09cd  */
    /* JADX WARN: Code duplicated, block: B:422:0x09dc  */
    /* JADX WARN: Code duplicated, block: B:423:0x09e2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:424:0x09e4  */
    /* JADX WARN: Code duplicated, block: B:425:0x09fe  */
    /* JADX WARN: Code duplicated, block: B:427:0x0a0e  */
    /* JADX WARN: Code duplicated, block: B:429:0x0a1d A[LOOP:18: B:428:0x0a1b->B:429:0x0a1d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:431:0x0a2a  */
    /* JADX WARN: Code duplicated, block: B:434:0x0a35 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:435:0x0a37  */
    /* JADX WARN: Code duplicated, block: B:437:0x0a48  */
    /* JADX WARN: Code duplicated, block: B:439:0x0a50 A[LOOP:19: B:436:0x0a46->B:439:0x0a50, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:443:0x0a61  */
    /* JADX WARN: Code duplicated, block: B:445:0x0a70  */
    /* JADX WARN: Code duplicated, block: B:447:0x0a81  */
    /* JADX WARN: Code duplicated, block: B:449:0x0a8d A[LOOP:20: B:448:0x0a8b->B:449:0x0a8d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:451:0x0a9d  */
    /* JADX WARN: Code duplicated, block: B:456:0x0aab  */
    /* JADX WARN: Code duplicated, block: B:458:0x0aae  */
    /* JADX WARN: Code duplicated, block: B:460:0x0ac3  */
    /* JADX WARN: Code duplicated, block: B:462:0x0acb A[LOOP:21: B:459:0x0ac1->B:462:0x0acb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:463:0x0ad9  */
    /* JADX WARN: Code duplicated, block: B:465:0x0ae8  */
    /* JADX WARN: Code duplicated, block: B:467:0x0af9  */
    /* JADX WARN: Code duplicated, block: B:469:0x0b05 A[LOOP:22: B:468:0x0b03->B:469:0x0b05, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:472:0x0b1c  */
    /* JADX WARN: Code duplicated, block: B:477:0x0b2d  */
    /* JADX WARN: Code duplicated, block: B:479:0x0b32  */
    /* JADX WARN: Code duplicated, block: B:481:0x0b47  */
    /* JADX WARN: Code duplicated, block: B:483:0x0b51 A[LOOP:23: B:480:0x0b45->B:483:0x0b51, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:486:0x0b65  */
    /* JADX WARN: Code duplicated, block: B:492:0x0b91  */
    /* JADX WARN: Code duplicated, block: B:498:0x0bba  */
    /* JADX WARN: Code duplicated, block: B:502:0x0bd0  */
    /* JADX WARN: Code duplicated, block: B:504:0x0be3  */
    /* JADX WARN: Code duplicated, block: B:506:0x0bf0  */
    /* JADX WARN: Code duplicated, block: B:508:0x0bf3  */
    /* JADX WARN: Code duplicated, block: B:509:0x0c24  */
    /* JADX WARN: Code duplicated, block: B:510:0x0c2b  */
    /* JADX WARN: Code duplicated, block: B:512:0x0c34  */
    /* JADX WARN: Code duplicated, block: B:515:0x0c5d  */
    /* JADX WARN: Code duplicated, block: B:517:0x0c68  */
    /* JADX WARN: Code duplicated, block: B:518:0x0c7d  */
    /* JADX WARN: Code duplicated, block: B:520:0x0c88  */
    /* JADX WARN: Code duplicated, block: B:524:0x0c9a  */
    /* JADX WARN: Code duplicated, block: B:528:0x0cc0  */
    /* JADX WARN: Code duplicated, block: B:530:0x0ccb  */
    /* JADX WARN: Code duplicated, block: B:532:0x0ce1  */
    /* JADX WARN: Code duplicated, block: B:534:0x0ce9  */
    /* JADX WARN: Code duplicated, block: B:535:0x0d12  */
    /* JADX WARN: Code duplicated, block: B:536:0x0d15  */
    /* JADX WARN: Code duplicated, block: B:538:0x0d27  */
    /* JADX WARN: Code duplicated, block: B:540:0x0d2f  */
    /* JADX WARN: Code duplicated, block: B:541:0x0d35  */
    /* JADX WARN: Code duplicated, block: B:550:0x0d5e  */
    /* JADX WARN: Code duplicated, block: B:552:0x0d6d  */
    /* JADX WARN: Code duplicated, block: B:554:0x0d77  */
    /* JADX WARN: Code duplicated, block: B:555:0x0d79  */
    /* JADX WARN: Code duplicated, block: B:557:0x0d86  */
    /* JADX WARN: Code duplicated, block: B:559:0x0d96  */
    /* JADX WARN: Code duplicated, block: B:560:0x0da8  */
    /* JADX WARN: Code duplicated, block: B:562:0x0db8  */
    /* JADX WARN: Code duplicated, block: B:563:0x0dca  */
    /* JADX WARN: Code duplicated, block: B:565:0x0dd9  */
    /* JADX WARN: Code duplicated, block: B:566:0x0deb  */
    /* JADX WARN: Code duplicated, block: B:568:0x0dfa  */
    /* JADX WARN: Code duplicated, block: B:569:0x0e0b  */
    /* JADX WARN: Code duplicated, block: B:571:0x0e1b  */
    /* JADX WARN: Code duplicated, block: B:572:0x0e30  */
    /* JADX WARN: Code duplicated, block: B:574:0x0e40  */
    /* JADX WARN: Code duplicated, block: B:575:0x0e55 A[PHI: r10 r11 r12 r14 r42
      0x0e55: PHI (r10v59 com.google.android.gms.internal.play_billing.zzfz) = 
      (r10v38 com.google.android.gms.internal.play_billing.zzfz)
      (r10v39 com.google.android.gms.internal.play_billing.zzfz)
      (r10v40 com.google.android.gms.internal.play_billing.zzfz)
      (r10v41 com.google.android.gms.internal.play_billing.zzfz)
      (r10v42 com.google.android.gms.internal.play_billing.zzfz)
      (r10v43 com.google.android.gms.internal.play_billing.zzfz)
      (r10v44 com.google.android.gms.internal.play_billing.zzfz)
      (r10v45 com.google.android.gms.internal.play_billing.zzfz)
      (r10v47 com.google.android.gms.internal.play_billing.zzfz)
      (r10v52 com.google.android.gms.internal.play_billing.zzfz)
      (r10v60 com.google.android.gms.internal.play_billing.zzfz)
     binds: [B:573:0x0e3e, B:570:0x0e19, B:567:0x0df8, B:564:0x0dd7, B:561:0x0db6, B:558:0x0d94, B:551:0x0d6b, B:537:0x0d25, B:531:0x0cd8, B:514:0x0c54, B:505:0x0be7] A[DONT_GENERATE, DONT_INLINE]
      0x0e55: PHI (r11v67 int) = 
      (r11v44 int)
      (r11v45 int)
      (r11v46 int)
      (r11v47 int)
      (r11v48 int)
      (r11v49 int)
      (r11v50 int)
      (r11v51 int)
      (r11v53 int)
      (r11v59 int)
      (r13v42 int)
     binds: [B:573:0x0e3e, B:570:0x0e19, B:567:0x0df8, B:564:0x0dd7, B:561:0x0db6, B:558:0x0d94, B:551:0x0d6b, B:537:0x0d25, B:531:0x0cd8, B:514:0x0c54, B:505:0x0be7] A[DONT_GENERATE, DONT_INLINE]
      0x0e55: PHI (r12v58 int) = 
      (r12v29 int)
      (r12v30 int)
      (r12v31 int)
      (r12v32 int)
      (r12v33 int)
      (r12v34 int)
      (r12v35 int)
      (r12v36 int)
      (r12v39 int)
      (r12v47 int)
      (r11v43 int)
     binds: [B:573:0x0e3e, B:570:0x0e19, B:567:0x0df8, B:564:0x0dd7, B:561:0x0db6, B:558:0x0d94, B:551:0x0d6b, B:537:0x0d25, B:531:0x0cd8, B:514:0x0c54, B:505:0x0be7] A[DONT_GENERATE, DONT_INLINE]
      0x0e55: PHI (r14v62 com.google.android.gms.internal.play_billing.zzip<T>) = 
      (r14v37 com.google.android.gms.internal.play_billing.zzip<T>)
      (r14v38 com.google.android.gms.internal.play_billing.zzip<T>)
      (r14v39 com.google.android.gms.internal.play_billing.zzip<T>)
      (r14v40 com.google.android.gms.internal.play_billing.zzip<T>)
      (r14v41 com.google.android.gms.internal.play_billing.zzip<T>)
      (r14v42 com.google.android.gms.internal.play_billing.zzip<T>)
      (r14v43 com.google.android.gms.internal.play_billing.zzip<T>)
      (r14v44 com.google.android.gms.internal.play_billing.zzip<T>)
      (r14v48 com.google.android.gms.internal.play_billing.zzip<T>)
      (r14v56 com.google.android.gms.internal.play_billing.zzip<T>)
      (r14v63 com.google.android.gms.internal.play_billing.zzip<T>)
     binds: [B:573:0x0e3e, B:570:0x0e19, B:567:0x0df8, B:564:0x0dd7, B:561:0x0db6, B:558:0x0d94, B:551:0x0d6b, B:537:0x0d25, B:531:0x0cd8, B:514:0x0c54, B:505:0x0be7] A[DONT_GENERATE, DONT_INLINE]
      0x0e55: PHI (r42v16 int) = 
      (r42v0 int)
      (r42v1 int)
      (r42v2 int)
      (r42v3 int)
      (r42v4 int)
      (r42v5 int)
      (r42v6 int)
      (r42v7 int)
      (r42v9 int)
      (r42v11 int)
      (r42v17 int)
     binds: [B:573:0x0e3e, B:570:0x0e19, B:567:0x0df8, B:564:0x0dd7, B:561:0x0db6, B:558:0x0d94, B:551:0x0d6b, B:537:0x0d25, B:531:0x0cd8, B:514:0x0c54, B:505:0x0be7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:584:0x0e8b  */
    /* JADX WARN: Code duplicated, block: B:586:0x0e95  */
    /* JADX WARN: Code duplicated, block: B:588:0x0e9f  */
    /* JADX WARN: Code duplicated, block: B:591:0x0eba  */
    /* JADX WARN: Code duplicated, block: B:621:0x00c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:622:0x0117 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:623:0x0153 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:624:0x017d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:625:0x01b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:626:0x01cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:627:0x01fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:628:0x0363 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:629:0x0389 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:630:0x03a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:631:0x03c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:632:0x03e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:633:0x0407 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:634:0x0428 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:635:0x0465 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:636:0x0595 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:637:0x05fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:638:0x0749 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:639:0x0743 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:640:0x0735 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:641:0x072f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:642:0x07fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:643:0x07f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:644:0x0873 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:645:0x086b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:646:0x0863 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:647:0x085b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:648:0x08b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:649:0x092f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:650:0x0929 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:651:0x0999 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:652:0x0993 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:653:0x0a2f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:654:0x0aa5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:655:0x0a9f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:656:0x0b27 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:657:0x0b21 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:658:0x0b6a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:659:0x0ba7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:661:0x0e58 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:663:0x0eb6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:664:0x0055 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:665:0x0448 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:666:0x010c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:667:0x0148 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:668:0x0170 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:669:0x01a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:670:0x01c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:671:0x01ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:672:0x0354 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:673:0x0379 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:674:0x0395 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:675:0x03b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:676:0x03d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:677:0x03f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:678:0x0418 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:679:0x00fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:680:0x00c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:681:0x0142 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:682:0x016c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:683:0x016c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:684:0x016c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:685:0x016c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:686:0x034e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:687:0x030c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:688:0x02e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:689:0x0280 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:690:0x02aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:691:0x02d0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:692:0x0348 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:693:0x0376 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:694:0x0376 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:695:0x0376 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:696:0x0376 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:697:0x0376 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:698:0x0376 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:699:0x0439 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:700:0x008c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:701:0x04b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:702:0x0b7c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:703:0x0ba4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:704:0x0e6b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:713:0x054a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:716:0x05c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:719:0x05c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:721:0x06c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:724:0x06aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:727:0x073b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:728:0x0727 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:729:0x0721 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:735:0x07f8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:736:0x07e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:737:0x07e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:742:0x0869 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:743:0x0847 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:744:0x0843 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:753:0x08ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:758:0x08b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x0201  */
    /* JADX WARN: Code duplicated, block: B:761:0x09c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:764:0x0a5a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:767:0x0a5a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:769:0x0b61 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:770:0x0b63 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:772:0x0264 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:773:0x02d6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:776:0x0264 A[EDGE_INSN: B:776:0x0264->B:774:0x0264 BREAK  A[LOOP:27: B:90:0x0251->B:93:0x025b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:778:0x0248 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x020b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x020d  */
    /* JADX WARN: Code duplicated, block: B:79:0x0218  */
    /* JADX WARN: Code duplicated, block: B:81:0x0223  */
    /* JADX WARN: Code duplicated, block: B:83:0x022a  */
    /* JADX WARN: Code duplicated, block: B:85:0x0232 A[LOOP:24: B:82:0x0228->B:85:0x0232, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:87:0x023e  */
    /* JADX WARN: Code duplicated, block: B:91:0x0253  */
    /* JADX WARN: Code duplicated, block: B:93:0x025b A[LOOP:27: B:90:0x0251->B:93:0x025b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:95:0x0266  */
    /* JADX WARN: Code duplicated, block: B:97:0x026e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:98:0x0270  */
    final int zzc(Object obj, byte[] bArr, int i3, int i4, int i5, zzfz zzfzVar) throws IOException {
        int i6;
        Unsafe unsafe;
        int i7;
        zzip<T> zzipVar;
        int i8;
        int i9;
        int i10;
        int i11;
        int iZzq;
        zzfz zzfzVar2;
        int i12;
        int i13;
        int i14;
        int i15;
        int iZzg;
        zzgw zzgwVar;
        zzim zzimVar;
        int i16;
        int[] iArr;
        int i17;
        int iZzr;
        long j3;
        int i18;
        String str;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        Unsafe unsafe2;
        boolean z2;
        boolean z3;
        int iZzh;
        int i24;
        int i25;
        int iZzh2;
        int i26;
        int length;
        int i27;
        char[] cArr;
        int i28;
        int i29;
        int i30;
        byte b3;
        byte b4;
        byte b5;
        int i31;
        int i32;
        Unsafe unsafe3;
        int i33;
        int i34;
        int i35;
        Unsafe unsafe4;
        int i36;
        zzfz zzfzVar3;
        int i37;
        int i38;
        int i39;
        int i40;
        zzfz zzfzVar4;
        int i41;
        int i42;
        zzip<T> zzipVar2;
        Unsafe unsafe5;
        Object object;
        Unsafe unsafe6;
        long j4;
        int i43;
        int iZzk;
        boolean z4;
        int iZzh3;
        int i44;
        int i45;
        zzip<T> zzipVar3;
        int i46;
        int i47;
        int i48;
        int iZza;
        int i49;
        int i50;
        zzhm zzhmVarZzu;
        int iZzh4;
        long j5;
        Unsafe unsafe7;
        zzho zzhoVarZzd;
        zzho zzhoVar;
        int i51;
        boolean z5;
        int i52;
        int i53;
        int i54;
        zzgt zzgtVar;
        int iZzh5;
        zzgt zzgtVar2;
        int iZzh6;
        int i55;
        int i56;
        boolean z6;
        boolean z7;
        int i57;
        int iZzk2;
        zzhd zzhdVar;
        int iZzh7;
        zzhd zzhdVar2;
        int iZzh8;
        int i58;
        int i59;
        zzib zzibVar;
        int iZzh9;
        zzib zzibVar2;
        int iZzh10;
        int i60;
        zzip<T> zzipVar4;
        int i61;
        int i62;
        zzib zzibVar3;
        int iZzh11;
        zzib zzibVar4;
        int iZzh12;
        int i63;
        int i64;
        zzhl zzhlVar;
        int iZzh13;
        zzhl zzhlVar2;
        int i65;
        int i66;
        zzgb zzgbVar;
        int iZzk3;
        boolean z8;
        int iZzh14;
        boolean z9;
        zzgb zzgbVar2;
        int i67;
        boolean z10;
        int iZzh15;
        int i68;
        int i69;
        int iZzh16;
        int i70;
        int i71;
        int i72;
        Object obj2;
        int iZzh17;
        int i73;
        int i74;
        int i75;
        int iZzh18;
        int i76;
        int iZzh19;
        int i77;
        int iZzj;
        zzhm zzhmVarZzu2;
        zzjj zzjjVar;
        int i78;
        int i79;
        Iterator it;
        Object objZzn;
        int iIntValue;
        int size;
        Object objZzn2;
        int i80;
        int i81;
        Integer num;
        int iIntValue2;
        int i82;
        zzhl zzhlVar3;
        int iZzh20;
        int iZzh21;
        zzhl zzhlVar4;
        int iZzh22;
        int i83;
        zzib zzibVar5;
        int iZzh23;
        zzib zzibVar6;
        int i84;
        int i85;
        zzix zzixVarZzv;
        int iZzc;
        int i86;
        int iZzh24;
        zzho zzhoVarZzd2;
        int size2;
        int i87;
        zzip<T> zzipVar5 = this;
        int i88 = i4;
        i5 = i5;
        zzfz zzfzVar5 = zzfzVar;
        int i89 = 3;
        zzA(obj);
        Unsafe unsafe8 = zzb;
        int i90 = 0;
        int i91 = -1;
        int iZzl = i3;
        int i92 = -1;
        int i93 = 0;
        int i94 = 1048575;
        int i95 = 0;
        int i96 = 0;
        while (true) {
            if (iZzl < i88) {
                int iZzi = iZzl + 1;
                int i97 = bArr[iZzl];
                if (i97 < 0) {
                    iZzi = zzga.zzi(i97, bArr, iZzi, zzfzVar5);
                    i97 = zzfzVar5.zza;
                }
                int i98 = i97 >>> 3;
                if (i98 > i92) {
                    iZzq = (i98 < zzipVar5.zze || i98 > zzipVar5.zzf) ? -1 : zzipVar5.zzq(i98, i93 / i89);
                } else {
                    if (i98 < zzipVar5.zze || i98 > zzipVar5.zzf) {
                        i11 = -1;
                    } else {
                        iZzq = zzipVar5.zzq(i98, i90);
                    }
                    if (i11 == i91) {
                        zzfzVar2 = zzfzVar5;
                        i10 = i97;
                        i12 = i98;
                        unsafe = unsafe8;
                        i13 = 0;
                        zzipVar = zzipVar5;
                        i14 = iZzi;
                        i5 = i5;
                    } else {
                        i16 = i97 & 7;
                        iArr = zzipVar5.zzc;
                        i17 = iArr[i11 + 1];
                        iZzr = zzr(i17);
                        j3 = i17 & 1048575;
                        i18 = i97;
                        str = "Protocol message had invalid UTF-8.";
                        if (iZzr <= 17) {
                            int i99 = iArr[i11 + 2];
                            i19 = 1 << (i99 >>> 20);
                            i20 = i99 & 1048575;
                            i21 = i94;
                            if (i20 != i21) {
                                if (i21 != 1048575) {
                                    unsafe8.putInt(obj, i21, i95);
                                }
                                if (i20 == 1048575) {
                                    i33 = 0;
                                } else {
                                    i33 = unsafe8.getInt(obj, i20);
                                }
                                i94 = i20;
                                i95 = i33;
                            } else {
                                i94 = i21;
                            }
                            switch (iZzr) {
                                case 0:
                                    iZzi = iZzi;
                                    i22 = i98;
                                    unsafe2 = unsafe8;
                                    i23 = i11;
                                    zzfzVar2 = zzfzVar5;
                                    if (i16 == 1) {
                                        iZzl = iZzi + 8;
                                        i95 |= i19;
                                        zzjq.zzo(obj, j3, Double.longBitsToDouble(zzga.zzn(bArr, iZzi)));
                                        i88 = i4;
                                        i5 = i5;
                                        zzfzVar5 = zzfzVar2;
                                        i93 = i23;
                                        i96 = i18;
                                        i92 = i22;
                                        i89 = 3;
                                        i91 = -1;
                                        unsafe8 = unsafe2;
                                        i90 = 0;
                                    } else {
                                        i14 = iZzi;
                                        unsafe = unsafe2;
                                        i13 = i23;
                                        i10 = i18;
                                        i12 = i22;
                                        zzipVar = zzipVar5;
                                        i5 = i5;
                                    }
                                    break;
                                case 1:
                                    iZzi = iZzi;
                                    i22 = i98;
                                    unsafe2 = unsafe8;
                                    i23 = i11;
                                    zzfzVar2 = zzfzVar5;
                                    if (i16 == 5) {
                                        iZzl = iZzi + 4;
                                        i95 |= i19;
                                        zzjq.zzp(obj, j3, Float.intBitsToFloat(zzga.zzb(bArr, iZzi)));
                                        i88 = i4;
                                        i5 = i5;
                                        zzfzVar5 = zzfzVar2;
                                        i93 = i23;
                                        i96 = i18;
                                        i92 = i22;
                                        i89 = 3;
                                        i91 = -1;
                                        unsafe8 = unsafe2;
                                        i90 = 0;
                                    } else {
                                        i14 = iZzi;
                                        unsafe = unsafe2;
                                        i13 = i23;
                                        i10 = i18;
                                        i12 = i22;
                                        zzipVar = zzipVar5;
                                        i5 = i5;
                                    }
                                    break;
                                case 2:
                                case 3:
                                    iZzi = iZzi;
                                    i22 = i98;
                                    unsafe2 = unsafe8;
                                    i23 = i11;
                                    zzfzVar2 = zzfzVar5;
                                    if (i16 == 0) {
                                        i95 |= i19;
                                        iZzl = zzga.zzk(bArr, iZzi, zzfzVar2);
                                        unsafe2.putLong(obj, j3, zzfzVar2.zzb);
                                        i88 = i4;
                                        i5 = i5;
                                        zzfzVar5 = zzfzVar2;
                                        i93 = i23;
                                        i96 = i18;
                                        i92 = i22;
                                        i89 = 3;
                                        i91 = -1;
                                        unsafe8 = unsafe2;
                                        i90 = 0;
                                    } else {
                                        i14 = iZzi;
                                        unsafe = unsafe2;
                                        i13 = i23;
                                        i10 = i18;
                                        i12 = i22;
                                        zzipVar = zzipVar5;
                                        i5 = i5;
                                    }
                                    break;
                                case 4:
                                case 11:
                                    iZzi = iZzi;
                                    i22 = i98;
                                    unsafe2 = unsafe8;
                                    i23 = i11;
                                    zzfzVar2 = zzfzVar5;
                                    if (i16 == 0) {
                                        i95 |= i19;
                                        iZzl = zzga.zzh(bArr, iZzi, zzfzVar2);
                                        unsafe2.putInt(obj, j3, zzfzVar2.zza);
                                        i88 = i4;
                                        i5 = i5;
                                        zzfzVar5 = zzfzVar2;
                                        i93 = i23;
                                        i96 = i18;
                                        i92 = i22;
                                        i89 = 3;
                                        i91 = -1;
                                        unsafe8 = unsafe2;
                                        i90 = 0;
                                    } else {
                                        i14 = iZzi;
                                        unsafe = unsafe2;
                                        i13 = i23;
                                        i10 = i18;
                                        i12 = i22;
                                        zzipVar = zzipVar5;
                                        i5 = i5;
                                    }
                                    break;
                                case 5:
                                case 14:
                                    iZzi = iZzi;
                                    i22 = i98;
                                    unsafe2 = unsafe8;
                                    i23 = i11;
                                    zzfzVar2 = zzfzVar5;
                                    if (i16 == 1) {
                                        iZzl = iZzi + 8;
                                        i95 |= i19;
                                        unsafe2.putLong(obj, j3, zzga.zzn(bArr, iZzi));
                                        i88 = i4;
                                        i5 = i5;
                                        zzfzVar5 = zzfzVar2;
                                        i93 = i23;
                                        i96 = i18;
                                        i92 = i22;
                                        i89 = 3;
                                        i91 = -1;
                                        unsafe8 = unsafe2;
                                        i90 = 0;
                                    } else {
                                        i14 = iZzi;
                                        unsafe = unsafe2;
                                        i13 = i23;
                                        i10 = i18;
                                        i12 = i22;
                                        zzipVar = zzipVar5;
                                        i5 = i5;
                                    }
                                    break;
                                case 6:
                                case 13:
                                    iZzi = iZzi;
                                    i22 = i98;
                                    unsafe2 = unsafe8;
                                    i23 = i11;
                                    zzfzVar2 = zzfzVar5;
                                    if (i16 == 5) {
                                        iZzl = iZzi + 4;
                                        i95 |= i19;
                                        unsafe2.putInt(obj, j3, zzga.zzb(bArr, iZzi));
                                        i88 = i4;
                                        i5 = i5;
                                        zzfzVar5 = zzfzVar2;
                                        i93 = i23;
                                        i96 = i18;
                                        i92 = i22;
                                        i89 = 3;
                                        i91 = -1;
                                        unsafe8 = unsafe2;
                                        i90 = 0;
                                    } else {
                                        i14 = iZzi;
                                        unsafe = unsafe2;
                                        i13 = i23;
                                        i10 = i18;
                                        i12 = i22;
                                        zzipVar = zzipVar5;
                                        i5 = i5;
                                    }
                                    break;
                                case 7:
                                    iZzi = iZzi;
                                    i22 = i98;
                                    unsafe2 = unsafe8;
                                    i23 = i11;
                                    zzfzVar2 = zzfzVar5;
                                    if (i16 == 0) {
                                        i95 |= i19;
                                        iZzl = zzga.zzk(bArr, iZzi, zzfzVar2);
                                        if (zzfzVar2.zzb != 0) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        zzjq.zzm(obj, j3, z2);
                                        i88 = i4;
                                        i5 = i5;
                                        zzfzVar5 = zzfzVar2;
                                        i93 = i23;
                                        i96 = i18;
                                        i92 = i22;
                                        i89 = 3;
                                        i91 = -1;
                                        unsafe8 = unsafe2;
                                        i90 = 0;
                                    } else {
                                        i14 = iZzi;
                                        unsafe = unsafe2;
                                        i13 = i23;
                                        i10 = i18;
                                        i12 = i22;
                                        zzipVar = zzipVar5;
                                        i5 = i5;
                                    }
                                    break;
                                case 8:
                                    iZzi = iZzi;
                                    i22 = i98;
                                    unsafe2 = unsafe8;
                                    z3 = i18 == true ? 1 : 0;
                                    i23 = i11;
                                    zzfzVar2 = zzfzVar5;
                                    if (i16 == 2) {
                                        if ((i17 & DriveFile.MODE_WRITE_ONLY) != 0) {
                                            i25 = i95 | i19;
                                            iZzh2 = zzga.zzh(bArr, iZzi, zzfzVar2);
                                            i26 = zzfzVar2.zza;
                                            if (i26 >= 0) {
                                                throw new zzhr("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                            if (i26 == 0) {
                                                zzfzVar2.zzc = "";
                                                i29 = i25;
                                                i18 = z3 ? 1 : 0;
                                            } else {
                                                int i100 = zzjt.zza;
                                                length = bArr.length;
                                                if ((((length - iZzh2) - i26) | iZzh2 | i26) >= 0) {
                                                    throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(iZzh2), Integer.valueOf(i26)));
                                                }
                                                i27 = iZzh2 + i26;
                                                cArr = new char[i26];
                                                i28 = 0;
                                                while (iZzh2 < i27) {
                                                    b5 = bArr[iZzh2];
                                                    if (zzjr.zzd(b5)) {
                                                        iZzh2++;
                                                        cArr[i28] = (char) b5;
                                                        i28++;
                                                    } else {
                                                        while (true) {
                                                            z3 = z3;
                                                            while (true) {
                                                                if (iZzh2 < i27) {
                                                                    i30 = iZzh2 + 1;
                                                                    b3 = bArr[iZzh2];
                                                                    if (zzjr.zzd(b3)) {
                                                                        cArr[i28] = (char) b3;
                                                                        i28++;
                                                                        iZzh2 = i30;
                                                                        while (iZzh2 < i27) {
                                                                            b4 = bArr[iZzh2];
                                                                            if (zzjr.zzd(b4)) {
                                                                            }
                                                                            iZzh2++;
                                                                            cArr[i28] = (char) b4;
                                                                            i28++;
                                                                        }
                                                                    } else {
                                                                        int i101 = i25;
                                                                        if (b3 < -32) {
                                                                            boolean z11 = z3 ? 1 : 0;
                                                                            str = str;
                                                                            if (b3 < -16) {
                                                                                if (i30 < i27 - 1) {
                                                                                    throw new zzhr(str);
                                                                                }
                                                                                int i102 = iZzh2 + 2;
                                                                                iZzh2 += 3;
                                                                                zzjr.zzb(b3, bArr[i30], bArr[i102], cArr, i28);
                                                                                i28++;
                                                                            } else {
                                                                                if (i30 < i27 - 2) {
                                                                                    throw new zzhr(str);
                                                                                }
                                                                                byte b6 = bArr[i30];
                                                                                int i103 = iZzh2 + 3;
                                                                                byte b7 = bArr[iZzh2 + 2];
                                                                                iZzh2 += 4;
                                                                                zzjr.zza(b3, b6, b7, bArr[i103], cArr, i28);
                                                                                i28 += 2;
                                                                            }
                                                                            z3 = z11 ? 1 : 0;
                                                                        } else {
                                                                            if (i30 < i27) {
                                                                                throw new zzhr(str);
                                                                            }
                                                                            iZzh2 += 2;
                                                                            zzjr.zzc(b3, bArr[i30], cArr, i28);
                                                                            i28++;
                                                                        }
                                                                        i25 = i101;
                                                                        z3 = z3;
                                                                    }
                                                                } else {
                                                                    i29 = i25;
                                                                    i18 = z3 ? 1 : 0;
                                                                    zzfzVar2.zzc = new String(cArr, 0, i28);
                                                                    iZzh2 = i27;
                                                                }
                                                            }
                                                        }
                                                    }
                                                    break;
                                                }
                                                while (true) {
                                                    z3 = z3;
                                                    while (true) {
                                                        if (iZzh2 < i27) {
                                                            i30 = iZzh2 + 1;
                                                            b3 = bArr[iZzh2];
                                                            if (zzjr.zzd(b3)) {
                                                                cArr[i28] = (char) b3;
                                                                i28++;
                                                                iZzh2 = i30;
                                                                while (iZzh2 < i27) {
                                                                    b4 = bArr[iZzh2];
                                                                    if (zzjr.zzd(b4)) {
                                                                    }
                                                                    iZzh2++;
                                                                    cArr[i28] = (char) b4;
                                                                    i28++;
                                                                }
                                                            } else {
                                                                int i104 = i25;
                                                                if (b3 < -32) {
                                                                    boolean z12 = z3 ? 1 : 0;
                                                                    str = str;
                                                                    if (b3 < -16) {
                                                                        if (i30 < i27 - 1) {
                                                                            throw new zzhr(str);
                                                                        }
                                                                        int i105 = iZzh2 + 2;
                                                                        iZzh2 += 3;
                                                                        zzjr.zzb(b3, bArr[i30], bArr[i105], cArr, i28);
                                                                        i28++;
                                                                    } else {
                                                                        if (i30 < i27 - 2) {
                                                                            throw new zzhr(str);
                                                                        }
                                                                        byte b8 = bArr[i30];
                                                                        int i106 = iZzh2 + 3;
                                                                        byte b9 = bArr[iZzh2 + 2];
                                                                        iZzh2 += 4;
                                                                        zzjr.zza(b3, b8, b9, bArr[i106], cArr, i28);
                                                                        i28 += 2;
                                                                    }
                                                                    z3 = z12 ? 1 : 0;
                                                                } else {
                                                                    if (i30 < i27) {
                                                                        throw new zzhr(str);
                                                                    }
                                                                    iZzh2 += 2;
                                                                    zzjr.zzc(b3, bArr[i30], cArr, i28);
                                                                    i28++;
                                                                }
                                                                i25 = i104;
                                                                z3 = z3;
                                                            }
                                                        } else {
                                                            i29 = i25;
                                                            i18 = z3 ? 1 : 0;
                                                            zzfzVar2.zzc = new String(cArr, 0, i28);
                                                            iZzh2 = i27;
                                                        }
                                                    }
                                                }
                                            }
                                            i95 = i29;
                                            iZzl = iZzh2;
                                        } else {
                                            i18 = z3 ? 1 : 0;
                                            iZzh = zzga.zzh(bArr, iZzi, zzfzVar2);
                                            i24 = zzfzVar2.zza;
                                            if (i24 >= 0) {
                                                throw new zzhr("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                            int i107 = i95 | i19;
                                            if (i24 == 0) {
                                                zzfzVar2.zzc = "";
                                            } else {
                                                zzfzVar2.zzc = new String(bArr, iZzh, i24, zzhp.zza);
                                                iZzh += i24;
                                            }
                                            iZzl = iZzh;
                                            i95 = i107;
                                        }
                                        unsafe2.putObject(obj, j3, zzfzVar2.zzc);
                                        i88 = i4;
                                        i5 = i5;
                                        zzfzVar5 = zzfzVar2;
                                        i93 = i23;
                                        i96 = i18;
                                        i92 = i22;
                                        i89 = 3;
                                        i91 = -1;
                                        unsafe8 = unsafe2;
                                        i90 = 0;
                                    } else {
                                        i18 = z3 ? 1 : 0;
                                        i14 = iZzi;
                                        unsafe = unsafe2;
                                        i13 = i23;
                                        i10 = i18;
                                        i12 = i22;
                                        zzipVar = zzipVar5;
                                        i5 = i5;
                                    }
                                    break;
                                case 9:
                                    i22 = i98;
                                    unsafe2 = unsafe8;
                                    i31 = i18 == true ? 1 : 0;
                                    i23 = i11;
                                    zzfzVar2 = zzfzVar5;
                                    if (i16 == 2) {
                                        i95 |= i19;
                                        Object objZzx = zzipVar5.zzx(obj, i23);
                                        i88 = i4;
                                        int iZzm = zzga.zzm(objZzx, zzipVar5.zzv(i23), bArr, iZzi, i88, zzfzVar);
                                        zzipVar5.zzF(obj, i23, objZzx);
                                        iZzl = iZzm;
                                        zzfzVar5 = zzfzVar2;
                                        i96 = i31;
                                        i93 = i23;
                                        i92 = i22;
                                        i89 = 3;
                                        i91 = -1;
                                        unsafe8 = unsafe2;
                                        i90 = 0;
                                    } else {
                                        i18 = i31;
                                        i14 = iZzi;
                                        unsafe = unsafe2;
                                        i13 = i23;
                                        i10 = i18;
                                        i12 = i22;
                                        zzipVar = zzipVar5;
                                        i5 = i5;
                                    }
                                    break;
                                case 10:
                                    i22 = i98;
                                    unsafe2 = unsafe8;
                                    i31 = i18 == true ? 1 : 0;
                                    i23 = i11;
                                    zzfzVar2 = zzfzVar5;
                                    if (i16 == 2) {
                                        i95 |= i19;
                                        iZzl = zzga.zza(bArr, iZzi, zzfzVar2);
                                        unsafe2.putObject(obj, j3, zzfzVar2.zzc);
                                        i88 = i4;
                                        zzfzVar5 = zzfzVar2;
                                        i96 = i31;
                                        i93 = i23;
                                        i92 = i22;
                                        i89 = 3;
                                        i91 = -1;
                                        unsafe8 = unsafe2;
                                        i90 = 0;
                                    } else {
                                        i18 = i31;
                                        i14 = iZzi;
                                        unsafe = unsafe2;
                                        i13 = i23;
                                        i10 = i18;
                                        i12 = i22;
                                        zzipVar = zzipVar5;
                                        i5 = i5;
                                    }
                                    break;
                                case 12:
                                    i22 = i98;
                                    unsafe2 = unsafe8;
                                    i31 = i18 == true ? 1 : 0;
                                    i23 = i11;
                                    zzfzVar2 = zzfzVar5;
                                    if (i16 == 0) {
                                        iZzl = zzga.zzh(bArr, iZzi, zzfzVar2);
                                        i32 = zzfzVar2.zza;
                                        zzhm zzhmVarZzu3 = zzipVar5.zzu(i23);
                                        if ((i17 & Integer.MIN_VALUE) != 0 || zzhmVarZzu3 == null || zzhmVarZzu3.zza(i32)) {
                                            i95 |= i19;
                                            unsafe2.putInt(obj, j3, i32);
                                        } else {
                                            zzd(obj).zzj(i31 == true ? 1 : 0, Long.valueOf(i32));
                                        }
                                        i88 = i4;
                                        zzfzVar5 = zzfzVar2;
                                        i96 = i31;
                                        i93 = i23;
                                        i92 = i22;
                                        i89 = 3;
                                        i91 = -1;
                                        unsafe8 = unsafe2;
                                        i90 = 0;
                                    } else {
                                        i18 = i31;
                                        i14 = iZzi;
                                        unsafe = unsafe2;
                                        i13 = i23;
                                        i10 = i18;
                                        i12 = i22;
                                        zzipVar = zzipVar5;
                                        i5 = i5;
                                    }
                                    break;
                                case 15:
                                    i22 = i98;
                                    unsafe2 = unsafe8;
                                    i31 = i18 == true ? 1 : 0;
                                    i23 = i11;
                                    zzfzVar2 = zzfzVar5;
                                    if (i16 == 0) {
                                        i95 |= i19;
                                        iZzl = zzga.zzh(bArr, iZzi, zzfzVar2);
                                        unsafe2.putInt(obj, j3, zzgn.zzb(zzfzVar2.zza));
                                        i88 = i4;
                                        zzfzVar5 = zzfzVar2;
                                        i96 = i31;
                                        i93 = i23;
                                        i92 = i22;
                                        i89 = 3;
                                        i91 = -1;
                                        unsafe8 = unsafe2;
                                        i90 = 0;
                                    } else {
                                        i18 = i31;
                                        i14 = iZzi;
                                        unsafe = unsafe2;
                                        i13 = i23;
                                        i10 = i18;
                                        i12 = i22;
                                        zzipVar = zzipVar5;
                                        i5 = i5;
                                    }
                                    break;
                                case 16:
                                    i22 = i98;
                                    unsafe3 = unsafe8;
                                    i23 = i11;
                                    if (i16 == 0) {
                                        i95 |= i19;
                                        iZzl = zzga.zzk(bArr, iZzi, zzfzVar5);
                                        unsafe2 = unsafe3;
                                        unsafe3.putLong(obj, j3, zzgn.zzc(zzfzVar5.zzb));
                                        i88 = i4;
                                        i5 = i5;
                                        i96 = i18 == true ? 1 : 0;
                                        zzfzVar5 = zzfzVar5;
                                        i93 = i23;
                                        i92 = i22;
                                        i89 = 3;
                                        i91 = -1;
                                        unsafe8 = unsafe2;
                                        i90 = 0;
                                    } else {
                                        unsafe2 = unsafe3;
                                        zzfzVar2 = zzfzVar5;
                                        i18 = i18 == true ? 1 : 0;
                                        i14 = iZzi;
                                        unsafe = unsafe2;
                                        i13 = i23;
                                        i10 = i18;
                                        i12 = i22;
                                        zzipVar = zzipVar5;
                                        i5 = i5;
                                    }
                                    break;
                                default:
                                    i89 = 3;
                                    if (i16 == 3) {
                                        i95 |= i19;
                                        Object objZzx2 = zzipVar5.zzx(obj, i11);
                                        int i108 = i11;
                                        iZzl = zzga.zzl(objZzx2, zzipVar5.zzv(i11), bArr, iZzi, i4, (i98 << 3) | 4, zzfzVar);
                                        zzipVar5.zzF(obj, i108, objZzx2);
                                        i93 = i108;
                                        unsafe8 = unsafe8;
                                        i96 = i18 == true ? 1 : 0;
                                        i92 = i98;
                                        i91 = -1;
                                        i90 = 0;
                                        i88 = i4;
                                        i5 = i5;
                                    } else {
                                        i22 = i98;
                                        Unsafe unsafe9 = unsafe8;
                                        i23 = i11;
                                        zzfzVar2 = zzfzVar5;
                                        unsafe2 = unsafe9;
                                        i14 = iZzi;
                                        unsafe = unsafe2;
                                        i13 = i23;
                                        i10 = i18;
                                        i12 = i22;
                                        zzipVar = zzipVar5;
                                        i5 = i5;
                                    }
                                    break;
                            }
                        } else {
                            i34 = iZzi;
                            i35 = i98;
                            unsafe4 = unsafe8;
                            i36 = i11;
                            zzfzVar3 = zzfzVar5;
                            i37 = i94;
                            i38 = i95;
                            if (iZzr == 27) {
                                i39 = i37;
                                i40 = i18 == true ? 1 : 0;
                                zzfzVar4 = zzfzVar3;
                                i13 = i36;
                                if (iZzr <= 49) {
                                    unsafe = unsafe4;
                                    j5 = i17;
                                    unsafe7 = zzb;
                                    zzhoVarZzd = (zzho) unsafe7.getObject(obj, j3);
                                    if (!zzhoVarZzd.zzc()) {
                                        int size3 = zzhoVarZzd.size();
                                        zzhoVarZzd = zzhoVarZzd.zzd(size3 + size3);
                                        unsafe7.putObject(obj, j3, zzhoVarZzd);
                                    }
                                    zzhoVar = zzhoVarZzd;
                                    switch (iZzr) {
                                        case 18:
                                        case C24020c9.f164483J /* 35 */:
                                            unsafe = unsafe;
                                            i51 = i4;
                                            z5 = i40 == true ? 1 : 0;
                                            i52 = i34;
                                            i13 = i13;
                                            zzipVar2 = zzipVar5;
                                            if (i16 == 2) {
                                                int i109 = zzga.zza;
                                                zzgtVar2 = (zzgt) zzhoVar;
                                                iZzh6 = zzga.zzh(bArr, i52, zzfzVar4);
                                                i55 = zzfzVar4.zza;
                                                i56 = iZzh6 + i55;
                                                if (i56 <= bArr.length) {
                                                    throw new zzhr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                zzgtVar2.zzg(zzgtVar2.size() + (i55 / 8));
                                                z6 = z5;
                                                while (iZzh6 < i56) {
                                                    zzgtVar2.zzf(Double.longBitsToDouble(zzga.zzn(bArr, iZzh6)));
                                                    iZzh6 += 8;
                                                    z6 = z6 ? 1 : 0;
                                                }
                                                z7 = z6;
                                                if (iZzh6 == i56) {
                                                    throw new zzhr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                iZzl = iZzh6;
                                                i40 = z7 ? 1 : 0;
                                            } else {
                                                i53 = z5 ? 1 : 0;
                                                if (i16 == 1) {
                                                    i54 = i52 + 8;
                                                    int i110 = zzga.zza;
                                                    zzgtVar = (zzgt) zzhoVar;
                                                    zzgtVar.zzf(Double.longBitsToDouble(zzga.zzn(bArr, i52)));
                                                    while (true) {
                                                        if (i54 < i51) {
                                                            iZzh5 = zzga.zzh(bArr, i54, zzfzVar4);
                                                            i40 = i53;
                                                            if (i40 == zzfzVar4.zza) {
                                                                zzgtVar.zzf(Double.longBitsToDouble(zzga.zzn(bArr, iZzh5)));
                                                                i54 = iZzh5 + 8;
                                                                i53 = i40 == true ? 1 : 0;
                                                            }
                                                        } else {
                                                            i40 = i53;
                                                        }
                                                    }
                                                    iZzl = i54;
                                                } else {
                                                    i40 = i53 == true ? 1 : 0;
                                                    iZzl = i52;
                                                }
                                            }
                                            if (iZzl != i52) {
                                                i96 = i40;
                                                zzipVar5 = zzipVar2;
                                                i93 = i13;
                                                i88 = i51;
                                                zzfzVar5 = zzfzVar4;
                                                i92 = i35;
                                                unsafe8 = unsafe;
                                                i89 = 3;
                                                i91 = -1;
                                                i90 = 0;
                                            } else {
                                                i10 = i40;
                                                i14 = iZzl;
                                                i12 = i35;
                                                zzfz zzfzVar6 = zzfzVar4;
                                                zzipVar = zzipVar2;
                                                zzfzVar2 = zzfzVar6;
                                                int i111 = i39;
                                                i95 = i38;
                                                i94 = i111;
                                            }
                                            break;
                                        case 19:
                                        case 36:
                                            unsafe = unsafe;
                                            i51 = i4;
                                            i57 = i40 == true ? 1 : 0;
                                            i52 = i34;
                                            i13 = i13;
                                            zzipVar2 = zzipVar5;
                                            if (i16 == 2) {
                                                if (i16 == 5) {
                                                    iZzk2 = i52 + 4;
                                                    int i112 = zzga.zza;
                                                    zzhdVar = (zzhd) zzhoVar;
                                                    zzhdVar.zzf(Float.intBitsToFloat(zzga.zzb(bArr, i52)));
                                                    while (iZzk2 < i51) {
                                                        iZzh7 = zzga.zzh(bArr, iZzk2, zzfzVar4);
                                                        if (i57 == zzfzVar4.zza) {
                                                            zzhdVar.zzf(Float.intBitsToFloat(zzga.zzb(bArr, iZzh7)));
                                                            iZzk2 = iZzh7 + 4;
                                                        } else {
                                                            iZzl = iZzk2;
                                                        }
                                                    }
                                                    iZzl = iZzk2;
                                                }
                                                i40 = i57;
                                                iZzl = i52;
                                                if (iZzl != i52) {
                                                    i96 = i40;
                                                    zzipVar5 = zzipVar2;
                                                    i93 = i13;
                                                    i88 = i51;
                                                    zzfzVar5 = zzfzVar4;
                                                    i92 = i35;
                                                    unsafe8 = unsafe;
                                                    i89 = 3;
                                                    i91 = -1;
                                                    i90 = 0;
                                                } else {
                                                    i10 = i40;
                                                    i14 = iZzl;
                                                    i12 = i35;
                                                    zzfz zzfzVar7 = zzfzVar4;
                                                    zzipVar = zzipVar2;
                                                    zzfzVar2 = zzfzVar7;
                                                    int i113 = i39;
                                                    i95 = i38;
                                                    i94 = i113;
                                                }
                                            } else {
                                                int i114 = zzga.zza;
                                                zzhdVar2 = (zzhd) zzhoVar;
                                                iZzh8 = zzga.zzh(bArr, i52, zzfzVar4);
                                                i58 = zzfzVar4.zza;
                                                i59 = iZzh8 + i58;
                                                if (i59 <= bArr.length) {
                                                    throw new zzhr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                zzhdVar2.zzg(zzhdVar2.size() + (i58 / 4));
                                                while (iZzh8 < i59) {
                                                    zzhdVar2.zzf(Float.intBitsToFloat(zzga.zzb(bArr, iZzh8)));
                                                    iZzh8 += 4;
                                                }
                                                if (iZzh8 == i59) {
                                                    throw new zzhr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                iZzl = iZzh8;
                                            }
                                            i40 = i57;
                                            if (iZzl != i52) {
                                                i96 = i40;
                                                zzipVar5 = zzipVar2;
                                                i93 = i13;
                                                i88 = i51;
                                                zzfzVar5 = zzfzVar4;
                                                i92 = i35;
                                                unsafe8 = unsafe;
                                                i89 = 3;
                                                i91 = -1;
                                                i90 = 0;
                                            } else {
                                                i10 = i40;
                                                i14 = iZzl;
                                                i12 = i35;
                                                zzfz zzfzVar8 = zzfzVar4;
                                                zzipVar = zzipVar2;
                                                zzfzVar2 = zzfzVar8;
                                                int i115 = i39;
                                                i95 = i38;
                                                i94 = i115;
                                            }
                                            break;
                                        case 20:
                                        case 21:
                                        case 37:
                                        case C24020c9.f164484K /* 38 */:
                                            unsafe = unsafe;
                                            i51 = i4;
                                            i57 = i40 == true ? 1 : 0;
                                            i52 = i34;
                                            i13 = i13;
                                            zzipVar2 = zzipVar5;
                                            if (i16 == 2) {
                                                int i116 = zzga.zza;
                                                zzibVar2 = (zzib) zzhoVar;
                                                iZzh10 = zzga.zzh(bArr, i52, zzfzVar4);
                                                i60 = zzfzVar4.zza + iZzh10;
                                                while (iZzh10 < i60) {
                                                    iZzh10 = zzga.zzk(bArr, iZzh10, zzfzVar4);
                                                    zzibVar2.zzf(zzfzVar4.zzb);
                                                }
                                                if (iZzh10 == i60) {
                                                    throw new zzhr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                iZzl = iZzh10;
                                                i40 = i57 == true ? 1 : 0;
                                            } else {
                                                if (i16 == 0) {
                                                    int i117 = zzga.zza;
                                                    zzibVar = (zzib) zzhoVar;
                                                    iZzk2 = zzga.zzk(bArr, i52, zzfzVar4);
                                                    zzibVar.zzf(zzfzVar4.zzb);
                                                    while (iZzk2 < i51) {
                                                        iZzh9 = zzga.zzh(bArr, iZzk2, zzfzVar4);
                                                        if (i57 == zzfzVar4.zza) {
                                                            iZzk2 = zzga.zzk(bArr, iZzh9, zzfzVar4);
                                                            zzibVar.zzf(zzfzVar4.zzb);
                                                        } else {
                                                            iZzl = iZzk2;
                                                            i40 = i57;
                                                        }
                                                    }
                                                    iZzl = iZzk2;
                                                    i40 = i57;
                                                }
                                                i40 = i57;
                                                iZzl = i52;
                                            }
                                            if (iZzl != i52) {
                                                i96 = i40;
                                                zzipVar5 = zzipVar2;
                                                i93 = i13;
                                                i88 = i51;
                                                zzfzVar5 = zzfzVar4;
                                                i92 = i35;
                                                unsafe8 = unsafe;
                                                i89 = 3;
                                                i91 = -1;
                                                i90 = 0;
                                            } else {
                                                i10 = i40;
                                                i14 = iZzl;
                                                i12 = i35;
                                                zzfz zzfzVar9 = zzfzVar4;
                                                zzipVar = zzipVar2;
                                                zzfzVar2 = zzfzVar9;
                                                int i118 = i39;
                                                i95 = i38;
                                                i94 = i118;
                                            }
                                            break;
                                        case 22:
                                        case 29:
                                        case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                                        case 43:
                                            unsafe = unsafe;
                                            i51 = i4;
                                            zzipVar4 = zzipVar5;
                                            i61 = i40 == true ? 1 : 0;
                                            i52 = i34;
                                            i13 = i13;
                                            if (i16 == 2) {
                                                if (i16 == 0) {
                                                    zzipVar2 = zzipVar4;
                                                    int iZzj2 = zzga.zzj(i61 == true ? 1 : 0, bArr, i52, i4, zzhoVar, zzfzVar);
                                                    i40 = i61 == true ? 1 : 0;
                                                    iZzl = iZzj2;
                                                    if (iZzl != i52) {
                                                        i96 = i40;
                                                        zzipVar5 = zzipVar2;
                                                        i93 = i13;
                                                        i88 = i51;
                                                        zzfzVar5 = zzfzVar4;
                                                        i92 = i35;
                                                        unsafe8 = unsafe;
                                                        i89 = 3;
                                                        i91 = -1;
                                                        i90 = 0;
                                                    } else {
                                                        i10 = i40;
                                                        i14 = iZzl;
                                                        i12 = i35;
                                                        zzfz zzfzVar10 = zzfzVar4;
                                                        zzipVar = zzipVar2;
                                                        zzfzVar2 = zzfzVar10;
                                                        int i119 = i39;
                                                        i95 = i38;
                                                        i94 = i119;
                                                    }
                                                }
                                                zzipVar2 = zzipVar4;
                                                i40 = i61;
                                                iZzl = i52;
                                                if (iZzl != i52) {
                                                    i96 = i40;
                                                    zzipVar5 = zzipVar2;
                                                    i93 = i13;
                                                    i88 = i51;
                                                    zzfzVar5 = zzfzVar4;
                                                    i92 = i35;
                                                    unsafe8 = unsafe;
                                                    i89 = 3;
                                                    i91 = -1;
                                                    i90 = 0;
                                                } else {
                                                    i10 = i40;
                                                    i14 = iZzl;
                                                    i12 = i35;
                                                    zzfz zzfzVar11 = zzfzVar4;
                                                    zzipVar = zzipVar2;
                                                    zzfzVar2 = zzfzVar11;
                                                    int i1110 = i39;
                                                    i95 = i38;
                                                    i94 = i1110;
                                                }
                                                break;
                                            } else {
                                                iZzl = zzga.zzf(bArr, i52, zzhoVar, zzfzVar4);
                                                zzipVar2 = zzipVar4;
                                                i40 = i61;
                                                if (iZzl != i52) {
                                                    i96 = i40;
                                                    zzipVar5 = zzipVar2;
                                                    i93 = i13;
                                                    i88 = i51;
                                                    zzfzVar5 = zzfzVar4;
                                                    i92 = i35;
                                                    unsafe8 = unsafe;
                                                    i89 = 3;
                                                    i91 = -1;
                                                    i90 = 0;
                                                } else {
                                                    i10 = i40;
                                                    i14 = iZzl;
                                                    i12 = i35;
                                                    zzfz zzfzVar12 = zzfzVar4;
                                                    zzipVar = zzipVar2;
                                                    zzfzVar2 = zzfzVar12;
                                                    int i1111 = i39;
                                                    i95 = i38;
                                                    i94 = i1111;
                                                }
                                            }
                                            break;
                                        case 23:
                                        case 32:
                                        case 40:
                                        case 46:
                                            unsafe = unsafe;
                                            i51 = i4;
                                            zzipVar4 = zzipVar5;
                                            i61 = i40 == true ? 1 : 0;
                                            i52 = i34;
                                            i13 = i13;
                                            if (i16 == 2) {
                                                if (i16 == 1) {
                                                    i62 = i52 + 8;
                                                    int i120 = zzga.zza;
                                                    zzibVar3 = (zzib) zzhoVar;
                                                    zzibVar3.zzf(zzga.zzn(bArr, i52));
                                                    while (i62 < i51) {
                                                        iZzh11 = zzga.zzh(bArr, i62, zzfzVar4);
                                                        if (i61 == zzfzVar4.zza) {
                                                            iZzl = i62;
                                                            zzipVar2 = zzipVar4;
                                                            i40 = i61;
                                                            if (iZzl != i52) {
                                                                i96 = i40;
                                                                zzipVar5 = zzipVar2;
                                                                i93 = i13;
                                                                i88 = i51;
                                                                zzfzVar5 = zzfzVar4;
                                                                i92 = i35;
                                                                unsafe8 = unsafe;
                                                                i89 = 3;
                                                                i91 = -1;
                                                                i90 = 0;
                                                            } else {
                                                                i10 = i40;
                                                                i14 = iZzl;
                                                                i12 = i35;
                                                                zzfz zzfzVar13 = zzfzVar4;
                                                                zzipVar = zzipVar2;
                                                                zzfzVar2 = zzfzVar13;
                                                                int i1112 = i39;
                                                                i95 = i38;
                                                                i94 = i1112;
                                                            }
                                                        } else {
                                                            zzibVar3.zzf(zzga.zzn(bArr, iZzh11));
                                                            i62 = iZzh11 + 8;
                                                        }
                                                        break;
                                                    }
                                                    iZzl = i62;
                                                    zzipVar2 = zzipVar4;
                                                    i40 = i61;
                                                    if (iZzl != i52) {
                                                        i96 = i40;
                                                        zzipVar5 = zzipVar2;
                                                        i93 = i13;
                                                        i88 = i51;
                                                        zzfzVar5 = zzfzVar4;
                                                        i92 = i35;
                                                        unsafe8 = unsafe;
                                                        i89 = 3;
                                                        i91 = -1;
                                                        i90 = 0;
                                                    } else {
                                                        i10 = i40;
                                                        i14 = iZzl;
                                                        i12 = i35;
                                                        zzfz zzfzVar14 = zzfzVar4;
                                                        zzipVar = zzipVar2;
                                                        zzfzVar2 = zzfzVar14;
                                                        int i1113 = i39;
                                                        i95 = i38;
                                                        i94 = i1113;
                                                    }
                                                }
                                                zzipVar2 = zzipVar4;
                                                i40 = i61;
                                                iZzl = i52;
                                                if (iZzl != i52) {
                                                    i96 = i40;
                                                    zzipVar5 = zzipVar2;
                                                    i93 = i13;
                                                    i88 = i51;
                                                    zzfzVar5 = zzfzVar4;
                                                    i92 = i35;
                                                    unsafe8 = unsafe;
                                                    i89 = 3;
                                                    i91 = -1;
                                                    i90 = 0;
                                                } else {
                                                    i10 = i40;
                                                    i14 = iZzl;
                                                    i12 = i35;
                                                    zzfz zzfzVar15 = zzfzVar4;
                                                    zzipVar = zzipVar2;
                                                    zzfzVar2 = zzfzVar15;
                                                    int i1114 = i39;
                                                    i95 = i38;
                                                    i94 = i1114;
                                                }
                                                break;
                                            } else {
                                                int i121 = zzga.zza;
                                                zzibVar4 = (zzib) zzhoVar;
                                                iZzh12 = zzga.zzh(bArr, i52, zzfzVar4);
                                                i63 = zzfzVar4.zza;
                                                i64 = iZzh12 + i63;
                                                if (i64 <= bArr.length) {
                                                    throw new zzhr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                zzibVar4.zzg(zzibVar4.size() + (i63 / 8));
                                                while (iZzh12 < i64) {
                                                    zzibVar4.zzf(zzga.zzn(bArr, iZzh12));
                                                    iZzh12 += 8;
                                                }
                                                if (iZzh12 != i64) {
                                                    throw new zzhr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                iZzl = iZzh12;
                                                zzipVar2 = zzipVar4;
                                                i40 = i61;
                                                if (iZzl != i52) {
                                                    i96 = i40;
                                                    zzipVar5 = zzipVar2;
                                                    i93 = i13;
                                                    i88 = i51;
                                                    zzfzVar5 = zzfzVar4;
                                                    i92 = i35;
                                                    unsafe8 = unsafe;
                                                    i89 = 3;
                                                    i91 = -1;
                                                    i90 = 0;
                                                } else {
                                                    i10 = i40;
                                                    i14 = iZzl;
                                                    i12 = i35;
                                                    zzfz zzfzVar16 = zzfzVar4;
                                                    zzipVar = zzipVar2;
                                                    zzfzVar2 = zzfzVar16;
                                                    int i1115 = i39;
                                                    i95 = i38;
                                                    i94 = i1115;
                                                }
                                            }
                                            break;
                                        case 24:
                                        case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                                        case 41:
                                        case 45:
                                            unsafe = unsafe;
                                            i51 = i4;
                                            zzipVar4 = zzipVar5;
                                            i61 = i40 == true ? 1 : 0;
                                            i52 = i34;
                                            i13 = i13;
                                            if (i16 == 2) {
                                                if (i16 == 5) {
                                                    iZzh12 = i52 + 4;
                                                    int i122 = zzga.zza;
                                                    zzhlVar = (zzhl) zzhoVar;
                                                    zzhlVar.zzg(zzga.zzb(bArr, i52));
                                                    while (iZzh12 < i51) {
                                                        iZzh13 = zzga.zzh(bArr, iZzh12, zzfzVar4);
                                                        if (i61 == zzfzVar4.zza) {
                                                            zzhlVar.zzg(zzga.zzb(bArr, iZzh13));
                                                            iZzh12 = iZzh13 + 4;
                                                        }
                                                    }
                                                }
                                                zzipVar2 = zzipVar4;
                                                i40 = i61;
                                                iZzl = i52;
                                                if (iZzl != i52) {
                                                    i96 = i40;
                                                    zzipVar5 = zzipVar2;
                                                    i93 = i13;
                                                    i88 = i51;
                                                    zzfzVar5 = zzfzVar4;
                                                    i92 = i35;
                                                    unsafe8 = unsafe;
                                                    i89 = 3;
                                                    i91 = -1;
                                                    i90 = 0;
                                                } else {
                                                    i10 = i40;
                                                    i14 = iZzl;
                                                    i12 = i35;
                                                    zzfz zzfzVar17 = zzfzVar4;
                                                    zzipVar = zzipVar2;
                                                    zzfzVar2 = zzfzVar17;
                                                    int i1116 = i39;
                                                    i95 = i38;
                                                    i94 = i1116;
                                                }
                                            } else {
                                                int i123 = zzga.zza;
                                                zzhlVar2 = (zzhl) zzhoVar;
                                                iZzh12 = zzga.zzh(bArr, i52, zzfzVar4);
                                                i65 = zzfzVar4.zza;
                                                i66 = iZzh12 + i65;
                                                if (i66 <= bArr.length) {
                                                    throw new zzhr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                zzhlVar2.zzh(zzhlVar2.size() + (i65 / 4));
                                                while (iZzh12 < i66) {
                                                    zzhlVar2.zzg(zzga.zzb(bArr, iZzh12));
                                                    iZzh12 += 4;
                                                }
                                                if (iZzh12 != i66) {
                                                    throw new zzhr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            }
                                            iZzl = iZzh12;
                                            zzipVar2 = zzipVar4;
                                            i40 = i61;
                                            if (iZzl != i52) {
                                                i96 = i40;
                                                zzipVar5 = zzipVar2;
                                                i93 = i13;
                                                i88 = i51;
                                                zzfzVar5 = zzfzVar4;
                                                i92 = i35;
                                                unsafe8 = unsafe;
                                                i89 = 3;
                                                i91 = -1;
                                                i90 = 0;
                                            } else {
                                                i10 = i40;
                                                i14 = iZzl;
                                                i12 = i35;
                                                zzfz zzfzVar18 = zzfzVar4;
                                                zzipVar = zzipVar2;
                                                zzfzVar2 = zzfzVar18;
                                                int i1117 = i39;
                                                i95 = i38;
                                                i94 = i1117;
                                            }
                                            break;
                                        case 25:
                                        case 42:
                                            unsafe = unsafe;
                                            i51 = i4;
                                            zzipVar4 = zzipVar5;
                                            i61 = i40 == true ? 1 : 0;
                                            i52 = i34;
                                            i13 = i13;
                                            if (i16 == 2) {
                                                if (i16 == 0) {
                                                    int i124 = zzga.zza;
                                                    zzgbVar = (zzgb) zzhoVar;
                                                    iZzk3 = zzga.zzk(bArr, i52, zzfzVar4);
                                                    if (zzfzVar4.zzb != 0) {
                                                        z8 = true;
                                                    } else {
                                                        z8 = false;
                                                    }
                                                    zzgbVar.zze(z8);
                                                    while (iZzk3 < i51) {
                                                        iZzh14 = zzga.zzh(bArr, iZzk3, zzfzVar4);
                                                        if (i61 == zzfzVar4.zza) {
                                                            iZzk3 = zzga.zzk(bArr, iZzh14, zzfzVar4);
                                                            if (zzfzVar4.zzb != 0) {
                                                                z9 = true;
                                                            } else {
                                                                z9 = false;
                                                            }
                                                            zzgbVar.zze(z9);
                                                        } else {
                                                            iZzl = iZzk3;
                                                        }
                                                    }
                                                    iZzl = iZzk3;
                                                }
                                                zzipVar2 = zzipVar4;
                                                i40 = i61;
                                                iZzl = i52;
                                                if (iZzl != i52) {
                                                    i96 = i40;
                                                    zzipVar5 = zzipVar2;
                                                    i93 = i13;
                                                    i88 = i51;
                                                    zzfzVar5 = zzfzVar4;
                                                    i92 = i35;
                                                    unsafe8 = unsafe;
                                                    i89 = 3;
                                                    i91 = -1;
                                                    i90 = 0;
                                                } else {
                                                    i10 = i40;
                                                    i14 = iZzl;
                                                    i12 = i35;
                                                    zzfz zzfzVar19 = zzfzVar4;
                                                    zzipVar = zzipVar2;
                                                    zzfzVar2 = zzfzVar19;
                                                    int i1118 = i39;
                                                    i95 = i38;
                                                    i94 = i1118;
                                                }
                                            } else {
                                                int i125 = zzga.zza;
                                                zzgbVar2 = (zzgb) zzhoVar;
                                                iZzh12 = zzga.zzh(bArr, i52, zzfzVar4);
                                                i67 = zzfzVar4.zza + iZzh12;
                                                while (iZzh12 < i67) {
                                                    iZzh12 = zzga.zzk(bArr, iZzh12, zzfzVar4);
                                                    if (zzfzVar4.zzb != 0) {
                                                        z10 = true;
                                                    } else {
                                                        z10 = false;
                                                    }
                                                    zzgbVar2.zze(z10);
                                                }
                                                if (iZzh12 != i67) {
                                                    throw new zzhr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                iZzl = iZzh12;
                                            }
                                            zzipVar2 = zzipVar4;
                                            i40 = i61;
                                            if (iZzl != i52) {
                                                i96 = i40;
                                                zzipVar5 = zzipVar2;
                                                i93 = i13;
                                                i88 = i51;
                                                zzfzVar5 = zzfzVar4;
                                                i92 = i35;
                                                unsafe8 = unsafe;
                                                i89 = 3;
                                                i91 = -1;
                                                i90 = 0;
                                            } else {
                                                i10 = i40;
                                                i14 = iZzl;
                                                i12 = i35;
                                                zzfz zzfzVar110 = zzfzVar4;
                                                zzipVar = zzipVar2;
                                                zzfzVar2 = zzfzVar110;
                                                int i1119 = i39;
                                                i95 = i38;
                                                i94 = i1119;
                                            }
                                            break;
                                        case 26:
                                            unsafe = unsafe;
                                            zzipVar4 = zzipVar5;
                                            i61 = i40 == true ? 1 : 0;
                                            i35 = i35;
                                            i13 = i13;
                                            if (i16 == 2) {
                                                if ((536870912 & j5) == 0) {
                                                    i52 = i34;
                                                    iZzl = zzga.zzh(bArr, i52, zzfzVar4);
                                                    i72 = zzfzVar4.zza;
                                                    if (i72 >= 0) {
                                                        throw new zzhr("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    }
                                                    if (i72 == 0) {
                                                        Object obj3 = "";
                                                        zzhoVar.add(obj3);
                                                        obj2 = obj3;
                                                    } else {
                                                        obj2 = r3;
                                                        zzhoVar.add(new String(bArr, iZzl, i72, zzhp.zza));
                                                        iZzl += i72;
                                                    }
                                                    i51 = i4;
                                                    while (iZzl < i51) {
                                                        iZzh17 = zzga.zzh(bArr, iZzl, zzfzVar4);
                                                        if (i61 == zzfzVar4.zza) {
                                                            iZzl = zzga.zzh(bArr, iZzh17, zzfzVar4);
                                                            i73 = zzfzVar4.zza;
                                                            if (i73 >= 0) {
                                                                throw new zzhr("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                            }
                                                            if (i73 == 0) {
                                                                zzhoVar.add(obj2);
                                                            } else {
                                                                zzhoVar.add(new String(bArr, iZzl, i73, zzhp.zza));
                                                                iZzl += i73;
                                                            }
                                                        } else {
                                                            i35 = i35;
                                                        }
                                                    }
                                                    i35 = i35;
                                                } else {
                                                    i51 = i4;
                                                    i52 = i34;
                                                    iZzh15 = zzga.zzh(bArr, i52, zzfzVar4);
                                                    i68 = zzfzVar4.zza;
                                                    if (i68 >= 0) {
                                                        throw new zzhr("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    }
                                                    if (i68 == 0) {
                                                        zzhoVar.add(r3);
                                                    } else {
                                                        i69 = iZzh15 + i68;
                                                        if (zzjt.zzd(bArr, iZzh15, i69)) {
                                                            throw new zzhr(str);
                                                        }
                                                        zzhoVar.add(new String(bArr, iZzh15, i68, zzhp.zza));
                                                        iZzh15 = i69;
                                                    }
                                                    while (iZzh15 < i51) {
                                                        iZzh16 = zzga.zzh(bArr, iZzh15, zzfzVar4);
                                                        if (i61 == zzfzVar4.zza) {
                                                            iZzh15 = zzga.zzh(bArr, iZzh16, zzfzVar4);
                                                            i70 = zzfzVar4.zza;
                                                            if (i70 >= 0) {
                                                                throw new zzhr("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                            }
                                                            if (i70 == 0) {
                                                                zzhoVar.add(r3);
                                                            } else {
                                                                i71 = iZzh15 + i70;
                                                                if (zzjt.zzd(bArr, iZzh15, i71)) {
                                                                    throw new zzhr(str);
                                                                }
                                                                zzhoVar.add(new String(bArr, iZzh15, i70, zzhp.zza));
                                                                iZzh15 = i71;
                                                            }
                                                        } else {
                                                            iZzl = iZzh15;
                                                        }
                                                    }
                                                    iZzl = iZzh15;
                                                }
                                                zzipVar2 = zzipVar4;
                                                i40 = i61;
                                                if (iZzl != i52) {
                                                    i96 = i40;
                                                    zzipVar5 = zzipVar2;
                                                    i93 = i13;
                                                    i88 = i51;
                                                    zzfzVar5 = zzfzVar4;
                                                    i92 = i35;
                                                    unsafe8 = unsafe;
                                                    i89 = 3;
                                                    i91 = -1;
                                                    i90 = 0;
                                                } else {
                                                    i10 = i40;
                                                    i14 = iZzl;
                                                    i12 = i35;
                                                    zzfz zzfzVar111 = zzfzVar4;
                                                    zzipVar = zzipVar2;
                                                    zzfzVar2 = zzfzVar111;
                                                    int i11110 = i39;
                                                    i95 = i38;
                                                    i94 = i11110;
                                                }
                                            } else {
                                                i51 = i4;
                                                i52 = i34;
                                                i35 = i35;
                                                zzipVar2 = zzipVar4;
                                                i40 = i61;
                                                iZzl = i52;
                                                if (iZzl != i52) {
                                                    i96 = i40;
                                                    zzipVar5 = zzipVar2;
                                                    i93 = i13;
                                                    i88 = i51;
                                                    zzfzVar5 = zzfzVar4;
                                                    i92 = i35;
                                                    unsafe8 = unsafe;
                                                    i89 = 3;
                                                    i91 = -1;
                                                    i90 = 0;
                                                } else {
                                                    i10 = i40;
                                                    i14 = iZzl;
                                                    i12 = i35;
                                                    zzfz zzfzVar112 = zzfzVar4;
                                                    zzipVar = zzipVar2;
                                                    zzfzVar2 = zzfzVar112;
                                                    int i11111 = i39;
                                                    i95 = i38;
                                                    i94 = i11111;
                                                }
                                            }
                                            break;
                                        case 27:
                                            if (i16 == 2) {
                                                i51 = i4;
                                                unsafe = unsafe;
                                                iZzl = zzga.zze(zzv(i13), i40 == true ? 1 : 0, bArr, i34, i51, zzhoVar, zzfzVar);
                                                i35 = i35;
                                                i13 = i13;
                                                zzfzVar4 = zzfzVar4;
                                                zzipVar2 = this;
                                                i40 = i40 == true ? 1 : 0;
                                                i52 = i34;
                                                if (iZzl != i52) {
                                                    i96 = i40;
                                                    zzipVar5 = zzipVar2;
                                                    i93 = i13;
                                                    i88 = i51;
                                                    zzfzVar5 = zzfzVar4;
                                                    i92 = i35;
                                                    unsafe8 = unsafe;
                                                    i89 = 3;
                                                    i91 = -1;
                                                    i90 = 0;
                                                } else {
                                                    i10 = i40;
                                                    i14 = iZzl;
                                                    i12 = i35;
                                                    zzfz zzfzVar113 = zzfzVar4;
                                                    zzipVar = zzipVar2;
                                                    zzfzVar2 = zzfzVar113;
                                                    int i11112 = i39;
                                                    i95 = i38;
                                                    i94 = i11112;
                                                }
                                            } else {
                                                unsafe = unsafe;
                                                i35 = i35;
                                                i40 = i40 == true ? 1 : 0;
                                                i52 = i34;
                                                i51 = i4;
                                                i13 = i13;
                                                zzipVar2 = this;
                                                iZzl = i52;
                                                if (iZzl != i52) {
                                                    i96 = i40;
                                                    zzipVar5 = zzipVar2;
                                                    i93 = i13;
                                                    i88 = i51;
                                                    zzfzVar5 = zzfzVar4;
                                                    i92 = i35;
                                                    unsafe8 = unsafe;
                                                    i89 = 3;
                                                    i91 = -1;
                                                    i90 = 0;
                                                } else {
                                                    i10 = i40;
                                                    i14 = iZzl;
                                                    i12 = i35;
                                                    zzfz zzfzVar114 = zzfzVar4;
                                                    zzipVar = zzipVar2;
                                                    zzfzVar2 = zzfzVar114;
                                                    int i11113 = i39;
                                                    i95 = i38;
                                                    i94 = i11113;
                                                }
                                            }
                                            break;
                                        case Service.MONITORING_FIELD_NUMBER /* 28 */:
                                            i74 = i4;
                                            i75 = i34;
                                            if (i16 == 2) {
                                                iZzh18 = zzga.zzh(bArr, i75, zzfzVar4);
                                                i76 = zzfzVar4.zza;
                                                if (i76 >= 0) {
                                                    throw new zzhr("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                }
                                                if (i76 <= bArr.length - iZzh18) {
                                                    throw new zzhr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                if (i76 == 0) {
                                                    zzhoVar.add(zzgk.zzb);
                                                } else {
                                                    zzhoVar.add(zzgk.zzj(bArr, iZzh18, i76));
                                                    iZzh18 += i76;
                                                }
                                                while (iZzh18 < i74) {
                                                    iZzh19 = zzga.zzh(bArr, iZzh18, zzfzVar4);
                                                    if (i40 == zzfzVar4.zza) {
                                                        i35 = i35;
                                                        iZzl = iZzh18;
                                                        zzipVar2 = this;
                                                        int i126 = i74;
                                                        i52 = i75;
                                                        i51 = i126;
                                                        if (iZzl != i52) {
                                                            i96 = i40;
                                                            zzipVar5 = zzipVar2;
                                                            i93 = i13;
                                                            i88 = i51;
                                                            zzfzVar5 = zzfzVar4;
                                                            i92 = i35;
                                                            unsafe8 = unsafe;
                                                            i89 = 3;
                                                            i91 = -1;
                                                            i90 = 0;
                                                        } else {
                                                            i10 = i40;
                                                            i14 = iZzl;
                                                            i12 = i35;
                                                            zzfz zzfzVar115 = zzfzVar4;
                                                            zzipVar = zzipVar2;
                                                            zzfzVar2 = zzfzVar115;
                                                            int i11114 = i39;
                                                            i95 = i38;
                                                            i94 = i11114;
                                                        }
                                                        break;
                                                    } else {
                                                        iZzh18 = zzga.zzh(bArr, iZzh19, zzfzVar4);
                                                        i77 = zzfzVar4.zza;
                                                        if (i77 >= 0) {
                                                            throw new zzhr("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        }
                                                        if (i77 <= bArr.length - iZzh18) {
                                                            throw new zzhr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                        }
                                                        if (i77 == 0) {
                                                            zzhoVar.add(zzgk.zzb);
                                                        } else {
                                                            zzhoVar.add(zzgk.zzj(bArr, iZzh18, i77));
                                                            iZzh18 += i77;
                                                        }
                                                    }
                                                }
                                                i35 = i35;
                                                iZzl = iZzh18;
                                                zzipVar2 = this;
                                                int i127 = i74;
                                                i52 = i75;
                                                i51 = i127;
                                                if (iZzl != i52) {
                                                    i96 = i40;
                                                    zzipVar5 = zzipVar2;
                                                    i93 = i13;
                                                    i88 = i51;
                                                    zzfzVar5 = zzfzVar4;
                                                    i92 = i35;
                                                    unsafe8 = unsafe;
                                                    i89 = 3;
                                                    i91 = -1;
                                                    i90 = 0;
                                                } else {
                                                    i10 = i40;
                                                    i14 = iZzl;
                                                    i12 = i35;
                                                    zzfz zzfzVar116 = zzfzVar4;
                                                    zzipVar = zzipVar2;
                                                    zzfzVar2 = zzfzVar116;
                                                    int i11115 = i39;
                                                    i95 = i38;
                                                    i94 = i11115;
                                                }
                                            } else {
                                                i35 = i35;
                                                zzipVar2 = this;
                                                int i128 = i74;
                                                i52 = i75;
                                                i51 = i128;
                                                iZzl = i52;
                                                if (iZzl != i52) {
                                                    i96 = i40;
                                                    zzipVar5 = zzipVar2;
                                                    i93 = i13;
                                                    i88 = i51;
                                                    zzfzVar5 = zzfzVar4;
                                                    i92 = i35;
                                                    unsafe8 = unsafe;
                                                    i89 = 3;
                                                    i91 = -1;
                                                    i90 = 0;
                                                } else {
                                                    i10 = i40;
                                                    i14 = iZzl;
                                                    i12 = i35;
                                                    zzfz zzfzVar117 = zzfzVar4;
                                                    zzipVar = zzipVar2;
                                                    zzfzVar2 = zzfzVar117;
                                                    int i11116 = i39;
                                                    i95 = i38;
                                                    i94 = i11116;
                                                }
                                            }
                                            break;
                                        case 30:
                                        case 44:
                                            i74 = i4;
                                            i75 = i34;
                                            if (i16 == 2) {
                                                iZzj = zzga.zzf(bArr, i75, zzhoVar, zzfzVar4);
                                            } else if (i16 == 0) {
                                                zzipVar2 = this;
                                                int i129 = i74;
                                                i52 = i75;
                                                i51 = i129;
                                                iZzl = i52;
                                                if (iZzl != i52) {
                                                    i96 = i40;
                                                    zzipVar5 = zzipVar2;
                                                    i93 = i13;
                                                    i88 = i51;
                                                    zzfzVar5 = zzfzVar4;
                                                    i92 = i35;
                                                    unsafe8 = unsafe;
                                                    i89 = 3;
                                                    i91 = -1;
                                                    i90 = 0;
                                                } else {
                                                    i10 = i40;
                                                    i14 = iZzl;
                                                    i12 = i35;
                                                    zzfz zzfzVar118 = zzfzVar4;
                                                    zzipVar = zzipVar2;
                                                    zzfzVar2 = zzfzVar118;
                                                    int i11117 = i39;
                                                    i95 = i38;
                                                    i94 = i11117;
                                                }
                                            } else {
                                                iZzj = zzga.zzj(i40 == true ? 1 : 0, bArr, i75, i4, zzhoVar, zzfzVar);
                                            }
                                            zzhmVarZzu2 = zzipVar5.zzu(i13);
                                            zzjjVar = zzipVar5.zzl;
                                            int i130 = zziz.zza;
                                            if (zzhmVarZzu2 != null) {
                                                i78 = iZzj;
                                                i79 = i35;
                                            } else if (zzhoVar instanceof RandomAccess) {
                                                size = zzhoVar.size();
                                                objZzn2 = null;
                                                i80 = 0;
                                                i81 = 0;
                                                while (i80 < size) {
                                                    int i131 = iZzj;
                                                    num = (Integer) zzhoVar.get(i80);
                                                    iIntValue2 = num.intValue();
                                                    if (zzhmVarZzu2.zza(iIntValue2)) {
                                                        if (i80 != i81) {
                                                            zzhoVar.set(i81, num);
                                                        }
                                                        i81++;
                                                        i82 = i35;
                                                    } else {
                                                        i82 = i35;
                                                        objZzn2 = zziz.zzn(obj, i82, iIntValue2, objZzn2, zzjjVar);
                                                    }
                                                    i80++;
                                                    i35 = i82;
                                                    iZzj = i131;
                                                }
                                                i78 = iZzj;
                                                i79 = i35;
                                                if (i81 != size) {
                                                    zzhoVar.subList(i81, size).clear();
                                                }
                                            } else {
                                                i78 = iZzj;
                                                i79 = i35;
                                                it = zzhoVar.iterator();
                                                objZzn = null;
                                                while (it.hasNext()) {
                                                    iIntValue = ((Integer) it.next()).intValue();
                                                    if (!zzhmVarZzu2.zza(iIntValue)) {
                                                        objZzn = zziz.zzn(obj, i79, iIntValue, objZzn, zzjjVar);
                                                        it.remove();
                                                    }
                                                }
                                            }
                                            i35 = i79;
                                            iZzl = i78;
                                            zzipVar2 = this;
                                            int i1210 = i74;
                                            i52 = i75;
                                            i51 = i1210;
                                            if (iZzl != i52) {
                                                i96 = i40;
                                                zzipVar5 = zzipVar2;
                                                i93 = i13;
                                                i88 = i51;
                                                zzfzVar5 = zzfzVar4;
                                                i92 = i35;
                                                unsafe8 = unsafe;
                                                i89 = 3;
                                                i91 = -1;
                                                i90 = 0;
                                            } else {
                                                i10 = i40;
                                                i14 = iZzl;
                                                i12 = i35;
                                                zzfz zzfzVar119 = zzfzVar4;
                                                zzipVar = zzipVar2;
                                                zzfzVar2 = zzfzVar119;
                                                int i11118 = i39;
                                                i95 = i38;
                                                i94 = i11118;
                                            }
                                            break;
                                        case 33:
                                        case 47:
                                            i74 = i4;
                                            i75 = i34;
                                            if (i16 == 2) {
                                                if (i16 == 0) {
                                                    int i132 = zzga.zza;
                                                    zzhlVar3 = (zzhl) zzhoVar;
                                                    iZzh20 = zzga.zzh(bArr, i75, zzfzVar4);
                                                    zzhlVar3.zzg(zzgn.zzb(zzfzVar4.zza));
                                                    while (iZzh20 < i74) {
                                                        iZzh21 = zzga.zzh(bArr, iZzh20, zzfzVar4);
                                                        if (i40 == zzfzVar4.zza) {
                                                            iZzl = iZzh20;
                                                            i40 = i40 == true ? 1 : 0;
                                                            zzipVar2 = zzipVar5;
                                                            int i1211 = i74;
                                                            i52 = i75;
                                                            i51 = i1211;
                                                            if (iZzl != i52) {
                                                                i96 = i40;
                                                                zzipVar5 = zzipVar2;
                                                                i93 = i13;
                                                                i88 = i51;
                                                                zzfzVar5 = zzfzVar4;
                                                                i92 = i35;
                                                                unsafe8 = unsafe;
                                                                i89 = 3;
                                                                i91 = -1;
                                                                i90 = 0;
                                                            } else {
                                                                i10 = i40;
                                                                i14 = iZzl;
                                                                i12 = i35;
                                                                zzfz zzfzVar1110 = zzfzVar4;
                                                                zzipVar = zzipVar2;
                                                                zzfzVar2 = zzfzVar1110;
                                                                int i11119 = i39;
                                                                i95 = i38;
                                                                i94 = i11119;
                                                            }
                                                        } else {
                                                            iZzh20 = zzga.zzh(bArr, iZzh21, zzfzVar4);
                                                            zzhlVar3.zzg(zzgn.zzb(zzfzVar4.zza));
                                                        }
                                                        break;
                                                    }
                                                    iZzl = iZzh20;
                                                    i40 = i40 == true ? 1 : 0;
                                                    zzipVar2 = zzipVar5;
                                                    int i1212 = i74;
                                                    i52 = i75;
                                                    i51 = i1212;
                                                    if (iZzl != i52) {
                                                        i96 = i40;
                                                        zzipVar5 = zzipVar2;
                                                        i93 = i13;
                                                        i88 = i51;
                                                        zzfzVar5 = zzfzVar4;
                                                        i92 = i35;
                                                        unsafe8 = unsafe;
                                                        i89 = 3;
                                                        i91 = -1;
                                                        i90 = 0;
                                                    } else {
                                                        i10 = i40;
                                                        i14 = iZzl;
                                                        i12 = i35;
                                                        zzfz zzfzVar1111 = zzfzVar4;
                                                        zzipVar = zzipVar2;
                                                        zzfzVar2 = zzfzVar1111;
                                                        int i111110 = i39;
                                                        i95 = i38;
                                                        i94 = i111110;
                                                    }
                                                }
                                                unsafe = unsafe;
                                                zzipVar2 = zzipVar5;
                                                int i1213 = i74;
                                                i52 = i75;
                                                i51 = i1213;
                                                iZzl = i52;
                                                if (iZzl != i52) {
                                                    i96 = i40;
                                                    zzipVar5 = zzipVar2;
                                                    i93 = i13;
                                                    i88 = i51;
                                                    zzfzVar5 = zzfzVar4;
                                                    i92 = i35;
                                                    unsafe8 = unsafe;
                                                    i89 = 3;
                                                    i91 = -1;
                                                    i90 = 0;
                                                } else {
                                                    i10 = i40;
                                                    i14 = iZzl;
                                                    i12 = i35;
                                                    zzfz zzfzVar1112 = zzfzVar4;
                                                    zzipVar = zzipVar2;
                                                    zzfzVar2 = zzfzVar1112;
                                                    int i111111 = i39;
                                                    i95 = i38;
                                                    i94 = i111111;
                                                }
                                                break;
                                            } else {
                                                int i133 = zzga.zza;
                                                zzhlVar4 = (zzhl) zzhoVar;
                                                iZzh22 = zzga.zzh(bArr, i75, zzfzVar4);
                                                i83 = zzfzVar4.zza + iZzh22;
                                                while (iZzh22 < i83) {
                                                    iZzh22 = zzga.zzh(bArr, iZzh22, zzfzVar4);
                                                    zzhlVar4.zzg(zzgn.zzb(zzfzVar4.zza));
                                                }
                                                if (iZzh22 != i83) {
                                                    throw new zzhr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                iZzl = iZzh22;
                                                i40 = i40 == true ? 1 : 0;
                                                zzipVar2 = zzipVar5;
                                                int i1214 = i74;
                                                i52 = i75;
                                                i51 = i1214;
                                                if (iZzl != i52) {
                                                    i96 = i40;
                                                    zzipVar5 = zzipVar2;
                                                    i93 = i13;
                                                    i88 = i51;
                                                    zzfzVar5 = zzfzVar4;
                                                    i92 = i35;
                                                    unsafe8 = unsafe;
                                                    i89 = 3;
                                                    i91 = -1;
                                                    i90 = 0;
                                                } else {
                                                    i10 = i40;
                                                    i14 = iZzl;
                                                    i12 = i35;
                                                    zzfz zzfzVar1113 = zzfzVar4;
                                                    zzipVar = zzipVar2;
                                                    zzfzVar2 = zzfzVar1113;
                                                    int i111112 = i39;
                                                    i95 = i38;
                                                    i94 = i111112;
                                                }
                                            }
                                            break;
                                        case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                                        case 48:
                                            i74 = i4;
                                            if (i16 == 2) {
                                                i75 = i34;
                                                if (i16 == 0) {
                                                    int i134 = zzga.zza;
                                                    zzibVar5 = (zzib) zzhoVar;
                                                    iZzh20 = zzga.zzk(bArr, i75, zzfzVar4);
                                                    zzibVar5.zzf(zzgn.zzc(zzfzVar4.zzb));
                                                    while (iZzh20 < i74) {
                                                        iZzh23 = zzga.zzh(bArr, iZzh20, zzfzVar4);
                                                        if (i40 == zzfzVar4.zza) {
                                                            iZzl = iZzh20;
                                                            i40 = i40 == true ? 1 : 0;
                                                            zzipVar2 = zzipVar5;
                                                            int i1215 = i74;
                                                            i52 = i75;
                                                            i51 = i1215;
                                                            if (iZzl != i52) {
                                                                i96 = i40;
                                                                zzipVar5 = zzipVar2;
                                                                i93 = i13;
                                                                i88 = i51;
                                                                zzfzVar5 = zzfzVar4;
                                                                i92 = i35;
                                                                unsafe8 = unsafe;
                                                                i89 = 3;
                                                                i91 = -1;
                                                                i90 = 0;
                                                            } else {
                                                                i10 = i40;
                                                                i14 = iZzl;
                                                                i12 = i35;
                                                                zzfz zzfzVar1114 = zzfzVar4;
                                                                zzipVar = zzipVar2;
                                                                zzfzVar2 = zzfzVar1114;
                                                                int i111113 = i39;
                                                                i95 = i38;
                                                                i94 = i111113;
                                                            }
                                                        } else {
                                                            iZzh20 = zzga.zzk(bArr, iZzh23, zzfzVar4);
                                                            zzibVar5.zzf(zzgn.zzc(zzfzVar4.zzb));
                                                        }
                                                        break;
                                                    }
                                                    iZzl = iZzh20;
                                                    i40 = i40 == true ? 1 : 0;
                                                    zzipVar2 = zzipVar5;
                                                    int i1216 = i74;
                                                    i52 = i75;
                                                    i51 = i1216;
                                                    if (iZzl != i52) {
                                                        i96 = i40;
                                                        zzipVar5 = zzipVar2;
                                                        i93 = i13;
                                                        i88 = i51;
                                                        zzfzVar5 = zzfzVar4;
                                                        i92 = i35;
                                                        unsafe8 = unsafe;
                                                        i89 = 3;
                                                        i91 = -1;
                                                        i90 = 0;
                                                    } else {
                                                        i10 = i40;
                                                        i14 = iZzl;
                                                        i12 = i35;
                                                        zzfz zzfzVar1115 = zzfzVar4;
                                                        zzipVar = zzipVar2;
                                                        zzfzVar2 = zzfzVar1115;
                                                        int i111114 = i39;
                                                        i95 = i38;
                                                        i94 = i111114;
                                                    }
                                                }
                                                unsafe = unsafe;
                                                zzipVar2 = zzipVar5;
                                                int i1217 = i74;
                                                i52 = i75;
                                                i51 = i1217;
                                                iZzl = i52;
                                                if (iZzl != i52) {
                                                    i96 = i40;
                                                    zzipVar5 = zzipVar2;
                                                    i93 = i13;
                                                    i88 = i51;
                                                    zzfzVar5 = zzfzVar4;
                                                    i92 = i35;
                                                    unsafe8 = unsafe;
                                                    i89 = 3;
                                                    i91 = -1;
                                                    i90 = 0;
                                                } else {
                                                    i10 = i40;
                                                    i14 = iZzl;
                                                    i12 = i35;
                                                    zzfz zzfzVar1116 = zzfzVar4;
                                                    zzipVar = zzipVar2;
                                                    zzfzVar2 = zzfzVar1116;
                                                    int i111115 = i39;
                                                    i95 = i38;
                                                    i94 = i111115;
                                                }
                                                break;
                                            } else {
                                                int i135 = zzga.zza;
                                                zzibVar6 = (zzib) zzhoVar;
                                                i75 = i34;
                                                iZzh22 = zzga.zzh(bArr, i75, zzfzVar4);
                                                i84 = zzfzVar4.zza + iZzh22;
                                                while (iZzh22 < i84) {
                                                    iZzh22 = zzga.zzk(bArr, iZzh22, zzfzVar4);
                                                    zzibVar6.zzf(zzgn.zzc(zzfzVar4.zzb));
                                                }
                                                if (iZzh22 != i84) {
                                                    throw new zzhr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                iZzl = iZzh22;
                                                i40 = i40 == true ? 1 : 0;
                                                zzipVar2 = zzipVar5;
                                                int i1218 = i74;
                                                i52 = i75;
                                                i51 = i1218;
                                                if (iZzl != i52) {
                                                    i96 = i40;
                                                    zzipVar5 = zzipVar2;
                                                    i93 = i13;
                                                    i88 = i51;
                                                    zzfzVar5 = zzfzVar4;
                                                    i92 = i35;
                                                    unsafe8 = unsafe;
                                                    i89 = 3;
                                                    i91 = -1;
                                                    i90 = 0;
                                                } else {
                                                    i10 = i40;
                                                    i14 = iZzl;
                                                    i12 = i35;
                                                    zzfz zzfzVar1117 = zzfzVar4;
                                                    zzipVar = zzipVar2;
                                                    zzfzVar2 = zzfzVar1117;
                                                    int i111116 = i39;
                                                    i95 = i38;
                                                    i94 = i111116;
                                                }
                                            }
                                            break;
                                        default:
                                            if (i16 == 3) {
                                                i85 = ((i40 == true ? 1 : 0) & (-8)) | 4;
                                                zzixVarZzv = zzipVar5.zzv(i13);
                                                iZzc = zzga.zzc(zzixVarZzv, bArr, i34, i4, i85, zzfzVar);
                                                zzhoVar.add(zzfzVar4.zzc);
                                                for (i86 = i4; iZzc < i86; i86 = i86) {
                                                    iZzh24 = zzga.zzh(bArr, iZzc, zzfzVar4);
                                                    if (i40 == zzfzVar4.zza) {
                                                        unsafe = unsafe;
                                                        iZzl = iZzc;
                                                        i40 = i40 == true ? 1 : 0;
                                                        i51 = i86;
                                                        i52 = i34;
                                                        i13 = i13;
                                                        zzipVar2 = zzipVar5;
                                                        if (iZzl != i52) {
                                                            i96 = i40;
                                                            zzipVar5 = zzipVar2;
                                                            i93 = i13;
                                                            i88 = i51;
                                                            zzfzVar5 = zzfzVar4;
                                                            i92 = i35;
                                                            unsafe8 = unsafe;
                                                            i89 = 3;
                                                            i91 = -1;
                                                            i90 = 0;
                                                        } else {
                                                            i10 = i40;
                                                            i14 = iZzl;
                                                            i12 = i35;
                                                            zzfz zzfzVar1118 = zzfzVar4;
                                                            zzipVar = zzipVar2;
                                                            zzfzVar2 = zzfzVar1118;
                                                            int i111117 = i39;
                                                            i95 = i38;
                                                            i94 = i111117;
                                                        }
                                                    } else {
                                                        iZzc = zzga.zzc(zzixVarZzv, bArr, iZzh24, i4, i85, zzfzVar);
                                                        zzhoVar.add(zzfzVar4.zzc);
                                                    }
                                                    break;
                                                }
                                                unsafe = unsafe;
                                                iZzl = iZzc;
                                                i40 = i40 == true ? 1 : 0;
                                                i51 = i86;
                                                i52 = i34;
                                                i13 = i13;
                                                zzipVar2 = zzipVar5;
                                                if (iZzl != i52) {
                                                    i96 = i40;
                                                    zzipVar5 = zzipVar2;
                                                    i93 = i13;
                                                    i88 = i51;
                                                    zzfzVar5 = zzfzVar4;
                                                    i92 = i35;
                                                    unsafe8 = unsafe;
                                                    i89 = 3;
                                                    i91 = -1;
                                                    i90 = 0;
                                                } else {
                                                    i10 = i40;
                                                    i14 = iZzl;
                                                    i12 = i35;
                                                    zzfz zzfzVar1119 = zzfzVar4;
                                                    zzipVar = zzipVar2;
                                                    zzfzVar2 = zzfzVar1119;
                                                    int i111118 = i39;
                                                    i95 = i38;
                                                    i94 = i111118;
                                                }
                                            } else {
                                                unsafe = unsafe;
                                                i51 = i4;
                                                i40 = i40 == true ? 1 : 0;
                                                i52 = i34;
                                                i13 = i13;
                                                zzipVar2 = zzipVar5;
                                                iZzl = i52;
                                                if (iZzl != i52) {
                                                    i96 = i40;
                                                    zzipVar5 = zzipVar2;
                                                    i93 = i13;
                                                    i88 = i51;
                                                    zzfzVar5 = zzfzVar4;
                                                    i92 = i35;
                                                    unsafe8 = unsafe;
                                                    i89 = 3;
                                                    i91 = -1;
                                                    i90 = 0;
                                                } else {
                                                    i10 = i40;
                                                    i14 = iZzl;
                                                    i12 = i35;
                                                    zzfz zzfzVar11110 = zzfzVar4;
                                                    zzipVar = zzipVar2;
                                                    zzfzVar2 = zzfzVar11110;
                                                    int i111119 = i39;
                                                    i95 = i38;
                                                    i94 = i111119;
                                                }
                                            }
                                            break;
                                    }
                                } else {
                                    i41 = i40 == true ? 1 : 0;
                                    unsafe = unsafe4;
                                    i42 = i34;
                                    i12 = i35;
                                    i13 = i13;
                                    zzipVar2 = zzipVar5;
                                    if (iZzr == 50) {
                                        unsafe6 = zzb;
                                        j4 = iArr[i13 + 2] & 1048575;
                                        switch (iZzr) {
                                            case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                                                i43 = i41 == true ? 1 : 0;
                                                i13 = i13;
                                                i42 = i42;
                                                zzipVar = zzipVar2;
                                                zzfzVar2 = zzfzVar4;
                                                if (i16 == 1) {
                                                    iZzk = i42 + 8;
                                                    unsafe6.putObject(obj, j3, Double.valueOf(Double.longBitsToDouble(zzga.zzn(bArr, i42))));
                                                    unsafe6.putInt(obj, j4, i12);
                                                } else {
                                                    iZzk = i42;
                                                }
                                                if (iZzk != i42) {
                                                    i88 = i4;
                                                    i92 = i12;
                                                    zzfzVar5 = zzfzVar2;
                                                    i93 = i13;
                                                    zzipVar5 = zzipVar;
                                                    unsafe8 = unsafe;
                                                    i96 = i43;
                                                    i89 = 3;
                                                    i91 = -1;
                                                    i90 = 0;
                                                    iZzl = iZzk;
                                                } else {
                                                    i5 = i5;
                                                    i14 = iZzk;
                                                    i13 = i13;
                                                    i10 = i43;
                                                    i95 = i38;
                                                    i94 = i39;
                                                }
                                                break;
                                            case IronSourceConstants.SET_USER_ID /* 52 */:
                                                i43 = i41 == true ? 1 : 0;
                                                i13 = i13;
                                                i42 = i42;
                                                zzipVar = zzipVar2;
                                                zzfzVar2 = zzfzVar4;
                                                if (i16 == 5) {
                                                    iZzk = i42 + 4;
                                                    unsafe6.putObject(obj, j3, Float.valueOf(Float.intBitsToFloat(zzga.zzb(bArr, i42))));
                                                    unsafe6.putInt(obj, j4, i12);
                                                } else {
                                                    iZzk = i42;
                                                }
                                                if (iZzk != i42) {
                                                    i88 = i4;
                                                    i92 = i12;
                                                    zzfzVar5 = zzfzVar2;
                                                    i93 = i13;
                                                    zzipVar5 = zzipVar;
                                                    unsafe8 = unsafe;
                                                    i96 = i43;
                                                    i89 = 3;
                                                    i91 = -1;
                                                    i90 = 0;
                                                    iZzl = iZzk;
                                                } else {
                                                    i5 = i5;
                                                    i14 = iZzk;
                                                    i13 = i13;
                                                    i10 = i43;
                                                    i95 = i38;
                                                    i94 = i39;
                                                }
                                                break;
                                            case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                                            case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                                                i43 = i41 == true ? 1 : 0;
                                                i13 = i13;
                                                i42 = i42;
                                                zzipVar = zzipVar2;
                                                zzfzVar2 = zzfzVar4;
                                                if (i16 == 0) {
                                                    iZzk = zzga.zzk(bArr, i42, zzfzVar2);
                                                    unsafe6.putObject(obj, j3, Long.valueOf(zzfzVar2.zzb));
                                                    unsafe6.putInt(obj, j4, i12);
                                                } else {
                                                    iZzk = i42;
                                                }
                                                if (iZzk != i42) {
                                                    i88 = i4;
                                                    i92 = i12;
                                                    zzfzVar5 = zzfzVar2;
                                                    i93 = i13;
                                                    zzipVar5 = zzipVar;
                                                    unsafe8 = unsafe;
                                                    i96 = i43;
                                                    i89 = 3;
                                                    i91 = -1;
                                                    i90 = 0;
                                                    iZzl = iZzk;
                                                } else {
                                                    i5 = i5;
                                                    i14 = iZzk;
                                                    i13 = i13;
                                                    i10 = i43;
                                                    i95 = i38;
                                                    i94 = i39;
                                                }
                                                break;
                                            case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                                            case IronSourceConstants.RETRY_LIMIT /* 62 */:
                                                i43 = i41 == true ? 1 : 0;
                                                i13 = i13;
                                                i42 = i42;
                                                zzipVar = zzipVar2;
                                                zzfzVar2 = zzfzVar4;
                                                if (i16 == 0) {
                                                    iZzk = zzga.zzh(bArr, i42, zzfzVar2);
                                                    unsafe6.putObject(obj, j3, Integer.valueOf(zzfzVar2.zza));
                                                    unsafe6.putInt(obj, j4, i12);
                                                } else {
                                                    iZzk = i42;
                                                }
                                                if (iZzk != i42) {
                                                    i88 = i4;
                                                    i92 = i12;
                                                    zzfzVar5 = zzfzVar2;
                                                    i93 = i13;
                                                    zzipVar5 = zzipVar;
                                                    unsafe8 = unsafe;
                                                    i96 = i43;
                                                    i89 = 3;
                                                    i91 = -1;
                                                    i90 = 0;
                                                    iZzl = iZzk;
                                                } else {
                                                    i5 = i5;
                                                    i14 = iZzk;
                                                    i13 = i13;
                                                    i10 = i43;
                                                    i95 = i38;
                                                    i94 = i39;
                                                }
                                                break;
                                            case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                                            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                                                i43 = i41 == true ? 1 : 0;
                                                i13 = i13;
                                                i42 = i42;
                                                zzipVar = zzipVar2;
                                                zzfzVar2 = zzfzVar4;
                                                if (i16 == 1) {
                                                    iZzk = i42 + 8;
                                                    unsafe6.putObject(obj, j3, Long.valueOf(zzga.zzn(bArr, i42)));
                                                    unsafe6.putInt(obj, j4, i12);
                                                } else {
                                                    iZzk = i42;
                                                }
                                                if (iZzk != i42) {
                                                    i88 = i4;
                                                    i92 = i12;
                                                    zzfzVar5 = zzfzVar2;
                                                    i93 = i13;
                                                    zzipVar5 = zzipVar;
                                                    unsafe8 = unsafe;
                                                    i96 = i43;
                                                    i89 = 3;
                                                    i91 = -1;
                                                    i90 = 0;
                                                    iZzl = iZzk;
                                                } else {
                                                    i5 = i5;
                                                    i14 = iZzk;
                                                    i13 = i13;
                                                    i10 = i43;
                                                    i95 = i38;
                                                    i94 = i39;
                                                }
                                                break;
                                            case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                                            case 64:
                                                i43 = i41 == true ? 1 : 0;
                                                i13 = i13;
                                                i42 = i42;
                                                zzipVar = zzipVar2;
                                                zzfzVar2 = zzfzVar4;
                                                if (i16 == 5) {
                                                    iZzk = i42 + 4;
                                                    unsafe6.putObject(obj, j3, Integer.valueOf(zzga.zzb(bArr, i42)));
                                                    unsafe6.putInt(obj, j4, i12);
                                                } else {
                                                    iZzk = i42;
                                                }
                                                if (iZzk != i42) {
                                                    i88 = i4;
                                                    i92 = i12;
                                                    zzfzVar5 = zzfzVar2;
                                                    i93 = i13;
                                                    zzipVar5 = zzipVar;
                                                    unsafe8 = unsafe;
                                                    i96 = i43;
                                                    i89 = 3;
                                                    i91 = -1;
                                                    i90 = 0;
                                                    iZzl = iZzk;
                                                } else {
                                                    i5 = i5;
                                                    i14 = iZzk;
                                                    i13 = i13;
                                                    i10 = i43;
                                                    i95 = i38;
                                                    i94 = i39;
                                                }
                                                break;
                                            case 58:
                                                i43 = i41 == true ? 1 : 0;
                                                i13 = i13;
                                                i42 = i42;
                                                zzipVar = zzipVar2;
                                                zzfzVar2 = zzfzVar4;
                                                if (i16 == 0) {
                                                    iZzk = zzga.zzk(bArr, i42, zzfzVar2);
                                                    if (zzfzVar2.zzb != 0) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                    unsafe6.putObject(obj, j3, Boolean.valueOf(z4));
                                                    unsafe6.putInt(obj, j4, i12);
                                                } else {
                                                    iZzk = i42;
                                                }
                                                if (iZzk != i42) {
                                                    i88 = i4;
                                                    i92 = i12;
                                                    zzfzVar5 = zzfzVar2;
                                                    i93 = i13;
                                                    zzipVar5 = zzipVar;
                                                    unsafe8 = unsafe;
                                                    i96 = i43;
                                                    i89 = 3;
                                                    i91 = -1;
                                                    i90 = 0;
                                                    iZzl = iZzk;
                                                } else {
                                                    i5 = i5;
                                                    i14 = iZzk;
                                                    i13 = i13;
                                                    i10 = i43;
                                                    i95 = i38;
                                                    i94 = i39;
                                                }
                                                break;
                                            case 59:
                                                i43 = i41 == true ? 1 : 0;
                                                i13 = i13;
                                                i42 = i42;
                                                zzipVar = zzipVar2;
                                                zzfzVar2 = zzfzVar4;
                                                if (i16 == 2) {
                                                    iZzh3 = zzga.zzh(bArr, i42, zzfzVar2);
                                                    i44 = zzfzVar2.zza;
                                                    if (i44 == 0) {
                                                        unsafe6.putObject(obj, j3, "");
                                                    } else {
                                                        i45 = iZzh3 + i44;
                                                        if ((i17 & DriveFile.MODE_WRITE_ONLY) == 0 && !zzjt.zzd(bArr, iZzh3, i45)) {
                                                            throw new zzhr(str);
                                                        }
                                                        unsafe6.putObject(obj, j3, new String(bArr, iZzh3, i44, zzhp.zza));
                                                        iZzh3 = i45;
                                                    }
                                                    unsafe6.putInt(obj, j4, i12);
                                                    iZzk = iZzh3;
                                                } else {
                                                    iZzk = i42;
                                                }
                                                if (iZzk != i42) {
                                                    i88 = i4;
                                                    i92 = i12;
                                                    zzfzVar5 = zzfzVar2;
                                                    i93 = i13;
                                                    zzipVar5 = zzipVar;
                                                    unsafe8 = unsafe;
                                                    i96 = i43;
                                                    i89 = 3;
                                                    i91 = -1;
                                                    i90 = 0;
                                                    iZzl = iZzk;
                                                } else {
                                                    i5 = i5;
                                                    i14 = iZzk;
                                                    i13 = i13;
                                                    i10 = i43;
                                                    i95 = i38;
                                                    i94 = i39;
                                                }
                                                break;
                                            case C13864o6.f102389f /* 60 */:
                                                zzipVar3 = zzipVar2;
                                                i46 = i13;
                                                zzfzVar2 = zzfzVar4;
                                                i47 = i41 == true ? 1 : 0;
                                                i48 = i42;
                                                if (i16 == 2) {
                                                    Object objZzy = zzipVar3.zzy(obj, i12, i46);
                                                    zzix zzixVarZzv2 = zzipVar3.zzv(i46);
                                                    i42 = i48;
                                                    zzipVar = zzipVar3;
                                                    i13 = i46;
                                                    i43 = i47 == true ? 1 : 0;
                                                    int iZzm2 = zzga.zzm(objZzy, zzixVarZzv2, bArr, i42, i4, zzfzVar);
                                                    zzipVar.zzG(obj, i12, i13, objZzy);
                                                    iZzk = iZzm2;
                                                } else {
                                                    i42 = i48;
                                                    i13 = i46;
                                                    i43 = i47;
                                                    zzipVar = zzipVar3;
                                                    iZzk = i42;
                                                }
                                                if (iZzk != i42) {
                                                    i88 = i4;
                                                    i92 = i12;
                                                    zzfzVar5 = zzfzVar2;
                                                    i93 = i13;
                                                    zzipVar5 = zzipVar;
                                                    unsafe8 = unsafe;
                                                    i96 = i43;
                                                    i89 = 3;
                                                    i91 = -1;
                                                    i90 = 0;
                                                    iZzl = iZzk;
                                                } else {
                                                    i5 = i5;
                                                    i14 = iZzk;
                                                    i13 = i13;
                                                    i10 = i43;
                                                    i95 = i38;
                                                    i94 = i39;
                                                }
                                                break;
                                            case 61:
                                                zzipVar3 = zzipVar2;
                                                i46 = i13;
                                                zzfzVar2 = zzfzVar4;
                                                i47 = i41 == true ? 1 : 0;
                                                i48 = i42;
                                                if (i16 == 2) {
                                                    iZza = zzga.zza(bArr, i48, zzfzVar2);
                                                    unsafe6.putObject(obj, j3, zzfzVar2.zzc);
                                                    unsafe6.putInt(obj, j4, i12);
                                                    i42 = i48;
                                                    i13 = i46;
                                                    iZzk = iZza;
                                                    i43 = i47;
                                                    zzipVar = zzipVar3;
                                                    if (iZzk != i42) {
                                                        i88 = i4;
                                                        i92 = i12;
                                                        zzfzVar5 = zzfzVar2;
                                                        i93 = i13;
                                                        zzipVar5 = zzipVar;
                                                        unsafe8 = unsafe;
                                                        i96 = i43;
                                                        i89 = 3;
                                                        i91 = -1;
                                                        i90 = 0;
                                                        iZzl = iZzk;
                                                    } else {
                                                        i5 = i5;
                                                        i14 = iZzk;
                                                        i13 = i13;
                                                        i10 = i43;
                                                        i95 = i38;
                                                        i94 = i39;
                                                    }
                                                }
                                                i42 = i48;
                                                i13 = i46;
                                                i43 = i47;
                                                zzipVar = zzipVar3;
                                                iZzk = i42;
                                                if (iZzk != i42) {
                                                    i88 = i4;
                                                    i92 = i12;
                                                    zzfzVar5 = zzfzVar2;
                                                    i93 = i13;
                                                    zzipVar5 = zzipVar;
                                                    unsafe8 = unsafe;
                                                    i96 = i43;
                                                    i89 = 3;
                                                    i91 = -1;
                                                    i90 = 0;
                                                    iZzl = iZzk;
                                                } else {
                                                    i5 = i5;
                                                    i14 = iZzk;
                                                    i13 = i13;
                                                    i10 = i43;
                                                    i95 = i38;
                                                    i94 = i39;
                                                }
                                                break;
                                            case 63:
                                                i49 = i41 == true ? 1 : 0;
                                                zzipVar3 = zzipVar2;
                                                i46 = i13;
                                                i48 = i42;
                                                zzfzVar2 = zzfzVar4;
                                                if (i16 == 0) {
                                                    iZza = zzga.zzh(bArr, i48, zzfzVar2);
                                                    i50 = zzfzVar2.zza;
                                                    zzhmVarZzu = zzipVar3.zzu(i46);
                                                    if (zzhmVarZzu != null || zzhmVarZzu.zza(i50)) {
                                                        i47 = i49 == true ? 1 : 0;
                                                        unsafe6.putObject(obj, j3, Integer.valueOf(i50));
                                                        unsafe6.putInt(obj, j4, i12);
                                                    } else {
                                                        zzjk zzjkVarZzd = zzd(obj);
                                                        Long lValueOf = Long.valueOf(i50);
                                                        i47 = i49 == true ? 1 : 0;
                                                        zzjkVarZzd.zzj(i47 == true ? 1 : 0, lValueOf);
                                                    }
                                                    i42 = i48;
                                                    i13 = i46;
                                                    iZzk = iZza;
                                                    i43 = i47;
                                                    zzipVar = zzipVar3;
                                                    if (iZzk != i42) {
                                                        i88 = i4;
                                                        i92 = i12;
                                                        zzfzVar5 = zzfzVar2;
                                                        i93 = i13;
                                                        zzipVar5 = zzipVar;
                                                        unsafe8 = unsafe;
                                                        i96 = i43;
                                                        i89 = 3;
                                                        i91 = -1;
                                                        i90 = 0;
                                                        iZzl = iZzk;
                                                    } else {
                                                        i5 = i5;
                                                        i14 = iZzk;
                                                        i13 = i13;
                                                        i10 = i43;
                                                        i95 = i38;
                                                        i94 = i39;
                                                    }
                                                }
                                                i42 = i48;
                                                zzipVar = zzipVar3;
                                                i13 = i46;
                                                i43 = i49;
                                                iZzk = i42;
                                                if (iZzk != i42) {
                                                    i88 = i4;
                                                    i92 = i12;
                                                    zzfzVar5 = zzfzVar2;
                                                    i93 = i13;
                                                    zzipVar5 = zzipVar;
                                                    unsafe8 = unsafe;
                                                    i96 = i43;
                                                    i89 = 3;
                                                    i91 = -1;
                                                    i90 = 0;
                                                    iZzl = iZzk;
                                                } else {
                                                    i5 = i5;
                                                    i14 = iZzk;
                                                    i13 = i13;
                                                    i10 = i43;
                                                    i95 = i38;
                                                    i94 = i39;
                                                }
                                                break;
                                            case 66:
                                                i49 = i41 == true ? 1 : 0;
                                                zzipVar3 = zzipVar2;
                                                i46 = i13;
                                                i48 = i42;
                                                zzfzVar2 = zzfzVar4;
                                                if (i16 == 0) {
                                                    iZzh4 = zzga.zzh(bArr, i48, zzfzVar2);
                                                    unsafe6.putObject(obj, j3, Integer.valueOf(zzgn.zzb(zzfzVar2.zza)));
                                                    unsafe6.putInt(obj, j4, i12);
                                                    i42 = i48;
                                                    zzipVar = zzipVar3;
                                                    i13 = i46;
                                                    iZzk = iZzh4;
                                                    i43 = i49;
                                                    if (iZzk != i42) {
                                                        i88 = i4;
                                                        i92 = i12;
                                                        zzfzVar5 = zzfzVar2;
                                                        i93 = i13;
                                                        zzipVar5 = zzipVar;
                                                        unsafe8 = unsafe;
                                                        i96 = i43;
                                                        i89 = 3;
                                                        i91 = -1;
                                                        i90 = 0;
                                                        iZzl = iZzk;
                                                    } else {
                                                        i5 = i5;
                                                        i14 = iZzk;
                                                        i13 = i13;
                                                        i10 = i43;
                                                        i95 = i38;
                                                        i94 = i39;
                                                    }
                                                }
                                                i42 = i48;
                                                zzipVar = zzipVar3;
                                                i13 = i46;
                                                i43 = i49;
                                                iZzk = i42;
                                                if (iZzk != i42) {
                                                    i88 = i4;
                                                    i92 = i12;
                                                    zzfzVar5 = zzfzVar2;
                                                    i93 = i13;
                                                    zzipVar5 = zzipVar;
                                                    unsafe8 = unsafe;
                                                    i96 = i43;
                                                    i89 = 3;
                                                    i91 = -1;
                                                    i90 = 0;
                                                    iZzl = iZzk;
                                                } else {
                                                    i5 = i5;
                                                    i14 = iZzk;
                                                    i13 = i13;
                                                    i10 = i43;
                                                    i95 = i38;
                                                    i94 = i39;
                                                }
                                                break;
                                            case 67:
                                                i49 = i41 == true ? 1 : 0;
                                                zzipVar3 = zzipVar2;
                                                i46 = i13;
                                                i48 = i42;
                                                zzfzVar2 = zzfzVar4;
                                                if (i16 == 0) {
                                                    iZzh4 = zzga.zzk(bArr, i48, zzfzVar2);
                                                    unsafe6.putObject(obj, j3, Long.valueOf(zzgn.zzc(zzfzVar2.zzb)));
                                                    unsafe6.putInt(obj, j4, i12);
                                                    i42 = i48;
                                                    zzipVar = zzipVar3;
                                                    i13 = i46;
                                                    iZzk = iZzh4;
                                                    i43 = i49;
                                                    if (iZzk != i42) {
                                                        i88 = i4;
                                                        i92 = i12;
                                                        zzfzVar5 = zzfzVar2;
                                                        i93 = i13;
                                                        zzipVar5 = zzipVar;
                                                        unsafe8 = unsafe;
                                                        i96 = i43;
                                                        i89 = 3;
                                                        i91 = -1;
                                                        i90 = 0;
                                                        iZzl = iZzk;
                                                    } else {
                                                        i5 = i5;
                                                        i14 = iZzk;
                                                        i13 = i13;
                                                        i10 = i43;
                                                        i95 = i38;
                                                        i94 = i39;
                                                    }
                                                }
                                                i42 = i48;
                                                zzipVar = zzipVar3;
                                                i13 = i46;
                                                i43 = i49;
                                                iZzk = i42;
                                                if (iZzk != i42) {
                                                    i88 = i4;
                                                    i92 = i12;
                                                    zzfzVar5 = zzfzVar2;
                                                    i93 = i13;
                                                    zzipVar5 = zzipVar;
                                                    unsafe8 = unsafe;
                                                    i96 = i43;
                                                    i89 = 3;
                                                    i91 = -1;
                                                    i90 = 0;
                                                    iZzl = iZzk;
                                                } else {
                                                    i5 = i5;
                                                    i14 = iZzk;
                                                    i13 = i13;
                                                    i10 = i43;
                                                    i95 = i38;
                                                    i94 = i39;
                                                }
                                                break;
                                            case 68:
                                                if (i16 == 3) {
                                                    int i136 = ((i41 == true ? 1 : 0) & (-8)) | 4;
                                                    Object objZzy2 = zzipVar2.zzy(obj, i12, i13);
                                                    int iZzl2 = zzga.zzl(objZzy2, zzipVar2.zzv(i13), bArr, i42, i4, i136, zzfzVar);
                                                    zzipVar2.zzG(obj, i12, i13, objZzy2);
                                                    zzfzVar2 = zzfzVar4;
                                                    i42 = i42;
                                                    zzipVar = zzipVar2;
                                                    i13 = i13;
                                                    iZzk = iZzl2;
                                                    i43 = i41 == true ? 1 : 0;
                                                    i12 = i12;
                                                } else {
                                                    i43 = i41 == true ? 1 : 0;
                                                    zzipVar = zzipVar2;
                                                    zzfzVar2 = zzfzVar4;
                                                    iZzk = i42;
                                                }
                                                if (iZzk != i42) {
                                                    i88 = i4;
                                                    i92 = i12;
                                                    zzfzVar5 = zzfzVar2;
                                                    i93 = i13;
                                                    zzipVar5 = zzipVar;
                                                    unsafe8 = unsafe;
                                                    i96 = i43;
                                                    i89 = 3;
                                                    i91 = -1;
                                                    i90 = 0;
                                                    iZzl = iZzk;
                                                } else {
                                                    i5 = i5;
                                                    i14 = iZzk;
                                                    i13 = i13;
                                                    i10 = i43;
                                                    i95 = i38;
                                                    i94 = i39;
                                                }
                                                break;
                                            default:
                                                i43 = i41 == true ? 1 : 0;
                                                zzipVar = zzipVar2;
                                                zzfzVar2 = zzfzVar4;
                                                iZzk = i42;
                                                if (iZzk != i42) {
                                                    i88 = i4;
                                                    i92 = i12;
                                                    zzfzVar5 = zzfzVar2;
                                                    i93 = i13;
                                                    zzipVar5 = zzipVar;
                                                    unsafe8 = unsafe;
                                                    i96 = i43;
                                                    i89 = 3;
                                                    i91 = -1;
                                                    i90 = 0;
                                                    iZzl = iZzk;
                                                } else {
                                                    i5 = i5;
                                                    i14 = iZzk;
                                                    i13 = i13;
                                                    i10 = i43;
                                                    i95 = i38;
                                                    i94 = i39;
                                                }
                                                break;
                                        }
                                    } else {
                                        if (i16 == 2) {
                                            unsafe5 = zzb;
                                            Object objZzw = zzipVar2.zzw(i13);
                                            object = unsafe5.getObject(obj, j3);
                                            if (!((zzig) object).zze()) {
                                                zzig zzigVarZzb = zzig.zza().zzb();
                                                zzih.zza(zzigVarZzb, object);
                                                unsafe5.putObject(obj, j3, zzigVarZzb);
                                            }
                                            throw null;
                                        }
                                        i10 = i41;
                                        i14 = i42;
                                        zzfz zzfzVar11111 = zzfzVar4;
                                        zzipVar = zzipVar2;
                                        zzfzVar2 = zzfzVar11111;
                                        int i1111110 = i39;
                                        i95 = i38;
                                        i94 = i1111110;
                                    }
                                }
                                int i137 = i39;
                                i95 = i38;
                                i94 = i137;
                            } else if (i16 == 2) {
                                zzhoVarZzd2 = (zzho) unsafe4.getObject(obj, j3);
                                if (!zzhoVarZzd2.zzc()) {
                                    size2 = zzhoVarZzd2.size();
                                    if (size2 == 0) {
                                        i87 = 10;
                                    } else {
                                        i87 = size2 + size2;
                                    }
                                    zzhoVarZzd2 = zzhoVarZzd2.zzd(i87);
                                    unsafe4.putObject(obj, j3, zzhoVarZzd2);
                                }
                                i39 = i37;
                                iZzl = zzga.zze(zzipVar5.zzv(i36), i18 == true ? 1 : 0, bArr, i34, i4, zzhoVarZzd2, zzfzVar);
                                i88 = i4;
                                i93 = i36;
                                i96 = i18 == true ? 1 : 0;
                                unsafe8 = unsafe4;
                                i92 = i35;
                                i89 = 3;
                                i91 = -1;
                                i90 = 0;
                                zzfzVar5 = zzfzVar3;
                                int i138 = i39;
                                i95 = i38;
                                i94 = i138;
                            } else {
                                i39 = i37;
                                unsafe = unsafe4;
                                i13 = i36;
                                i42 = i34;
                                i41 = i18 == true ? 1 : 0;
                                i12 = i35;
                                zzfzVar4 = zzfzVar3;
                                zzipVar2 = zzipVar5;
                                i10 = i41;
                                i14 = i42;
                                zzfz zzfzVar11112 = zzfzVar4;
                                zzipVar = zzipVar2;
                                zzfzVar2 = zzfzVar11112;
                                int i1111111 = i39;
                                i95 = i38;
                                i94 = i1111111;
                            }
                        }
                    }
                    if (i10 == i5 || i5 == 0) {
                        if (zzipVar.zzh) {
                            zzgwVar = zzfzVar2.zzd;
                            int i139 = zzgw.zzb;
                            int i140 = zziu.zza;
                            if (zzgwVar != zzgw.zza) {
                                zzimVar = zzipVar.zzg;
                                int i141 = zzga.zza;
                                if (zzgwVar.zzb(zzimVar, i12) == null) {
                                    throw null;
                                }
                                i15 = i4;
                                iZzg = zzga.zzg(i10 == true ? 1 : 0 ? 1 : 0, bArr, i14, i4, zzd(obj), zzfzVar);
                            } else {
                                i15 = i4;
                                iZzg = zzga.zzg(i10 == true ? 1 : 0 ? 1 : 0, bArr, i14, i4, zzd(obj), zzfzVar);
                            }
                        } else {
                            i15 = i4;
                            iZzg = zzga.zzg(i10 == true ? 1 : 0 ? 1 : 0, bArr, i14, i4, zzd(obj), zzfzVar);
                        }
                        i5 = i5;
                        i96 = i10 == true ? 1 : 0;
                        zzfzVar5 = zzfzVar2;
                        i93 = i13;
                        i88 = i15;
                        zzipVar5 = zzipVar;
                        unsafe8 = unsafe;
                        i89 = 3;
                        i91 = -1;
                        i90 = 0;
                        i92 = i12;
                        iZzl = iZzg;
                    } else {
                        i6 = i4;
                        iZzl = i14;
                        i9 = i94;
                        i8 = i95;
                        i7 = 1048575;
                    }
                }
                i11 = iZzq;
                if (i11 == i91) {
                    zzfzVar2 = zzfzVar5;
                    i10 = i97;
                    i12 = i98;
                    unsafe = unsafe8;
                    i13 = 0;
                    zzipVar = zzipVar5;
                    i14 = iZzi;
                    i5 = i5;
                } else {
                    i16 = i97 & 7;
                    iArr = zzipVar5.zzc;
                    i17 = iArr[i11 + 1];
                    iZzr = zzr(i17);
                    j3 = i17 & 1048575;
                    i18 = i97;
                    str = "Protocol message had invalid UTF-8.";
                    if (iZzr <= 17) {
                        int i910 = iArr[i11 + 2];
                        i19 = 1 << (i910 >>> 20);
                        i20 = i910 & 1048575;
                        i21 = i94;
                        if (i20 != i21) {
                            if (i21 != 1048575) {
                                unsafe8.putInt(obj, i21, i95);
                            }
                            if (i20 == 1048575) {
                                i33 = 0;
                            } else {
                                i33 = unsafe8.getInt(obj, i20);
                            }
                            i94 = i20;
                            i95 = i33;
                        } else {
                            i94 = i21;
                        }
                        switch (iZzr) {
                            case 0:
                                iZzi = iZzi;
                                i22 = i98;
                                unsafe2 = unsafe8;
                                i23 = i11;
                                zzfzVar2 = zzfzVar5;
                                if (i16 == 1) {
                                    iZzl = iZzi + 8;
                                    i95 |= i19;
                                    zzjq.zzo(obj, j3, Double.longBitsToDouble(zzga.zzn(bArr, iZzi)));
                                    i88 = i4;
                                    i5 = i5;
                                    zzfzVar5 = zzfzVar2;
                                    i93 = i23;
                                    i96 = i18;
                                    i92 = i22;
                                    i89 = 3;
                                    i91 = -1;
                                    unsafe8 = unsafe2;
                                    i90 = 0;
                                } else {
                                    i14 = iZzi;
                                    unsafe = unsafe2;
                                    i13 = i23;
                                    i10 = i18;
                                    i12 = i22;
                                    zzipVar = zzipVar5;
                                    i5 = i5;
                                }
                                break;
                            case 1:
                                iZzi = iZzi;
                                i22 = i98;
                                unsafe2 = unsafe8;
                                i23 = i11;
                                zzfzVar2 = zzfzVar5;
                                if (i16 == 5) {
                                    iZzl = iZzi + 4;
                                    i95 |= i19;
                                    zzjq.zzp(obj, j3, Float.intBitsToFloat(zzga.zzb(bArr, iZzi)));
                                    i88 = i4;
                                    i5 = i5;
                                    zzfzVar5 = zzfzVar2;
                                    i93 = i23;
                                    i96 = i18;
                                    i92 = i22;
                                    i89 = 3;
                                    i91 = -1;
                                    unsafe8 = unsafe2;
                                    i90 = 0;
                                } else {
                                    i14 = iZzi;
                                    unsafe = unsafe2;
                                    i13 = i23;
                                    i10 = i18;
                                    i12 = i22;
                                    zzipVar = zzipVar5;
                                    i5 = i5;
                                }
                                break;
                            case 2:
                            case 3:
                                iZzi = iZzi;
                                i22 = i98;
                                unsafe2 = unsafe8;
                                i23 = i11;
                                zzfzVar2 = zzfzVar5;
                                if (i16 == 0) {
                                    i95 |= i19;
                                    iZzl = zzga.zzk(bArr, iZzi, zzfzVar2);
                                    unsafe2.putLong(obj, j3, zzfzVar2.zzb);
                                    i88 = i4;
                                    i5 = i5;
                                    zzfzVar5 = zzfzVar2;
                                    i93 = i23;
                                    i96 = i18;
                                    i92 = i22;
                                    i89 = 3;
                                    i91 = -1;
                                    unsafe8 = unsafe2;
                                    i90 = 0;
                                } else {
                                    i14 = iZzi;
                                    unsafe = unsafe2;
                                    i13 = i23;
                                    i10 = i18;
                                    i12 = i22;
                                    zzipVar = zzipVar5;
                                    i5 = i5;
                                }
                                break;
                            case 4:
                            case 11:
                                iZzi = iZzi;
                                i22 = i98;
                                unsafe2 = unsafe8;
                                i23 = i11;
                                zzfzVar2 = zzfzVar5;
                                if (i16 == 0) {
                                    i95 |= i19;
                                    iZzl = zzga.zzh(bArr, iZzi, zzfzVar2);
                                    unsafe2.putInt(obj, j3, zzfzVar2.zza);
                                    i88 = i4;
                                    i5 = i5;
                                    zzfzVar5 = zzfzVar2;
                                    i93 = i23;
                                    i96 = i18;
                                    i92 = i22;
                                    i89 = 3;
                                    i91 = -1;
                                    unsafe8 = unsafe2;
                                    i90 = 0;
                                } else {
                                    i14 = iZzi;
                                    unsafe = unsafe2;
                                    i13 = i23;
                                    i10 = i18;
                                    i12 = i22;
                                    zzipVar = zzipVar5;
                                    i5 = i5;
                                }
                                break;
                            case 5:
                            case 14:
                                iZzi = iZzi;
                                i22 = i98;
                                unsafe2 = unsafe8;
                                i23 = i11;
                                zzfzVar2 = zzfzVar5;
                                if (i16 == 1) {
                                    iZzl = iZzi + 8;
                                    i95 |= i19;
                                    unsafe2.putLong(obj, j3, zzga.zzn(bArr, iZzi));
                                    i88 = i4;
                                    i5 = i5;
                                    zzfzVar5 = zzfzVar2;
                                    i93 = i23;
                                    i96 = i18;
                                    i92 = i22;
                                    i89 = 3;
                                    i91 = -1;
                                    unsafe8 = unsafe2;
                                    i90 = 0;
                                } else {
                                    i14 = iZzi;
                                    unsafe = unsafe2;
                                    i13 = i23;
                                    i10 = i18;
                                    i12 = i22;
                                    zzipVar = zzipVar5;
                                    i5 = i5;
                                }
                                break;
                            case 6:
                            case 13:
                                iZzi = iZzi;
                                i22 = i98;
                                unsafe2 = unsafe8;
                                i23 = i11;
                                zzfzVar2 = zzfzVar5;
                                if (i16 == 5) {
                                    iZzl = iZzi + 4;
                                    i95 |= i19;
                                    unsafe2.putInt(obj, j3, zzga.zzb(bArr, iZzi));
                                    i88 = i4;
                                    i5 = i5;
                                    zzfzVar5 = zzfzVar2;
                                    i93 = i23;
                                    i96 = i18;
                                    i92 = i22;
                                    i89 = 3;
                                    i91 = -1;
                                    unsafe8 = unsafe2;
                                    i90 = 0;
                                } else {
                                    i14 = iZzi;
                                    unsafe = unsafe2;
                                    i13 = i23;
                                    i10 = i18;
                                    i12 = i22;
                                    zzipVar = zzipVar5;
                                    i5 = i5;
                                }
                                break;
                            case 7:
                                iZzi = iZzi;
                                i22 = i98;
                                unsafe2 = unsafe8;
                                i23 = i11;
                                zzfzVar2 = zzfzVar5;
                                if (i16 == 0) {
                                    i95 |= i19;
                                    iZzl = zzga.zzk(bArr, iZzi, zzfzVar2);
                                    if (zzfzVar2.zzb != 0) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    zzjq.zzm(obj, j3, z2);
                                    i88 = i4;
                                    i5 = i5;
                                    zzfzVar5 = zzfzVar2;
                                    i93 = i23;
                                    i96 = i18;
                                    i92 = i22;
                                    i89 = 3;
                                    i91 = -1;
                                    unsafe8 = unsafe2;
                                    i90 = 0;
                                } else {
                                    i14 = iZzi;
                                    unsafe = unsafe2;
                                    i13 = i23;
                                    i10 = i18;
                                    i12 = i22;
                                    zzipVar = zzipVar5;
                                    i5 = i5;
                                }
                                break;
                            case 8:
                                iZzi = iZzi;
                                i22 = i98;
                                unsafe2 = unsafe8;
                                z3 = i18 == true ? 1 : 0;
                                i23 = i11;
                                zzfzVar2 = zzfzVar5;
                                if (i16 == 2) {
                                    if ((i17 & DriveFile.MODE_WRITE_ONLY) != 0) {
                                        i25 = i95 | i19;
                                        iZzh2 = zzga.zzh(bArr, iZzi, zzfzVar2);
                                        i26 = zzfzVar2.zza;
                                        if (i26 >= 0) {
                                            throw new zzhr("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                        }
                                        if (i26 == 0) {
                                            zzfzVar2.zzc = "";
                                            i29 = i25;
                                            i18 = z3 ? 1 : 0;
                                        } else {
                                            int i1010 = zzjt.zza;
                                            length = bArr.length;
                                            if ((((length - iZzh2) - i26) | iZzh2 | i26) >= 0) {
                                                throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(iZzh2), Integer.valueOf(i26)));
                                            }
                                            i27 = iZzh2 + i26;
                                            cArr = new char[i26];
                                            i28 = 0;
                                            while (iZzh2 < i27) {
                                                b5 = bArr[iZzh2];
                                                if (zzjr.zzd(b5)) {
                                                    iZzh2++;
                                                    cArr[i28] = (char) b5;
                                                    i28++;
                                                } else {
                                                    while (true) {
                                                        z3 = z3;
                                                        while (true) {
                                                            if (iZzh2 < i27) {
                                                                i30 = iZzh2 + 1;
                                                                b3 = bArr[iZzh2];
                                                                if (zzjr.zzd(b3)) {
                                                                    cArr[i28] = (char) b3;
                                                                    i28++;
                                                                    iZzh2 = i30;
                                                                    while (iZzh2 < i27) {
                                                                        b4 = bArr[iZzh2];
                                                                        if (zzjr.zzd(b4)) {
                                                                        }
                                                                        iZzh2++;
                                                                        cArr[i28] = (char) b4;
                                                                        i28++;
                                                                    }
                                                                } else {
                                                                    int i1011 = i25;
                                                                    if (b3 < -32) {
                                                                        boolean z13 = z3 ? 1 : 0;
                                                                        str = str;
                                                                        if (b3 < -16) {
                                                                            if (i30 < i27 - 1) {
                                                                                throw new zzhr(str);
                                                                            }
                                                                            int i1012 = iZzh2 + 2;
                                                                            iZzh2 += 3;
                                                                            zzjr.zzb(b3, bArr[i30], bArr[i1012], cArr, i28);
                                                                            i28++;
                                                                        } else {
                                                                            if (i30 < i27 - 2) {
                                                                                throw new zzhr(str);
                                                                            }
                                                                            byte b10 = bArr[i30];
                                                                            int i1013 = iZzh2 + 3;
                                                                            byte b11 = bArr[iZzh2 + 2];
                                                                            iZzh2 += 4;
                                                                            zzjr.zza(b3, b10, b11, bArr[i1013], cArr, i28);
                                                                            i28 += 2;
                                                                        }
                                                                        z3 = z13 ? 1 : 0;
                                                                    } else {
                                                                        if (i30 < i27) {
                                                                            throw new zzhr(str);
                                                                        }
                                                                        iZzh2 += 2;
                                                                        zzjr.zzc(b3, bArr[i30], cArr, i28);
                                                                        i28++;
                                                                    }
                                                                    i25 = i1011;
                                                                    z3 = z3;
                                                                }
                                                            } else {
                                                                i29 = i25;
                                                                i18 = z3 ? 1 : 0;
                                                                zzfzVar2.zzc = new String(cArr, 0, i28);
                                                                iZzh2 = i27;
                                                            }
                                                        }
                                                    }
                                                }
                                                break;
                                            }
                                            while (true) {
                                                z3 = z3;
                                                while (true) {
                                                    if (iZzh2 < i27) {
                                                        i30 = iZzh2 + 1;
                                                        b3 = bArr[iZzh2];
                                                        if (zzjr.zzd(b3)) {
                                                            cArr[i28] = (char) b3;
                                                            i28++;
                                                            iZzh2 = i30;
                                                            while (iZzh2 < i27) {
                                                                b4 = bArr[iZzh2];
                                                                if (zzjr.zzd(b4)) {
                                                                }
                                                                iZzh2++;
                                                                cArr[i28] = (char) b4;
                                                                i28++;
                                                            }
                                                        } else {
                                                            int i1014 = i25;
                                                            if (b3 < -32) {
                                                                boolean z14 = z3 ? 1 : 0;
                                                                str = str;
                                                                if (b3 < -16) {
                                                                    if (i30 < i27 - 1) {
                                                                        throw new zzhr(str);
                                                                    }
                                                                    int i1015 = iZzh2 + 2;
                                                                    iZzh2 += 3;
                                                                    zzjr.zzb(b3, bArr[i30], bArr[i1015], cArr, i28);
                                                                    i28++;
                                                                } else {
                                                                    if (i30 < i27 - 2) {
                                                                        throw new zzhr(str);
                                                                    }
                                                                    byte b12 = bArr[i30];
                                                                    int i1016 = iZzh2 + 3;
                                                                    byte b13 = bArr[iZzh2 + 2];
                                                                    iZzh2 += 4;
                                                                    zzjr.zza(b3, b12, b13, bArr[i1016], cArr, i28);
                                                                    i28 += 2;
                                                                }
                                                                z3 = z14 ? 1 : 0;
                                                            } else {
                                                                if (i30 < i27) {
                                                                    throw new zzhr(str);
                                                                }
                                                                iZzh2 += 2;
                                                                zzjr.zzc(b3, bArr[i30], cArr, i28);
                                                                i28++;
                                                            }
                                                            i25 = i1014;
                                                            z3 = z3;
                                                        }
                                                    } else {
                                                        i29 = i25;
                                                        i18 = z3 ? 1 : 0;
                                                        zzfzVar2.zzc = new String(cArr, 0, i28);
                                                        iZzh2 = i27;
                                                    }
                                                }
                                            }
                                        }
                                        i95 = i29;
                                        iZzl = iZzh2;
                                    } else {
                                        i18 = z3 ? 1 : 0;
                                        iZzh = zzga.zzh(bArr, iZzi, zzfzVar2);
                                        i24 = zzfzVar2.zza;
                                        if (i24 >= 0) {
                                            throw new zzhr("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                        }
                                        int i1017 = i95 | i19;
                                        if (i24 == 0) {
                                            zzfzVar2.zzc = "";
                                        } else {
                                            zzfzVar2.zzc = new String(bArr, iZzh, i24, zzhp.zza);
                                            iZzh += i24;
                                        }
                                        iZzl = iZzh;
                                        i95 = i1017;
                                    }
                                    unsafe2.putObject(obj, j3, zzfzVar2.zzc);
                                    i88 = i4;
                                    i5 = i5;
                                    zzfzVar5 = zzfzVar2;
                                    i93 = i23;
                                    i96 = i18;
                                    i92 = i22;
                                    i89 = 3;
                                    i91 = -1;
                                    unsafe8 = unsafe2;
                                    i90 = 0;
                                } else {
                                    i18 = z3 ? 1 : 0;
                                    i14 = iZzi;
                                    unsafe = unsafe2;
                                    i13 = i23;
                                    i10 = i18;
                                    i12 = i22;
                                    zzipVar = zzipVar5;
                                    i5 = i5;
                                }
                                break;
                            case 9:
                                i22 = i98;
                                unsafe2 = unsafe8;
                                i31 = i18 == true ? 1 : 0;
                                i23 = i11;
                                zzfzVar2 = zzfzVar5;
                                if (i16 == 2) {
                                    i95 |= i19;
                                    Object objZzx3 = zzipVar5.zzx(obj, i23);
                                    i88 = i4;
                                    int iZzm3 = zzga.zzm(objZzx3, zzipVar5.zzv(i23), bArr, iZzi, i88, zzfzVar);
                                    zzipVar5.zzF(obj, i23, objZzx3);
                                    iZzl = iZzm3;
                                    zzfzVar5 = zzfzVar2;
                                    i96 = i31;
                                    i93 = i23;
                                    i92 = i22;
                                    i89 = 3;
                                    i91 = -1;
                                    unsafe8 = unsafe2;
                                    i90 = 0;
                                } else {
                                    i18 = i31;
                                    i14 = iZzi;
                                    unsafe = unsafe2;
                                    i13 = i23;
                                    i10 = i18;
                                    i12 = i22;
                                    zzipVar = zzipVar5;
                                    i5 = i5;
                                }
                                break;
                            case 10:
                                i22 = i98;
                                unsafe2 = unsafe8;
                                i31 = i18 == true ? 1 : 0;
                                i23 = i11;
                                zzfzVar2 = zzfzVar5;
                                if (i16 == 2) {
                                    i95 |= i19;
                                    iZzl = zzga.zza(bArr, iZzi, zzfzVar2);
                                    unsafe2.putObject(obj, j3, zzfzVar2.zzc);
                                    i88 = i4;
                                    zzfzVar5 = zzfzVar2;
                                    i96 = i31;
                                    i93 = i23;
                                    i92 = i22;
                                    i89 = 3;
                                    i91 = -1;
                                    unsafe8 = unsafe2;
                                    i90 = 0;
                                } else {
                                    i18 = i31;
                                    i14 = iZzi;
                                    unsafe = unsafe2;
                                    i13 = i23;
                                    i10 = i18;
                                    i12 = i22;
                                    zzipVar = zzipVar5;
                                    i5 = i5;
                                }
                                break;
                            case 12:
                                i22 = i98;
                                unsafe2 = unsafe8;
                                i31 = i18 == true ? 1 : 0;
                                i23 = i11;
                                zzfzVar2 = zzfzVar5;
                                if (i16 == 0) {
                                    iZzl = zzga.zzh(bArr, iZzi, zzfzVar2);
                                    i32 = zzfzVar2.zza;
                                    zzhm zzhmVarZzu4 = zzipVar5.zzu(i23);
                                    if ((i17 & Integer.MIN_VALUE) != 0) {
                                        i95 |= i19;
                                        unsafe2.putInt(obj, j3, i32);
                                    } else {
                                        i95 |= i19;
                                        unsafe2.putInt(obj, j3, i32);
                                    }
                                    i88 = i4;
                                    zzfzVar5 = zzfzVar2;
                                    i96 = i31;
                                    i93 = i23;
                                    i92 = i22;
                                    i89 = 3;
                                    i91 = -1;
                                    unsafe8 = unsafe2;
                                    i90 = 0;
                                } else {
                                    i18 = i31;
                                    i14 = iZzi;
                                    unsafe = unsafe2;
                                    i13 = i23;
                                    i10 = i18;
                                    i12 = i22;
                                    zzipVar = zzipVar5;
                                    i5 = i5;
                                }
                                break;
                            case 15:
                                i22 = i98;
                                unsafe2 = unsafe8;
                                i31 = i18 == true ? 1 : 0;
                                i23 = i11;
                                zzfzVar2 = zzfzVar5;
                                if (i16 == 0) {
                                    i95 |= i19;
                                    iZzl = zzga.zzh(bArr, iZzi, zzfzVar2);
                                    unsafe2.putInt(obj, j3, zzgn.zzb(zzfzVar2.zza));
                                    i88 = i4;
                                    zzfzVar5 = zzfzVar2;
                                    i96 = i31;
                                    i93 = i23;
                                    i92 = i22;
                                    i89 = 3;
                                    i91 = -1;
                                    unsafe8 = unsafe2;
                                    i90 = 0;
                                } else {
                                    i18 = i31;
                                    i14 = iZzi;
                                    unsafe = unsafe2;
                                    i13 = i23;
                                    i10 = i18;
                                    i12 = i22;
                                    zzipVar = zzipVar5;
                                    i5 = i5;
                                }
                                break;
                            case 16:
                                i22 = i98;
                                unsafe3 = unsafe8;
                                i23 = i11;
                                if (i16 == 0) {
                                    i95 |= i19;
                                    iZzl = zzga.zzk(bArr, iZzi, zzfzVar5);
                                    unsafe2 = unsafe3;
                                    unsafe3.putLong(obj, j3, zzgn.zzc(zzfzVar5.zzb));
                                    i88 = i4;
                                    i5 = i5;
                                    i96 = i18 == true ? 1 : 0;
                                    zzfzVar5 = zzfzVar5;
                                    i93 = i23;
                                    i92 = i22;
                                    i89 = 3;
                                    i91 = -1;
                                    unsafe8 = unsafe2;
                                    i90 = 0;
                                } else {
                                    unsafe2 = unsafe3;
                                    zzfzVar2 = zzfzVar5;
                                    i18 = i18 == true ? 1 : 0;
                                    i14 = iZzi;
                                    unsafe = unsafe2;
                                    i13 = i23;
                                    i10 = i18;
                                    i12 = i22;
                                    zzipVar = zzipVar5;
                                    i5 = i5;
                                }
                                break;
                            default:
                                i89 = 3;
                                if (i16 == 3) {
                                    i95 |= i19;
                                    Object objZzx4 = zzipVar5.zzx(obj, i11);
                                    int i1018 = i11;
                                    iZzl = zzga.zzl(objZzx4, zzipVar5.zzv(i11), bArr, iZzi, i4, (i98 << 3) | 4, zzfzVar);
                                    zzipVar5.zzF(obj, i1018, objZzx4);
                                    i93 = i1018;
                                    unsafe8 = unsafe8;
                                    i96 = i18 == true ? 1 : 0;
                                    i92 = i98;
                                    i91 = -1;
                                    i90 = 0;
                                    i88 = i4;
                                    i5 = i5;
                                } else {
                                    i22 = i98;
                                    Unsafe unsafe10 = unsafe8;
                                    i23 = i11;
                                    zzfzVar2 = zzfzVar5;
                                    unsafe2 = unsafe10;
                                    i14 = iZzi;
                                    unsafe = unsafe2;
                                    i13 = i23;
                                    i10 = i18;
                                    i12 = i22;
                                    zzipVar = zzipVar5;
                                    i5 = i5;
                                }
                                break;
                        }
                    } else {
                        i34 = iZzi;
                        i35 = i98;
                        unsafe4 = unsafe8;
                        i36 = i11;
                        zzfzVar3 = zzfzVar5;
                        i37 = i94;
                        i38 = i95;
                        if (iZzr == 27) {
                            i39 = i37;
                            i40 = i18 == true ? 1 : 0;
                            zzfzVar4 = zzfzVar3;
                            i13 = i36;
                            if (iZzr <= 49) {
                                unsafe = unsafe4;
                                j5 = i17;
                                unsafe7 = zzb;
                                zzhoVarZzd = (zzho) unsafe7.getObject(obj, j3);
                                if (!zzhoVarZzd.zzc()) {
                                    int size4 = zzhoVarZzd.size();
                                    zzhoVarZzd = zzhoVarZzd.zzd(size4 + size4);
                                    unsafe7.putObject(obj, j3, zzhoVarZzd);
                                }
                                zzhoVar = zzhoVarZzd;
                                switch (iZzr) {
                                    case 18:
                                    case C24020c9.f164483J /* 35 */:
                                        unsafe = unsafe;
                                        i51 = i4;
                                        z5 = i40 == true ? 1 : 0;
                                        i52 = i34;
                                        i13 = i13;
                                        zzipVar2 = zzipVar5;
                                        if (i16 == 2) {
                                            int i1019 = zzga.zza;
                                            zzgtVar2 = (zzgt) zzhoVar;
                                            iZzh6 = zzga.zzh(bArr, i52, zzfzVar4);
                                            i55 = zzfzVar4.zza;
                                            i56 = iZzh6 + i55;
                                            if (i56 <= bArr.length) {
                                                throw new zzhr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            zzgtVar2.zzg(zzgtVar2.size() + (i55 / 8));
                                            z6 = z5;
                                            while (iZzh6 < i56) {
                                                zzgtVar2.zzf(Double.longBitsToDouble(zzga.zzn(bArr, iZzh6)));
                                                iZzh6 += 8;
                                                z6 = z6 ? 1 : 0;
                                            }
                                            z7 = z6;
                                            if (iZzh6 == i56) {
                                                throw new zzhr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            iZzl = iZzh6;
                                            i40 = z7 ? 1 : 0;
                                        } else {
                                            i53 = z5 ? 1 : 0;
                                            if (i16 == 1) {
                                                i54 = i52 + 8;
                                                int i1120 = zzga.zza;
                                                zzgtVar = (zzgt) zzhoVar;
                                                zzgtVar.zzf(Double.longBitsToDouble(zzga.zzn(bArr, i52)));
                                                while (true) {
                                                    if (i54 < i51) {
                                                        iZzh5 = zzga.zzh(bArr, i54, zzfzVar4);
                                                        i40 = i53;
                                                        if (i40 == zzfzVar4.zza) {
                                                            zzgtVar.zzf(Double.longBitsToDouble(zzga.zzn(bArr, iZzh5)));
                                                            i54 = iZzh5 + 8;
                                                            i53 = i40 == true ? 1 : 0;
                                                        }
                                                    } else {
                                                        i40 = i53;
                                                    }
                                                }
                                                iZzl = i54;
                                            } else {
                                                i40 = i53 == true ? 1 : 0;
                                                iZzl = i52;
                                            }
                                        }
                                        if (iZzl != i52) {
                                            i96 = i40;
                                            zzipVar5 = zzipVar2;
                                            i93 = i13;
                                            i88 = i51;
                                            zzfzVar5 = zzfzVar4;
                                            i92 = i35;
                                            unsafe8 = unsafe;
                                            i89 = 3;
                                            i91 = -1;
                                            i90 = 0;
                                        } else {
                                            i10 = i40;
                                            i14 = iZzl;
                                            i12 = i35;
                                            zzfz zzfzVar11113 = zzfzVar4;
                                            zzipVar = zzipVar2;
                                            zzfzVar2 = zzfzVar11113;
                                            int i1111112 = i39;
                                            i95 = i38;
                                            i94 = i1111112;
                                        }
                                        break;
                                    case 19:
                                    case 36:
                                        unsafe = unsafe;
                                        i51 = i4;
                                        i57 = i40 == true ? 1 : 0;
                                        i52 = i34;
                                        i13 = i13;
                                        zzipVar2 = zzipVar5;
                                        if (i16 == 2) {
                                            if (i16 == 5) {
                                                iZzk2 = i52 + 4;
                                                int i1121 = zzga.zza;
                                                zzhdVar = (zzhd) zzhoVar;
                                                zzhdVar.zzf(Float.intBitsToFloat(zzga.zzb(bArr, i52)));
                                                while (iZzk2 < i51) {
                                                    iZzh7 = zzga.zzh(bArr, iZzk2, zzfzVar4);
                                                    if (i57 == zzfzVar4.zza) {
                                                        zzhdVar.zzf(Float.intBitsToFloat(zzga.zzb(bArr, iZzh7)));
                                                        iZzk2 = iZzh7 + 4;
                                                    } else {
                                                        iZzl = iZzk2;
                                                    }
                                                }
                                                iZzl = iZzk2;
                                            }
                                            i40 = i57;
                                            iZzl = i52;
                                            if (iZzl != i52) {
                                                i96 = i40;
                                                zzipVar5 = zzipVar2;
                                                i93 = i13;
                                                i88 = i51;
                                                zzfzVar5 = zzfzVar4;
                                                i92 = i35;
                                                unsafe8 = unsafe;
                                                i89 = 3;
                                                i91 = -1;
                                                i90 = 0;
                                            } else {
                                                i10 = i40;
                                                i14 = iZzl;
                                                i12 = i35;
                                                zzfz zzfzVar11114 = zzfzVar4;
                                                zzipVar = zzipVar2;
                                                zzfzVar2 = zzfzVar11114;
                                                int i1111113 = i39;
                                                i95 = i38;
                                                i94 = i1111113;
                                            }
                                        } else {
                                            int i1122 = zzga.zza;
                                            zzhdVar2 = (zzhd) zzhoVar;
                                            iZzh8 = zzga.zzh(bArr, i52, zzfzVar4);
                                            i58 = zzfzVar4.zza;
                                            i59 = iZzh8 + i58;
                                            if (i59 <= bArr.length) {
                                                throw new zzhr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            zzhdVar2.zzg(zzhdVar2.size() + (i58 / 4));
                                            while (iZzh8 < i59) {
                                                zzhdVar2.zzf(Float.intBitsToFloat(zzga.zzb(bArr, iZzh8)));
                                                iZzh8 += 4;
                                            }
                                            if (iZzh8 == i59) {
                                                throw new zzhr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            iZzl = iZzh8;
                                        }
                                        i40 = i57;
                                        if (iZzl != i52) {
                                            i96 = i40;
                                            zzipVar5 = zzipVar2;
                                            i93 = i13;
                                            i88 = i51;
                                            zzfzVar5 = zzfzVar4;
                                            i92 = i35;
                                            unsafe8 = unsafe;
                                            i89 = 3;
                                            i91 = -1;
                                            i90 = 0;
                                        } else {
                                            i10 = i40;
                                            i14 = iZzl;
                                            i12 = i35;
                                            zzfz zzfzVar11115 = zzfzVar4;
                                            zzipVar = zzipVar2;
                                            zzfzVar2 = zzfzVar11115;
                                            int i1111114 = i39;
                                            i95 = i38;
                                            i94 = i1111114;
                                        }
                                        break;
                                    case 20:
                                    case 21:
                                    case 37:
                                    case C24020c9.f164484K /* 38 */:
                                        unsafe = unsafe;
                                        i51 = i4;
                                        i57 = i40 == true ? 1 : 0;
                                        i52 = i34;
                                        i13 = i13;
                                        zzipVar2 = zzipVar5;
                                        if (i16 == 2) {
                                            int i1123 = zzga.zza;
                                            zzibVar2 = (zzib) zzhoVar;
                                            iZzh10 = zzga.zzh(bArr, i52, zzfzVar4);
                                            i60 = zzfzVar4.zza + iZzh10;
                                            while (iZzh10 < i60) {
                                                iZzh10 = zzga.zzk(bArr, iZzh10, zzfzVar4);
                                                zzibVar2.zzf(zzfzVar4.zzb);
                                            }
                                            if (iZzh10 == i60) {
                                                throw new zzhr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            iZzl = iZzh10;
                                            i40 = i57 == true ? 1 : 0;
                                        } else {
                                            if (i16 == 0) {
                                                int i1124 = zzga.zza;
                                                zzibVar = (zzib) zzhoVar;
                                                iZzk2 = zzga.zzk(bArr, i52, zzfzVar4);
                                                zzibVar.zzf(zzfzVar4.zzb);
                                                while (iZzk2 < i51) {
                                                    iZzh9 = zzga.zzh(bArr, iZzk2, zzfzVar4);
                                                    if (i57 == zzfzVar4.zza) {
                                                        iZzk2 = zzga.zzk(bArr, iZzh9, zzfzVar4);
                                                        zzibVar.zzf(zzfzVar4.zzb);
                                                    } else {
                                                        iZzl = iZzk2;
                                                        i40 = i57;
                                                    }
                                                }
                                                iZzl = iZzk2;
                                                i40 = i57;
                                            }
                                            i40 = i57;
                                            iZzl = i52;
                                        }
                                        if (iZzl != i52) {
                                            i96 = i40;
                                            zzipVar5 = zzipVar2;
                                            i93 = i13;
                                            i88 = i51;
                                            zzfzVar5 = zzfzVar4;
                                            i92 = i35;
                                            unsafe8 = unsafe;
                                            i89 = 3;
                                            i91 = -1;
                                            i90 = 0;
                                        } else {
                                            i10 = i40;
                                            i14 = iZzl;
                                            i12 = i35;
                                            zzfz zzfzVar11116 = zzfzVar4;
                                            zzipVar = zzipVar2;
                                            zzfzVar2 = zzfzVar11116;
                                            int i1111115 = i39;
                                            i95 = i38;
                                            i94 = i1111115;
                                        }
                                        break;
                                    case 22:
                                    case 29:
                                    case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                                    case 43:
                                        unsafe = unsafe;
                                        i51 = i4;
                                        zzipVar4 = zzipVar5;
                                        i61 = i40 == true ? 1 : 0;
                                        i52 = i34;
                                        i13 = i13;
                                        if (i16 == 2) {
                                            if (i16 == 0) {
                                                zzipVar2 = zzipVar4;
                                                int iZzj3 = zzga.zzj(i61 == true ? 1 : 0, bArr, i52, i4, zzhoVar, zzfzVar);
                                                i40 = i61 == true ? 1 : 0;
                                                iZzl = iZzj3;
                                                if (iZzl != i52) {
                                                    i96 = i40;
                                                    zzipVar5 = zzipVar2;
                                                    i93 = i13;
                                                    i88 = i51;
                                                    zzfzVar5 = zzfzVar4;
                                                    i92 = i35;
                                                    unsafe8 = unsafe;
                                                    i89 = 3;
                                                    i91 = -1;
                                                    i90 = 0;
                                                } else {
                                                    i10 = i40;
                                                    i14 = iZzl;
                                                    i12 = i35;
                                                    zzfz zzfzVar11117 = zzfzVar4;
                                                    zzipVar = zzipVar2;
                                                    zzfzVar2 = zzfzVar11117;
                                                    int i1111116 = i39;
                                                    i95 = i38;
                                                    i94 = i1111116;
                                                }
                                            }
                                            zzipVar2 = zzipVar4;
                                            i40 = i61;
                                            iZzl = i52;
                                            if (iZzl != i52) {
                                                i96 = i40;
                                                zzipVar5 = zzipVar2;
                                                i93 = i13;
                                                i88 = i51;
                                                zzfzVar5 = zzfzVar4;
                                                i92 = i35;
                                                unsafe8 = unsafe;
                                                i89 = 3;
                                                i91 = -1;
                                                i90 = 0;
                                            } else {
                                                i10 = i40;
                                                i14 = iZzl;
                                                i12 = i35;
                                                zzfz zzfzVar11118 = zzfzVar4;
                                                zzipVar = zzipVar2;
                                                zzfzVar2 = zzfzVar11118;
                                                int i1111117 = i39;
                                                i95 = i38;
                                                i94 = i1111117;
                                            }
                                            break;
                                        } else {
                                            iZzl = zzga.zzf(bArr, i52, zzhoVar, zzfzVar4);
                                            zzipVar2 = zzipVar4;
                                            i40 = i61;
                                            if (iZzl != i52) {
                                                i96 = i40;
                                                zzipVar5 = zzipVar2;
                                                i93 = i13;
                                                i88 = i51;
                                                zzfzVar5 = zzfzVar4;
                                                i92 = i35;
                                                unsafe8 = unsafe;
                                                i89 = 3;
                                                i91 = -1;
                                                i90 = 0;
                                            } else {
                                                i10 = i40;
                                                i14 = iZzl;
                                                i12 = i35;
                                                zzfz zzfzVar11119 = zzfzVar4;
                                                zzipVar = zzipVar2;
                                                zzfzVar2 = zzfzVar11119;
                                                int i1111118 = i39;
                                                i95 = i38;
                                                i94 = i1111118;
                                            }
                                        }
                                        break;
                                    case 23:
                                    case 32:
                                    case 40:
                                    case 46:
                                        unsafe = unsafe;
                                        i51 = i4;
                                        zzipVar4 = zzipVar5;
                                        i61 = i40 == true ? 1 : 0;
                                        i52 = i34;
                                        i13 = i13;
                                        if (i16 == 2) {
                                            if (i16 == 1) {
                                                i62 = i52 + 8;
                                                int i1219 = zzga.zza;
                                                zzibVar3 = (zzib) zzhoVar;
                                                zzibVar3.zzf(zzga.zzn(bArr, i52));
                                                while (i62 < i51) {
                                                    iZzh11 = zzga.zzh(bArr, i62, zzfzVar4);
                                                    if (i61 == zzfzVar4.zza) {
                                                        iZzl = i62;
                                                        zzipVar2 = zzipVar4;
                                                        i40 = i61;
                                                        if (iZzl != i52) {
                                                            i96 = i40;
                                                            zzipVar5 = zzipVar2;
                                                            i93 = i13;
                                                            i88 = i51;
                                                            zzfzVar5 = zzfzVar4;
                                                            i92 = i35;
                                                            unsafe8 = unsafe;
                                                            i89 = 3;
                                                            i91 = -1;
                                                            i90 = 0;
                                                        } else {
                                                            i10 = i40;
                                                            i14 = iZzl;
                                                            i12 = i35;
                                                            zzfz zzfzVar111110 = zzfzVar4;
                                                            zzipVar = zzipVar2;
                                                            zzfzVar2 = zzfzVar111110;
                                                            int i1111119 = i39;
                                                            i95 = i38;
                                                            i94 = i1111119;
                                                        }
                                                    } else {
                                                        zzibVar3.zzf(zzga.zzn(bArr, iZzh11));
                                                        i62 = iZzh11 + 8;
                                                    }
                                                    break;
                                                }
                                                iZzl = i62;
                                                zzipVar2 = zzipVar4;
                                                i40 = i61;
                                                if (iZzl != i52) {
                                                    i96 = i40;
                                                    zzipVar5 = zzipVar2;
                                                    i93 = i13;
                                                    i88 = i51;
                                                    zzfzVar5 = zzfzVar4;
                                                    i92 = i35;
                                                    unsafe8 = unsafe;
                                                    i89 = 3;
                                                    i91 = -1;
                                                    i90 = 0;
                                                } else {
                                                    i10 = i40;
                                                    i14 = iZzl;
                                                    i12 = i35;
                                                    zzfz zzfzVar111111 = zzfzVar4;
                                                    zzipVar = zzipVar2;
                                                    zzfzVar2 = zzfzVar111111;
                                                    int i11111110 = i39;
                                                    i95 = i38;
                                                    i94 = i11111110;
                                                }
                                            }
                                            zzipVar2 = zzipVar4;
                                            i40 = i61;
                                            iZzl = i52;
                                            if (iZzl != i52) {
                                                i96 = i40;
                                                zzipVar5 = zzipVar2;
                                                i93 = i13;
                                                i88 = i51;
                                                zzfzVar5 = zzfzVar4;
                                                i92 = i35;
                                                unsafe8 = unsafe;
                                                i89 = 3;
                                                i91 = -1;
                                                i90 = 0;
                                            } else {
                                                i10 = i40;
                                                i14 = iZzl;
                                                i12 = i35;
                                                zzfz zzfzVar111112 = zzfzVar4;
                                                zzipVar = zzipVar2;
                                                zzfzVar2 = zzfzVar111112;
                                                int i11111111 = i39;
                                                i95 = i38;
                                                i94 = i11111111;
                                            }
                                            break;
                                        } else {
                                            int i1220 = zzga.zza;
                                            zzibVar4 = (zzib) zzhoVar;
                                            iZzh12 = zzga.zzh(bArr, i52, zzfzVar4);
                                            i63 = zzfzVar4.zza;
                                            i64 = iZzh12 + i63;
                                            if (i64 <= bArr.length) {
                                                throw new zzhr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            zzibVar4.zzg(zzibVar4.size() + (i63 / 8));
                                            while (iZzh12 < i64) {
                                                zzibVar4.zzf(zzga.zzn(bArr, iZzh12));
                                                iZzh12 += 8;
                                            }
                                            if (iZzh12 != i64) {
                                                throw new zzhr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            iZzl = iZzh12;
                                            zzipVar2 = zzipVar4;
                                            i40 = i61;
                                            if (iZzl != i52) {
                                                i96 = i40;
                                                zzipVar5 = zzipVar2;
                                                i93 = i13;
                                                i88 = i51;
                                                zzfzVar5 = zzfzVar4;
                                                i92 = i35;
                                                unsafe8 = unsafe;
                                                i89 = 3;
                                                i91 = -1;
                                                i90 = 0;
                                            } else {
                                                i10 = i40;
                                                i14 = iZzl;
                                                i12 = i35;
                                                zzfz zzfzVar111113 = zzfzVar4;
                                                zzipVar = zzipVar2;
                                                zzfzVar2 = zzfzVar111113;
                                                int i11111112 = i39;
                                                i95 = i38;
                                                i94 = i11111112;
                                            }
                                        }
                                        break;
                                    case 24:
                                    case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                                    case 41:
                                    case 45:
                                        unsafe = unsafe;
                                        i51 = i4;
                                        zzipVar4 = zzipVar5;
                                        i61 = i40 == true ? 1 : 0;
                                        i52 = i34;
                                        i13 = i13;
                                        if (i16 == 2) {
                                            if (i16 == 5) {
                                                iZzh12 = i52 + 4;
                                                int i1221 = zzga.zza;
                                                zzhlVar = (zzhl) zzhoVar;
                                                zzhlVar.zzg(zzga.zzb(bArr, i52));
                                                while (iZzh12 < i51) {
                                                    iZzh13 = zzga.zzh(bArr, iZzh12, zzfzVar4);
                                                    if (i61 == zzfzVar4.zza) {
                                                        zzhlVar.zzg(zzga.zzb(bArr, iZzh13));
                                                        iZzh12 = iZzh13 + 4;
                                                    }
                                                }
                                            }
                                            zzipVar2 = zzipVar4;
                                            i40 = i61;
                                            iZzl = i52;
                                            if (iZzl != i52) {
                                                i96 = i40;
                                                zzipVar5 = zzipVar2;
                                                i93 = i13;
                                                i88 = i51;
                                                zzfzVar5 = zzfzVar4;
                                                i92 = i35;
                                                unsafe8 = unsafe;
                                                i89 = 3;
                                                i91 = -1;
                                                i90 = 0;
                                            } else {
                                                i10 = i40;
                                                i14 = iZzl;
                                                i12 = i35;
                                                zzfz zzfzVar111114 = zzfzVar4;
                                                zzipVar = zzipVar2;
                                                zzfzVar2 = zzfzVar111114;
                                                int i11111113 = i39;
                                                i95 = i38;
                                                i94 = i11111113;
                                            }
                                        } else {
                                            int i1222 = zzga.zza;
                                            zzhlVar2 = (zzhl) zzhoVar;
                                            iZzh12 = zzga.zzh(bArr, i52, zzfzVar4);
                                            i65 = zzfzVar4.zza;
                                            i66 = iZzh12 + i65;
                                            if (i66 <= bArr.length) {
                                                throw new zzhr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            zzhlVar2.zzh(zzhlVar2.size() + (i65 / 4));
                                            while (iZzh12 < i66) {
                                                zzhlVar2.zzg(zzga.zzb(bArr, iZzh12));
                                                iZzh12 += 4;
                                            }
                                            if (iZzh12 != i66) {
                                                throw new zzhr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        iZzl = iZzh12;
                                        zzipVar2 = zzipVar4;
                                        i40 = i61;
                                        if (iZzl != i52) {
                                            i96 = i40;
                                            zzipVar5 = zzipVar2;
                                            i93 = i13;
                                            i88 = i51;
                                            zzfzVar5 = zzfzVar4;
                                            i92 = i35;
                                            unsafe8 = unsafe;
                                            i89 = 3;
                                            i91 = -1;
                                            i90 = 0;
                                        } else {
                                            i10 = i40;
                                            i14 = iZzl;
                                            i12 = i35;
                                            zzfz zzfzVar111115 = zzfzVar4;
                                            zzipVar = zzipVar2;
                                            zzfzVar2 = zzfzVar111115;
                                            int i11111114 = i39;
                                            i95 = i38;
                                            i94 = i11111114;
                                        }
                                        break;
                                    case 25:
                                    case 42:
                                        unsafe = unsafe;
                                        i51 = i4;
                                        zzipVar4 = zzipVar5;
                                        i61 = i40 == true ? 1 : 0;
                                        i52 = i34;
                                        i13 = i13;
                                        if (i16 == 2) {
                                            if (i16 == 0) {
                                                int i1223 = zzga.zza;
                                                zzgbVar = (zzgb) zzhoVar;
                                                iZzk3 = zzga.zzk(bArr, i52, zzfzVar4);
                                                if (zzfzVar4.zzb != 0) {
                                                    z8 = true;
                                                } else {
                                                    z8 = false;
                                                }
                                                zzgbVar.zze(z8);
                                                while (iZzk3 < i51) {
                                                    iZzh14 = zzga.zzh(bArr, iZzk3, zzfzVar4);
                                                    if (i61 == zzfzVar4.zza) {
                                                        iZzk3 = zzga.zzk(bArr, iZzh14, zzfzVar4);
                                                        if (zzfzVar4.zzb != 0) {
                                                            z9 = true;
                                                        } else {
                                                            z9 = false;
                                                        }
                                                        zzgbVar.zze(z9);
                                                    } else {
                                                        iZzl = iZzk3;
                                                    }
                                                }
                                                iZzl = iZzk3;
                                            }
                                            zzipVar2 = zzipVar4;
                                            i40 = i61;
                                            iZzl = i52;
                                            if (iZzl != i52) {
                                                i96 = i40;
                                                zzipVar5 = zzipVar2;
                                                i93 = i13;
                                                i88 = i51;
                                                zzfzVar5 = zzfzVar4;
                                                i92 = i35;
                                                unsafe8 = unsafe;
                                                i89 = 3;
                                                i91 = -1;
                                                i90 = 0;
                                            } else {
                                                i10 = i40;
                                                i14 = iZzl;
                                                i12 = i35;
                                                zzfz zzfzVar111116 = zzfzVar4;
                                                zzipVar = zzipVar2;
                                                zzfzVar2 = zzfzVar111116;
                                                int i11111115 = i39;
                                                i95 = i38;
                                                i94 = i11111115;
                                            }
                                        } else {
                                            int i1224 = zzga.zza;
                                            zzgbVar2 = (zzgb) zzhoVar;
                                            iZzh12 = zzga.zzh(bArr, i52, zzfzVar4);
                                            i67 = zzfzVar4.zza + iZzh12;
                                            while (iZzh12 < i67) {
                                                iZzh12 = zzga.zzk(bArr, iZzh12, zzfzVar4);
                                                if (zzfzVar4.zzb != 0) {
                                                    z10 = true;
                                                } else {
                                                    z10 = false;
                                                }
                                                zzgbVar2.zze(z10);
                                            }
                                            if (iZzh12 != i67) {
                                                throw new zzhr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            iZzl = iZzh12;
                                        }
                                        zzipVar2 = zzipVar4;
                                        i40 = i61;
                                        if (iZzl != i52) {
                                            i96 = i40;
                                            zzipVar5 = zzipVar2;
                                            i93 = i13;
                                            i88 = i51;
                                            zzfzVar5 = zzfzVar4;
                                            i92 = i35;
                                            unsafe8 = unsafe;
                                            i89 = 3;
                                            i91 = -1;
                                            i90 = 0;
                                        } else {
                                            i10 = i40;
                                            i14 = iZzl;
                                            i12 = i35;
                                            zzfz zzfzVar111117 = zzfzVar4;
                                            zzipVar = zzipVar2;
                                            zzfzVar2 = zzfzVar111117;
                                            int i11111116 = i39;
                                            i95 = i38;
                                            i94 = i11111116;
                                        }
                                        break;
                                    case 26:
                                        unsafe = unsafe;
                                        zzipVar4 = zzipVar5;
                                        i61 = i40 == true ? 1 : 0;
                                        i35 = i35;
                                        i13 = i13;
                                        if (i16 == 2) {
                                            if ((536870912 & j5) == 0) {
                                                i52 = i34;
                                                iZzl = zzga.zzh(bArr, i52, zzfzVar4);
                                                i72 = zzfzVar4.zza;
                                                if (i72 >= 0) {
                                                    throw new zzhr("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                }
                                                if (i72 == 0) {
                                                    Object obj4 = "";
                                                    zzhoVar.add(obj4);
                                                    obj2 = obj4;
                                                } else {
                                                    obj2 = r3;
                                                    zzhoVar.add(new String(bArr, iZzl, i72, zzhp.zza));
                                                    iZzl += i72;
                                                }
                                                i51 = i4;
                                                while (iZzl < i51) {
                                                    iZzh17 = zzga.zzh(bArr, iZzl, zzfzVar4);
                                                    if (i61 == zzfzVar4.zza) {
                                                        iZzl = zzga.zzh(bArr, iZzh17, zzfzVar4);
                                                        i73 = zzfzVar4.zza;
                                                        if (i73 >= 0) {
                                                            throw new zzhr("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        }
                                                        if (i73 == 0) {
                                                            zzhoVar.add(obj2);
                                                        } else {
                                                            zzhoVar.add(new String(bArr, iZzl, i73, zzhp.zza));
                                                            iZzl += i73;
                                                        }
                                                    } else {
                                                        i35 = i35;
                                                    }
                                                }
                                                i35 = i35;
                                            } else {
                                                i51 = i4;
                                                i52 = i34;
                                                iZzh15 = zzga.zzh(bArr, i52, zzfzVar4);
                                                i68 = zzfzVar4.zza;
                                                if (i68 >= 0) {
                                                    throw new zzhr("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                }
                                                if (i68 == 0) {
                                                    zzhoVar.add(r3);
                                                } else {
                                                    i69 = iZzh15 + i68;
                                                    if (zzjt.zzd(bArr, iZzh15, i69)) {
                                                        throw new zzhr(str);
                                                    }
                                                    zzhoVar.add(new String(bArr, iZzh15, i68, zzhp.zza));
                                                    iZzh15 = i69;
                                                }
                                                while (iZzh15 < i51) {
                                                    iZzh16 = zzga.zzh(bArr, iZzh15, zzfzVar4);
                                                    if (i61 == zzfzVar4.zza) {
                                                        iZzh15 = zzga.zzh(bArr, iZzh16, zzfzVar4);
                                                        i70 = zzfzVar4.zza;
                                                        if (i70 >= 0) {
                                                            throw new zzhr("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        }
                                                        if (i70 == 0) {
                                                            zzhoVar.add(r3);
                                                        } else {
                                                            i71 = iZzh15 + i70;
                                                            if (zzjt.zzd(bArr, iZzh15, i71)) {
                                                                throw new zzhr(str);
                                                            }
                                                            zzhoVar.add(new String(bArr, iZzh15, i70, zzhp.zza));
                                                            iZzh15 = i71;
                                                        }
                                                    } else {
                                                        iZzl = iZzh15;
                                                    }
                                                }
                                                iZzl = iZzh15;
                                            }
                                            zzipVar2 = zzipVar4;
                                            i40 = i61;
                                            if (iZzl != i52) {
                                                i96 = i40;
                                                zzipVar5 = zzipVar2;
                                                i93 = i13;
                                                i88 = i51;
                                                zzfzVar5 = zzfzVar4;
                                                i92 = i35;
                                                unsafe8 = unsafe;
                                                i89 = 3;
                                                i91 = -1;
                                                i90 = 0;
                                            } else {
                                                i10 = i40;
                                                i14 = iZzl;
                                                i12 = i35;
                                                zzfz zzfzVar111118 = zzfzVar4;
                                                zzipVar = zzipVar2;
                                                zzfzVar2 = zzfzVar111118;
                                                int i11111117 = i39;
                                                i95 = i38;
                                                i94 = i11111117;
                                            }
                                        } else {
                                            i51 = i4;
                                            i52 = i34;
                                            i35 = i35;
                                            zzipVar2 = zzipVar4;
                                            i40 = i61;
                                            iZzl = i52;
                                            if (iZzl != i52) {
                                                i96 = i40;
                                                zzipVar5 = zzipVar2;
                                                i93 = i13;
                                                i88 = i51;
                                                zzfzVar5 = zzfzVar4;
                                                i92 = i35;
                                                unsafe8 = unsafe;
                                                i89 = 3;
                                                i91 = -1;
                                                i90 = 0;
                                            } else {
                                                i10 = i40;
                                                i14 = iZzl;
                                                i12 = i35;
                                                zzfz zzfzVar111119 = zzfzVar4;
                                                zzipVar = zzipVar2;
                                                zzfzVar2 = zzfzVar111119;
                                                int i11111118 = i39;
                                                i95 = i38;
                                                i94 = i11111118;
                                            }
                                        }
                                        break;
                                    case 27:
                                        if (i16 == 2) {
                                            i51 = i4;
                                            unsafe = unsafe;
                                            iZzl = zzga.zze(zzv(i13), i40 == true ? 1 : 0, bArr, i34, i51, zzhoVar, zzfzVar);
                                            i35 = i35;
                                            i13 = i13;
                                            zzfzVar4 = zzfzVar4;
                                            zzipVar2 = this;
                                            i40 = i40 == true ? 1 : 0;
                                            i52 = i34;
                                            if (iZzl != i52) {
                                                i96 = i40;
                                                zzipVar5 = zzipVar2;
                                                i93 = i13;
                                                i88 = i51;
                                                zzfzVar5 = zzfzVar4;
                                                i92 = i35;
                                                unsafe8 = unsafe;
                                                i89 = 3;
                                                i91 = -1;
                                                i90 = 0;
                                            } else {
                                                i10 = i40;
                                                i14 = iZzl;
                                                i12 = i35;
                                                zzfz zzfzVar1111110 = zzfzVar4;
                                                zzipVar = zzipVar2;
                                                zzfzVar2 = zzfzVar1111110;
                                                int i11111119 = i39;
                                                i95 = i38;
                                                i94 = i11111119;
                                            }
                                        } else {
                                            unsafe = unsafe;
                                            i35 = i35;
                                            i40 = i40 == true ? 1 : 0;
                                            i52 = i34;
                                            i51 = i4;
                                            i13 = i13;
                                            zzipVar2 = this;
                                            iZzl = i52;
                                            if (iZzl != i52) {
                                                i96 = i40;
                                                zzipVar5 = zzipVar2;
                                                i93 = i13;
                                                i88 = i51;
                                                zzfzVar5 = zzfzVar4;
                                                i92 = i35;
                                                unsafe8 = unsafe;
                                                i89 = 3;
                                                i91 = -1;
                                                i90 = 0;
                                            } else {
                                                i10 = i40;
                                                i14 = iZzl;
                                                i12 = i35;
                                                zzfz zzfzVar1111111 = zzfzVar4;
                                                zzipVar = zzipVar2;
                                                zzfzVar2 = zzfzVar1111111;
                                                int i111111110 = i39;
                                                i95 = i38;
                                                i94 = i111111110;
                                            }
                                        }
                                        break;
                                    case Service.MONITORING_FIELD_NUMBER /* 28 */:
                                        i74 = i4;
                                        i75 = i34;
                                        if (i16 == 2) {
                                            iZzh18 = zzga.zzh(bArr, i75, zzfzVar4);
                                            i76 = zzfzVar4.zza;
                                            if (i76 >= 0) {
                                                throw new zzhr("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                            if (i76 <= bArr.length - iZzh18) {
                                                throw new zzhr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            if (i76 == 0) {
                                                zzhoVar.add(zzgk.zzb);
                                            } else {
                                                zzhoVar.add(zzgk.zzj(bArr, iZzh18, i76));
                                                iZzh18 += i76;
                                            }
                                            while (iZzh18 < i74) {
                                                iZzh19 = zzga.zzh(bArr, iZzh18, zzfzVar4);
                                                if (i40 == zzfzVar4.zza) {
                                                    i35 = i35;
                                                    iZzl = iZzh18;
                                                    zzipVar2 = this;
                                                    int i12110 = i74;
                                                    i52 = i75;
                                                    i51 = i12110;
                                                    if (iZzl != i52) {
                                                        i96 = i40;
                                                        zzipVar5 = zzipVar2;
                                                        i93 = i13;
                                                        i88 = i51;
                                                        zzfzVar5 = zzfzVar4;
                                                        i92 = i35;
                                                        unsafe8 = unsafe;
                                                        i89 = 3;
                                                        i91 = -1;
                                                        i90 = 0;
                                                    } else {
                                                        i10 = i40;
                                                        i14 = iZzl;
                                                        i12 = i35;
                                                        zzfz zzfzVar1111112 = zzfzVar4;
                                                        zzipVar = zzipVar2;
                                                        zzfzVar2 = zzfzVar1111112;
                                                        int i111111111 = i39;
                                                        i95 = i38;
                                                        i94 = i111111111;
                                                    }
                                                    break;
                                                } else {
                                                    iZzh18 = zzga.zzh(bArr, iZzh19, zzfzVar4);
                                                    i77 = zzfzVar4.zza;
                                                    if (i77 >= 0) {
                                                        throw new zzhr("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    }
                                                    if (i77 <= bArr.length - iZzh18) {
                                                        throw new zzhr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                    }
                                                    if (i77 == 0) {
                                                        zzhoVar.add(zzgk.zzb);
                                                    } else {
                                                        zzhoVar.add(zzgk.zzj(bArr, iZzh18, i77));
                                                        iZzh18 += i77;
                                                    }
                                                }
                                            }
                                            i35 = i35;
                                            iZzl = iZzh18;
                                            zzipVar2 = this;
                                            int i12111 = i74;
                                            i52 = i75;
                                            i51 = i12111;
                                            if (iZzl != i52) {
                                                i96 = i40;
                                                zzipVar5 = zzipVar2;
                                                i93 = i13;
                                                i88 = i51;
                                                zzfzVar5 = zzfzVar4;
                                                i92 = i35;
                                                unsafe8 = unsafe;
                                                i89 = 3;
                                                i91 = -1;
                                                i90 = 0;
                                            } else {
                                                i10 = i40;
                                                i14 = iZzl;
                                                i12 = i35;
                                                zzfz zzfzVar1111113 = zzfzVar4;
                                                zzipVar = zzipVar2;
                                                zzfzVar2 = zzfzVar1111113;
                                                int i111111112 = i39;
                                                i95 = i38;
                                                i94 = i111111112;
                                            }
                                        } else {
                                            i35 = i35;
                                            zzipVar2 = this;
                                            int i12112 = i74;
                                            i52 = i75;
                                            i51 = i12112;
                                            iZzl = i52;
                                            if (iZzl != i52) {
                                                i96 = i40;
                                                zzipVar5 = zzipVar2;
                                                i93 = i13;
                                                i88 = i51;
                                                zzfzVar5 = zzfzVar4;
                                                i92 = i35;
                                                unsafe8 = unsafe;
                                                i89 = 3;
                                                i91 = -1;
                                                i90 = 0;
                                            } else {
                                                i10 = i40;
                                                i14 = iZzl;
                                                i12 = i35;
                                                zzfz zzfzVar1111114 = zzfzVar4;
                                                zzipVar = zzipVar2;
                                                zzfzVar2 = zzfzVar1111114;
                                                int i111111113 = i39;
                                                i95 = i38;
                                                i94 = i111111113;
                                            }
                                        }
                                        break;
                                    case 30:
                                    case 44:
                                        i74 = i4;
                                        i75 = i34;
                                        if (i16 == 2) {
                                            iZzj = zzga.zzf(bArr, i75, zzhoVar, zzfzVar4);
                                        } else if (i16 == 0) {
                                            zzipVar2 = this;
                                            int i12113 = i74;
                                            i52 = i75;
                                            i51 = i12113;
                                            iZzl = i52;
                                            if (iZzl != i52) {
                                                i96 = i40;
                                                zzipVar5 = zzipVar2;
                                                i93 = i13;
                                                i88 = i51;
                                                zzfzVar5 = zzfzVar4;
                                                i92 = i35;
                                                unsafe8 = unsafe;
                                                i89 = 3;
                                                i91 = -1;
                                                i90 = 0;
                                            } else {
                                                i10 = i40;
                                                i14 = iZzl;
                                                i12 = i35;
                                                zzfz zzfzVar1111115 = zzfzVar4;
                                                zzipVar = zzipVar2;
                                                zzfzVar2 = zzfzVar1111115;
                                                int i111111114 = i39;
                                                i95 = i38;
                                                i94 = i111111114;
                                            }
                                        } else {
                                            iZzj = zzga.zzj(i40 == true ? 1 : 0, bArr, i75, i4, zzhoVar, zzfzVar);
                                        }
                                        zzhmVarZzu2 = zzipVar5.zzu(i13);
                                        zzjjVar = zzipVar5.zzl;
                                        int i1310 = zziz.zza;
                                        if (zzhmVarZzu2 != null) {
                                            i78 = iZzj;
                                            i79 = i35;
                                        } else if (zzhoVar instanceof RandomAccess) {
                                            size = zzhoVar.size();
                                            objZzn2 = null;
                                            i80 = 0;
                                            i81 = 0;
                                            while (i80 < size) {
                                                int i1311 = iZzj;
                                                num = (Integer) zzhoVar.get(i80);
                                                iIntValue2 = num.intValue();
                                                if (zzhmVarZzu2.zza(iIntValue2)) {
                                                    if (i80 != i81) {
                                                        zzhoVar.set(i81, num);
                                                    }
                                                    i81++;
                                                    i82 = i35;
                                                } else {
                                                    i82 = i35;
                                                    objZzn2 = zziz.zzn(obj, i82, iIntValue2, objZzn2, zzjjVar);
                                                }
                                                i80++;
                                                i35 = i82;
                                                iZzj = i1311;
                                            }
                                            i78 = iZzj;
                                            i79 = i35;
                                            if (i81 != size) {
                                                zzhoVar.subList(i81, size).clear();
                                            }
                                        } else {
                                            i78 = iZzj;
                                            i79 = i35;
                                            it = zzhoVar.iterator();
                                            objZzn = null;
                                            while (it.hasNext()) {
                                                iIntValue = ((Integer) it.next()).intValue();
                                                if (!zzhmVarZzu2.zza(iIntValue)) {
                                                    objZzn = zziz.zzn(obj, i79, iIntValue, objZzn, zzjjVar);
                                                    it.remove();
                                                }
                                            }
                                        }
                                        i35 = i79;
                                        iZzl = i78;
                                        zzipVar2 = this;
                                        int i12114 = i74;
                                        i52 = i75;
                                        i51 = i12114;
                                        if (iZzl != i52) {
                                            i96 = i40;
                                            zzipVar5 = zzipVar2;
                                            i93 = i13;
                                            i88 = i51;
                                            zzfzVar5 = zzfzVar4;
                                            i92 = i35;
                                            unsafe8 = unsafe;
                                            i89 = 3;
                                            i91 = -1;
                                            i90 = 0;
                                        } else {
                                            i10 = i40;
                                            i14 = iZzl;
                                            i12 = i35;
                                            zzfz zzfzVar1111116 = zzfzVar4;
                                            zzipVar = zzipVar2;
                                            zzfzVar2 = zzfzVar1111116;
                                            int i111111115 = i39;
                                            i95 = i38;
                                            i94 = i111111115;
                                        }
                                        break;
                                    case 33:
                                    case 47:
                                        i74 = i4;
                                        i75 = i34;
                                        if (i16 == 2) {
                                            if (i16 == 0) {
                                                int i1312 = zzga.zza;
                                                zzhlVar3 = (zzhl) zzhoVar;
                                                iZzh20 = zzga.zzh(bArr, i75, zzfzVar4);
                                                zzhlVar3.zzg(zzgn.zzb(zzfzVar4.zza));
                                                while (iZzh20 < i74) {
                                                    iZzh21 = zzga.zzh(bArr, iZzh20, zzfzVar4);
                                                    if (i40 == zzfzVar4.zza) {
                                                        iZzl = iZzh20;
                                                        i40 = i40 == true ? 1 : 0;
                                                        zzipVar2 = zzipVar5;
                                                        int i12115 = i74;
                                                        i52 = i75;
                                                        i51 = i12115;
                                                        if (iZzl != i52) {
                                                            i96 = i40;
                                                            zzipVar5 = zzipVar2;
                                                            i93 = i13;
                                                            i88 = i51;
                                                            zzfzVar5 = zzfzVar4;
                                                            i92 = i35;
                                                            unsafe8 = unsafe;
                                                            i89 = 3;
                                                            i91 = -1;
                                                            i90 = 0;
                                                        } else {
                                                            i10 = i40;
                                                            i14 = iZzl;
                                                            i12 = i35;
                                                            zzfz zzfzVar1111117 = zzfzVar4;
                                                            zzipVar = zzipVar2;
                                                            zzfzVar2 = zzfzVar1111117;
                                                            int i111111116 = i39;
                                                            i95 = i38;
                                                            i94 = i111111116;
                                                        }
                                                    } else {
                                                        iZzh20 = zzga.zzh(bArr, iZzh21, zzfzVar4);
                                                        zzhlVar3.zzg(zzgn.zzb(zzfzVar4.zza));
                                                    }
                                                    break;
                                                }
                                                iZzl = iZzh20;
                                                i40 = i40 == true ? 1 : 0;
                                                zzipVar2 = zzipVar5;
                                                int i12116 = i74;
                                                i52 = i75;
                                                i51 = i12116;
                                                if (iZzl != i52) {
                                                    i96 = i40;
                                                    zzipVar5 = zzipVar2;
                                                    i93 = i13;
                                                    i88 = i51;
                                                    zzfzVar5 = zzfzVar4;
                                                    i92 = i35;
                                                    unsafe8 = unsafe;
                                                    i89 = 3;
                                                    i91 = -1;
                                                    i90 = 0;
                                                } else {
                                                    i10 = i40;
                                                    i14 = iZzl;
                                                    i12 = i35;
                                                    zzfz zzfzVar1111118 = zzfzVar4;
                                                    zzipVar = zzipVar2;
                                                    zzfzVar2 = zzfzVar1111118;
                                                    int i111111117 = i39;
                                                    i95 = i38;
                                                    i94 = i111111117;
                                                }
                                            }
                                            unsafe = unsafe;
                                            zzipVar2 = zzipVar5;
                                            int i12117 = i74;
                                            i52 = i75;
                                            i51 = i12117;
                                            iZzl = i52;
                                            if (iZzl != i52) {
                                                i96 = i40;
                                                zzipVar5 = zzipVar2;
                                                i93 = i13;
                                                i88 = i51;
                                                zzfzVar5 = zzfzVar4;
                                                i92 = i35;
                                                unsafe8 = unsafe;
                                                i89 = 3;
                                                i91 = -1;
                                                i90 = 0;
                                            } else {
                                                i10 = i40;
                                                i14 = iZzl;
                                                i12 = i35;
                                                zzfz zzfzVar1111119 = zzfzVar4;
                                                zzipVar = zzipVar2;
                                                zzfzVar2 = zzfzVar1111119;
                                                int i111111118 = i39;
                                                i95 = i38;
                                                i94 = i111111118;
                                            }
                                            break;
                                        } else {
                                            int i1313 = zzga.zza;
                                            zzhlVar4 = (zzhl) zzhoVar;
                                            iZzh22 = zzga.zzh(bArr, i75, zzfzVar4);
                                            i83 = zzfzVar4.zza + iZzh22;
                                            while (iZzh22 < i83) {
                                                iZzh22 = zzga.zzh(bArr, iZzh22, zzfzVar4);
                                                zzhlVar4.zzg(zzgn.zzb(zzfzVar4.zza));
                                            }
                                            if (iZzh22 != i83) {
                                                throw new zzhr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            iZzl = iZzh22;
                                            i40 = i40 == true ? 1 : 0;
                                            zzipVar2 = zzipVar5;
                                            int i12118 = i74;
                                            i52 = i75;
                                            i51 = i12118;
                                            if (iZzl != i52) {
                                                i96 = i40;
                                                zzipVar5 = zzipVar2;
                                                i93 = i13;
                                                i88 = i51;
                                                zzfzVar5 = zzfzVar4;
                                                i92 = i35;
                                                unsafe8 = unsafe;
                                                i89 = 3;
                                                i91 = -1;
                                                i90 = 0;
                                            } else {
                                                i10 = i40;
                                                i14 = iZzl;
                                                i12 = i35;
                                                zzfz zzfzVar11111110 = zzfzVar4;
                                                zzipVar = zzipVar2;
                                                zzfzVar2 = zzfzVar11111110;
                                                int i111111119 = i39;
                                                i95 = i38;
                                                i94 = i111111119;
                                            }
                                        }
                                        break;
                                    case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                                    case 48:
                                        i74 = i4;
                                        if (i16 == 2) {
                                            i75 = i34;
                                            if (i16 == 0) {
                                                int i1314 = zzga.zza;
                                                zzibVar5 = (zzib) zzhoVar;
                                                iZzh20 = zzga.zzk(bArr, i75, zzfzVar4);
                                                zzibVar5.zzf(zzgn.zzc(zzfzVar4.zzb));
                                                while (iZzh20 < i74) {
                                                    iZzh23 = zzga.zzh(bArr, iZzh20, zzfzVar4);
                                                    if (i40 == zzfzVar4.zza) {
                                                        iZzl = iZzh20;
                                                        i40 = i40 == true ? 1 : 0;
                                                        zzipVar2 = zzipVar5;
                                                        int i12119 = i74;
                                                        i52 = i75;
                                                        i51 = i12119;
                                                        if (iZzl != i52) {
                                                            i96 = i40;
                                                            zzipVar5 = zzipVar2;
                                                            i93 = i13;
                                                            i88 = i51;
                                                            zzfzVar5 = zzfzVar4;
                                                            i92 = i35;
                                                            unsafe8 = unsafe;
                                                            i89 = 3;
                                                            i91 = -1;
                                                            i90 = 0;
                                                        } else {
                                                            i10 = i40;
                                                            i14 = iZzl;
                                                            i12 = i35;
                                                            zzfz zzfzVar11111111 = zzfzVar4;
                                                            zzipVar = zzipVar2;
                                                            zzfzVar2 = zzfzVar11111111;
                                                            int i1111111110 = i39;
                                                            i95 = i38;
                                                            i94 = i1111111110;
                                                        }
                                                    } else {
                                                        iZzh20 = zzga.zzk(bArr, iZzh23, zzfzVar4);
                                                        zzibVar5.zzf(zzgn.zzc(zzfzVar4.zzb));
                                                    }
                                                    break;
                                                }
                                                iZzl = iZzh20;
                                                i40 = i40 == true ? 1 : 0;
                                                zzipVar2 = zzipVar5;
                                                int i121110 = i74;
                                                i52 = i75;
                                                i51 = i121110;
                                                if (iZzl != i52) {
                                                    i96 = i40;
                                                    zzipVar5 = zzipVar2;
                                                    i93 = i13;
                                                    i88 = i51;
                                                    zzfzVar5 = zzfzVar4;
                                                    i92 = i35;
                                                    unsafe8 = unsafe;
                                                    i89 = 3;
                                                    i91 = -1;
                                                    i90 = 0;
                                                } else {
                                                    i10 = i40;
                                                    i14 = iZzl;
                                                    i12 = i35;
                                                    zzfz zzfzVar11111112 = zzfzVar4;
                                                    zzipVar = zzipVar2;
                                                    zzfzVar2 = zzfzVar11111112;
                                                    int i1111111111 = i39;
                                                    i95 = i38;
                                                    i94 = i1111111111;
                                                }
                                            }
                                            unsafe = unsafe;
                                            zzipVar2 = zzipVar5;
                                            int i121111 = i74;
                                            i52 = i75;
                                            i51 = i121111;
                                            iZzl = i52;
                                            if (iZzl != i52) {
                                                i96 = i40;
                                                zzipVar5 = zzipVar2;
                                                i93 = i13;
                                                i88 = i51;
                                                zzfzVar5 = zzfzVar4;
                                                i92 = i35;
                                                unsafe8 = unsafe;
                                                i89 = 3;
                                                i91 = -1;
                                                i90 = 0;
                                            } else {
                                                i10 = i40;
                                                i14 = iZzl;
                                                i12 = i35;
                                                zzfz zzfzVar11111113 = zzfzVar4;
                                                zzipVar = zzipVar2;
                                                zzfzVar2 = zzfzVar11111113;
                                                int i1111111112 = i39;
                                                i95 = i38;
                                                i94 = i1111111112;
                                            }
                                            break;
                                        } else {
                                            int i1315 = zzga.zza;
                                            zzibVar6 = (zzib) zzhoVar;
                                            i75 = i34;
                                            iZzh22 = zzga.zzh(bArr, i75, zzfzVar4);
                                            i84 = zzfzVar4.zza + iZzh22;
                                            while (iZzh22 < i84) {
                                                iZzh22 = zzga.zzk(bArr, iZzh22, zzfzVar4);
                                                zzibVar6.zzf(zzgn.zzc(zzfzVar4.zzb));
                                            }
                                            if (iZzh22 != i84) {
                                                throw new zzhr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            iZzl = iZzh22;
                                            i40 = i40 == true ? 1 : 0;
                                            zzipVar2 = zzipVar5;
                                            int i121112 = i74;
                                            i52 = i75;
                                            i51 = i121112;
                                            if (iZzl != i52) {
                                                i96 = i40;
                                                zzipVar5 = zzipVar2;
                                                i93 = i13;
                                                i88 = i51;
                                                zzfzVar5 = zzfzVar4;
                                                i92 = i35;
                                                unsafe8 = unsafe;
                                                i89 = 3;
                                                i91 = -1;
                                                i90 = 0;
                                            } else {
                                                i10 = i40;
                                                i14 = iZzl;
                                                i12 = i35;
                                                zzfz zzfzVar11111114 = zzfzVar4;
                                                zzipVar = zzipVar2;
                                                zzfzVar2 = zzfzVar11111114;
                                                int i1111111113 = i39;
                                                i95 = i38;
                                                i94 = i1111111113;
                                            }
                                        }
                                        break;
                                    default:
                                        if (i16 == 3) {
                                            i85 = ((i40 == true ? 1 : 0) & (-8)) | 4;
                                            zzixVarZzv = zzipVar5.zzv(i13);
                                            iZzc = zzga.zzc(zzixVarZzv, bArr, i34, i4, i85, zzfzVar);
                                            zzhoVar.add(zzfzVar4.zzc);
                                            while (iZzc < i86) {
                                                iZzh24 = zzga.zzh(bArr, iZzc, zzfzVar4);
                                                if (i40 == zzfzVar4.zza) {
                                                    unsafe = unsafe;
                                                    iZzl = iZzc;
                                                    i40 = i40 == true ? 1 : 0;
                                                    i51 = i86;
                                                    i52 = i34;
                                                    i13 = i13;
                                                    zzipVar2 = zzipVar5;
                                                    if (iZzl != i52) {
                                                        i96 = i40;
                                                        zzipVar5 = zzipVar2;
                                                        i93 = i13;
                                                        i88 = i51;
                                                        zzfzVar5 = zzfzVar4;
                                                        i92 = i35;
                                                        unsafe8 = unsafe;
                                                        i89 = 3;
                                                        i91 = -1;
                                                        i90 = 0;
                                                    } else {
                                                        i10 = i40;
                                                        i14 = iZzl;
                                                        i12 = i35;
                                                        zzfz zzfzVar11111115 = zzfzVar4;
                                                        zzipVar = zzipVar2;
                                                        zzfzVar2 = zzfzVar11111115;
                                                        int i1111111114 = i39;
                                                        i95 = i38;
                                                        i94 = i1111111114;
                                                    }
                                                } else {
                                                    iZzc = zzga.zzc(zzixVarZzv, bArr, iZzh24, i4, i85, zzfzVar);
                                                    zzhoVar.add(zzfzVar4.zzc);
                                                }
                                                break;
                                            }
                                            unsafe = unsafe;
                                            iZzl = iZzc;
                                            i40 = i40 == true ? 1 : 0;
                                            i51 = i86;
                                            i52 = i34;
                                            i13 = i13;
                                            zzipVar2 = zzipVar5;
                                            if (iZzl != i52) {
                                                i96 = i40;
                                                zzipVar5 = zzipVar2;
                                                i93 = i13;
                                                i88 = i51;
                                                zzfzVar5 = zzfzVar4;
                                                i92 = i35;
                                                unsafe8 = unsafe;
                                                i89 = 3;
                                                i91 = -1;
                                                i90 = 0;
                                            } else {
                                                i10 = i40;
                                                i14 = iZzl;
                                                i12 = i35;
                                                zzfz zzfzVar11111116 = zzfzVar4;
                                                zzipVar = zzipVar2;
                                                zzfzVar2 = zzfzVar11111116;
                                                int i1111111115 = i39;
                                                i95 = i38;
                                                i94 = i1111111115;
                                            }
                                        } else {
                                            unsafe = unsafe;
                                            i51 = i4;
                                            i40 = i40 == true ? 1 : 0;
                                            i52 = i34;
                                            i13 = i13;
                                            zzipVar2 = zzipVar5;
                                            iZzl = i52;
                                            if (iZzl != i52) {
                                                i96 = i40;
                                                zzipVar5 = zzipVar2;
                                                i93 = i13;
                                                i88 = i51;
                                                zzfzVar5 = zzfzVar4;
                                                i92 = i35;
                                                unsafe8 = unsafe;
                                                i89 = 3;
                                                i91 = -1;
                                                i90 = 0;
                                            } else {
                                                i10 = i40;
                                                i14 = iZzl;
                                                i12 = i35;
                                                zzfz zzfzVar11111117 = zzfzVar4;
                                                zzipVar = zzipVar2;
                                                zzfzVar2 = zzfzVar11111117;
                                                int i1111111116 = i39;
                                                i95 = i38;
                                                i94 = i1111111116;
                                            }
                                        }
                                        break;
                                }
                            } else {
                                i41 = i40 == true ? 1 : 0;
                                unsafe = unsafe4;
                                i42 = i34;
                                i12 = i35;
                                i13 = i13;
                                zzipVar2 = zzipVar5;
                                if (iZzr == 50) {
                                    unsafe6 = zzb;
                                    j4 = iArr[i13 + 2] & 1048575;
                                    switch (iZzr) {
                                        case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                                            i43 = i41 == true ? 1 : 0;
                                            i13 = i13;
                                            i42 = i42;
                                            zzipVar = zzipVar2;
                                            zzfzVar2 = zzfzVar4;
                                            if (i16 == 1) {
                                                iZzk = i42 + 8;
                                                unsafe6.putObject(obj, j3, Double.valueOf(Double.longBitsToDouble(zzga.zzn(bArr, i42))));
                                                unsafe6.putInt(obj, j4, i12);
                                            } else {
                                                iZzk = i42;
                                            }
                                            if (iZzk != i42) {
                                                i88 = i4;
                                                i92 = i12;
                                                zzfzVar5 = zzfzVar2;
                                                i93 = i13;
                                                zzipVar5 = zzipVar;
                                                unsafe8 = unsafe;
                                                i96 = i43;
                                                i89 = 3;
                                                i91 = -1;
                                                i90 = 0;
                                                iZzl = iZzk;
                                            } else {
                                                i5 = i5;
                                                i14 = iZzk;
                                                i13 = i13;
                                                i10 = i43;
                                                i95 = i38;
                                                i94 = i39;
                                            }
                                            break;
                                        case IronSourceConstants.SET_USER_ID /* 52 */:
                                            i43 = i41 == true ? 1 : 0;
                                            i13 = i13;
                                            i42 = i42;
                                            zzipVar = zzipVar2;
                                            zzfzVar2 = zzfzVar4;
                                            if (i16 == 5) {
                                                iZzk = i42 + 4;
                                                unsafe6.putObject(obj, j3, Float.valueOf(Float.intBitsToFloat(zzga.zzb(bArr, i42))));
                                                unsafe6.putInt(obj, j4, i12);
                                            } else {
                                                iZzk = i42;
                                            }
                                            if (iZzk != i42) {
                                                i88 = i4;
                                                i92 = i12;
                                                zzfzVar5 = zzfzVar2;
                                                i93 = i13;
                                                zzipVar5 = zzipVar;
                                                unsafe8 = unsafe;
                                                i96 = i43;
                                                i89 = 3;
                                                i91 = -1;
                                                i90 = 0;
                                                iZzl = iZzk;
                                            } else {
                                                i5 = i5;
                                                i14 = iZzk;
                                                i13 = i13;
                                                i10 = i43;
                                                i95 = i38;
                                                i94 = i39;
                                            }
                                            break;
                                        case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                                        case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                                            i43 = i41 == true ? 1 : 0;
                                            i13 = i13;
                                            i42 = i42;
                                            zzipVar = zzipVar2;
                                            zzfzVar2 = zzfzVar4;
                                            if (i16 == 0) {
                                                iZzk = zzga.zzk(bArr, i42, zzfzVar2);
                                                unsafe6.putObject(obj, j3, Long.valueOf(zzfzVar2.zzb));
                                                unsafe6.putInt(obj, j4, i12);
                                            } else {
                                                iZzk = i42;
                                            }
                                            if (iZzk != i42) {
                                                i88 = i4;
                                                i92 = i12;
                                                zzfzVar5 = zzfzVar2;
                                                i93 = i13;
                                                zzipVar5 = zzipVar;
                                                unsafe8 = unsafe;
                                                i96 = i43;
                                                i89 = 3;
                                                i91 = -1;
                                                i90 = 0;
                                                iZzl = iZzk;
                                            } else {
                                                i5 = i5;
                                                i14 = iZzk;
                                                i13 = i13;
                                                i10 = i43;
                                                i95 = i38;
                                                i94 = i39;
                                            }
                                            break;
                                        case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                                        case IronSourceConstants.RETRY_LIMIT /* 62 */:
                                            i43 = i41 == true ? 1 : 0;
                                            i13 = i13;
                                            i42 = i42;
                                            zzipVar = zzipVar2;
                                            zzfzVar2 = zzfzVar4;
                                            if (i16 == 0) {
                                                iZzk = zzga.zzh(bArr, i42, zzfzVar2);
                                                unsafe6.putObject(obj, j3, Integer.valueOf(zzfzVar2.zza));
                                                unsafe6.putInt(obj, j4, i12);
                                            } else {
                                                iZzk = i42;
                                            }
                                            if (iZzk != i42) {
                                                i88 = i4;
                                                i92 = i12;
                                                zzfzVar5 = zzfzVar2;
                                                i93 = i13;
                                                zzipVar5 = zzipVar;
                                                unsafe8 = unsafe;
                                                i96 = i43;
                                                i89 = 3;
                                                i91 = -1;
                                                i90 = 0;
                                                iZzl = iZzk;
                                            } else {
                                                i5 = i5;
                                                i14 = iZzk;
                                                i13 = i13;
                                                i10 = i43;
                                                i95 = i38;
                                                i94 = i39;
                                            }
                                            break;
                                        case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                                        case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                                            i43 = i41 == true ? 1 : 0;
                                            i13 = i13;
                                            i42 = i42;
                                            zzipVar = zzipVar2;
                                            zzfzVar2 = zzfzVar4;
                                            if (i16 == 1) {
                                                iZzk = i42 + 8;
                                                unsafe6.putObject(obj, j3, Long.valueOf(zzga.zzn(bArr, i42)));
                                                unsafe6.putInt(obj, j4, i12);
                                            } else {
                                                iZzk = i42;
                                            }
                                            if (iZzk != i42) {
                                                i88 = i4;
                                                i92 = i12;
                                                zzfzVar5 = zzfzVar2;
                                                i93 = i13;
                                                zzipVar5 = zzipVar;
                                                unsafe8 = unsafe;
                                                i96 = i43;
                                                i89 = 3;
                                                i91 = -1;
                                                i90 = 0;
                                                iZzl = iZzk;
                                            } else {
                                                i5 = i5;
                                                i14 = iZzk;
                                                i13 = i13;
                                                i10 = i43;
                                                i95 = i38;
                                                i94 = i39;
                                            }
                                            break;
                                        case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                                        case 64:
                                            i43 = i41 == true ? 1 : 0;
                                            i13 = i13;
                                            i42 = i42;
                                            zzipVar = zzipVar2;
                                            zzfzVar2 = zzfzVar4;
                                            if (i16 == 5) {
                                                iZzk = i42 + 4;
                                                unsafe6.putObject(obj, j3, Integer.valueOf(zzga.zzb(bArr, i42)));
                                                unsafe6.putInt(obj, j4, i12);
                                            } else {
                                                iZzk = i42;
                                            }
                                            if (iZzk != i42) {
                                                i88 = i4;
                                                i92 = i12;
                                                zzfzVar5 = zzfzVar2;
                                                i93 = i13;
                                                zzipVar5 = zzipVar;
                                                unsafe8 = unsafe;
                                                i96 = i43;
                                                i89 = 3;
                                                i91 = -1;
                                                i90 = 0;
                                                iZzl = iZzk;
                                            } else {
                                                i5 = i5;
                                                i14 = iZzk;
                                                i13 = i13;
                                                i10 = i43;
                                                i95 = i38;
                                                i94 = i39;
                                            }
                                            break;
                                        case 58:
                                            i43 = i41 == true ? 1 : 0;
                                            i13 = i13;
                                            i42 = i42;
                                            zzipVar = zzipVar2;
                                            zzfzVar2 = zzfzVar4;
                                            if (i16 == 0) {
                                                iZzk = zzga.zzk(bArr, i42, zzfzVar2);
                                                if (zzfzVar2.zzb != 0) {
                                                    z4 = true;
                                                } else {
                                                    z4 = false;
                                                }
                                                unsafe6.putObject(obj, j3, Boolean.valueOf(z4));
                                                unsafe6.putInt(obj, j4, i12);
                                            } else {
                                                iZzk = i42;
                                            }
                                            if (iZzk != i42) {
                                                i88 = i4;
                                                i92 = i12;
                                                zzfzVar5 = zzfzVar2;
                                                i93 = i13;
                                                zzipVar5 = zzipVar;
                                                unsafe8 = unsafe;
                                                i96 = i43;
                                                i89 = 3;
                                                i91 = -1;
                                                i90 = 0;
                                                iZzl = iZzk;
                                            } else {
                                                i5 = i5;
                                                i14 = iZzk;
                                                i13 = i13;
                                                i10 = i43;
                                                i95 = i38;
                                                i94 = i39;
                                            }
                                            break;
                                        case 59:
                                            i43 = i41 == true ? 1 : 0;
                                            i13 = i13;
                                            i42 = i42;
                                            zzipVar = zzipVar2;
                                            zzfzVar2 = zzfzVar4;
                                            if (i16 == 2) {
                                                iZzh3 = zzga.zzh(bArr, i42, zzfzVar2);
                                                i44 = zzfzVar2.zza;
                                                if (i44 == 0) {
                                                    unsafe6.putObject(obj, j3, "");
                                                } else {
                                                    i45 = iZzh3 + i44;
                                                    if ((i17 & DriveFile.MODE_WRITE_ONLY) == 0) {
                                                    }
                                                    unsafe6.putObject(obj, j3, new String(bArr, iZzh3, i44, zzhp.zza));
                                                    iZzh3 = i45;
                                                }
                                                unsafe6.putInt(obj, j4, i12);
                                                iZzk = iZzh3;
                                            } else {
                                                iZzk = i42;
                                            }
                                            if (iZzk != i42) {
                                                i88 = i4;
                                                i92 = i12;
                                                zzfzVar5 = zzfzVar2;
                                                i93 = i13;
                                                zzipVar5 = zzipVar;
                                                unsafe8 = unsafe;
                                                i96 = i43;
                                                i89 = 3;
                                                i91 = -1;
                                                i90 = 0;
                                                iZzl = iZzk;
                                            } else {
                                                i5 = i5;
                                                i14 = iZzk;
                                                i13 = i13;
                                                i10 = i43;
                                                i95 = i38;
                                                i94 = i39;
                                            }
                                            break;
                                        case C13864o6.f102389f /* 60 */:
                                            zzipVar3 = zzipVar2;
                                            i46 = i13;
                                            zzfzVar2 = zzfzVar4;
                                            i47 = i41 == true ? 1 : 0;
                                            i48 = i42;
                                            if (i16 == 2) {
                                                Object objZzy3 = zzipVar3.zzy(obj, i12, i46);
                                                zzix zzixVarZzv3 = zzipVar3.zzv(i46);
                                                i42 = i48;
                                                zzipVar = zzipVar3;
                                                i13 = i46;
                                                i43 = i47 == true ? 1 : 0;
                                                int iZzm4 = zzga.zzm(objZzy3, zzixVarZzv3, bArr, i42, i4, zzfzVar);
                                                zzipVar.zzG(obj, i12, i13, objZzy3);
                                                iZzk = iZzm4;
                                            } else {
                                                i42 = i48;
                                                i13 = i46;
                                                i43 = i47;
                                                zzipVar = zzipVar3;
                                                iZzk = i42;
                                            }
                                            if (iZzk != i42) {
                                                i88 = i4;
                                                i92 = i12;
                                                zzfzVar5 = zzfzVar2;
                                                i93 = i13;
                                                zzipVar5 = zzipVar;
                                                unsafe8 = unsafe;
                                                i96 = i43;
                                                i89 = 3;
                                                i91 = -1;
                                                i90 = 0;
                                                iZzl = iZzk;
                                            } else {
                                                i5 = i5;
                                                i14 = iZzk;
                                                i13 = i13;
                                                i10 = i43;
                                                i95 = i38;
                                                i94 = i39;
                                            }
                                            break;
                                        case 61:
                                            zzipVar3 = zzipVar2;
                                            i46 = i13;
                                            zzfzVar2 = zzfzVar4;
                                            i47 = i41 == true ? 1 : 0;
                                            i48 = i42;
                                            if (i16 == 2) {
                                                iZza = zzga.zza(bArr, i48, zzfzVar2);
                                                unsafe6.putObject(obj, j3, zzfzVar2.zzc);
                                                unsafe6.putInt(obj, j4, i12);
                                                i42 = i48;
                                                i13 = i46;
                                                iZzk = iZza;
                                                i43 = i47;
                                                zzipVar = zzipVar3;
                                                if (iZzk != i42) {
                                                    i88 = i4;
                                                    i92 = i12;
                                                    zzfzVar5 = zzfzVar2;
                                                    i93 = i13;
                                                    zzipVar5 = zzipVar;
                                                    unsafe8 = unsafe;
                                                    i96 = i43;
                                                    i89 = 3;
                                                    i91 = -1;
                                                    i90 = 0;
                                                    iZzl = iZzk;
                                                } else {
                                                    i5 = i5;
                                                    i14 = iZzk;
                                                    i13 = i13;
                                                    i10 = i43;
                                                    i95 = i38;
                                                    i94 = i39;
                                                }
                                            }
                                            i42 = i48;
                                            i13 = i46;
                                            i43 = i47;
                                            zzipVar = zzipVar3;
                                            iZzk = i42;
                                            if (iZzk != i42) {
                                                i88 = i4;
                                                i92 = i12;
                                                zzfzVar5 = zzfzVar2;
                                                i93 = i13;
                                                zzipVar5 = zzipVar;
                                                unsafe8 = unsafe;
                                                i96 = i43;
                                                i89 = 3;
                                                i91 = -1;
                                                i90 = 0;
                                                iZzl = iZzk;
                                            } else {
                                                i5 = i5;
                                                i14 = iZzk;
                                                i13 = i13;
                                                i10 = i43;
                                                i95 = i38;
                                                i94 = i39;
                                            }
                                            break;
                                        case 63:
                                            i49 = i41 == true ? 1 : 0;
                                            zzipVar3 = zzipVar2;
                                            i46 = i13;
                                            i48 = i42;
                                            zzfzVar2 = zzfzVar4;
                                            if (i16 == 0) {
                                                iZza = zzga.zzh(bArr, i48, zzfzVar2);
                                                i50 = zzfzVar2.zza;
                                                zzhmVarZzu = zzipVar3.zzu(i46);
                                                if (zzhmVarZzu != null) {
                                                    i47 = i49 == true ? 1 : 0;
                                                    unsafe6.putObject(obj, j3, Integer.valueOf(i50));
                                                    unsafe6.putInt(obj, j4, i12);
                                                } else {
                                                    i47 = i49 == true ? 1 : 0;
                                                    unsafe6.putObject(obj, j3, Integer.valueOf(i50));
                                                    unsafe6.putInt(obj, j4, i12);
                                                }
                                                i42 = i48;
                                                i13 = i46;
                                                iZzk = iZza;
                                                i43 = i47;
                                                zzipVar = zzipVar3;
                                                if (iZzk != i42) {
                                                    i88 = i4;
                                                    i92 = i12;
                                                    zzfzVar5 = zzfzVar2;
                                                    i93 = i13;
                                                    zzipVar5 = zzipVar;
                                                    unsafe8 = unsafe;
                                                    i96 = i43;
                                                    i89 = 3;
                                                    i91 = -1;
                                                    i90 = 0;
                                                    iZzl = iZzk;
                                                } else {
                                                    i5 = i5;
                                                    i14 = iZzk;
                                                    i13 = i13;
                                                    i10 = i43;
                                                    i95 = i38;
                                                    i94 = i39;
                                                }
                                            }
                                            i42 = i48;
                                            zzipVar = zzipVar3;
                                            i13 = i46;
                                            i43 = i49;
                                            iZzk = i42;
                                            if (iZzk != i42) {
                                                i88 = i4;
                                                i92 = i12;
                                                zzfzVar5 = zzfzVar2;
                                                i93 = i13;
                                                zzipVar5 = zzipVar;
                                                unsafe8 = unsafe;
                                                i96 = i43;
                                                i89 = 3;
                                                i91 = -1;
                                                i90 = 0;
                                                iZzl = iZzk;
                                            } else {
                                                i5 = i5;
                                                i14 = iZzk;
                                                i13 = i13;
                                                i10 = i43;
                                                i95 = i38;
                                                i94 = i39;
                                            }
                                            break;
                                        case 66:
                                            i49 = i41 == true ? 1 : 0;
                                            zzipVar3 = zzipVar2;
                                            i46 = i13;
                                            i48 = i42;
                                            zzfzVar2 = zzfzVar4;
                                            if (i16 == 0) {
                                                iZzh4 = zzga.zzh(bArr, i48, zzfzVar2);
                                                unsafe6.putObject(obj, j3, Integer.valueOf(zzgn.zzb(zzfzVar2.zza)));
                                                unsafe6.putInt(obj, j4, i12);
                                                i42 = i48;
                                                zzipVar = zzipVar3;
                                                i13 = i46;
                                                iZzk = iZzh4;
                                                i43 = i49;
                                                if (iZzk != i42) {
                                                    i88 = i4;
                                                    i92 = i12;
                                                    zzfzVar5 = zzfzVar2;
                                                    i93 = i13;
                                                    zzipVar5 = zzipVar;
                                                    unsafe8 = unsafe;
                                                    i96 = i43;
                                                    i89 = 3;
                                                    i91 = -1;
                                                    i90 = 0;
                                                    iZzl = iZzk;
                                                } else {
                                                    i5 = i5;
                                                    i14 = iZzk;
                                                    i13 = i13;
                                                    i10 = i43;
                                                    i95 = i38;
                                                    i94 = i39;
                                                }
                                            }
                                            i42 = i48;
                                            zzipVar = zzipVar3;
                                            i13 = i46;
                                            i43 = i49;
                                            iZzk = i42;
                                            if (iZzk != i42) {
                                                i88 = i4;
                                                i92 = i12;
                                                zzfzVar5 = zzfzVar2;
                                                i93 = i13;
                                                zzipVar5 = zzipVar;
                                                unsafe8 = unsafe;
                                                i96 = i43;
                                                i89 = 3;
                                                i91 = -1;
                                                i90 = 0;
                                                iZzl = iZzk;
                                            } else {
                                                i5 = i5;
                                                i14 = iZzk;
                                                i13 = i13;
                                                i10 = i43;
                                                i95 = i38;
                                                i94 = i39;
                                            }
                                            break;
                                        case 67:
                                            i49 = i41 == true ? 1 : 0;
                                            zzipVar3 = zzipVar2;
                                            i46 = i13;
                                            i48 = i42;
                                            zzfzVar2 = zzfzVar4;
                                            if (i16 == 0) {
                                                iZzh4 = zzga.zzk(bArr, i48, zzfzVar2);
                                                unsafe6.putObject(obj, j3, Long.valueOf(zzgn.zzc(zzfzVar2.zzb)));
                                                unsafe6.putInt(obj, j4, i12);
                                                i42 = i48;
                                                zzipVar = zzipVar3;
                                                i13 = i46;
                                                iZzk = iZzh4;
                                                i43 = i49;
                                                if (iZzk != i42) {
                                                    i88 = i4;
                                                    i92 = i12;
                                                    zzfzVar5 = zzfzVar2;
                                                    i93 = i13;
                                                    zzipVar5 = zzipVar;
                                                    unsafe8 = unsafe;
                                                    i96 = i43;
                                                    i89 = 3;
                                                    i91 = -1;
                                                    i90 = 0;
                                                    iZzl = iZzk;
                                                } else {
                                                    i5 = i5;
                                                    i14 = iZzk;
                                                    i13 = i13;
                                                    i10 = i43;
                                                    i95 = i38;
                                                    i94 = i39;
                                                }
                                            }
                                            i42 = i48;
                                            zzipVar = zzipVar3;
                                            i13 = i46;
                                            i43 = i49;
                                            iZzk = i42;
                                            if (iZzk != i42) {
                                                i88 = i4;
                                                i92 = i12;
                                                zzfzVar5 = zzfzVar2;
                                                i93 = i13;
                                                zzipVar5 = zzipVar;
                                                unsafe8 = unsafe;
                                                i96 = i43;
                                                i89 = 3;
                                                i91 = -1;
                                                i90 = 0;
                                                iZzl = iZzk;
                                            } else {
                                                i5 = i5;
                                                i14 = iZzk;
                                                i13 = i13;
                                                i10 = i43;
                                                i95 = i38;
                                                i94 = i39;
                                            }
                                            break;
                                        case 68:
                                            if (i16 == 3) {
                                                int i1316 = ((i41 == true ? 1 : 0) & (-8)) | 4;
                                                Object objZzy4 = zzipVar2.zzy(obj, i12, i13);
                                                int iZzl3 = zzga.zzl(objZzy4, zzipVar2.zzv(i13), bArr, i42, i4, i1316, zzfzVar);
                                                zzipVar2.zzG(obj, i12, i13, objZzy4);
                                                zzfzVar2 = zzfzVar4;
                                                i42 = i42;
                                                zzipVar = zzipVar2;
                                                i13 = i13;
                                                iZzk = iZzl3;
                                                i43 = i41 == true ? 1 : 0;
                                                i12 = i12;
                                            } else {
                                                i43 = i41 == true ? 1 : 0;
                                                zzipVar = zzipVar2;
                                                zzfzVar2 = zzfzVar4;
                                                iZzk = i42;
                                            }
                                            if (iZzk != i42) {
                                                i88 = i4;
                                                i92 = i12;
                                                zzfzVar5 = zzfzVar2;
                                                i93 = i13;
                                                zzipVar5 = zzipVar;
                                                unsafe8 = unsafe;
                                                i96 = i43;
                                                i89 = 3;
                                                i91 = -1;
                                                i90 = 0;
                                                iZzl = iZzk;
                                            } else {
                                                i5 = i5;
                                                i14 = iZzk;
                                                i13 = i13;
                                                i10 = i43;
                                                i95 = i38;
                                                i94 = i39;
                                            }
                                            break;
                                        default:
                                            i43 = i41 == true ? 1 : 0;
                                            zzipVar = zzipVar2;
                                            zzfzVar2 = zzfzVar4;
                                            iZzk = i42;
                                            if (iZzk != i42) {
                                                i88 = i4;
                                                i92 = i12;
                                                zzfzVar5 = zzfzVar2;
                                                i93 = i13;
                                                zzipVar5 = zzipVar;
                                                unsafe8 = unsafe;
                                                i96 = i43;
                                                i89 = 3;
                                                i91 = -1;
                                                i90 = 0;
                                                iZzl = iZzk;
                                            } else {
                                                i5 = i5;
                                                i14 = iZzk;
                                                i13 = i13;
                                                i10 = i43;
                                                i95 = i38;
                                                i94 = i39;
                                            }
                                            break;
                                    }
                                } else {
                                    if (i16 == 2) {
                                        unsafe5 = zzb;
                                        Object objZzw2 = zzipVar2.zzw(i13);
                                        object = unsafe5.getObject(obj, j3);
                                        if (!((zzig) object).zze()) {
                                            zzig zzigVarZzb2 = zzig.zza().zzb();
                                            zzih.zza(zzigVarZzb2, object);
                                            unsafe5.putObject(obj, j3, zzigVarZzb2);
                                        }
                                        throw null;
                                    }
                                    i10 = i41;
                                    i14 = i42;
                                    zzfz zzfzVar11111118 = zzfzVar4;
                                    zzipVar = zzipVar2;
                                    zzfzVar2 = zzfzVar11111118;
                                    int i1111111117 = i39;
                                    i95 = i38;
                                    i94 = i1111111117;
                                }
                            }
                            int i1317 = i39;
                            i95 = i38;
                            i94 = i1317;
                        } else if (i16 == 2) {
                            zzhoVarZzd2 = (zzho) unsafe4.getObject(obj, j3);
                            if (!zzhoVarZzd2.zzc()) {
                                size2 = zzhoVarZzd2.size();
                                if (size2 == 0) {
                                    i87 = 10;
                                } else {
                                    i87 = size2 + size2;
                                }
                                zzhoVarZzd2 = zzhoVarZzd2.zzd(i87);
                                unsafe4.putObject(obj, j3, zzhoVarZzd2);
                            }
                            i39 = i37;
                            iZzl = zzga.zze(zzipVar5.zzv(i36), i18 == true ? 1 : 0, bArr, i34, i4, zzhoVarZzd2, zzfzVar);
                            i88 = i4;
                            i93 = i36;
                            i96 = i18 == true ? 1 : 0;
                            unsafe8 = unsafe4;
                            i92 = i35;
                            i89 = 3;
                            i91 = -1;
                            i90 = 0;
                            zzfzVar5 = zzfzVar3;
                            int i1318 = i39;
                            i95 = i38;
                            i94 = i1318;
                        } else {
                            i39 = i37;
                            unsafe = unsafe4;
                            i13 = i36;
                            i42 = i34;
                            i41 = i18 == true ? 1 : 0;
                            i12 = i35;
                            zzfzVar4 = zzfzVar3;
                            zzipVar2 = zzipVar5;
                            i10 = i41;
                            i14 = i42;
                            zzfz zzfzVar11111119 = zzfzVar4;
                            zzipVar = zzipVar2;
                            zzfzVar2 = zzfzVar11111119;
                            int i1111111118 = i39;
                            i95 = i38;
                            i94 = i1111111118;
                        }
                    }
                }
                if (i10 == i5) {
                }
                if (zzipVar.zzh) {
                    zzgwVar = zzfzVar2.zzd;
                    int i1319 = zzgw.zzb;
                    int i142 = zziu.zza;
                    if (zzgwVar != zzgw.zza) {
                        zzimVar = zzipVar.zzg;
                        int i143 = zzga.zza;
                        if (zzgwVar.zzb(zzimVar, i12) == null) {
                            throw null;
                        }
                        i15 = i4;
                        iZzg = zzga.zzg(i10 == true ? 1 : 0 ? 1 : 0, bArr, i14, i4, zzd(obj), zzfzVar);
                    } else {
                        i15 = i4;
                        iZzg = zzga.zzg(i10 == true ? 1 : 0 ? 1 : 0, bArr, i14, i4, zzd(obj), zzfzVar);
                    }
                } else {
                    i15 = i4;
                    iZzg = zzga.zzg(i10 == true ? 1 : 0 ? 1 : 0, bArr, i14, i4, zzd(obj), zzfzVar);
                }
                i5 = i5;
                i96 = i10 == true ? 1 : 0;
                zzfzVar5 = zzfzVar2;
                i93 = i13;
                i88 = i15;
                zzipVar5 = zzipVar;
                unsafe8 = unsafe;
                i89 = 3;
                i91 = -1;
                i90 = 0;
                i92 = i12;
                iZzl = iZzg;
            } else {
                i6 = i88;
                unsafe = unsafe8;
                i7 = 1048575;
                zzipVar = zzipVar5;
                i5 = i5;
                i8 = i95;
                i9 = i94;
                i10 = i96;
            }
        }
        if (i9 != i7) {
            unsafe.putInt(obj, i9, i8);
        }
        for (int i144 = zzipVar.zzj; i144 < zzipVar.zzk; i144++) {
            int[] iArr2 = zzipVar.zzi;
            int[] iArr3 = zzipVar.zzc;
            int i145 = iArr2[i144];
            int i146 = iArr3[i145];
            Object objZzf = zzjq.zzf(obj, zzipVar.zzs(i145) & i7);
            if (objZzf != null && zzipVar.zzu(i145) != null) {
                throw null;
            }
        }
        if (i5 == 0) {
            if (iZzl != i6) {
                throw new zzhr("Failed to parse the message.");
            }
        } else if (iZzl > i6 || i10 != i5) {
            throw new zzhr("Failed to parse the message.");
        }
        return iZzl;
    }

    @Override // com.google.android.gms.internal.play_billing.zzix
    public final Object zze() {
        return ((zzhk) this.zzg).zzp();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0071  */
    /* JADX WARN: Code duplicated, block: B:28:0x0077  */
    /* JADX WARN: Code duplicated, block: B:41:0x0084 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.play_billing.zzix
    public final void zzf(Object obj) {
        if (zzL(obj)) {
            if (obj instanceof zzhk) {
                zzhk zzhkVar = (zzhk) obj;
                zzhkVar.zzy(Integer.MAX_VALUE);
                zzhkVar.zza = 0;
                zzhkVar.zzw();
            }
            int[] iArr = this.zzc;
            for (int i3 = 0; i3 < iArr.length; i3 += 3) {
                int iZzs = zzs(i3);
                int i4 = 1048575 & iZzs;
                int iZzr = zzr(iZzs);
                long j3 = i4;
                if (iZzr != 9) {
                    if (iZzr != 60 && iZzr != 68) {
                        switch (iZzr) {
                            case 17:
                                if (zzI(obj, i3)) {
                                    zzv(i3).zzf(zzb.getObject(obj, j3));
                                }
                                break;
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case Service.MONITORING_FIELD_NUMBER /* 28 */:
                            case 29:
                            case 30:
                            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                            case 32:
                            case 33:
                            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                            case C24020c9.f164483J /* 35 */:
                            case 36:
                            case 37:
                            case C24020c9.f164484K /* 38 */:
                            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                ((zzho) zzjq.zzf(obj, j3)).zzb();
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(obj, j3);
                                if (object != null) {
                                    ((zzig) object).zzc();
                                    unsafe.putObject(obj, j3, object);
                                }
                                break;
                        }
                    } else if (zzM(obj, this.zzc[i3], i3)) {
                        zzv(i3).zzf(zzb.getObject(obj, j3));
                    }
                } else if (zzI(obj, i3)) {
                    zzv(i3).zzf(zzb.getObject(obj, j3));
                }
            }
            this.zzl.zza(obj);
            if (this.zzh) {
                this.zzm.zza(obj);
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzix
    public final void zzg(Object obj, Object obj2) {
        zzA(obj);
        obj2.getClass();
        for (int i3 = 0; i3 < this.zzc.length; i3 += 3) {
            int iZzs = zzs(i3);
            int i4 = 1048575 & iZzs;
            int[] iArr = this.zzc;
            int iZzr = zzr(iZzs);
            int i5 = iArr[i3];
            long j3 = i4;
            switch (iZzr) {
                case 0:
                    if (zzI(obj2, i3)) {
                        zzjq.zzo(obj, j3, zzjq.zza(obj2, j3));
                        zzD(obj, i3);
                    }
                    break;
                case 1:
                    if (zzI(obj2, i3)) {
                        zzjq.zzp(obj, j3, zzjq.zzb(obj2, j3));
                        zzD(obj, i3);
                    }
                    break;
                case 2:
                    if (zzI(obj2, i3)) {
                        zzjq.zzr(obj, j3, zzjq.zzd(obj2, j3));
                        zzD(obj, i3);
                    }
                    break;
                case 3:
                    if (zzI(obj2, i3)) {
                        zzjq.zzr(obj, j3, zzjq.zzd(obj2, j3));
                        zzD(obj, i3);
                    }
                    break;
                case 4:
                    if (zzI(obj2, i3)) {
                        zzjq.zzq(obj, j3, zzjq.zzc(obj2, j3));
                        zzD(obj, i3);
                    }
                    break;
                case 5:
                    if (zzI(obj2, i3)) {
                        zzjq.zzr(obj, j3, zzjq.zzd(obj2, j3));
                        zzD(obj, i3);
                    }
                    break;
                case 6:
                    if (zzI(obj2, i3)) {
                        zzjq.zzq(obj, j3, zzjq.zzc(obj2, j3));
                        zzD(obj, i3);
                    }
                    break;
                case 7:
                    if (zzI(obj2, i3)) {
                        zzjq.zzm(obj, j3, zzjq.zzw(obj2, j3));
                        zzD(obj, i3);
                    }
                    break;
                case 8:
                    if (zzI(obj2, i3)) {
                        zzjq.zzs(obj, j3, zzjq.zzf(obj2, j3));
                        zzD(obj, i3);
                    }
                    break;
                case 9:
                    zzB(obj, obj2, i3);
                    break;
                case 10:
                    if (zzI(obj2, i3)) {
                        zzjq.zzs(obj, j3, zzjq.zzf(obj2, j3));
                        zzD(obj, i3);
                    }
                    break;
                case 11:
                    if (zzI(obj2, i3)) {
                        zzjq.zzq(obj, j3, zzjq.zzc(obj2, j3));
                        zzD(obj, i3);
                    }
                    break;
                case 12:
                    if (zzI(obj2, i3)) {
                        zzjq.zzq(obj, j3, zzjq.zzc(obj2, j3));
                        zzD(obj, i3);
                    }
                    break;
                case 13:
                    if (zzI(obj2, i3)) {
                        zzjq.zzq(obj, j3, zzjq.zzc(obj2, j3));
                        zzD(obj, i3);
                    }
                    break;
                case 14:
                    if (zzI(obj2, i3)) {
                        zzjq.zzr(obj, j3, zzjq.zzd(obj2, j3));
                        zzD(obj, i3);
                    }
                    break;
                case 15:
                    if (zzI(obj2, i3)) {
                        zzjq.zzq(obj, j3, zzjq.zzc(obj2, j3));
                        zzD(obj, i3);
                    }
                    break;
                case 16:
                    if (zzI(obj2, i3)) {
                        zzjq.zzr(obj, j3, zzjq.zzd(obj2, j3));
                        zzD(obj, i3);
                    }
                    break;
                case 17:
                    zzB(obj, obj2, i3);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case Service.MONITORING_FIELD_NUMBER /* 28 */:
                case 29:
                case 30:
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                case 32:
                case 33:
                case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                case C24020c9.f164483J /* 35 */:
                case 36:
                case 37:
                case C24020c9.f164484K /* 38 */:
                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    zzho zzhoVarZzd = (zzho) zzjq.zzf(obj, j3);
                    zzho zzhoVar = (zzho) zzjq.zzf(obj2, j3);
                    int size = zzhoVarZzd.size();
                    int size2 = zzhoVar.size();
                    if (size > 0 && size2 > 0) {
                        if (!zzhoVarZzd.zzc()) {
                            zzhoVarZzd = zzhoVarZzd.zzd(size2 + size);
                        }
                        zzhoVarZzd.addAll(zzhoVar);
                    }
                    if (size > 0) {
                        zzhoVar = zzhoVarZzd;
                    }
                    zzjq.zzs(obj, j3, zzhoVar);
                    break;
                case 50:
                    int i6 = zziz.zza;
                    zzjq.zzs(obj, j3, zzih.zza(zzjq.zzf(obj, j3), zzjq.zzf(obj2, j3)));
                    break;
                case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                case IronSourceConstants.SET_USER_ID /* 52 */:
                case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                case 58:
                case 59:
                    if (zzM(obj2, i5, i3)) {
                        zzjq.zzs(obj, j3, zzjq.zzf(obj2, j3));
                        zzE(obj, i5, i3);
                    }
                    break;
                case C13864o6.f102389f /* 60 */:
                    zzC(obj, obj2, i3);
                    break;
                case 61:
                case IronSourceConstants.RETRY_LIMIT /* 62 */:
                case 63:
                case 64:
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                case 66:
                case 67:
                    if (zzM(obj2, i5, i3)) {
                        zzjq.zzs(obj, j3, zzjq.zzf(obj2, j3));
                        zzE(obj, i5, i3);
                    }
                    break;
                case 68:
                    zzC(obj, obj2, i3);
                    break;
            }
        }
        zziz.zzp(this.zzl, obj, obj2);
        if (this.zzh) {
            zziz.zzo(this.zzm, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzix
    public final void zzh(Object obj, byte[] bArr, int i3, int i4, zzfz zzfzVar) throws IOException {
        zzc(obj, bArr, i3, i4, 0, zzfzVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v21 */
    @Override // com.google.android.gms.internal.play_billing.zzix
    public final void zzi(Object obj, zzjw zzjwVar) throws IOException {
        Map.Entry entry;
        int i3;
        int i4;
        int i5;
        int i6;
        int[] iArr;
        ?? r9 = 1;
        if (this.zzh) {
            zzhb zzhbVar = ((zzhh) obj).zzb;
            if (zzhbVar.zza.isEmpty()) {
                entry = null;
            } else {
                entry = (Map.Entry) zzhbVar.zze().next();
            }
        } else {
            entry = null;
        }
        int[] iArr2 = this.zzc;
        Unsafe unsafe = zzb;
        int i7 = 1048575;
        int i8 = 1048575;
        int i9 = 0;
        int i10 = 0;
        while (i10 < iArr2.length) {
            int iZzs = zzs(i10);
            int[] iArr3 = this.zzc;
            int iZzr = zzr(iZzs);
            int i11 = iArr3[i10];
            if (iZzr <= 17) {
                int i12 = iArr3[i10 + 2];
                int i13 = i12 & i7;
                if (i13 != i8) {
                    i9 = i13 == i7 ? 0 : unsafe.getInt(obj, i13);
                    i8 = i13;
                }
                i3 = i8;
                i4 = i9;
                i5 = r9 << (i12 >>> 20);
            } else {
                i3 = i8;
                i4 = i9;
                i5 = 0;
            }
            if (entry != null) {
                throw null;
            }
            long j3 = iZzs & i7;
            switch (iZzr) {
                case 0:
                    i6 = i10;
                    iArr = iArr2;
                    if (zzJ(obj, i6, i3, i4, i5)) {
                        zzjwVar.zzf(i11, zzjq.zza(obj, j3));
                        continue;
                    }
                    i10 = i6 + 3;
                    i8 = i3;
                    i9 = i4;
                    iArr2 = iArr;
                    r9 = 1;
                    i7 = 1048575;
                    break;
                case 1:
                    i6 = i10;
                    iArr = iArr2;
                    if (zzJ(obj, i6, i3, i4, i5)) {
                        zzjwVar.zzo(i11, zzjq.zzb(obj, j3));
                    } else {
                        continue;
                    }
                    i10 = i6 + 3;
                    i8 = i3;
                    i9 = i4;
                    iArr2 = iArr;
                    r9 = 1;
                    i7 = 1048575;
                    break;
                case 2:
                    i6 = i10;
                    iArr = iArr2;
                    if (zzJ(obj, i6, i3, i4, i5)) {
                        zzjwVar.zzt(i11, unsafe.getLong(obj, j3));
                    } else {
                        continue;
                    }
                    i10 = i6 + 3;
                    i8 = i3;
                    i9 = i4;
                    iArr2 = iArr;
                    r9 = 1;
                    i7 = 1048575;
                    break;
                case 3:
                    i6 = i10;
                    iArr = iArr2;
                    if (zzJ(obj, i6, i3, i4, i5)) {
                        zzjwVar.zzK(i11, unsafe.getLong(obj, j3));
                    } else {
                        continue;
                    }
                    i10 = i6 + 3;
                    i8 = i3;
                    i9 = i4;
                    iArr2 = iArr;
                    r9 = 1;
                    i7 = 1048575;
                    break;
                case 4:
                    i6 = i10;
                    iArr = iArr2;
                    if (zzJ(obj, i6, i3, i4, i5)) {
                        zzjwVar.zzr(i11, unsafe.getInt(obj, j3));
                    } else {
                        continue;
                    }
                    i10 = i6 + 3;
                    i8 = i3;
                    i9 = i4;
                    iArr2 = iArr;
                    r9 = 1;
                    i7 = 1048575;
                    break;
                case 5:
                    i6 = i10;
                    iArr = iArr2;
                    if (zzJ(obj, i6, i3, i4, i5)) {
                        zzjwVar.zzm(i11, unsafe.getLong(obj, j3));
                    } else {
                        continue;
                    }
                    i10 = i6 + 3;
                    i8 = i3;
                    i9 = i4;
                    iArr2 = iArr;
                    r9 = 1;
                    i7 = 1048575;
                    break;
                case 6:
                    i6 = i10;
                    iArr = iArr2;
                    if (zzJ(obj, i6, i3, i4, i5)) {
                        zzjwVar.zzk(i11, unsafe.getInt(obj, j3));
                    } else {
                        continue;
                    }
                    i10 = i6 + 3;
                    i8 = i3;
                    i9 = i4;
                    iArr2 = iArr;
                    r9 = 1;
                    i7 = 1048575;
                    break;
                case 7:
                    i6 = i10;
                    iArr = iArr2;
                    if (zzJ(obj, i6, i3, i4, i5)) {
                        zzjwVar.zzb(i11, zzjq.zzw(obj, j3));
                    } else {
                        continue;
                    }
                    i10 = i6 + 3;
                    i8 = i3;
                    i9 = i4;
                    iArr2 = iArr;
                    r9 = 1;
                    i7 = 1048575;
                    break;
                case 8:
                    i6 = i10;
                    iArr = iArr2;
                    if (zzJ(obj, i6, i3, i4, i5)) {
                        zzO(i11, unsafe.getObject(obj, j3), zzjwVar);
                    } else {
                        continue;
                    }
                    i10 = i6 + 3;
                    i8 = i3;
                    i9 = i4;
                    iArr2 = iArr;
                    r9 = 1;
                    i7 = 1048575;
                    break;
                case 9:
                    i6 = i10;
                    iArr = iArr2;
                    if (zzJ(obj, i6, i3, i4, i5)) {
                        zzjwVar.zzv(i11, unsafe.getObject(obj, j3), zzv(i6));
                    } else {
                        continue;
                    }
                    i10 = i6 + 3;
                    i8 = i3;
                    i9 = i4;
                    iArr2 = iArr;
                    r9 = 1;
                    i7 = 1048575;
                    break;
                case 10:
                    i6 = i10;
                    iArr = iArr2;
                    if (zzJ(obj, i6, i3, i4, i5)) {
                        zzjwVar.zzd(i11, (zzgk) unsafe.getObject(obj, j3));
                    } else {
                        continue;
                    }
                    i10 = i6 + 3;
                    i8 = i3;
                    i9 = i4;
                    iArr2 = iArr;
                    r9 = 1;
                    i7 = 1048575;
                    break;
                case 11:
                    i6 = i10;
                    iArr = iArr2;
                    if (zzJ(obj, i6, i3, i4, i5)) {
                        zzjwVar.zzI(i11, unsafe.getInt(obj, j3));
                    } else {
                        continue;
                    }
                    i10 = i6 + 3;
                    i8 = i3;
                    i9 = i4;
                    iArr2 = iArr;
                    r9 = 1;
                    i7 = 1048575;
                    break;
                case 12:
                    i6 = i10;
                    iArr = iArr2;
                    if (zzJ(obj, i6, i3, i4, i5)) {
                        zzjwVar.zzi(i11, unsafe.getInt(obj, j3));
                    } else {
                        continue;
                    }
                    i10 = i6 + 3;
                    i8 = i3;
                    i9 = i4;
                    iArr2 = iArr;
                    r9 = 1;
                    i7 = 1048575;
                    break;
                case 13:
                    i6 = i10;
                    iArr = iArr2;
                    if (zzJ(obj, i6, i3, i4, i5)) {
                        zzjwVar.zzx(i11, unsafe.getInt(obj, j3));
                    } else {
                        continue;
                    }
                    i10 = i6 + 3;
                    i8 = i3;
                    i9 = i4;
                    iArr2 = iArr;
                    r9 = 1;
                    i7 = 1048575;
                    break;
                case 14:
                    i6 = i10;
                    iArr = iArr2;
                    if (zzJ(obj, i6, i3, i4, i5)) {
                        zzjwVar.zzz(i11, unsafe.getLong(obj, j3));
                    } else {
                        continue;
                    }
                    i10 = i6 + 3;
                    i8 = i3;
                    i9 = i4;
                    iArr2 = iArr;
                    r9 = 1;
                    i7 = 1048575;
                    break;
                case 15:
                    i6 = i10;
                    iArr = iArr2;
                    if (zzJ(obj, i6, i3, i4, i5)) {
                        zzjwVar.zzB(i11, unsafe.getInt(obj, j3));
                    } else {
                        continue;
                    }
                    i10 = i6 + 3;
                    i8 = i3;
                    i9 = i4;
                    iArr2 = iArr;
                    r9 = 1;
                    i7 = 1048575;
                    break;
                case 16:
                    i6 = i10;
                    iArr = iArr2;
                    if (zzJ(obj, i6, i3, i4, i5)) {
                        zzjwVar.zzD(i11, unsafe.getLong(obj, j3));
                    } else {
                        continue;
                    }
                    i10 = i6 + 3;
                    i8 = i3;
                    i9 = i4;
                    iArr2 = iArr;
                    r9 = 1;
                    i7 = 1048575;
                    break;
                case 17:
                    i6 = i10;
                    if (zzJ(obj, i10, i3, i4, i5)) {
                        zzjwVar.zzq(i11, unsafe.getObject(obj, j3), zzv(i6));
                    }
                    iArr = iArr2;
                    continue;
                    i10 = i6 + 3;
                    i8 = i3;
                    i9 = i4;
                    iArr2 = iArr;
                    r9 = 1;
                    i7 = 1048575;
                    break;
                case 18:
                    zziz.zzr(this.zzc[i10], (List) unsafe.getObject(obj, j3), zzjwVar, false);
                    break;
                case 19:
                    zziz.zzv(this.zzc[i10], (List) unsafe.getObject(obj, j3), zzjwVar, false);
                    break;
                case 20:
                    zziz.zzx(this.zzc[i10], (List) unsafe.getObject(obj, j3), zzjwVar, false);
                    break;
                case 21:
                    zziz.zzD(this.zzc[i10], (List) unsafe.getObject(obj, j3), zzjwVar, false);
                    break;
                case 22:
                    zziz.zzw(this.zzc[i10], (List) unsafe.getObject(obj, j3), zzjwVar, false);
                    break;
                case 23:
                    zziz.zzu(this.zzc[i10], (List) unsafe.getObject(obj, j3), zzjwVar, false);
                    break;
                case 24:
                    zziz.zzt(this.zzc[i10], (List) unsafe.getObject(obj, j3), zzjwVar, false);
                    break;
                case 25:
                    zziz.zzq(this.zzc[i10], (List) unsafe.getObject(obj, j3), zzjwVar, false);
                    break;
                case 26:
                    int i14 = this.zzc[i10];
                    List list = (List) unsafe.getObject(obj, j3);
                    int i15 = zziz.zza;
                    if (list != null && !list.isEmpty()) {
                        zzjwVar.zzH(i14, list);
                    }
                    break;
                case 27:
                    int i16 = this.zzc[i10];
                    List list2 = (List) unsafe.getObject(obj, j3);
                    zzix zzixVarZzv = zzv(i10);
                    int i17 = zziz.zza;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i18 = 0; i18 < list2.size(); i18 += r9) {
                            ((zzgs) zzjwVar).zzv(i16, list2.get(i18), zzixVarZzv);
                        }
                    }
                    break;
                case Service.MONITORING_FIELD_NUMBER /* 28 */:
                    int i19 = this.zzc[i10];
                    List list3 = (List) unsafe.getObject(obj, j3);
                    int i20 = zziz.zza;
                    if (list3 != null && !list3.isEmpty()) {
                        zzjwVar.zze(i19, list3);
                    }
                    break;
                case 29:
                    zziz.zzC(this.zzc[i10], (List) unsafe.getObject(obj, j3), zzjwVar, false);
                    break;
                case 30:
                    zziz.zzs(this.zzc[i10], (List) unsafe.getObject(obj, j3), zzjwVar, false);
                    break;
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                    zziz.zzy(this.zzc[i10], (List) unsafe.getObject(obj, j3), zzjwVar, false);
                    break;
                case 32:
                    zziz.zzz(this.zzc[i10], (List) unsafe.getObject(obj, j3), zzjwVar, false);
                    break;
                case 33:
                    zziz.zzA(this.zzc[i10], (List) unsafe.getObject(obj, j3), zzjwVar, false);
                    break;
                case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                    zziz.zzB(this.zzc[i10], (List) unsafe.getObject(obj, j3), zzjwVar, false);
                    break;
                case C24020c9.f164483J /* 35 */:
                    zziz.zzr(this.zzc[i10], (List) unsafe.getObject(obj, j3), zzjwVar, r9);
                    break;
                case 36:
                    zziz.zzv(this.zzc[i10], (List) unsafe.getObject(obj, j3), zzjwVar, r9);
                    break;
                case 37:
                    zziz.zzx(this.zzc[i10], (List) unsafe.getObject(obj, j3), zzjwVar, r9);
                    break;
                case C24020c9.f164484K /* 38 */:
                    zziz.zzD(this.zzc[i10], (List) unsafe.getObject(obj, j3), zzjwVar, r9);
                    break;
                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                    zziz.zzw(this.zzc[i10], (List) unsafe.getObject(obj, j3), zzjwVar, r9);
                    break;
                case 40:
                    zziz.zzu(this.zzc[i10], (List) unsafe.getObject(obj, j3), zzjwVar, r9);
                    break;
                case 41:
                    zziz.zzt(this.zzc[i10], (List) unsafe.getObject(obj, j3), zzjwVar, r9);
                    break;
                case 42:
                    zziz.zzq(this.zzc[i10], (List) unsafe.getObject(obj, j3), zzjwVar, r9);
                    break;
                case 43:
                    zziz.zzC(this.zzc[i10], (List) unsafe.getObject(obj, j3), zzjwVar, r9);
                    break;
                case 44:
                    zziz.zzs(this.zzc[i10], (List) unsafe.getObject(obj, j3), zzjwVar, r9);
                    break;
                case 45:
                    zziz.zzy(this.zzc[i10], (List) unsafe.getObject(obj, j3), zzjwVar, r9);
                    break;
                case 46:
                    zziz.zzz(this.zzc[i10], (List) unsafe.getObject(obj, j3), zzjwVar, r9);
                    break;
                case 47:
                    zziz.zzA(this.zzc[i10], (List) unsafe.getObject(obj, j3), zzjwVar, r9);
                    break;
                case 48:
                    zziz.zzB(this.zzc[i10], (List) unsafe.getObject(obj, j3), zzjwVar, r9);
                    break;
                case 49:
                    int i21 = this.zzc[i10];
                    List list4 = (List) unsafe.getObject(obj, j3);
                    zzix zzixVarZzv2 = zzv(i10);
                    int i22 = zziz.zza;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i23 = 0; i23 < list4.size(); i23 += r9) {
                            ((zzgs) zzjwVar).zzq(i21, list4.get(i23), zzixVarZzv2);
                        }
                    }
                    break;
                case 50:
                    if (unsafe.getObject(obj, j3) != null) {
                        throw null;
                    }
                    break;
                case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                    if (zzM(obj, i11, i10)) {
                        zzjwVar.zzf(i11, zzm(obj, j3));
                    }
                    break;
                case IronSourceConstants.SET_USER_ID /* 52 */:
                    if (zzM(obj, i11, i10)) {
                        zzjwVar.zzo(i11, zzn(obj, j3));
                    }
                    break;
                case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                    if (zzM(obj, i11, i10)) {
                        zzjwVar.zzt(i11, zzt(obj, j3));
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                    if (zzM(obj, i11, i10)) {
                        zzjwVar.zzK(i11, zzt(obj, j3));
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                    if (zzM(obj, i11, i10)) {
                        zzjwVar.zzr(i11, zzo(obj, j3));
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                    if (zzM(obj, i11, i10)) {
                        zzjwVar.zzm(i11, zzt(obj, j3));
                    }
                    break;
                case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                    if (zzM(obj, i11, i10)) {
                        zzjwVar.zzk(i11, zzo(obj, j3));
                    }
                    break;
                case 58:
                    if (zzM(obj, i11, i10)) {
                        zzjwVar.zzb(i11, zzN(obj, j3));
                    }
                    break;
                case 59:
                    if (zzM(obj, i11, i10)) {
                        zzO(i11, unsafe.getObject(obj, j3), zzjwVar);
                    }
                    break;
                case C13864o6.f102389f /* 60 */:
                    if (zzM(obj, i11, i10)) {
                        zzjwVar.zzv(i11, unsafe.getObject(obj, j3), zzv(i10));
                    }
                    break;
                case 61:
                    if (zzM(obj, i11, i10)) {
                        zzjwVar.zzd(i11, (zzgk) unsafe.getObject(obj, j3));
                    }
                    break;
                case IronSourceConstants.RETRY_LIMIT /* 62 */:
                    if (zzM(obj, i11, i10)) {
                        zzjwVar.zzI(i11, zzo(obj, j3));
                    }
                    break;
                case 63:
                    if (zzM(obj, i11, i10)) {
                        zzjwVar.zzi(i11, zzo(obj, j3));
                    }
                    break;
                case 64:
                    if (zzM(obj, i11, i10)) {
                        zzjwVar.zzx(i11, zzo(obj, j3));
                    }
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (zzM(obj, i11, i10)) {
                        zzjwVar.zzz(i11, zzt(obj, j3));
                    }
                    break;
                case 66:
                    if (zzM(obj, i11, i10)) {
                        zzjwVar.zzB(i11, zzo(obj, j3));
                    }
                    break;
                case 67:
                    if (zzM(obj, i11, i10)) {
                        zzjwVar.zzD(i11, zzt(obj, j3));
                    }
                    break;
                case 68:
                    if (zzM(obj, i11, i10)) {
                        zzjwVar.zzq(i11, unsafe.getObject(obj, j3), zzv(i10));
                    }
                    break;
            }
            i6 = i10;
            iArr = iArr2;
            i10 = i6 + 3;
            i8 = i3;
            i9 = i4;
            iArr2 = iArr;
            r9 = 1;
            i7 = 1048575;
        }
        if (entry != null) {
            throw null;
        }
        ((zzhk) obj).zzc.zzl(zzjwVar);
    }

    @Override // com.google.android.gms.internal.play_billing.zzix
    public final boolean zzj(Object obj, Object obj2) {
        boolean zZzE;
        for (int i3 = 0; i3 < this.zzc.length; i3 += 3) {
            int iZzs = zzs(i3);
            long j3 = iZzs & 1048575;
            switch (zzr(iZzs)) {
                case 0:
                    if (!zzH(obj, obj2, i3) || Double.doubleToLongBits(zzjq.zza(obj, j3)) != Double.doubleToLongBits(zzjq.zza(obj2, j3))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!zzH(obj, obj2, i3) || Float.floatToIntBits(zzjq.zzb(obj, j3)) != Float.floatToIntBits(zzjq.zzb(obj2, j3))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!zzH(obj, obj2, i3) || zzjq.zzd(obj, j3) != zzjq.zzd(obj2, j3)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!zzH(obj, obj2, i3) || zzjq.zzd(obj, j3) != zzjq.zzd(obj2, j3)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!zzH(obj, obj2, i3) || zzjq.zzc(obj, j3) != zzjq.zzc(obj2, j3)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!zzH(obj, obj2, i3) || zzjq.zzd(obj, j3) != zzjq.zzd(obj2, j3)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (!zzH(obj, obj2, i3) || zzjq.zzc(obj, j3) != zzjq.zzc(obj2, j3)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (!zzH(obj, obj2, i3) || zzjq.zzw(obj, j3) != zzjq.zzw(obj2, j3)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (!zzH(obj, obj2, i3) || !zziz.zzE(zzjq.zzf(obj, j3), zzjq.zzf(obj2, j3))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (!zzH(obj, obj2, i3) || !zziz.zzE(zzjq.zzf(obj, j3), zzjq.zzf(obj2, j3))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (!zzH(obj, obj2, i3) || !zziz.zzE(zzjq.zzf(obj, j3), zzjq.zzf(obj2, j3))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (!zzH(obj, obj2, i3) || zzjq.zzc(obj, j3) != zzjq.zzc(obj2, j3)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!zzH(obj, obj2, i3) || zzjq.zzc(obj, j3) != zzjq.zzc(obj2, j3)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!zzH(obj, obj2, i3) || zzjq.zzc(obj, j3) != zzjq.zzc(obj2, j3)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!zzH(obj, obj2, i3) || zzjq.zzd(obj, j3) != zzjq.zzd(obj2, j3)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!zzH(obj, obj2, i3) || zzjq.zzc(obj, j3) != zzjq.zzc(obj2, j3)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!zzH(obj, obj2, i3) || zzjq.zzd(obj, j3) != zzjq.zzd(obj2, j3)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!zzH(obj, obj2, i3) || !zziz.zzE(zzjq.zzf(obj, j3), zzjq.zzf(obj2, j3))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case Service.MONITORING_FIELD_NUMBER /* 28 */:
                case 29:
                case 30:
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                case 32:
                case 33:
                case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                case C24020c9.f164483J /* 35 */:
                case 36:
                case 37:
                case C24020c9.f164484K /* 38 */:
                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    zZzE = zziz.zzE(zzjq.zzf(obj, j3), zzjq.zzf(obj2, j3));
                    break;
                case 50:
                    zZzE = zziz.zzE(zzjq.zzf(obj, j3), zzjq.zzf(obj2, j3));
                    break;
                case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                case IronSourceConstants.SET_USER_ID /* 52 */:
                case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                case 58:
                case 59:
                case C13864o6.f102389f /* 60 */:
                case 61:
                case IronSourceConstants.RETRY_LIMIT /* 62 */:
                case 63:
                case 64:
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                case 66:
                case 67:
                case 68:
                    long jZzp = zzp(i3) & 1048575;
                    if (zzjq.zzc(obj, jZzp) != zzjq.zzc(obj2, jZzp) || !zziz.zzE(zzjq.zzf(obj, j3), zzjq.zzf(obj2, j3))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    continue;
                    break;
            }
            if (!zZzE) {
                return false;
            }
        }
        if (!((zzhk) obj).zzc.equals(((zzhk) obj2).zzc)) {
            return false;
        }
        if (this.zzh) {
            return ((zzhh) obj).zzb.equals(((zzhh) obj2).zzb);
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x009d  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c2 A[LOOP:1: B:45:0x00b1->B:50:0x00c2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x00c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00df A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.play_billing.zzix
    public final boolean zzk(Object obj) {
        int i3;
        int i4;
        List list;
        zzix zzixVarZzv;
        int i5;
        int i6 = 1048575;
        int i7 = 0;
        int i8 = 0;
        while (i8 < this.zzj) {
            int[] iArr = this.zzi;
            int[] iArr2 = this.zzc;
            int i9 = iArr[i8];
            int i10 = iArr2[i9];
            int iZzs = zzs(i9);
            int i11 = this.zzc[i9 + 2];
            int i12 = i11 & 1048575;
            int i13 = 1 << (i11 >>> 20);
            if (i12 != i6) {
                if (i12 != 1048575) {
                    i7 = zzb.getInt(obj, i12);
                }
                i4 = i7;
                i3 = i12;
            } else {
                i3 = i6;
                i4 = i7;
            }
            if ((268435456 & iZzs) != 0 && !zzJ(obj, i9, i3, i4, i13)) {
                return false;
            }
            int iZzr = zzr(iZzs);
            if (iZzr == 9 || iZzr == 17) {
                if (zzJ(obj, i9, i3, i4, i13) && !zzK(obj, iZzs, zzv(i9))) {
                    return false;
                }
            } else if (iZzr == 27) {
                list = (List) zzjq.zzf(obj, iZzs & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzixVarZzv = zzv(i9);
                    for (i5 = 0; i5 < list.size(); i5++) {
                        if (!zzixVarZzv.zzk(list.get(i5))) {
                            return false;
                        }
                    }
                }
            } else if (iZzr == 60 || iZzr == 68) {
                if (zzM(obj, i10, i9) && !zzK(obj, iZzs, zzv(i9))) {
                    return false;
                }
            } else if (iZzr == 49) {
                list = (List) zzjq.zzf(obj, iZzs & 1048575);
                if (list.isEmpty()) {
                    zzixVarZzv = zzv(i9);
                    while (i5 < list.size()) {
                        if (!zzixVarZzv.zzk(list.get(i5))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (iZzr == 50 && !((zzig) zzjq.zzf(obj, iZzs & 1048575)).isEmpty()) {
                throw null;
            }
            i8++;
            i6 = i3;
            i7 = i4;
        }
        return !this.zzh || ((zzhh) obj).zzb.zzh();
    }
}
