package com.google.android.gms.internal.ads;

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
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes10.dex */
final class zzhal<T> implements zzhbb<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzhbu.zzi();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzhai zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final int[] zzj;
    private final int zzk;
    private final int zzl;
    private final zzhbn zzm;
    private final zzgyi zzn;

    private zzhal(int[] iArr, Object[] objArr, int i3, int i4, zzhai zzhaiVar, boolean z2, int[] iArr2, int i5, int i6, zzhao zzhaoVar, zzgzv zzgzvVar, zzhbn zzhbnVar, zzgyi zzgyiVar, zzhad zzhadVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i3;
        this.zzf = i4;
        this.zzi = zzhaiVar instanceof zzgyx;
        boolean z3 = false;
        if (zzgyiVar != null && (zzhaiVar instanceof zzgyt)) {
            z3 = true;
        }
        this.zzh = z3;
        this.zzj = iArr2;
        this.zzk = i5;
        this.zzl = i6;
        this.zzm = zzhbnVar;
        this.zzn = zzgyiVar;
        this.zzg = zzhaiVar;
    }

    private final Object zzA(Object obj, int i3) {
        zzhbb zzhbbVarZzx = zzx(i3);
        int iZzu = zzu(i3) & 1048575;
        if (!zzN(obj, i3)) {
            return zzhbbVarZzx.zze();
        }
        Object object = zzb.getObject(obj, iZzu);
        if (zzQ(object)) {
            return object;
        }
        Object objZze = zzhbbVarZzx.zze();
        if (object != null) {
            zzhbbVarZzx.zzg(objZze, object);
        }
        return objZze;
    }

    private final Object zzB(Object obj, int i3, int i4) {
        zzhbb zzhbbVarZzx = zzx(i4);
        if (!zzR(obj, i3, i4)) {
            return zzhbbVarZzx.zze();
        }
        Object object = zzb.getObject(obj, zzu(i4) & 1048575);
        if (zzQ(object)) {
            return object;
        }
        Object objZze = zzhbbVarZzx.zze();
        if (object != null) {
            zzhbbVarZzx.zzg(objZze, object);
        }
        return objZze;
    }

    private static Field zzC(Class cls, String str) {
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

    private static void zzD(Object obj) {
        if (!zzQ(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    private final void zzE(Object obj, Object obj2, int i3) {
        if (zzN(obj2, i3)) {
            int iZzu = zzu(i3) & 1048575;
            Unsafe unsafe = zzb;
            long j3 = iZzu;
            Object object = unsafe.getObject(obj2, j3);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i3] + " is present but null: " + obj2.toString());
            }
            zzhbb zzhbbVarZzx = zzx(i3);
            if (!zzN(obj, i3)) {
                if (zzQ(object)) {
                    Object objZze = zzhbbVarZzx.zze();
                    zzhbbVarZzx.zzg(objZze, object);
                    unsafe.putObject(obj, j3, objZze);
                } else {
                    unsafe.putObject(obj, j3, object);
                }
                zzH(obj, i3);
                return;
            }
            Object object2 = unsafe.getObject(obj, j3);
            if (!zzQ(object2)) {
                Object objZze2 = zzhbbVarZzx.zze();
                zzhbbVarZzx.zzg(objZze2, object2);
                unsafe.putObject(obj, j3, objZze2);
                object2 = objZze2;
            }
            zzhbbVarZzx.zzg(object2, object);
        }
    }

    private final void zzF(Object obj, Object obj2, int i3) {
        int i4 = this.zzc[i3];
        if (zzR(obj2, i4, i3)) {
            int iZzu = zzu(i3) & 1048575;
            Unsafe unsafe = zzb;
            long j3 = iZzu;
            Object object = unsafe.getObject(obj2, j3);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i3] + " is present but null: " + obj2.toString());
            }
            zzhbb zzhbbVarZzx = zzx(i3);
            if (!zzR(obj, i4, i3)) {
                if (zzQ(object)) {
                    Object objZze = zzhbbVarZzx.zze();
                    zzhbbVarZzx.zzg(objZze, object);
                    unsafe.putObject(obj, j3, objZze);
                } else {
                    unsafe.putObject(obj, j3, object);
                }
                zzI(obj, i4, i3);
                return;
            }
            Object object2 = unsafe.getObject(obj, j3);
            if (!zzQ(object2)) {
                Object objZze2 = zzhbbVarZzx.zze();
                zzhbbVarZzx.zzg(objZze2, object2);
                unsafe.putObject(obj, j3, objZze2);
                object2 = objZze2;
            }
            zzhbbVarZzx.zzg(object2, object);
        }
    }

    private final void zzG(Object obj, int i3, zzhav zzhavVar) throws IOException {
        long j3 = i3 & 1048575;
        if (zzM(i3)) {
            zzhbu.zzv(obj, j3, zzhavVar.zzs());
        } else if (this.zzi) {
            zzhbu.zzv(obj, j3, zzhavVar.zzr());
        } else {
            zzhbu.zzv(obj, j3, zzhavVar.zzp());
        }
    }

    private final void zzH(Object obj, int i3) {
        int iZzr = zzr(i3);
        long j3 = 1048575 & iZzr;
        if (j3 == 1048575) {
            return;
        }
        zzhbu.zzt(obj, j3, (1 << (iZzr >>> 20)) | zzhbu.zzd(obj, j3));
    }

    private final void zzI(Object obj, int i3, int i4) {
        zzhbu.zzt(obj, zzr(i4) & 1048575, i3);
    }

    private final void zzJ(Object obj, int i3, Object obj2) {
        zzb.putObject(obj, zzu(i3) & 1048575, obj2);
        zzH(obj, i3);
    }

    private final void zzK(Object obj, int i3, int i4, Object obj2) {
        zzb.putObject(obj, zzu(i4) & 1048575, obj2);
        zzI(obj, i3, i4);
    }

    private final boolean zzL(Object obj, Object obj2, int i3) {
        return zzN(obj, i3) == zzN(obj2, i3);
    }

    private static boolean zzM(int i3) {
        return (i3 & DriveFile.MODE_WRITE_ONLY) != 0;
    }

    private final boolean zzN(Object obj, int i3) {
        int iZzr = zzr(i3);
        long j3 = iZzr & 1048575;
        if (j3 != 1048575) {
            return (zzhbu.zzd(obj, j3) & (1 << (iZzr >>> 20))) != 0;
        }
        int iZzu = zzu(i3);
        long j4 = iZzu & 1048575;
        switch (zzt(iZzu)) {
            case 0:
                return Double.doubleToRawLongBits(zzhbu.zzb(obj, j4)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzhbu.zzc(obj, j4)) != 0;
            case 2:
                return zzhbu.zzf(obj, j4) != 0;
            case 3:
                return zzhbu.zzf(obj, j4) != 0;
            case 4:
                return zzhbu.zzd(obj, j4) != 0;
            case 5:
                return zzhbu.zzf(obj, j4) != 0;
            case 6:
                return zzhbu.zzd(obj, j4) != 0;
            case 7:
                return zzhbu.zzz(obj, j4);
            case 8:
                Object objZzh = zzhbu.zzh(obj, j4);
                if (objZzh instanceof String) {
                    return !((String) objZzh).isEmpty();
                }
                if (objZzh instanceof zzgxp) {
                    return !zzgxp.zzb.equals(objZzh);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzhbu.zzh(obj, j4) != null;
            case 10:
                return !zzgxp.zzb.equals(zzhbu.zzh(obj, j4));
            case 11:
                return zzhbu.zzd(obj, j4) != 0;
            case 12:
                return zzhbu.zzd(obj, j4) != 0;
            case 13:
                return zzhbu.zzd(obj, j4) != 0;
            case 14:
                return zzhbu.zzf(obj, j4) != 0;
            case 15:
                return zzhbu.zzd(obj, j4) != 0;
            case 16:
                return zzhbu.zzf(obj, j4) != 0;
            case 17:
                return zzhbu.zzh(obj, j4) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zzO(Object obj, int i3, int i4, int i5, int i6) {
        if (i4 == 1048575) {
            return zzN(obj, i3);
        }
        return (i5 & i6) != 0;
    }

    private static boolean zzP(Object obj, int i3, zzhbb zzhbbVar) {
        return zzhbbVar.zzl(zzhbu.zzh(obj, i3 & 1048575));
    }

    private static boolean zzQ(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzgyx) {
            return ((zzgyx) obj).zzcf();
        }
        return true;
    }

    private final boolean zzR(Object obj, int i3, int i4) {
        return zzhbu.zzd(obj, (long) (zzr(i4) & 1048575)) == i3;
    }

    private static boolean zzS(Object obj, long j3) {
        return ((Boolean) zzhbu.zzh(obj, j3)).booleanValue();
    }

    private static final void zzT(int i3, Object obj, zzhcc zzhccVar) throws IOException {
        if (obj instanceof String) {
            zzhccVar.zzG(i3, (String) obj);
        } else {
            zzhccVar.zzd(i3, (zzgxp) obj);
        }
    }

    static zzhbo zzd(Object obj) {
        zzgyx zzgyxVar = (zzgyx) obj;
        zzhbo zzhboVar = zzgyxVar.zzt;
        if (zzhboVar != zzhbo.zzc()) {
            return zzhboVar;
        }
        zzhbo zzhboVarZzf = zzhbo.zzf();
        zzgyxVar.zzt = zzhboVarZzf;
        return zzhboVarZzf;
    }

    /* JADX WARN: Code duplicated, block: B:125:0x0265  */
    /* JADX WARN: Code duplicated, block: B:126:0x0268  */
    /* JADX WARN: Code duplicated, block: B:129:0x027f  */
    /* JADX WARN: Code duplicated, block: B:131:0x0283  */
    /* JADX WARN: Code duplicated, block: B:170:0x0345  */
    /* JADX WARN: Code duplicated, block: B:186:0x0394  */
    /* JADX WARN: Code duplicated, block: B:189:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:193:0x03af  */
    static zzhal zzm(Class cls, zzhaf zzhafVar, zzhao zzhaoVar, zzgzv zzgzvVar, zzhbn zzhbnVar, zzgyi zzgyiVar, zzhad zzhadVar) {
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
        Field fieldZzC;
        int i24;
        char cCharAt9;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        Object obj;
        Field fieldZzC2;
        int i30;
        Object obj2;
        Field fieldZzC3;
        int i31;
        char cCharAt10;
        int i32;
        char cCharAt11;
        int i33;
        char cCharAt12;
        int i34;
        char cCharAt13;
        if (!(zzhafVar instanceof zzhau)) {
            throw null;
        }
        zzhau zzhauVar = (zzhau) zzhafVar;
        String strZzd = zzhauVar.zzd();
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
        Object[] objArrZze = zzhauVar.zze();
        Class<?> cls2 = zzhauVar.zza().getClass();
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
                        if (zzhauVar.zzc() == 1 || i80 != 0) {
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
                        fieldZzC2 = (Field) obj;
                    } else {
                        fieldZzC2 = zzC(cls2, (String) obj);
                        objArrZze[i29] = fieldZzC2;
                    }
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZzC2);
                    i30 = i29 + 1;
                    obj2 = objArrZze[i30];
                    int i90 = i80;
                    if (obj2 instanceof Field) {
                        fieldZzC3 = (Field) obj2;
                    } else {
                        fieldZzC3 = zzC(cls2, (String) obj2);
                        objArrZze[i30] = fieldZzC3;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzC3);
                    iObjectFieldOffset = iObjectFieldOffset3;
                    i22 = i90;
                    zzhauVar = zzhauVar;
                    cls2 = cls2;
                    i20 = i87;
                    strZzd = strZzd;
                    i21 = 0;
                }
                i6 = i28;
                i29 = iCharAt12 + iCharAt12;
                obj = objArrZze[i29];
                if (obj instanceof Field) {
                    fieldZzC2 = (Field) obj;
                } else {
                    fieldZzC2 = zzC(cls2, (String) obj);
                    objArrZze[i29] = fieldZzC2;
                }
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldZzC2);
                i30 = i29 + 1;
                obj2 = objArrZze[i30];
                int i91 = i80;
                if (obj2 instanceof Field) {
                    fieldZzC3 = (Field) obj2;
                } else {
                    fieldZzC3 = zzC(cls2, (String) obj2);
                    objArrZze[i30] = fieldZzC3;
                }
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzC3);
                iObjectFieldOffset = iObjectFieldOffset4;
                i22 = i91;
                zzhauVar = zzhauVar;
                cls2 = cls2;
                i20 = i87;
                strZzd = strZzd;
                i21 = 0;
            } else {
                i19 = i4;
                i6++;
                Field fieldZzC4 = zzC(cls2, (String) objArrZze[i6]);
                if (i78 == 9 || i78 == 17) {
                    int i92 = i69 / 3;
                    objArr[i92 + i92 + 1] = fieldZzC4.getType();
                } else {
                    if (i78 != 27) {
                        if (i78 == 49) {
                            i26 = i6 + 2;
                            i25 = 1;
                        } else if (i78 == 12 || i78 == 30 || i78 == 44) {
                            zzhauVar = zzhauVar;
                            if (zzhauVar.zzc() == 1 || i80 != 0) {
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
                                zzhauVar = zzhauVar;
                            } else {
                                i6 = i94;
                                i66 = i95;
                                i80 = 0;
                            }
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzC4);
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
                                fieldZzC = (Field) obj3;
                            } else {
                                fieldZzC = zzC(cls2, (String) obj3);
                                objArrZze[i101] = fieldZzC;
                            }
                            i21 = iCharAt13 % 32;
                            i20 = i23;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzC);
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
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzC4);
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
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzC4);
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
            zzhauVar = zzhauVar;
            i4 = i19;
            c3 = 55296;
            i36 = i20;
            cls2 = cls3;
        }
        return new zzhal(iArr3, objArr, i4, i7, zzhauVar.zza(), false, iArr, i5, i64, zzhaoVar, zzgzvVar, zzhbnVar, zzgyiVar, zzhadVar);
    }

    private static double zzn(Object obj, long j3) {
        return ((Double) zzhbu.zzh(obj, j3)).doubleValue();
    }

    private static float zzo(Object obj, long j3) {
        return ((Float) zzhbu.zzh(obj, j3)).floatValue();
    }

    private static int zzp(Object obj, long j3) {
        return ((Integer) zzhbu.zzh(obj, j3)).intValue();
    }

    private final int zzq(int i3) {
        if (i3 < this.zze || i3 > this.zzf) {
            return -1;
        }
        return zzs(i3, 0);
    }

    private final int zzr(int i3) {
        return this.zzc[i3 + 2];
    }

    private final int zzs(int i3, int i4) {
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

    private static int zzt(int i3) {
        return (i3 >>> 20) & 255;
    }

    private final int zzu(int i3) {
        return this.zzc[i3 + 1];
    }

    private static long zzv(Object obj, long j3) {
        return ((Long) zzhbu.zzh(obj, j3)).longValue();
    }

    private final zzgzd zzw(int i3) {
        int i4 = i3 / 3;
        return (zzgzd) this.zzd[i4 + i4 + 1];
    }

    private final zzhbb zzx(int i3) {
        Object[] objArr = this.zzd;
        int i4 = i3 / 3;
        int i5 = i4 + i4;
        zzhbb zzhbbVar = (zzhbb) objArr[i5];
        if (zzhbbVar != null) {
            return zzhbbVar;
        }
        zzhbb zzhbbVarZzb = zzhas.zza().zzb((Class) objArr[i5 + 1]);
        this.zzd[i5] = zzhbbVarZzb;
        return zzhbbVarZzb;
    }

    private final Object zzy(Object obj, int i3, Object obj2, zzhbn zzhbnVar, Object obj3) {
        int i4 = this.zzc[i3];
        Object objZzh = zzhbu.zzh(obj, zzu(i3) & 1048575);
        if (objZzh == null || zzw(i3) == null) {
            return obj2;
        }
        throw null;
    }

    private final Object zzz(int i3) {
        int i4 = i3 / 3;
        return this.zzd[i4 + i4];
    }

    /* JADX WARN: Code duplicated, block: B:143:0x038f  */
    /* JADX WARN: Code duplicated, block: B:180:0x0486  */
    @Override // com.google.android.gms.internal.ads.zzhbb
    public final int zza(Object obj) {
        int i3;
        int i4;
        int i5;
        int iZzD;
        int iZzD2;
        int iZzD3;
        int iZzE;
        int iZzD4;
        int iZzD5;
        int iZzd;
        int iZzD6;
        int iZzh;
        int iZzg;
        int size;
        int iZzD7;
        int iZzD8;
        int iZzD9;
        int iZze;
        int iZzD10;
        int iZzD11;
        int iZzy;
        Unsafe unsafe = zzb;
        boolean z2 = false;
        int i6 = 1048575;
        int i7 = 1048575;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        while (i9 < this.zzc.length) {
            int iZzu = zzu(i9);
            int iZzt = zzt(iZzu);
            int[] iArr = this.zzc;
            int i11 = iArr[i9];
            int i12 = iArr[i9 + 2];
            int i13 = i12 & i6;
            if (iZzt <= 17) {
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
            int i14 = iZzu & i6;
            if (iZzt >= zzgyn.zzJ.zza()) {
                zzgyn.zzW.zza();
            }
            long j3 = i14;
            switch (iZzt) {
                case 0:
                    if (zzO(obj, i9, i3, i4, i5)) {
                        iZzD = zzgyc.zzD(i11 << 3);
                        iZzh = iZzD + 8;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 1:
                    if (zzO(obj, i9, i3, i4, i5)) {
                        iZzD2 = zzgyc.zzD(i11 << 3);
                        iZzh = iZzD2 + 4;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 2:
                    if (zzO(obj, i9, i3, i4, i5)) {
                        long j4 = unsafe.getLong(obj, j3);
                        iZzD3 = zzgyc.zzD(i11 << 3);
                        iZzE = zzgyc.zzE(j4);
                        iZzh = iZzD3 + iZzE;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 3:
                    if (zzO(obj, i9, i3, i4, i5)) {
                        long j5 = unsafe.getLong(obj, j3);
                        iZzD3 = zzgyc.zzD(i11 << 3);
                        iZzE = zzgyc.zzE(j5);
                        iZzh = iZzD3 + iZzE;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 4:
                    if (zzO(obj, i9, i3, i4, i5)) {
                        long j6 = unsafe.getInt(obj, j3);
                        iZzD3 = zzgyc.zzD(i11 << 3);
                        iZzE = zzgyc.zzE(j6);
                        iZzh = iZzD3 + iZzE;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 5:
                    if (zzO(obj, i9, i3, i4, i5)) {
                        iZzD = zzgyc.zzD(i11 << 3);
                        iZzh = iZzD + 8;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 6:
                    if (zzO(obj, i9, i3, i4, i5)) {
                        iZzD2 = zzgyc.zzD(i11 << 3);
                        iZzh = iZzD2 + 4;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 7:
                    if (zzO(obj, i9, i3, i4, i5)) {
                        iZzD4 = zzgyc.zzD(i11 << 3);
                        iZzh = iZzD4 + 1;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 8:
                    if (zzO(obj, i9, i3, i4, i5)) {
                        int i15 = i11 << 3;
                        Object object = unsafe.getObject(obj, j3);
                        if (object instanceof zzgxp) {
                            iZzD5 = zzgyc.zzD(i15);
                            iZzd = ((zzgxp) object).zzd();
                            iZzD6 = zzgyc.zzD(iZzd);
                            iZzh = iZzD5 + iZzD6 + iZzd;
                            i10 += iZzh;
                        } else {
                            iZzD3 = zzgyc.zzD(i15);
                            iZzE = zzgyc.zzC((String) object);
                            iZzh = iZzD3 + iZzE;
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
                    if (zzO(obj, i9, i3, i4, i5)) {
                        iZzh = zzhbd.zzh(i11, unsafe.getObject(obj, j3), zzx(i9));
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 10:
                    if (zzO(obj, i9, i3, i4, i5)) {
                        zzgxp zzgxpVar = (zzgxp) unsafe.getObject(obj, j3);
                        iZzD5 = zzgyc.zzD(i11 << 3);
                        iZzd = zzgxpVar.zzd();
                        iZzD6 = zzgyc.zzD(iZzd);
                        iZzh = iZzD5 + iZzD6 + iZzd;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 11:
                    if (zzO(obj, i9, i3, i4, i5)) {
                        int i16 = unsafe.getInt(obj, j3);
                        iZzD3 = zzgyc.zzD(i11 << 3);
                        iZzE = zzgyc.zzD(i16);
                        iZzh = iZzD3 + iZzE;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 12:
                    if (zzO(obj, i9, i3, i4, i5)) {
                        long j7 = unsafe.getInt(obj, j3);
                        iZzD3 = zzgyc.zzD(i11 << 3);
                        iZzE = zzgyc.zzE(j7);
                        iZzh = iZzD3 + iZzE;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 13:
                    if (zzO(obj, i9, i3, i4, i5)) {
                        iZzD2 = zzgyc.zzD(i11 << 3);
                        iZzh = iZzD2 + 4;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 14:
                    if (zzO(obj, i9, i3, i4, i5)) {
                        iZzD = zzgyc.zzD(i11 << 3);
                        iZzh = iZzD + 8;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 15:
                    if (zzO(obj, i9, i3, i4, i5)) {
                        int i17 = unsafe.getInt(obj, j3);
                        iZzD3 = zzgyc.zzD(i11 << 3);
                        iZzE = zzgyc.zzD((i17 >> 31) ^ (i17 + i17));
                        iZzh = iZzD3 + iZzE;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 16:
                    if (zzO(obj, i9, i3, i4, i5)) {
                        long j8 = unsafe.getLong(obj, j3);
                        iZzD3 = zzgyc.zzD(i11 << 3);
                        iZzE = zzgyc.zzE((j8 >> 63) ^ (j8 + j8));
                        iZzh = iZzD3 + iZzE;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 17:
                    if (zzO(obj, i9, i3, i4, i5)) {
                        iZzh = zzgyc.zzy(i11, (zzhai) unsafe.getObject(obj, j3), zzx(i9));
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 18:
                    iZzh = zzhbd.zzd(i11, (List) unsafe.getObject(obj, j3), z2);
                    i10 += iZzh;
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 19:
                    iZzh = zzhbd.zzb(i11, (List) unsafe.getObject(obj, j3), z2);
                    i10 += iZzh;
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(obj, j3);
                    int i18 = zzhbd.zza;
                    if (list.size() == 0) {
                        iZzg = 0;
                    } else {
                        iZzg = zzhbd.zzg(list) + (list.size() * zzgyc.zzD(i11 << 3));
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
                    int i19 = zzhbd.zza;
                    size = list2.size();
                    if (size == 0) {
                        iZzh = 0;
                    } else {
                        iZzD3 = zzhbd.zzl(list2);
                        iZzD7 = zzgyc.zzD(i11 << 3);
                        iZzE = size * iZzD7;
                        iZzh = iZzD3 + iZzE;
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
                    int i20 = zzhbd.zza;
                    size = list3.size();
                    if (size == 0) {
                        iZzh = 0;
                    } else {
                        iZzD3 = zzhbd.zzf(list3);
                        iZzD7 = zzgyc.zzD(i11 << 3);
                        iZzE = size * iZzD7;
                        iZzh = iZzD3 + iZzE;
                    }
                    i10 += iZzh;
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 23:
                    iZzh = zzhbd.zzd(i11, (List) unsafe.getObject(obj, j3), z2);
                    i10 += iZzh;
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 24:
                    iZzh = zzhbd.zzb(i11, (List) unsafe.getObject(obj, j3), z2);
                    i10 += iZzh;
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(obj, j3);
                    int i21 = zzhbd.zza;
                    int size2 = list4.size();
                    if (size2 == 0) {
                        iZzh = 0;
                    } else {
                        iZzh = size2 * (zzgyc.zzD(i11 << 3) + 1);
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
                    int i22 = zzhbd.zza;
                    int size3 = list5.size();
                    if (size3 == 0) {
                        iZzg = 0;
                    } else {
                        iZzg = zzgyc.zzD(i11 << 3) * size3;
                        if (list5 instanceof zzgzu) {
                            zzgzu zzgzuVar = (zzgzu) list5;
                            for (int i23 = 0; i23 < size3; i23++) {
                                Object objZzc = zzgzuVar.zzc();
                                if (objZzc instanceof zzgxp) {
                                    int iZzd2 = ((zzgxp) objZzc).zzd();
                                    iZzg += zzgyc.zzD(iZzd2) + iZzd2;
                                } else {
                                    iZzg += zzgyc.zzC((String) objZzc);
                                }
                            }
                        } else {
                            for (int i24 = 0; i24 < size3; i24++) {
                                Object obj2 = list5.get(i24);
                                if (obj2 instanceof zzgxp) {
                                    int iZzd3 = ((zzgxp) obj2).zzd();
                                    iZzg += zzgyc.zzD(iZzd3) + iZzd3;
                                } else {
                                    iZzg += zzgyc.zzC((String) obj2);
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
                    zzhbb zzhbbVarZzx = zzx(i9);
                    int i25 = zzhbd.zza;
                    int size4 = list6.size();
                    if (size4 == 0) {
                        iZzD8 = 0;
                    } else {
                        iZzD8 = zzgyc.zzD(i11 << 3) * size4;
                        for (int i26 = 0; i26 < size4; i26++) {
                            Object obj3 = list6.get(i26);
                            if (obj3 instanceof zzgzt) {
                                int iZza = ((zzgzt) obj3).zza();
                                iZzD8 += zzgyc.zzD(iZza) + iZza;
                            } else {
                                iZzD8 += zzgyc.zzA((zzhai) obj3, zzhbbVarZzx);
                            }
                        }
                    }
                    i10 += iZzD8;
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case Service.MONITORING_FIELD_NUMBER /* 28 */:
                    List list7 = (List) unsafe.getObject(obj, j3);
                    int i27 = zzhbd.zza;
                    int size5 = list7.size();
                    if (size5 == 0) {
                        iZzD9 = 0;
                    } else {
                        iZzD9 = size5 * zzgyc.zzD(i11 << 3);
                        for (int i28 = 0; i28 < list7.size(); i28++) {
                            int iZzd4 = ((zzgxp) list7.get(i28)).zzd();
                            iZzD9 += zzgyc.zzD(iZzd4) + iZzd4;
                        }
                    }
                    i10 += iZzD9;
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 29:
                    List list8 = (List) unsafe.getObject(obj, j3);
                    int i29 = zzhbd.zza;
                    size = list8.size();
                    if (size == 0) {
                        iZzh = 0;
                    } else {
                        iZzD3 = zzhbd.zzk(list8);
                        iZzD7 = zzgyc.zzD(i11 << 3);
                        iZzE = size * iZzD7;
                        iZzh = iZzD3 + iZzE;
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
                    int i30 = zzhbd.zza;
                    size = list9.size();
                    if (size == 0) {
                        iZzh = 0;
                    } else {
                        iZzD3 = zzhbd.zza(list9);
                        iZzD7 = zzgyc.zzD(i11 << 3);
                        iZzE = size * iZzD7;
                        iZzh = iZzD3 + iZzE;
                    }
                    i10 += iZzh;
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                    iZzh = zzhbd.zzb(i11, (List) unsafe.getObject(obj, j3), z2);
                    i10 += iZzh;
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 32:
                    iZzh = zzhbd.zzd(i11, (List) unsafe.getObject(obj, j3), z2);
                    i10 += iZzh;
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(obj, j3);
                    int i31 = zzhbd.zza;
                    size = list10.size();
                    if (size == 0) {
                        iZzh = 0;
                    } else {
                        iZzD3 = zzhbd.zzi(list10);
                        iZzD7 = zzgyc.zzD(i11 << 3);
                        iZzE = size * iZzD7;
                        iZzh = iZzD3 + iZzE;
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
                    int i32 = zzhbd.zza;
                    size = list11.size();
                    if (size == 0) {
                        iZzh = 0;
                    } else {
                        iZzD3 = zzhbd.zzj(list11);
                        iZzD7 = zzgyc.zzD(i11 << 3);
                        iZzE = size * iZzD7;
                        iZzh = iZzD3 + iZzE;
                    }
                    i10 += iZzh;
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case C24020c9.f164483J /* 35 */:
                    iZze = zzhbd.zze((List) unsafe.getObject(obj, j3));
                    if (iZze > 0) {
                        iZzD10 = zzgyc.zzD(i11 << 3);
                        iZzD11 = zzgyc.zzD(iZze);
                        iZzD9 = iZzD10 + iZzD11 + iZze;
                        i10 += iZzD9;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 36:
                    iZze = zzhbd.zzc((List) unsafe.getObject(obj, j3));
                    if (iZze > 0) {
                        iZzD10 = zzgyc.zzD(i11 << 3);
                        iZzD11 = zzgyc.zzD(iZze);
                        iZzD9 = iZzD10 + iZzD11 + iZze;
                        i10 += iZzD9;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 37:
                    iZze = zzhbd.zzg((List) unsafe.getObject(obj, j3));
                    if (iZze > 0) {
                        iZzD10 = zzgyc.zzD(i11 << 3);
                        iZzD11 = zzgyc.zzD(iZze);
                        iZzD9 = iZzD10 + iZzD11 + iZze;
                        i10 += iZzD9;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case C24020c9.f164484K /* 38 */:
                    iZze = zzhbd.zzl((List) unsafe.getObject(obj, j3));
                    if (iZze > 0) {
                        iZzD10 = zzgyc.zzD(i11 << 3);
                        iZzD11 = zzgyc.zzD(iZze);
                        iZzD9 = iZzD10 + iZzD11 + iZze;
                        i10 += iZzD9;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                    iZze = zzhbd.zzf((List) unsafe.getObject(obj, j3));
                    if (iZze > 0) {
                        iZzD10 = zzgyc.zzD(i11 << 3);
                        iZzD11 = zzgyc.zzD(iZze);
                        iZzD9 = iZzD10 + iZzD11 + iZze;
                        i10 += iZzD9;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 40:
                    iZze = zzhbd.zze((List) unsafe.getObject(obj, j3));
                    if (iZze > 0) {
                        iZzD10 = zzgyc.zzD(i11 << 3);
                        iZzD11 = zzgyc.zzD(iZze);
                        iZzD9 = iZzD10 + iZzD11 + iZze;
                        i10 += iZzD9;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 41:
                    iZze = zzhbd.zzc((List) unsafe.getObject(obj, j3));
                    if (iZze > 0) {
                        iZzD10 = zzgyc.zzD(i11 << 3);
                        iZzD11 = zzgyc.zzD(iZze);
                        iZzD9 = iZzD10 + iZzD11 + iZze;
                        i10 += iZzD9;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 42:
                    List list12 = (List) unsafe.getObject(obj, j3);
                    int i33 = zzhbd.zza;
                    iZze = list12.size();
                    if (iZze > 0) {
                        iZzD10 = zzgyc.zzD(i11 << 3);
                        iZzD11 = zzgyc.zzD(iZze);
                        iZzD9 = iZzD10 + iZzD11 + iZze;
                        i10 += iZzD9;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 43:
                    iZze = zzhbd.zzk((List) unsafe.getObject(obj, j3));
                    if (iZze > 0) {
                        iZzD10 = zzgyc.zzD(i11 << 3);
                        iZzD11 = zzgyc.zzD(iZze);
                        iZzD9 = iZzD10 + iZzD11 + iZze;
                        i10 += iZzD9;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 44:
                    iZze = zzhbd.zza((List) unsafe.getObject(obj, j3));
                    if (iZze > 0) {
                        iZzD10 = zzgyc.zzD(i11 << 3);
                        iZzD11 = zzgyc.zzD(iZze);
                        iZzD9 = iZzD10 + iZzD11 + iZze;
                        i10 += iZzD9;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 45:
                    iZze = zzhbd.zzc((List) unsafe.getObject(obj, j3));
                    if (iZze > 0) {
                        iZzD10 = zzgyc.zzD(i11 << 3);
                        iZzD11 = zzgyc.zzD(iZze);
                        iZzD9 = iZzD10 + iZzD11 + iZze;
                        i10 += iZzD9;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 46:
                    iZze = zzhbd.zze((List) unsafe.getObject(obj, j3));
                    if (iZze > 0) {
                        iZzD10 = zzgyc.zzD(i11 << 3);
                        iZzD11 = zzgyc.zzD(iZze);
                        iZzD9 = iZzD10 + iZzD11 + iZze;
                        i10 += iZzD9;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 47:
                    iZze = zzhbd.zzi((List) unsafe.getObject(obj, j3));
                    if (iZze > 0) {
                        iZzD10 = zzgyc.zzD(i11 << 3);
                        iZzD11 = zzgyc.zzD(iZze);
                        iZzD9 = iZzD10 + iZzD11 + iZze;
                        i10 += iZzD9;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 48:
                    iZze = zzhbd.zzj((List) unsafe.getObject(obj, j3));
                    if (iZze > 0) {
                        iZzD10 = zzgyc.zzD(i11 << 3);
                        iZzD11 = zzgyc.zzD(iZze);
                        iZzD9 = iZzD10 + iZzD11 + iZze;
                        i10 += iZzD9;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 49:
                    List list13 = (List) unsafe.getObject(obj, j3);
                    zzhbb zzhbbVarZzx2 = zzx(i9);
                    int i34 = zzhbd.zza;
                    int size6 = list13.size();
                    if (size6 == 0) {
                        iZzy = 0;
                    } else {
                        iZzy = 0;
                        for (int i35 = 0; i35 < size6; i35++) {
                            iZzy += zzgyc.zzy(i11, (zzhai) list13.get(i35), zzhbbVarZzx2);
                        }
                    }
                    i10 += iZzy;
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 50:
                    zzhac zzhacVar = (zzhac) unsafe.getObject(obj, j3);
                    if (zzhacVar.isEmpty()) {
                        continue;
                    } else {
                        Iterator it = zzhacVar.entrySet().iterator();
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
                    if (zzR(obj, i11, i9)) {
                        iZzD = zzgyc.zzD(i11 << 3);
                        iZzh = iZzD + 8;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case IronSourceConstants.SET_USER_ID /* 52 */:
                    if (zzR(obj, i11, i9)) {
                        iZzD2 = zzgyc.zzD(i11 << 3);
                        iZzh = iZzD2 + 4;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                    if (zzR(obj, i11, i9)) {
                        long jZzv = zzv(obj, j3);
                        iZzD3 = zzgyc.zzD(i11 << 3);
                        iZzE = zzgyc.zzE(jZzv);
                        iZzh = iZzD3 + iZzE;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                    if (zzR(obj, i11, i9)) {
                        long jZzv2 = zzv(obj, j3);
                        iZzD3 = zzgyc.zzD(i11 << 3);
                        iZzE = zzgyc.zzE(jZzv2);
                        iZzh = iZzD3 + iZzE;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                    if (zzR(obj, i11, i9)) {
                        long jZzp = zzp(obj, j3);
                        iZzD3 = zzgyc.zzD(i11 << 3);
                        iZzE = zzgyc.zzE(jZzp);
                        iZzh = iZzD3 + iZzE;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                    if (zzR(obj, i11, i9)) {
                        iZzD = zzgyc.zzD(i11 << 3);
                        iZzh = iZzD + 8;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                    if (zzR(obj, i11, i9)) {
                        iZzD2 = zzgyc.zzD(i11 << 3);
                        iZzh = iZzD2 + 4;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 58:
                    if (zzR(obj, i11, i9)) {
                        iZzD4 = zzgyc.zzD(i11 << 3);
                        iZzh = iZzD4 + 1;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 59:
                    if (zzR(obj, i11, i9)) {
                        int i36 = i11 << 3;
                        Object object2 = unsafe.getObject(obj, j3);
                        if (object2 instanceof zzgxp) {
                            iZzD5 = zzgyc.zzD(i36);
                            iZzd = ((zzgxp) object2).zzd();
                            iZzD6 = zzgyc.zzD(iZzd);
                            iZzh = iZzD5 + iZzD6 + iZzd;
                            i10 += iZzh;
                        } else {
                            iZzD3 = zzgyc.zzD(i36);
                            iZzE = zzgyc.zzC((String) object2);
                            iZzh = iZzD3 + iZzE;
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
                    if (zzR(obj, i11, i9)) {
                        iZzh = zzhbd.zzh(i11, unsafe.getObject(obj, j3), zzx(i9));
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 61:
                    if (zzR(obj, i11, i9)) {
                        zzgxp zzgxpVar2 = (zzgxp) unsafe.getObject(obj, j3);
                        iZzD5 = zzgyc.zzD(i11 << 3);
                        iZzd = zzgxpVar2.zzd();
                        iZzD6 = zzgyc.zzD(iZzd);
                        iZzh = iZzD5 + iZzD6 + iZzd;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case IronSourceConstants.RETRY_LIMIT /* 62 */:
                    if (zzR(obj, i11, i9)) {
                        int iZzp = zzp(obj, j3);
                        iZzD3 = zzgyc.zzD(i11 << 3);
                        iZzE = zzgyc.zzD(iZzp);
                        iZzh = iZzD3 + iZzE;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 63:
                    if (zzR(obj, i11, i9)) {
                        long jZzp2 = zzp(obj, j3);
                        iZzD3 = zzgyc.zzD(i11 << 3);
                        iZzE = zzgyc.zzE(jZzp2);
                        iZzh = iZzD3 + iZzE;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 64:
                    if (zzR(obj, i11, i9)) {
                        iZzD2 = zzgyc.zzD(i11 << 3);
                        iZzh = iZzD2 + 4;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (zzR(obj, i11, i9)) {
                        iZzD = zzgyc.zzD(i11 << 3);
                        iZzh = iZzD + 8;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 66:
                    if (zzR(obj, i11, i9)) {
                        int iZzp2 = zzp(obj, j3);
                        iZzD3 = zzgyc.zzD(i11 << 3);
                        iZzE = zzgyc.zzD((iZzp2 >> 31) ^ (iZzp2 + iZzp2));
                        iZzh = iZzD3 + iZzE;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 67:
                    if (zzR(obj, i11, i9)) {
                        long jZzv3 = zzv(obj, j3);
                        iZzD3 = zzgyc.zzD(i11 << 3);
                        iZzE = zzgyc.zzE((jZzv3 >> 63) ^ (jZzv3 + jZzv3));
                        iZzh = iZzD3 + iZzE;
                        i10 += iZzh;
                    }
                    i9 += 3;
                    i7 = i3;
                    i8 = i4;
                    z2 = false;
                    i6 = 1048575;
                    break;
                case 68:
                    if (zzR(obj, i11, i9)) {
                        iZzh = zzgyc.zzy(i11, (zzhai) unsafe.getObject(obj, j3), zzx(i9));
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
        int iZza2 = i10 + ((zzgyx) obj).zzt.zza();
        if (!this.zzh) {
            return iZza2;
        }
        zzgym zzgymVar = ((zzgyt) obj).zza;
        int iZzc = zzgymVar.zza.zzc();
        int iZzc2 = 0;
        for (int i37 = 0; i37 < iZzc; i37++) {
            Map.Entry entryZzg = zzgymVar.zza.zzg(i37);
            iZzc2 += zzgym.zzc((zzgyl) ((zzhbf) entryZzg).zza(), entryZzg.getValue());
        }
        for (Map.Entry entry2 : zzgymVar.zza.zzd()) {
            iZzc2 += zzgym.zzc((zzgyl) entry2.getKey(), entry2.getValue());
        }
        return iZza2 + iZzc2;
    }

    @Override // com.google.android.gms.internal.ads.zzhbb
    public final int zzb(Object obj) {
        int i3;
        long jDoubleToLongBits;
        int i4;
        int iFloatToIntBits;
        int i5;
        int i6 = 0;
        for (int i7 = 0; i7 < this.zzc.length; i7 += 3) {
            int iZzu = zzu(i7);
            int[] iArr = this.zzc;
            int i8 = 1048575 & iZzu;
            int iZzt = zzt(iZzu);
            int i9 = iArr[i7];
            long j3 = i8;
            int iHashCode = 37;
            switch (iZzt) {
                case 0:
                    i3 = i6 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(zzhbu.zzb(obj, j3));
                    byte[] bArr = zzgzk.zzb;
                    i6 = i3 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 1:
                    i4 = i6 * 53;
                    iFloatToIntBits = Float.floatToIntBits(zzhbu.zzc(obj, j3));
                    i6 = i4 + iFloatToIntBits;
                    break;
                case 2:
                    i3 = i6 * 53;
                    jDoubleToLongBits = zzhbu.zzf(obj, j3);
                    byte[] bArr2 = zzgzk.zzb;
                    i6 = i3 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 3:
                    i3 = i6 * 53;
                    jDoubleToLongBits = zzhbu.zzf(obj, j3);
                    byte[] bArr3 = zzgzk.zzb;
                    i6 = i3 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 4:
                    i4 = i6 * 53;
                    iFloatToIntBits = zzhbu.zzd(obj, j3);
                    i6 = i4 + iFloatToIntBits;
                    break;
                case 5:
                    i3 = i6 * 53;
                    jDoubleToLongBits = zzhbu.zzf(obj, j3);
                    byte[] bArr4 = zzgzk.zzb;
                    i6 = i3 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 6:
                    i4 = i6 * 53;
                    iFloatToIntBits = zzhbu.zzd(obj, j3);
                    i6 = i4 + iFloatToIntBits;
                    break;
                case 7:
                    i4 = i6 * 53;
                    iFloatToIntBits = zzgzk.zza(zzhbu.zzz(obj, j3));
                    i6 = i4 + iFloatToIntBits;
                    break;
                case 8:
                    i4 = i6 * 53;
                    iFloatToIntBits = ((String) zzhbu.zzh(obj, j3)).hashCode();
                    i6 = i4 + iFloatToIntBits;
                    break;
                case 9:
                    i5 = i6 * 53;
                    Object objZzh = zzhbu.zzh(obj, j3);
                    if (objZzh != null) {
                        iHashCode = objZzh.hashCode();
                    }
                    i6 = i5 + iHashCode;
                    break;
                case 10:
                    i4 = i6 * 53;
                    iFloatToIntBits = zzhbu.zzh(obj, j3).hashCode();
                    i6 = i4 + iFloatToIntBits;
                    break;
                case 11:
                    i4 = i6 * 53;
                    iFloatToIntBits = zzhbu.zzd(obj, j3);
                    i6 = i4 + iFloatToIntBits;
                    break;
                case 12:
                    i4 = i6 * 53;
                    iFloatToIntBits = zzhbu.zzd(obj, j3);
                    i6 = i4 + iFloatToIntBits;
                    break;
                case 13:
                    i4 = i6 * 53;
                    iFloatToIntBits = zzhbu.zzd(obj, j3);
                    i6 = i4 + iFloatToIntBits;
                    break;
                case 14:
                    i3 = i6 * 53;
                    jDoubleToLongBits = zzhbu.zzf(obj, j3);
                    byte[] bArr5 = zzgzk.zzb;
                    i6 = i3 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 15:
                    i4 = i6 * 53;
                    iFloatToIntBits = zzhbu.zzd(obj, j3);
                    i6 = i4 + iFloatToIntBits;
                    break;
                case 16:
                    i3 = i6 * 53;
                    jDoubleToLongBits = zzhbu.zzf(obj, j3);
                    byte[] bArr6 = zzgzk.zzb;
                    i6 = i3 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 17:
                    i5 = i6 * 53;
                    Object objZzh2 = zzhbu.zzh(obj, j3);
                    if (objZzh2 != null) {
                        iHashCode = objZzh2.hashCode();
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
                    iFloatToIntBits = zzhbu.zzh(obj, j3).hashCode();
                    i6 = i4 + iFloatToIntBits;
                    break;
                case 50:
                    i4 = i6 * 53;
                    iFloatToIntBits = zzhbu.zzh(obj, j3).hashCode();
                    i6 = i4 + iFloatToIntBits;
                    break;
                case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                    if (zzR(obj, i9, i7)) {
                        i3 = i6 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(zzn(obj, j3));
                        byte[] bArr7 = zzgzk.zzb;
                        i6 = i3 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case IronSourceConstants.SET_USER_ID /* 52 */:
                    if (zzR(obj, i9, i7)) {
                        i4 = i6 * 53;
                        iFloatToIntBits = Float.floatToIntBits(zzo(obj, j3));
                        i6 = i4 + iFloatToIntBits;
                    }
                    break;
                case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                    if (zzR(obj, i9, i7)) {
                        i3 = i6 * 53;
                        jDoubleToLongBits = zzv(obj, j3);
                        byte[] bArr8 = zzgzk.zzb;
                        i6 = i3 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                    if (zzR(obj, i9, i7)) {
                        i3 = i6 * 53;
                        jDoubleToLongBits = zzv(obj, j3);
                        byte[] bArr9 = zzgzk.zzb;
                        i6 = i3 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                    if (zzR(obj, i9, i7)) {
                        i4 = i6 * 53;
                        iFloatToIntBits = zzp(obj, j3);
                        i6 = i4 + iFloatToIntBits;
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                    if (zzR(obj, i9, i7)) {
                        i3 = i6 * 53;
                        jDoubleToLongBits = zzv(obj, j3);
                        byte[] bArr10 = zzgzk.zzb;
                        i6 = i3 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                    if (zzR(obj, i9, i7)) {
                        i4 = i6 * 53;
                        iFloatToIntBits = zzp(obj, j3);
                        i6 = i4 + iFloatToIntBits;
                    }
                    break;
                case 58:
                    if (zzR(obj, i9, i7)) {
                        i4 = i6 * 53;
                        iFloatToIntBits = zzgzk.zza(zzS(obj, j3));
                        i6 = i4 + iFloatToIntBits;
                    }
                    break;
                case 59:
                    if (zzR(obj, i9, i7)) {
                        i4 = i6 * 53;
                        iFloatToIntBits = ((String) zzhbu.zzh(obj, j3)).hashCode();
                        i6 = i4 + iFloatToIntBits;
                    }
                    break;
                case C13864o6.f102389f /* 60 */:
                    if (zzR(obj, i9, i7)) {
                        i4 = i6 * 53;
                        iFloatToIntBits = zzhbu.zzh(obj, j3).hashCode();
                        i6 = i4 + iFloatToIntBits;
                    }
                    break;
                case 61:
                    if (zzR(obj, i9, i7)) {
                        i4 = i6 * 53;
                        iFloatToIntBits = zzhbu.zzh(obj, j3).hashCode();
                        i6 = i4 + iFloatToIntBits;
                    }
                    break;
                case IronSourceConstants.RETRY_LIMIT /* 62 */:
                    if (zzR(obj, i9, i7)) {
                        i4 = i6 * 53;
                        iFloatToIntBits = zzp(obj, j3);
                        i6 = i4 + iFloatToIntBits;
                    }
                    break;
                case 63:
                    if (zzR(obj, i9, i7)) {
                        i4 = i6 * 53;
                        iFloatToIntBits = zzp(obj, j3);
                        i6 = i4 + iFloatToIntBits;
                    }
                    break;
                case 64:
                    if (zzR(obj, i9, i7)) {
                        i4 = i6 * 53;
                        iFloatToIntBits = zzp(obj, j3);
                        i6 = i4 + iFloatToIntBits;
                    }
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (zzR(obj, i9, i7)) {
                        i3 = i6 * 53;
                        jDoubleToLongBits = zzv(obj, j3);
                        byte[] bArr11 = zzgzk.zzb;
                        i6 = i3 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 66:
                    if (zzR(obj, i9, i7)) {
                        i4 = i6 * 53;
                        iFloatToIntBits = zzp(obj, j3);
                        i6 = i4 + iFloatToIntBits;
                    }
                    break;
                case 67:
                    if (zzR(obj, i9, i7)) {
                        i3 = i6 * 53;
                        jDoubleToLongBits = zzv(obj, j3);
                        byte[] bArr12 = zzgzk.zzb;
                        i6 = i3 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 68:
                    if (zzR(obj, i9, i7)) {
                        i4 = i6 * 53;
                        iFloatToIntBits = zzhbu.zzh(obj, j3).hashCode();
                        i6 = i4 + iFloatToIntBits;
                    }
                    break;
            }
        }
        int iHashCode2 = (i6 * 53) + ((zzgyx) obj).zzt.hashCode();
        return this.zzh ? (iHashCode2 * 53) + ((zzgyt) obj).zza.zza.hashCode() : iHashCode2;
    }

    /* JADX WARN: Code duplicated, block: B:392:0x0956 A[PHI: r6 r7 r8 r10 r11 r12 r19
      0x0956: PHI (r6v26 com.google.android.gms.internal.ads.zzgxd) = 
      (r6v8 com.google.android.gms.internal.ads.zzgxd)
      (r6v10 com.google.android.gms.internal.ads.zzgxd)
      (r6v11 com.google.android.gms.internal.ads.zzgxd)
      (r6v13 com.google.android.gms.internal.ads.zzgxd)
      (r6v19 com.google.android.gms.internal.ads.zzgxd)
      (r12v7 com.google.android.gms.internal.ads.zzgxd)
      (r6v31 com.google.android.gms.internal.ads.zzgxd)
     binds: [B:386:0x092b, B:370:0x08cc, B:354:0x0875, B:337:0x080d, B:275:0x06ed, B:171:0x04fb, B:154:0x0496] A[DONT_GENERATE, DONT_INLINE]
      0x0956: PHI (r7v29 int) = (r7v8 int), (r7v10 int), (r7v11 int), (r7v13 int), (r7v19 int), (r7v26 int), (r7v35 int) binds: [B:386:0x092b, B:370:0x08cc, B:354:0x0875, B:337:0x080d, B:275:0x06ed, B:171:0x04fb, B:154:0x0496] A[DONT_GENERATE, DONT_INLINE]
      0x0956: PHI (r8v79 sun.misc.Unsafe) = 
      (r8v22 sun.misc.Unsafe)
      (r8v24 sun.misc.Unsafe)
      (r8v25 sun.misc.Unsafe)
      (r8v27 sun.misc.Unsafe)
      (r8v57 sun.misc.Unsafe)
      (r8v78 sun.misc.Unsafe)
      (r8v82 sun.misc.Unsafe)
     binds: [B:386:0x092b, B:370:0x08cc, B:354:0x0875, B:337:0x080d, B:275:0x06ed, B:171:0x04fb, B:154:0x0496] A[DONT_GENERATE, DONT_INLINE]
      0x0956: PHI (r10v41 int) = (r10v16 int), (r10v18 int), (r10v19 int), (r10v21 int), (r10v32 int), (r10v40 int), (r10v46 int) binds: [B:386:0x092b, B:370:0x08cc, B:354:0x0875, B:337:0x080d, B:275:0x06ed, B:171:0x04fb, B:154:0x0496] A[DONT_GENERATE, DONT_INLINE]
      0x0956: PHI (r11v41 int) = (r11v16 int), (r11v18 int), (r11v19 int), (r11v21 int), (r11v24 int), (r11v38 int), (r11v49 int) binds: [B:386:0x092b, B:370:0x08cc, B:354:0x0875, B:337:0x080d, B:275:0x06ed, B:171:0x04fb, B:154:0x0496] A[DONT_GENERATE, DONT_INLINE]
      0x0956: PHI (r12v27 int) = (r12v8 int), (r12v10 int), (r12v11 int), (r12v13 int), (r12v17 int), (r12v26 int), (r12v30 int) binds: [B:386:0x092b, B:370:0x08cc, B:354:0x0875, B:337:0x080d, B:275:0x06ed, B:171:0x04fb, B:154:0x0496] A[DONT_GENERATE, DONT_INLINE]
      0x0956: PHI (r19v24 int) = (r19v3 int), (r19v5 int), (r19v6 int), (r19v10 int), (r19v16 int), (r8v21 int), (r19v29 int) binds: [B:386:0x092b, B:370:0x08cc, B:354:0x0875, B:337:0x080d, B:275:0x06ed, B:171:0x04fb, B:154:0x0496] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:394:0x0959  */
    /* JADX WARN: Code duplicated, block: B:396:0x096e  */
    /* JADX WARN: Code duplicated, block: B:482:0x0c80 A[PHI: r0 r2 r8 r10 r22 r35
      0x0c80: PHI (r0v170 int) = (r0v140 int), (r0v141 int), (r0v147 int), (r0v152 int), (r0v160 int), (r0v166 int), (r0v171 int) binds: [B:480:0x0c69, B:477:0x0c43, B:456:0x0b7c, B:440:0x0b29, B:421:0x0a6d, B:415:0x0a31, B:410:0x09eb] A[DONT_GENERATE, DONT_INLINE]
      0x0c80: PHI (r2v74 com.google.android.gms.internal.ads.zzgxd) = 
      (r2v57 com.google.android.gms.internal.ads.zzgxd)
      (r2v58 com.google.android.gms.internal.ads.zzgxd)
      (r2v64 com.google.android.gms.internal.ads.zzgxd)
      (r2v67 com.google.android.gms.internal.ads.zzgxd)
      (r2v70 com.google.android.gms.internal.ads.zzgxd)
      (r2v72 com.google.android.gms.internal.ads.zzgxd)
      (r2v75 com.google.android.gms.internal.ads.zzgxd)
     binds: [B:480:0x0c69, B:477:0x0c43, B:456:0x0b7c, B:440:0x0b29, B:421:0x0a6d, B:415:0x0a31, B:410:0x09eb] A[DONT_GENERATE, DONT_INLINE]
      0x0c80: PHI (r8v110 int) = (r8v85 int), (r8v86 int), (r8v92 int), (r8v95 int), (r8v99 int), (r8v104 int), (r8v111 int) binds: [B:480:0x0c69, B:477:0x0c43, B:456:0x0b7c, B:440:0x0b29, B:421:0x0a6d, B:415:0x0a31, B:410:0x09eb] A[DONT_GENERATE, DONT_INLINE]
      0x0c80: PHI (r10v81 int) = (r10v48 int), (r10v49 int), (r10v55 int), (r10v60 int), (r10v70 int), (r10v76 int), (r10v82 int) binds: [B:480:0x0c69, B:477:0x0c43, B:456:0x0b7c, B:440:0x0b29, B:421:0x0a6d, B:415:0x0a31, B:410:0x09eb] A[DONT_GENERATE, DONT_INLINE]
      0x0c80: PHI (r22v24 int) = (r22v6 int), (r22v7 int), (r22v13 int), (r22v16 int), (r22v18 int), (r22v21 int), (r22v25 int) binds: [B:480:0x0c69, B:477:0x0c43, B:456:0x0b7c, B:440:0x0b29, B:421:0x0a6d, B:415:0x0a31, B:410:0x09eb] A[DONT_GENERATE, DONT_INLINE]
      0x0c80: PHI (r35v32 sun.misc.Unsafe) = 
      (r35v10 sun.misc.Unsafe)
      (r35v11 sun.misc.Unsafe)
      (r35v17 sun.misc.Unsafe)
      (r35v20 sun.misc.Unsafe)
      (r35v24 sun.misc.Unsafe)
      (r35v29 sun.misc.Unsafe)
      (r35v33 sun.misc.Unsafe)
     binds: [B:480:0x0c69, B:477:0x0c43, B:456:0x0b7c, B:440:0x0b29, B:421:0x0a6d, B:415:0x0a31, B:410:0x09eb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:499:0x0cdb  */
    /* JADX WARN: Code duplicated, block: B:556:0x0c83 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:593:0x0c95 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    final int zzc(Object obj, byte[] bArr, int i3, int i4, int i5, zzgxd zzgxdVar) throws IOException {
        int i6;
        Unsafe unsafe;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int iZzg;
        int i12;
        int i13;
        zzgxd zzgxdVar2;
        Unsafe unsafe2;
        int i14;
        int i15;
        int i16;
        int i17;
        Unsafe unsafe3;
        int i18;
        int i19;
        Unsafe unsafe4;
        int i20;
        int i21;
        int i22;
        int iZzf;
        int iZzh;
        int iZzk;
        Object[] objArr;
        int i23;
        int iZzj;
        int i24;
        int i25;
        int iZzk2;
        int i26;
        int i27;
        zzgxd zzgxdVar3;
        int i28;
        int iZza;
        int i29;
        int i30;
        int i31;
        zzgxd zzgxdVar4;
        int iZzh2;
        int i32;
        int iZzh3;
        Unsafe unsafe5;
        zzhal<T> zzhalVar = this;
        Object obj2 = obj;
        byte[] bArr2 = bArr;
        i4 = i4;
        i5 = i5;
        zzgxd zzgxdVar5 = zzgxdVar;
        int i33 = 3;
        zzD(obj);
        Unsafe unsafe6 = zzb;
        int i34 = -1;
        int iZze = i3;
        int i35 = -1;
        int iZzs = 0;
        int i36 = 1048575;
        int i37 = 0;
        int i38 = 0;
        while (true) {
            if (iZze < i4) {
                int iZzi = iZze + 1;
                int i39 = bArr2[iZze];
                if (i39 < 0) {
                    iZzi = zzgxe.zzi(i39, bArr2, iZzi, zzgxdVar5);
                    i39 = zzgxdVar5.zza;
                }
                int i40 = i39 >>> 3;
                iZzs = i40 > i35 ? (i40 < zzhalVar.zze || i40 > zzhalVar.zzf) ? -1 : zzhalVar.zzs(i40, iZzs / i33) : zzhalVar.zzq(i40);
                if (iZzs == i34) {
                    i5 = i5;
                    i9 = i39;
                    i10 = i40;
                    unsafe = unsafe6;
                    i11 = 0;
                } else {
                    int i41 = i39 & 7;
                    int[] iArr = zzhalVar.zzc;
                    int i42 = iArr[iZzs + 1];
                    int iZzt = zzt(i42);
                    long j3 = i42 & 1048575;
                    int i43 = i39;
                    if (iZzt <= 17) {
                        int i44 = iArr[iZzs + 2];
                        int i45 = 1 << (i44 >>> 20);
                        int i46 = 1048575;
                        int i47 = i44 & 1048575;
                        if (i47 != i36) {
                            if (i36 != 1048575) {
                                unsafe6.putInt(obj2, i36, i37);
                                i46 = 1048575;
                            }
                            i29 = i47 == i46 ? 0 : unsafe6.getInt(obj2, i47);
                            i36 = i47;
                        } else {
                            i29 = i37;
                            i36 = i36;
                        }
                        switch (iZzt) {
                            case 0:
                                zzgxdVar4 = zzgxdVar;
                                i31 = i40;
                                i30 = i43 == true ? 1 : 0;
                                if (i41 == 1) {
                                    iZzh2 = iZzi + 8;
                                    i29 |= i45;
                                    zzhbu.zzr(obj2, j3, Double.longBitsToDouble(zzgxe.zzn(bArr2, iZzi)));
                                    zzgxdVar5 = zzgxdVar4;
                                    i38 = i30;
                                    i35 = i31;
                                    i34 = -1;
                                    iZze = iZzh2;
                                    i37 = i29;
                                    i33 = 3;
                                } else {
                                    zzgxdVar5 = zzgxdVar4;
                                    i9 = i30;
                                    unsafe = unsafe6;
                                    i36 = i36;
                                    i37 = i29;
                                    i11 = iZzs;
                                    i10 = i31;
                                }
                                break;
                            case 1:
                                zzgxdVar4 = zzgxdVar;
                                i31 = i40;
                                i30 = i43 == true ? 1 : 0;
                                if (i41 == 5) {
                                    iZzh2 = iZzi + 4;
                                    i29 |= i45;
                                    zzhbu.zzs(obj2, j3, Float.intBitsToFloat(zzgxe.zzb(bArr2, iZzi)));
                                    zzgxdVar5 = zzgxdVar4;
                                    i38 = i30;
                                    i35 = i31;
                                    i34 = -1;
                                    iZze = iZzh2;
                                    i37 = i29;
                                    i33 = 3;
                                } else {
                                    zzgxdVar5 = zzgxdVar4;
                                    i9 = i30;
                                    unsafe = unsafe6;
                                    i36 = i36;
                                    i37 = i29;
                                    i11 = iZzs;
                                    i10 = i31;
                                }
                                break;
                            case 2:
                            case 3:
                                zzgxdVar4 = zzgxdVar;
                                i31 = i40;
                                i30 = i43 == true ? 1 : 0;
                                if (i41 == 0) {
                                    int i48 = i29 | i45;
                                    int iZzk3 = zzgxe.zzk(bArr2, iZzi, zzgxdVar4);
                                    unsafe6.putLong(obj, j3, zzgxdVar4.zzb);
                                    i4 = i4;
                                    i5 = i5;
                                    zzgxdVar5 = zzgxdVar4;
                                    i38 = i30 == true ? 1 : 0;
                                    iZze = iZzk3;
                                    i36 = i36;
                                    i33 = 3;
                                    i34 = -1;
                                    i37 = i48;
                                    i35 = i31;
                                } else {
                                    zzgxdVar5 = zzgxdVar4;
                                    i9 = i30;
                                    unsafe = unsafe6;
                                    i36 = i36;
                                    i37 = i29;
                                    i11 = iZzs;
                                    i10 = i31;
                                }
                                break;
                            case 4:
                            case 11:
                                zzgxdVar4 = zzgxdVar;
                                i31 = i40;
                                i30 = i43 == true ? 1 : 0;
                                if (i41 == 0) {
                                    i32 = i29 | i45;
                                    iZzh3 = zzgxe.zzh(bArr2, iZzi, zzgxdVar4);
                                    unsafe6.putInt(obj2, j3, zzgxdVar4.zza);
                                    zzgxdVar5 = zzgxdVar4;
                                    i38 = i30;
                                    i35 = i31;
                                    i34 = -1;
                                    i37 = i32;
                                    iZze = iZzh3;
                                    i33 = 3;
                                } else {
                                    zzgxdVar5 = zzgxdVar4;
                                    i9 = i30;
                                    unsafe = unsafe6;
                                    i36 = i36;
                                    i37 = i29;
                                    i11 = iZzs;
                                    i10 = i31;
                                }
                                break;
                            case 5:
                            case 14:
                                zzgxdVar4 = zzgxdVar;
                                i31 = i40;
                                i30 = i43 == true ? 1 : 0;
                                if (i41 == 1) {
                                    int i49 = i45 | i29;
                                    unsafe6.putLong(obj, j3, zzgxe.zzn(bArr2, iZzi));
                                    zzgxdVar5 = zzgxdVar4;
                                    iZze = iZzi + 8;
                                    i38 = i30 == true ? 1 : 0;
                                    i36 = i36;
                                    i35 = i31;
                                    i33 = 3;
                                    i37 = i49;
                                    i34 = -1;
                                } else {
                                    zzgxdVar5 = zzgxdVar4;
                                    i9 = i30;
                                    unsafe = unsafe6;
                                    i36 = i36;
                                    i37 = i29;
                                    i11 = iZzs;
                                    i10 = i31;
                                }
                                break;
                            case 6:
                            case 13:
                                zzgxdVar4 = zzgxdVar;
                                i31 = i40;
                                i30 = i43 == true ? 1 : 0;
                                if (i41 == 5) {
                                    iZzh2 = iZzi + 4;
                                    i29 |= i45;
                                    unsafe6.putInt(obj2, j3, zzgxe.zzb(bArr2, iZzi));
                                    zzgxdVar5 = zzgxdVar4;
                                    i38 = i30;
                                    i35 = i31;
                                    i34 = -1;
                                    iZze = iZzh2;
                                    i37 = i29;
                                    i33 = 3;
                                } else {
                                    zzgxdVar5 = zzgxdVar4;
                                    i9 = i30;
                                    unsafe = unsafe6;
                                    i36 = i36;
                                    i37 = i29;
                                    i11 = iZzs;
                                    i10 = i31;
                                }
                                break;
                            case 7:
                                zzgxdVar4 = zzgxdVar;
                                i31 = i40;
                                i30 = i43 == true ? 1 : 0;
                                if (i41 == 0) {
                                    i32 = i29 | i45;
                                    iZzh3 = zzgxe.zzk(bArr2, iZzi, zzgxdVar4);
                                    zzhbu.zzp(obj2, j3, zzgxdVar4.zzb != 0);
                                    zzgxdVar5 = zzgxdVar4;
                                    i38 = i30;
                                    i35 = i31;
                                    i34 = -1;
                                    i37 = i32;
                                    iZze = iZzh3;
                                    i33 = 3;
                                } else {
                                    zzgxdVar5 = zzgxdVar4;
                                    i9 = i30;
                                    unsafe = unsafe6;
                                    i36 = i36;
                                    i37 = i29;
                                    i11 = iZzs;
                                    i10 = i31;
                                }
                                break;
                            case 8:
                                zzgxdVar4 = zzgxdVar;
                                i31 = i40;
                                i30 = i43 == true ? 1 : 0;
                                if (i41 == 2) {
                                    if (zzM(i42)) {
                                        iZzh2 = zzgxe.zzh(bArr2, iZzi, zzgxdVar4);
                                        int i50 = zzgxdVar4.zza;
                                        if (i50 < 0) {
                                            throw new zzgzm("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                        }
                                        i29 |= i45;
                                        if (i50 == 0) {
                                            zzgxdVar4.zzc = "";
                                        } else {
                                            zzgxdVar4.zzc = zzhbz.zzh(bArr2, iZzh2, i50);
                                            iZzh2 += i50;
                                        }
                                    } else {
                                        int i51 = i29 | i45;
                                        int iZzh4 = zzgxe.zzh(bArr2, iZzi, zzgxdVar4);
                                        int i52 = zzgxdVar4.zza;
                                        if (i52 < 0) {
                                            throw new zzgzm("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                        }
                                        if (i52 == 0) {
                                            zzgxdVar4.zzc = "";
                                        } else {
                                            zzgxdVar4.zzc = new String(bArr2, iZzh4, i52, zzgzk.zza);
                                            iZzh4 += i52;
                                        }
                                        int i53 = iZzh4;
                                        i29 = i51;
                                        iZzh2 = i53;
                                    }
                                    unsafe6.putObject(obj2, j3, zzgxdVar4.zzc);
                                    zzgxdVar5 = zzgxdVar4;
                                    i38 = i30;
                                    i35 = i31;
                                    i34 = -1;
                                    iZze = iZzh2;
                                    i37 = i29;
                                    i33 = 3;
                                } else {
                                    zzgxdVar5 = zzgxdVar4;
                                    i9 = i30;
                                    unsafe = unsafe6;
                                    i36 = i36;
                                    i37 = i29;
                                    i11 = iZzs;
                                    i10 = i31;
                                }
                                break;
                            case 9:
                                zzgxdVar4 = zzgxdVar;
                                i31 = i40;
                                unsafe5 = unsafe6;
                                i30 = i43 == true ? 1 : 0;
                                if (i41 != 2) {
                                    unsafe6 = unsafe5;
                                    zzgxdVar5 = zzgxdVar4;
                                    i9 = i30;
                                    unsafe = unsafe6;
                                    i36 = i36;
                                    i37 = i29;
                                    i11 = iZzs;
                                    i10 = i31;
                                } else {
                                    int i54 = i29 | i45;
                                    Object objZzA = zzhalVar.zzA(obj2, iZzs);
                                    unsafe6 = unsafe5;
                                    i4 = i4;
                                    int iZzm = zzgxe.zzm(objZzA, zzhalVar.zzx(iZzs), bArr, iZzi, i4, zzgxdVar);
                                    zzhalVar.zzJ(obj2, iZzs, objZzA);
                                    i5 = i5;
                                    zzgxdVar5 = zzgxdVar4;
                                    i38 = i30 == true ? 1 : 0;
                                    i36 = i36;
                                    i33 = 3;
                                    i34 = -1;
                                    iZze = iZzm;
                                    i37 = i54;
                                    i35 = i31;
                                }
                                break;
                            case 10:
                                zzgxdVar4 = zzgxdVar;
                                i31 = i40;
                                unsafe5 = unsafe6;
                                i30 = i43 == true ? 1 : 0;
                                if (i41 == 2) {
                                    int i55 = i29 | i45;
                                    bArr2 = bArr;
                                    int iZza2 = zzgxe.zza(bArr2, iZzi, zzgxdVar4);
                                    unsafe5.putObject(obj2, j3, zzgxdVar4.zzc);
                                    i4 = i4;
                                    i5 = i5;
                                    unsafe6 = unsafe5;
                                    zzgxdVar5 = zzgxdVar4;
                                    i38 = i30 == true ? 1 : 0;
                                    i36 = i36;
                                    i35 = i31;
                                    i34 = -1;
                                    i37 = i55;
                                    iZze = iZza2;
                                    i33 = 3;
                                } else {
                                    bArr2 = bArr;
                                    unsafe6 = unsafe5;
                                    zzgxdVar5 = zzgxdVar4;
                                    i9 = i30;
                                    unsafe = unsafe6;
                                    i36 = i36;
                                    i37 = i29;
                                    i11 = iZzs;
                                    i10 = i31;
                                }
                                break;
                            case 12:
                                zzgxdVar4 = zzgxdVar;
                                i31 = i40;
                                unsafe5 = unsafe6;
                                i30 = i43 == true ? 1 : 0;
                                if (i41 == 0) {
                                    iZzh2 = zzgxe.zzh(bArr2, iZzi, zzgxdVar4);
                                    int i56 = zzgxdVar4.zza;
                                    zzgzd zzgzdVarZzw = zzhalVar.zzw(iZzs);
                                    if ((i42 & Integer.MIN_VALUE) == 0 || zzgzdVarZzw == null || zzgzdVarZzw.zza(i56)) {
                                        i29 |= i45;
                                        unsafe5.putInt(obj2, j3, i56);
                                    } else {
                                        zzd(obj).zzj(i30 == true ? 1 : 0, Long.valueOf(i56));
                                    }
                                    bArr2 = bArr;
                                    unsafe6 = unsafe5;
                                    zzgxdVar5 = zzgxdVar4;
                                    i38 = i30;
                                    i35 = i31;
                                    i34 = -1;
                                    iZze = iZzh2;
                                    i37 = i29;
                                    i33 = 3;
                                } else {
                                    bArr2 = bArr;
                                    unsafe6 = unsafe5;
                                    zzgxdVar5 = zzgxdVar4;
                                    i9 = i30;
                                    unsafe = unsafe6;
                                    i36 = i36;
                                    i37 = i29;
                                    i11 = iZzs;
                                    i10 = i31;
                                }
                                break;
                            case 15:
                                zzgxdVar4 = zzgxdVar;
                                i31 = i40;
                                i30 = i43 == true ? 1 : 0;
                                Unsafe unsafe7 = unsafe6;
                                if (i41 == 0) {
                                    i32 = i29 | i45;
                                    iZzh3 = zzgxe.zzh(bArr2, iZzi, zzgxdVar4);
                                    unsafe7.putInt(obj2, j3, zzgxv.zzD(zzgxdVar4.zza));
                                    zzgxdVar5 = zzgxdVar4;
                                    unsafe6 = unsafe7;
                                    i38 = i30;
                                    i35 = i31;
                                    i34 = -1;
                                    i37 = i32;
                                    iZze = iZzh3;
                                    i33 = 3;
                                } else {
                                    unsafe6 = unsafe7;
                                    zzgxdVar5 = zzgxdVar4;
                                    i9 = i30;
                                    unsafe = unsafe6;
                                    i36 = i36;
                                    i37 = i29;
                                    i11 = iZzs;
                                    i10 = i31;
                                }
                                break;
                            case 16:
                                i30 = i43 == true ? 1 : 0;
                                Unsafe unsafe8 = unsafe6;
                                if (i41 == 0) {
                                    int i57 = i29 | i45;
                                    int iZzk4 = zzgxe.zzk(bArr2, iZzi, zzgxdVar);
                                    unsafe8.putLong(obj, j3, zzgxv.zzF(zzgxdVar.zzb));
                                    unsafe6 = unsafe8;
                                    i4 = i4;
                                    i5 = i5;
                                    zzgxdVar5 = zzgxdVar;
                                    i38 = i30 == true ? 1 : 0;
                                    i35 = i40;
                                    i33 = 3;
                                    i34 = -1;
                                    int i58 = i36;
                                    i37 = i57;
                                    iZze = iZzk4;
                                    i36 = i58;
                                } else {
                                    i31 = i40;
                                    unsafe6 = unsafe8;
                                    zzgxdVar4 = zzgxdVar;
                                    zzgxdVar5 = zzgxdVar4;
                                    i9 = i30;
                                    unsafe = unsafe6;
                                    i36 = i36;
                                    i37 = i29;
                                    i11 = iZzs;
                                    i10 = i31;
                                }
                                break;
                            default:
                                if (i41 != 3) {
                                    zzgxdVar4 = zzgxdVar;
                                    i31 = i40;
                                    i30 = i43 == true ? 1 : 0;
                                    zzgxdVar5 = zzgxdVar4;
                                    i9 = i30;
                                    unsafe = unsafe6;
                                    i36 = i36;
                                    i37 = i29;
                                    i11 = iZzs;
                                    i10 = i31;
                                } else {
                                    int i59 = i29 | i45;
                                    Object objZzA2 = zzhalVar.zzA(obj2, iZzs);
                                    iZze = zzgxe.zzl(objZzA2, zzhalVar.zzx(iZzs), bArr, iZzi, i4, (i40 << 3) | 4, zzgxdVar);
                                    zzhalVar.zzJ(obj2, iZzs, objZzA2);
                                    unsafe6 = unsafe6;
                                    zzgxdVar5 = zzgxdVar;
                                    i35 = i40;
                                    i38 = i43 == true ? 1 : 0;
                                    iZzs = iZzs;
                                    i36 = i36;
                                    i33 = 3;
                                    i34 = -1;
                                    i4 = i4;
                                    i5 = i5;
                                    i37 = i59;
                                }
                                break;
                        }
                    } else {
                        int i60 = i40;
                        if (iZzt != 27) {
                            i13 = i36;
                            Unsafe unsafe9 = unsafe6;
                            int i61 = i60;
                            zzgxd zzgxdVar6 = zzgxdVar;
                            if (iZzt <= 49) {
                                long j4 = i42;
                                Unsafe unsafe10 = zzb;
                                zzgzj zzgzjVar = (zzgzj) unsafe10.getObject(obj2, j3);
                                if (zzgzjVar.zzc()) {
                                    j4 = j4;
                                } else {
                                    int size = zzgzjVar.size();
                                    zzgzj zzgzjVarZzf = zzgzjVar.zzf(size == 0 ? 10 : size + size);
                                    unsafe10.putObject(obj2, j3, zzgzjVarZzf);
                                    zzgzjVar = zzgzjVarZzf;
                                }
                                switch (iZzt) {
                                    case 18:
                                    case C24020c9.f164483J /* 35 */:
                                        i16 = iZzi;
                                        i61 = i61;
                                        i17 = i43 == true ? 1 : 0;
                                        zzgxdVar6 = zzgxdVar6;
                                        i11 = iZzs;
                                        unsafe3 = unsafe9;
                                        i18 = i4;
                                        if (i41 == 2) {
                                            int i62 = zzgxe.zza;
                                            zzgye zzgyeVar = (zzgye) zzgzjVar;
                                            iZzg = zzgxe.zzh(bArr2, i16, zzgxdVar6);
                                            int i63 = zzgxdVar6.zza + iZzg;
                                            while (iZzg < i63) {
                                                zzgyeVar.zzh(Double.longBitsToDouble(zzgxe.zzn(bArr2, iZzg)));
                                                iZzg += 8;
                                            }
                                            if (iZzg != i63) {
                                                throw new zzgzm("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        } else if (i41 == 1) {
                                            i19 = i16 + 8;
                                            int i64 = zzgxe.zza;
                                            zzgye zzgyeVar2 = (zzgye) zzgzjVar;
                                            zzgyeVar2.zzh(Double.longBitsToDouble(zzgxe.zzn(bArr2, i16)));
                                            while (i19 < i18) {
                                                int iZzh5 = zzgxe.zzh(bArr2, i19, zzgxdVar6);
                                                if (i17 == zzgxdVar6.zza) {
                                                    zzgyeVar2.zzh(Double.longBitsToDouble(zzgxe.zzn(bArr2, iZzh5)));
                                                    i19 = iZzh5 + 8;
                                                } else {
                                                    iZzg = i19;
                                                }
                                            }
                                            iZzg = i19;
                                        } else {
                                            iZzg = i16;
                                        }
                                        if (iZzg != i16) {
                                            obj2 = obj;
                                            i5 = i5;
                                            iZzi = iZzg;
                                            zzgxdVar5 = zzgxdVar6;
                                            unsafe = unsafe3;
                                            i9 = i17;
                                            i10 = i61;
                                            i36 = i13;
                                            zzhalVar = this;
                                        } else {
                                            obj2 = obj;
                                            i5 = i5;
                                            zzgxdVar5 = zzgxdVar6;
                                            unsafe6 = unsafe3;
                                            i4 = i18;
                                            i38 = i17;
                                            iZzs = i11;
                                            i35 = i61;
                                            i36 = i13;
                                            i33 = 3;
                                            i34 = -1;
                                            zzhalVar = this;
                                        }
                                        iZze = iZzg;
                                        break;
                                    case 19:
                                    case 36:
                                        i16 = iZzi;
                                        i61 = i61;
                                        i17 = i43 == true ? 1 : 0;
                                        zzgxdVar6 = zzgxdVar6;
                                        i11 = iZzs;
                                        unsafe3 = unsafe9;
                                        i18 = i4;
                                        if (i41 == 2) {
                                            int i65 = zzgxe.zza;
                                            zzgyo zzgyoVar = (zzgyo) zzgzjVar;
                                            iZzg = zzgxe.zzh(bArr2, i16, zzgxdVar6);
                                            int i66 = zzgxdVar6.zza + iZzg;
                                            while (iZzg < i66) {
                                                zzgyoVar.zzh(Float.intBitsToFloat(zzgxe.zzb(bArr2, iZzg)));
                                                iZzg += 4;
                                            }
                                            if (iZzg != i66) {
                                                throw new zzgzm("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        } else if (i41 == 5) {
                                            i19 = i16 + 4;
                                            int i67 = zzgxe.zza;
                                            zzgyo zzgyoVar2 = (zzgyo) zzgzjVar;
                                            zzgyoVar2.zzh(Float.intBitsToFloat(zzgxe.zzb(bArr2, i16)));
                                            while (i19 < i18) {
                                                int iZzh6 = zzgxe.zzh(bArr2, i19, zzgxdVar6);
                                                if (i17 == zzgxdVar6.zza) {
                                                    zzgyoVar2.zzh(Float.intBitsToFloat(zzgxe.zzb(bArr2, iZzh6)));
                                                    i19 = iZzh6 + 4;
                                                } else {
                                                    iZzg = i19;
                                                }
                                            }
                                            iZzg = i19;
                                        } else {
                                            iZzg = i16;
                                        }
                                        if (iZzg != i16) {
                                            obj2 = obj;
                                            i5 = i5;
                                            iZzi = iZzg;
                                            zzgxdVar5 = zzgxdVar6;
                                            unsafe = unsafe3;
                                            i9 = i17;
                                            i10 = i61;
                                            i36 = i13;
                                            zzhalVar = this;
                                        } else {
                                            obj2 = obj;
                                            i5 = i5;
                                            zzgxdVar5 = zzgxdVar6;
                                            unsafe6 = unsafe3;
                                            i4 = i18;
                                            i38 = i17;
                                            iZzs = i11;
                                            i35 = i61;
                                            i36 = i13;
                                            i33 = 3;
                                            i34 = -1;
                                            zzhalVar = this;
                                        }
                                        iZze = iZzg;
                                        break;
                                    case 20:
                                    case 21:
                                    case 37:
                                    case C24020c9.f164484K /* 38 */:
                                        i16 = iZzi;
                                        int i68 = i61;
                                        i17 = i43 == true ? 1 : 0;
                                        zzgxdVar6 = zzgxdVar6;
                                        i11 = iZzs;
                                        unsafe3 = unsafe9;
                                        i18 = i4;
                                        if (i41 == 2) {
                                            int i69 = zzgxe.zza;
                                            zzgzx zzgzxVar = (zzgzx) zzgzjVar;
                                            iZzg = zzgxe.zzh(bArr2, i16, zzgxdVar6);
                                            int i70 = zzgxdVar6.zza + iZzg;
                                            while (iZzg < i70) {
                                                iZzg = zzgxe.zzk(bArr2, iZzg, zzgxdVar6);
                                                zzgzxVar.zzg(zzgxdVar6.zzb);
                                                i68 = i68;
                                            }
                                            i61 = i68;
                                            if (iZzg != i70) {
                                                throw new zzgzm("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        } else {
                                            i61 = i68;
                                            if (i41 == 0) {
                                                int i71 = zzgxe.zza;
                                                zzgzx zzgzxVar2 = (zzgzx) zzgzjVar;
                                                iZzg = zzgxe.zzk(bArr2, i16, zzgxdVar6);
                                                zzgzxVar2.zzg(zzgxdVar6.zzb);
                                                while (iZzg < i18) {
                                                    int iZzh7 = zzgxe.zzh(bArr2, iZzg, zzgxdVar6);
                                                    if (i17 == zzgxdVar6.zza) {
                                                        iZzg = zzgxe.zzk(bArr2, iZzh7, zzgxdVar6);
                                                        zzgzxVar2.zzg(zzgxdVar6.zzb);
                                                    }
                                                }
                                            } else {
                                                iZzg = i16;
                                            }
                                        }
                                        if (iZzg != i16) {
                                            obj2 = obj;
                                            i5 = i5;
                                            iZzi = iZzg;
                                            zzgxdVar5 = zzgxdVar6;
                                            unsafe = unsafe3;
                                            i9 = i17;
                                            i10 = i61;
                                            i36 = i13;
                                            zzhalVar = this;
                                        } else {
                                            obj2 = obj;
                                            i5 = i5;
                                            zzgxdVar5 = zzgxdVar6;
                                            unsafe6 = unsafe3;
                                            i4 = i18;
                                            i38 = i17;
                                            iZzs = i11;
                                            i35 = i61;
                                            i36 = i13;
                                            i33 = 3;
                                            i34 = -1;
                                            zzhalVar = this;
                                        }
                                        iZze = iZzg;
                                        break;
                                    case 22:
                                    case 29:
                                    case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                                    case 43:
                                        unsafe4 = unsafe9;
                                        i16 = iZzi;
                                        i61 = i61;
                                        i20 = i43 == true ? 1 : 0;
                                        zzgxdVar6 = zzgxdVar6;
                                        i21 = iZzs;
                                        i22 = i4;
                                        if (i41 == 2) {
                                            iZzf = zzgxe.zzf(bArr2, i16, zzgzjVar, zzgxdVar6);
                                            i11 = i21;
                                            iZzg = iZzf;
                                            unsafe3 = unsafe4;
                                            i18 = i22;
                                            i17 = i20;
                                        } else if (i41 == 0) {
                                            i11 = i21;
                                            unsafe3 = unsafe4;
                                            i18 = i22;
                                            i17 = i20 == true ? 1 : 0;
                                            iZzg = zzgxe.zzj(i20 == true ? 1 : 0, bArr, i16, i4, zzgzjVar, zzgxdVar);
                                        } else {
                                            i11 = i21;
                                            unsafe3 = unsafe4;
                                            i18 = i22;
                                            i17 = i20;
                                            iZzg = i16;
                                        }
                                        if (iZzg != i16) {
                                            obj2 = obj;
                                            i5 = i5;
                                            iZzi = iZzg;
                                            zzgxdVar5 = zzgxdVar6;
                                            unsafe = unsafe3;
                                            i9 = i17;
                                            i10 = i61;
                                            i36 = i13;
                                            zzhalVar = this;
                                        } else {
                                            obj2 = obj;
                                            i5 = i5;
                                            zzgxdVar5 = zzgxdVar6;
                                            unsafe6 = unsafe3;
                                            i4 = i18;
                                            i38 = i17;
                                            iZzs = i11;
                                            i35 = i61;
                                            i36 = i13;
                                            i33 = 3;
                                            i34 = -1;
                                            zzhalVar = this;
                                        }
                                        iZze = iZzg;
                                        break;
                                    case 23:
                                    case 32:
                                    case 40:
                                    case 46:
                                        unsafe4 = unsafe9;
                                        i16 = iZzi;
                                        i61 = i61;
                                        i20 = i43 == true ? 1 : 0;
                                        zzgxdVar6 = zzgxdVar6;
                                        i21 = iZzs;
                                        i22 = i4;
                                        if (i41 == 2) {
                                            int i72 = zzgxe.zza;
                                            zzgzx zzgzxVar3 = (zzgzx) zzgzjVar;
                                            iZzh = zzgxe.zzh(bArr2, i16, zzgxdVar6);
                                            int i73 = zzgxdVar6.zza + iZzh;
                                            while (iZzh < i73) {
                                                zzgzxVar3.zzg(zzgxe.zzn(bArr2, iZzh));
                                                iZzh += 8;
                                            }
                                            if (iZzh != i73) {
                                                throw new zzgzm("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            i11 = i21;
                                            i18 = i22;
                                            i17 = i20;
                                            iZzg = iZzh;
                                            unsafe3 = unsafe4;
                                            if (iZzg != i16) {
                                                obj2 = obj;
                                                i5 = i5;
                                                iZzi = iZzg;
                                                zzgxdVar5 = zzgxdVar6;
                                                unsafe = unsafe3;
                                                i9 = i17;
                                                i10 = i61;
                                                i36 = i13;
                                                zzhalVar = this;
                                            } else {
                                                obj2 = obj;
                                                i5 = i5;
                                                zzgxdVar5 = zzgxdVar6;
                                                unsafe6 = unsafe3;
                                                i4 = i18;
                                                i38 = i17;
                                                iZzs = i11;
                                                i35 = i61;
                                                i36 = i13;
                                                i33 = 3;
                                                i34 = -1;
                                                zzhalVar = this;
                                            }
                                            iZze = iZzg;
                                        } else {
                                            if (i41 == 1) {
                                                iZzf = i16 + 8;
                                                int i74 = zzgxe.zza;
                                                zzgzx zzgzxVar4 = (zzgzx) zzgzjVar;
                                                zzgzxVar4.zzg(zzgxe.zzn(bArr2, i16));
                                                while (iZzf < i22) {
                                                    int iZzh8 = zzgxe.zzh(bArr2, iZzf, zzgxdVar6);
                                                    if (i20 != zzgxdVar6.zza) {
                                                        i11 = i21;
                                                        iZzg = iZzf;
                                                        unsafe3 = unsafe4;
                                                        i18 = i22;
                                                        i17 = i20;
                                                        if (iZzg != i16) {
                                                            obj2 = obj;
                                                            i5 = i5;
                                                            iZzi = iZzg;
                                                            zzgxdVar5 = zzgxdVar6;
                                                            unsafe = unsafe3;
                                                            i9 = i17;
                                                            i10 = i61;
                                                            i36 = i13;
                                                            zzhalVar = this;
                                                        } else {
                                                            obj2 = obj;
                                                            i5 = i5;
                                                            zzgxdVar5 = zzgxdVar6;
                                                            unsafe6 = unsafe3;
                                                            i4 = i18;
                                                            i38 = i17;
                                                            iZzs = i11;
                                                            i35 = i61;
                                                            i36 = i13;
                                                            i33 = 3;
                                                            i34 = -1;
                                                            zzhalVar = this;
                                                        }
                                                        iZze = iZzg;
                                                    } else {
                                                        zzgzxVar4.zzg(zzgxe.zzn(bArr2, iZzh8));
                                                        iZzf = iZzh8 + 8;
                                                    }
                                                    break;
                                                }
                                                i11 = i21;
                                                iZzg = iZzf;
                                                unsafe3 = unsafe4;
                                                i18 = i22;
                                                i17 = i20;
                                                if (iZzg != i16) {
                                                    obj2 = obj;
                                                    i5 = i5;
                                                    iZzi = iZzg;
                                                    zzgxdVar5 = zzgxdVar6;
                                                    unsafe = unsafe3;
                                                    i9 = i17;
                                                    i10 = i61;
                                                    i36 = i13;
                                                    zzhalVar = this;
                                                } else {
                                                    obj2 = obj;
                                                    i5 = i5;
                                                    zzgxdVar5 = zzgxdVar6;
                                                    unsafe6 = unsafe3;
                                                    i4 = i18;
                                                    i38 = i17;
                                                    iZzs = i11;
                                                    i35 = i61;
                                                    i36 = i13;
                                                    i33 = 3;
                                                    i34 = -1;
                                                    zzhalVar = this;
                                                }
                                                iZze = iZzg;
                                            }
                                            i11 = i21;
                                            unsafe3 = unsafe4;
                                            i18 = i22;
                                            i17 = i20;
                                            iZzg = i16;
                                            if (iZzg != i16) {
                                                obj2 = obj;
                                                i5 = i5;
                                                iZzi = iZzg;
                                                zzgxdVar5 = zzgxdVar6;
                                                unsafe = unsafe3;
                                                i9 = i17;
                                                i10 = i61;
                                                i36 = i13;
                                                zzhalVar = this;
                                            } else {
                                                obj2 = obj;
                                                i5 = i5;
                                                zzgxdVar5 = zzgxdVar6;
                                                unsafe6 = unsafe3;
                                                i4 = i18;
                                                i38 = i17;
                                                iZzs = i11;
                                                i35 = i61;
                                                i36 = i13;
                                                i33 = 3;
                                                i34 = -1;
                                                zzhalVar = this;
                                            }
                                            iZze = iZzg;
                                        }
                                        break;
                                    case 24:
                                    case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                                    case 41:
                                    case 45:
                                        unsafe4 = unsafe9;
                                        i16 = iZzi;
                                        i61 = i61;
                                        i20 = i43 == true ? 1 : 0;
                                        zzgxdVar6 = zzgxdVar6;
                                        i21 = iZzs;
                                        i22 = i4;
                                        if (i41 == 2) {
                                            int i75 = zzgxe.zza;
                                            zzgyy zzgyyVar = (zzgyy) zzgzjVar;
                                            iZzh = zzgxe.zzh(bArr2, i16, zzgxdVar6);
                                            int i76 = zzgxdVar6.zza + iZzh;
                                            while (iZzh < i76) {
                                                zzgyyVar.zzi(zzgxe.zzb(bArr2, iZzh));
                                                iZzh += 4;
                                            }
                                            if (iZzh != i76) {
                                                throw new zzgzm("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            i11 = i21;
                                            i18 = i22;
                                            i17 = i20;
                                            iZzg = iZzh;
                                            unsafe3 = unsafe4;
                                            if (iZzg != i16) {
                                                obj2 = obj;
                                                i5 = i5;
                                                iZzi = iZzg;
                                                zzgxdVar5 = zzgxdVar6;
                                                unsafe = unsafe3;
                                                i9 = i17;
                                                i10 = i61;
                                                i36 = i13;
                                                zzhalVar = this;
                                            } else {
                                                obj2 = obj;
                                                i5 = i5;
                                                zzgxdVar5 = zzgxdVar6;
                                                unsafe6 = unsafe3;
                                                i4 = i18;
                                                i38 = i17;
                                                iZzs = i11;
                                                i35 = i61;
                                                i36 = i13;
                                                i33 = 3;
                                                i34 = -1;
                                                zzhalVar = this;
                                            }
                                            iZze = iZzg;
                                        } else {
                                            if (i41 == 5) {
                                                iZzk = i16 + 4;
                                                int i77 = zzgxe.zza;
                                                zzgyy zzgyyVar2 = (zzgyy) zzgzjVar;
                                                zzgyyVar2.zzi(zzgxe.zzb(bArr2, i16));
                                                while (iZzk < i22) {
                                                    int iZzh9 = zzgxe.zzh(bArr2, iZzk, zzgxdVar6);
                                                    if (i20 != zzgxdVar6.zza) {
                                                        i11 = i21;
                                                        iZzg = iZzk;
                                                        unsafe3 = unsafe4;
                                                        i18 = i22;
                                                        i17 = i20;
                                                        if (iZzg != i16) {
                                                            obj2 = obj;
                                                            i5 = i5;
                                                            iZzi = iZzg;
                                                            zzgxdVar5 = zzgxdVar6;
                                                            unsafe = unsafe3;
                                                            i9 = i17;
                                                            i10 = i61;
                                                            i36 = i13;
                                                            zzhalVar = this;
                                                        } else {
                                                            obj2 = obj;
                                                            i5 = i5;
                                                            zzgxdVar5 = zzgxdVar6;
                                                            unsafe6 = unsafe3;
                                                            i4 = i18;
                                                            i38 = i17;
                                                            iZzs = i11;
                                                            i35 = i61;
                                                            i36 = i13;
                                                            i33 = 3;
                                                            i34 = -1;
                                                            zzhalVar = this;
                                                        }
                                                        iZze = iZzg;
                                                    } else {
                                                        zzgyyVar2.zzi(zzgxe.zzb(bArr2, iZzh9));
                                                        iZzk = iZzh9 + 4;
                                                    }
                                                    break;
                                                }
                                                i11 = i21;
                                                iZzg = iZzk;
                                                unsafe3 = unsafe4;
                                                i18 = i22;
                                                i17 = i20;
                                                if (iZzg != i16) {
                                                    obj2 = obj;
                                                    i5 = i5;
                                                    iZzi = iZzg;
                                                    zzgxdVar5 = zzgxdVar6;
                                                    unsafe = unsafe3;
                                                    i9 = i17;
                                                    i10 = i61;
                                                    i36 = i13;
                                                    zzhalVar = this;
                                                } else {
                                                    obj2 = obj;
                                                    i5 = i5;
                                                    zzgxdVar5 = zzgxdVar6;
                                                    unsafe6 = unsafe3;
                                                    i4 = i18;
                                                    i38 = i17;
                                                    iZzs = i11;
                                                    i35 = i61;
                                                    i36 = i13;
                                                    i33 = 3;
                                                    i34 = -1;
                                                    zzhalVar = this;
                                                }
                                                iZze = iZzg;
                                            }
                                            i11 = i21;
                                            unsafe3 = unsafe4;
                                            i18 = i22;
                                            i17 = i20;
                                            iZzg = i16;
                                            if (iZzg != i16) {
                                                obj2 = obj;
                                                i5 = i5;
                                                iZzi = iZzg;
                                                zzgxdVar5 = zzgxdVar6;
                                                unsafe = unsafe3;
                                                i9 = i17;
                                                i10 = i61;
                                                i36 = i13;
                                                zzhalVar = this;
                                            } else {
                                                obj2 = obj;
                                                i5 = i5;
                                                zzgxdVar5 = zzgxdVar6;
                                                unsafe6 = unsafe3;
                                                i4 = i18;
                                                i38 = i17;
                                                iZzs = i11;
                                                i35 = i61;
                                                i36 = i13;
                                                i33 = 3;
                                                i34 = -1;
                                                zzhalVar = this;
                                            }
                                            iZze = iZzg;
                                        }
                                        break;
                                    case 25:
                                    case 42:
                                        unsafe4 = unsafe9;
                                        i16 = iZzi;
                                        i61 = i61;
                                        i20 = i43 == true ? 1 : 0;
                                        zzgxdVar6 = zzgxdVar6;
                                        i21 = iZzs;
                                        i22 = i4;
                                        if (i41 == 2) {
                                            int i78 = zzgxe.zza;
                                            zzgxf zzgxfVar = (zzgxf) zzgzjVar;
                                            iZzh = zzgxe.zzh(bArr2, i16, zzgxdVar6);
                                            int i79 = zzgxdVar6.zza + iZzh;
                                            while (iZzh < i79) {
                                                iZzh = zzgxe.zzk(bArr2, iZzh, zzgxdVar6);
                                                zzgxfVar.zzg(zzgxdVar6.zzb != 0);
                                            }
                                            if (iZzh != i79) {
                                                throw new zzgzm("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            i11 = i21;
                                            i18 = i22;
                                            i17 = i20;
                                            iZzg = iZzh;
                                            unsafe3 = unsafe4;
                                            if (iZzg != i16) {
                                                obj2 = obj;
                                                i5 = i5;
                                                iZzi = iZzg;
                                                zzgxdVar5 = zzgxdVar6;
                                                unsafe = unsafe3;
                                                i9 = i17;
                                                i10 = i61;
                                                i36 = i13;
                                                zzhalVar = this;
                                            } else {
                                                obj2 = obj;
                                                i5 = i5;
                                                zzgxdVar5 = zzgxdVar6;
                                                unsafe6 = unsafe3;
                                                i4 = i18;
                                                i38 = i17;
                                                iZzs = i11;
                                                i35 = i61;
                                                i36 = i13;
                                                i33 = 3;
                                                i34 = -1;
                                                zzhalVar = this;
                                            }
                                            iZze = iZzg;
                                        } else {
                                            if (i41 == 0) {
                                                int i80 = zzgxe.zza;
                                                zzgxf zzgxfVar2 = (zzgxf) zzgzjVar;
                                                iZzk = zzgxe.zzk(bArr2, i16, zzgxdVar6);
                                                zzgxfVar2.zzg(zzgxdVar6.zzb != 0);
                                                while (iZzk < i22) {
                                                    int iZzh10 = zzgxe.zzh(bArr2, iZzk, zzgxdVar6);
                                                    if (i20 != zzgxdVar6.zza) {
                                                        i11 = i21;
                                                        iZzg = iZzk;
                                                        unsafe3 = unsafe4;
                                                        i18 = i22;
                                                        i17 = i20;
                                                        if (iZzg != i16) {
                                                            obj2 = obj;
                                                            i5 = i5;
                                                            iZzi = iZzg;
                                                            zzgxdVar5 = zzgxdVar6;
                                                            unsafe = unsafe3;
                                                            i9 = i17;
                                                            i10 = i61;
                                                            i36 = i13;
                                                            zzhalVar = this;
                                                        } else {
                                                            obj2 = obj;
                                                            i5 = i5;
                                                            zzgxdVar5 = zzgxdVar6;
                                                            unsafe6 = unsafe3;
                                                            i4 = i18;
                                                            i38 = i17;
                                                            iZzs = i11;
                                                            i35 = i61;
                                                            i36 = i13;
                                                            i33 = 3;
                                                            i34 = -1;
                                                            zzhalVar = this;
                                                        }
                                                        iZze = iZzg;
                                                    } else {
                                                        iZzk = zzgxe.zzk(bArr2, iZzh10, zzgxdVar6);
                                                        zzgxfVar2.zzg(zzgxdVar6.zzb != 0);
                                                    }
                                                    break;
                                                }
                                                i11 = i21;
                                                iZzg = iZzk;
                                                unsafe3 = unsafe4;
                                                i18 = i22;
                                                i17 = i20;
                                                if (iZzg != i16) {
                                                    obj2 = obj;
                                                    i5 = i5;
                                                    iZzi = iZzg;
                                                    zzgxdVar5 = zzgxdVar6;
                                                    unsafe = unsafe3;
                                                    i9 = i17;
                                                    i10 = i61;
                                                    i36 = i13;
                                                    zzhalVar = this;
                                                } else {
                                                    obj2 = obj;
                                                    i5 = i5;
                                                    zzgxdVar5 = zzgxdVar6;
                                                    unsafe6 = unsafe3;
                                                    i4 = i18;
                                                    i38 = i17;
                                                    iZzs = i11;
                                                    i35 = i61;
                                                    i36 = i13;
                                                    i33 = 3;
                                                    i34 = -1;
                                                    zzhalVar = this;
                                                }
                                                iZze = iZzg;
                                            }
                                            i11 = i21;
                                            unsafe3 = unsafe4;
                                            i18 = i22;
                                            i17 = i20;
                                            iZzg = i16;
                                            if (iZzg != i16) {
                                                obj2 = obj;
                                                i5 = i5;
                                                iZzi = iZzg;
                                                zzgxdVar5 = zzgxdVar6;
                                                unsafe = unsafe3;
                                                i9 = i17;
                                                i10 = i61;
                                                i36 = i13;
                                                zzhalVar = this;
                                            } else {
                                                obj2 = obj;
                                                i5 = i5;
                                                zzgxdVar5 = zzgxdVar6;
                                                unsafe6 = unsafe3;
                                                i4 = i18;
                                                i38 = i17;
                                                iZzs = i11;
                                                i35 = i61;
                                                i36 = i13;
                                                i33 = 3;
                                                i34 = -1;
                                                zzhalVar = this;
                                            }
                                            iZze = iZzg;
                                        }
                                        break;
                                    case 26:
                                        unsafe4 = unsafe9;
                                        i16 = iZzi;
                                        i61 = i61;
                                        i20 = i43 == true ? 1 : 0;
                                        zzgxdVar6 = zzgxdVar6;
                                        i21 = iZzs;
                                        i22 = i4;
                                        if (i41 == 2) {
                                            if ((j4 & 536870912) == 0) {
                                                iZzh = zzgxe.zzh(bArr2, i16, zzgxdVar6);
                                                int i81 = zzgxdVar6.zza;
                                                if (i81 < 0) {
                                                    throw new zzgzm("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                }
                                                if (i81 == 0) {
                                                    objArr = "";
                                                    zzgzjVar.add(objArr);
                                                } else {
                                                    objArr = "";
                                                    zzgzjVar.add(new String(bArr2, iZzh, i81, zzgzk.zza));
                                                    iZzh += i81;
                                                }
                                                while (iZzh < i22) {
                                                    int iZzh11 = zzgxe.zzh(bArr2, iZzh, zzgxdVar6);
                                                    if (i20 == zzgxdVar6.zza) {
                                                        iZzh = zzgxe.zzh(bArr2, iZzh11, zzgxdVar6);
                                                        int i82 = zzgxdVar6.zza;
                                                        if (i82 < 0) {
                                                            throw new zzgzm("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        }
                                                        if (i82 == 0) {
                                                            zzgzjVar.add(objArr);
                                                        } else {
                                                            zzgzjVar.add(new String(bArr2, iZzh, i82, zzgzk.zza));
                                                            iZzh += i82;
                                                        }
                                                    }
                                                }
                                            } else {
                                                iZzh = zzgxe.zzh(bArr2, i16, zzgxdVar6);
                                                int i83 = zzgxdVar6.zza;
                                                if (i83 < 0) {
                                                    throw new zzgzm("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                }
                                                if (i83 == 0) {
                                                    zzgzjVar.add("");
                                                } else {
                                                    int i84 = iZzh + i83;
                                                    if (!zzhbz.zzi(bArr2, iZzh, i84)) {
                                                        throw new zzgzm("Protocol message had invalid UTF-8.");
                                                    }
                                                    zzgzjVar.add(new String(bArr2, iZzh, i83, zzgzk.zza));
                                                    iZzh = i84;
                                                }
                                                while (iZzh < i22) {
                                                    int iZzh12 = zzgxe.zzh(bArr2, iZzh, zzgxdVar6);
                                                    if (i20 == zzgxdVar6.zza) {
                                                        iZzh = zzgxe.zzh(bArr2, iZzh12, zzgxdVar6);
                                                        int i85 = zzgxdVar6.zza;
                                                        if (i85 < 0) {
                                                            throw new zzgzm("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        }
                                                        if (i85 == 0) {
                                                            zzgzjVar.add("");
                                                        } else {
                                                            int i86 = iZzh + i85;
                                                            if (!zzhbz.zzi(bArr2, iZzh, i86)) {
                                                                throw new zzgzm("Protocol message had invalid UTF-8.");
                                                            }
                                                            zzgzjVar.add(new String(bArr2, iZzh, i85, zzgzk.zza));
                                                            iZzh = i86;
                                                        }
                                                    }
                                                }
                                            }
                                            i11 = i21;
                                            i18 = i22;
                                            i17 = i20;
                                            iZzg = iZzh;
                                            unsafe3 = unsafe4;
                                            if (iZzg != i16) {
                                                obj2 = obj;
                                                i5 = i5;
                                                iZzi = iZzg;
                                                zzgxdVar5 = zzgxdVar6;
                                                unsafe = unsafe3;
                                                i9 = i17;
                                                i10 = i61;
                                                i36 = i13;
                                                zzhalVar = this;
                                            } else {
                                                obj2 = obj;
                                                i5 = i5;
                                                zzgxdVar5 = zzgxdVar6;
                                                unsafe6 = unsafe3;
                                                i4 = i18;
                                                i38 = i17;
                                                iZzs = i11;
                                                i35 = i61;
                                                i36 = i13;
                                                i33 = 3;
                                                i34 = -1;
                                                zzhalVar = this;
                                            }
                                            iZze = iZzg;
                                        }
                                        i11 = i21;
                                        unsafe3 = unsafe4;
                                        i18 = i22;
                                        i17 = i20;
                                        iZzg = i16;
                                        if (iZzg != i16) {
                                            obj2 = obj;
                                            i5 = i5;
                                            iZzi = iZzg;
                                            zzgxdVar5 = zzgxdVar6;
                                            unsafe = unsafe3;
                                            i9 = i17;
                                            i10 = i61;
                                            i36 = i13;
                                            zzhalVar = this;
                                        } else {
                                            obj2 = obj;
                                            i5 = i5;
                                            zzgxdVar5 = zzgxdVar6;
                                            unsafe6 = unsafe3;
                                            i4 = i18;
                                            i38 = i17;
                                            iZzs = i11;
                                            i35 = i61;
                                            i36 = i13;
                                            i33 = 3;
                                            i34 = -1;
                                            zzhalVar = this;
                                        }
                                        iZze = iZzg;
                                        break;
                                    case 27:
                                        i23 = i4;
                                        i16 = iZzi;
                                        if (i41 == 2) {
                                            zzhbb zzhbbVarZzx = zzhalVar.zzx(iZzs);
                                            i20 = i43 == true ? 1 : 0;
                                            unsafe4 = unsafe9;
                                            i22 = i23;
                                            zzgxdVar6 = zzgxdVar6;
                                            i61 = i61;
                                            i21 = iZzs;
                                            iZzh = zzgxe.zze(zzhbbVarZzx, i43 == true ? 1 : 0, bArr, i16, i4, zzgzjVar, zzgxdVar);
                                            i11 = i21;
                                            i18 = i22;
                                            i17 = i20;
                                            iZzg = iZzh;
                                            unsafe3 = unsafe4;
                                            if (iZzg != i16) {
                                                obj2 = obj;
                                                i5 = i5;
                                                iZzi = iZzg;
                                                zzgxdVar5 = zzgxdVar6;
                                                unsafe = unsafe3;
                                                i9 = i17;
                                                i10 = i61;
                                                i36 = i13;
                                                zzhalVar = this;
                                            } else {
                                                obj2 = obj;
                                                i5 = i5;
                                                zzgxdVar5 = zzgxdVar6;
                                                unsafe6 = unsafe3;
                                                i4 = i18;
                                                i38 = i17;
                                                iZzs = i11;
                                                i35 = i61;
                                                i36 = i13;
                                                i33 = 3;
                                                i34 = -1;
                                                zzhalVar = this;
                                            }
                                            iZze = iZzg;
                                        } else {
                                            i11 = iZzs;
                                            unsafe3 = unsafe9;
                                            int i87 = i23;
                                            i17 = i43 == true ? 1 : 0;
                                            i18 = i87;
                                            iZzg = i16;
                                            if (iZzg != i16) {
                                                obj2 = obj;
                                                i5 = i5;
                                                iZzi = iZzg;
                                                zzgxdVar5 = zzgxdVar6;
                                                unsafe = unsafe3;
                                                i9 = i17;
                                                i10 = i61;
                                                i36 = i13;
                                                zzhalVar = this;
                                            } else {
                                                obj2 = obj;
                                                i5 = i5;
                                                zzgxdVar5 = zzgxdVar6;
                                                unsafe6 = unsafe3;
                                                i4 = i18;
                                                i38 = i17;
                                                iZzs = i11;
                                                i35 = i61;
                                                i36 = i13;
                                                i33 = 3;
                                                i34 = -1;
                                                zzhalVar = this;
                                            }
                                            iZze = iZzg;
                                        }
                                        break;
                                    case Service.MONITORING_FIELD_NUMBER /* 28 */:
                                        i23 = i4;
                                        i16 = iZzi;
                                        if (i41 == 2) {
                                            iZzg = zzgxe.zzh(bArr2, i16, zzgxdVar6);
                                            int i88 = zzgxdVar6.zza;
                                            if (i88 < 0) {
                                                throw new zzgzm("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                            if (i88 > bArr2.length - iZzg) {
                                                throw new zzgzm("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            if (i88 == 0) {
                                                zzgzjVar.add(zzgxp.zzb);
                                            } else {
                                                zzgzjVar.add(zzgxp.zzv(bArr2, iZzg, i88));
                                                iZzg += i88;
                                            }
                                            while (iZzg < i23) {
                                                int iZzh13 = zzgxe.zzh(bArr2, iZzg, zzgxdVar6);
                                                if (i43 != zzgxdVar6.zza) {
                                                    zzgxdVar6 = zzgxdVar6;
                                                    i11 = iZzs;
                                                    unsafe3 = unsafe9;
                                                    int i89 = i23;
                                                    i17 = i43 == true ? 1 : 0;
                                                    i18 = i89;
                                                    if (iZzg != i16) {
                                                        obj2 = obj;
                                                        i5 = i5;
                                                        iZzi = iZzg;
                                                        zzgxdVar5 = zzgxdVar6;
                                                        unsafe = unsafe3;
                                                        i9 = i17;
                                                        i10 = i61;
                                                        i36 = i13;
                                                        zzhalVar = this;
                                                    } else {
                                                        obj2 = obj;
                                                        i5 = i5;
                                                        zzgxdVar5 = zzgxdVar6;
                                                        unsafe6 = unsafe3;
                                                        i4 = i18;
                                                        i38 = i17;
                                                        iZzs = i11;
                                                        i35 = i61;
                                                        i36 = i13;
                                                        i33 = 3;
                                                        i34 = -1;
                                                        zzhalVar = this;
                                                    }
                                                    iZze = iZzg;
                                                    break;
                                                } else {
                                                    iZzg = zzgxe.zzh(bArr2, iZzh13, zzgxdVar6);
                                                    int i90 = zzgxdVar6.zza;
                                                    if (i90 < 0) {
                                                        throw new zzgzm("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    }
                                                    if (i90 > bArr2.length - iZzg) {
                                                        throw new zzgzm("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                    }
                                                    if (i90 == 0) {
                                                        zzgzjVar.add(zzgxp.zzb);
                                                    } else {
                                                        zzgzjVar.add(zzgxp.zzv(bArr2, iZzg, i90));
                                                        iZzg += i90;
                                                    }
                                                }
                                            }
                                            zzgxdVar6 = zzgxdVar6;
                                            i11 = iZzs;
                                            unsafe3 = unsafe9;
                                            int i810 = i23;
                                            i17 = i43 == true ? 1 : 0;
                                            i18 = i810;
                                            if (iZzg != i16) {
                                                obj2 = obj;
                                                i5 = i5;
                                                iZzi = iZzg;
                                                zzgxdVar5 = zzgxdVar6;
                                                unsafe = unsafe3;
                                                i9 = i17;
                                                i10 = i61;
                                                i36 = i13;
                                                zzhalVar = this;
                                            } else {
                                                obj2 = obj;
                                                i5 = i5;
                                                zzgxdVar5 = zzgxdVar6;
                                                unsafe6 = unsafe3;
                                                i4 = i18;
                                                i38 = i17;
                                                iZzs = i11;
                                                i35 = i61;
                                                i36 = i13;
                                                i33 = 3;
                                                i34 = -1;
                                                zzhalVar = this;
                                            }
                                            iZze = iZzg;
                                        }
                                        i11 = iZzs;
                                        unsafe3 = unsafe9;
                                        int i811 = i23;
                                        i17 = i43 == true ? 1 : 0;
                                        i18 = i811;
                                        iZzg = i16;
                                        if (iZzg != i16) {
                                            obj2 = obj;
                                            i5 = i5;
                                            iZzi = iZzg;
                                            zzgxdVar5 = zzgxdVar6;
                                            unsafe = unsafe3;
                                            i9 = i17;
                                            i10 = i61;
                                            i36 = i13;
                                            zzhalVar = this;
                                        } else {
                                            obj2 = obj;
                                            i5 = i5;
                                            zzgxdVar5 = zzgxdVar6;
                                            unsafe6 = unsafe3;
                                            i4 = i18;
                                            i38 = i17;
                                            iZzs = i11;
                                            i35 = i61;
                                            i36 = i13;
                                            i33 = 3;
                                            i34 = -1;
                                            zzhalVar = this;
                                        }
                                        iZze = iZzg;
                                        break;
                                    case 30:
                                    case 44:
                                        i23 = i4;
                                        i16 = iZzi;
                                        if (i41 != 2) {
                                            if (i41 == 0) {
                                                iZzj = zzgxe.zzj(i43 == true ? 1 : 0, bArr, i16, i4, zzgzjVar, zzgxdVar);
                                            }
                                            i11 = iZzs;
                                            unsafe3 = unsafe9;
                                            int i812 = i23;
                                            i17 = i43 == true ? 1 : 0;
                                            i18 = i812;
                                            iZzg = i16;
                                            if (iZzg != i16) {
                                                obj2 = obj;
                                                i5 = i5;
                                                iZzi = iZzg;
                                                zzgxdVar5 = zzgxdVar6;
                                                unsafe = unsafe3;
                                                i9 = i17;
                                                i10 = i61;
                                                i36 = i13;
                                                zzhalVar = this;
                                            } else {
                                                obj2 = obj;
                                                i5 = i5;
                                                zzgxdVar5 = zzgxdVar6;
                                                unsafe6 = unsafe3;
                                                i4 = i18;
                                                i38 = i17;
                                                iZzs = i11;
                                                i35 = i61;
                                                i36 = i13;
                                                i33 = 3;
                                                i34 = -1;
                                                zzhalVar = this;
                                            }
                                            iZze = iZzg;
                                        } else {
                                            iZzj = zzgxe.zzf(bArr2, i16, zzgzjVar, zzgxdVar6);
                                        }
                                        int i91 = iZzj;
                                        zzhbd.zzn(obj, i61, zzgzjVar, zzhalVar.zzw(iZzs), null, zzhalVar.zzm);
                                        iZzg = i91;
                                        zzgxdVar6 = zzgxdVar6;
                                        i11 = iZzs;
                                        unsafe3 = unsafe9;
                                        int i813 = i23;
                                        i17 = i43 == true ? 1 : 0;
                                        i18 = i813;
                                        if (iZzg != i16) {
                                            obj2 = obj;
                                            i5 = i5;
                                            iZzi = iZzg;
                                            zzgxdVar5 = zzgxdVar6;
                                            unsafe = unsafe3;
                                            i9 = i17;
                                            i10 = i61;
                                            i36 = i13;
                                            zzhalVar = this;
                                        } else {
                                            obj2 = obj;
                                            i5 = i5;
                                            zzgxdVar5 = zzgxdVar6;
                                            unsafe6 = unsafe3;
                                            i4 = i18;
                                            i38 = i17;
                                            iZzs = i11;
                                            i35 = i61;
                                            i36 = i13;
                                            i33 = 3;
                                            i34 = -1;
                                            zzhalVar = this;
                                        }
                                        iZze = iZzg;
                                        break;
                                    case 33:
                                    case 47:
                                        i23 = i4;
                                        i16 = iZzi;
                                        if (i41 != 2) {
                                            if (i41 == 0) {
                                                int i92 = zzgxe.zza;
                                                zzgyy zzgyyVar3 = (zzgyy) zzgzjVar;
                                                iZzg = zzgxe.zzh(bArr2, i16, zzgxdVar6);
                                                zzgyyVar3.zzi(zzgxv.zzD(zzgxdVar6.zza));
                                                while (iZzg < i23) {
                                                    int iZzh14 = zzgxe.zzh(bArr2, iZzg, zzgxdVar6);
                                                    if (i43 == zzgxdVar6.zza) {
                                                        iZzg = zzgxe.zzh(bArr2, iZzh14, zzgxdVar6);
                                                        zzgyyVar3.zzi(zzgxv.zzD(zzgxdVar6.zza));
                                                    }
                                                }
                                            }
                                            i11 = iZzs;
                                            unsafe3 = unsafe9;
                                            int i814 = i23;
                                            i17 = i43 == true ? 1 : 0;
                                            i18 = i814;
                                            iZzg = i16;
                                            if (iZzg != i16) {
                                                obj2 = obj;
                                                i5 = i5;
                                                iZzi = iZzg;
                                                zzgxdVar5 = zzgxdVar6;
                                                unsafe = unsafe3;
                                                i9 = i17;
                                                i10 = i61;
                                                i36 = i13;
                                                zzhalVar = this;
                                            } else {
                                                obj2 = obj;
                                                i5 = i5;
                                                zzgxdVar5 = zzgxdVar6;
                                                unsafe6 = unsafe3;
                                                i4 = i18;
                                                i38 = i17;
                                                iZzs = i11;
                                                i35 = i61;
                                                i36 = i13;
                                                i33 = 3;
                                                i34 = -1;
                                                zzhalVar = this;
                                            }
                                            iZze = iZzg;
                                        } else {
                                            int i93 = zzgxe.zza;
                                            zzgyy zzgyyVar4 = (zzgyy) zzgzjVar;
                                            iZzg = zzgxe.zzh(bArr2, i16, zzgxdVar6);
                                            int i94 = zzgxdVar6.zza + iZzg;
                                            while (iZzg < i94) {
                                                iZzg = zzgxe.zzh(bArr2, iZzg, zzgxdVar6);
                                                zzgyyVar4.zzi(zzgxv.zzD(zzgxdVar6.zza));
                                            }
                                            if (iZzg != i94) {
                                                throw new zzgzm("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        zzgxdVar6 = zzgxdVar6;
                                        i11 = iZzs;
                                        unsafe3 = unsafe9;
                                        int i815 = i23;
                                        i17 = i43 == true ? 1 : 0;
                                        i18 = i815;
                                        if (iZzg != i16) {
                                            obj2 = obj;
                                            i5 = i5;
                                            iZzi = iZzg;
                                            zzgxdVar5 = zzgxdVar6;
                                            unsafe = unsafe3;
                                            i9 = i17;
                                            i10 = i61;
                                            i36 = i13;
                                            zzhalVar = this;
                                        } else {
                                            obj2 = obj;
                                            i5 = i5;
                                            zzgxdVar5 = zzgxdVar6;
                                            unsafe6 = unsafe3;
                                            i4 = i18;
                                            i38 = i17;
                                            iZzs = i11;
                                            i35 = i61;
                                            i36 = i13;
                                            i33 = 3;
                                            i34 = -1;
                                            zzhalVar = this;
                                        }
                                        iZze = iZzg;
                                        break;
                                    case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                                    case 48:
                                        i23 = i4;
                                        i16 = iZzi;
                                        if (i41 != 2) {
                                            if (i41 == 0) {
                                                int i95 = zzgxe.zza;
                                                zzgzx zzgzxVar5 = (zzgzx) zzgzjVar;
                                                iZzg = zzgxe.zzk(bArr2, i16, zzgxdVar6);
                                                zzgzxVar5.zzg(zzgxv.zzF(zzgxdVar6.zzb));
                                                while (iZzg < i23) {
                                                    int iZzh15 = zzgxe.zzh(bArr2, iZzg, zzgxdVar6);
                                                    if (i43 == zzgxdVar6.zza) {
                                                        iZzg = zzgxe.zzk(bArr2, iZzh15, zzgxdVar6);
                                                        zzgzxVar5.zzg(zzgxv.zzF(zzgxdVar6.zzb));
                                                    }
                                                }
                                            }
                                            i11 = iZzs;
                                            unsafe3 = unsafe9;
                                            int i816 = i23;
                                            i17 = i43 == true ? 1 : 0;
                                            i18 = i816;
                                            iZzg = i16;
                                            if (iZzg != i16) {
                                                obj2 = obj;
                                                i5 = i5;
                                                iZzi = iZzg;
                                                zzgxdVar5 = zzgxdVar6;
                                                unsafe = unsafe3;
                                                i9 = i17;
                                                i10 = i61;
                                                i36 = i13;
                                                zzhalVar = this;
                                            } else {
                                                obj2 = obj;
                                                i5 = i5;
                                                zzgxdVar5 = zzgxdVar6;
                                                unsafe6 = unsafe3;
                                                i4 = i18;
                                                i38 = i17;
                                                iZzs = i11;
                                                i35 = i61;
                                                i36 = i13;
                                                i33 = 3;
                                                i34 = -1;
                                                zzhalVar = this;
                                            }
                                            iZze = iZzg;
                                        } else {
                                            int i96 = zzgxe.zza;
                                            zzgzx zzgzxVar6 = (zzgzx) zzgzjVar;
                                            iZzg = zzgxe.zzh(bArr2, i16, zzgxdVar6);
                                            int i97 = zzgxdVar6.zza + iZzg;
                                            while (iZzg < i97) {
                                                iZzg = zzgxe.zzk(bArr2, iZzg, zzgxdVar6);
                                                zzgzxVar6.zzg(zzgxv.zzF(zzgxdVar6.zzb));
                                            }
                                            if (iZzg != i97) {
                                                throw new zzgzm("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        zzgxdVar6 = zzgxdVar6;
                                        i11 = iZzs;
                                        unsafe3 = unsafe9;
                                        int i817 = i23;
                                        i17 = i43 == true ? 1 : 0;
                                        i18 = i817;
                                        if (iZzg != i16) {
                                            obj2 = obj;
                                            i5 = i5;
                                            iZzi = iZzg;
                                            zzgxdVar5 = zzgxdVar6;
                                            unsafe = unsafe3;
                                            i9 = i17;
                                            i10 = i61;
                                            i36 = i13;
                                            zzhalVar = this;
                                        } else {
                                            obj2 = obj;
                                            i5 = i5;
                                            zzgxdVar5 = zzgxdVar6;
                                            unsafe6 = unsafe3;
                                            i4 = i18;
                                            i38 = i17;
                                            iZzs = i11;
                                            i35 = i61;
                                            i36 = i13;
                                            i33 = 3;
                                            i34 = -1;
                                            zzhalVar = this;
                                        }
                                        iZze = iZzg;
                                        break;
                                    default:
                                        if (i41 == 3) {
                                            int i98 = ((i43 == true ? 1 : 0) & (-8)) | 4;
                                            zzhbb zzhbbVarZzx2 = zzhalVar.zzx(iZzs);
                                            i16 = iZzi;
                                            iZzg = zzgxe.zzc(zzhbbVarZzx2, bArr, iZzi, i4, i98, zzgxdVar);
                                            zzgzjVar.add(zzgxdVar6.zzc);
                                            for (int i99 = i4; iZzg < i99; i99 = i99) {
                                                int iZzh16 = zzgxe.zzh(bArr2, iZzg, zzgxdVar6);
                                                if (i43 != zzgxdVar6.zza) {
                                                    i23 = i99;
                                                    zzgxdVar6 = zzgxdVar6;
                                                    i11 = iZzs;
                                                    unsafe3 = unsafe9;
                                                    int i818 = i23;
                                                    i17 = i43 == true ? 1 : 0;
                                                    i18 = i818;
                                                    if (iZzg != i16) {
                                                        obj2 = obj;
                                                        i5 = i5;
                                                        iZzi = iZzg;
                                                        zzgxdVar5 = zzgxdVar6;
                                                        unsafe = unsafe3;
                                                        i9 = i17;
                                                        i10 = i61;
                                                        i36 = i13;
                                                        zzhalVar = this;
                                                    } else {
                                                        obj2 = obj;
                                                        i5 = i5;
                                                        zzgxdVar5 = zzgxdVar6;
                                                        unsafe6 = unsafe3;
                                                        i4 = i18;
                                                        i38 = i17;
                                                        iZzs = i11;
                                                        i35 = i61;
                                                        i36 = i13;
                                                        i33 = 3;
                                                        i34 = -1;
                                                        zzhalVar = this;
                                                    }
                                                    iZze = iZzg;
                                                } else {
                                                    iZzg = zzgxe.zzc(zzhbbVarZzx2, bArr, iZzh16, i4, i98, zzgxdVar);
                                                    zzgzjVar.add(zzgxdVar6.zzc);
                                                }
                                                break;
                                            }
                                            i23 = i99;
                                            zzgxdVar6 = zzgxdVar6;
                                            i11 = iZzs;
                                            unsafe3 = unsafe9;
                                            int i819 = i23;
                                            i17 = i43 == true ? 1 : 0;
                                            i18 = i819;
                                            if (iZzg != i16) {
                                                obj2 = obj;
                                                i5 = i5;
                                                iZzi = iZzg;
                                                zzgxdVar5 = zzgxdVar6;
                                                unsafe = unsafe3;
                                                i9 = i17;
                                                i10 = i61;
                                                i36 = i13;
                                                zzhalVar = this;
                                            } else {
                                                obj2 = obj;
                                                i5 = i5;
                                                zzgxdVar5 = zzgxdVar6;
                                                unsafe6 = unsafe3;
                                                i4 = i18;
                                                i38 = i17;
                                                iZzs = i11;
                                                i35 = i61;
                                                i36 = i13;
                                                i33 = 3;
                                                i34 = -1;
                                                zzhalVar = this;
                                            }
                                            iZze = iZzg;
                                        } else {
                                            i16 = iZzi;
                                            i61 = i61;
                                            i17 = i43 == true ? 1 : 0;
                                            zzgxdVar6 = zzgxdVar6;
                                            i11 = iZzs;
                                            unsafe3 = unsafe9;
                                            i18 = i4;
                                            iZzg = i16;
                                            if (iZzg != i16) {
                                                obj2 = obj;
                                                i5 = i5;
                                                iZzi = iZzg;
                                                zzgxdVar5 = zzgxdVar6;
                                                unsafe = unsafe3;
                                                i9 = i17;
                                                i10 = i61;
                                                i36 = i13;
                                                zzhalVar = this;
                                            } else {
                                                obj2 = obj;
                                                i5 = i5;
                                                zzgxdVar5 = zzgxdVar6;
                                                unsafe6 = unsafe3;
                                                i4 = i18;
                                                i38 = i17;
                                                iZzs = i11;
                                                i35 = i61;
                                                i36 = i13;
                                                i33 = 3;
                                                i34 = -1;
                                                zzhalVar = this;
                                            }
                                            iZze = iZzg;
                                        }
                                        break;
                                }
                            } else {
                                int i100 = iZzi;
                                i60 = i61;
                                i15 = i43 == true ? 1 : 0;
                                i11 = iZzs;
                                unsafe2 = unsafe9;
                                if (iZzt != 50) {
                                    zzhalVar = this;
                                    obj2 = obj;
                                    Unsafe unsafe11 = zzb;
                                    long j5 = iArr[i11 + 2] & 1048575;
                                    switch (iZzt) {
                                        case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                                            i24 = i100;
                                            i9 = i15 == true ? 1 : 0;
                                            i25 = i11;
                                            zzgxdVar5 = zzgxdVar6;
                                            i10 = i60;
                                            unsafe = unsafe2;
                                            if (i41 == 1) {
                                                iZzk2 = i24 + 8;
                                                unsafe11.putObject(obj2, j3, Double.valueOf(Double.longBitsToDouble(zzgxe.zzn(bArr2, i24))));
                                                unsafe11.putInt(obj2, j5, i10);
                                            } else {
                                                iZzk2 = i24;
                                            }
                                            if (iZzk2 != i24) {
                                                unsafe6 = unsafe;
                                                i38 = i9 == true ? 1 : 0;
                                                iZze = iZzk2;
                                                i35 = i10;
                                                i36 = i13;
                                                iZzs = i25;
                                                i33 = 3;
                                                i34 = -1;
                                            } else {
                                                i5 = i5;
                                                iZzi = iZzk2;
                                                i36 = i13;
                                                i11 = i25;
                                            }
                                            break;
                                        case IronSourceConstants.SET_USER_ID /* 52 */:
                                            i24 = i100;
                                            i9 = i15 == true ? 1 : 0;
                                            i25 = i11;
                                            zzgxdVar5 = zzgxdVar6;
                                            i10 = i60;
                                            unsafe = unsafe2;
                                            if (i41 == 5) {
                                                iZzk2 = i24 + 4;
                                                unsafe11.putObject(obj2, j3, Float.valueOf(Float.intBitsToFloat(zzgxe.zzb(bArr2, i24))));
                                                unsafe11.putInt(obj2, j5, i10);
                                            } else {
                                                iZzk2 = i24;
                                            }
                                            if (iZzk2 != i24) {
                                                unsafe6 = unsafe;
                                                i38 = i9 == true ? 1 : 0;
                                                iZze = iZzk2;
                                                i35 = i10;
                                                i36 = i13;
                                                iZzs = i25;
                                                i33 = 3;
                                                i34 = -1;
                                            } else {
                                                i5 = i5;
                                                iZzi = iZzk2;
                                                i36 = i13;
                                                i11 = i25;
                                            }
                                            break;
                                        case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                                        case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                                            i24 = i100;
                                            i9 = i15 == true ? 1 : 0;
                                            i25 = i11;
                                            zzgxdVar5 = zzgxdVar6;
                                            i26 = i60;
                                            unsafe = unsafe2;
                                            if (i41 == 0) {
                                                iZzk2 = zzgxe.zzk(bArr2, i24, zzgxdVar5);
                                                unsafe11.putObject(obj2, j3, Long.valueOf(zzgxdVar5.zzb));
                                                i10 = i26;
                                                unsafe11.putInt(obj2, j5, i10);
                                            } else {
                                                i10 = i26;
                                                iZzk2 = i24;
                                            }
                                            if (iZzk2 != i24) {
                                                unsafe6 = unsafe;
                                                i38 = i9 == true ? 1 : 0;
                                                iZze = iZzk2;
                                                i35 = i10;
                                                i36 = i13;
                                                iZzs = i25;
                                                i33 = 3;
                                                i34 = -1;
                                            } else {
                                                i5 = i5;
                                                iZzi = iZzk2;
                                                i36 = i13;
                                                i11 = i25;
                                            }
                                            break;
                                        case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                                        case IronSourceConstants.RETRY_LIMIT /* 62 */:
                                            i24 = i100;
                                            i9 = i15 == true ? 1 : 0;
                                            i25 = i11;
                                            zzgxdVar5 = zzgxdVar6;
                                            i26 = i60;
                                            unsafe = unsafe2;
                                            if (i41 == 0) {
                                                iZzk2 = zzgxe.zzh(bArr2, i24, zzgxdVar5);
                                                unsafe11.putObject(obj2, j3, Integer.valueOf(zzgxdVar5.zza));
                                                unsafe11.putInt(obj2, j5, i26);
                                                i10 = i26;
                                                if (iZzk2 != i24) {
                                                    unsafe6 = unsafe;
                                                    i38 = i9 == true ? 1 : 0;
                                                    iZze = iZzk2;
                                                    i35 = i10;
                                                    i36 = i13;
                                                    iZzs = i25;
                                                    i33 = 3;
                                                    i34 = -1;
                                                } else {
                                                    i5 = i5;
                                                    iZzi = iZzk2;
                                                    i36 = i13;
                                                    i11 = i25;
                                                }
                                            }
                                            i10 = i26;
                                            iZzk2 = i24;
                                            if (iZzk2 != i24) {
                                                unsafe6 = unsafe;
                                                i38 = i9 == true ? 1 : 0;
                                                iZze = iZzk2;
                                                i35 = i10;
                                                i36 = i13;
                                                iZzs = i25;
                                                i33 = 3;
                                                i34 = -1;
                                            } else {
                                                i5 = i5;
                                                iZzi = iZzk2;
                                                i36 = i13;
                                                i11 = i25;
                                            }
                                            break;
                                        case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                                        case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                                            i24 = i100;
                                            i9 = i15 == true ? 1 : 0;
                                            i25 = i11;
                                            zzgxdVar5 = zzgxdVar6;
                                            i26 = i60;
                                            unsafe = unsafe2;
                                            if (i41 == 1) {
                                                iZzk2 = i24 + 8;
                                                unsafe11.putObject(obj2, j3, Long.valueOf(zzgxe.zzn(bArr2, i24)));
                                                unsafe11.putInt(obj2, j5, i26);
                                                i10 = i26;
                                                if (iZzk2 != i24) {
                                                    unsafe6 = unsafe;
                                                    i38 = i9 == true ? 1 : 0;
                                                    iZze = iZzk2;
                                                    i35 = i10;
                                                    i36 = i13;
                                                    iZzs = i25;
                                                    i33 = 3;
                                                    i34 = -1;
                                                } else {
                                                    i5 = i5;
                                                    iZzi = iZzk2;
                                                    i36 = i13;
                                                    i11 = i25;
                                                }
                                            }
                                            i10 = i26;
                                            iZzk2 = i24;
                                            if (iZzk2 != i24) {
                                                unsafe6 = unsafe;
                                                i38 = i9 == true ? 1 : 0;
                                                iZze = iZzk2;
                                                i35 = i10;
                                                i36 = i13;
                                                iZzs = i25;
                                                i33 = 3;
                                                i34 = -1;
                                            } else {
                                                i5 = i5;
                                                iZzi = iZzk2;
                                                i36 = i13;
                                                i11 = i25;
                                            }
                                            break;
                                        case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                                        case 64:
                                            i24 = i100;
                                            i9 = i15 == true ? 1 : 0;
                                            i25 = i11;
                                            zzgxdVar5 = zzgxdVar6;
                                            i26 = i60;
                                            unsafe = unsafe2;
                                            if (i41 == 5) {
                                                iZzk2 = i24 + 4;
                                                unsafe11.putObject(obj2, j3, Integer.valueOf(zzgxe.zzb(bArr2, i24)));
                                                unsafe11.putInt(obj2, j5, i26);
                                                i10 = i26;
                                                if (iZzk2 != i24) {
                                                    unsafe6 = unsafe;
                                                    i38 = i9 == true ? 1 : 0;
                                                    iZze = iZzk2;
                                                    i35 = i10;
                                                    i36 = i13;
                                                    iZzs = i25;
                                                    i33 = 3;
                                                    i34 = -1;
                                                } else {
                                                    i5 = i5;
                                                    iZzi = iZzk2;
                                                    i36 = i13;
                                                    i11 = i25;
                                                }
                                            }
                                            i10 = i26;
                                            iZzk2 = i24;
                                            if (iZzk2 != i24) {
                                                unsafe6 = unsafe;
                                                i38 = i9 == true ? 1 : 0;
                                                iZze = iZzk2;
                                                i35 = i10;
                                                i36 = i13;
                                                iZzs = i25;
                                                i33 = 3;
                                                i34 = -1;
                                            } else {
                                                i5 = i5;
                                                iZzi = iZzk2;
                                                i36 = i13;
                                                i11 = i25;
                                            }
                                            break;
                                        case 58:
                                            i24 = i100;
                                            i9 = i15 == true ? 1 : 0;
                                            i25 = i11;
                                            zzgxdVar5 = zzgxdVar6;
                                            i26 = i60;
                                            unsafe = unsafe2;
                                            if (i41 == 0) {
                                                iZzk2 = zzgxe.zzk(bArr2, i24, zzgxdVar5);
                                                unsafe11.putObject(obj2, j3, Boolean.valueOf(zzgxdVar5.zzb != 0));
                                                unsafe11.putInt(obj2, j5, i26);
                                                i10 = i26;
                                                if (iZzk2 != i24) {
                                                    unsafe6 = unsafe;
                                                    i38 = i9 == true ? 1 : 0;
                                                    iZze = iZzk2;
                                                    i35 = i10;
                                                    i36 = i13;
                                                    iZzs = i25;
                                                    i33 = 3;
                                                    i34 = -1;
                                                } else {
                                                    i5 = i5;
                                                    iZzi = iZzk2;
                                                    i36 = i13;
                                                    i11 = i25;
                                                }
                                            }
                                            i10 = i26;
                                            iZzk2 = i24;
                                            if (iZzk2 != i24) {
                                                unsafe6 = unsafe;
                                                i38 = i9 == true ? 1 : 0;
                                                iZze = iZzk2;
                                                i35 = i10;
                                                i36 = i13;
                                                iZzs = i25;
                                                i33 = 3;
                                                i34 = -1;
                                            } else {
                                                i5 = i5;
                                                iZzi = iZzk2;
                                                i36 = i13;
                                                i11 = i25;
                                            }
                                            break;
                                        case 59:
                                            i24 = i100;
                                            i9 = i15 == true ? 1 : 0;
                                            i25 = i11;
                                            zzgxdVar5 = zzgxdVar6;
                                            i26 = i60;
                                            unsafe = unsafe2;
                                            if (i41 == 2) {
                                                int iZzh17 = zzgxe.zzh(bArr2, i24, zzgxdVar5);
                                                int i101 = zzgxdVar5.zza;
                                                if (i101 == 0) {
                                                    unsafe11.putObject(obj2, j3, "");
                                                } else {
                                                    int i102 = iZzh17 + i101;
                                                    if ((i42 & DriveFile.MODE_WRITE_ONLY) != 0 && !zzhbz.zzi(bArr2, iZzh17, i102)) {
                                                        throw new zzgzm("Protocol message had invalid UTF-8.");
                                                    }
                                                    unsafe11.putObject(obj2, j3, new String(bArr2, iZzh17, i101, zzgzk.zza));
                                                    iZzh17 = i102;
                                                }
                                                unsafe11.putInt(obj2, j5, i26);
                                                iZzk2 = iZzh17;
                                                i10 = i26;
                                                if (iZzk2 != i24) {
                                                    unsafe6 = unsafe;
                                                    i38 = i9 == true ? 1 : 0;
                                                    iZze = iZzk2;
                                                    i35 = i10;
                                                    i36 = i13;
                                                    iZzs = i25;
                                                    i33 = 3;
                                                    i34 = -1;
                                                } else {
                                                    i5 = i5;
                                                    iZzi = iZzk2;
                                                    i36 = i13;
                                                    i11 = i25;
                                                }
                                            }
                                            i10 = i26;
                                            iZzk2 = i24;
                                            if (iZzk2 != i24) {
                                                unsafe6 = unsafe;
                                                i38 = i9 == true ? 1 : 0;
                                                iZze = iZzk2;
                                                i35 = i10;
                                                i36 = i13;
                                                iZzs = i25;
                                                i33 = 3;
                                                i34 = -1;
                                            } else {
                                                i5 = i5;
                                                iZzi = iZzk2;
                                                i36 = i13;
                                                i11 = i25;
                                            }
                                            break;
                                        case C13864o6.f102389f /* 60 */:
                                            i24 = i100;
                                            unsafe = unsafe2;
                                            if (i41 == 2) {
                                                Object objZzB = zzhalVar.zzB(obj2, i60, i11);
                                                int iZzm2 = zzgxe.zzm(objZzB, zzhalVar.zzx(i11), bArr, i24, i4, zzgxdVar);
                                                zzhalVar.zzK(obj2, i60, i11, objZzB);
                                                zzgxdVar5 = zzgxdVar;
                                                iZzk2 = iZzm2;
                                                i9 = i15 == true ? 1 : 0;
                                                i10 = i60;
                                                i25 = i11;
                                            } else {
                                                i25 = i11;
                                                i9 = i15 == true ? 1 : 0;
                                                i10 = i60;
                                                zzgxdVar5 = zzgxdVar;
                                                iZzk2 = i24;
                                            }
                                            if (iZzk2 != i24) {
                                                unsafe6 = unsafe;
                                                i38 = i9 == true ? 1 : 0;
                                                iZze = iZzk2;
                                                i35 = i10;
                                                i36 = i13;
                                                iZzs = i25;
                                                i33 = 3;
                                                i34 = -1;
                                            } else {
                                                i5 = i5;
                                                iZzi = iZzk2;
                                                i36 = i13;
                                                i11 = i25;
                                            }
                                            break;
                                        case 61:
                                            i24 = i100;
                                            i27 = i11;
                                            zzgxdVar3 = zzgxdVar6;
                                            i28 = i60;
                                            unsafe = unsafe2;
                                            if (i41 == 2) {
                                                iZza = zzgxe.zza(bArr2, i24, zzgxdVar3);
                                                unsafe11.putObject(obj2, j3, zzgxdVar3.zzc);
                                                unsafe11.putInt(obj2, j5, i28);
                                                i25 = i27;
                                                i10 = i28;
                                                iZzk2 = iZza;
                                                zzgxdVar5 = zzgxdVar3;
                                                i9 = i15 == true ? 1 : 0;
                                                if (iZzk2 != i24) {
                                                    unsafe6 = unsafe;
                                                    i38 = i9 == true ? 1 : 0;
                                                    iZze = iZzk2;
                                                    i35 = i10;
                                                    i36 = i13;
                                                    iZzs = i25;
                                                    i33 = 3;
                                                    i34 = -1;
                                                } else {
                                                    i5 = i5;
                                                    iZzi = iZzk2;
                                                    i36 = i13;
                                                    i11 = i25;
                                                }
                                            }
                                            i25 = i27;
                                            i10 = i28;
                                            zzgxdVar5 = zzgxdVar3;
                                            i9 = i15 == true ? 1 : 0;
                                            iZzk2 = i24;
                                            if (iZzk2 != i24) {
                                                unsafe6 = unsafe;
                                                i38 = i9 == true ? 1 : 0;
                                                iZze = iZzk2;
                                                i35 = i10;
                                                i36 = i13;
                                                iZzs = i25;
                                                i33 = 3;
                                                i34 = -1;
                                            } else {
                                                i5 = i5;
                                                iZzi = iZzk2;
                                                i36 = i13;
                                                i11 = i25;
                                            }
                                            break;
                                        case 63:
                                            i24 = i100;
                                            i27 = i11;
                                            zzgxdVar3 = zzgxdVar6;
                                            i28 = i60;
                                            unsafe = unsafe2;
                                            if (i41 == 0) {
                                                iZza = zzgxe.zzh(bArr2, i24, zzgxdVar3);
                                                int i103 = zzgxdVar3.zza;
                                                zzgzd zzgzdVarZzw2 = zzhalVar.zzw(i27);
                                                if (zzgzdVarZzw2 == null || zzgzdVarZzw2.zza(i103)) {
                                                    unsafe11.putObject(obj2, j3, Integer.valueOf(i103));
                                                    unsafe11.putInt(obj2, j5, i28);
                                                } else {
                                                    zzd(obj).zzj(i15 == true ? 1 : 0, Long.valueOf(i103));
                                                }
                                                i25 = i27;
                                                i10 = i28;
                                                iZzk2 = iZza;
                                                zzgxdVar5 = zzgxdVar3;
                                                i9 = i15 == true ? 1 : 0;
                                                if (iZzk2 != i24) {
                                                    unsafe6 = unsafe;
                                                    i38 = i9 == true ? 1 : 0;
                                                    iZze = iZzk2;
                                                    i35 = i10;
                                                    i36 = i13;
                                                    iZzs = i25;
                                                    i33 = 3;
                                                    i34 = -1;
                                                } else {
                                                    i5 = i5;
                                                    iZzi = iZzk2;
                                                    i36 = i13;
                                                    i11 = i25;
                                                }
                                            }
                                            i25 = i27;
                                            i10 = i28;
                                            zzgxdVar5 = zzgxdVar3;
                                            i9 = i15 == true ? 1 : 0;
                                            iZzk2 = i24;
                                            if (iZzk2 != i24) {
                                                unsafe6 = unsafe;
                                                i38 = i9 == true ? 1 : 0;
                                                iZze = iZzk2;
                                                i35 = i10;
                                                i36 = i13;
                                                iZzs = i25;
                                                i33 = 3;
                                                i34 = -1;
                                            } else {
                                                i5 = i5;
                                                iZzi = iZzk2;
                                                i36 = i13;
                                                i11 = i25;
                                            }
                                            break;
                                        case 66:
                                            i24 = i100;
                                            i27 = i11;
                                            zzgxdVar3 = zzgxdVar6;
                                            i28 = i60;
                                            unsafe = unsafe2;
                                            if (i41 == 0) {
                                                iZza = zzgxe.zzh(bArr2, i24, zzgxdVar3);
                                                unsafe11.putObject(obj2, j3, Integer.valueOf(zzgxv.zzD(zzgxdVar3.zza)));
                                                unsafe11.putInt(obj2, j5, i28);
                                                i25 = i27;
                                                i10 = i28;
                                                iZzk2 = iZza;
                                                zzgxdVar5 = zzgxdVar3;
                                                i9 = i15 == true ? 1 : 0;
                                                if (iZzk2 != i24) {
                                                    unsafe6 = unsafe;
                                                    i38 = i9 == true ? 1 : 0;
                                                    iZze = iZzk2;
                                                    i35 = i10;
                                                    i36 = i13;
                                                    iZzs = i25;
                                                    i33 = 3;
                                                    i34 = -1;
                                                } else {
                                                    i5 = i5;
                                                    iZzi = iZzk2;
                                                    i36 = i13;
                                                    i11 = i25;
                                                }
                                            }
                                            i25 = i27;
                                            i10 = i28;
                                            zzgxdVar5 = zzgxdVar3;
                                            i9 = i15 == true ? 1 : 0;
                                            iZzk2 = i24;
                                            if (iZzk2 != i24) {
                                                unsafe6 = unsafe;
                                                i38 = i9 == true ? 1 : 0;
                                                iZze = iZzk2;
                                                i35 = i10;
                                                i36 = i13;
                                                iZzs = i25;
                                                i33 = 3;
                                                i34 = -1;
                                            } else {
                                                i5 = i5;
                                                iZzi = iZzk2;
                                                i36 = i13;
                                                i11 = i25;
                                            }
                                            break;
                                        case 67:
                                            i27 = i11;
                                            zzgxdVar3 = zzgxdVar6;
                                            i28 = i60;
                                            if (i41 == 0) {
                                                i24 = i100;
                                                iZza = zzgxe.zzk(bArr2, i24, zzgxdVar3);
                                                unsafe = unsafe2;
                                                unsafe11.putObject(obj2, j3, Long.valueOf(zzgxv.zzF(zzgxdVar3.zzb)));
                                                unsafe11.putInt(obj2, j5, i28);
                                                i25 = i27;
                                                i10 = i28;
                                                iZzk2 = iZza;
                                                zzgxdVar5 = zzgxdVar3;
                                                i9 = i15 == true ? 1 : 0;
                                                if (iZzk2 != i24) {
                                                    unsafe6 = unsafe;
                                                    i38 = i9 == true ? 1 : 0;
                                                    iZze = iZzk2;
                                                    i35 = i10;
                                                    i36 = i13;
                                                    iZzs = i25;
                                                    i33 = 3;
                                                    i34 = -1;
                                                } else {
                                                    i5 = i5;
                                                    iZzi = iZzk2;
                                                    i36 = i13;
                                                    i11 = i25;
                                                }
                                            } else {
                                                i24 = i100;
                                                unsafe = unsafe2;
                                                i25 = i27;
                                                i10 = i28;
                                                zzgxdVar5 = zzgxdVar3;
                                                i9 = i15 == true ? 1 : 0;
                                                iZzk2 = i24;
                                                if (iZzk2 != i24) {
                                                    unsafe6 = unsafe;
                                                    i38 = i9 == true ? 1 : 0;
                                                    iZze = iZzk2;
                                                    i35 = i10;
                                                    i36 = i13;
                                                    iZzs = i25;
                                                    i33 = 3;
                                                    i34 = -1;
                                                } else {
                                                    i5 = i5;
                                                    iZzi = iZzk2;
                                                    i36 = i13;
                                                    i11 = i25;
                                                }
                                            }
                                            break;
                                        case 68:
                                            if (i41 == 3) {
                                                int i104 = ((i15 == true ? 1 : 0) & (-8)) | 4;
                                                Object objZzB2 = zzhalVar.zzB(obj2, i60, i11);
                                                zzgxdVar3 = zzgxdVar6;
                                                int iZzl = zzgxe.zzl(objZzB2, zzhalVar.zzx(i11), bArr, i100, i4, i104, zzgxdVar);
                                                zzhalVar.zzK(obj2, i60, i11, objZzB2);
                                                i25 = i11;
                                                i10 = i60;
                                                iZzk2 = iZzl;
                                                i24 = i100;
                                                unsafe = unsafe2;
                                                zzgxdVar5 = zzgxdVar3;
                                                i9 = i15 == true ? 1 : 0;
                                                if (iZzk2 != i24) {
                                                    unsafe6 = unsafe;
                                                    i38 = i9 == true ? 1 : 0;
                                                    iZze = iZzk2;
                                                    i35 = i10;
                                                    i36 = i13;
                                                    iZzs = i25;
                                                    i33 = 3;
                                                    i34 = -1;
                                                } else {
                                                    i5 = i5;
                                                    iZzi = iZzk2;
                                                    i36 = i13;
                                                    i11 = i25;
                                                }
                                            } else {
                                                i24 = i100;
                                                i9 = i15 == true ? 1 : 0;
                                                i10 = i60;
                                                i25 = i11;
                                                zzgxdVar5 = zzgxdVar6;
                                                unsafe = unsafe2;
                                                iZzk2 = i24;
                                                if (iZzk2 != i24) {
                                                    unsafe6 = unsafe;
                                                    i38 = i9 == true ? 1 : 0;
                                                    iZze = iZzk2;
                                                    i35 = i10;
                                                    i36 = i13;
                                                    iZzs = i25;
                                                    i33 = 3;
                                                    i34 = -1;
                                                } else {
                                                    i5 = i5;
                                                    iZzi = iZzk2;
                                                    i36 = i13;
                                                    i11 = i25;
                                                }
                                            }
                                            break;
                                        default:
                                            i24 = i100;
                                            i9 = i15 == true ? 1 : 0;
                                            i25 = i11;
                                            zzgxdVar5 = zzgxdVar6;
                                            i10 = i60;
                                            unsafe = unsafe2;
                                            iZzk2 = i24;
                                            if (iZzk2 != i24) {
                                                unsafe6 = unsafe;
                                                i38 = i9 == true ? 1 : 0;
                                                iZze = iZzk2;
                                                i35 = i10;
                                                i36 = i13;
                                                iZzs = i25;
                                                i33 = 3;
                                                i34 = -1;
                                            } else {
                                                i5 = i5;
                                                iZzi = iZzk2;
                                                i36 = i13;
                                                i11 = i25;
                                            }
                                            break;
                                    }
                                } else {
                                    if (i41 == 2) {
                                        Unsafe unsafe12 = zzb;
                                        Object objZzz = zzz(i11);
                                        Object object = unsafe12.getObject(obj, j3);
                                        if (zzhad.zza(object)) {
                                            zzhac zzhacVarZzb = zzhac.zza().zzb();
                                            zzhad.zzb(zzhacVarZzb, object);
                                            unsafe12.putObject(obj, j3, zzhacVarZzb);
                                        }
                                        throw null;
                                    }
                                    zzgxdVar2 = zzgxdVar6;
                                    i14 = i100;
                                    zzhalVar = this;
                                    obj2 = obj;
                                }
                            }
                        } else if (i41 == 2) {
                            zzgzj zzgzjVarZzf2 = (zzgzj) unsafe6.getObject(obj2, j3);
                            if (!zzgzjVarZzf2.zzc()) {
                                int size2 = zzgzjVarZzf2.size();
                                zzgzjVarZzf2 = zzgzjVarZzf2.zzf(size2 == 0 ? 10 : size2 + size2);
                                unsafe6.putObject(obj2, j3, zzgzjVarZzf2);
                            }
                            iZze = zzgxe.zze(zzhalVar.zzx(iZzs), i43 == true ? 1 : 0, bArr, iZzi, i4, zzgzjVarZzf2, zzgxdVar);
                            iZzs = iZzs;
                            unsafe6 = unsafe6;
                            i38 = i43 == true ? 1 : 0;
                            i35 = i60;
                            i36 = i36;
                            i34 = -1;
                            i4 = i4;
                            i5 = i5;
                            zzgxdVar5 = zzgxdVar;
                            i33 = 3;
                        } else {
                            i13 = i36;
                            zzgxdVar2 = zzgxdVar;
                            unsafe2 = unsafe6;
                            i14 = iZzi;
                            i15 = i43 == true ? 1 : 0;
                            i11 = iZzs;
                        }
                        iZzi = i14;
                        i9 = i15;
                        unsafe = unsafe2;
                        zzgxdVar5 = zzgxdVar2;
                        i10 = i60;
                        i36 = i13;
                    }
                }
                if (i9 != i5 || i5 == 0) {
                    if (zzhalVar.zzh) {
                        zzgyh zzgyhVar = zzgxdVar5.zzd;
                        int i105 = zzgyh.zzb;
                        int i106 = zzhas.zza;
                        if (zzgyhVar != zzgyh.zza) {
                            zzhai zzhaiVar = zzhalVar.zzg;
                            int i107 = zzgxe.zza;
                            if (zzgyhVar.zzc(zzhaiVar, i10) != null) {
                                throw null;
                            }
                            i12 = i9;
                            iZzg = zzgxe.zzg(i9, bArr, iZzi, i4, zzd(obj), zzgxdVar);
                        } else {
                            i12 = i9;
                            iZzg = zzgxe.zzg(i12 == true ? 1 : 0, bArr, iZzi, i4, zzd(obj), zzgxdVar);
                        }
                    } else {
                        i12 = i9;
                        iZzg = zzgxe.zzg(i12 == true ? 1 : 0, bArr, iZzi, i4, zzd(obj), zzgxdVar);
                    }
                    unsafe6 = unsafe;
                    zzgxdVar5 = zzgxdVar;
                    i38 = i12;
                    i5 = i5;
                    i35 = i10;
                    iZzs = i11;
                    i4 = i4;
                    i33 = 3;
                    i34 = -1;
                    iZze = iZzg;
                } else {
                    i6 = i4;
                    i8 = i9;
                    iZze = iZzi;
                    i7 = i37;
                }
            } else {
                i6 = i4;
                i5 = i5;
                unsafe = unsafe6;
                i7 = i37;
                i8 = i38;
            }
        }
        if (i36 != 1048575) {
            unsafe.putInt(obj2, i36, i7);
        }
        for (int i108 = zzhalVar.zzk; i108 < zzhalVar.zzl; i108++) {
            zzy(obj, zzhalVar.zzj[i108], null, zzhalVar.zzm, obj);
        }
        if (i5 == 0) {
            if (iZze != i6) {
                throw new zzgzm("Failed to parse the message.");
            }
        } else if (iZze > i6 || i8 != i5) {
            throw new zzgzm("Failed to parse the message.");
        }
        return iZze;
    }

    @Override // com.google.android.gms.internal.ads.zzhbb
    public final Object zze() {
        return ((zzgyx) this.zzg).zzbj();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0075  */
    /* JADX WARN: Code duplicated, block: B:41:0x0082 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.zzhbb
    public final void zzf(Object obj) {
        if (zzQ(obj)) {
            if (obj instanceof zzgyx) {
                zzgyx zzgyxVar = (zzgyx) obj;
                zzgyxVar.zzbV();
                zzgyxVar.zzbU();
                zzgyxVar.zzbX();
            }
            int[] iArr = this.zzc;
            for (int i3 = 0; i3 < iArr.length; i3 += 3) {
                int iZzu = zzu(i3);
                int i4 = 1048575 & iZzu;
                int iZzt = zzt(iZzu);
                long j3 = i4;
                if (iZzt != 9) {
                    if (iZzt != 60 && iZzt != 68) {
                        switch (iZzt) {
                            case 17:
                                if (zzN(obj, i3)) {
                                    zzx(i3).zzf(zzb.getObject(obj, j3));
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
                                ((zzgzj) zzhbu.zzh(obj, j3)).zzb();
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(obj, j3);
                                if (object != null) {
                                    ((zzhac) object).zzc();
                                    unsafe.putObject(obj, j3, object);
                                }
                                break;
                        }
                    } else if (zzR(obj, this.zzc[i3], i3)) {
                        zzx(i3).zzf(zzb.getObject(obj, j3));
                    }
                } else if (zzN(obj, i3)) {
                    zzx(i3).zzf(zzb.getObject(obj, j3));
                }
            }
            this.zzm.zzi(obj);
            if (this.zzh) {
                this.zzn.zza(obj);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhbb
    public final void zzg(Object obj, Object obj2) {
        zzD(obj);
        obj2.getClass();
        for (int i3 = 0; i3 < this.zzc.length; i3 += 3) {
            int iZzu = zzu(i3);
            int i4 = 1048575 & iZzu;
            int[] iArr = this.zzc;
            int iZzt = zzt(iZzu);
            int i5 = iArr[i3];
            long j3 = i4;
            switch (iZzt) {
                case 0:
                    if (zzN(obj2, i3)) {
                        zzhbu.zzr(obj, j3, zzhbu.zzb(obj2, j3));
                        zzH(obj, i3);
                    }
                    break;
                case 1:
                    if (zzN(obj2, i3)) {
                        zzhbu.zzs(obj, j3, zzhbu.zzc(obj2, j3));
                        zzH(obj, i3);
                    }
                    break;
                case 2:
                    if (zzN(obj2, i3)) {
                        zzhbu.zzu(obj, j3, zzhbu.zzf(obj2, j3));
                        zzH(obj, i3);
                    }
                    break;
                case 3:
                    if (zzN(obj2, i3)) {
                        zzhbu.zzu(obj, j3, zzhbu.zzf(obj2, j3));
                        zzH(obj, i3);
                    }
                    break;
                case 4:
                    if (zzN(obj2, i3)) {
                        zzhbu.zzt(obj, j3, zzhbu.zzd(obj2, j3));
                        zzH(obj, i3);
                    }
                    break;
                case 5:
                    if (zzN(obj2, i3)) {
                        zzhbu.zzu(obj, j3, zzhbu.zzf(obj2, j3));
                        zzH(obj, i3);
                    }
                    break;
                case 6:
                    if (zzN(obj2, i3)) {
                        zzhbu.zzt(obj, j3, zzhbu.zzd(obj2, j3));
                        zzH(obj, i3);
                    }
                    break;
                case 7:
                    if (zzN(obj2, i3)) {
                        zzhbu.zzp(obj, j3, zzhbu.zzz(obj2, j3));
                        zzH(obj, i3);
                    }
                    break;
                case 8:
                    if (zzN(obj2, i3)) {
                        zzhbu.zzv(obj, j3, zzhbu.zzh(obj2, j3));
                        zzH(obj, i3);
                    }
                    break;
                case 9:
                    zzE(obj, obj2, i3);
                    break;
                case 10:
                    if (zzN(obj2, i3)) {
                        zzhbu.zzv(obj, j3, zzhbu.zzh(obj2, j3));
                        zzH(obj, i3);
                    }
                    break;
                case 11:
                    if (zzN(obj2, i3)) {
                        zzhbu.zzt(obj, j3, zzhbu.zzd(obj2, j3));
                        zzH(obj, i3);
                    }
                    break;
                case 12:
                    if (zzN(obj2, i3)) {
                        zzhbu.zzt(obj, j3, zzhbu.zzd(obj2, j3));
                        zzH(obj, i3);
                    }
                    break;
                case 13:
                    if (zzN(obj2, i3)) {
                        zzhbu.zzt(obj, j3, zzhbu.zzd(obj2, j3));
                        zzH(obj, i3);
                    }
                    break;
                case 14:
                    if (zzN(obj2, i3)) {
                        zzhbu.zzu(obj, j3, zzhbu.zzf(obj2, j3));
                        zzH(obj, i3);
                    }
                    break;
                case 15:
                    if (zzN(obj2, i3)) {
                        zzhbu.zzt(obj, j3, zzhbu.zzd(obj2, j3));
                        zzH(obj, i3);
                    }
                    break;
                case 16:
                    if (zzN(obj2, i3)) {
                        zzhbu.zzu(obj, j3, zzhbu.zzf(obj2, j3));
                        zzH(obj, i3);
                    }
                    break;
                case 17:
                    zzE(obj, obj2, i3);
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
                    zzgzj zzgzjVarZzf = (zzgzj) zzhbu.zzh(obj, j3);
                    zzgzj zzgzjVar = (zzgzj) zzhbu.zzh(obj2, j3);
                    int size = zzgzjVarZzf.size();
                    int size2 = zzgzjVar.size();
                    if (size > 0 && size2 > 0) {
                        if (!zzgzjVarZzf.zzc()) {
                            zzgzjVarZzf = zzgzjVarZzf.zzf(size2 + size);
                        }
                        zzgzjVarZzf.addAll(zzgzjVar);
                    }
                    if (size > 0) {
                        zzgzjVar = zzgzjVarZzf;
                    }
                    zzhbu.zzv(obj, j3, zzgzjVar);
                    break;
                case 50:
                    int i6 = zzhbd.zza;
                    zzhbu.zzv(obj, j3, zzhad.zzb(zzhbu.zzh(obj, j3), zzhbu.zzh(obj2, j3)));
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
                    if (zzR(obj2, i5, i3)) {
                        zzhbu.zzv(obj, j3, zzhbu.zzh(obj2, j3));
                        zzI(obj, i5, i3);
                    }
                    break;
                case C13864o6.f102389f /* 60 */:
                    zzF(obj, obj2, i3);
                    break;
                case 61:
                case IronSourceConstants.RETRY_LIMIT /* 62 */:
                case 63:
                case 64:
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                case 66:
                case 67:
                    if (zzR(obj2, i5, i3)) {
                        zzhbu.zzv(obj, j3, zzhbu.zzh(obj2, j3));
                        zzI(obj, i5, i3);
                    }
                    break;
                case 68:
                    zzF(obj, obj2, i3);
                    break;
            }
        }
        zzhbd.zzq(this.zzm, obj, obj2);
        if (this.zzh) {
            zzhbd.zzp(this.zzn, obj, obj2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:142:0x0511 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:321:? A[RETURN, SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.zzhbb
    public final void zzh(Object obj, zzhav zzhavVar, zzgyh zzgyhVar) throws IOException {
        zzgyhVar.getClass();
        zzD(obj);
        zzhbn zzhbnVar = this.zzm;
        Object objZza = null;
        while (true) {
            try {
                int iZzc = zzhavVar.zzc();
                int iZzq = zzq(iZzc);
                if (iZzq >= 0) {
                    int iZzu = zzu(iZzq);
                    switch (zzt(iZzu)) {
                        case 0:
                            zzhbu.zzr(obj, iZzu & 1048575, zzhavVar.zza());
                            zzH(obj, iZzq);
                            break;
                        case 1:
                            zzhbu.zzs(obj, iZzu & 1048575, zzhavVar.zzb());
                            zzH(obj, iZzq);
                            break;
                        case 2:
                            zzhbu.zzu(obj, iZzu & 1048575, zzhavVar.zzl());
                            zzH(obj, iZzq);
                            break;
                        case 3:
                            zzhbu.zzu(obj, iZzu & 1048575, zzhavVar.zzo());
                            zzH(obj, iZzq);
                            break;
                        case 4:
                            zzhbu.zzt(obj, iZzu & 1048575, zzhavVar.zzg());
                            zzH(obj, iZzq);
                            break;
                        case 5:
                            zzhbu.zzu(obj, iZzu & 1048575, zzhavVar.zzk());
                            zzH(obj, iZzq);
                            break;
                        case 6:
                            zzhbu.zzt(obj, iZzu & 1048575, zzhavVar.zzf());
                            zzH(obj, iZzq);
                            break;
                        case 7:
                            zzhbu.zzp(obj, iZzu & 1048575, zzhavVar.zzN());
                            zzH(obj, iZzq);
                            break;
                        case 8:
                            zzG(obj, iZzu, zzhavVar);
                            zzH(obj, iZzq);
                            break;
                        case 9:
                            zzhai zzhaiVar = (zzhai) zzA(obj, iZzq);
                            zzhavVar.zzu(zzhaiVar, zzx(iZzq), zzgyhVar);
                            zzJ(obj, iZzq, zzhaiVar);
                            break;
                        case 10:
                            zzhbu.zzv(obj, iZzu & 1048575, zzhavVar.zzp());
                            zzH(obj, iZzq);
                            break;
                        case 11:
                            zzhbu.zzt(obj, iZzu & 1048575, zzhavVar.zzj());
                            zzH(obj, iZzq);
                            break;
                        case 12:
                            int iZze = zzhavVar.zze();
                            zzgzd zzgzdVarZzw = zzw(iZzq);
                            if (zzgzdVarZzw == null || zzgzdVarZzw.zza(iZze)) {
                                zzhbu.zzt(obj, iZzu & 1048575, iZze);
                                zzH(obj, iZzq);
                            } else {
                                objZza = zzhbd.zzo(obj, iZzc, iZze, objZza, zzhbnVar);
                            }
                            break;
                        case 13:
                            zzhbu.zzt(obj, iZzu & 1048575, zzhavVar.zzh());
                            zzH(obj, iZzq);
                            break;
                        case 14:
                            zzhbu.zzu(obj, iZzu & 1048575, zzhavVar.zzm());
                            zzH(obj, iZzq);
                            break;
                        case 15:
                            zzhbu.zzt(obj, iZzu & 1048575, zzhavVar.zzi());
                            zzH(obj, iZzq);
                            break;
                        case 16:
                            zzhbu.zzu(obj, iZzu & 1048575, zzhavVar.zzn());
                            zzH(obj, iZzq);
                            break;
                        case 17:
                            zzhai zzhaiVar2 = (zzhai) zzA(obj, iZzq);
                            zzhavVar.zzt(zzhaiVar2, zzx(iZzq), zzgyhVar);
                            zzJ(obj, iZzq, zzhaiVar2);
                            break;
                        case 18:
                            zzhavVar.zzx(zzgzv.zza(obj, iZzu & 1048575));
                            break;
                        case 19:
                            zzhavVar.zzB(zzgzv.zza(obj, iZzu & 1048575));
                            break;
                        case 20:
                            zzhavVar.zzE(zzgzv.zza(obj, iZzu & 1048575));
                            break;
                        case 21:
                            zzhavVar.zzM(zzgzv.zza(obj, iZzu & 1048575));
                            break;
                        case 22:
                            zzhavVar.zzD(zzgzv.zza(obj, iZzu & 1048575));
                            break;
                        case 23:
                            zzhavVar.zzA(zzgzv.zza(obj, iZzu & 1048575));
                            break;
                        case 24:
                            zzhavVar.zzz(zzgzv.zza(obj, iZzu & 1048575));
                            break;
                        case 25:
                            zzhavVar.zzv(zzgzv.zza(obj, iZzu & 1048575));
                            break;
                        case 26:
                            if (zzM(iZzu)) {
                                ((zzgxw) zzhavVar).zzK(zzgzv.zza(obj, iZzu & 1048575), true);
                            } else {
                                ((zzgxw) zzhavVar).zzK(zzgzv.zza(obj, iZzu & 1048575), false);
                            }
                            break;
                        case 27:
                            zzhavVar.zzF(zzgzv.zza(obj, iZzu & 1048575), zzx(iZzq), zzgyhVar);
                            break;
                        case Service.MONITORING_FIELD_NUMBER /* 28 */:
                            zzhavVar.zzw(zzgzv.zza(obj, iZzu & 1048575));
                            break;
                        case 29:
                            zzhavVar.zzL(zzgzv.zza(obj, iZzu & 1048575));
                            break;
                        case 30:
                            List listZza = zzgzv.zza(obj, iZzu & 1048575);
                            zzhavVar.zzy(listZza);
                            objZza = zzhbd.zzn(obj, iZzc, listZza, zzw(iZzq), objZza, zzhbnVar);
                            break;
                        case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                            zzhavVar.zzG(zzgzv.zza(obj, iZzu & 1048575));
                            break;
                        case 32:
                            zzhavVar.zzH(zzgzv.zza(obj, iZzu & 1048575));
                            break;
                        case 33:
                            zzhavVar.zzI(zzgzv.zza(obj, iZzu & 1048575));
                            break;
                        case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                            zzhavVar.zzJ(zzgzv.zza(obj, iZzu & 1048575));
                            break;
                        case C24020c9.f164483J /* 35 */:
                            zzhavVar.zzx(zzgzv.zza(obj, iZzu & 1048575));
                            break;
                        case 36:
                            zzhavVar.zzB(zzgzv.zza(obj, iZzu & 1048575));
                            break;
                        case 37:
                            zzhavVar.zzE(zzgzv.zza(obj, iZzu & 1048575));
                            break;
                        case C24020c9.f164484K /* 38 */:
                            zzhavVar.zzM(zzgzv.zza(obj, iZzu & 1048575));
                            break;
                        case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                            zzhavVar.zzD(zzgzv.zza(obj, iZzu & 1048575));
                            break;
                        case 40:
                            zzhavVar.zzA(zzgzv.zza(obj, iZzu & 1048575));
                            break;
                        case 41:
                            zzhavVar.zzz(zzgzv.zza(obj, iZzu & 1048575));
                            break;
                        case 42:
                            zzhavVar.zzv(zzgzv.zza(obj, iZzu & 1048575));
                            break;
                        case 43:
                            zzhavVar.zzL(zzgzv.zza(obj, iZzu & 1048575));
                            break;
                        case 44:
                            List listZza2 = zzgzv.zza(obj, iZzu & 1048575);
                            zzhavVar.zzy(listZza2);
                            objZza = zzhbd.zzn(obj, iZzc, listZza2, zzw(iZzq), objZza, zzhbnVar);
                            break;
                        case 45:
                            zzhavVar.zzG(zzgzv.zza(obj, iZzu & 1048575));
                            break;
                        case 46:
                            zzhavVar.zzH(zzgzv.zza(obj, iZzu & 1048575));
                            break;
                        case 47:
                            zzhavVar.zzI(zzgzv.zza(obj, iZzu & 1048575));
                            break;
                        case 48:
                            zzhavVar.zzJ(zzgzv.zza(obj, iZzu & 1048575));
                            break;
                        case 49:
                            zzhavVar.zzC(zzgzv.zza(obj, iZzu & 1048575), zzx(iZzq), zzgyhVar);
                            break;
                        case 50:
                            Object objZzz = zzz(iZzq);
                            long jZzu = zzu(iZzq) & 1048575;
                            Object objZzh = zzhbu.zzh(obj, jZzu);
                            if (objZzh == null) {
                                objZzh = zzhac.zza().zzb();
                                zzhbu.zzv(obj, jZzu, objZzh);
                            } else if (zzhad.zza(objZzh)) {
                                Object objZzb = zzhac.zza().zzb();
                                zzhad.zzb(objZzb, objZzh);
                                zzhbu.zzv(obj, jZzu, objZzb);
                                objZzh = objZzb;
                            }
                            throw null;
                        case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                            zzhbu.zzv(obj, iZzu & 1048575, Double.valueOf(zzhavVar.zza()));
                            zzI(obj, iZzc, iZzq);
                            break;
                        case IronSourceConstants.SET_USER_ID /* 52 */:
                            zzhbu.zzv(obj, iZzu & 1048575, Float.valueOf(zzhavVar.zzb()));
                            zzI(obj, iZzc, iZzq);
                            break;
                        case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                            zzhbu.zzv(obj, iZzu & 1048575, Long.valueOf(zzhavVar.zzl()));
                            zzI(obj, iZzc, iZzq);
                            break;
                        case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                            zzhbu.zzv(obj, iZzu & 1048575, Long.valueOf(zzhavVar.zzo()));
                            zzI(obj, iZzc, iZzq);
                            break;
                        case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                            zzhbu.zzv(obj, iZzu & 1048575, Integer.valueOf(zzhavVar.zzg()));
                            zzI(obj, iZzc, iZzq);
                            break;
                        case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                            zzhbu.zzv(obj, iZzu & 1048575, Long.valueOf(zzhavVar.zzk()));
                            zzI(obj, iZzc, iZzq);
                            break;
                        case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                            zzhbu.zzv(obj, iZzu & 1048575, Integer.valueOf(zzhavVar.zzf()));
                            zzI(obj, iZzc, iZzq);
                            break;
                        case 58:
                            zzhbu.zzv(obj, iZzu & 1048575, Boolean.valueOf(zzhavVar.zzN()));
                            zzI(obj, iZzc, iZzq);
                            break;
                        case 59:
                            zzG(obj, iZzu, zzhavVar);
                            zzI(obj, iZzc, iZzq);
                            break;
                        case C13864o6.f102389f /* 60 */:
                            zzhai zzhaiVar3 = (zzhai) zzB(obj, iZzc, iZzq);
                            zzhavVar.zzu(zzhaiVar3, zzx(iZzq), zzgyhVar);
                            zzK(obj, iZzc, iZzq, zzhaiVar3);
                            break;
                        case 61:
                            zzhbu.zzv(obj, iZzu & 1048575, zzhavVar.zzp());
                            zzI(obj, iZzc, iZzq);
                            break;
                        case IronSourceConstants.RETRY_LIMIT /* 62 */:
                            zzhbu.zzv(obj, iZzu & 1048575, Integer.valueOf(zzhavVar.zzj()));
                            zzI(obj, iZzc, iZzq);
                            break;
                        case 63:
                            int iZze2 = zzhavVar.zze();
                            zzgzd zzgzdVarZzw2 = zzw(iZzq);
                            if (zzgzdVarZzw2 == null || zzgzdVarZzw2.zza(iZze2)) {
                                zzhbu.zzv(obj, iZzu & 1048575, Integer.valueOf(iZze2));
                                zzI(obj, iZzc, iZzq);
                            } else {
                                objZza = zzhbd.zzo(obj, iZzc, iZze2, objZza, zzhbnVar);
                            }
                            break;
                        case 64:
                            zzhbu.zzv(obj, iZzu & 1048575, Integer.valueOf(zzhavVar.zzh()));
                            zzI(obj, iZzc, iZzq);
                            break;
                        case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                            zzhbu.zzv(obj, iZzu & 1048575, Long.valueOf(zzhavVar.zzm()));
                            zzI(obj, iZzc, iZzq);
                            break;
                        case 66:
                            zzhbu.zzv(obj, iZzu & 1048575, Integer.valueOf(zzhavVar.zzi()));
                            zzI(obj, iZzc, iZzq);
                            break;
                        case 67:
                            zzhbu.zzv(obj, iZzu & 1048575, Long.valueOf(zzhavVar.zzn()));
                            zzI(obj, iZzc, iZzq);
                            break;
                        case 68:
                            zzhai zzhaiVar4 = (zzhai) zzB(obj, iZzc, iZzq);
                            zzhavVar.zzt(zzhaiVar4, zzx(iZzq), zzgyhVar);
                            zzK(obj, iZzc, iZzq, zzhaiVar4);
                            break;
                        default:
                            if (objZza == null) {
                                objZza = zzhbnVar.zza(obj);
                            }
                            if (!zzhbnVar.zzk(objZza, zzhavVar, 0)) {
                                for (int i3 = this.zzk; i3 < this.zzl; i3++) {
                                    zzy(obj, this.zzj[i3], objZza, zzhbnVar, obj);
                                }
                            }
                            break;
                    }
                } else if (iZzc == Integer.MAX_VALUE) {
                    for (int i4 = this.zzk; i4 < this.zzl; i4++) {
                        zzy(obj, this.zzj[i4], objZza, zzhbnVar, obj);
                    }
                } else {
                    if ((!this.zzh ? null : zzgyhVar.zzc(this.zzg, iZzc)) != null) {
                        throw null;
                    }
                    if (objZza == null) {
                        objZza = zzhbnVar.zza(obj);
                    }
                    if (!zzhbnVar.zzk(objZza, zzhavVar, 0)) {
                        for (int i5 = this.zzk; i5 < this.zzl; i5++) {
                            zzy(obj, this.zzj[i5], objZza, zzhbnVar, obj);
                        }
                    }
                }
            } catch (zzgzl unused) {
                if (objZza == null) {
                    objZza = zzhbnVar.zza(obj);
                }
                if (!zzhbnVar.zzk(objZza, zzhavVar, 0)) {
                }
            } finally {
                for (int i6 = this.zzk; i6 < this.zzl; i6++) {
                    zzy(obj, this.zzj[i6], objZza, zzhbnVar, obj);
                }
                if (objZza != null) {
                    zzhbnVar.zzj(obj, objZza);
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhbb
    public final void zzi(Object obj, byte[] bArr, int i3, int i4, zzgxd zzgxdVar) throws IOException {
        zzc(obj, bArr, i3, i4, 0, zzgxdVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    @Override // com.google.android.gms.internal.ads.zzhbb
    public final void zzj(Object obj, zzhcc zzhccVar) throws IOException {
        Map.Entry entry;
        Iterator it;
        int i3;
        Map.Entry entry2;
        int i4;
        if (this.zzh) {
            zzgym zzgymVar = ((zzgyt) obj).zza;
            if (zzgymVar.zza.isEmpty()) {
                entry = null;
                it = null;
            } else {
                Iterator itZzf = zzgymVar.zzf();
                entry = (Map.Entry) itZzf.next();
                it = itZzf;
            }
        } else {
            entry = null;
            it = null;
        }
        int[] iArr = this.zzc;
        Unsafe unsafe = zzb;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        while (i7 < iArr.length) {
            int iZzu = zzu(i7);
            int[] iArr2 = this.zzc;
            int iZzt = zzt(iZzu);
            int i8 = iArr2[i7];
            if (iZzt <= 17) {
                int i9 = iArr2[i7 + 2];
                int i10 = i9 & 1048575;
                if (i10 != i5) {
                    i6 = i10 == 1048575 ? 0 : unsafe.getInt(obj, i10);
                    i5 = i10;
                } else {
                    entry = entry;
                }
                i4 = 1 << (i9 >>> 20);
                i3 = i6;
                entry2 = entry;
            } else {
                i3 = i6;
                entry2 = entry;
                i4 = 0;
            }
            int i11 = i5;
            while (entry2 != null && ((zzgyu) entry2.getKey()).zza <= i8) {
                this.zzn.zzb(zzhccVar, entry2);
                entry2 = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            long j3 = iZzu & 1048575;
            switch (iZzt) {
                case 0:
                    it = it;
                    iArr = iArr;
                    if (zzO(obj, i7, i11, i3, i4)) {
                        zzhccVar.zzf(i8, zzhbu.zzb(obj, j3));
                    }
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case 1:
                    it = it;
                    iArr = iArr;
                    if (zzO(obj, i7, i11, i3, i4)) {
                        zzhccVar.zzo(i8, zzhbu.zzc(obj, j3));
                    }
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case 2:
                    it = it;
                    iArr = iArr;
                    if (zzO(obj, i7, i11, i3, i4)) {
                        zzhccVar.zzt(i8, unsafe.getLong(obj, j3));
                    }
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case 3:
                    it = it;
                    iArr = iArr;
                    if (zzO(obj, i7, i11, i3, i4)) {
                        zzhccVar.zzK(i8, unsafe.getLong(obj, j3));
                    }
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case 4:
                    it = it;
                    iArr = iArr;
                    if (zzO(obj, i7, i11, i3, i4)) {
                        zzhccVar.zzr(i8, unsafe.getInt(obj, j3));
                    }
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case 5:
                    it = it;
                    iArr = iArr;
                    if (zzO(obj, i7, i11, i3, i4)) {
                        zzhccVar.zzm(i8, unsafe.getLong(obj, j3));
                    }
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case 6:
                    it = it;
                    iArr = iArr;
                    if (zzO(obj, i7, i11, i3, i4)) {
                        zzhccVar.zzk(i8, unsafe.getInt(obj, j3));
                    }
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case 7:
                    it = it;
                    iArr = iArr;
                    if (zzO(obj, i7, i11, i3, i4)) {
                        zzhccVar.zzb(i8, zzhbu.zzz(obj, j3));
                    }
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case 8:
                    it = it;
                    iArr = iArr;
                    if (zzO(obj, i7, i11, i3, i4)) {
                        zzT(i8, unsafe.getObject(obj, j3), zzhccVar);
                    }
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case 9:
                    it = it;
                    iArr = iArr;
                    if (zzO(obj, i7, i11, i3, i4)) {
                        zzhccVar.zzv(i8, unsafe.getObject(obj, j3), zzx(i7));
                    }
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case 10:
                    it = it;
                    iArr = iArr;
                    if (zzO(obj, i7, i11, i3, i4)) {
                        zzhccVar.zzd(i8, (zzgxp) unsafe.getObject(obj, j3));
                    }
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case 11:
                    it = it;
                    iArr = iArr;
                    if (zzO(obj, i7, i11, i3, i4)) {
                        zzhccVar.zzI(i8, unsafe.getInt(obj, j3));
                    }
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case 12:
                    it = it;
                    iArr = iArr;
                    if (zzO(obj, i7, i11, i3, i4)) {
                        zzhccVar.zzi(i8, unsafe.getInt(obj, j3));
                    }
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case 13:
                    it = it;
                    iArr = iArr;
                    if (zzO(obj, i7, i11, i3, i4)) {
                        zzhccVar.zzx(i8, unsafe.getInt(obj, j3));
                    }
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case 14:
                    it = it;
                    iArr = iArr;
                    if (zzO(obj, i7, i11, i3, i4)) {
                        zzhccVar.zzz(i8, unsafe.getLong(obj, j3));
                    }
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case 15:
                    it = it;
                    iArr = iArr;
                    if (zzO(obj, i7, i11, i3, i4)) {
                        zzhccVar.zzB(i8, unsafe.getInt(obj, j3));
                    }
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case 16:
                    it = it;
                    iArr = iArr;
                    if (zzO(obj, i7, i11, i3, i4)) {
                        zzhccVar.zzD(i8, unsafe.getLong(obj, j3));
                    }
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case 17:
                    it = it;
                    iArr = iArr;
                    if (zzO(obj, i7, i11, i3, i4)) {
                        zzhccVar.zzq(i8, unsafe.getObject(obj, j3), zzx(i7));
                    }
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case 18:
                    zzhbd.zzt(this.zzc[i7], (List) unsafe.getObject(obj, j3), zzhccVar, false);
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case 19:
                    zzhbd.zzx(this.zzc[i7], (List) unsafe.getObject(obj, j3), zzhccVar, false);
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case 20:
                    zzhbd.zzA(this.zzc[i7], (List) unsafe.getObject(obj, j3), zzhccVar, false);
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case 21:
                    zzhbd.zzI(this.zzc[i7], (List) unsafe.getObject(obj, j3), zzhccVar, false);
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case 22:
                    zzhbd.zzz(this.zzc[i7], (List) unsafe.getObject(obj, j3), zzhccVar, false);
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case 23:
                    zzhbd.zzw(this.zzc[i7], (List) unsafe.getObject(obj, j3), zzhccVar, false);
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case 24:
                    zzhbd.zzv(this.zzc[i7], (List) unsafe.getObject(obj, j3), zzhccVar, false);
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case 25:
                    zzhbd.zzr(this.zzc[i7], (List) unsafe.getObject(obj, j3), zzhccVar, false);
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case 26:
                    zzhbd.zzG(this.zzc[i7], (List) unsafe.getObject(obj, j3), zzhccVar);
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case 27:
                    zzhbd.zzB(this.zzc[i7], (List) unsafe.getObject(obj, j3), zzhccVar, zzx(i7));
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case Service.MONITORING_FIELD_NUMBER /* 28 */:
                    zzhbd.zzs(this.zzc[i7], (List) unsafe.getObject(obj, j3), zzhccVar);
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case 29:
                    zzhbd.zzH(this.zzc[i7], (List) unsafe.getObject(obj, j3), zzhccVar, false);
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case 30:
                    zzhbd.zzu(this.zzc[i7], (List) unsafe.getObject(obj, j3), zzhccVar, false);
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                    zzhbd.zzC(this.zzc[i7], (List) unsafe.getObject(obj, j3), zzhccVar, false);
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case 32:
                    zzhbd.zzD(this.zzc[i7], (List) unsafe.getObject(obj, j3), zzhccVar, false);
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case 33:
                    zzhbd.zzE(this.zzc[i7], (List) unsafe.getObject(obj, j3), zzhccVar, false);
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                    zzhbd.zzF(this.zzc[i7], (List) unsafe.getObject(obj, j3), zzhccVar, false);
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case C24020c9.f164483J /* 35 */:
                    zzhbd.zzt(this.zzc[i7], (List) unsafe.getObject(obj, j3), zzhccVar, true);
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case 36:
                    zzhbd.zzx(this.zzc[i7], (List) unsafe.getObject(obj, j3), zzhccVar, true);
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case 37:
                    zzhbd.zzA(this.zzc[i7], (List) unsafe.getObject(obj, j3), zzhccVar, true);
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case C24020c9.f164484K /* 38 */:
                    zzhbd.zzI(this.zzc[i7], (List) unsafe.getObject(obj, j3), zzhccVar, true);
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                    zzhbd.zzz(this.zzc[i7], (List) unsafe.getObject(obj, j3), zzhccVar, true);
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case 40:
                    zzhbd.zzw(this.zzc[i7], (List) unsafe.getObject(obj, j3), zzhccVar, true);
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case 41:
                    zzhbd.zzv(this.zzc[i7], (List) unsafe.getObject(obj, j3), zzhccVar, true);
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case 42:
                    zzhbd.zzr(this.zzc[i7], (List) unsafe.getObject(obj, j3), zzhccVar, true);
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case 43:
                    zzhbd.zzH(this.zzc[i7], (List) unsafe.getObject(obj, j3), zzhccVar, true);
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case 44:
                    zzhbd.zzu(this.zzc[i7], (List) unsafe.getObject(obj, j3), zzhccVar, true);
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case 45:
                    zzhbd.zzC(this.zzc[i7], (List) unsafe.getObject(obj, j3), zzhccVar, true);
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case 46:
                    zzhbd.zzD(this.zzc[i7], (List) unsafe.getObject(obj, j3), zzhccVar, true);
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case 47:
                    zzhbd.zzE(this.zzc[i7], (List) unsafe.getObject(obj, j3), zzhccVar, true);
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case 48:
                    zzhbd.zzF(this.zzc[i7], (List) unsafe.getObject(obj, j3), zzhccVar, true);
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case 49:
                    zzhbd.zzy(this.zzc[i7], (List) unsafe.getObject(obj, j3), zzhccVar, zzx(i7));
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case 50:
                    if (unsafe.getObject(obj, j3) != null) {
                        throw null;
                    }
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                    if (zzR(obj, i8, i7)) {
                        zzhccVar.zzf(i8, zzn(obj, j3));
                    }
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case IronSourceConstants.SET_USER_ID /* 52 */:
                    if (zzR(obj, i8, i7)) {
                        zzhccVar.zzo(i8, zzo(obj, j3));
                    }
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                    if (zzR(obj, i8, i7)) {
                        zzhccVar.zzt(i8, zzv(obj, j3));
                    }
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                    if (zzR(obj, i8, i7)) {
                        zzhccVar.zzK(i8, zzv(obj, j3));
                    }
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                    if (zzR(obj, i8, i7)) {
                        zzhccVar.zzr(i8, zzp(obj, j3));
                    }
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                    if (zzR(obj, i8, i7)) {
                        zzhccVar.zzm(i8, zzv(obj, j3));
                    }
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                    if (zzR(obj, i8, i7)) {
                        zzhccVar.zzk(i8, zzp(obj, j3));
                    }
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case 58:
                    if (zzR(obj, i8, i7)) {
                        zzhccVar.zzb(i8, zzS(obj, j3));
                    }
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case 59:
                    if (zzR(obj, i8, i7)) {
                        zzT(i8, unsafe.getObject(obj, j3), zzhccVar);
                    }
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case C13864o6.f102389f /* 60 */:
                    if (zzR(obj, i8, i7)) {
                        zzhccVar.zzv(i8, unsafe.getObject(obj, j3), zzx(i7));
                    }
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case 61:
                    if (zzR(obj, i8, i7)) {
                        zzhccVar.zzd(i8, (zzgxp) unsafe.getObject(obj, j3));
                    }
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case IronSourceConstants.RETRY_LIMIT /* 62 */:
                    if (zzR(obj, i8, i7)) {
                        zzhccVar.zzI(i8, zzp(obj, j3));
                    }
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case 63:
                    if (zzR(obj, i8, i7)) {
                        zzhccVar.zzi(i8, zzp(obj, j3));
                    }
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case 64:
                    if (zzR(obj, i8, i7)) {
                        zzhccVar.zzx(i8, zzp(obj, j3));
                    }
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (zzR(obj, i8, i7)) {
                        zzhccVar.zzz(i8, zzv(obj, j3));
                    }
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case 66:
                    if (zzR(obj, i8, i7)) {
                        zzhccVar.zzB(i8, zzp(obj, j3));
                    }
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case 67:
                    if (zzR(obj, i8, i7)) {
                        zzhccVar.zzD(i8, zzv(obj, j3));
                    }
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                case 68:
                    if (zzR(obj, i8, i7)) {
                        zzhccVar.zzq(i8, unsafe.getObject(obj, j3), zzx(i7));
                    }
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
                default:
                    i7 += 3;
                    i5 = i11;
                    entry = entry2;
                    it = it;
                    iArr = iArr;
                    i6 = i3;
                    break;
            }
        }
        Iterator it2 = it;
        while (entry != null) {
            this.zzn.zzb(zzhccVar, entry);
            entry = it2.hasNext() ? (Map.Entry) it2.next() : null;
        }
        ((zzgyx) obj).zzt.zzl(zzhccVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhbb
    public final boolean zzk(Object obj, Object obj2) {
        boolean zZzJ;
        for (int i3 = 0; i3 < this.zzc.length; i3 += 3) {
            int iZzu = zzu(i3);
            long j3 = iZzu & 1048575;
            switch (zzt(iZzu)) {
                case 0:
                    if (!zzL(obj, obj2, i3) || Double.doubleToLongBits(zzhbu.zzb(obj, j3)) != Double.doubleToLongBits(zzhbu.zzb(obj2, j3))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!zzL(obj, obj2, i3) || Float.floatToIntBits(zzhbu.zzc(obj, j3)) != Float.floatToIntBits(zzhbu.zzc(obj2, j3))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!zzL(obj, obj2, i3) || zzhbu.zzf(obj, j3) != zzhbu.zzf(obj2, j3)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!zzL(obj, obj2, i3) || zzhbu.zzf(obj, j3) != zzhbu.zzf(obj2, j3)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!zzL(obj, obj2, i3) || zzhbu.zzd(obj, j3) != zzhbu.zzd(obj2, j3)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!zzL(obj, obj2, i3) || zzhbu.zzf(obj, j3) != zzhbu.zzf(obj2, j3)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (!zzL(obj, obj2, i3) || zzhbu.zzd(obj, j3) != zzhbu.zzd(obj2, j3)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (!zzL(obj, obj2, i3) || zzhbu.zzz(obj, j3) != zzhbu.zzz(obj2, j3)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (!zzL(obj, obj2, i3) || !zzhbd.zzJ(zzhbu.zzh(obj, j3), zzhbu.zzh(obj2, j3))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (!zzL(obj, obj2, i3) || !zzhbd.zzJ(zzhbu.zzh(obj, j3), zzhbu.zzh(obj2, j3))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (!zzL(obj, obj2, i3) || !zzhbd.zzJ(zzhbu.zzh(obj, j3), zzhbu.zzh(obj2, j3))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (!zzL(obj, obj2, i3) || zzhbu.zzd(obj, j3) != zzhbu.zzd(obj2, j3)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!zzL(obj, obj2, i3) || zzhbu.zzd(obj, j3) != zzhbu.zzd(obj2, j3)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!zzL(obj, obj2, i3) || zzhbu.zzd(obj, j3) != zzhbu.zzd(obj2, j3)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!zzL(obj, obj2, i3) || zzhbu.zzf(obj, j3) != zzhbu.zzf(obj2, j3)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!zzL(obj, obj2, i3) || zzhbu.zzd(obj, j3) != zzhbu.zzd(obj2, j3)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!zzL(obj, obj2, i3) || zzhbu.zzf(obj, j3) != zzhbu.zzf(obj2, j3)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!zzL(obj, obj2, i3) || !zzhbd.zzJ(zzhbu.zzh(obj, j3), zzhbu.zzh(obj2, j3))) {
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
                    zZzJ = zzhbd.zzJ(zzhbu.zzh(obj, j3), zzhbu.zzh(obj2, j3));
                    break;
                case 50:
                    zZzJ = zzhbd.zzJ(zzhbu.zzh(obj, j3), zzhbu.zzh(obj2, j3));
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
                    long jZzr = zzr(i3) & 1048575;
                    if (zzhbu.zzd(obj, jZzr) != zzhbu.zzd(obj2, jZzr) || !zzhbd.zzJ(zzhbu.zzh(obj, j3), zzhbu.zzh(obj2, j3))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    continue;
                    break;
            }
            if (!zZzJ) {
                return false;
            }
        }
        if (!((zzgyx) obj).zzt.equals(((zzgyx) obj2).zzt)) {
            return false;
        }
        if (this.zzh) {
            return ((zzgyt) obj).zza.equals(((zzgyt) obj2).zza);
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x009d  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c2 A[LOOP:1: B:45:0x00b1->B:50:0x00c2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x00c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00df A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.zzhbb
    public final boolean zzl(Object obj) {
        int i3;
        int i4;
        List list;
        zzhbb zzhbbVarZzx;
        int i5;
        int i6 = 1048575;
        int i7 = 0;
        int i8 = 0;
        while (i8 < this.zzk) {
            int[] iArr = this.zzj;
            int[] iArr2 = this.zzc;
            int i9 = iArr[i8];
            int i10 = iArr2[i9];
            int iZzu = zzu(i9);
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
            if ((268435456 & iZzu) != 0 && !zzO(obj, i9, i3, i4, i13)) {
                return false;
            }
            int iZzt = zzt(iZzu);
            if (iZzt == 9 || iZzt == 17) {
                if (zzO(obj, i9, i3, i4, i13) && !zzP(obj, iZzu, zzx(i9))) {
                    return false;
                }
            } else if (iZzt == 27) {
                list = (List) zzhbu.zzh(obj, iZzu & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzhbbVarZzx = zzx(i9);
                    for (i5 = 0; i5 < list.size(); i5++) {
                        if (!zzhbbVarZzx.zzl(list.get(i5))) {
                            return false;
                        }
                    }
                }
            } else if (iZzt == 60 || iZzt == 68) {
                if (zzR(obj, i10, i9) && !zzP(obj, iZzu, zzx(i9))) {
                    return false;
                }
            } else if (iZzt == 49) {
                list = (List) zzhbu.zzh(obj, iZzu & 1048575);
                if (list.isEmpty()) {
                    zzhbbVarZzx = zzx(i9);
                    while (i5 < list.size()) {
                        if (!zzhbbVarZzx.zzl(list.get(i5))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (iZzt == 50 && !((zzhac) zzhbu.zzh(obj, iZzu & 1048575)).isEmpty()) {
                throw null;
            }
            i8++;
            i6 = i3;
            i7 = i4;
        }
        return !this.zzh || ((zzgyt) obj).zza.zzi();
    }
}
