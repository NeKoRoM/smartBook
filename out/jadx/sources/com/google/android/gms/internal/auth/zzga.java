package com.google.android.gms.internal.auth;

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
import java.util.RandomAccess;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
final class zzga<T> implements zzgi<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzhj.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzfx zzg;
    private final int[] zzh;
    private final int zzi;
    private final int zzj;
    private final zzfl zzk;
    private final zzgz zzl;
    private final zzem zzm;
    private final zzgc zzn;
    private final zzfs zzo;

    private zzga(int[] iArr, Object[] objArr, int i3, int i4, zzfx zzfxVar, int i5, boolean z2, int[] iArr2, int i6, int i7, zzgc zzgcVar, zzfl zzflVar, zzgz zzgzVar, zzem zzemVar, zzfs zzfsVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i3;
        this.zzf = i4;
        this.zzh = iArr2;
        this.zzi = i6;
        this.zzj = i7;
        this.zzn = zzgcVar;
        this.zzk = zzflVar;
        this.zzl = zzgzVar;
        this.zzm = zzemVar;
        this.zzg = zzfxVar;
        this.zzo = zzfsVar;
    }

    private final void zzA(Object obj, int i3, int i4) {
        zzhj.zzn(obj, zzl(i4) & 1048575, i3);
    }

    private final void zzB(Object obj, int i3, Object obj2) {
        zzb.putObject(obj, zzo(i3) & 1048575, obj2);
        zzz(obj, i3);
    }

    private final void zzC(Object obj, int i3, int i4, Object obj2) {
        zzb.putObject(obj, zzo(i4) & 1048575, obj2);
        zzA(obj, i3, i4);
    }

    private final boolean zzD(Object obj, Object obj2, int i3) {
        return zzE(obj, i3) == zzE(obj2, i3);
    }

    private final boolean zzE(Object obj, int i3) {
        int iZzl = zzl(i3);
        long j3 = iZzl & 1048575;
        if (j3 != 1048575) {
            return (zzhj.zzc(obj, j3) & (1 << (iZzl >>> 20))) != 0;
        }
        int iZzo = zzo(i3);
        long j4 = iZzo & 1048575;
        switch (zzn(iZzo)) {
            case 0:
                return Double.doubleToRawLongBits(zzhj.zza(obj, j4)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzhj.zzb(obj, j4)) != 0;
            case 2:
                return zzhj.zzd(obj, j4) != 0;
            case 3:
                return zzhj.zzd(obj, j4) != 0;
            case 4:
                return zzhj.zzc(obj, j4) != 0;
            case 5:
                return zzhj.zzd(obj, j4) != 0;
            case 6:
                return zzhj.zzc(obj, j4) != 0;
            case 7:
                return zzhj.zzt(obj, j4);
            case 8:
                Object objZzf = zzhj.zzf(obj, j4);
                if (objZzf instanceof String) {
                    return !((String) objZzf).isEmpty();
                }
                if (objZzf instanceof zzef) {
                    return !zzef.zzb.equals(objZzf);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzhj.zzf(obj, j4) != null;
            case 10:
                return !zzef.zzb.equals(zzhj.zzf(obj, j4));
            case 11:
                return zzhj.zzc(obj, j4) != 0;
            case 12:
                return zzhj.zzc(obj, j4) != 0;
            case 13:
                return zzhj.zzc(obj, j4) != 0;
            case 14:
                return zzhj.zzd(obj, j4) != 0;
            case 15:
                return zzhj.zzc(obj, j4) != 0;
            case 16:
                return zzhj.zzd(obj, j4) != 0;
            case 17:
                return zzhj.zzf(obj, j4) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zzF(Object obj, int i3, int i4, int i5, int i6) {
        if (i4 == 1048575) {
            return zzE(obj, i3);
        }
        return (i5 & i6) != 0;
    }

    private static boolean zzG(Object obj, int i3, zzgi zzgiVar) {
        return zzgiVar.zzi(zzhj.zzf(obj, i3 & 1048575));
    }

    private static boolean zzH(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzev) {
            return ((zzev) obj).zzm();
        }
        return true;
    }

    private final boolean zzI(Object obj, int i3, int i4) {
        return zzhj.zzc(obj, (long) (zzl(i4) & 1048575)) == i3;
    }

    static zzha zzc(Object obj) {
        zzev zzevVar = (zzev) obj;
        zzha zzhaVar = zzevVar.zzc;
        if (zzhaVar != zzha.zza()) {
            return zzhaVar;
        }
        zzha zzhaVarZzd = zzha.zzd();
        zzevVar.zzc = zzhaVarZzd;
        return zzhaVarZzd;
    }

    /* JADX WARN: Code duplicated, block: B:123:0x024f  */
    /* JADX WARN: Code duplicated, block: B:125:0x0255  */
    /* JADX WARN: Code duplicated, block: B:128:0x026b  */
    /* JADX WARN: Code duplicated, block: B:129:0x026e  */
    static zzga zzj(Class cls, zzfu zzfuVar, zzgc zzgcVar, zzfl zzflVar, zzgz zzgzVar, zzem zzemVar, zzfs zzfsVar) {
        int i3;
        int iCharAt;
        int iCharAt2;
        int i4;
        int[] iArr;
        int i5;
        int i6;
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
        int i20;
        int iObjectFieldOffset;
        int i21;
        int i22;
        int iObjectFieldOffset2;
        Field fieldZzv;
        char cCharAt9;
        int i23;
        int i24;
        int i25;
        Object obj;
        Field fieldZzv2;
        int i26;
        Object obj2;
        Field fieldZzv3;
        int i27;
        char cCharAt10;
        int i28;
        char cCharAt11;
        int i29;
        char cCharAt12;
        int i30;
        char cCharAt13;
        if (!(zzfuVar instanceof zzgh)) {
            throw null;
        }
        zzgh zzghVar = (zzgh) zzfuVar;
        String strZzd = zzghVar.zzd();
        int length = strZzd.length();
        char c3 = 55296;
        if (strZzd.charAt(0) >= 55296) {
            int i31 = 1;
            while (true) {
                i3 = i31 + 1;
                if (strZzd.charAt(i31) < 55296) {
                    break;
                }
                i31 = i3;
            }
        } else {
            i3 = 1;
        }
        int i32 = i3 + 1;
        int iCharAt3 = strZzd.charAt(i3);
        if (iCharAt3 >= 55296) {
            int i33 = iCharAt3 & 8191;
            int i34 = 13;
            while (true) {
                i30 = i32 + 1;
                cCharAt13 = strZzd.charAt(i32);
                if (cCharAt13 < 55296) {
                    break;
                }
                i33 |= (cCharAt13 & 8191) << i34;
                i34 += 13;
                i32 = i30;
            }
            iCharAt3 = i33 | (cCharAt13 << i34);
            i32 = i30;
        }
        if (iCharAt3 == 0) {
            iArr = zza;
            i7 = 0;
            iCharAt = 0;
            iCharAt2 = 0;
            i5 = 0;
            i8 = 0;
            i4 = 0;
            i6 = 0;
        } else {
            int i35 = i32 + 1;
            int iCharAt4 = strZzd.charAt(i32);
            if (iCharAt4 >= 55296) {
                int i36 = iCharAt4 & 8191;
                int i37 = 13;
                while (true) {
                    i16 = i35 + 1;
                    cCharAt8 = strZzd.charAt(i35);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i36 |= (cCharAt8 & 8191) << i37;
                    i37 += 13;
                    i35 = i16;
                }
                iCharAt4 = i36 | (cCharAt8 << i37);
                i35 = i16;
            }
            int i38 = i35 + 1;
            int iCharAt5 = strZzd.charAt(i35);
            if (iCharAt5 >= 55296) {
                int i39 = iCharAt5 & 8191;
                int i40 = 13;
                while (true) {
                    i15 = i38 + 1;
                    cCharAt7 = strZzd.charAt(i38);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i39 |= (cCharAt7 & 8191) << i40;
                    i40 += 13;
                    i38 = i15;
                }
                iCharAt5 = i39 | (cCharAt7 << i40);
                i38 = i15;
            }
            int i41 = i38 + 1;
            int iCharAt6 = strZzd.charAt(i38);
            if (iCharAt6 >= 55296) {
                int i42 = iCharAt6 & 8191;
                int i43 = 13;
                while (true) {
                    i14 = i41 + 1;
                    cCharAt6 = strZzd.charAt(i41);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i42 |= (cCharAt6 & 8191) << i43;
                    i43 += 13;
                    i41 = i14;
                }
                iCharAt6 = i42 | (cCharAt6 << i43);
                i41 = i14;
            }
            int i44 = i41 + 1;
            int iCharAt7 = strZzd.charAt(i41);
            if (iCharAt7 >= 55296) {
                int i45 = iCharAt7 & 8191;
                int i46 = 13;
                while (true) {
                    i13 = i44 + 1;
                    cCharAt5 = strZzd.charAt(i44);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i45 |= (cCharAt5 & 8191) << i46;
                    i46 += 13;
                    i44 = i13;
                }
                iCharAt7 = i45 | (cCharAt5 << i46);
                i44 = i13;
            }
            int i47 = i44 + 1;
            iCharAt = strZzd.charAt(i44);
            if (iCharAt >= 55296) {
                int i48 = iCharAt & 8191;
                int i49 = 13;
                while (true) {
                    i12 = i47 + 1;
                    cCharAt4 = strZzd.charAt(i47);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i48 |= (cCharAt4 & 8191) << i49;
                    i49 += 13;
                    i47 = i12;
                }
                iCharAt = i48 | (cCharAt4 << i49);
                i47 = i12;
            }
            int i50 = i47 + 1;
            iCharAt2 = strZzd.charAt(i47);
            if (iCharAt2 >= 55296) {
                int i51 = iCharAt2 & 8191;
                int i52 = 13;
                while (true) {
                    i11 = i50 + 1;
                    cCharAt3 = strZzd.charAt(i50);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i51 |= (cCharAt3 & 8191) << i52;
                    i52 += 13;
                    i50 = i11;
                }
                iCharAt2 = i51 | (cCharAt3 << i52);
                i50 = i11;
            }
            int i53 = i50 + 1;
            int iCharAt8 = strZzd.charAt(i50);
            if (iCharAt8 >= 55296) {
                int i54 = iCharAt8 & 8191;
                int i55 = 13;
                while (true) {
                    i10 = i53 + 1;
                    cCharAt2 = strZzd.charAt(i53);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i54 |= (cCharAt2 & 8191) << i55;
                    i55 += 13;
                    i53 = i10;
                }
                iCharAt8 = i54 | (cCharAt2 << i55);
                i53 = i10;
            }
            int i56 = i53 + 1;
            int iCharAt9 = strZzd.charAt(i53);
            if (iCharAt9 >= 55296) {
                int i57 = iCharAt9 & 8191;
                int i58 = 13;
                while (true) {
                    i9 = i56 + 1;
                    cCharAt = strZzd.charAt(i56);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i57 |= (cCharAt & 8191) << i58;
                    i58 += 13;
                    i56 = i9;
                }
                iCharAt9 = i57 | (cCharAt << i58);
                i56 = i9;
            }
            i4 = iCharAt4 + iCharAt4 + iCharAt5;
            iArr = new int[iCharAt9 + iCharAt2 + iCharAt8];
            i5 = iCharAt6;
            i6 = iCharAt9;
            i7 = iCharAt4;
            i8 = iCharAt7;
            i32 = i56;
        }
        Unsafe unsafe = zzb;
        Object[] objArrZze = zzghVar.zze();
        Class<?> cls2 = zzghVar.zza().getClass();
        int i59 = i6 + iCharAt2;
        int i60 = iCharAt + iCharAt;
        int[] iArr2 = new int[iCharAt * 3];
        Object[] objArr = new Object[i60];
        int i61 = i6;
        int i62 = i59;
        int i63 = 0;
        int i64 = 0;
        while (i32 < length) {
            int i65 = i32 + 1;
            int iCharAt10 = strZzd.charAt(i32);
            if (iCharAt10 >= c3) {
                int i66 = iCharAt10 & 8191;
                int i67 = i65;
                int i68 = 13;
                while (true) {
                    i29 = i67 + 1;
                    cCharAt12 = strZzd.charAt(i67);
                    if (cCharAt12 < c3) {
                        break;
                    }
                    i66 |= (cCharAt12 & 8191) << i68;
                    i68 += 13;
                    i67 = i29;
                }
                iCharAt10 = i66 | (cCharAt12 << i68);
                i17 = i29;
            } else {
                i17 = i65;
            }
            int i69 = i17 + 1;
            int iCharAt11 = strZzd.charAt(i17);
            if (iCharAt11 >= c3) {
                int i70 = iCharAt11 & 8191;
                int i71 = i69;
                int i72 = 13;
                while (true) {
                    i28 = i71 + 1;
                    cCharAt11 = strZzd.charAt(i71);
                    if (cCharAt11 < c3) {
                        break;
                    }
                    i70 |= (cCharAt11 & 8191) << i72;
                    i72 += 13;
                    i71 = i28;
                }
                iCharAt11 = i70 | (cCharAt11 << i72);
                i18 = i28;
            } else {
                i18 = i69;
            }
            if ((iCharAt11 & 1024) != 0) {
                iArr[i63] = i64;
                i63++;
            }
            int i73 = iCharAt11 & 255;
            if (i73 >= 51) {
                int i74 = i18 + 1;
                int iCharAt12 = strZzd.charAt(i18);
                char c4 = 55296;
                if (iCharAt12 >= 55296) {
                    int i75 = iCharAt12 & 8191;
                    int i76 = 13;
                    while (true) {
                        i27 = i74 + 1;
                        cCharAt10 = strZzd.charAt(i74);
                        if (cCharAt10 < c4) {
                            break;
                        }
                        i75 |= (cCharAt10 & 8191) << i76;
                        i76 += 13;
                        i74 = i27;
                        c4 = 55296;
                    }
                    iCharAt12 = i75 | (cCharAt10 << i76);
                    i74 = i27;
                }
                int i77 = i73 - 51;
                int i78 = i74;
                if (i77 == 9 || i77 == 17) {
                    int i79 = i64 / 3;
                    i24 = i4 + 1;
                    objArr[i79 + i79 + 1] = objArrZze[i4];
                } else {
                    if (i77 == 12 && (zzghVar.zzc() == 1 || (iCharAt11 & C13781a.f101803n) != 0)) {
                        int i80 = i64 / 3;
                        i24 = i4 + 1;
                        objArr[i80 + i80 + 1] = objArrZze[i4];
                    }
                    i25 = iCharAt12 + iCharAt12;
                    obj = objArrZze[i25];
                    if (obj instanceof Field) {
                        fieldZzv2 = (Field) obj;
                    } else {
                        fieldZzv2 = zzv(cls2, (String) obj);
                        objArrZze[i25] = fieldZzv2;
                    }
                    int i81 = i5;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzv2);
                    i26 = i25 + 1;
                    obj2 = objArrZze[i26];
                    if (obj2 instanceof Field) {
                        fieldZzv3 = (Field) obj2;
                    } else {
                        fieldZzv3 = zzv(cls2, (String) obj2);
                        objArrZze[i26] = fieldZzv3;
                    }
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZzv3);
                    strZzd = strZzd;
                    i19 = i81;
                    i20 = i4;
                    i21 = i78;
                    iObjectFieldOffset = iObjectFieldOffset3;
                    i22 = 0;
                }
                i4 = i24;
                i25 = iCharAt12 + iCharAt12;
                obj = objArrZze[i25];
                if (obj instanceof Field) {
                    fieldZzv2 = (Field) obj;
                } else {
                    fieldZzv2 = zzv(cls2, (String) obj);
                    objArrZze[i25] = fieldZzv2;
                }
                int i82 = i5;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzv2);
                i26 = i25 + 1;
                obj2 = objArrZze[i26];
                if (obj2 instanceof Field) {
                    fieldZzv3 = (Field) obj2;
                } else {
                    fieldZzv3 = zzv(cls2, (String) obj2);
                    objArrZze[i26] = fieldZzv3;
                }
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldZzv3);
                strZzd = strZzd;
                i19 = i82;
                i20 = i4;
                i21 = i78;
                iObjectFieldOffset = iObjectFieldOffset4;
                i22 = 0;
            } else {
                i19 = i5;
                i20 = i4 + 1;
                Field fieldZzv4 = zzv(cls2, (String) objArrZze[i4]);
                if (i73 == 9 || i73 == 17) {
                    i19 = i19;
                    int i83 = i64 / 3;
                    objArr[i83 + i83 + 1] = fieldZzv4.getType();
                } else {
                    if (i73 == 27 || i73 == 49) {
                        i19 = i19;
                        int i84 = i64 / 3;
                        i23 = i4 + 2;
                        objArr[i84 + i84 + 1] = objArrZze[i20];
                    } else if (i73 == 12 || i73 == 30 || i73 == 44) {
                        i19 = i19;
                        if (zzghVar.zzc() == 1 || (iCharAt11 & C13781a.f101803n) != 0) {
                            int i85 = i64 / 3;
                            i23 = i4 + 2;
                            objArr[i85 + i85 + 1] = objArrZze[i20];
                        }
                    } else if (i73 == 50) {
                        int i86 = i61 + 1;
                        iArr[i61] = i64;
                        int i87 = i64 / 3;
                        int i88 = i4 + 2;
                        int i89 = i87 + i87;
                        objArr[i89] = objArrZze[i20];
                        if ((iCharAt11 & C13781a.f101803n) != 0) {
                            i20 = i4 + 3;
                            objArr[i89 + 1] = objArrZze[i88];
                            i61 = i86;
                        } else {
                            i61 = i86;
                            i20 = i88;
                        }
                    }
                    i20 = i23;
                }
                int iObjectFieldOffset5 = (int) unsafe.objectFieldOffset(fieldZzv4);
                iObjectFieldOffset = 1048575;
                if ((iCharAt11 & 4096) == 0 || i73 > 17) {
                    i21 = i18;
                    i22 = 0;
                } else {
                    int i90 = i18 + 1;
                    int iCharAt13 = strZzd.charAt(i18);
                    if (iCharAt13 >= 55296) {
                        int i91 = iCharAt13 & 8191;
                        int i92 = 13;
                        while (true) {
                            i21 = i90 + 1;
                            cCharAt9 = strZzd.charAt(i90);
                            if (cCharAt9 < 55296) {
                                break;
                            }
                            i91 |= (cCharAt9 & 8191) << i92;
                            i92 += 13;
                            i90 = i21;
                        }
                        iCharAt13 = i91 | (cCharAt9 << i92);
                    } else {
                        i21 = i90;
                    }
                    int i93 = i7 + i7 + (iCharAt13 / 32);
                    Object obj3 = objArrZze[i93];
                    if (obj3 instanceof Field) {
                        fieldZzv = (Field) obj3;
                    } else {
                        fieldZzv = zzv(cls2, (String) obj3);
                        objArrZze[i93] = fieldZzv;
                    }
                    i22 = iCharAt13 % 32;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzv);
                }
                if (i73 >= 18 && i73 <= 49) {
                    iArr[i62] = iObjectFieldOffset5;
                    i62++;
                }
                iObjectFieldOffset2 = iObjectFieldOffset5;
            }
            int i94 = i64 + 1;
            iArr2[i64] = iCharAt10;
            int i95 = i64 + 2;
            iArr2[i94] = iObjectFieldOffset2 | ((iCharAt11 & C13781a.f101803n) != 0 ? Integer.MIN_VALUE : 0) | ((iCharAt11 & 512) != 0 ? DriveFile.MODE_WRITE_ONLY : 0) | ((iCharAt11 & 256) != 0 ? DriveFile.MODE_READ_ONLY : 0) | (i73 << 20);
            i64 += 3;
            iArr2[i95] = (i22 << 20) | iObjectFieldOffset;
            i4 = i20;
            i32 = i21;
            length = length;
            i5 = i19;
            strZzd = strZzd;
            i8 = i8;
            c3 = 55296;
        }
        return new zzga(iArr2, objArr, i5, i8, zzghVar.zza(), zzghVar.zzc(), false, iArr, i6, i59, zzgcVar, zzflVar, zzgzVar, zzemVar, zzfsVar);
    }

    private static int zzk(Object obj, long j3) {
        return ((Integer) zzhj.zzf(obj, j3)).intValue();
    }

    private final int zzl(int i3) {
        return this.zzc[i3 + 2];
    }

    private final int zzm(int i3, int i4) {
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

    private static int zzn(int i3) {
        return (i3 >>> 20) & 255;
    }

    private final int zzo(int i3) {
        return this.zzc[i3 + 1];
    }

    private static long zzp(Object obj, long j3) {
        return ((Long) zzhj.zzf(obj, j3)).longValue();
    }

    private final zzey zzq(int i3) {
        int i4 = i3 / 3;
        return (zzey) this.zzd[i4 + i4 + 1];
    }

    private final zzgi zzr(int i3) {
        int i4 = i3 / 3;
        int i5 = i4 + i4;
        zzgi zzgiVar = (zzgi) this.zzd[i5];
        if (zzgiVar != null) {
            return zzgiVar;
        }
        zzgi zzgiVarZzb = zzgf.zza().zzb((Class) this.zzd[i5 + 1]);
        this.zzd[i5] = zzgiVarZzb;
        return zzgiVarZzb;
    }

    private final Object zzs(int i3) {
        int i4 = i3 / 3;
        return this.zzd[i4 + i4];
    }

    private final Object zzt(Object obj, int i3) {
        zzgi zzgiVarZzr = zzr(i3);
        int iZzo = zzo(i3) & 1048575;
        if (!zzE(obj, i3)) {
            return zzgiVarZzr.zzd();
        }
        Object object = zzb.getObject(obj, iZzo);
        if (zzH(object)) {
            return object;
        }
        Object objZzd = zzgiVarZzr.zzd();
        if (object != null) {
            zzgiVarZzr.zzf(objZzd, object);
        }
        return objZzd;
    }

    private final Object zzu(Object obj, int i3, int i4) {
        zzgi zzgiVarZzr = zzr(i4);
        if (!zzI(obj, i3, i4)) {
            return zzgiVarZzr.zzd();
        }
        Object object = zzb.getObject(obj, zzo(i4) & 1048575);
        if (zzH(object)) {
            return object;
        }
        Object objZzd = zzgiVarZzr.zzd();
        if (object != null) {
            zzgiVarZzr.zzf(objZzd, object);
        }
        return objZzd;
    }

    private static Field zzv(Class cls, String str) {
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

    private static void zzw(Object obj) {
        if (!zzH(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    private final void zzx(Object obj, Object obj2, int i3) {
        if (zzE(obj2, i3)) {
            int iZzo = zzo(i3) & 1048575;
            Unsafe unsafe = zzb;
            long j3 = iZzo;
            Object object = unsafe.getObject(obj2, j3);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i3] + " is present but null: " + obj2.toString());
            }
            zzgi zzgiVarZzr = zzr(i3);
            if (!zzE(obj, i3)) {
                if (zzH(object)) {
                    Object objZzd = zzgiVarZzr.zzd();
                    zzgiVarZzr.zzf(objZzd, object);
                    unsafe.putObject(obj, j3, objZzd);
                } else {
                    unsafe.putObject(obj, j3, object);
                }
                zzz(obj, i3);
                return;
            }
            Object object2 = unsafe.getObject(obj, j3);
            if (!zzH(object2)) {
                Object objZzd2 = zzgiVarZzr.zzd();
                zzgiVarZzr.zzf(objZzd2, object2);
                unsafe.putObject(obj, j3, objZzd2);
                object2 = objZzd2;
            }
            zzgiVarZzr.zzf(object2, object);
        }
    }

    private final void zzy(Object obj, Object obj2, int i3) {
        int i4 = this.zzc[i3];
        if (zzI(obj2, i4, i3)) {
            int iZzo = zzo(i3) & 1048575;
            Unsafe unsafe = zzb;
            long j3 = iZzo;
            Object object = unsafe.getObject(obj2, j3);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i3] + " is present but null: " + obj2.toString());
            }
            zzgi zzgiVarZzr = zzr(i3);
            if (!zzI(obj, i4, i3)) {
                if (zzH(object)) {
                    Object objZzd = zzgiVarZzr.zzd();
                    zzgiVarZzr.zzf(objZzd, object);
                    unsafe.putObject(obj, j3, objZzd);
                } else {
                    unsafe.putObject(obj, j3, object);
                }
                zzA(obj, i4, i3);
                return;
            }
            Object object2 = unsafe.getObject(obj, j3);
            if (!zzH(object2)) {
                Object objZzd2 = zzgiVarZzr.zzd();
                zzgiVarZzr.zzf(objZzd2, object2);
                unsafe.putObject(obj, j3, objZzd2);
                object2 = objZzd2;
            }
            zzgiVarZzr.zzf(object2, object);
        }
    }

    private final void zzz(Object obj, int i3) {
        int iZzl = zzl(i3);
        long j3 = 1048575 & iZzl;
        if (j3 == 1048575) {
            return;
        }
        zzhj.zzn(obj, j3, (1 << (iZzl >>> 20)) | zzhj.zzc(obj, j3));
    }

    @Override // com.google.android.gms.internal.auth.zzgi
    public final int zza(Object obj) {
        int i3;
        long jDoubleToLongBits;
        int i4;
        int iFloatToIntBits;
        int length = this.zzc.length;
        int i5 = 0;
        for (int i6 = 0; i6 < length; i6 += 3) {
            int iZzo = zzo(i6);
            int i7 = this.zzc[i6];
            long j3 = 1048575 & iZzo;
            int iHashCode = 37;
            switch (zzn(iZzo)) {
                case 0:
                    i3 = i5 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(zzhj.zza(obj, j3));
                    byte[] bArr = zzfa.zzd;
                    i5 = i3 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 1:
                    i4 = i5 * 53;
                    iFloatToIntBits = Float.floatToIntBits(zzhj.zzb(obj, j3));
                    i5 = i4 + iFloatToIntBits;
                    break;
                case 2:
                    i3 = i5 * 53;
                    jDoubleToLongBits = zzhj.zzd(obj, j3);
                    byte[] bArr2 = zzfa.zzd;
                    i5 = i3 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 3:
                    i3 = i5 * 53;
                    jDoubleToLongBits = zzhj.zzd(obj, j3);
                    byte[] bArr3 = zzfa.zzd;
                    i5 = i3 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 4:
                    i4 = i5 * 53;
                    iFloatToIntBits = zzhj.zzc(obj, j3);
                    i5 = i4 + iFloatToIntBits;
                    break;
                case 5:
                    i3 = i5 * 53;
                    jDoubleToLongBits = zzhj.zzd(obj, j3);
                    byte[] bArr4 = zzfa.zzd;
                    i5 = i3 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 6:
                    i4 = i5 * 53;
                    iFloatToIntBits = zzhj.zzc(obj, j3);
                    i5 = i4 + iFloatToIntBits;
                    break;
                case 7:
                    i4 = i5 * 53;
                    iFloatToIntBits = zzfa.zza(zzhj.zzt(obj, j3));
                    i5 = i4 + iFloatToIntBits;
                    break;
                case 8:
                    i4 = i5 * 53;
                    iFloatToIntBits = ((String) zzhj.zzf(obj, j3)).hashCode();
                    i5 = i4 + iFloatToIntBits;
                    break;
                case 9:
                    Object objZzf = zzhj.zzf(obj, j3);
                    if (objZzf != null) {
                        iHashCode = objZzf.hashCode();
                    }
                    i5 = (i5 * 53) + iHashCode;
                    break;
                case 10:
                    i4 = i5 * 53;
                    iFloatToIntBits = zzhj.zzf(obj, j3).hashCode();
                    i5 = i4 + iFloatToIntBits;
                    break;
                case 11:
                    i4 = i5 * 53;
                    iFloatToIntBits = zzhj.zzc(obj, j3);
                    i5 = i4 + iFloatToIntBits;
                    break;
                case 12:
                    i4 = i5 * 53;
                    iFloatToIntBits = zzhj.zzc(obj, j3);
                    i5 = i4 + iFloatToIntBits;
                    break;
                case 13:
                    i4 = i5 * 53;
                    iFloatToIntBits = zzhj.zzc(obj, j3);
                    i5 = i4 + iFloatToIntBits;
                    break;
                case 14:
                    i3 = i5 * 53;
                    jDoubleToLongBits = zzhj.zzd(obj, j3);
                    byte[] bArr5 = zzfa.zzd;
                    i5 = i3 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 15:
                    i4 = i5 * 53;
                    iFloatToIntBits = zzhj.zzc(obj, j3);
                    i5 = i4 + iFloatToIntBits;
                    break;
                case 16:
                    i3 = i5 * 53;
                    jDoubleToLongBits = zzhj.zzd(obj, j3);
                    byte[] bArr6 = zzfa.zzd;
                    i5 = i3 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 17:
                    Object objZzf2 = zzhj.zzf(obj, j3);
                    if (objZzf2 != null) {
                        iHashCode = objZzf2.hashCode();
                    }
                    i5 = (i5 * 53) + iHashCode;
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
                    i4 = i5 * 53;
                    iFloatToIntBits = zzhj.zzf(obj, j3).hashCode();
                    i5 = i4 + iFloatToIntBits;
                    break;
                case 50:
                    i4 = i5 * 53;
                    iFloatToIntBits = zzhj.zzf(obj, j3).hashCode();
                    i5 = i4 + iFloatToIntBits;
                    break;
                case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                    if (zzI(obj, i7, i6)) {
                        i3 = i5 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(((Double) zzhj.zzf(obj, j3)).doubleValue());
                        byte[] bArr7 = zzfa.zzd;
                        i5 = i3 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case IronSourceConstants.SET_USER_ID /* 52 */:
                    if (zzI(obj, i7, i6)) {
                        i4 = i5 * 53;
                        iFloatToIntBits = Float.floatToIntBits(((Float) zzhj.zzf(obj, j3)).floatValue());
                        i5 = i4 + iFloatToIntBits;
                    }
                    break;
                case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                    if (zzI(obj, i7, i6)) {
                        i3 = i5 * 53;
                        jDoubleToLongBits = zzp(obj, j3);
                        byte[] bArr8 = zzfa.zzd;
                        i5 = i3 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                    if (zzI(obj, i7, i6)) {
                        i3 = i5 * 53;
                        jDoubleToLongBits = zzp(obj, j3);
                        byte[] bArr9 = zzfa.zzd;
                        i5 = i3 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                    if (zzI(obj, i7, i6)) {
                        i4 = i5 * 53;
                        iFloatToIntBits = zzk(obj, j3);
                        i5 = i4 + iFloatToIntBits;
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                    if (zzI(obj, i7, i6)) {
                        i3 = i5 * 53;
                        jDoubleToLongBits = zzp(obj, j3);
                        byte[] bArr10 = zzfa.zzd;
                        i5 = i3 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                    if (zzI(obj, i7, i6)) {
                        i4 = i5 * 53;
                        iFloatToIntBits = zzk(obj, j3);
                        i5 = i4 + iFloatToIntBits;
                    }
                    break;
                case 58:
                    if (zzI(obj, i7, i6)) {
                        i4 = i5 * 53;
                        iFloatToIntBits = zzfa.zza(((Boolean) zzhj.zzf(obj, j3)).booleanValue());
                        i5 = i4 + iFloatToIntBits;
                    }
                    break;
                case 59:
                    if (zzI(obj, i7, i6)) {
                        i4 = i5 * 53;
                        iFloatToIntBits = ((String) zzhj.zzf(obj, j3)).hashCode();
                        i5 = i4 + iFloatToIntBits;
                    }
                    break;
                case C13864o6.f102389f /* 60 */:
                    if (zzI(obj, i7, i6)) {
                        i4 = i5 * 53;
                        iFloatToIntBits = zzhj.zzf(obj, j3).hashCode();
                        i5 = i4 + iFloatToIntBits;
                    }
                    break;
                case 61:
                    if (zzI(obj, i7, i6)) {
                        i4 = i5 * 53;
                        iFloatToIntBits = zzhj.zzf(obj, j3).hashCode();
                        i5 = i4 + iFloatToIntBits;
                    }
                    break;
                case IronSourceConstants.RETRY_LIMIT /* 62 */:
                    if (zzI(obj, i7, i6)) {
                        i4 = i5 * 53;
                        iFloatToIntBits = zzk(obj, j3);
                        i5 = i4 + iFloatToIntBits;
                    }
                    break;
                case 63:
                    if (zzI(obj, i7, i6)) {
                        i4 = i5 * 53;
                        iFloatToIntBits = zzk(obj, j3);
                        i5 = i4 + iFloatToIntBits;
                    }
                    break;
                case 64:
                    if (zzI(obj, i7, i6)) {
                        i4 = i5 * 53;
                        iFloatToIntBits = zzk(obj, j3);
                        i5 = i4 + iFloatToIntBits;
                    }
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (zzI(obj, i7, i6)) {
                        i3 = i5 * 53;
                        jDoubleToLongBits = zzp(obj, j3);
                        byte[] bArr11 = zzfa.zzd;
                        i5 = i3 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 66:
                    if (zzI(obj, i7, i6)) {
                        i4 = i5 * 53;
                        iFloatToIntBits = zzk(obj, j3);
                        i5 = i4 + iFloatToIntBits;
                    }
                    break;
                case 67:
                    if (zzI(obj, i7, i6)) {
                        i3 = i5 * 53;
                        jDoubleToLongBits = zzp(obj, j3);
                        byte[] bArr12 = zzfa.zzd;
                        i5 = i3 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 68:
                    if (zzI(obj, i7, i6)) {
                        i4 = i5 * 53;
                        iFloatToIntBits = zzhj.zzf(obj, j3).hashCode();
                        i5 = i4 + iFloatToIntBits;
                    }
                    break;
            }
        }
        return (i5 * 53) + this.zzl.zzb(obj).hashCode();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0298  */
    /* JADX WARN: Code duplicated, block: B:104:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:106:0x02af  */
    /* JADX WARN: Code duplicated, block: B:108:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:111:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:113:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:121:0x0320  */
    /* JADX WARN: Code duplicated, block: B:123:0x032c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:124:0x032e  */
    /* JADX WARN: Code duplicated, block: B:125:0x0331  */
    /* JADX WARN: Code duplicated, block: B:137:0x0369  */
    /* JADX WARN: Code duplicated, block: B:138:0x036b  */
    /* JADX WARN: Code duplicated, block: B:166:0x047a  */
    /* JADX WARN: Code duplicated, block: B:168:0x0480  */
    /* JADX WARN: Code duplicated, block: B:169:0x0483  */
    /* JADX WARN: Code duplicated, block: B:177:0x0502  */
    /* JADX WARN: Code duplicated, block: B:179:0x0508  */
    /* JADX WARN: Code duplicated, block: B:180:0x050d  */
    /* JADX WARN: Code duplicated, block: B:183:0x051c  */
    /* JADX WARN: Code duplicated, block: B:185:0x0522  */
    /* JADX WARN: Code duplicated, block: B:187:0x0525  */
    /* JADX WARN: Code duplicated, block: B:189:0x054b  */
    /* JADX WARN: Code duplicated, block: B:191:0x0557 A[LOOP:2: B:188:0x0549->B:191:0x0557, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:197:0x0594  */
    /* JADX WARN: Code duplicated, block: B:198:0x05ae  */
    /* JADX WARN: Code duplicated, block: B:200:0x05c0  */
    /* JADX WARN: Code duplicated, block: B:202:0x05cb A[LOOP:3: B:201:0x05c9->B:202:0x05cb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:207:0x05e1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:208:0x05e3  */
    /* JADX WARN: Code duplicated, block: B:210:0x05f4  */
    /* JADX WARN: Code duplicated, block: B:212:0x05fc A[LOOP:4: B:209:0x05f2->B:212:0x05fc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:216:0x0618  */
    /* JADX WARN: Code duplicated, block: B:218:0x062a  */
    /* JADX WARN: Code duplicated, block: B:220:0x0635 A[LOOP:5: B:219:0x0633->B:220:0x0635, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:225:0x064c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:226:0x064e  */
    /* JADX WARN: Code duplicated, block: B:228:0x065f  */
    /* JADX WARN: Code duplicated, block: B:230:0x0667 A[LOOP:6: B:227:0x065d->B:230:0x0667, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:231:0x0675  */
    /* JADX WARN: Code duplicated, block: B:233:0x0687  */
    /* JADX WARN: Code duplicated, block: B:234:0x068c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:235:0x068e  */
    /* JADX WARN: Code duplicated, block: B:238:0x06a5  */
    /* JADX WARN: Code duplicated, block: B:240:0x06a9  */
    /* JADX WARN: Code duplicated, block: B:242:0x06b3  */
    /* JADX WARN: Code duplicated, block: B:244:0x06c7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:245:0x06c9  */
    /* JADX WARN: Code duplicated, block: B:248:0x06d2  */
    /* JADX WARN: Code duplicated, block: B:252:0x06e7  */
    /* JADX WARN: Code duplicated, block: B:253:0x06ef  */
    /* JADX WARN: Code duplicated, block: B:256:0x06ff  */
    /* JADX WARN: Code duplicated, block: B:259:0x0717  */
    /* JADX WARN: Code duplicated, block: B:25:0x006f  */
    /* JADX WARN: Code duplicated, block: B:261:0x0728  */
    /* JADX WARN: Code duplicated, block: B:262:0x072c  */
    /* JADX WARN: Code duplicated, block: B:264:0x0740  */
    /* JADX WARN: Code duplicated, block: B:266:0x0748  */
    /* JADX WARN: Code duplicated, block: B:268:0x074c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:269:0x074e  */
    /* JADX WARN: Code duplicated, block: B:270:0x0754  */
    /* JADX WARN: Code duplicated, block: B:273:0x075e  */
    /* JADX WARN: Code duplicated, block: B:275:0x0766  */
    /* JADX WARN: Code duplicated, block: B:277:0x076e  */
    /* JADX WARN: Code duplicated, block: B:279:0x0772 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:292:0x07a4  */
    /* JADX WARN: Code duplicated, block: B:295:0x07b0  */
    /* JADX WARN: Code duplicated, block: B:297:0x07c4  */
    /* JADX WARN: Code duplicated, block: B:299:0x07ed  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:300:0x07f5  */
    /* JADX WARN: Code duplicated, block: B:302:0x080a  */
    /* JADX WARN: Code duplicated, block: B:304:0x0812  */
    /* JADX WARN: Code duplicated, block: B:306:0x081a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:307:0x081c  */
    /* JADX WARN: Code duplicated, block: B:308:0x0820  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:311:0x082d  */
    /* JADX WARN: Code duplicated, block: B:313:0x0835  */
    /* JADX WARN: Code duplicated, block: B:315:0x083d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:323:0x085a  */
    /* JADX WARN: Code duplicated, block: B:325:0x0862 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:326:0x0864  */
    /* JADX WARN: Code duplicated, block: B:327:0x0868  */
    /* JADX WARN: Code duplicated, block: B:329:0x0870  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:332:0x087d  */
    /* JADX WARN: Code duplicated, block: B:334:0x0885  */
    /* JADX WARN: Code duplicated, block: B:336:0x088d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:340:0x089b  */
    /* JADX WARN: Code duplicated, block: B:350:0x08c0  */
    /* JADX WARN: Code duplicated, block: B:352:0x08d5  */
    /* JADX WARN: Code duplicated, block: B:354:0x08e0  */
    /* JADX WARN: Code duplicated, block: B:356:0x08ea  */
    /* JADX WARN: Code duplicated, block: B:357:0x08ec  */
    /* JADX WARN: Code duplicated, block: B:35:0x00be  */
    /* JADX WARN: Code duplicated, block: B:363:0x08fe A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:364:0x0900  */
    /* JADX WARN: Code duplicated, block: B:366:0x090c  */
    /* JADX WARN: Code duplicated, block: B:367:0x090e  */
    /* JADX WARN: Code duplicated, block: B:370:0x0914  */
    /* JADX WARN: Code duplicated, block: B:372:0x091c  */
    /* JADX WARN: Code duplicated, block: B:374:0x0926  */
    /* JADX WARN: Code duplicated, block: B:375:0x0928  */
    /* JADX WARN: Code duplicated, block: B:377:0x092d  */
    /* JADX WARN: Code duplicated, block: B:379:0x0942  */
    /* JADX WARN: Code duplicated, block: B:381:0x094d A[LOOP:14: B:380:0x094b->B:381:0x094d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:386:0x095f  */
    /* JADX WARN: Code duplicated, block: B:388:0x0962  */
    /* JADX WARN: Code duplicated, block: B:390:0x096f  */
    /* JADX WARN: Code duplicated, block: B:392:0x0977 A[LOOP:15: B:389:0x096d->B:392:0x0977, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:393:0x0981  */
    /* JADX WARN: Code duplicated, block: B:395:0x0996  */
    /* JADX WARN: Code duplicated, block: B:397:0x09a1 A[LOOP:16: B:396:0x099f->B:397:0x09a1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:402:0x09b4  */
    /* JADX WARN: Code duplicated, block: B:404:0x09b7  */
    /* JADX WARN: Code duplicated, block: B:406:0x09c4  */
    /* JADX WARN: Code duplicated, block: B:408:0x09cc A[LOOP:17: B:405:0x09c2->B:408:0x09cc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:409:0x09d6  */
    /* JADX WARN: Code duplicated, block: B:411:0x09ec  */
    /* JADX WARN: Code duplicated, block: B:412:0x09f2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:413:0x09f4  */
    /* JADX WARN: Code duplicated, block: B:414:0x0a0b  */
    /* JADX WARN: Code duplicated, block: B:415:0x0a13  */
    /* JADX WARN: Code duplicated, block: B:417:0x0a29  */
    /* JADX WARN: Code duplicated, block: B:419:0x0a34 A[LOOP:18: B:418:0x0a32->B:419:0x0a34, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:424:0x0a47 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:425:0x0a49  */
    /* JADX WARN: Code duplicated, block: B:427:0x0a56  */
    /* JADX WARN: Code duplicated, block: B:429:0x0a5e A[LOOP:19: B:426:0x0a54->B:429:0x0a5e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:430:0x0a68  */
    /* JADX WARN: Code duplicated, block: B:432:0x0a7e  */
    /* JADX WARN: Code duplicated, block: B:434:0x0a89 A[LOOP:20: B:433:0x0a87->B:434:0x0a89, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:439:0x0aa0  */
    /* JADX WARN: Code duplicated, block: B:441:0x0aa3  */
    /* JADX WARN: Code duplicated, block: B:443:0x0ab4  */
    /* JADX WARN: Code duplicated, block: B:445:0x0abc A[LOOP:21: B:442:0x0ab2->B:445:0x0abc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:446:0x0aca  */
    /* JADX WARN: Code duplicated, block: B:448:0x0ae0  */
    /* JADX WARN: Code duplicated, block: B:450:0x0aeb A[LOOP:22: B:449:0x0ae9->B:450:0x0aeb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:455:0x0b01 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:456:0x0b03  */
    /* JADX WARN: Code duplicated, block: B:458:0x0b14  */
    /* JADX WARN: Code duplicated, block: B:460:0x0b1c A[LOOP:23: B:457:0x0b12->B:460:0x0b1c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:461:0x0b2a A[PHI: r1 r2 r7 r8 r12 r13 r15 r24 r25 r43
      0x0b2a: PHI (r1v160 byte[]) = (r1v100 byte[]), (r1v101 byte[]), (r1v102 byte[]), (r1v104 byte[]), (r1v150 byte[]), (r1v167 byte[]) binds: [B:455:0x0b01, B:440:0x0aa1, B:424:0x0a47, B:414:0x0a0b, B:215:0x0615, B:197:0x0594] A[DONT_GENERATE, DONT_INLINE]
      0x0b2a: PHI (r2v91 'this' com.google.android.gms.internal.auth.zzga<T>) = 
      (r2v43 'this' com.google.android.gms.internal.auth.zzga<T>)
      (r2v44 'this' com.google.android.gms.internal.auth.zzga<T>)
      (r2v45 'this' com.google.android.gms.internal.auth.zzga<T>)
      (r2v47 'this' com.google.android.gms.internal.auth.zzga<T>)
      (r2v81 'this' com.google.android.gms.internal.auth.zzga<T>)
      (r2v97 'this' com.google.android.gms.internal.auth.zzga<T>)
     binds: [B:455:0x0b01, B:440:0x0aa1, B:424:0x0a47, B:414:0x0a0b, B:215:0x0615, B:197:0x0594] A[DONT_GENERATE, DONT_INLINE]
      0x0b2a: PHI (r7v32 com.google.android.gms.internal.auth.zzdt) = 
      (r7v10 com.google.android.gms.internal.auth.zzdt)
      (r7v11 com.google.android.gms.internal.auth.zzdt)
      (r7v12 com.google.android.gms.internal.auth.zzdt)
      (r7v13 com.google.android.gms.internal.auth.zzdt)
      (r7v30 com.google.android.gms.internal.auth.zzdt)
      (r7v38 com.google.android.gms.internal.auth.zzdt)
     binds: [B:455:0x0b01, B:440:0x0aa1, B:424:0x0a47, B:414:0x0a0b, B:215:0x0615, B:197:0x0594] A[DONT_GENERATE, DONT_INLINE]
      0x0b2a: PHI (r8v125 int) = (r8v61 int), (r8v62 int), (r8v63 int), (r8v64 int), (r8v120 int), (r8v134 int) binds: [B:455:0x0b01, B:440:0x0aa1, B:424:0x0a47, B:414:0x0a0b, B:215:0x0615, B:197:0x0594] A[DONT_GENERATE, DONT_INLINE]
      0x0b2a: PHI (r12v82 int) = (r12v56 int), (r12v57 int), (r12v58 int), (r12v59 int), (r12v77 int), (r12v89 int) binds: [B:455:0x0b01, B:440:0x0aa1, B:424:0x0a47, B:414:0x0a0b, B:215:0x0615, B:197:0x0594] A[DONT_GENERATE, DONT_INLINE]
      0x0b2a: PHI (r13v65 int) = (r13v42 int), (r13v43 int), (r13v44 int), (r13v45 int), (r13v63 int), (r13v71 int) binds: [B:455:0x0b01, B:440:0x0aa1, B:424:0x0a47, B:414:0x0a0b, B:215:0x0615, B:197:0x0594] A[DONT_GENERATE, DONT_INLINE]
      0x0b2a: PHI (r15v32 int) = (r15v9 int), (r15v10 int), (r15v11 int), (r15v12 int), (r15v28 int), (r15v38 int) binds: [B:455:0x0b01, B:440:0x0aa1, B:424:0x0a47, B:414:0x0a0b, B:215:0x0615, B:197:0x0594] A[DONT_GENERATE, DONT_INLINE]
      0x0b2a: PHI (r24v29 int) = (r24v6 int), (r24v7 int), (r24v8 int), (r24v9 int), (r24v25 int), (r24v34 int) binds: [B:455:0x0b01, B:440:0x0aa1, B:424:0x0a47, B:414:0x0a0b, B:215:0x0615, B:197:0x0594] A[DONT_GENERATE, DONT_INLINE]
      0x0b2a: PHI (r25v34 int) = (r25v7 int), (r25v8 int), (r25v9 int), (r25v10 int), (r25v32 int), (r25v39 int) binds: [B:455:0x0b01, B:440:0x0aa1, B:424:0x0a47, B:414:0x0a0b, B:215:0x0615, B:197:0x0594] A[DONT_GENERATE, DONT_INLINE]
      0x0b2a: PHI (r43v34 sun.misc.Unsafe) = 
      (r43v11 sun.misc.Unsafe)
      (r43v12 sun.misc.Unsafe)
      (r43v13 sun.misc.Unsafe)
      (r43v14 sun.misc.Unsafe)
      (r43v30 sun.misc.Unsafe)
      (r43v39 sun.misc.Unsafe)
     binds: [B:455:0x0b01, B:440:0x0aa1, B:424:0x0a47, B:414:0x0a0b, B:215:0x0615, B:197:0x0594] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:470:0x0b80  */
    /* JADX WARN: Code duplicated, block: B:473:0x0b91  */
    /* JADX WARN: Code duplicated, block: B:475:0x0ba5  */
    /* JADX WARN: Code duplicated, block: B:477:0x0bb8  */
    /* JADX WARN: Code duplicated, block: B:479:0x0bc7  */
    /* JADX WARN: Code duplicated, block: B:481:0x0bca  */
    /* JADX WARN: Code duplicated, block: B:482:0x0c00  */
    /* JADX WARN: Code duplicated, block: B:483:0x0c0c  */
    /* JADX WARN: Code duplicated, block: B:485:0x0c1d  */
    /* JADX WARN: Code duplicated, block: B:488:0x0c40  */
    /* JADX WARN: Code duplicated, block: B:489:0x0c47  */
    /* JADX WARN: Code duplicated, block: B:491:0x0c59  */
    /* JADX WARN: Code duplicated, block: B:492:0x0c73  */
    /* JADX WARN: Code duplicated, block: B:494:0x0c7c  */
    /* JADX WARN: Code duplicated, block: B:496:0x0c8e  */
    /* JADX WARN: Code duplicated, block: B:500:0x0ca0  */
    /* JADX WARN: Code duplicated, block: B:505:0x0cc4  */
    /* JADX WARN: Code duplicated, block: B:507:0x0ccb  */
    /* JADX WARN: Code duplicated, block: B:509:0x0cdd  */
    /* JADX WARN: Code duplicated, block: B:510:0x0cee  */
    /* JADX WARN: Code duplicated, block: B:512:0x0cfb  */
    /* JADX WARN: Code duplicated, block: B:513:0x0d1c  */
    /* JADX WARN: Code duplicated, block: B:514:0x0d1e  */
    /* JADX WARN: Code duplicated, block: B:516:0x0d32  */
    /* JADX WARN: Code duplicated, block: B:518:0x0d3a  */
    /* JADX WARN: Code duplicated, block: B:519:0x0d3e  */
    /* JADX WARN: Code duplicated, block: B:528:0x0d61  */
    /* JADX WARN: Code duplicated, block: B:530:0x0d74  */
    /* JADX WARN: Code duplicated, block: B:532:0x0d7e  */
    /* JADX WARN: Code duplicated, block: B:533:0x0d80  */
    /* JADX WARN: Code duplicated, block: B:535:0x0d8d  */
    /* JADX WARN: Code duplicated, block: B:537:0x0da1  */
    /* JADX WARN: Code duplicated, block: B:538:0x0db3  */
    /* JADX WARN: Code duplicated, block: B:540:0x0dc7  */
    /* JADX WARN: Code duplicated, block: B:541:0x0dd9  */
    /* JADX WARN: Code duplicated, block: B:543:0x0dec  */
    /* JADX WARN: Code duplicated, block: B:544:0x0dfe  */
    /* JADX WARN: Code duplicated, block: B:546:0x0e11  */
    /* JADX WARN: Code duplicated, block: B:547:0x0e23  */
    /* JADX WARN: Code duplicated, block: B:549:0x0e37  */
    /* JADX WARN: Code duplicated, block: B:550:0x0e4d  */
    /* JADX WARN: Code duplicated, block: B:552:0x0e61  */
    /* JADX WARN: Code duplicated, block: B:553:0x0e76 A[PHI: r0 r2 r7 r10 r11 r20
      0x0e76: PHI (r0v86 int) = (r0v61 int), (r0v75 int), (r0v87 int) binds: [B:551:0x0e5f, B:493:0x0c79, B:478:0x0bc3] A[DONT_GENERATE, DONT_INLINE]
      0x0e76: PHI (r2v128 java.lang.Object) = (r2v104 java.lang.Object), (r2v118 java.lang.Object), (r2v129 java.lang.Object) binds: [B:551:0x0e5f, B:493:0x0c79, B:478:0x0bc3] A[DONT_GENERATE, DONT_INLINE]
      0x0e76: PHI (r7v62 com.google.android.gms.internal.auth.zzdt) = 
      (r7v43 com.google.android.gms.internal.auth.zzdt)
      (r7v53 com.google.android.gms.internal.auth.zzdt)
      (r7v63 com.google.android.gms.internal.auth.zzdt)
     binds: [B:551:0x0e5f, B:493:0x0c79, B:478:0x0bc3] A[DONT_GENERATE, DONT_INLINE]
      0x0e76: PHI (r10v115 int) = (r10v92 int), (r10v105 int), (r10v116 int) binds: [B:551:0x0e5f, B:493:0x0c79, B:478:0x0bc3] A[DONT_GENERATE, DONT_INLINE]
      0x0e76: PHI (r11v98 int) = (r11v70 int), (r11v87 int), (r11v99 int) binds: [B:551:0x0e5f, B:493:0x0c79, B:478:0x0bc3] A[DONT_GENERATE, DONT_INLINE]
      0x0e76: PHI (r20v24 int) = (r20v1 int), (r20v14 int), (r7v42 int) binds: [B:551:0x0e5f, B:493:0x0c79, B:478:0x0bc3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:590:0x00c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:591:0x011d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:592:0x0161 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:593:0x018a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:594:0x01d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:595:0x0202 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:596:0x022e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:597:0x035f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:598:0x037f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:599:0x0398 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:600:0x03b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:601:0x03d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:602:0x03f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:603:0x0416 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:604:0x046e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:605:0x05dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:606:0x0647 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:607:0x079f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:608:0x079a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:609:0x0787 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:610:0x0782 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:611:0x0855 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:612:0x084e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:613:0x08b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:614:0x08b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:615:0x08ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:616:0x08a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:617:0x08f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:618:0x095a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:619:0x09af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:620:0x0a42 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:621:0x0a9b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:622:0x0afc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:623:0x0b2d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:624:0x0b69 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:626:0x0e79 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:628:0x0055 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:629:0x034e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:630:0x0454 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:631:0x01c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:632:0x01f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:633:0x0220 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:634:0x0351 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:635:0x0370 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:636:0x0389 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:637:0x03ac A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:638:0x03eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:639:0x0408 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:640:0x0101 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:641:0x014a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:642:0x014d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:643:0x014f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:645:0x00c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:646:0x0112 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:647:0x0154 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:648:0x03c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:652:0x017e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:653:0x014f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:654:0x014f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:655:0x034b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:656:0x031b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:657:0x02f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:658:0x02a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:659:0x02c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:660:0x02e7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:661:0x0346 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:662:0x034d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:663:0x034d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:664:0x03a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:665:0x034e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:666:0x034e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:667:0x043a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:668:0x008d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:669:0x04dd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:670:0x04bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:671:0x046b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:672:0x0b51 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:673:0x0b45 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:674:0x0e91 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:675:0x04eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:676:0x0b67 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:690:0x057e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:691:0x0578 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:694:0x0585 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:697:0x0585 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:699:0x070f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:702:0x06f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:705:0x078c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:706:0x077a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:707:0x0774 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:713:0x0853 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:714:0x0843 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:715:0x083f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:720:0x0893 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:722:0x0853 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:723:0x088f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:732:0x08f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:737:0x08f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:740:0x0853 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:743:0x0b2b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:746:0x0b2b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:749:0x0b2b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:751:0x0268 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:754:0x028f A[EDGE_INSN: B:754:0x028f->B:96:0x028f BREAK  A[LOOP:26: B:92:0x027c->B:95:0x0286], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x0232  */
    /* JADX WARN: Code duplicated, block: B:78:0x023a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x023c  */
    /* JADX WARN: Code duplicated, block: B:80:0x0244  */
    /* JADX WARN: Code duplicated, block: B:82:0x024f  */
    /* JADX WARN: Code duplicated, block: B:84:0x0256  */
    /* JADX WARN: Code duplicated, block: B:86:0x025e A[LOOP:24: B:83:0x0254->B:86:0x025e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:89:0x026b  */
    /* JADX WARN: Code duplicated, block: B:91:0x0275  */
    /* JADX WARN: Code duplicated, block: B:93:0x027e  */
    /* JADX WARN: Code duplicated, block: B:95:0x0286 A[LOOP:26: B:92:0x027c->B:95:0x0286, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:97:0x0292  */
    /* JADX WARN: Code duplicated, block: B:99:0x0296 A[DONT_INVERT] */
    /* JADX WARN: Multi-variable type inference failed */
    final int zzb(Object obj, byte[] bArr, int i3, int i4, int i5, zzdt zzdtVar) throws IOException {
        int i6;
        int i7;
        Object obj2;
        Unsafe unsafe;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int iZzm;
        int i14;
        int i15;
        int i16;
        int iZzh;
        Object obj3;
        zzdt zzdtVar2;
        int i17;
        int[] iArr;
        int i18;
        int iZzn;
        long j3;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        zzdt zzdtVar3;
        int i25;
        int i26;
        int i27;
        Unsafe unsafe2;
        int i28;
        int i29;
        Unsafe unsafe3;
        int iZzh2;
        int i30;
        int i31;
        boolean z2;
        int i32;
        int i33;
        int i34;
        int length;
        int i35;
        char[] cArr;
        int i36;
        int i37;
        int i38;
        byte b3;
        int i39;
        byte b4;
        byte b5;
        int i40;
        zzdt zzdtVar4;
        int i41;
        Unsafe unsafe4;
        int i42;
        int i43;
        int i44;
        zzdt zzdtVar5;
        int i45;
        Object obj4;
        int i46;
        zzez zzezVarZzd;
        int size;
        int i47;
        int i48;
        Unsafe unsafe5;
        int i49;
        long j4;
        Unsafe unsafe6;
        zzez zzezVarZzd2;
        zzez zzezVar;
        byte[] bArr2;
        int i50;
        int i51;
        int i52;
        int i53;
        zzek zzekVar;
        int iZzh3;
        zzek zzekVar2;
        int i54;
        zzer zzerVar;
        int iZzh4;
        zzer zzerVar2;
        int i55;
        zzfm zzfmVar;
        int iZzh5;
        zzfm zzfmVar2;
        int i56;
        byte[] bArr3;
        int i57;
        zzga<T> zzgaVar;
        int i58;
        int iZzf;
        zzfm zzfmVar3;
        int iZzh6;
        zzfm zzfmVar4;
        int i59;
        zzew zzewVar;
        int iZzh7;
        zzew zzewVar2;
        int i60;
        zzdv zzdvVar;
        boolean z3;
        int iZzh8;
        boolean z4;
        zzdv zzdvVar2;
        int i61;
        boolean z5;
        int i62;
        int i63;
        int iZzh9;
        int i64;
        int i65;
        int i66;
        int iZzh10;
        int i67;
        byte[] bArr4;
        int i68;
        int i69;
        int iZzh11;
        int i70;
        int iZzh12;
        int i71;
        byte[] bArr5;
        int i72;
        int i73;
        int i74;
        int iZzj;
        zzey zzeyVarZzq;
        zzgz zzgzVar;
        int i75;
        int i76;
        Iterator it;
        Object objZzc;
        int iIntValue;
        int size2;
        Object objZzc2;
        int i77;
        int i78;
        Integer num;
        int iIntValue2;
        int i79;
        zzew zzewVar3;
        int iZzh13;
        int iZzh14;
        zzew zzewVar4;
        int i80;
        zzfm zzfmVar5;
        int iZzh15;
        zzfm zzfmVar6;
        int i81;
        zzgi zzgiVarZzr;
        int i82;
        int i83;
        int i84;
        int i85;
        int iZzh16;
        int size3;
        int i86;
        byte[] bArr6;
        zzga<T> zzgaVar2;
        Unsafe unsafe7;
        Object object;
        int i87;
        Unsafe unsafe8;
        long j5;
        boolean z6;
        int iZzh17;
        int i88;
        Object obj5;
        zzdt zzdtVar6;
        int i89;
        zzey zzeyVarZzq2;
        int i90;
        zzga<T> zzgaVar3 = this;
        Object obj6 = obj;
        byte[] bArr7 = bArr;
        i4 = i4;
        i5 = i5;
        zzdt zzdtVar7 = zzdtVar;
        int i91 = 3;
        zzw(obj);
        Unsafe unsafe9 = zzb;
        int i92 = 0;
        int i93 = -1;
        int iZzg = i3;
        int i94 = -1;
        int i95 = 0;
        int i96 = 1048575;
        int i97 = 0;
        int i98 = 0;
        while (true) {
            if (iZzg < i4) {
                int iZzi = iZzg + 1;
                int i99 = bArr7[iZzg];
                if (i99 < 0) {
                    iZzi = zzdu.zzi(i99, bArr7, iZzi, zzdtVar7);
                    i99 = zzdtVar7.zza;
                }
                int i100 = i99 >>> 3;
                if (i100 > i94) {
                    iZzm = (i100 < zzgaVar3.zze || i100 > zzgaVar3.zzf) ? -1 : zzgaVar3.zzm(i100, i95 / i91);
                } else {
                    if (i100 < zzgaVar3.zze || i100 > zzgaVar3.zzf) {
                        i13 = -1;
                    } else {
                        iZzm = zzgaVar3.zzm(i100, i92);
                    }
                    if (i13 == i93) {
                        i17 = i99 & 7;
                        iArr = zzgaVar3.zzc;
                        i18 = iArr[i13 + 1];
                        iZzn = zzn(i18);
                        j3 = i18 & 1048575;
                        i19 = i99;
                        if (iZzn <= 17) {
                            int i101 = iArr[i13 + 2];
                            i20 = 1 << (i101 >>> 20);
                            i21 = 1048575;
                            i22 = i101 & 1048575;
                            i23 = i96;
                            if (i22 != i23) {
                                if (i23 != 1048575) {
                                    unsafe9.putInt(obj6, i23, i97);
                                    i21 = 1048575;
                                }
                                if (i22 == i21) {
                                    i40 = 0;
                                } else {
                                    i40 = unsafe9.getInt(obj6, i22);
                                }
                                i24 = i40;
                                i96 = i22;
                            } else {
                                i24 = i97;
                                i96 = i23;
                            }
                            switch (iZzn) {
                                case 0:
                                    zzdtVar3 = zzdtVar7;
                                    i25 = i100;
                                    i26 = i19 == true ? 1 : 0;
                                    i27 = i13;
                                    unsafe2 = unsafe9;
                                    if (i17 == 1) {
                                        zzhj.zzl(obj6, j3, Double.longBitsToDouble(zzdu.zzn(bArr7, iZzi)));
                                        i4 = i4;
                                        i5 = i5;
                                        iZzg = iZzi + 8;
                                        unsafe9 = unsafe2;
                                        i95 = i27;
                                        i98 = i26 == true ? 1 : 0;
                                        i96 = i96;
                                        i94 = i25;
                                        i91 = 3;
                                        i92 = 0;
                                        i97 = i24 | i20;
                                        zzdtVar7 = zzdtVar3;
                                        i93 = -1;
                                    } else {
                                        i7 = i5;
                                        iZzh = iZzi;
                                        obj3 = obj6;
                                        unsafe = unsafe2;
                                        i16 = i27;
                                        zzdtVar2 = zzdtVar3;
                                        i10 = i26;
                                        i15 = i96;
                                        i14 = i25;
                                        i97 = i24;
                                        i6 = i4;
                                    }
                                    break;
                                case 1:
                                    zzdtVar3 = zzdtVar7;
                                    i25 = i100;
                                    i26 = i19 == true ? 1 : 0;
                                    i27 = i13;
                                    unsafe2 = unsafe9;
                                    if (i17 == 5) {
                                        zzhj.zzm(obj6, j3, Float.intBitsToFloat(zzdu.zzb(bArr7, iZzi)));
                                        iZzh2 = iZzi + 4;
                                        i32 = i24 | i20;
                                        i4 = i4;
                                        iZzg = iZzh2;
                                        unsafe9 = unsafe2;
                                        i95 = i27;
                                        zzdtVar7 = zzdtVar3;
                                        i98 = i26;
                                        i96 = i96;
                                        i94 = i25;
                                        i91 = 3;
                                        i93 = -1;
                                        i92 = 0;
                                        i97 = i32;
                                    } else {
                                        i7 = i5;
                                        iZzh = iZzi;
                                        obj3 = obj6;
                                        unsafe = unsafe2;
                                        i16 = i27;
                                        zzdtVar2 = zzdtVar3;
                                        i10 = i26;
                                        i15 = i96;
                                        i14 = i25;
                                        i97 = i24;
                                        i6 = i4;
                                    }
                                    break;
                                case 2:
                                case 3:
                                    zzdtVar3 = zzdtVar7;
                                    i25 = i100;
                                    i26 = i19 == true ? 1 : 0;
                                    i27 = i13;
                                    unsafe2 = unsafe9;
                                    if (i17 == 0) {
                                        int iZzk = zzdu.zzk(bArr7, iZzi, zzdtVar3);
                                        unsafe2.putLong(obj, j3, zzdtVar3.zzb);
                                        i29 = i24 | i20;
                                        iZzg = iZzk;
                                        unsafe9 = unsafe2;
                                        i95 = i27;
                                        zzdtVar7 = zzdtVar3;
                                        i98 = i26;
                                        i94 = i25;
                                        i91 = 3;
                                        i93 = -1;
                                        i92 = 0;
                                        i97 = i29;
                                    } else {
                                        i7 = i5;
                                        iZzh = iZzi;
                                        obj3 = obj6;
                                        unsafe = unsafe2;
                                        i16 = i27;
                                        zzdtVar2 = zzdtVar3;
                                        i10 = i26;
                                        i15 = i96;
                                        i14 = i25;
                                        i97 = i24;
                                        i6 = i4;
                                    }
                                    break;
                                case 4:
                                case 11:
                                    zzdtVar3 = zzdtVar7;
                                    i25 = i100;
                                    i26 = i19 == true ? 1 : 0;
                                    i27 = i13;
                                    unsafe2 = unsafe9;
                                    if (i17 == 0) {
                                        iZzh2 = zzdu.zzh(bArr7, iZzi, zzdtVar3);
                                        unsafe2.putInt(obj6, j3, zzdtVar3.zza);
                                        i32 = i24 | i20;
                                        i4 = i4;
                                        iZzg = iZzh2;
                                        unsafe9 = unsafe2;
                                        i95 = i27;
                                        zzdtVar7 = zzdtVar3;
                                        i98 = i26;
                                        i96 = i96;
                                        i94 = i25;
                                        i91 = 3;
                                        i93 = -1;
                                        i92 = 0;
                                        i97 = i32;
                                    } else {
                                        i7 = i5;
                                        iZzh = iZzi;
                                        obj3 = obj6;
                                        unsafe = unsafe2;
                                        i16 = i27;
                                        zzdtVar2 = zzdtVar3;
                                        i10 = i26;
                                        i15 = i96;
                                        i14 = i25;
                                        i97 = i24;
                                        i6 = i4;
                                    }
                                    break;
                                case 5:
                                case 14:
                                    i30 = iZzi;
                                    zzdtVar3 = zzdtVar7;
                                    i25 = i100;
                                    i26 = i19 == true ? 1 : 0;
                                    i27 = i13;
                                    unsafe2 = unsafe9;
                                    if (i17 == 1) {
                                        unsafe2.putLong(obj, j3, zzdu.zzn(bArr7, i30));
                                        iZzh2 = i30 + 8;
                                        i32 = i24 | i20;
                                        i4 = i4;
                                        iZzg = iZzh2;
                                        unsafe9 = unsafe2;
                                        i95 = i27;
                                        zzdtVar7 = zzdtVar3;
                                        i98 = i26;
                                        i96 = i96;
                                        i94 = i25;
                                        i91 = 3;
                                        i93 = -1;
                                        i92 = 0;
                                        i97 = i32;
                                    } else {
                                        iZzi = i30;
                                        i7 = i5;
                                        iZzh = iZzi;
                                        obj3 = obj6;
                                        unsafe = unsafe2;
                                        i16 = i27;
                                        zzdtVar2 = zzdtVar3;
                                        i10 = i26;
                                        i15 = i96;
                                        i14 = i25;
                                        i97 = i24;
                                        i6 = i4;
                                    }
                                    break;
                                case 6:
                                case 13:
                                    i31 = iZzi;
                                    zzdtVar3 = zzdtVar7;
                                    i25 = i100;
                                    i26 = i19 == true ? 1 : 0;
                                    i27 = i13;
                                    unsafe2 = unsafe9;
                                    if (i17 == 5) {
                                        unsafe2.putInt(obj6, j3, zzdu.zzb(bArr7, i31));
                                        iZzh2 = i31 + 4;
                                        i32 = i24 | i20;
                                        i4 = i4;
                                        iZzg = iZzh2;
                                        unsafe9 = unsafe2;
                                        i95 = i27;
                                        zzdtVar7 = zzdtVar3;
                                        i98 = i26;
                                        i96 = i96;
                                        i94 = i25;
                                        i91 = 3;
                                        i93 = -1;
                                        i92 = 0;
                                        i97 = i32;
                                    } else {
                                        iZzi = i31;
                                        i7 = i5;
                                        iZzh = iZzi;
                                        obj3 = obj6;
                                        unsafe = unsafe2;
                                        i16 = i27;
                                        zzdtVar2 = zzdtVar3;
                                        i10 = i26;
                                        i15 = i96;
                                        i14 = i25;
                                        i97 = i24;
                                        i6 = i4;
                                    }
                                    break;
                                case 7:
                                    i31 = iZzi;
                                    zzdtVar3 = zzdtVar7;
                                    i25 = i100;
                                    i26 = i19 == true ? 1 : 0;
                                    i27 = i13;
                                    unsafe2 = unsafe9;
                                    if (i17 == 0) {
                                        iZzh2 = zzdu.zzk(bArr7, i31, zzdtVar3);
                                        if (zzdtVar3.zzb != 0) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        zzhj.zzk(obj6, j3, z2);
                                        i32 = i24 | i20;
                                        i4 = i4;
                                        iZzg = iZzh2;
                                        unsafe9 = unsafe2;
                                        i95 = i27;
                                        zzdtVar7 = zzdtVar3;
                                        i98 = i26;
                                        i96 = i96;
                                        i94 = i25;
                                        i91 = 3;
                                        i93 = -1;
                                        i92 = 0;
                                        i97 = i32;
                                    } else {
                                        iZzi = i31;
                                        i7 = i5;
                                        iZzh = iZzi;
                                        obj3 = obj6;
                                        unsafe = unsafe2;
                                        i16 = i27;
                                        zzdtVar2 = zzdtVar3;
                                        i10 = i26;
                                        i15 = i96;
                                        i14 = i25;
                                        i97 = i24;
                                        i6 = i4;
                                    }
                                    break;
                                case 8:
                                    i31 = iZzi;
                                    zzdtVar3 = zzdtVar7;
                                    i25 = i100;
                                    i26 = i19 == true ? 1 : 0;
                                    i27 = i13;
                                    unsafe2 = unsafe9;
                                    if (i17 == 2) {
                                        if ((i18 & DriveFile.MODE_WRITE_ONLY) != 0) {
                                            iZzh2 = zzdu.zzh(bArr7, i31, zzdtVar3);
                                            i34 = zzdtVar3.zza;
                                            if (i34 >= 0) {
                                                throw zzfb.zzc();
                                            }
                                            if (i34 == 0) {
                                                zzdtVar3.zzc = "";
                                            } else {
                                                int i102 = zzhn.zza;
                                                length = bArr7.length;
                                                if ((((length - iZzh2) - i34) | iZzh2 | i34) >= 0) {
                                                    throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(iZzh2), Integer.valueOf(i34)));
                                                }
                                                i35 = iZzh2 + i34;
                                                cArr = new char[i34];
                                                i36 = 0;
                                                while (iZzh2 < i35) {
                                                    b5 = bArr7[iZzh2];
                                                    if (zzhk.zzd(b5)) {
                                                        iZzh2++;
                                                        cArr[i36] = (char) b5;
                                                        i36++;
                                                    } else {
                                                        i37 = 1;
                                                        while (iZzh2 < i35) {
                                                            i38 = iZzh2 + 1;
                                                            b3 = bArr7[iZzh2];
                                                            if (zzhk.zzd(b3)) {
                                                                cArr[i36] = (char) b3;
                                                                i36++;
                                                                iZzh2 = i38;
                                                                while (iZzh2 < i35) {
                                                                    b4 = bArr7[iZzh2];
                                                                    if (zzhk.zzd(b4)) {
                                                                    }
                                                                    iZzh2 += i37;
                                                                    cArr[i36] = (char) b4;
                                                                    i36++;
                                                                    i37 = 1;
                                                                }
                                                            } else {
                                                                if (b3 < -32) {
                                                                    if (i38 < i35) {
                                                                        throw zzfb.zzb();
                                                                    }
                                                                    iZzh2 += 2;
                                                                    i39 = i36 + 1;
                                                                    zzhk.zzc(b3, bArr7[i38], cArr, i36);
                                                                } else if (b3 < -16) {
                                                                    if (i38 < i35 - 1) {
                                                                        throw zzfb.zzb();
                                                                    }
                                                                    int i103 = iZzh2 + 2;
                                                                    iZzh2 += 3;
                                                                    i39 = i36 + 1;
                                                                    zzhk.zzb(b3, bArr7[i38], bArr7[i103], cArr, i36);
                                                                } else {
                                                                    if (i38 < i35 - 2) {
                                                                        throw zzfb.zzb();
                                                                    }
                                                                    byte b6 = bArr7[i38];
                                                                    int i104 = iZzh2 + 3;
                                                                    byte b7 = bArr7[iZzh2 + 2];
                                                                    iZzh2 += 4;
                                                                    zzhk.zza(b3, b6, b7, bArr7[i104], cArr, i36);
                                                                    i36 += 2;
                                                                }
                                                                i36 = i39;
                                                            }
                                                            i37 = 1;
                                                            break;
                                                        }
                                                        zzdtVar3.zzc = new String(cArr, 0, i36);
                                                        iZzh2 = i35;
                                                    }
                                                }
                                                i37 = 1;
                                                while (iZzh2 < i35) {
                                                    i38 = iZzh2 + 1;
                                                    b3 = bArr7[iZzh2];
                                                    if (zzhk.zzd(b3)) {
                                                        cArr[i36] = (char) b3;
                                                        i36++;
                                                        iZzh2 = i38;
                                                        while (iZzh2 < i35) {
                                                            b4 = bArr7[iZzh2];
                                                            if (zzhk.zzd(b4)) {
                                                            }
                                                            iZzh2 += i37;
                                                            cArr[i36] = (char) b4;
                                                            i36++;
                                                            i37 = 1;
                                                        }
                                                    } else {
                                                        if (b3 < -32) {
                                                            if (i38 < i35) {
                                                                throw zzfb.zzb();
                                                            }
                                                            iZzh2 += 2;
                                                            i39 = i36 + 1;
                                                            zzhk.zzc(b3, bArr7[i38], cArr, i36);
                                                        } else if (b3 < -16) {
                                                            if (i38 < i35 - 1) {
                                                                throw zzfb.zzb();
                                                            }
                                                            int i105 = iZzh2 + 2;
                                                            iZzh2 += 3;
                                                            i39 = i36 + 1;
                                                            zzhk.zzb(b3, bArr7[i38], bArr7[i105], cArr, i36);
                                                        } else {
                                                            if (i38 < i35 - 2) {
                                                                throw zzfb.zzb();
                                                            }
                                                            byte b8 = bArr7[i38];
                                                            int i106 = iZzh2 + 3;
                                                            byte b9 = bArr7[iZzh2 + 2];
                                                            iZzh2 += 4;
                                                            zzhk.zza(b3, b8, b9, bArr7[i106], cArr, i36);
                                                            i36 += 2;
                                                        }
                                                        i36 = i39;
                                                    }
                                                    i37 = 1;
                                                    break;
                                                }
                                                zzdtVar3.zzc = new String(cArr, 0, i36);
                                                iZzh2 = i35;
                                            }
                                        } else {
                                            iZzh2 = zzdu.zzh(bArr7, i31, zzdtVar3);
                                            i33 = zzdtVar3.zza;
                                            if (i33 >= 0) {
                                                throw zzfb.zzc();
                                            }
                                            if (i33 == 0) {
                                                zzdtVar3.zzc = "";
                                            } else {
                                                zzdtVar3.zzc = new String(bArr7, iZzh2, i33, zzfa.zzb);
                                                iZzh2 += i33;
                                            }
                                        }
                                        unsafe2.putObject(obj6, j3, zzdtVar3.zzc);
                                        i32 = i24 | i20;
                                        i4 = i4;
                                        iZzg = iZzh2;
                                        unsafe9 = unsafe2;
                                        i95 = i27;
                                        zzdtVar7 = zzdtVar3;
                                        i98 = i26;
                                        i96 = i96;
                                        i94 = i25;
                                        i91 = 3;
                                        i93 = -1;
                                        i92 = 0;
                                        i97 = i32;
                                    } else {
                                        iZzi = i31;
                                        i7 = i5;
                                        iZzh = iZzi;
                                        obj3 = obj6;
                                        unsafe = unsafe2;
                                        i16 = i27;
                                        zzdtVar2 = zzdtVar3;
                                        i10 = i26;
                                        i15 = i96;
                                        i14 = i25;
                                        i97 = i24;
                                        i6 = i4;
                                    }
                                    break;
                                case 9:
                                    zzdtVar3 = zzdtVar7;
                                    i25 = i100;
                                    i26 = i19 == true ? 1 : 0;
                                    i27 = i13;
                                    unsafe2 = unsafe9;
                                    if (i17 == 2) {
                                        Object objZzt = zzgaVar3.zzt(obj6, i27);
                                        i4 = i4;
                                        iZzh2 = zzdu.zzm(objZzt, zzgaVar3.zzr(i27), bArr, iZzi, i4, zzdtVar);
                                        zzgaVar3.zzB(obj6, i27, objZzt);
                                        i32 = i24 | i20;
                                        iZzg = iZzh2;
                                        unsafe9 = unsafe2;
                                        i95 = i27;
                                        zzdtVar7 = zzdtVar3;
                                        i98 = i26;
                                        i96 = i96;
                                        i94 = i25;
                                        i91 = 3;
                                        i93 = -1;
                                        i92 = 0;
                                        i97 = i32;
                                    } else {
                                        i7 = i5;
                                        iZzh = iZzi;
                                        obj3 = obj6;
                                        unsafe = unsafe2;
                                        i16 = i27;
                                        zzdtVar2 = zzdtVar3;
                                        i10 = i26;
                                        i15 = i96;
                                        i14 = i25;
                                        i97 = i24;
                                        i6 = i4;
                                    }
                                    break;
                                case 10:
                                    zzdtVar3 = zzdtVar7;
                                    i25 = i100;
                                    i26 = i19 == true ? 1 : 0;
                                    i27 = i13;
                                    unsafe2 = unsafe9;
                                    if (i17 == 2) {
                                        iZzg = zzdu.zza(bArr7, iZzi, zzdtVar3);
                                        unsafe2.putObject(obj6, j3, zzdtVar3.zzc);
                                        i32 = i24 | i20;
                                        i4 = i4;
                                        unsafe9 = unsafe2;
                                        i95 = i27;
                                        zzdtVar7 = zzdtVar3;
                                        i98 = i26;
                                        i96 = i96;
                                        i94 = i25;
                                        i91 = 3;
                                        i93 = -1;
                                        i92 = 0;
                                        i97 = i32;
                                    } else {
                                        i7 = i5;
                                        iZzh = iZzi;
                                        obj3 = obj6;
                                        unsafe = unsafe2;
                                        i16 = i27;
                                        zzdtVar2 = zzdtVar3;
                                        i10 = i26;
                                        i15 = i96;
                                        i14 = i25;
                                        i97 = i24;
                                        i6 = i4;
                                    }
                                    break;
                                case 12:
                                    zzdtVar3 = zzdtVar7;
                                    i25 = i100;
                                    i26 = i19 == true ? 1 : 0;
                                    i27 = i13;
                                    unsafe2 = unsafe9;
                                    if (i17 == 0) {
                                        iZzg = zzdu.zzh(bArr7, iZzi, zzdtVar3);
                                        i28 = zzdtVar3.zza;
                                        zzey zzeyVarZzq3 = zzgaVar3.zzq(i27);
                                        if ((i18 & Integer.MIN_VALUE) != 0 || zzeyVarZzq3 == null || zzeyVarZzq3.zza()) {
                                            unsafe2.putInt(obj6, j3, i28);
                                            i29 = i24 | i20;
                                            unsafe9 = unsafe2;
                                            i95 = i27;
                                            zzdtVar7 = zzdtVar3;
                                            i98 = i26;
                                            i94 = i25;
                                            i91 = 3;
                                            i93 = -1;
                                            i92 = 0;
                                            i97 = i29;
                                        } else {
                                            zzc(obj).zzh(i26 == true ? 1 : 0, Long.valueOf(i28));
                                            i4 = i4;
                                            i5 = i5;
                                            unsafe9 = unsafe2;
                                            i95 = i27;
                                            zzdtVar7 = zzdtVar3;
                                            i98 = i26 == true ? 1 : 0;
                                            i96 = i96;
                                            i94 = i25;
                                            i97 = i24;
                                            i91 = 3;
                                            i93 = -1;
                                            i92 = 0;
                                        }
                                    } else {
                                        i7 = i5;
                                        iZzh = iZzi;
                                        obj3 = obj6;
                                        unsafe = unsafe2;
                                        i16 = i27;
                                        zzdtVar2 = zzdtVar3;
                                        i10 = i26;
                                        i15 = i96;
                                        i14 = i25;
                                        i97 = i24;
                                        i6 = i4;
                                    }
                                    break;
                                case 15:
                                    zzdtVar3 = zzdtVar7;
                                    i25 = i100;
                                    unsafe3 = unsafe9;
                                    i26 = i19 == true ? 1 : 0;
                                    i27 = i13;
                                    if (i17 == 0) {
                                        iZzg = zzdu.zzh(bArr7, iZzi, zzdtVar3);
                                        unsafe2 = unsafe3;
                                        unsafe2.putInt(obj6, j3, zzej.zzb(zzdtVar3.zza));
                                        i29 = i24 | i20;
                                        unsafe9 = unsafe2;
                                        i95 = i27;
                                        zzdtVar7 = zzdtVar3;
                                        i98 = i26;
                                        i94 = i25;
                                        i91 = 3;
                                        i93 = -1;
                                        i92 = 0;
                                        i97 = i29;
                                    } else {
                                        unsafe2 = unsafe3;
                                        i7 = i5;
                                        iZzh = iZzi;
                                        obj3 = obj6;
                                        unsafe = unsafe2;
                                        i16 = i27;
                                        zzdtVar2 = zzdtVar3;
                                        i10 = i26;
                                        i15 = i96;
                                        i14 = i25;
                                        i97 = i24;
                                        i6 = i4;
                                    }
                                    break;
                                case 16:
                                    unsafe3 = unsafe9;
                                    i26 = i19 == true ? 1 : 0;
                                    i27 = i13;
                                    if (i17 == 0) {
                                        iZzg = zzdu.zzk(bArr7, iZzi, zzdtVar7);
                                        i25 = i100;
                                        unsafe3.putLong(obj, j3, zzej.zzc(zzdtVar7.zzb));
                                        i29 = i24 | i20;
                                        i4 = i4;
                                        i5 = i5;
                                        i95 = i27;
                                        zzdtVar7 = zzdtVar7;
                                        i98 = i26 == true ? 1 : 0;
                                        unsafe9 = unsafe3;
                                        i94 = i25;
                                        i91 = 3;
                                        i93 = -1;
                                        i92 = 0;
                                        i97 = i29;
                                    } else {
                                        zzdtVar3 = zzdtVar7;
                                        i25 = i100;
                                        unsafe2 = unsafe3;
                                        i7 = i5;
                                        iZzh = iZzi;
                                        obj3 = obj6;
                                        unsafe = unsafe2;
                                        i16 = i27;
                                        zzdtVar2 = zzdtVar3;
                                        i10 = i26;
                                        i15 = i96;
                                        i14 = i25;
                                        i97 = i24;
                                        i6 = i4;
                                    }
                                    break;
                                default:
                                    i91 = 3;
                                    if (i17 == 3) {
                                        Object objZzt2 = zzgaVar3.zzt(obj6, i13);
                                        int i107 = i13;
                                        iZzg = zzdu.zzl(objZzt2, zzgaVar3.zzr(i13), bArr, iZzi, i4, (i100 << 3) | 4, zzdtVar);
                                        zzgaVar3.zzB(obj6, i107, objZzt2);
                                        i29 = i24 | i20;
                                        i94 = i100;
                                        i98 = i19 == true ? 1 : 0;
                                        i95 = i107;
                                        i96 = i96;
                                        unsafe9 = unsafe9;
                                        i93 = -1;
                                        i92 = 0;
                                        i4 = i4;
                                        i5 = i5;
                                        i97 = i29;
                                    } else {
                                        zzdtVar3 = zzdtVar7;
                                        i25 = i100;
                                        i26 = i19 == true ? 1 : 0;
                                        i27 = i13;
                                        unsafe2 = unsafe9;
                                        i7 = i5;
                                        iZzh = iZzi;
                                        obj3 = obj6;
                                        unsafe = unsafe2;
                                        i16 = i27;
                                        zzdtVar2 = zzdtVar3;
                                        i10 = i26;
                                        i15 = i96;
                                        i14 = i25;
                                        i97 = i24;
                                        i6 = i4;
                                    }
                                    break;
                            }
                        } else {
                            zzdtVar4 = zzdtVar7;
                            i41 = i13;
                            unsafe4 = unsafe9;
                            i42 = i96;
                            if (iZzn == 27) {
                                i48 = iZzi;
                                zzdtVar2 = zzdtVar4;
                                unsafe5 = unsafe4;
                                if (iZzn <= 49) {
                                    i49 = i100;
                                    j4 = i18;
                                    unsafe6 = zzb;
                                    zzezVarZzd2 = (zzez) unsafe6.getObject(obj6, j3);
                                    if (zzezVarZzd2.zzc()) {
                                        i48 = i48;
                                    } else {
                                        size3 = zzezVarZzd2.size();
                                        if (size3 == 0) {
                                            i86 = 10;
                                        } else {
                                            i86 = size3 + size3;
                                        }
                                        zzezVarZzd2 = zzezVarZzd2.zzd(i86);
                                        unsafe6.putObject(obj6, j3, zzezVarZzd2);
                                    }
                                    zzezVar = zzezVarZzd2;
                                    switch (iZzn) {
                                        case 18:
                                        case C24020c9.f164483J /* 35 */:
                                            bArr2 = bArr;
                                            i50 = i4;
                                            zzdtVar2 = zzdtVar2;
                                            i16 = i41;
                                            i51 = i49;
                                            i15 = i42;
                                            i52 = i48;
                                            unsafe = unsafe5;
                                            i53 = i19 == true ? 1 : 0;
                                            this = zzgaVar3;
                                            if (i17 == 2) {
                                                zzekVar2 = (zzek) zzezVar;
                                                iZzh = zzdu.zzh(bArr2, i52, zzdtVar2);
                                                i54 = zzdtVar2.zza + iZzh;
                                                while (iZzh < i54) {
                                                    zzekVar2.zze(Double.longBitsToDouble(zzdu.zzn(bArr2, iZzh)));
                                                    iZzh += 8;
                                                }
                                                if (iZzh != i54) {
                                                    throw zzfb.zzf();
                                                }
                                            } else if (i17 == 1) {
                                                zzekVar = (zzek) zzezVar;
                                                zzekVar.zze(Double.longBitsToDouble(zzdu.zzn(bArr2, i52)));
                                                iZzh = i52 + 8;
                                                while (iZzh < i50) {
                                                    iZzh3 = zzdu.zzh(bArr2, iZzh, zzdtVar2);
                                                    if (i53 == zzdtVar2.zza) {
                                                        zzekVar.zze(Double.longBitsToDouble(zzdu.zzn(bArr2, iZzh3)));
                                                        iZzh = iZzh3 + 8;
                                                    }
                                                }
                                            } else {
                                                iZzh = i52;
                                            }
                                            if (iZzh != i52) {
                                                unsafe9 = unsafe;
                                                i5 = i5;
                                                bArr7 = bArr2;
                                                zzgaVar3 = this;
                                                i4 = i50;
                                                i98 = i53;
                                                i94 = i51;
                                                i96 = i15;
                                                i95 = i16;
                                                i91 = 3;
                                                i93 = -1;
                                                i92 = 0;
                                                iZzg = iZzh;
                                                zzdtVar7 = zzdtVar2;
                                                obj6 = obj;
                                            } else {
                                                obj3 = obj;
                                                i7 = i5;
                                                i6 = i50;
                                                i10 = i53;
                                                i14 = i51;
                                            }
                                            break;
                                        case 19:
                                        case 36:
                                            bArr2 = bArr;
                                            i50 = i4;
                                            zzdtVar2 = zzdtVar2;
                                            i16 = i41;
                                            i51 = i49;
                                            i15 = i42;
                                            i52 = i48;
                                            unsafe = unsafe5;
                                            i53 = i19 == true ? 1 : 0;
                                            this = zzgaVar3;
                                            if (i17 == 2) {
                                                zzerVar2 = (zzer) zzezVar;
                                                iZzh = zzdu.zzh(bArr2, i52, zzdtVar2);
                                                i55 = zzdtVar2.zza + iZzh;
                                                while (iZzh < i55) {
                                                    zzerVar2.zze(Float.intBitsToFloat(zzdu.zzb(bArr2, iZzh)));
                                                    iZzh += 4;
                                                }
                                                if (iZzh != i55) {
                                                    throw zzfb.zzf();
                                                }
                                            } else if (i17 == 5) {
                                                zzerVar = (zzer) zzezVar;
                                                zzerVar.zze(Float.intBitsToFloat(zzdu.zzb(bArr2, i52)));
                                                iZzh = i52 + 4;
                                                while (iZzh < i50) {
                                                    iZzh4 = zzdu.zzh(bArr2, iZzh, zzdtVar2);
                                                    if (i53 == zzdtVar2.zza) {
                                                        zzerVar.zze(Float.intBitsToFloat(zzdu.zzb(bArr2, iZzh4)));
                                                        iZzh = iZzh4 + 4;
                                                    }
                                                }
                                            } else {
                                                iZzh = i52;
                                            }
                                            if (iZzh != i52) {
                                                unsafe9 = unsafe;
                                                i5 = i5;
                                                bArr7 = bArr2;
                                                zzgaVar3 = this;
                                                i4 = i50;
                                                i98 = i53;
                                                i94 = i51;
                                                i96 = i15;
                                                i95 = i16;
                                                i91 = 3;
                                                i93 = -1;
                                                i92 = 0;
                                                iZzg = iZzh;
                                                zzdtVar7 = zzdtVar2;
                                                obj6 = obj;
                                            } else {
                                                obj3 = obj;
                                                i7 = i5;
                                                i6 = i50;
                                                i10 = i53;
                                                i14 = i51;
                                            }
                                            break;
                                        case 20:
                                        case 21:
                                        case 37:
                                        case C24020c9.f164484K /* 38 */:
                                            bArr2 = bArr;
                                            i50 = i4;
                                            zzdtVar2 = zzdtVar2;
                                            i16 = i41;
                                            i51 = i49;
                                            i15 = i42;
                                            i52 = i48;
                                            unsafe = unsafe5;
                                            i53 = i19 == true ? 1 : 0;
                                            this = zzgaVar3;
                                            if (i17 == 2) {
                                                zzfmVar2 = (zzfm) zzezVar;
                                                iZzh = zzdu.zzh(bArr2, i52, zzdtVar2);
                                                i56 = zzdtVar2.zza + iZzh;
                                                while (iZzh < i56) {
                                                    iZzh = zzdu.zzk(bArr2, iZzh, zzdtVar2);
                                                    zzfmVar2.zze(zzdtVar2.zzb);
                                                }
                                                if (iZzh != i56) {
                                                    throw zzfb.zzf();
                                                }
                                            } else if (i17 == 0) {
                                                zzfmVar = (zzfm) zzezVar;
                                                iZzh = zzdu.zzk(bArr2, i52, zzdtVar2);
                                                zzfmVar.zze(zzdtVar2.zzb);
                                                while (iZzh < i50) {
                                                    iZzh5 = zzdu.zzh(bArr2, iZzh, zzdtVar2);
                                                    if (i53 == zzdtVar2.zza) {
                                                        iZzh = zzdu.zzk(bArr2, iZzh5, zzdtVar2);
                                                        zzfmVar.zze(zzdtVar2.zzb);
                                                    }
                                                }
                                            } else {
                                                iZzh = i52;
                                            }
                                            if (iZzh != i52) {
                                                unsafe9 = unsafe;
                                                i5 = i5;
                                                bArr7 = bArr2;
                                                zzgaVar3 = this;
                                                i4 = i50;
                                                i98 = i53;
                                                i94 = i51;
                                                i96 = i15;
                                                i95 = i16;
                                                i91 = 3;
                                                i93 = -1;
                                                i92 = 0;
                                                iZzg = iZzh;
                                                zzdtVar7 = zzdtVar2;
                                                obj6 = obj;
                                            } else {
                                                obj3 = obj;
                                                i7 = i5;
                                                i6 = i50;
                                                i10 = i53;
                                                i14 = i51;
                                            }
                                            break;
                                        case 22:
                                        case 29:
                                        case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                                        case 43:
                                            bArr3 = bArr;
                                            i57 = i4;
                                            zzgaVar = zzgaVar3;
                                            i58 = i19 == true ? 1 : 0;
                                            zzdtVar2 = zzdtVar2;
                                            i16 = i41;
                                            i51 = i49;
                                            i15 = i42;
                                            i52 = i48;
                                            unsafe = unsafe5;
                                            if (i17 == 2) {
                                                iZzf = zzdu.zzf(bArr3, i52, zzezVar, zzdtVar2);
                                                i53 = i58;
                                                bArr2 = bArr3;
                                                this = zzgaVar;
                                                iZzh = iZzf;
                                                i50 = i57;
                                            } else if (i17 == 0) {
                                                i53 = i58 == true ? 1 : 0;
                                                i50 = i57;
                                                iZzh = zzdu.zzj(i58 == true ? 1 : 0, bArr, i52, i4, zzezVar, zzdtVar);
                                                bArr2 = bArr3;
                                                this = zzgaVar;
                                            } else {
                                                i53 = i58 == true ? 1 : 0;
                                                i50 = i57;
                                                bArr2 = bArr3;
                                                this = zzgaVar;
                                                iZzh = i52;
                                            }
                                            if (iZzh != i52) {
                                                unsafe9 = unsafe;
                                                i5 = i5;
                                                bArr7 = bArr2;
                                                zzgaVar3 = this;
                                                i4 = i50;
                                                i98 = i53;
                                                i94 = i51;
                                                i96 = i15;
                                                i95 = i16;
                                                i91 = 3;
                                                i93 = -1;
                                                i92 = 0;
                                                iZzg = iZzh;
                                                zzdtVar7 = zzdtVar2;
                                                obj6 = obj;
                                            } else {
                                                obj3 = obj;
                                                i7 = i5;
                                                i6 = i50;
                                                i10 = i53;
                                                i14 = i51;
                                            }
                                            break;
                                        case 23:
                                        case 32:
                                        case 40:
                                        case 46:
                                            bArr3 = bArr;
                                            i57 = i4;
                                            zzgaVar = zzgaVar3;
                                            i58 = i19 == true ? 1 : 0;
                                            zzdtVar2 = zzdtVar2;
                                            i16 = i41;
                                            i51 = i49;
                                            i15 = i42;
                                            i52 = i48;
                                            unsafe = unsafe5;
                                            if (i17 == 2) {
                                                if (i17 == 1) {
                                                    zzfmVar3 = (zzfm) zzezVar;
                                                    zzfmVar3.zze(zzdu.zzn(bArr3, i52));
                                                    iZzf = i52 + 8;
                                                    while (iZzf < i57) {
                                                        iZzh6 = zzdu.zzh(bArr3, iZzf, zzdtVar2);
                                                        if (i58 == zzdtVar2.zza) {
                                                            i53 = i58;
                                                            bArr2 = bArr3;
                                                            this = zzgaVar;
                                                            iZzh = iZzf;
                                                            i50 = i57;
                                                            if (iZzh != i52) {
                                                                unsafe9 = unsafe;
                                                                i5 = i5;
                                                                bArr7 = bArr2;
                                                                zzgaVar3 = this;
                                                                i4 = i50;
                                                                i98 = i53;
                                                                i94 = i51;
                                                                i96 = i15;
                                                                i95 = i16;
                                                                i91 = 3;
                                                                i93 = -1;
                                                                i92 = 0;
                                                                iZzg = iZzh;
                                                                zzdtVar7 = zzdtVar2;
                                                                obj6 = obj;
                                                            } else {
                                                                obj3 = obj;
                                                                i7 = i5;
                                                                i6 = i50;
                                                                i10 = i53;
                                                                i14 = i51;
                                                            }
                                                        } else {
                                                            zzfmVar3.zze(zzdu.zzn(bArr3, iZzh6));
                                                            iZzf = iZzh6 + 8;
                                                        }
                                                        break;
                                                    }
                                                    i53 = i58;
                                                    bArr2 = bArr3;
                                                    this = zzgaVar;
                                                    iZzh = iZzf;
                                                    i50 = i57;
                                                    if (iZzh != i52) {
                                                        unsafe9 = unsafe;
                                                        i5 = i5;
                                                        bArr7 = bArr2;
                                                        zzgaVar3 = this;
                                                        i4 = i50;
                                                        i98 = i53;
                                                        i94 = i51;
                                                        i96 = i15;
                                                        i95 = i16;
                                                        i91 = 3;
                                                        i93 = -1;
                                                        i92 = 0;
                                                        iZzg = iZzh;
                                                        zzdtVar7 = zzdtVar2;
                                                        obj6 = obj;
                                                    } else {
                                                        obj3 = obj;
                                                        i7 = i5;
                                                        i6 = i50;
                                                        i10 = i53;
                                                        i14 = i51;
                                                    }
                                                }
                                                i53 = i58;
                                                i50 = i57;
                                                bArr2 = bArr3;
                                                this = zzgaVar;
                                                iZzh = i52;
                                                if (iZzh != i52) {
                                                    unsafe9 = unsafe;
                                                    i5 = i5;
                                                    bArr7 = bArr2;
                                                    zzgaVar3 = this;
                                                    i4 = i50;
                                                    i98 = i53;
                                                    i94 = i51;
                                                    i96 = i15;
                                                    i95 = i16;
                                                    i91 = 3;
                                                    i93 = -1;
                                                    i92 = 0;
                                                    iZzg = iZzh;
                                                    zzdtVar7 = zzdtVar2;
                                                    obj6 = obj;
                                                } else {
                                                    obj3 = obj;
                                                    i7 = i5;
                                                    i6 = i50;
                                                    i10 = i53;
                                                    i14 = i51;
                                                }
                                                break;
                                            } else {
                                                zzfmVar4 = (zzfm) zzezVar;
                                                iZzh = zzdu.zzh(bArr3, i52, zzdtVar2);
                                                i59 = zzdtVar2.zza + iZzh;
                                                while (iZzh < i59) {
                                                    zzfmVar4.zze(zzdu.zzn(bArr3, iZzh));
                                                    iZzh += 8;
                                                }
                                                if (iZzh != i59) {
                                                    throw zzfb.zzf();
                                                }
                                                i53 = i58;
                                                i50 = i57;
                                                bArr2 = bArr3;
                                                this = zzgaVar;
                                                if (iZzh != i52) {
                                                    unsafe9 = unsafe;
                                                    i5 = i5;
                                                    bArr7 = bArr2;
                                                    zzgaVar3 = this;
                                                    i4 = i50;
                                                    i98 = i53;
                                                    i94 = i51;
                                                    i96 = i15;
                                                    i95 = i16;
                                                    i91 = 3;
                                                    i93 = -1;
                                                    i92 = 0;
                                                    iZzg = iZzh;
                                                    zzdtVar7 = zzdtVar2;
                                                    obj6 = obj;
                                                } else {
                                                    obj3 = obj;
                                                    i7 = i5;
                                                    i6 = i50;
                                                    i10 = i53;
                                                    i14 = i51;
                                                }
                                            }
                                            break;
                                        case 24:
                                        case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                                        case 41:
                                        case 45:
                                            bArr3 = bArr;
                                            i57 = i4;
                                            zzgaVar = zzgaVar3;
                                            i58 = i19 == true ? 1 : 0;
                                            zzdtVar2 = zzdtVar2;
                                            i16 = i41;
                                            i51 = i49;
                                            i15 = i42;
                                            i52 = i48;
                                            unsafe = unsafe5;
                                            if (i17 == 2) {
                                                if (i17 == 5) {
                                                    zzewVar = (zzew) zzezVar;
                                                    zzewVar.zze(zzdu.zzb(bArr3, i52));
                                                    iZzh = i52 + 4;
                                                    while (iZzh < i57) {
                                                        iZzh7 = zzdu.zzh(bArr3, iZzh, zzdtVar2);
                                                        if (i58 == zzdtVar2.zza) {
                                                            zzewVar.zze(zzdu.zzb(bArr3, iZzh7));
                                                            iZzh = iZzh7 + 4;
                                                        }
                                                    }
                                                }
                                                i53 = i58;
                                                i50 = i57;
                                                bArr2 = bArr3;
                                                this = zzgaVar;
                                                iZzh = i52;
                                                if (iZzh != i52) {
                                                    unsafe9 = unsafe;
                                                    i5 = i5;
                                                    bArr7 = bArr2;
                                                    zzgaVar3 = this;
                                                    i4 = i50;
                                                    i98 = i53;
                                                    i94 = i51;
                                                    i96 = i15;
                                                    i95 = i16;
                                                    i91 = 3;
                                                    i93 = -1;
                                                    i92 = 0;
                                                    iZzg = iZzh;
                                                    zzdtVar7 = zzdtVar2;
                                                    obj6 = obj;
                                                } else {
                                                    obj3 = obj;
                                                    i7 = i5;
                                                    i6 = i50;
                                                    i10 = i53;
                                                    i14 = i51;
                                                }
                                            } else {
                                                zzewVar2 = (zzew) zzezVar;
                                                iZzh = zzdu.zzh(bArr3, i52, zzdtVar2);
                                                i60 = zzdtVar2.zza + iZzh;
                                                while (iZzh < i60) {
                                                    zzewVar2.zze(zzdu.zzb(bArr3, iZzh));
                                                    iZzh += 4;
                                                }
                                                if (iZzh != i60) {
                                                    throw zzfb.zzf();
                                                }
                                            }
                                            i53 = i58;
                                            i50 = i57;
                                            bArr2 = bArr3;
                                            this = zzgaVar;
                                            if (iZzh != i52) {
                                                unsafe9 = unsafe;
                                                i5 = i5;
                                                bArr7 = bArr2;
                                                zzgaVar3 = this;
                                                i4 = i50;
                                                i98 = i53;
                                                i94 = i51;
                                                i96 = i15;
                                                i95 = i16;
                                                i91 = 3;
                                                i93 = -1;
                                                i92 = 0;
                                                iZzg = iZzh;
                                                zzdtVar7 = zzdtVar2;
                                                obj6 = obj;
                                            } else {
                                                obj3 = obj;
                                                i7 = i5;
                                                i6 = i50;
                                                i10 = i53;
                                                i14 = i51;
                                            }
                                            break;
                                        case 25:
                                        case 42:
                                            bArr3 = bArr;
                                            i57 = i4;
                                            zzgaVar = zzgaVar3;
                                            i58 = i19 == true ? 1 : 0;
                                            zzdtVar2 = zzdtVar2;
                                            i16 = i41;
                                            i51 = i49;
                                            i15 = i42;
                                            i52 = i48;
                                            unsafe = unsafe5;
                                            if (i17 == 2) {
                                                if (i17 == 0) {
                                                    zzdvVar = (zzdv) zzezVar;
                                                    iZzh = zzdu.zzk(bArr3, i52, zzdtVar2);
                                                    if (zzdtVar2.zzb != 0) {
                                                        z3 = true;
                                                    } else {
                                                        z3 = false;
                                                    }
                                                    zzdvVar.zze(z3);
                                                    while (iZzh < i57) {
                                                        iZzh8 = zzdu.zzh(bArr3, iZzh, zzdtVar2);
                                                        if (i58 == zzdtVar2.zza) {
                                                            iZzh = zzdu.zzk(bArr3, iZzh8, zzdtVar2);
                                                            if (zzdtVar2.zzb != 0) {
                                                                z4 = true;
                                                            } else {
                                                                z4 = false;
                                                            }
                                                            zzdvVar.zze(z4);
                                                        }
                                                    }
                                                }
                                                i53 = i58;
                                                i50 = i57;
                                                bArr2 = bArr3;
                                                this = zzgaVar;
                                                iZzh = i52;
                                                if (iZzh != i52) {
                                                    unsafe9 = unsafe;
                                                    i5 = i5;
                                                    bArr7 = bArr2;
                                                    zzgaVar3 = this;
                                                    i4 = i50;
                                                    i98 = i53;
                                                    i94 = i51;
                                                    i96 = i15;
                                                    i95 = i16;
                                                    i91 = 3;
                                                    i93 = -1;
                                                    i92 = 0;
                                                    iZzg = iZzh;
                                                    zzdtVar7 = zzdtVar2;
                                                    obj6 = obj;
                                                } else {
                                                    obj3 = obj;
                                                    i7 = i5;
                                                    i6 = i50;
                                                    i10 = i53;
                                                    i14 = i51;
                                                }
                                            } else {
                                                zzdvVar2 = (zzdv) zzezVar;
                                                iZzh = zzdu.zzh(bArr3, i52, zzdtVar2);
                                                i61 = zzdtVar2.zza + iZzh;
                                                while (iZzh < i61) {
                                                    iZzh = zzdu.zzk(bArr3, iZzh, zzdtVar2);
                                                    if (zzdtVar2.zzb != 0) {
                                                        z5 = true;
                                                    } else {
                                                        z5 = false;
                                                    }
                                                    zzdvVar2.zze(z5);
                                                }
                                                if (iZzh != i61) {
                                                    throw zzfb.zzf();
                                                }
                                            }
                                            i53 = i58;
                                            i50 = i57;
                                            bArr2 = bArr3;
                                            this = zzgaVar;
                                            if (iZzh != i52) {
                                                unsafe9 = unsafe;
                                                i5 = i5;
                                                bArr7 = bArr2;
                                                zzgaVar3 = this;
                                                i4 = i50;
                                                i98 = i53;
                                                i94 = i51;
                                                i96 = i15;
                                                i95 = i16;
                                                i91 = 3;
                                                i93 = -1;
                                                i92 = 0;
                                                iZzg = iZzh;
                                                zzdtVar7 = zzdtVar2;
                                                obj6 = obj;
                                            } else {
                                                obj3 = obj;
                                                i7 = i5;
                                                i6 = i50;
                                                i10 = i53;
                                                i14 = i51;
                                            }
                                            break;
                                        case 26:
                                            bArr3 = bArr;
                                            i57 = i4;
                                            zzgaVar = zzgaVar3;
                                            i58 = i19 == true ? 1 : 0;
                                            zzdtVar2 = zzdtVar2;
                                            i16 = i41;
                                            i51 = i49;
                                            i15 = i42;
                                            i52 = i48;
                                            unsafe = unsafe5;
                                            if (i17 == 2) {
                                                if ((536870912 & j4) == 0) {
                                                    iZzf = zzdu.zzh(bArr3, i52, zzdtVar2);
                                                    i66 = zzdtVar2.zza;
                                                    if (i66 >= 0) {
                                                        throw zzfb.zzc();
                                                    }
                                                    if (i66 == 0) {
                                                        zzezVar.add("");
                                                    } else {
                                                        zzezVar.add(new String(bArr3, iZzf, i66, zzfa.zzb));
                                                        iZzf += i66;
                                                    }
                                                    while (iZzf < i57) {
                                                        iZzh10 = zzdu.zzh(bArr3, iZzf, zzdtVar2);
                                                        if (i58 == zzdtVar2.zza) {
                                                            iZzf = zzdu.zzh(bArr3, iZzh10, zzdtVar2);
                                                            i67 = zzdtVar2.zza;
                                                            if (i67 >= 0) {
                                                                throw zzfb.zzc();
                                                            }
                                                            if (i67 == 0) {
                                                                zzezVar.add("");
                                                            } else {
                                                                zzezVar.add(new String(bArr3, iZzf, i67, zzfa.zzb));
                                                                iZzf += i67;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    iZzf = zzdu.zzh(bArr3, i52, zzdtVar2);
                                                    i62 = zzdtVar2.zza;
                                                    if (i62 >= 0) {
                                                        throw zzfb.zzc();
                                                    }
                                                    if (i62 == 0) {
                                                        zzezVar.add("");
                                                    } else {
                                                        i63 = iZzf + i62;
                                                        if (zzhn.zzc(bArr3, iZzf, i63)) {
                                                            throw zzfb.zzb();
                                                        }
                                                        zzezVar.add(new String(bArr3, iZzf, i62, zzfa.zzb));
                                                        iZzf = i63;
                                                    }
                                                    while (iZzf < i57) {
                                                        iZzh9 = zzdu.zzh(bArr3, iZzf, zzdtVar2);
                                                        if (i58 == zzdtVar2.zza) {
                                                            iZzf = zzdu.zzh(bArr3, iZzh9, zzdtVar2);
                                                            i64 = zzdtVar2.zza;
                                                            if (i64 >= 0) {
                                                                throw zzfb.zzc();
                                                            }
                                                            if (i64 == 0) {
                                                                zzezVar.add("");
                                                            } else {
                                                                i65 = iZzf + i64;
                                                                if (zzhn.zzc(bArr3, iZzf, i65)) {
                                                                    throw zzfb.zzb();
                                                                }
                                                                zzezVar.add(new String(bArr3, iZzf, i64, zzfa.zzb));
                                                                iZzf = i65;
                                                            }
                                                        }
                                                    }
                                                }
                                                i53 = i58;
                                                bArr2 = bArr3;
                                                this = zzgaVar;
                                                iZzh = iZzf;
                                                i50 = i57;
                                                if (iZzh != i52) {
                                                    unsafe9 = unsafe;
                                                    i5 = i5;
                                                    bArr7 = bArr2;
                                                    zzgaVar3 = this;
                                                    i4 = i50;
                                                    i98 = i53;
                                                    i94 = i51;
                                                    i96 = i15;
                                                    i95 = i16;
                                                    i91 = 3;
                                                    i93 = -1;
                                                    i92 = 0;
                                                    iZzg = iZzh;
                                                    zzdtVar7 = zzdtVar2;
                                                    obj6 = obj;
                                                } else {
                                                    obj3 = obj;
                                                    i7 = i5;
                                                    i6 = i50;
                                                    i10 = i53;
                                                    i14 = i51;
                                                }
                                            }
                                            i53 = i58;
                                            i50 = i57;
                                            bArr2 = bArr3;
                                            this = zzgaVar;
                                            iZzh = i52;
                                            if (iZzh != i52) {
                                                unsafe9 = unsafe;
                                                i5 = i5;
                                                bArr7 = bArr2;
                                                zzgaVar3 = this;
                                                i4 = i50;
                                                i98 = i53;
                                                i94 = i51;
                                                i96 = i15;
                                                i95 = i16;
                                                i91 = 3;
                                                i93 = -1;
                                                i92 = 0;
                                                iZzg = iZzh;
                                                zzdtVar7 = zzdtVar2;
                                                obj6 = obj;
                                            } else {
                                                obj3 = obj;
                                                i7 = i5;
                                                i6 = i50;
                                                i10 = i53;
                                                i14 = i51;
                                            }
                                            break;
                                        case 27:
                                            bArr4 = bArr;
                                            i68 = i4;
                                            i69 = i19 == true ? 1 : 0;
                                            i15 = i42;
                                            i52 = i48;
                                            unsafe = unsafe5;
                                            if (i17 == 2) {
                                                zzgaVar = this;
                                                bArr3 = bArr4;
                                                i57 = i68;
                                                zzdtVar2 = zzdtVar2;
                                                i16 = i41;
                                                iZzf = zzdu.zze(zzgaVar.zzr(i41), i69 == true ? 1 : 0, bArr, i52, i4, zzezVar, zzdtVar);
                                                i53 = i69 == true ? 1 : 0;
                                                i51 = i49;
                                                bArr2 = bArr3;
                                                this = zzgaVar;
                                                iZzh = iZzf;
                                                i50 = i57;
                                                if (iZzh != i52) {
                                                    unsafe9 = unsafe;
                                                    i5 = i5;
                                                    bArr7 = bArr2;
                                                    zzgaVar3 = this;
                                                    i4 = i50;
                                                    i98 = i53;
                                                    i94 = i51;
                                                    i96 = i15;
                                                    i95 = i16;
                                                    i91 = 3;
                                                    i93 = -1;
                                                    i92 = 0;
                                                    iZzg = iZzh;
                                                    zzdtVar7 = zzdtVar2;
                                                    obj6 = obj;
                                                } else {
                                                    obj3 = obj;
                                                    i7 = i5;
                                                    i6 = i50;
                                                    i10 = i53;
                                                    i14 = i51;
                                                }
                                            } else {
                                                i16 = i41;
                                                i51 = i49;
                                                bArr2 = bArr4;
                                                i50 = i68;
                                                i53 = i69;
                                                iZzh = i52;
                                                if (iZzh != i52) {
                                                    unsafe9 = unsafe;
                                                    i5 = i5;
                                                    bArr7 = bArr2;
                                                    zzgaVar3 = this;
                                                    i4 = i50;
                                                    i98 = i53;
                                                    i94 = i51;
                                                    i96 = i15;
                                                    i95 = i16;
                                                    i91 = 3;
                                                    i93 = -1;
                                                    i92 = 0;
                                                    iZzg = iZzh;
                                                    zzdtVar7 = zzdtVar2;
                                                    obj6 = obj;
                                                } else {
                                                    obj3 = obj;
                                                    i7 = i5;
                                                    i6 = i50;
                                                    i10 = i53;
                                                    i14 = i51;
                                                }
                                            }
                                            break;
                                        case Service.MONITORING_FIELD_NUMBER /* 28 */:
                                            bArr4 = bArr;
                                            i68 = i4;
                                            i69 = i19 == true ? 1 : 0;
                                            i15 = i42;
                                            i52 = i48;
                                            unsafe = unsafe5;
                                            if (i17 == 2) {
                                                iZzh11 = zzdu.zzh(bArr4, i52, zzdtVar2);
                                                i70 = zzdtVar2.zza;
                                                if (i70 >= 0) {
                                                    throw zzfb.zzc();
                                                }
                                                if (i70 <= bArr4.length - iZzh11) {
                                                    throw zzfb.zzf();
                                                }
                                                if (i70 == 0) {
                                                    zzezVar.add(zzef.zzb);
                                                } else {
                                                    zzezVar.add(zzef.zzk(bArr4, iZzh11, i70));
                                                    iZzh11 += i70;
                                                }
                                                while (iZzh11 < i68) {
                                                    iZzh12 = zzdu.zzh(bArr4, iZzh11, zzdtVar2);
                                                    if (i69 == zzdtVar2.zza) {
                                                        this = this;
                                                        iZzh = iZzh11;
                                                        i16 = i41;
                                                        zzdtVar2 = zzdtVar2;
                                                        i51 = i49;
                                                        bArr2 = bArr4;
                                                        i50 = i68;
                                                        i53 = i69 == true ? 1 : 0;
                                                        if (iZzh != i52) {
                                                            unsafe9 = unsafe;
                                                            i5 = i5;
                                                            bArr7 = bArr2;
                                                            zzgaVar3 = this;
                                                            i4 = i50;
                                                            i98 = i53;
                                                            i94 = i51;
                                                            i96 = i15;
                                                            i95 = i16;
                                                            i91 = 3;
                                                            i93 = -1;
                                                            i92 = 0;
                                                            iZzg = iZzh;
                                                            zzdtVar7 = zzdtVar2;
                                                            obj6 = obj;
                                                        } else {
                                                            obj3 = obj;
                                                            i7 = i5;
                                                            i6 = i50;
                                                            i10 = i53;
                                                            i14 = i51;
                                                        }
                                                        break;
                                                    } else {
                                                        iZzh11 = zzdu.zzh(bArr4, iZzh12, zzdtVar2);
                                                        i71 = zzdtVar2.zza;
                                                        if (i71 >= 0) {
                                                            throw zzfb.zzc();
                                                        }
                                                        if (i71 <= bArr4.length - iZzh11) {
                                                            throw zzfb.zzf();
                                                        }
                                                        if (i71 == 0) {
                                                            zzezVar.add(zzef.zzb);
                                                        } else {
                                                            zzezVar.add(zzef.zzk(bArr4, iZzh11, i71));
                                                            iZzh11 += i71;
                                                        }
                                                    }
                                                }
                                                this = this;
                                                iZzh = iZzh11;
                                                i16 = i41;
                                                zzdtVar2 = zzdtVar2;
                                                i51 = i49;
                                                bArr2 = bArr4;
                                                i50 = i68;
                                                i53 = i69 == true ? 1 : 0;
                                                if (iZzh != i52) {
                                                    unsafe9 = unsafe;
                                                    i5 = i5;
                                                    bArr7 = bArr2;
                                                    zzgaVar3 = this;
                                                    i4 = i50;
                                                    i98 = i53;
                                                    i94 = i51;
                                                    i96 = i15;
                                                    i95 = i16;
                                                    i91 = 3;
                                                    i93 = -1;
                                                    i92 = 0;
                                                    iZzg = iZzh;
                                                    zzdtVar7 = zzdtVar2;
                                                    obj6 = obj;
                                                } else {
                                                    obj3 = obj;
                                                    i7 = i5;
                                                    i6 = i50;
                                                    i10 = i53;
                                                    i14 = i51;
                                                }
                                            } else {
                                                i16 = i41;
                                                i51 = i49;
                                                bArr2 = bArr4;
                                                i50 = i68;
                                                i53 = i69;
                                                iZzh = i52;
                                                if (iZzh != i52) {
                                                    unsafe9 = unsafe;
                                                    i5 = i5;
                                                    bArr7 = bArr2;
                                                    zzgaVar3 = this;
                                                    i4 = i50;
                                                    i98 = i53;
                                                    i94 = i51;
                                                    i96 = i15;
                                                    i95 = i16;
                                                    i91 = 3;
                                                    i93 = -1;
                                                    i92 = 0;
                                                    iZzg = iZzh;
                                                    zzdtVar7 = zzdtVar2;
                                                    obj6 = obj;
                                                } else {
                                                    obj3 = obj;
                                                    i7 = i5;
                                                    i6 = i50;
                                                    i10 = i53;
                                                    i14 = i51;
                                                }
                                            }
                                            break;
                                        case 30:
                                        case 44:
                                            bArr5 = bArr;
                                            i72 = i4;
                                            i73 = i19 == true ? 1 : 0;
                                            i15 = i42;
                                            i52 = i48;
                                            unsafe = unsafe5;
                                            i74 = i41;
                                            if (i17 == 2) {
                                                iZzj = zzdu.zzf(bArr5, i52, zzezVar, zzdtVar2);
                                            } else if (i17 == 0) {
                                                this = this;
                                                bArr2 = bArr5;
                                                i50 = i72;
                                                i16 = i74;
                                                zzdtVar2 = zzdtVar2;
                                                i51 = i49;
                                                i53 = i73;
                                                iZzh = i52;
                                                if (iZzh != i52) {
                                                    unsafe9 = unsafe;
                                                    i5 = i5;
                                                    bArr7 = bArr2;
                                                    zzgaVar3 = this;
                                                    i4 = i50;
                                                    i98 = i53;
                                                    i94 = i51;
                                                    i96 = i15;
                                                    i95 = i16;
                                                    i91 = 3;
                                                    i93 = -1;
                                                    i92 = 0;
                                                    iZzg = iZzh;
                                                    zzdtVar7 = zzdtVar2;
                                                    obj6 = obj;
                                                } else {
                                                    obj3 = obj;
                                                    i7 = i5;
                                                    i6 = i50;
                                                    i10 = i53;
                                                    i14 = i51;
                                                }
                                            } else {
                                                iZzj = zzdu.zzj(i73 == true ? 1 : 0, bArr, i52, i4, zzezVar, zzdtVar);
                                            }
                                            zzeyVarZzq = zzgaVar3.zzq(i74);
                                            zzgzVar = zzgaVar3.zzl;
                                            int i108 = zzgk.zza;
                                            if (zzeyVarZzq != null) {
                                                i75 = iZzj;
                                                i76 = i49;
                                            } else if (zzezVar instanceof RandomAccess) {
                                                size2 = zzezVar.size();
                                                objZzc2 = null;
                                                i77 = 0;
                                                i78 = 0;
                                                while (i77 < size2) {
                                                    int i109 = iZzj;
                                                    num = (Integer) zzezVar.get(i77);
                                                    iIntValue2 = num.intValue();
                                                    if (zzeyVarZzq.zza()) {
                                                        if (i77 != i78) {
                                                            zzezVar.set(i78, num);
                                                        }
                                                        i78++;
                                                        i79 = i49;
                                                    } else {
                                                        i79 = i49;
                                                        objZzc2 = zzgk.zzc(obj6, i79, iIntValue2, objZzc2, zzgzVar);
                                                    }
                                                    i77++;
                                                    i49 = i79;
                                                    iZzj = i109;
                                                }
                                                i75 = iZzj;
                                                i76 = i49;
                                                if (i78 != size2) {
                                                    zzezVar.subList(i78, size2).clear();
                                                }
                                            } else {
                                                i75 = iZzj;
                                                i76 = i49;
                                                it = zzezVar.iterator();
                                                objZzc = null;
                                                while (it.hasNext()) {
                                                    iIntValue = ((Integer) it.next()).intValue();
                                                    if (!zzeyVarZzq.zza()) {
                                                        objZzc = zzgk.zzc(obj6, i76, iIntValue, objZzc, zzgzVar);
                                                        it.remove();
                                                    }
                                                }
                                            }
                                            this = this;
                                            iZzh = i75;
                                            i51 = i76;
                                            bArr2 = bArr5;
                                            i50 = i72;
                                            i16 = i74;
                                            i53 = i73;
                                            if (iZzh != i52) {
                                                unsafe9 = unsafe;
                                                i5 = i5;
                                                bArr7 = bArr2;
                                                zzgaVar3 = this;
                                                i4 = i50;
                                                i98 = i53;
                                                i94 = i51;
                                                i96 = i15;
                                                i95 = i16;
                                                i91 = 3;
                                                i93 = -1;
                                                i92 = 0;
                                                iZzg = iZzh;
                                                zzdtVar7 = zzdtVar2;
                                                obj6 = obj;
                                            } else {
                                                obj3 = obj;
                                                i7 = i5;
                                                i6 = i50;
                                                i10 = i53;
                                                i14 = i51;
                                            }
                                            break;
                                        case 33:
                                        case 47:
                                            bArr5 = bArr;
                                            i72 = i4;
                                            i73 = i19 == true ? 1 : 0;
                                            i15 = i42;
                                            i52 = i48;
                                            unsafe = unsafe5;
                                            i74 = i41;
                                            if (i17 == 2) {
                                                if (i17 == 0) {
                                                    zzewVar3 = (zzew) zzezVar;
                                                    iZzh13 = zzdu.zzh(bArr5, i52, zzdtVar2);
                                                    zzewVar3.zze(zzej.zzb(zzdtVar2.zza));
                                                    while (iZzh13 < i72) {
                                                        iZzh14 = zzdu.zzh(bArr5, iZzh13, zzdtVar2);
                                                        if (i73 == zzdtVar2.zza) {
                                                            iZzh13 = zzdu.zzh(bArr5, iZzh14, zzdtVar2);
                                                            zzewVar3.zze(zzej.zzb(zzdtVar2.zza));
                                                        }
                                                    }
                                                }
                                                this = zzgaVar3;
                                                bArr2 = bArr5;
                                                i50 = i72;
                                                i16 = i74;
                                                zzdtVar2 = zzdtVar2;
                                                i51 = i49;
                                                i53 = i73;
                                                iZzh = i52;
                                                if (iZzh != i52) {
                                                    unsafe9 = unsafe;
                                                    i5 = i5;
                                                    bArr7 = bArr2;
                                                    zzgaVar3 = this;
                                                    i4 = i50;
                                                    i98 = i53;
                                                    i94 = i51;
                                                    i96 = i15;
                                                    i95 = i16;
                                                    i91 = 3;
                                                    i93 = -1;
                                                    i92 = 0;
                                                    iZzg = iZzh;
                                                    zzdtVar7 = zzdtVar2;
                                                    obj6 = obj;
                                                } else {
                                                    obj3 = obj;
                                                    i7 = i5;
                                                    i6 = i50;
                                                    i10 = i53;
                                                    i14 = i51;
                                                }
                                            } else {
                                                zzewVar4 = (zzew) zzezVar;
                                                iZzh13 = zzdu.zzh(bArr5, i52, zzdtVar2);
                                                i80 = zzdtVar2.zza + iZzh13;
                                                while (iZzh13 < i80) {
                                                    iZzh13 = zzdu.zzh(bArr5, iZzh13, zzdtVar2);
                                                    zzewVar4.zze(zzej.zzb(zzdtVar2.zza));
                                                }
                                                if (iZzh13 != i80) {
                                                    throw zzfb.zzf();
                                                }
                                            }
                                            this = zzgaVar3;
                                            iZzh = iZzh13;
                                            bArr2 = bArr5;
                                            i50 = i72;
                                            i16 = i74;
                                            i51 = i49;
                                            i53 = i73;
                                            if (iZzh != i52) {
                                                unsafe9 = unsafe;
                                                i5 = i5;
                                                bArr7 = bArr2;
                                                zzgaVar3 = this;
                                                i4 = i50;
                                                i98 = i53;
                                                i94 = i51;
                                                i96 = i15;
                                                i95 = i16;
                                                i91 = 3;
                                                i93 = -1;
                                                i92 = 0;
                                                iZzg = iZzh;
                                                zzdtVar7 = zzdtVar2;
                                                obj6 = obj;
                                            } else {
                                                obj3 = obj;
                                                i7 = i5;
                                                i6 = i50;
                                                i10 = i53;
                                                i14 = i51;
                                            }
                                            break;
                                        case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                                        case 48:
                                            bArr5 = bArr;
                                            i72 = i4;
                                            i73 = i19 == true ? 1 : 0;
                                            i15 = i42;
                                            i52 = i48;
                                            unsafe = unsafe5;
                                            i74 = i41;
                                            if (i17 == 2) {
                                                if (i17 == 0) {
                                                    zzfmVar5 = (zzfm) zzezVar;
                                                    iZzh13 = zzdu.zzk(bArr5, i52, zzdtVar2);
                                                    zzfmVar5.zze(zzej.zzc(zzdtVar2.zzb));
                                                    while (iZzh13 < i72) {
                                                        iZzh15 = zzdu.zzh(bArr5, iZzh13, zzdtVar2);
                                                        if (i73 == zzdtVar2.zza) {
                                                            iZzh13 = zzdu.zzk(bArr5, iZzh15, zzdtVar2);
                                                            zzfmVar5.zze(zzej.zzc(zzdtVar2.zzb));
                                                        }
                                                    }
                                                }
                                                this = zzgaVar3;
                                                bArr2 = bArr5;
                                                i50 = i72;
                                                i16 = i74;
                                                zzdtVar2 = zzdtVar2;
                                                i51 = i49;
                                                i53 = i73;
                                                iZzh = i52;
                                                if (iZzh != i52) {
                                                    unsafe9 = unsafe;
                                                    i5 = i5;
                                                    bArr7 = bArr2;
                                                    zzgaVar3 = this;
                                                    i4 = i50;
                                                    i98 = i53;
                                                    i94 = i51;
                                                    i96 = i15;
                                                    i95 = i16;
                                                    i91 = 3;
                                                    i93 = -1;
                                                    i92 = 0;
                                                    iZzg = iZzh;
                                                    zzdtVar7 = zzdtVar2;
                                                    obj6 = obj;
                                                } else {
                                                    obj3 = obj;
                                                    i7 = i5;
                                                    i6 = i50;
                                                    i10 = i53;
                                                    i14 = i51;
                                                }
                                            } else {
                                                zzfmVar6 = (zzfm) zzezVar;
                                                iZzh13 = zzdu.zzh(bArr5, i52, zzdtVar2);
                                                i81 = zzdtVar2.zza + iZzh13;
                                                while (iZzh13 < i81) {
                                                    iZzh13 = zzdu.zzk(bArr5, iZzh13, zzdtVar2);
                                                    zzfmVar6.zze(zzej.zzc(zzdtVar2.zzb));
                                                }
                                                if (iZzh13 != i81) {
                                                    throw zzfb.zzf();
                                                }
                                            }
                                            this = zzgaVar3;
                                            iZzh = iZzh13;
                                            bArr2 = bArr5;
                                            i50 = i72;
                                            i16 = i74;
                                            i51 = i49;
                                            i53 = i73;
                                            if (iZzh != i52) {
                                                unsafe9 = unsafe;
                                                i5 = i5;
                                                bArr7 = bArr2;
                                                zzgaVar3 = this;
                                                i4 = i50;
                                                i98 = i53;
                                                i94 = i51;
                                                i96 = i15;
                                                i95 = i16;
                                                i91 = 3;
                                                i93 = -1;
                                                i92 = 0;
                                                iZzg = iZzh;
                                                zzdtVar7 = zzdtVar2;
                                                obj6 = obj;
                                            } else {
                                                obj3 = obj;
                                                i7 = i5;
                                                i6 = i50;
                                                i10 = i53;
                                                i14 = i51;
                                            }
                                            break;
                                        default:
                                            if (i17 == 3) {
                                                zzgiVarZzr = zzgaVar3.zzr(i41);
                                                i82 = ((i19 == true ? 1 : 0) & (-8)) | 4;
                                                i15 = i42;
                                                int i110 = i48;
                                                i73 = i19 == true ? 1 : 0;
                                                i83 = i41;
                                                i52 = i110;
                                                iZzh13 = zzdu.zzc(zzgiVarZzr, bArr, i110, i4, i82, zzdtVar);
                                                zzezVar.add(zzdtVar2.zzc);
                                                i84 = i4;
                                                while (true) {
                                                    if (iZzh13 < i84) {
                                                        i85 = i83;
                                                        iZzh16 = zzdu.zzh(bArr, iZzh13, zzdtVar2);
                                                        if (i73 == zzdtVar2.zza) {
                                                            iZzh13 = zzdu.zzc(zzgiVarZzr, bArr, iZzh16, i4, i82, zzdtVar);
                                                            zzezVar.add(zzdtVar2.zzc);
                                                            i84 = i84;
                                                            i83 = i85;
                                                            i82 = i82;
                                                            unsafe5 = unsafe5;
                                                        } else {
                                                            bArr5 = bArr;
                                                            i72 = i84;
                                                            unsafe = unsafe5;
                                                            i74 = i85;
                                                        }
                                                    } else {
                                                        bArr5 = bArr;
                                                        i72 = i84;
                                                        unsafe = unsafe5;
                                                        i74 = i83;
                                                    }
                                                }
                                                this = zzgaVar3;
                                                iZzh = iZzh13;
                                                bArr2 = bArr5;
                                                i50 = i72;
                                                i16 = i74;
                                                i51 = i49;
                                                i53 = i73;
                                                if (iZzh != i52) {
                                                    unsafe9 = unsafe;
                                                    i5 = i5;
                                                    bArr7 = bArr2;
                                                    zzgaVar3 = this;
                                                    i4 = i50;
                                                    i98 = i53;
                                                    i94 = i51;
                                                    i96 = i15;
                                                    i95 = i16;
                                                    i91 = 3;
                                                    i93 = -1;
                                                    i92 = 0;
                                                    iZzg = iZzh;
                                                    zzdtVar7 = zzdtVar2;
                                                    obj6 = obj;
                                                } else {
                                                    obj3 = obj;
                                                    i7 = i5;
                                                    i6 = i50;
                                                    i10 = i53;
                                                    i14 = i51;
                                                }
                                            } else {
                                                i15 = i42;
                                                i52 = i48;
                                                unsafe = unsafe5;
                                                bArr2 = bArr;
                                                i50 = i4;
                                                i16 = i41;
                                                zzdtVar2 = zzdtVar2;
                                                i51 = i49;
                                                i53 = i19 == true ? 1 : 0;
                                                this = zzgaVar3;
                                                iZzh = i52;
                                                if (iZzh != i52) {
                                                    unsafe9 = unsafe;
                                                    i5 = i5;
                                                    bArr7 = bArr2;
                                                    zzgaVar3 = this;
                                                    i4 = i50;
                                                    i98 = i53;
                                                    i94 = i51;
                                                    i96 = i15;
                                                    i95 = i16;
                                                    i91 = 3;
                                                    i93 = -1;
                                                    i92 = 0;
                                                    iZzg = iZzh;
                                                    zzdtVar7 = zzdtVar2;
                                                    obj6 = obj;
                                                } else {
                                                    obj3 = obj;
                                                    i7 = i5;
                                                    i6 = i50;
                                                    i10 = i53;
                                                    i14 = i51;
                                                }
                                            }
                                            break;
                                    }
                                } else {
                                    i15 = i42;
                                    unsafe = unsafe5;
                                    bArr6 = bArr;
                                    i45 = i19 == true ? 1 : 0;
                                    i43 = i48;
                                    i44 = i100;
                                    zzgaVar2 = zzgaVar3;
                                    if (iZzn == 50) {
                                        i87 = i41;
                                        unsafe8 = zzb;
                                        j5 = iArr[i87 + 2] & 1048575;
                                        switch (iZzn) {
                                            case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                                                obj3 = obj;
                                                i87 = i87;
                                                i14 = i44;
                                                zzdtVar2 = zzdtVar;
                                                i6 = i4;
                                                i10 = i45 == true ? 1 : 0;
                                                if (i17 == 1) {
                                                    unsafe8.putObject(obj3, j3, Double.valueOf(Double.longBitsToDouble(zzdu.zzn(bArr6, i43))));
                                                    iZzh = i43 + 8;
                                                    unsafe8.putInt(obj3, j5, i14);
                                                } else {
                                                    iZzh = i43;
                                                }
                                                if (iZzh != i43) {
                                                    unsafe9 = unsafe;
                                                    i5 = i5;
                                                    i94 = i14;
                                                    bArr7 = bArr6;
                                                    iZzg = iZzh;
                                                    zzdtVar7 = zzdtVar2;
                                                    i4 = i6;
                                                    i98 = i10 == true ? 1 : 0;
                                                    i95 = i87;
                                                    i96 = i15;
                                                    i91 = 3;
                                                    i93 = -1;
                                                    i92 = 0;
                                                    zzgaVar3 = this;
                                                    obj6 = obj3;
                                                } else {
                                                    i7 = i5;
                                                    i16 = i87;
                                                }
                                                break;
                                            case IronSourceConstants.SET_USER_ID /* 52 */:
                                                obj3 = obj;
                                                i87 = i87;
                                                i14 = i44;
                                                zzdtVar2 = zzdtVar;
                                                i6 = i4;
                                                i10 = i45 == true ? 1 : 0;
                                                if (i17 == 5) {
                                                    unsafe8.putObject(obj3, j3, Float.valueOf(Float.intBitsToFloat(zzdu.zzb(bArr6, i43))));
                                                    iZzh = i43 + 4;
                                                    unsafe8.putInt(obj3, j5, i14);
                                                    if (iZzh != i43) {
                                                        unsafe9 = unsafe;
                                                        i5 = i5;
                                                        i94 = i14;
                                                        bArr7 = bArr6;
                                                        iZzg = iZzh;
                                                        zzdtVar7 = zzdtVar2;
                                                        i4 = i6;
                                                        i98 = i10 == true ? 1 : 0;
                                                        i95 = i87;
                                                        i96 = i15;
                                                        i91 = 3;
                                                        i93 = -1;
                                                        i92 = 0;
                                                        zzgaVar3 = this;
                                                        obj6 = obj3;
                                                    } else {
                                                        i7 = i5;
                                                        i16 = i87;
                                                    }
                                                }
                                                iZzh = i43;
                                                if (iZzh != i43) {
                                                    unsafe9 = unsafe;
                                                    i5 = i5;
                                                    i94 = i14;
                                                    bArr7 = bArr6;
                                                    iZzg = iZzh;
                                                    zzdtVar7 = zzdtVar2;
                                                    i4 = i6;
                                                    i98 = i10 == true ? 1 : 0;
                                                    i95 = i87;
                                                    i96 = i15;
                                                    i91 = 3;
                                                    i93 = -1;
                                                    i92 = 0;
                                                    zzgaVar3 = this;
                                                    obj6 = obj3;
                                                } else {
                                                    i7 = i5;
                                                    i16 = i87;
                                                }
                                                break;
                                            case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                                            case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                                                obj3 = obj;
                                                i87 = i87;
                                                i14 = i44;
                                                zzdtVar2 = zzdtVar;
                                                i6 = i4;
                                                i10 = i45 == true ? 1 : 0;
                                                if (i17 == 0) {
                                                    iZzh = zzdu.zzk(bArr6, i43, zzdtVar2);
                                                    unsafe8.putObject(obj3, j3, Long.valueOf(zzdtVar2.zzb));
                                                    unsafe8.putInt(obj3, j5, i14);
                                                    if (iZzh != i43) {
                                                        unsafe9 = unsafe;
                                                        i5 = i5;
                                                        i94 = i14;
                                                        bArr7 = bArr6;
                                                        iZzg = iZzh;
                                                        zzdtVar7 = zzdtVar2;
                                                        i4 = i6;
                                                        i98 = i10 == true ? 1 : 0;
                                                        i95 = i87;
                                                        i96 = i15;
                                                        i91 = 3;
                                                        i93 = -1;
                                                        i92 = 0;
                                                        zzgaVar3 = this;
                                                        obj6 = obj3;
                                                    } else {
                                                        i7 = i5;
                                                        i16 = i87;
                                                    }
                                                }
                                                iZzh = i43;
                                                if (iZzh != i43) {
                                                    unsafe9 = unsafe;
                                                    i5 = i5;
                                                    i94 = i14;
                                                    bArr7 = bArr6;
                                                    iZzg = iZzh;
                                                    zzdtVar7 = zzdtVar2;
                                                    i4 = i6;
                                                    i98 = i10 == true ? 1 : 0;
                                                    i95 = i87;
                                                    i96 = i15;
                                                    i91 = 3;
                                                    i93 = -1;
                                                    i92 = 0;
                                                    zzgaVar3 = this;
                                                    obj6 = obj3;
                                                } else {
                                                    i7 = i5;
                                                    i16 = i87;
                                                }
                                                break;
                                            case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                                            case IronSourceConstants.RETRY_LIMIT /* 62 */:
                                                obj3 = obj;
                                                i87 = i87;
                                                i14 = i44;
                                                zzdtVar2 = zzdtVar;
                                                i6 = i4;
                                                i10 = i45 == true ? 1 : 0;
                                                if (i17 == 0) {
                                                    iZzh = zzdu.zzh(bArr6, i43, zzdtVar2);
                                                    unsafe8.putObject(obj3, j3, Integer.valueOf(zzdtVar2.zza));
                                                    unsafe8.putInt(obj3, j5, i14);
                                                    if (iZzh != i43) {
                                                        unsafe9 = unsafe;
                                                        i5 = i5;
                                                        i94 = i14;
                                                        bArr7 = bArr6;
                                                        iZzg = iZzh;
                                                        zzdtVar7 = zzdtVar2;
                                                        i4 = i6;
                                                        i98 = i10 == true ? 1 : 0;
                                                        i95 = i87;
                                                        i96 = i15;
                                                        i91 = 3;
                                                        i93 = -1;
                                                        i92 = 0;
                                                        zzgaVar3 = this;
                                                        obj6 = obj3;
                                                    } else {
                                                        i7 = i5;
                                                        i16 = i87;
                                                    }
                                                }
                                                iZzh = i43;
                                                if (iZzh != i43) {
                                                    unsafe9 = unsafe;
                                                    i5 = i5;
                                                    i94 = i14;
                                                    bArr7 = bArr6;
                                                    iZzg = iZzh;
                                                    zzdtVar7 = zzdtVar2;
                                                    i4 = i6;
                                                    i98 = i10 == true ? 1 : 0;
                                                    i95 = i87;
                                                    i96 = i15;
                                                    i91 = 3;
                                                    i93 = -1;
                                                    i92 = 0;
                                                    zzgaVar3 = this;
                                                    obj6 = obj3;
                                                } else {
                                                    i7 = i5;
                                                    i16 = i87;
                                                }
                                                break;
                                            case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                                            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                                                obj3 = obj;
                                                i87 = i87;
                                                i14 = i44;
                                                zzdtVar2 = zzdtVar;
                                                i6 = i4;
                                                i10 = i45 == true ? 1 : 0;
                                                if (i17 == 1) {
                                                    unsafe8.putObject(obj3, j3, Long.valueOf(zzdu.zzn(bArr6, i43)));
                                                    iZzh = i43 + 8;
                                                    unsafe8.putInt(obj3, j5, i14);
                                                    if (iZzh != i43) {
                                                        unsafe9 = unsafe;
                                                        i5 = i5;
                                                        i94 = i14;
                                                        bArr7 = bArr6;
                                                        iZzg = iZzh;
                                                        zzdtVar7 = zzdtVar2;
                                                        i4 = i6;
                                                        i98 = i10 == true ? 1 : 0;
                                                        i95 = i87;
                                                        i96 = i15;
                                                        i91 = 3;
                                                        i93 = -1;
                                                        i92 = 0;
                                                        zzgaVar3 = this;
                                                        obj6 = obj3;
                                                    } else {
                                                        i7 = i5;
                                                        i16 = i87;
                                                    }
                                                }
                                                iZzh = i43;
                                                if (iZzh != i43) {
                                                    unsafe9 = unsafe;
                                                    i5 = i5;
                                                    i94 = i14;
                                                    bArr7 = bArr6;
                                                    iZzg = iZzh;
                                                    zzdtVar7 = zzdtVar2;
                                                    i4 = i6;
                                                    i98 = i10 == true ? 1 : 0;
                                                    i95 = i87;
                                                    i96 = i15;
                                                    i91 = 3;
                                                    i93 = -1;
                                                    i92 = 0;
                                                    zzgaVar3 = this;
                                                    obj6 = obj3;
                                                } else {
                                                    i7 = i5;
                                                    i16 = i87;
                                                }
                                                break;
                                            case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                                            case 64:
                                                obj3 = obj;
                                                i87 = i87;
                                                i14 = i44;
                                                zzdtVar2 = zzdtVar;
                                                i6 = i4;
                                                i10 = i45 == true ? 1 : 0;
                                                if (i17 == 5) {
                                                    unsafe8.putObject(obj3, j3, Integer.valueOf(zzdu.zzb(bArr6, i43)));
                                                    iZzh = i43 + 4;
                                                    unsafe8.putInt(obj3, j5, i14);
                                                    if (iZzh != i43) {
                                                        unsafe9 = unsafe;
                                                        i5 = i5;
                                                        i94 = i14;
                                                        bArr7 = bArr6;
                                                        iZzg = iZzh;
                                                        zzdtVar7 = zzdtVar2;
                                                        i4 = i6;
                                                        i98 = i10 == true ? 1 : 0;
                                                        i95 = i87;
                                                        i96 = i15;
                                                        i91 = 3;
                                                        i93 = -1;
                                                        i92 = 0;
                                                        zzgaVar3 = this;
                                                        obj6 = obj3;
                                                    } else {
                                                        i7 = i5;
                                                        i16 = i87;
                                                    }
                                                }
                                                iZzh = i43;
                                                if (iZzh != i43) {
                                                    unsafe9 = unsafe;
                                                    i5 = i5;
                                                    i94 = i14;
                                                    bArr7 = bArr6;
                                                    iZzg = iZzh;
                                                    zzdtVar7 = zzdtVar2;
                                                    i4 = i6;
                                                    i98 = i10 == true ? 1 : 0;
                                                    i95 = i87;
                                                    i96 = i15;
                                                    i91 = 3;
                                                    i93 = -1;
                                                    i92 = 0;
                                                    zzgaVar3 = this;
                                                    obj6 = obj3;
                                                } else {
                                                    i7 = i5;
                                                    i16 = i87;
                                                }
                                                break;
                                            case 58:
                                                obj3 = obj;
                                                i87 = i87;
                                                i14 = i44;
                                                zzdtVar2 = zzdtVar;
                                                i6 = i4;
                                                i10 = i45 == true ? 1 : 0;
                                                if (i17 == 0) {
                                                    iZzh = zzdu.zzk(bArr6, i43, zzdtVar2);
                                                    if (zzdtVar2.zzb != 0) {
                                                        z6 = true;
                                                    } else {
                                                        z6 = false;
                                                    }
                                                    unsafe8.putObject(obj3, j3, Boolean.valueOf(z6));
                                                    unsafe8.putInt(obj3, j5, i14);
                                                    if (iZzh != i43) {
                                                        unsafe9 = unsafe;
                                                        i5 = i5;
                                                        i94 = i14;
                                                        bArr7 = bArr6;
                                                        iZzg = iZzh;
                                                        zzdtVar7 = zzdtVar2;
                                                        i4 = i6;
                                                        i98 = i10 == true ? 1 : 0;
                                                        i95 = i87;
                                                        i96 = i15;
                                                        i91 = 3;
                                                        i93 = -1;
                                                        i92 = 0;
                                                        zzgaVar3 = this;
                                                        obj6 = obj3;
                                                    } else {
                                                        i7 = i5;
                                                        i16 = i87;
                                                    }
                                                }
                                                iZzh = i43;
                                                if (iZzh != i43) {
                                                    unsafe9 = unsafe;
                                                    i5 = i5;
                                                    i94 = i14;
                                                    bArr7 = bArr6;
                                                    iZzg = iZzh;
                                                    zzdtVar7 = zzdtVar2;
                                                    i4 = i6;
                                                    i98 = i10 == true ? 1 : 0;
                                                    i95 = i87;
                                                    i96 = i15;
                                                    i91 = 3;
                                                    i93 = -1;
                                                    i92 = 0;
                                                    zzgaVar3 = this;
                                                    obj6 = obj3;
                                                } else {
                                                    i7 = i5;
                                                    i16 = i87;
                                                }
                                                break;
                                            case 59:
                                                obj3 = obj;
                                                i87 = i87;
                                                i14 = i44;
                                                zzdtVar2 = zzdtVar;
                                                i6 = i4;
                                                i10 = i45 == true ? 1 : 0;
                                                if (i17 == 2) {
                                                    iZzh17 = zzdu.zzh(bArr6, i43, zzdtVar2);
                                                    i88 = zzdtVar2.zza;
                                                    if (i88 == 0) {
                                                        unsafe8.putObject(obj3, j3, "");
                                                    } else {
                                                        if ((i18 & DriveFile.MODE_WRITE_ONLY) == 0 && !zzhn.zzc(bArr6, iZzh17, iZzh17 + i88)) {
                                                            throw zzfb.zzb();
                                                        }
                                                        unsafe8.putObject(obj3, j3, new String(bArr6, iZzh17, i88, zzfa.zzb));
                                                        iZzh17 += i88;
                                                    }
                                                    unsafe8.putInt(obj3, j5, i14);
                                                    iZzh = iZzh17;
                                                    if (iZzh != i43) {
                                                        unsafe9 = unsafe;
                                                        i5 = i5;
                                                        i94 = i14;
                                                        bArr7 = bArr6;
                                                        iZzg = iZzh;
                                                        zzdtVar7 = zzdtVar2;
                                                        i4 = i6;
                                                        i98 = i10 == true ? 1 : 0;
                                                        i95 = i87;
                                                        i96 = i15;
                                                        i91 = 3;
                                                        i93 = -1;
                                                        i92 = 0;
                                                        zzgaVar3 = this;
                                                        obj6 = obj3;
                                                    } else {
                                                        i7 = i5;
                                                        i16 = i87;
                                                    }
                                                }
                                                iZzh = i43;
                                                if (iZzh != i43) {
                                                    unsafe9 = unsafe;
                                                    i5 = i5;
                                                    i94 = i14;
                                                    bArr7 = bArr6;
                                                    iZzg = iZzh;
                                                    zzdtVar7 = zzdtVar2;
                                                    i4 = i6;
                                                    i98 = i10 == true ? 1 : 0;
                                                    i95 = i87;
                                                    i96 = i15;
                                                    i91 = 3;
                                                    i93 = -1;
                                                    i92 = 0;
                                                    zzgaVar3 = this;
                                                    obj6 = obj3;
                                                } else {
                                                    i7 = i5;
                                                    i16 = i87;
                                                }
                                                break;
                                            case C13864o6.f102389f /* 60 */:
                                                obj5 = obj;
                                                i6 = i4;
                                                zzdtVar6 = zzdtVar;
                                                i10 = i45 == true ? 1 : 0;
                                                i14 = i44;
                                                if (i17 == 2) {
                                                    Object objZzu = zzgaVar2.zzu(obj5, i14, i87);
                                                    int iZzm2 = zzdu.zzm(objZzu, zzgaVar2.zzr(i87), bArr, i43, i4, zzdtVar);
                                                    zzgaVar2.zzC(obj5, i14, i87, objZzu);
                                                    iZzh = iZzm2;
                                                    bArr6 = bArr6;
                                                    obj3 = obj5;
                                                    zzdtVar2 = zzdtVar6;
                                                    if (iZzh != i43) {
                                                        unsafe9 = unsafe;
                                                        i5 = i5;
                                                        i94 = i14;
                                                        bArr7 = bArr6;
                                                        iZzg = iZzh;
                                                        zzdtVar7 = zzdtVar2;
                                                        i4 = i6;
                                                        i98 = i10 == true ? 1 : 0;
                                                        i95 = i87;
                                                        i96 = i15;
                                                        i91 = 3;
                                                        i93 = -1;
                                                        i92 = 0;
                                                        zzgaVar3 = this;
                                                        obj6 = obj3;
                                                    } else {
                                                        i7 = i5;
                                                        i16 = i87;
                                                    }
                                                } else {
                                                    obj3 = obj5;
                                                    i87 = i87;
                                                    zzdtVar2 = zzdtVar6;
                                                    iZzh = i43;
                                                    if (iZzh != i43) {
                                                        unsafe9 = unsafe;
                                                        i5 = i5;
                                                        i94 = i14;
                                                        bArr7 = bArr6;
                                                        iZzg = iZzh;
                                                        zzdtVar7 = zzdtVar2;
                                                        i4 = i6;
                                                        i98 = i10 == true ? 1 : 0;
                                                        i95 = i87;
                                                        i96 = i15;
                                                        i91 = 3;
                                                        i93 = -1;
                                                        i92 = 0;
                                                        zzgaVar3 = this;
                                                        obj6 = obj3;
                                                    } else {
                                                        i7 = i5;
                                                        i16 = i87;
                                                    }
                                                }
                                                break;
                                            case 61:
                                                obj5 = obj;
                                                zzdtVar6 = zzdtVar;
                                                i14 = i44;
                                                i6 = i4;
                                                i10 = i45 == true ? 1 : 0;
                                                if (i17 == 2) {
                                                    int iZza = zzdu.zza(bArr6, i43, zzdtVar6);
                                                    unsafe8.putObject(obj5, j3, zzdtVar6.zzc);
                                                    unsafe8.putInt(obj5, j5, i14);
                                                    obj3 = obj5;
                                                    iZzh = iZza;
                                                    zzdtVar2 = zzdtVar6;
                                                    if (iZzh != i43) {
                                                        unsafe9 = unsafe;
                                                        i5 = i5;
                                                        i94 = i14;
                                                        bArr7 = bArr6;
                                                        iZzg = iZzh;
                                                        zzdtVar7 = zzdtVar2;
                                                        i4 = i6;
                                                        i98 = i10 == true ? 1 : 0;
                                                        i95 = i87;
                                                        i96 = i15;
                                                        i91 = 3;
                                                        i93 = -1;
                                                        i92 = 0;
                                                        zzgaVar3 = this;
                                                        obj6 = obj3;
                                                    } else {
                                                        i7 = i5;
                                                        i16 = i87;
                                                    }
                                                }
                                                obj3 = obj5;
                                                i87 = i87;
                                                zzdtVar2 = zzdtVar6;
                                                iZzh = i43;
                                                if (iZzh != i43) {
                                                    unsafe9 = unsafe;
                                                    i5 = i5;
                                                    i94 = i14;
                                                    bArr7 = bArr6;
                                                    iZzg = iZzh;
                                                    zzdtVar7 = zzdtVar2;
                                                    i4 = i6;
                                                    i98 = i10 == true ? 1 : 0;
                                                    i95 = i87;
                                                    i96 = i15;
                                                    i91 = 3;
                                                    i93 = -1;
                                                    i92 = 0;
                                                    zzgaVar3 = this;
                                                    obj6 = obj3;
                                                } else {
                                                    i7 = i5;
                                                    i16 = i87;
                                                }
                                                break;
                                            case 63:
                                                obj5 = obj;
                                                zzdtVar6 = zzdtVar;
                                                i14 = i44;
                                                i6 = i4;
                                                if (i17 == 0) {
                                                    int iZzh18 = zzdu.zzh(bArr6, i43, zzdtVar6);
                                                    i89 = zzdtVar6.zza;
                                                    zzeyVarZzq2 = zzgaVar2.zzq(i87);
                                                    if (zzeyVarZzq2 != null || zzeyVarZzq2.zza()) {
                                                        i10 = i45 == true ? 1 : 0;
                                                        unsafe8.putObject(obj5, j3, Integer.valueOf(i89));
                                                        unsafe8.putInt(obj5, j5, i14);
                                                    } else {
                                                        zzc(obj).zzh(i45 == true ? 1 : 0, Long.valueOf(i89));
                                                        i10 = i45 == true ? 1 : 0;
                                                    }
                                                    obj3 = obj5;
                                                    iZzh = iZzh18;
                                                    zzdtVar2 = zzdtVar6;
                                                    if (iZzh != i43) {
                                                        unsafe9 = unsafe;
                                                        i5 = i5;
                                                        i94 = i14;
                                                        bArr7 = bArr6;
                                                        iZzg = iZzh;
                                                        zzdtVar7 = zzdtVar2;
                                                        i4 = i6;
                                                        i98 = i10 == true ? 1 : 0;
                                                        i95 = i87;
                                                        i96 = i15;
                                                        i91 = 3;
                                                        i93 = -1;
                                                        i92 = 0;
                                                        zzgaVar3 = this;
                                                        obj6 = obj3;
                                                    } else {
                                                        i7 = i5;
                                                        i16 = i87;
                                                    }
                                                } else {
                                                    i10 = i45 == true ? 1 : 0;
                                                    obj3 = obj5;
                                                    i87 = i87;
                                                    zzdtVar2 = zzdtVar6;
                                                    iZzh = i43;
                                                    if (iZzh != i43) {
                                                        unsafe9 = unsafe;
                                                        i5 = i5;
                                                        i94 = i14;
                                                        bArr7 = bArr6;
                                                        iZzg = iZzh;
                                                        zzdtVar7 = zzdtVar2;
                                                        i4 = i6;
                                                        i98 = i10 == true ? 1 : 0;
                                                        i95 = i87;
                                                        i96 = i15;
                                                        i91 = 3;
                                                        i93 = -1;
                                                        i92 = 0;
                                                        zzgaVar3 = this;
                                                        obj6 = obj3;
                                                    } else {
                                                        i7 = i5;
                                                        i16 = i87;
                                                    }
                                                }
                                                break;
                                            case 66:
                                                i90 = i45 == true ? 1 : 0;
                                                i14 = i44;
                                                i6 = i4;
                                                if (i17 == 0) {
                                                    int iZzh19 = zzdu.zzh(bArr6, i43, zzdtVar);
                                                    unsafe8.putObject(obj, j3, Integer.valueOf(zzej.zzb(zzdtVar.zza)));
                                                    unsafe8.putInt(obj, j5, i14);
                                                    obj3 = obj;
                                                    iZzh = iZzh19;
                                                    zzdtVar2 = zzdtVar;
                                                    i10 = i90;
                                                    if (iZzh != i43) {
                                                        unsafe9 = unsafe;
                                                        i5 = i5;
                                                        i94 = i14;
                                                        bArr7 = bArr6;
                                                        iZzg = iZzh;
                                                        zzdtVar7 = zzdtVar2;
                                                        i4 = i6;
                                                        i98 = i10 == true ? 1 : 0;
                                                        i95 = i87;
                                                        i96 = i15;
                                                        i91 = 3;
                                                        i93 = -1;
                                                        i92 = 0;
                                                        zzgaVar3 = this;
                                                        obj6 = obj3;
                                                    } else {
                                                        i7 = i5;
                                                        i16 = i87;
                                                    }
                                                } else {
                                                    obj3 = obj;
                                                    i87 = i87;
                                                    zzdtVar2 = zzdtVar;
                                                    i10 = i90 == true ? 1 : 0;
                                                    iZzh = i43;
                                                    if (iZzh != i43) {
                                                        unsafe9 = unsafe;
                                                        i5 = i5;
                                                        i94 = i14;
                                                        bArr7 = bArr6;
                                                        iZzg = iZzh;
                                                        zzdtVar7 = zzdtVar2;
                                                        i4 = i6;
                                                        i98 = i10 == true ? 1 : 0;
                                                        i95 = i87;
                                                        i96 = i15;
                                                        i91 = 3;
                                                        i93 = -1;
                                                        i92 = 0;
                                                        zzgaVar3 = this;
                                                        obj6 = obj3;
                                                    } else {
                                                        i7 = i5;
                                                        i16 = i87;
                                                    }
                                                }
                                                break;
                                            case 67:
                                                i90 = i45 == true ? 1 : 0;
                                                i14 = i44;
                                                i6 = i4;
                                                if (i17 == 0) {
                                                    int iZzk2 = zzdu.zzk(bArr6, i43, zzdtVar);
                                                    unsafe8.putObject(obj, j3, Long.valueOf(zzej.zzc(zzdtVar.zzb)));
                                                    unsafe8.putInt(obj, j5, i14);
                                                    obj3 = obj;
                                                    zzdtVar2 = zzdtVar;
                                                    iZzh = iZzk2;
                                                    i10 = i90;
                                                    if (iZzh != i43) {
                                                        unsafe9 = unsafe;
                                                        i5 = i5;
                                                        i94 = i14;
                                                        bArr7 = bArr6;
                                                        iZzg = iZzh;
                                                        zzdtVar7 = zzdtVar2;
                                                        i4 = i6;
                                                        i98 = i10 == true ? 1 : 0;
                                                        i95 = i87;
                                                        i96 = i15;
                                                        i91 = 3;
                                                        i93 = -1;
                                                        i92 = 0;
                                                        zzgaVar3 = this;
                                                        obj6 = obj3;
                                                    } else {
                                                        i7 = i5;
                                                        i16 = i87;
                                                    }
                                                } else {
                                                    obj3 = obj;
                                                    i10 = i90 == true ? 1 : 0;
                                                    zzdtVar2 = zzdtVar;
                                                    iZzh = i43;
                                                    if (iZzh != i43) {
                                                        unsafe9 = unsafe;
                                                        i5 = i5;
                                                        i94 = i14;
                                                        bArr7 = bArr6;
                                                        iZzg = iZzh;
                                                        zzdtVar7 = zzdtVar2;
                                                        i4 = i6;
                                                        i98 = i10 == true ? 1 : 0;
                                                        i95 = i87;
                                                        i96 = i15;
                                                        i91 = 3;
                                                        i93 = -1;
                                                        i92 = 0;
                                                        zzgaVar3 = this;
                                                        obj6 = obj3;
                                                    } else {
                                                        i7 = i5;
                                                        i16 = i87;
                                                    }
                                                }
                                                break;
                                            case 68:
                                                if (i17 == 3) {
                                                    Object objZzu2 = zzgaVar2.zzu(obj, i44, i87);
                                                    i14 = i44;
                                                    int iZzl = zzdu.zzl(objZzu2, zzgaVar2.zzr(i87), bArr, i43, i4, ((i45 == true ? 1 : 0) & (-8)) | 4, zzdtVar);
                                                    zzgaVar2.zzC(obj, i14, i87, objZzu2);
                                                    obj3 = obj;
                                                    i6 = i4;
                                                    i87 = i87;
                                                    iZzh = iZzl;
                                                    i10 = i45 == true ? 1 : 0;
                                                    zzdtVar2 = zzdtVar;
                                                } else {
                                                    i14 = i44;
                                                    obj3 = obj;
                                                    i6 = i4;
                                                    i10 = i45 == true ? 1 : 0;
                                                    zzdtVar2 = zzdtVar;
                                                    iZzh = i43;
                                                }
                                                if (iZzh != i43) {
                                                    unsafe9 = unsafe;
                                                    i5 = i5;
                                                    i94 = i14;
                                                    bArr7 = bArr6;
                                                    iZzg = iZzh;
                                                    zzdtVar7 = zzdtVar2;
                                                    i4 = i6;
                                                    i98 = i10 == true ? 1 : 0;
                                                    i95 = i87;
                                                    i96 = i15;
                                                    i91 = 3;
                                                    i93 = -1;
                                                    i92 = 0;
                                                    zzgaVar3 = this;
                                                    obj6 = obj3;
                                                } else {
                                                    i7 = i5;
                                                    i16 = i87;
                                                }
                                                break;
                                            default:
                                                obj3 = obj;
                                                i6 = i4;
                                                i10 = i45 == true ? 1 : 0;
                                                i14 = i44;
                                                zzdtVar2 = zzdtVar;
                                                iZzh = i43;
                                                if (iZzh != i43) {
                                                    unsafe9 = unsafe;
                                                    i5 = i5;
                                                    i94 = i14;
                                                    bArr7 = bArr6;
                                                    iZzg = iZzh;
                                                    zzdtVar7 = zzdtVar2;
                                                    i4 = i6;
                                                    i98 = i10 == true ? 1 : 0;
                                                    i95 = i87;
                                                    i96 = i15;
                                                    i91 = 3;
                                                    i93 = -1;
                                                    i92 = 0;
                                                    zzgaVar3 = this;
                                                    obj6 = obj3;
                                                } else {
                                                    i7 = i5;
                                                    i16 = i87;
                                                }
                                                break;
                                        }
                                    } else {
                                        if (i17 == 2) {
                                            unsafe7 = zzb;
                                            Object objZzs = zzgaVar2.zzs(i41);
                                            object = unsafe7.getObject(obj, j3);
                                            if (!((zzfr) object).zze()) {
                                                zzfr zzfrVarZzb = zzfr.zza().zzb();
                                                zzfs.zza(zzfrVarZzb, object);
                                                unsafe7.putObject(obj, j3, zzfrVarZzb);
                                            }
                                            throw null;
                                        }
                                        obj4 = obj;
                                        zzdtVar5 = zzdtVar2;
                                        i46 = i41;
                                        i7 = i5;
                                        i16 = i46;
                                        i6 = i4;
                                        obj3 = obj4;
                                        i10 = i45;
                                        i14 = i44;
                                        zzdtVar2 = zzdtVar5;
                                        iZzh = i43;
                                    }
                                }
                            } else if (i17 == 2) {
                                zzezVarZzd = (zzez) unsafe4.getObject(obj6, j3);
                                if (!zzezVarZzd.zzc()) {
                                    size = zzezVarZzd.size();
                                    if (size == 0) {
                                        i47 = 10;
                                    } else {
                                        i47 = size + size;
                                    }
                                    zzezVarZzd = zzezVarZzd.zzd(i47);
                                    unsafe4.putObject(obj6, j3, zzezVarZzd);
                                }
                                iZzg = zzdu.zze(zzgaVar3.zzr(i41), i19 == true ? 1 : 0, bArr, iZzi, i4, zzezVarZzd, zzdtVar);
                                i5 = i5;
                                i96 = i42;
                                i98 = i19 == true ? 1 : 0;
                                i94 = i100;
                                unsafe9 = unsafe4;
                                zzdtVar7 = zzdtVar4;
                                i95 = i41;
                                i91 = 3;
                                i93 = -1;
                                i92 = 0;
                                bArr7 = bArr;
                                i4 = i4;
                            } else {
                                i15 = i42;
                                i43 = iZzi;
                                unsafe = unsafe4;
                                i44 = i100;
                                zzdtVar5 = zzdtVar4;
                                i45 = i19 == true ? 1 : 0;
                                obj4 = obj6;
                                i46 = i41;
                                i7 = i5;
                                i16 = i46;
                                i6 = i4;
                                obj3 = obj4;
                                i10 = i45;
                                i14 = i44;
                                zzdtVar2 = zzdtVar5;
                                iZzh = i43;
                            }
                        }
                    } else {
                        i6 = i4;
                        i7 = i5;
                        i14 = i100;
                        unsafe = unsafe9;
                        i15 = i96;
                        i16 = 0;
                        i10 = i99;
                        zzdt zzdtVar8 = zzdtVar7;
                        iZzh = iZzi;
                        obj3 = obj6;
                        zzdtVar2 = zzdtVar8;
                    }
                    if (i10 == i7 || i7 == 0) {
                        bArr7 = bArr;
                        unsafe9 = unsafe;
                        iZzg = zzdu.zzg((i10 == true ? 1 : 0) == true ? 1 : 0, bArr, iZzh, i4, zzc(obj), zzdtVar);
                        zzdtVar7 = zzdtVar2;
                        i5 = i7;
                        i4 = i6;
                        i98 = i10 == true ? 1 : 0;
                        obj6 = obj3;
                        i96 = i15;
                        i95 = i16;
                        i91 = 3;
                        i93 = -1;
                        i92 = 0;
                        i94 = i14;
                        zzgaVar3 = this;
                    } else {
                        i12 = 1048575;
                        zzgaVar3 = this;
                        obj2 = obj3;
                        iZzg = iZzh;
                        i9 = i97;
                        i11 = i15;
                        i8 = 1;
                    }
                }
                i13 = iZzm;
                if (i13 == i93) {
                    i17 = i99 & 7;
                    iArr = zzgaVar3.zzc;
                    i18 = iArr[i13 + 1];
                    iZzn = zzn(i18);
                    j3 = i18 & 1048575;
                    i19 = i99;
                    if (iZzn <= 17) {
                        int i1010 = iArr[i13 + 2];
                        i20 = 1 << (i1010 >>> 20);
                        i21 = 1048575;
                        i22 = i1010 & 1048575;
                        i23 = i96;
                        if (i22 != i23) {
                            if (i23 != 1048575) {
                                unsafe9.putInt(obj6, i23, i97);
                                i21 = 1048575;
                            }
                            if (i22 == i21) {
                                i40 = 0;
                            } else {
                                i40 = unsafe9.getInt(obj6, i22);
                            }
                            i24 = i40;
                            i96 = i22;
                        } else {
                            i24 = i97;
                            i96 = i23;
                        }
                        switch (iZzn) {
                            case 0:
                                zzdtVar3 = zzdtVar7;
                                i25 = i100;
                                i26 = i19 == true ? 1 : 0;
                                i27 = i13;
                                unsafe2 = unsafe9;
                                if (i17 == 1) {
                                    zzhj.zzl(obj6, j3, Double.longBitsToDouble(zzdu.zzn(bArr7, iZzi)));
                                    i4 = i4;
                                    i5 = i5;
                                    iZzg = iZzi + 8;
                                    unsafe9 = unsafe2;
                                    i95 = i27;
                                    i98 = i26 == true ? 1 : 0;
                                    i96 = i96;
                                    i94 = i25;
                                    i91 = 3;
                                    i92 = 0;
                                    i97 = i24 | i20;
                                    zzdtVar7 = zzdtVar3;
                                    i93 = -1;
                                } else {
                                    i7 = i5;
                                    iZzh = iZzi;
                                    obj3 = obj6;
                                    unsafe = unsafe2;
                                    i16 = i27;
                                    zzdtVar2 = zzdtVar3;
                                    i10 = i26;
                                    i15 = i96;
                                    i14 = i25;
                                    i97 = i24;
                                    i6 = i4;
                                }
                                break;
                            case 1:
                                zzdtVar3 = zzdtVar7;
                                i25 = i100;
                                i26 = i19 == true ? 1 : 0;
                                i27 = i13;
                                unsafe2 = unsafe9;
                                if (i17 == 5) {
                                    zzhj.zzm(obj6, j3, Float.intBitsToFloat(zzdu.zzb(bArr7, iZzi)));
                                    iZzh2 = iZzi + 4;
                                    i32 = i24 | i20;
                                    i4 = i4;
                                    iZzg = iZzh2;
                                    unsafe9 = unsafe2;
                                    i95 = i27;
                                    zzdtVar7 = zzdtVar3;
                                    i98 = i26;
                                    i96 = i96;
                                    i94 = i25;
                                    i91 = 3;
                                    i93 = -1;
                                    i92 = 0;
                                    i97 = i32;
                                } else {
                                    i7 = i5;
                                    iZzh = iZzi;
                                    obj3 = obj6;
                                    unsafe = unsafe2;
                                    i16 = i27;
                                    zzdtVar2 = zzdtVar3;
                                    i10 = i26;
                                    i15 = i96;
                                    i14 = i25;
                                    i97 = i24;
                                    i6 = i4;
                                }
                                break;
                            case 2:
                            case 3:
                                zzdtVar3 = zzdtVar7;
                                i25 = i100;
                                i26 = i19 == true ? 1 : 0;
                                i27 = i13;
                                unsafe2 = unsafe9;
                                if (i17 == 0) {
                                    int iZzk3 = zzdu.zzk(bArr7, iZzi, zzdtVar3);
                                    unsafe2.putLong(obj, j3, zzdtVar3.zzb);
                                    i29 = i24 | i20;
                                    iZzg = iZzk3;
                                    unsafe9 = unsafe2;
                                    i95 = i27;
                                    zzdtVar7 = zzdtVar3;
                                    i98 = i26;
                                    i94 = i25;
                                    i91 = 3;
                                    i93 = -1;
                                    i92 = 0;
                                    i97 = i29;
                                } else {
                                    i7 = i5;
                                    iZzh = iZzi;
                                    obj3 = obj6;
                                    unsafe = unsafe2;
                                    i16 = i27;
                                    zzdtVar2 = zzdtVar3;
                                    i10 = i26;
                                    i15 = i96;
                                    i14 = i25;
                                    i97 = i24;
                                    i6 = i4;
                                }
                                break;
                            case 4:
                            case 11:
                                zzdtVar3 = zzdtVar7;
                                i25 = i100;
                                i26 = i19 == true ? 1 : 0;
                                i27 = i13;
                                unsafe2 = unsafe9;
                                if (i17 == 0) {
                                    iZzh2 = zzdu.zzh(bArr7, iZzi, zzdtVar3);
                                    unsafe2.putInt(obj6, j3, zzdtVar3.zza);
                                    i32 = i24 | i20;
                                    i4 = i4;
                                    iZzg = iZzh2;
                                    unsafe9 = unsafe2;
                                    i95 = i27;
                                    zzdtVar7 = zzdtVar3;
                                    i98 = i26;
                                    i96 = i96;
                                    i94 = i25;
                                    i91 = 3;
                                    i93 = -1;
                                    i92 = 0;
                                    i97 = i32;
                                } else {
                                    i7 = i5;
                                    iZzh = iZzi;
                                    obj3 = obj6;
                                    unsafe = unsafe2;
                                    i16 = i27;
                                    zzdtVar2 = zzdtVar3;
                                    i10 = i26;
                                    i15 = i96;
                                    i14 = i25;
                                    i97 = i24;
                                    i6 = i4;
                                }
                                break;
                            case 5:
                            case 14:
                                i30 = iZzi;
                                zzdtVar3 = zzdtVar7;
                                i25 = i100;
                                i26 = i19 == true ? 1 : 0;
                                i27 = i13;
                                unsafe2 = unsafe9;
                                if (i17 == 1) {
                                    unsafe2.putLong(obj, j3, zzdu.zzn(bArr7, i30));
                                    iZzh2 = i30 + 8;
                                    i32 = i24 | i20;
                                    i4 = i4;
                                    iZzg = iZzh2;
                                    unsafe9 = unsafe2;
                                    i95 = i27;
                                    zzdtVar7 = zzdtVar3;
                                    i98 = i26;
                                    i96 = i96;
                                    i94 = i25;
                                    i91 = 3;
                                    i93 = -1;
                                    i92 = 0;
                                    i97 = i32;
                                } else {
                                    iZzi = i30;
                                    i7 = i5;
                                    iZzh = iZzi;
                                    obj3 = obj6;
                                    unsafe = unsafe2;
                                    i16 = i27;
                                    zzdtVar2 = zzdtVar3;
                                    i10 = i26;
                                    i15 = i96;
                                    i14 = i25;
                                    i97 = i24;
                                    i6 = i4;
                                }
                                break;
                            case 6:
                            case 13:
                                i31 = iZzi;
                                zzdtVar3 = zzdtVar7;
                                i25 = i100;
                                i26 = i19 == true ? 1 : 0;
                                i27 = i13;
                                unsafe2 = unsafe9;
                                if (i17 == 5) {
                                    unsafe2.putInt(obj6, j3, zzdu.zzb(bArr7, i31));
                                    iZzh2 = i31 + 4;
                                    i32 = i24 | i20;
                                    i4 = i4;
                                    iZzg = iZzh2;
                                    unsafe9 = unsafe2;
                                    i95 = i27;
                                    zzdtVar7 = zzdtVar3;
                                    i98 = i26;
                                    i96 = i96;
                                    i94 = i25;
                                    i91 = 3;
                                    i93 = -1;
                                    i92 = 0;
                                    i97 = i32;
                                } else {
                                    iZzi = i31;
                                    i7 = i5;
                                    iZzh = iZzi;
                                    obj3 = obj6;
                                    unsafe = unsafe2;
                                    i16 = i27;
                                    zzdtVar2 = zzdtVar3;
                                    i10 = i26;
                                    i15 = i96;
                                    i14 = i25;
                                    i97 = i24;
                                    i6 = i4;
                                }
                                break;
                            case 7:
                                i31 = iZzi;
                                zzdtVar3 = zzdtVar7;
                                i25 = i100;
                                i26 = i19 == true ? 1 : 0;
                                i27 = i13;
                                unsafe2 = unsafe9;
                                if (i17 == 0) {
                                    iZzh2 = zzdu.zzk(bArr7, i31, zzdtVar3);
                                    if (zzdtVar3.zzb != 0) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    zzhj.zzk(obj6, j3, z2);
                                    i32 = i24 | i20;
                                    i4 = i4;
                                    iZzg = iZzh2;
                                    unsafe9 = unsafe2;
                                    i95 = i27;
                                    zzdtVar7 = zzdtVar3;
                                    i98 = i26;
                                    i96 = i96;
                                    i94 = i25;
                                    i91 = 3;
                                    i93 = -1;
                                    i92 = 0;
                                    i97 = i32;
                                } else {
                                    iZzi = i31;
                                    i7 = i5;
                                    iZzh = iZzi;
                                    obj3 = obj6;
                                    unsafe = unsafe2;
                                    i16 = i27;
                                    zzdtVar2 = zzdtVar3;
                                    i10 = i26;
                                    i15 = i96;
                                    i14 = i25;
                                    i97 = i24;
                                    i6 = i4;
                                }
                                break;
                            case 8:
                                i31 = iZzi;
                                zzdtVar3 = zzdtVar7;
                                i25 = i100;
                                i26 = i19 == true ? 1 : 0;
                                i27 = i13;
                                unsafe2 = unsafe9;
                                if (i17 == 2) {
                                    if ((i18 & DriveFile.MODE_WRITE_ONLY) != 0) {
                                        iZzh2 = zzdu.zzh(bArr7, i31, zzdtVar3);
                                        i34 = zzdtVar3.zza;
                                        if (i34 >= 0) {
                                            throw zzfb.zzc();
                                        }
                                        if (i34 == 0) {
                                            zzdtVar3.zzc = "";
                                        } else {
                                            int i1011 = zzhn.zza;
                                            length = bArr7.length;
                                            if ((((length - iZzh2) - i34) | iZzh2 | i34) >= 0) {
                                                throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(iZzh2), Integer.valueOf(i34)));
                                            }
                                            i35 = iZzh2 + i34;
                                            cArr = new char[i34];
                                            i36 = 0;
                                            while (iZzh2 < i35) {
                                                b5 = bArr7[iZzh2];
                                                if (zzhk.zzd(b5)) {
                                                    iZzh2++;
                                                    cArr[i36] = (char) b5;
                                                    i36++;
                                                } else {
                                                    i37 = 1;
                                                    while (iZzh2 < i35) {
                                                        i38 = iZzh2 + 1;
                                                        b3 = bArr7[iZzh2];
                                                        if (zzhk.zzd(b3)) {
                                                            cArr[i36] = (char) b3;
                                                            i36++;
                                                            iZzh2 = i38;
                                                            while (iZzh2 < i35) {
                                                                b4 = bArr7[iZzh2];
                                                                if (zzhk.zzd(b4)) {
                                                                }
                                                                iZzh2 += i37;
                                                                cArr[i36] = (char) b4;
                                                                i36++;
                                                                i37 = 1;
                                                            }
                                                        } else {
                                                            if (b3 < -32) {
                                                                if (i38 < i35) {
                                                                    throw zzfb.zzb();
                                                                }
                                                                iZzh2 += 2;
                                                                i39 = i36 + 1;
                                                                zzhk.zzc(b3, bArr7[i38], cArr, i36);
                                                            } else if (b3 < -16) {
                                                                if (i38 < i35 - 1) {
                                                                    throw zzfb.zzb();
                                                                }
                                                                int i1012 = iZzh2 + 2;
                                                                iZzh2 += 3;
                                                                i39 = i36 + 1;
                                                                zzhk.zzb(b3, bArr7[i38], bArr7[i1012], cArr, i36);
                                                            } else {
                                                                if (i38 < i35 - 2) {
                                                                    throw zzfb.zzb();
                                                                }
                                                                byte b10 = bArr7[i38];
                                                                int i1013 = iZzh2 + 3;
                                                                byte b11 = bArr7[iZzh2 + 2];
                                                                iZzh2 += 4;
                                                                zzhk.zza(b3, b10, b11, bArr7[i1013], cArr, i36);
                                                                i36 += 2;
                                                            }
                                                            i36 = i39;
                                                        }
                                                        i37 = 1;
                                                        break;
                                                    }
                                                    zzdtVar3.zzc = new String(cArr, 0, i36);
                                                    iZzh2 = i35;
                                                }
                                            }
                                            i37 = 1;
                                            while (iZzh2 < i35) {
                                                i38 = iZzh2 + 1;
                                                b3 = bArr7[iZzh2];
                                                if (zzhk.zzd(b3)) {
                                                    cArr[i36] = (char) b3;
                                                    i36++;
                                                    iZzh2 = i38;
                                                    while (iZzh2 < i35) {
                                                        b4 = bArr7[iZzh2];
                                                        if (zzhk.zzd(b4)) {
                                                        }
                                                        iZzh2 += i37;
                                                        cArr[i36] = (char) b4;
                                                        i36++;
                                                        i37 = 1;
                                                    }
                                                } else {
                                                    if (b3 < -32) {
                                                        if (i38 < i35) {
                                                            throw zzfb.zzb();
                                                        }
                                                        iZzh2 += 2;
                                                        i39 = i36 + 1;
                                                        zzhk.zzc(b3, bArr7[i38], cArr, i36);
                                                    } else if (b3 < -16) {
                                                        if (i38 < i35 - 1) {
                                                            throw zzfb.zzb();
                                                        }
                                                        int i1014 = iZzh2 + 2;
                                                        iZzh2 += 3;
                                                        i39 = i36 + 1;
                                                        zzhk.zzb(b3, bArr7[i38], bArr7[i1014], cArr, i36);
                                                    } else {
                                                        if (i38 < i35 - 2) {
                                                            throw zzfb.zzb();
                                                        }
                                                        byte b12 = bArr7[i38];
                                                        int i1015 = iZzh2 + 3;
                                                        byte b13 = bArr7[iZzh2 + 2];
                                                        iZzh2 += 4;
                                                        zzhk.zza(b3, b12, b13, bArr7[i1015], cArr, i36);
                                                        i36 += 2;
                                                    }
                                                    i36 = i39;
                                                }
                                                i37 = 1;
                                                break;
                                            }
                                            zzdtVar3.zzc = new String(cArr, 0, i36);
                                            iZzh2 = i35;
                                        }
                                    } else {
                                        iZzh2 = zzdu.zzh(bArr7, i31, zzdtVar3);
                                        i33 = zzdtVar3.zza;
                                        if (i33 >= 0) {
                                            throw zzfb.zzc();
                                        }
                                        if (i33 == 0) {
                                            zzdtVar3.zzc = "";
                                        } else {
                                            zzdtVar3.zzc = new String(bArr7, iZzh2, i33, zzfa.zzb);
                                            iZzh2 += i33;
                                        }
                                    }
                                    unsafe2.putObject(obj6, j3, zzdtVar3.zzc);
                                    i32 = i24 | i20;
                                    i4 = i4;
                                    iZzg = iZzh2;
                                    unsafe9 = unsafe2;
                                    i95 = i27;
                                    zzdtVar7 = zzdtVar3;
                                    i98 = i26;
                                    i96 = i96;
                                    i94 = i25;
                                    i91 = 3;
                                    i93 = -1;
                                    i92 = 0;
                                    i97 = i32;
                                } else {
                                    iZzi = i31;
                                    i7 = i5;
                                    iZzh = iZzi;
                                    obj3 = obj6;
                                    unsafe = unsafe2;
                                    i16 = i27;
                                    zzdtVar2 = zzdtVar3;
                                    i10 = i26;
                                    i15 = i96;
                                    i14 = i25;
                                    i97 = i24;
                                    i6 = i4;
                                }
                                break;
                            case 9:
                                zzdtVar3 = zzdtVar7;
                                i25 = i100;
                                i26 = i19 == true ? 1 : 0;
                                i27 = i13;
                                unsafe2 = unsafe9;
                                if (i17 == 2) {
                                    Object objZzt3 = zzgaVar3.zzt(obj6, i27);
                                    i4 = i4;
                                    iZzh2 = zzdu.zzm(objZzt3, zzgaVar3.zzr(i27), bArr, iZzi, i4, zzdtVar);
                                    zzgaVar3.zzB(obj6, i27, objZzt3);
                                    i32 = i24 | i20;
                                    iZzg = iZzh2;
                                    unsafe9 = unsafe2;
                                    i95 = i27;
                                    zzdtVar7 = zzdtVar3;
                                    i98 = i26;
                                    i96 = i96;
                                    i94 = i25;
                                    i91 = 3;
                                    i93 = -1;
                                    i92 = 0;
                                    i97 = i32;
                                } else {
                                    i7 = i5;
                                    iZzh = iZzi;
                                    obj3 = obj6;
                                    unsafe = unsafe2;
                                    i16 = i27;
                                    zzdtVar2 = zzdtVar3;
                                    i10 = i26;
                                    i15 = i96;
                                    i14 = i25;
                                    i97 = i24;
                                    i6 = i4;
                                }
                                break;
                            case 10:
                                zzdtVar3 = zzdtVar7;
                                i25 = i100;
                                i26 = i19 == true ? 1 : 0;
                                i27 = i13;
                                unsafe2 = unsafe9;
                                if (i17 == 2) {
                                    iZzg = zzdu.zza(bArr7, iZzi, zzdtVar3);
                                    unsafe2.putObject(obj6, j3, zzdtVar3.zzc);
                                    i32 = i24 | i20;
                                    i4 = i4;
                                    unsafe9 = unsafe2;
                                    i95 = i27;
                                    zzdtVar7 = zzdtVar3;
                                    i98 = i26;
                                    i96 = i96;
                                    i94 = i25;
                                    i91 = 3;
                                    i93 = -1;
                                    i92 = 0;
                                    i97 = i32;
                                } else {
                                    i7 = i5;
                                    iZzh = iZzi;
                                    obj3 = obj6;
                                    unsafe = unsafe2;
                                    i16 = i27;
                                    zzdtVar2 = zzdtVar3;
                                    i10 = i26;
                                    i15 = i96;
                                    i14 = i25;
                                    i97 = i24;
                                    i6 = i4;
                                }
                                break;
                            case 12:
                                zzdtVar3 = zzdtVar7;
                                i25 = i100;
                                i26 = i19 == true ? 1 : 0;
                                i27 = i13;
                                unsafe2 = unsafe9;
                                if (i17 == 0) {
                                    iZzg = zzdu.zzh(bArr7, iZzi, zzdtVar3);
                                    i28 = zzdtVar3.zza;
                                    zzey zzeyVarZzq4 = zzgaVar3.zzq(i27);
                                    if ((i18 & Integer.MIN_VALUE) != 0) {
                                    }
                                    unsafe2.putInt(obj6, j3, i28);
                                    i29 = i24 | i20;
                                    unsafe9 = unsafe2;
                                    i95 = i27;
                                    zzdtVar7 = zzdtVar3;
                                    i98 = i26;
                                    i94 = i25;
                                    i91 = 3;
                                    i93 = -1;
                                    i92 = 0;
                                    i97 = i29;
                                } else {
                                    i7 = i5;
                                    iZzh = iZzi;
                                    obj3 = obj6;
                                    unsafe = unsafe2;
                                    i16 = i27;
                                    zzdtVar2 = zzdtVar3;
                                    i10 = i26;
                                    i15 = i96;
                                    i14 = i25;
                                    i97 = i24;
                                    i6 = i4;
                                }
                                break;
                            case 15:
                                zzdtVar3 = zzdtVar7;
                                i25 = i100;
                                unsafe3 = unsafe9;
                                i26 = i19 == true ? 1 : 0;
                                i27 = i13;
                                if (i17 == 0) {
                                    iZzg = zzdu.zzh(bArr7, iZzi, zzdtVar3);
                                    unsafe2 = unsafe3;
                                    unsafe2.putInt(obj6, j3, zzej.zzb(zzdtVar3.zza));
                                    i29 = i24 | i20;
                                    unsafe9 = unsafe2;
                                    i95 = i27;
                                    zzdtVar7 = zzdtVar3;
                                    i98 = i26;
                                    i94 = i25;
                                    i91 = 3;
                                    i93 = -1;
                                    i92 = 0;
                                    i97 = i29;
                                } else {
                                    unsafe2 = unsafe3;
                                    i7 = i5;
                                    iZzh = iZzi;
                                    obj3 = obj6;
                                    unsafe = unsafe2;
                                    i16 = i27;
                                    zzdtVar2 = zzdtVar3;
                                    i10 = i26;
                                    i15 = i96;
                                    i14 = i25;
                                    i97 = i24;
                                    i6 = i4;
                                }
                                break;
                            case 16:
                                unsafe3 = unsafe9;
                                i26 = i19 == true ? 1 : 0;
                                i27 = i13;
                                if (i17 == 0) {
                                    iZzg = zzdu.zzk(bArr7, iZzi, zzdtVar7);
                                    i25 = i100;
                                    unsafe3.putLong(obj, j3, zzej.zzc(zzdtVar7.zzb));
                                    i29 = i24 | i20;
                                    i4 = i4;
                                    i5 = i5;
                                    i95 = i27;
                                    zzdtVar7 = zzdtVar7;
                                    i98 = i26 == true ? 1 : 0;
                                    unsafe9 = unsafe3;
                                    i94 = i25;
                                    i91 = 3;
                                    i93 = -1;
                                    i92 = 0;
                                    i97 = i29;
                                } else {
                                    zzdtVar3 = zzdtVar7;
                                    i25 = i100;
                                    unsafe2 = unsafe3;
                                    i7 = i5;
                                    iZzh = iZzi;
                                    obj3 = obj6;
                                    unsafe = unsafe2;
                                    i16 = i27;
                                    zzdtVar2 = zzdtVar3;
                                    i10 = i26;
                                    i15 = i96;
                                    i14 = i25;
                                    i97 = i24;
                                    i6 = i4;
                                }
                                break;
                            default:
                                i91 = 3;
                                if (i17 == 3) {
                                    Object objZzt4 = zzgaVar3.zzt(obj6, i13);
                                    int i1016 = i13;
                                    iZzg = zzdu.zzl(objZzt4, zzgaVar3.zzr(i13), bArr, iZzi, i4, (i100 << 3) | 4, zzdtVar);
                                    zzgaVar3.zzB(obj6, i1016, objZzt4);
                                    i29 = i24 | i20;
                                    i94 = i100;
                                    i98 = i19 == true ? 1 : 0;
                                    i95 = i1016;
                                    i96 = i96;
                                    unsafe9 = unsafe9;
                                    i93 = -1;
                                    i92 = 0;
                                    i4 = i4;
                                    i5 = i5;
                                    i97 = i29;
                                } else {
                                    zzdtVar3 = zzdtVar7;
                                    i25 = i100;
                                    i26 = i19 == true ? 1 : 0;
                                    i27 = i13;
                                    unsafe2 = unsafe9;
                                    i7 = i5;
                                    iZzh = iZzi;
                                    obj3 = obj6;
                                    unsafe = unsafe2;
                                    i16 = i27;
                                    zzdtVar2 = zzdtVar3;
                                    i10 = i26;
                                    i15 = i96;
                                    i14 = i25;
                                    i97 = i24;
                                    i6 = i4;
                                }
                                break;
                        }
                    } else {
                        zzdtVar4 = zzdtVar7;
                        i41 = i13;
                        unsafe4 = unsafe9;
                        i42 = i96;
                        if (iZzn == 27) {
                            i48 = iZzi;
                            zzdtVar2 = zzdtVar4;
                            unsafe5 = unsafe4;
                            if (iZzn <= 49) {
                                i49 = i100;
                                j4 = i18;
                                unsafe6 = zzb;
                                zzezVarZzd2 = (zzez) unsafe6.getObject(obj6, j3);
                                if (zzezVarZzd2.zzc()) {
                                    size3 = zzezVarZzd2.size();
                                    if (size3 == 0) {
                                        i86 = 10;
                                    } else {
                                        i86 = size3 + size3;
                                    }
                                    zzezVarZzd2 = zzezVarZzd2.zzd(i86);
                                    unsafe6.putObject(obj6, j3, zzezVarZzd2);
                                } else {
                                    i48 = i48;
                                }
                                zzezVar = zzezVarZzd2;
                                switch (iZzn) {
                                    case 18:
                                    case C24020c9.f164483J /* 35 */:
                                        bArr2 = bArr;
                                        i50 = i4;
                                        zzdtVar2 = zzdtVar2;
                                        i16 = i41;
                                        i51 = i49;
                                        i15 = i42;
                                        i52 = i48;
                                        unsafe = unsafe5;
                                        i53 = i19 == true ? 1 : 0;
                                        this = zzgaVar3;
                                        if (i17 == 2) {
                                            zzekVar2 = (zzek) zzezVar;
                                            iZzh = zzdu.zzh(bArr2, i52, zzdtVar2);
                                            i54 = zzdtVar2.zza + iZzh;
                                            while (iZzh < i54) {
                                                zzekVar2.zze(Double.longBitsToDouble(zzdu.zzn(bArr2, iZzh)));
                                                iZzh += 8;
                                            }
                                            if (iZzh != i54) {
                                                throw zzfb.zzf();
                                            }
                                        } else if (i17 == 1) {
                                            zzekVar = (zzek) zzezVar;
                                            zzekVar.zze(Double.longBitsToDouble(zzdu.zzn(bArr2, i52)));
                                            iZzh = i52 + 8;
                                            while (iZzh < i50) {
                                                iZzh3 = zzdu.zzh(bArr2, iZzh, zzdtVar2);
                                                if (i53 == zzdtVar2.zza) {
                                                    zzekVar.zze(Double.longBitsToDouble(zzdu.zzn(bArr2, iZzh3)));
                                                    iZzh = iZzh3 + 8;
                                                }
                                            }
                                        } else {
                                            iZzh = i52;
                                        }
                                        if (iZzh != i52) {
                                            unsafe9 = unsafe;
                                            i5 = i5;
                                            bArr7 = bArr2;
                                            zzgaVar3 = this;
                                            i4 = i50;
                                            i98 = i53;
                                            i94 = i51;
                                            i96 = i15;
                                            i95 = i16;
                                            i91 = 3;
                                            i93 = -1;
                                            i92 = 0;
                                            iZzg = iZzh;
                                            zzdtVar7 = zzdtVar2;
                                            obj6 = obj;
                                        } else {
                                            obj3 = obj;
                                            i7 = i5;
                                            i6 = i50;
                                            i10 = i53;
                                            i14 = i51;
                                        }
                                        break;
                                    case 19:
                                    case 36:
                                        bArr2 = bArr;
                                        i50 = i4;
                                        zzdtVar2 = zzdtVar2;
                                        i16 = i41;
                                        i51 = i49;
                                        i15 = i42;
                                        i52 = i48;
                                        unsafe = unsafe5;
                                        i53 = i19 == true ? 1 : 0;
                                        this = zzgaVar3;
                                        if (i17 == 2) {
                                            zzerVar2 = (zzer) zzezVar;
                                            iZzh = zzdu.zzh(bArr2, i52, zzdtVar2);
                                            i55 = zzdtVar2.zza + iZzh;
                                            while (iZzh < i55) {
                                                zzerVar2.zze(Float.intBitsToFloat(zzdu.zzb(bArr2, iZzh)));
                                                iZzh += 4;
                                            }
                                            if (iZzh != i55) {
                                                throw zzfb.zzf();
                                            }
                                        } else if (i17 == 5) {
                                            zzerVar = (zzer) zzezVar;
                                            zzerVar.zze(Float.intBitsToFloat(zzdu.zzb(bArr2, i52)));
                                            iZzh = i52 + 4;
                                            while (iZzh < i50) {
                                                iZzh4 = zzdu.zzh(bArr2, iZzh, zzdtVar2);
                                                if (i53 == zzdtVar2.zza) {
                                                    zzerVar.zze(Float.intBitsToFloat(zzdu.zzb(bArr2, iZzh4)));
                                                    iZzh = iZzh4 + 4;
                                                }
                                            }
                                        } else {
                                            iZzh = i52;
                                        }
                                        if (iZzh != i52) {
                                            unsafe9 = unsafe;
                                            i5 = i5;
                                            bArr7 = bArr2;
                                            zzgaVar3 = this;
                                            i4 = i50;
                                            i98 = i53;
                                            i94 = i51;
                                            i96 = i15;
                                            i95 = i16;
                                            i91 = 3;
                                            i93 = -1;
                                            i92 = 0;
                                            iZzg = iZzh;
                                            zzdtVar7 = zzdtVar2;
                                            obj6 = obj;
                                        } else {
                                            obj3 = obj;
                                            i7 = i5;
                                            i6 = i50;
                                            i10 = i53;
                                            i14 = i51;
                                        }
                                        break;
                                    case 20:
                                    case 21:
                                    case 37:
                                    case C24020c9.f164484K /* 38 */:
                                        bArr2 = bArr;
                                        i50 = i4;
                                        zzdtVar2 = zzdtVar2;
                                        i16 = i41;
                                        i51 = i49;
                                        i15 = i42;
                                        i52 = i48;
                                        unsafe = unsafe5;
                                        i53 = i19 == true ? 1 : 0;
                                        this = zzgaVar3;
                                        if (i17 == 2) {
                                            zzfmVar2 = (zzfm) zzezVar;
                                            iZzh = zzdu.zzh(bArr2, i52, zzdtVar2);
                                            i56 = zzdtVar2.zza + iZzh;
                                            while (iZzh < i56) {
                                                iZzh = zzdu.zzk(bArr2, iZzh, zzdtVar2);
                                                zzfmVar2.zze(zzdtVar2.zzb);
                                            }
                                            if (iZzh != i56) {
                                                throw zzfb.zzf();
                                            }
                                        } else if (i17 == 0) {
                                            zzfmVar = (zzfm) zzezVar;
                                            iZzh = zzdu.zzk(bArr2, i52, zzdtVar2);
                                            zzfmVar.zze(zzdtVar2.zzb);
                                            while (iZzh < i50) {
                                                iZzh5 = zzdu.zzh(bArr2, iZzh, zzdtVar2);
                                                if (i53 == zzdtVar2.zza) {
                                                    iZzh = zzdu.zzk(bArr2, iZzh5, zzdtVar2);
                                                    zzfmVar.zze(zzdtVar2.zzb);
                                                }
                                            }
                                        } else {
                                            iZzh = i52;
                                        }
                                        if (iZzh != i52) {
                                            unsafe9 = unsafe;
                                            i5 = i5;
                                            bArr7 = bArr2;
                                            zzgaVar3 = this;
                                            i4 = i50;
                                            i98 = i53;
                                            i94 = i51;
                                            i96 = i15;
                                            i95 = i16;
                                            i91 = 3;
                                            i93 = -1;
                                            i92 = 0;
                                            iZzg = iZzh;
                                            zzdtVar7 = zzdtVar2;
                                            obj6 = obj;
                                        } else {
                                            obj3 = obj;
                                            i7 = i5;
                                            i6 = i50;
                                            i10 = i53;
                                            i14 = i51;
                                        }
                                        break;
                                    case 22:
                                    case 29:
                                    case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                                    case 43:
                                        bArr3 = bArr;
                                        i57 = i4;
                                        zzgaVar = zzgaVar3;
                                        i58 = i19 == true ? 1 : 0;
                                        zzdtVar2 = zzdtVar2;
                                        i16 = i41;
                                        i51 = i49;
                                        i15 = i42;
                                        i52 = i48;
                                        unsafe = unsafe5;
                                        if (i17 == 2) {
                                            iZzf = zzdu.zzf(bArr3, i52, zzezVar, zzdtVar2);
                                            i53 = i58;
                                            bArr2 = bArr3;
                                            this = zzgaVar;
                                            iZzh = iZzf;
                                            i50 = i57;
                                        } else if (i17 == 0) {
                                            i53 = i58 == true ? 1 : 0;
                                            i50 = i57;
                                            iZzh = zzdu.zzj(i58 == true ? 1 : 0, bArr, i52, i4, zzezVar, zzdtVar);
                                            bArr2 = bArr3;
                                            this = zzgaVar;
                                        } else {
                                            i53 = i58 == true ? 1 : 0;
                                            i50 = i57;
                                            bArr2 = bArr3;
                                            this = zzgaVar;
                                            iZzh = i52;
                                        }
                                        if (iZzh != i52) {
                                            unsafe9 = unsafe;
                                            i5 = i5;
                                            bArr7 = bArr2;
                                            zzgaVar3 = this;
                                            i4 = i50;
                                            i98 = i53;
                                            i94 = i51;
                                            i96 = i15;
                                            i95 = i16;
                                            i91 = 3;
                                            i93 = -1;
                                            i92 = 0;
                                            iZzg = iZzh;
                                            zzdtVar7 = zzdtVar2;
                                            obj6 = obj;
                                        } else {
                                            obj3 = obj;
                                            i7 = i5;
                                            i6 = i50;
                                            i10 = i53;
                                            i14 = i51;
                                        }
                                        break;
                                    case 23:
                                    case 32:
                                    case 40:
                                    case 46:
                                        bArr3 = bArr;
                                        i57 = i4;
                                        zzgaVar = zzgaVar3;
                                        i58 = i19 == true ? 1 : 0;
                                        zzdtVar2 = zzdtVar2;
                                        i16 = i41;
                                        i51 = i49;
                                        i15 = i42;
                                        i52 = i48;
                                        unsafe = unsafe5;
                                        if (i17 == 2) {
                                            if (i17 == 1) {
                                                zzfmVar3 = (zzfm) zzezVar;
                                                zzfmVar3.zze(zzdu.zzn(bArr3, i52));
                                                iZzf = i52 + 8;
                                                while (iZzf < i57) {
                                                    iZzh6 = zzdu.zzh(bArr3, iZzf, zzdtVar2);
                                                    if (i58 == zzdtVar2.zza) {
                                                        i53 = i58;
                                                        bArr2 = bArr3;
                                                        this = zzgaVar;
                                                        iZzh = iZzf;
                                                        i50 = i57;
                                                        if (iZzh != i52) {
                                                            unsafe9 = unsafe;
                                                            i5 = i5;
                                                            bArr7 = bArr2;
                                                            zzgaVar3 = this;
                                                            i4 = i50;
                                                            i98 = i53;
                                                            i94 = i51;
                                                            i96 = i15;
                                                            i95 = i16;
                                                            i91 = 3;
                                                            i93 = -1;
                                                            i92 = 0;
                                                            iZzg = iZzh;
                                                            zzdtVar7 = zzdtVar2;
                                                            obj6 = obj;
                                                        } else {
                                                            obj3 = obj;
                                                            i7 = i5;
                                                            i6 = i50;
                                                            i10 = i53;
                                                            i14 = i51;
                                                        }
                                                    } else {
                                                        zzfmVar3.zze(zzdu.zzn(bArr3, iZzh6));
                                                        iZzf = iZzh6 + 8;
                                                    }
                                                    break;
                                                }
                                                i53 = i58;
                                                bArr2 = bArr3;
                                                this = zzgaVar;
                                                iZzh = iZzf;
                                                i50 = i57;
                                                if (iZzh != i52) {
                                                    unsafe9 = unsafe;
                                                    i5 = i5;
                                                    bArr7 = bArr2;
                                                    zzgaVar3 = this;
                                                    i4 = i50;
                                                    i98 = i53;
                                                    i94 = i51;
                                                    i96 = i15;
                                                    i95 = i16;
                                                    i91 = 3;
                                                    i93 = -1;
                                                    i92 = 0;
                                                    iZzg = iZzh;
                                                    zzdtVar7 = zzdtVar2;
                                                    obj6 = obj;
                                                } else {
                                                    obj3 = obj;
                                                    i7 = i5;
                                                    i6 = i50;
                                                    i10 = i53;
                                                    i14 = i51;
                                                }
                                            }
                                            i53 = i58;
                                            i50 = i57;
                                            bArr2 = bArr3;
                                            this = zzgaVar;
                                            iZzh = i52;
                                            if (iZzh != i52) {
                                                unsafe9 = unsafe;
                                                i5 = i5;
                                                bArr7 = bArr2;
                                                zzgaVar3 = this;
                                                i4 = i50;
                                                i98 = i53;
                                                i94 = i51;
                                                i96 = i15;
                                                i95 = i16;
                                                i91 = 3;
                                                i93 = -1;
                                                i92 = 0;
                                                iZzg = iZzh;
                                                zzdtVar7 = zzdtVar2;
                                                obj6 = obj;
                                            } else {
                                                obj3 = obj;
                                                i7 = i5;
                                                i6 = i50;
                                                i10 = i53;
                                                i14 = i51;
                                            }
                                            break;
                                        } else {
                                            zzfmVar4 = (zzfm) zzezVar;
                                            iZzh = zzdu.zzh(bArr3, i52, zzdtVar2);
                                            i59 = zzdtVar2.zza + iZzh;
                                            while (iZzh < i59) {
                                                zzfmVar4.zze(zzdu.zzn(bArr3, iZzh));
                                                iZzh += 8;
                                            }
                                            if (iZzh != i59) {
                                                throw zzfb.zzf();
                                            }
                                            i53 = i58;
                                            i50 = i57;
                                            bArr2 = bArr3;
                                            this = zzgaVar;
                                            if (iZzh != i52) {
                                                unsafe9 = unsafe;
                                                i5 = i5;
                                                bArr7 = bArr2;
                                                zzgaVar3 = this;
                                                i4 = i50;
                                                i98 = i53;
                                                i94 = i51;
                                                i96 = i15;
                                                i95 = i16;
                                                i91 = 3;
                                                i93 = -1;
                                                i92 = 0;
                                                iZzg = iZzh;
                                                zzdtVar7 = zzdtVar2;
                                                obj6 = obj;
                                            } else {
                                                obj3 = obj;
                                                i7 = i5;
                                                i6 = i50;
                                                i10 = i53;
                                                i14 = i51;
                                            }
                                        }
                                        break;
                                    case 24:
                                    case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                                    case 41:
                                    case 45:
                                        bArr3 = bArr;
                                        i57 = i4;
                                        zzgaVar = zzgaVar3;
                                        i58 = i19 == true ? 1 : 0;
                                        zzdtVar2 = zzdtVar2;
                                        i16 = i41;
                                        i51 = i49;
                                        i15 = i42;
                                        i52 = i48;
                                        unsafe = unsafe5;
                                        if (i17 == 2) {
                                            if (i17 == 5) {
                                                zzewVar = (zzew) zzezVar;
                                                zzewVar.zze(zzdu.zzb(bArr3, i52));
                                                iZzh = i52 + 4;
                                                while (iZzh < i57) {
                                                    iZzh7 = zzdu.zzh(bArr3, iZzh, zzdtVar2);
                                                    if (i58 == zzdtVar2.zza) {
                                                        zzewVar.zze(zzdu.zzb(bArr3, iZzh7));
                                                        iZzh = iZzh7 + 4;
                                                    }
                                                }
                                            }
                                            i53 = i58;
                                            i50 = i57;
                                            bArr2 = bArr3;
                                            this = zzgaVar;
                                            iZzh = i52;
                                            if (iZzh != i52) {
                                                unsafe9 = unsafe;
                                                i5 = i5;
                                                bArr7 = bArr2;
                                                zzgaVar3 = this;
                                                i4 = i50;
                                                i98 = i53;
                                                i94 = i51;
                                                i96 = i15;
                                                i95 = i16;
                                                i91 = 3;
                                                i93 = -1;
                                                i92 = 0;
                                                iZzg = iZzh;
                                                zzdtVar7 = zzdtVar2;
                                                obj6 = obj;
                                            } else {
                                                obj3 = obj;
                                                i7 = i5;
                                                i6 = i50;
                                                i10 = i53;
                                                i14 = i51;
                                            }
                                        } else {
                                            zzewVar2 = (zzew) zzezVar;
                                            iZzh = zzdu.zzh(bArr3, i52, zzdtVar2);
                                            i60 = zzdtVar2.zza + iZzh;
                                            while (iZzh < i60) {
                                                zzewVar2.zze(zzdu.zzb(bArr3, iZzh));
                                                iZzh += 4;
                                            }
                                            if (iZzh != i60) {
                                                throw zzfb.zzf();
                                            }
                                        }
                                        i53 = i58;
                                        i50 = i57;
                                        bArr2 = bArr3;
                                        this = zzgaVar;
                                        if (iZzh != i52) {
                                            unsafe9 = unsafe;
                                            i5 = i5;
                                            bArr7 = bArr2;
                                            zzgaVar3 = this;
                                            i4 = i50;
                                            i98 = i53;
                                            i94 = i51;
                                            i96 = i15;
                                            i95 = i16;
                                            i91 = 3;
                                            i93 = -1;
                                            i92 = 0;
                                            iZzg = iZzh;
                                            zzdtVar7 = zzdtVar2;
                                            obj6 = obj;
                                        } else {
                                            obj3 = obj;
                                            i7 = i5;
                                            i6 = i50;
                                            i10 = i53;
                                            i14 = i51;
                                        }
                                        break;
                                    case 25:
                                    case 42:
                                        bArr3 = bArr;
                                        i57 = i4;
                                        zzgaVar = zzgaVar3;
                                        i58 = i19 == true ? 1 : 0;
                                        zzdtVar2 = zzdtVar2;
                                        i16 = i41;
                                        i51 = i49;
                                        i15 = i42;
                                        i52 = i48;
                                        unsafe = unsafe5;
                                        if (i17 == 2) {
                                            if (i17 == 0) {
                                                zzdvVar = (zzdv) zzezVar;
                                                iZzh = zzdu.zzk(bArr3, i52, zzdtVar2);
                                                if (zzdtVar2.zzb != 0) {
                                                    z3 = true;
                                                } else {
                                                    z3 = false;
                                                }
                                                zzdvVar.zze(z3);
                                                while (iZzh < i57) {
                                                    iZzh8 = zzdu.zzh(bArr3, iZzh, zzdtVar2);
                                                    if (i58 == zzdtVar2.zza) {
                                                        iZzh = zzdu.zzk(bArr3, iZzh8, zzdtVar2);
                                                        if (zzdtVar2.zzb != 0) {
                                                            z4 = true;
                                                        } else {
                                                            z4 = false;
                                                        }
                                                        zzdvVar.zze(z4);
                                                    }
                                                }
                                            }
                                            i53 = i58;
                                            i50 = i57;
                                            bArr2 = bArr3;
                                            this = zzgaVar;
                                            iZzh = i52;
                                            if (iZzh != i52) {
                                                unsafe9 = unsafe;
                                                i5 = i5;
                                                bArr7 = bArr2;
                                                zzgaVar3 = this;
                                                i4 = i50;
                                                i98 = i53;
                                                i94 = i51;
                                                i96 = i15;
                                                i95 = i16;
                                                i91 = 3;
                                                i93 = -1;
                                                i92 = 0;
                                                iZzg = iZzh;
                                                zzdtVar7 = zzdtVar2;
                                                obj6 = obj;
                                            } else {
                                                obj3 = obj;
                                                i7 = i5;
                                                i6 = i50;
                                                i10 = i53;
                                                i14 = i51;
                                            }
                                        } else {
                                            zzdvVar2 = (zzdv) zzezVar;
                                            iZzh = zzdu.zzh(bArr3, i52, zzdtVar2);
                                            i61 = zzdtVar2.zza + iZzh;
                                            while (iZzh < i61) {
                                                iZzh = zzdu.zzk(bArr3, iZzh, zzdtVar2);
                                                if (zzdtVar2.zzb != 0) {
                                                    z5 = true;
                                                } else {
                                                    z5 = false;
                                                }
                                                zzdvVar2.zze(z5);
                                            }
                                            if (iZzh != i61) {
                                                throw zzfb.zzf();
                                            }
                                        }
                                        i53 = i58;
                                        i50 = i57;
                                        bArr2 = bArr3;
                                        this = zzgaVar;
                                        if (iZzh != i52) {
                                            unsafe9 = unsafe;
                                            i5 = i5;
                                            bArr7 = bArr2;
                                            zzgaVar3 = this;
                                            i4 = i50;
                                            i98 = i53;
                                            i94 = i51;
                                            i96 = i15;
                                            i95 = i16;
                                            i91 = 3;
                                            i93 = -1;
                                            i92 = 0;
                                            iZzg = iZzh;
                                            zzdtVar7 = zzdtVar2;
                                            obj6 = obj;
                                        } else {
                                            obj3 = obj;
                                            i7 = i5;
                                            i6 = i50;
                                            i10 = i53;
                                            i14 = i51;
                                        }
                                        break;
                                    case 26:
                                        bArr3 = bArr;
                                        i57 = i4;
                                        zzgaVar = zzgaVar3;
                                        i58 = i19 == true ? 1 : 0;
                                        zzdtVar2 = zzdtVar2;
                                        i16 = i41;
                                        i51 = i49;
                                        i15 = i42;
                                        i52 = i48;
                                        unsafe = unsafe5;
                                        if (i17 == 2) {
                                            if ((536870912 & j4) == 0) {
                                                iZzf = zzdu.zzh(bArr3, i52, zzdtVar2);
                                                i66 = zzdtVar2.zza;
                                                if (i66 >= 0) {
                                                    throw zzfb.zzc();
                                                }
                                                if (i66 == 0) {
                                                    zzezVar.add("");
                                                } else {
                                                    zzezVar.add(new String(bArr3, iZzf, i66, zzfa.zzb));
                                                    iZzf += i66;
                                                }
                                                while (iZzf < i57) {
                                                    iZzh10 = zzdu.zzh(bArr3, iZzf, zzdtVar2);
                                                    if (i58 == zzdtVar2.zza) {
                                                        iZzf = zzdu.zzh(bArr3, iZzh10, zzdtVar2);
                                                        i67 = zzdtVar2.zza;
                                                        if (i67 >= 0) {
                                                            throw zzfb.zzc();
                                                        }
                                                        if (i67 == 0) {
                                                            zzezVar.add("");
                                                        } else {
                                                            zzezVar.add(new String(bArr3, iZzf, i67, zzfa.zzb));
                                                            iZzf += i67;
                                                        }
                                                    }
                                                }
                                            } else {
                                                iZzf = zzdu.zzh(bArr3, i52, zzdtVar2);
                                                i62 = zzdtVar2.zza;
                                                if (i62 >= 0) {
                                                    throw zzfb.zzc();
                                                }
                                                if (i62 == 0) {
                                                    zzezVar.add("");
                                                } else {
                                                    i63 = iZzf + i62;
                                                    if (zzhn.zzc(bArr3, iZzf, i63)) {
                                                        throw zzfb.zzb();
                                                    }
                                                    zzezVar.add(new String(bArr3, iZzf, i62, zzfa.zzb));
                                                    iZzf = i63;
                                                }
                                                while (iZzf < i57) {
                                                    iZzh9 = zzdu.zzh(bArr3, iZzf, zzdtVar2);
                                                    if (i58 == zzdtVar2.zza) {
                                                        iZzf = zzdu.zzh(bArr3, iZzh9, zzdtVar2);
                                                        i64 = zzdtVar2.zza;
                                                        if (i64 >= 0) {
                                                            throw zzfb.zzc();
                                                        }
                                                        if (i64 == 0) {
                                                            zzezVar.add("");
                                                        } else {
                                                            i65 = iZzf + i64;
                                                            if (zzhn.zzc(bArr3, iZzf, i65)) {
                                                                throw zzfb.zzb();
                                                            }
                                                            zzezVar.add(new String(bArr3, iZzf, i64, zzfa.zzb));
                                                            iZzf = i65;
                                                        }
                                                    }
                                                }
                                            }
                                            i53 = i58;
                                            bArr2 = bArr3;
                                            this = zzgaVar;
                                            iZzh = iZzf;
                                            i50 = i57;
                                            if (iZzh != i52) {
                                                unsafe9 = unsafe;
                                                i5 = i5;
                                                bArr7 = bArr2;
                                                zzgaVar3 = this;
                                                i4 = i50;
                                                i98 = i53;
                                                i94 = i51;
                                                i96 = i15;
                                                i95 = i16;
                                                i91 = 3;
                                                i93 = -1;
                                                i92 = 0;
                                                iZzg = iZzh;
                                                zzdtVar7 = zzdtVar2;
                                                obj6 = obj;
                                            } else {
                                                obj3 = obj;
                                                i7 = i5;
                                                i6 = i50;
                                                i10 = i53;
                                                i14 = i51;
                                            }
                                        }
                                        i53 = i58;
                                        i50 = i57;
                                        bArr2 = bArr3;
                                        this = zzgaVar;
                                        iZzh = i52;
                                        if (iZzh != i52) {
                                            unsafe9 = unsafe;
                                            i5 = i5;
                                            bArr7 = bArr2;
                                            zzgaVar3 = this;
                                            i4 = i50;
                                            i98 = i53;
                                            i94 = i51;
                                            i96 = i15;
                                            i95 = i16;
                                            i91 = 3;
                                            i93 = -1;
                                            i92 = 0;
                                            iZzg = iZzh;
                                            zzdtVar7 = zzdtVar2;
                                            obj6 = obj;
                                        } else {
                                            obj3 = obj;
                                            i7 = i5;
                                            i6 = i50;
                                            i10 = i53;
                                            i14 = i51;
                                        }
                                        break;
                                    case 27:
                                        bArr4 = bArr;
                                        i68 = i4;
                                        i69 = i19 == true ? 1 : 0;
                                        i15 = i42;
                                        i52 = i48;
                                        unsafe = unsafe5;
                                        if (i17 == 2) {
                                            zzgaVar = this;
                                            bArr3 = bArr4;
                                            i57 = i68;
                                            zzdtVar2 = zzdtVar2;
                                            i16 = i41;
                                            iZzf = zzdu.zze(zzgaVar.zzr(i41), i69 == true ? 1 : 0, bArr, i52, i4, zzezVar, zzdtVar);
                                            i53 = i69 == true ? 1 : 0;
                                            i51 = i49;
                                            bArr2 = bArr3;
                                            this = zzgaVar;
                                            iZzh = iZzf;
                                            i50 = i57;
                                            if (iZzh != i52) {
                                                unsafe9 = unsafe;
                                                i5 = i5;
                                                bArr7 = bArr2;
                                                zzgaVar3 = this;
                                                i4 = i50;
                                                i98 = i53;
                                                i94 = i51;
                                                i96 = i15;
                                                i95 = i16;
                                                i91 = 3;
                                                i93 = -1;
                                                i92 = 0;
                                                iZzg = iZzh;
                                                zzdtVar7 = zzdtVar2;
                                                obj6 = obj;
                                            } else {
                                                obj3 = obj;
                                                i7 = i5;
                                                i6 = i50;
                                                i10 = i53;
                                                i14 = i51;
                                            }
                                        } else {
                                            i16 = i41;
                                            i51 = i49;
                                            bArr2 = bArr4;
                                            i50 = i68;
                                            i53 = i69;
                                            iZzh = i52;
                                            if (iZzh != i52) {
                                                unsafe9 = unsafe;
                                                i5 = i5;
                                                bArr7 = bArr2;
                                                zzgaVar3 = this;
                                                i4 = i50;
                                                i98 = i53;
                                                i94 = i51;
                                                i96 = i15;
                                                i95 = i16;
                                                i91 = 3;
                                                i93 = -1;
                                                i92 = 0;
                                                iZzg = iZzh;
                                                zzdtVar7 = zzdtVar2;
                                                obj6 = obj;
                                            } else {
                                                obj3 = obj;
                                                i7 = i5;
                                                i6 = i50;
                                                i10 = i53;
                                                i14 = i51;
                                            }
                                        }
                                        break;
                                    case Service.MONITORING_FIELD_NUMBER /* 28 */:
                                        bArr4 = bArr;
                                        i68 = i4;
                                        i69 = i19 == true ? 1 : 0;
                                        i15 = i42;
                                        i52 = i48;
                                        unsafe = unsafe5;
                                        if (i17 == 2) {
                                            iZzh11 = zzdu.zzh(bArr4, i52, zzdtVar2);
                                            i70 = zzdtVar2.zza;
                                            if (i70 >= 0) {
                                                throw zzfb.zzc();
                                            }
                                            if (i70 <= bArr4.length - iZzh11) {
                                                throw zzfb.zzf();
                                            }
                                            if (i70 == 0) {
                                                zzezVar.add(zzef.zzb);
                                            } else {
                                                zzezVar.add(zzef.zzk(bArr4, iZzh11, i70));
                                                iZzh11 += i70;
                                            }
                                            while (iZzh11 < i68) {
                                                iZzh12 = zzdu.zzh(bArr4, iZzh11, zzdtVar2);
                                                if (i69 == zzdtVar2.zza) {
                                                    this = this;
                                                    iZzh = iZzh11;
                                                    i16 = i41;
                                                    zzdtVar2 = zzdtVar2;
                                                    i51 = i49;
                                                    bArr2 = bArr4;
                                                    i50 = i68;
                                                    i53 = i69 == true ? 1 : 0;
                                                    if (iZzh != i52) {
                                                        unsafe9 = unsafe;
                                                        i5 = i5;
                                                        bArr7 = bArr2;
                                                        zzgaVar3 = this;
                                                        i4 = i50;
                                                        i98 = i53;
                                                        i94 = i51;
                                                        i96 = i15;
                                                        i95 = i16;
                                                        i91 = 3;
                                                        i93 = -1;
                                                        i92 = 0;
                                                        iZzg = iZzh;
                                                        zzdtVar7 = zzdtVar2;
                                                        obj6 = obj;
                                                    } else {
                                                        obj3 = obj;
                                                        i7 = i5;
                                                        i6 = i50;
                                                        i10 = i53;
                                                        i14 = i51;
                                                    }
                                                    break;
                                                } else {
                                                    iZzh11 = zzdu.zzh(bArr4, iZzh12, zzdtVar2);
                                                    i71 = zzdtVar2.zza;
                                                    if (i71 >= 0) {
                                                        throw zzfb.zzc();
                                                    }
                                                    if (i71 <= bArr4.length - iZzh11) {
                                                        throw zzfb.zzf();
                                                    }
                                                    if (i71 == 0) {
                                                        zzezVar.add(zzef.zzb);
                                                    } else {
                                                        zzezVar.add(zzef.zzk(bArr4, iZzh11, i71));
                                                        iZzh11 += i71;
                                                    }
                                                }
                                            }
                                            this = this;
                                            iZzh = iZzh11;
                                            i16 = i41;
                                            zzdtVar2 = zzdtVar2;
                                            i51 = i49;
                                            bArr2 = bArr4;
                                            i50 = i68;
                                            i53 = i69 == true ? 1 : 0;
                                            if (iZzh != i52) {
                                                unsafe9 = unsafe;
                                                i5 = i5;
                                                bArr7 = bArr2;
                                                zzgaVar3 = this;
                                                i4 = i50;
                                                i98 = i53;
                                                i94 = i51;
                                                i96 = i15;
                                                i95 = i16;
                                                i91 = 3;
                                                i93 = -1;
                                                i92 = 0;
                                                iZzg = iZzh;
                                                zzdtVar7 = zzdtVar2;
                                                obj6 = obj;
                                            } else {
                                                obj3 = obj;
                                                i7 = i5;
                                                i6 = i50;
                                                i10 = i53;
                                                i14 = i51;
                                            }
                                        } else {
                                            i16 = i41;
                                            i51 = i49;
                                            bArr2 = bArr4;
                                            i50 = i68;
                                            i53 = i69;
                                            iZzh = i52;
                                            if (iZzh != i52) {
                                                unsafe9 = unsafe;
                                                i5 = i5;
                                                bArr7 = bArr2;
                                                zzgaVar3 = this;
                                                i4 = i50;
                                                i98 = i53;
                                                i94 = i51;
                                                i96 = i15;
                                                i95 = i16;
                                                i91 = 3;
                                                i93 = -1;
                                                i92 = 0;
                                                iZzg = iZzh;
                                                zzdtVar7 = zzdtVar2;
                                                obj6 = obj;
                                            } else {
                                                obj3 = obj;
                                                i7 = i5;
                                                i6 = i50;
                                                i10 = i53;
                                                i14 = i51;
                                            }
                                        }
                                        break;
                                    case 30:
                                    case 44:
                                        bArr5 = bArr;
                                        i72 = i4;
                                        i73 = i19 == true ? 1 : 0;
                                        i15 = i42;
                                        i52 = i48;
                                        unsafe = unsafe5;
                                        i74 = i41;
                                        if (i17 == 2) {
                                            iZzj = zzdu.zzf(bArr5, i52, zzezVar, zzdtVar2);
                                        } else if (i17 == 0) {
                                            this = this;
                                            bArr2 = bArr5;
                                            i50 = i72;
                                            i16 = i74;
                                            zzdtVar2 = zzdtVar2;
                                            i51 = i49;
                                            i53 = i73;
                                            iZzh = i52;
                                            if (iZzh != i52) {
                                                unsafe9 = unsafe;
                                                i5 = i5;
                                                bArr7 = bArr2;
                                                zzgaVar3 = this;
                                                i4 = i50;
                                                i98 = i53;
                                                i94 = i51;
                                                i96 = i15;
                                                i95 = i16;
                                                i91 = 3;
                                                i93 = -1;
                                                i92 = 0;
                                                iZzg = iZzh;
                                                zzdtVar7 = zzdtVar2;
                                                obj6 = obj;
                                            } else {
                                                obj3 = obj;
                                                i7 = i5;
                                                i6 = i50;
                                                i10 = i53;
                                                i14 = i51;
                                            }
                                        } else {
                                            iZzj = zzdu.zzj(i73 == true ? 1 : 0, bArr, i52, i4, zzezVar, zzdtVar);
                                        }
                                        zzeyVarZzq = zzgaVar3.zzq(i74);
                                        zzgzVar = zzgaVar3.zzl;
                                        int i1017 = zzgk.zza;
                                        if (zzeyVarZzq != null) {
                                            i75 = iZzj;
                                            i76 = i49;
                                        } else if (zzezVar instanceof RandomAccess) {
                                            size2 = zzezVar.size();
                                            objZzc2 = null;
                                            i77 = 0;
                                            i78 = 0;
                                            while (i77 < size2) {
                                                int i1018 = iZzj;
                                                num = (Integer) zzezVar.get(i77);
                                                iIntValue2 = num.intValue();
                                                if (zzeyVarZzq.zza()) {
                                                    if (i77 != i78) {
                                                        zzezVar.set(i78, num);
                                                    }
                                                    i78++;
                                                    i79 = i49;
                                                } else {
                                                    i79 = i49;
                                                    objZzc2 = zzgk.zzc(obj6, i79, iIntValue2, objZzc2, zzgzVar);
                                                }
                                                i77++;
                                                i49 = i79;
                                                iZzj = i1018;
                                            }
                                            i75 = iZzj;
                                            i76 = i49;
                                            if (i78 != size2) {
                                                zzezVar.subList(i78, size2).clear();
                                            }
                                        } else {
                                            i75 = iZzj;
                                            i76 = i49;
                                            it = zzezVar.iterator();
                                            objZzc = null;
                                            while (it.hasNext()) {
                                                iIntValue = ((Integer) it.next()).intValue();
                                                if (!zzeyVarZzq.zza()) {
                                                    objZzc = zzgk.zzc(obj6, i76, iIntValue, objZzc, zzgzVar);
                                                    it.remove();
                                                }
                                            }
                                        }
                                        this = this;
                                        iZzh = i75;
                                        i51 = i76;
                                        bArr2 = bArr5;
                                        i50 = i72;
                                        i16 = i74;
                                        i53 = i73;
                                        if (iZzh != i52) {
                                            unsafe9 = unsafe;
                                            i5 = i5;
                                            bArr7 = bArr2;
                                            zzgaVar3 = this;
                                            i4 = i50;
                                            i98 = i53;
                                            i94 = i51;
                                            i96 = i15;
                                            i95 = i16;
                                            i91 = 3;
                                            i93 = -1;
                                            i92 = 0;
                                            iZzg = iZzh;
                                            zzdtVar7 = zzdtVar2;
                                            obj6 = obj;
                                        } else {
                                            obj3 = obj;
                                            i7 = i5;
                                            i6 = i50;
                                            i10 = i53;
                                            i14 = i51;
                                        }
                                        break;
                                    case 33:
                                    case 47:
                                        bArr5 = bArr;
                                        i72 = i4;
                                        i73 = i19 == true ? 1 : 0;
                                        i15 = i42;
                                        i52 = i48;
                                        unsafe = unsafe5;
                                        i74 = i41;
                                        if (i17 == 2) {
                                            if (i17 == 0) {
                                                zzewVar3 = (zzew) zzezVar;
                                                iZzh13 = zzdu.zzh(bArr5, i52, zzdtVar2);
                                                zzewVar3.zze(zzej.zzb(zzdtVar2.zza));
                                                while (iZzh13 < i72) {
                                                    iZzh14 = zzdu.zzh(bArr5, iZzh13, zzdtVar2);
                                                    if (i73 == zzdtVar2.zza) {
                                                        iZzh13 = zzdu.zzh(bArr5, iZzh14, zzdtVar2);
                                                        zzewVar3.zze(zzej.zzb(zzdtVar2.zza));
                                                    }
                                                }
                                            }
                                            this = zzgaVar3;
                                            bArr2 = bArr5;
                                            i50 = i72;
                                            i16 = i74;
                                            zzdtVar2 = zzdtVar2;
                                            i51 = i49;
                                            i53 = i73;
                                            iZzh = i52;
                                            if (iZzh != i52) {
                                                unsafe9 = unsafe;
                                                i5 = i5;
                                                bArr7 = bArr2;
                                                zzgaVar3 = this;
                                                i4 = i50;
                                                i98 = i53;
                                                i94 = i51;
                                                i96 = i15;
                                                i95 = i16;
                                                i91 = 3;
                                                i93 = -1;
                                                i92 = 0;
                                                iZzg = iZzh;
                                                zzdtVar7 = zzdtVar2;
                                                obj6 = obj;
                                            } else {
                                                obj3 = obj;
                                                i7 = i5;
                                                i6 = i50;
                                                i10 = i53;
                                                i14 = i51;
                                            }
                                        } else {
                                            zzewVar4 = (zzew) zzezVar;
                                            iZzh13 = zzdu.zzh(bArr5, i52, zzdtVar2);
                                            i80 = zzdtVar2.zza + iZzh13;
                                            while (iZzh13 < i80) {
                                                iZzh13 = zzdu.zzh(bArr5, iZzh13, zzdtVar2);
                                                zzewVar4.zze(zzej.zzb(zzdtVar2.zza));
                                            }
                                            if (iZzh13 != i80) {
                                                throw zzfb.zzf();
                                            }
                                        }
                                        this = zzgaVar3;
                                        iZzh = iZzh13;
                                        bArr2 = bArr5;
                                        i50 = i72;
                                        i16 = i74;
                                        i51 = i49;
                                        i53 = i73;
                                        if (iZzh != i52) {
                                            unsafe9 = unsafe;
                                            i5 = i5;
                                            bArr7 = bArr2;
                                            zzgaVar3 = this;
                                            i4 = i50;
                                            i98 = i53;
                                            i94 = i51;
                                            i96 = i15;
                                            i95 = i16;
                                            i91 = 3;
                                            i93 = -1;
                                            i92 = 0;
                                            iZzg = iZzh;
                                            zzdtVar7 = zzdtVar2;
                                            obj6 = obj;
                                        } else {
                                            obj3 = obj;
                                            i7 = i5;
                                            i6 = i50;
                                            i10 = i53;
                                            i14 = i51;
                                        }
                                        break;
                                    case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                                    case 48:
                                        bArr5 = bArr;
                                        i72 = i4;
                                        i73 = i19 == true ? 1 : 0;
                                        i15 = i42;
                                        i52 = i48;
                                        unsafe = unsafe5;
                                        i74 = i41;
                                        if (i17 == 2) {
                                            if (i17 == 0) {
                                                zzfmVar5 = (zzfm) zzezVar;
                                                iZzh13 = zzdu.zzk(bArr5, i52, zzdtVar2);
                                                zzfmVar5.zze(zzej.zzc(zzdtVar2.zzb));
                                                while (iZzh13 < i72) {
                                                    iZzh15 = zzdu.zzh(bArr5, iZzh13, zzdtVar2);
                                                    if (i73 == zzdtVar2.zza) {
                                                        iZzh13 = zzdu.zzk(bArr5, iZzh15, zzdtVar2);
                                                        zzfmVar5.zze(zzej.zzc(zzdtVar2.zzb));
                                                    }
                                                }
                                            }
                                            this = zzgaVar3;
                                            bArr2 = bArr5;
                                            i50 = i72;
                                            i16 = i74;
                                            zzdtVar2 = zzdtVar2;
                                            i51 = i49;
                                            i53 = i73;
                                            iZzh = i52;
                                            if (iZzh != i52) {
                                                unsafe9 = unsafe;
                                                i5 = i5;
                                                bArr7 = bArr2;
                                                zzgaVar3 = this;
                                                i4 = i50;
                                                i98 = i53;
                                                i94 = i51;
                                                i96 = i15;
                                                i95 = i16;
                                                i91 = 3;
                                                i93 = -1;
                                                i92 = 0;
                                                iZzg = iZzh;
                                                zzdtVar7 = zzdtVar2;
                                                obj6 = obj;
                                            } else {
                                                obj3 = obj;
                                                i7 = i5;
                                                i6 = i50;
                                                i10 = i53;
                                                i14 = i51;
                                            }
                                        } else {
                                            zzfmVar6 = (zzfm) zzezVar;
                                            iZzh13 = zzdu.zzh(bArr5, i52, zzdtVar2);
                                            i81 = zzdtVar2.zza + iZzh13;
                                            while (iZzh13 < i81) {
                                                iZzh13 = zzdu.zzk(bArr5, iZzh13, zzdtVar2);
                                                zzfmVar6.zze(zzej.zzc(zzdtVar2.zzb));
                                            }
                                            if (iZzh13 != i81) {
                                                throw zzfb.zzf();
                                            }
                                        }
                                        this = zzgaVar3;
                                        iZzh = iZzh13;
                                        bArr2 = bArr5;
                                        i50 = i72;
                                        i16 = i74;
                                        i51 = i49;
                                        i53 = i73;
                                        if (iZzh != i52) {
                                            unsafe9 = unsafe;
                                            i5 = i5;
                                            bArr7 = bArr2;
                                            zzgaVar3 = this;
                                            i4 = i50;
                                            i98 = i53;
                                            i94 = i51;
                                            i96 = i15;
                                            i95 = i16;
                                            i91 = 3;
                                            i93 = -1;
                                            i92 = 0;
                                            iZzg = iZzh;
                                            zzdtVar7 = zzdtVar2;
                                            obj6 = obj;
                                        } else {
                                            obj3 = obj;
                                            i7 = i5;
                                            i6 = i50;
                                            i10 = i53;
                                            i14 = i51;
                                        }
                                        break;
                                    default:
                                        if (i17 == 3) {
                                            zzgiVarZzr = zzgaVar3.zzr(i41);
                                            i82 = ((i19 == true ? 1 : 0) & (-8)) | 4;
                                            i15 = i42;
                                            int i111 = i48;
                                            i73 = i19 == true ? 1 : 0;
                                            i83 = i41;
                                            i52 = i111;
                                            iZzh13 = zzdu.zzc(zzgiVarZzr, bArr, i111, i4, i82, zzdtVar);
                                            zzezVar.add(zzdtVar2.zzc);
                                            i84 = i4;
                                            while (true) {
                                                if (iZzh13 < i84) {
                                                    i85 = i83;
                                                    iZzh16 = zzdu.zzh(bArr, iZzh13, zzdtVar2);
                                                    if (i73 == zzdtVar2.zza) {
                                                        iZzh13 = zzdu.zzc(zzgiVarZzr, bArr, iZzh16, i4, i82, zzdtVar);
                                                        zzezVar.add(zzdtVar2.zzc);
                                                        i84 = i84;
                                                        i83 = i85;
                                                        i82 = i82;
                                                        unsafe5 = unsafe5;
                                                    } else {
                                                        bArr5 = bArr;
                                                        i72 = i84;
                                                        unsafe = unsafe5;
                                                        i74 = i85;
                                                    }
                                                } else {
                                                    bArr5 = bArr;
                                                    i72 = i84;
                                                    unsafe = unsafe5;
                                                    i74 = i83;
                                                }
                                            }
                                            this = zzgaVar3;
                                            iZzh = iZzh13;
                                            bArr2 = bArr5;
                                            i50 = i72;
                                            i16 = i74;
                                            i51 = i49;
                                            i53 = i73;
                                            if (iZzh != i52) {
                                                unsafe9 = unsafe;
                                                i5 = i5;
                                                bArr7 = bArr2;
                                                zzgaVar3 = this;
                                                i4 = i50;
                                                i98 = i53;
                                                i94 = i51;
                                                i96 = i15;
                                                i95 = i16;
                                                i91 = 3;
                                                i93 = -1;
                                                i92 = 0;
                                                iZzg = iZzh;
                                                zzdtVar7 = zzdtVar2;
                                                obj6 = obj;
                                            } else {
                                                obj3 = obj;
                                                i7 = i5;
                                                i6 = i50;
                                                i10 = i53;
                                                i14 = i51;
                                            }
                                        } else {
                                            i15 = i42;
                                            i52 = i48;
                                            unsafe = unsafe5;
                                            bArr2 = bArr;
                                            i50 = i4;
                                            i16 = i41;
                                            zzdtVar2 = zzdtVar2;
                                            i51 = i49;
                                            i53 = i19 == true ? 1 : 0;
                                            this = zzgaVar3;
                                            iZzh = i52;
                                            if (iZzh != i52) {
                                                unsafe9 = unsafe;
                                                i5 = i5;
                                                bArr7 = bArr2;
                                                zzgaVar3 = this;
                                                i4 = i50;
                                                i98 = i53;
                                                i94 = i51;
                                                i96 = i15;
                                                i95 = i16;
                                                i91 = 3;
                                                i93 = -1;
                                                i92 = 0;
                                                iZzg = iZzh;
                                                zzdtVar7 = zzdtVar2;
                                                obj6 = obj;
                                            } else {
                                                obj3 = obj;
                                                i7 = i5;
                                                i6 = i50;
                                                i10 = i53;
                                                i14 = i51;
                                            }
                                        }
                                        break;
                                }
                            } else {
                                i15 = i42;
                                unsafe = unsafe5;
                                bArr6 = bArr;
                                i45 = i19 == true ? 1 : 0;
                                i43 = i48;
                                i44 = i100;
                                zzgaVar2 = zzgaVar3;
                                if (iZzn == 50) {
                                    i87 = i41;
                                    unsafe8 = zzb;
                                    j5 = iArr[i87 + 2] & 1048575;
                                    switch (iZzn) {
                                        case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                                            obj3 = obj;
                                            i87 = i87;
                                            i14 = i44;
                                            zzdtVar2 = zzdtVar;
                                            i6 = i4;
                                            i10 = i45 == true ? 1 : 0;
                                            if (i17 == 1) {
                                                unsafe8.putObject(obj3, j3, Double.valueOf(Double.longBitsToDouble(zzdu.zzn(bArr6, i43))));
                                                iZzh = i43 + 8;
                                                unsafe8.putInt(obj3, j5, i14);
                                            } else {
                                                iZzh = i43;
                                            }
                                            if (iZzh != i43) {
                                                unsafe9 = unsafe;
                                                i5 = i5;
                                                i94 = i14;
                                                bArr7 = bArr6;
                                                iZzg = iZzh;
                                                zzdtVar7 = zzdtVar2;
                                                i4 = i6;
                                                i98 = i10 == true ? 1 : 0;
                                                i95 = i87;
                                                i96 = i15;
                                                i91 = 3;
                                                i93 = -1;
                                                i92 = 0;
                                                zzgaVar3 = this;
                                                obj6 = obj3;
                                            } else {
                                                i7 = i5;
                                                i16 = i87;
                                            }
                                            break;
                                        case IronSourceConstants.SET_USER_ID /* 52 */:
                                            obj3 = obj;
                                            i87 = i87;
                                            i14 = i44;
                                            zzdtVar2 = zzdtVar;
                                            i6 = i4;
                                            i10 = i45 == true ? 1 : 0;
                                            if (i17 == 5) {
                                                unsafe8.putObject(obj3, j3, Float.valueOf(Float.intBitsToFloat(zzdu.zzb(bArr6, i43))));
                                                iZzh = i43 + 4;
                                                unsafe8.putInt(obj3, j5, i14);
                                                if (iZzh != i43) {
                                                    unsafe9 = unsafe;
                                                    i5 = i5;
                                                    i94 = i14;
                                                    bArr7 = bArr6;
                                                    iZzg = iZzh;
                                                    zzdtVar7 = zzdtVar2;
                                                    i4 = i6;
                                                    i98 = i10 == true ? 1 : 0;
                                                    i95 = i87;
                                                    i96 = i15;
                                                    i91 = 3;
                                                    i93 = -1;
                                                    i92 = 0;
                                                    zzgaVar3 = this;
                                                    obj6 = obj3;
                                                } else {
                                                    i7 = i5;
                                                    i16 = i87;
                                                }
                                            }
                                            iZzh = i43;
                                            if (iZzh != i43) {
                                                unsafe9 = unsafe;
                                                i5 = i5;
                                                i94 = i14;
                                                bArr7 = bArr6;
                                                iZzg = iZzh;
                                                zzdtVar7 = zzdtVar2;
                                                i4 = i6;
                                                i98 = i10 == true ? 1 : 0;
                                                i95 = i87;
                                                i96 = i15;
                                                i91 = 3;
                                                i93 = -1;
                                                i92 = 0;
                                                zzgaVar3 = this;
                                                obj6 = obj3;
                                            } else {
                                                i7 = i5;
                                                i16 = i87;
                                            }
                                            break;
                                        case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                                        case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                                            obj3 = obj;
                                            i87 = i87;
                                            i14 = i44;
                                            zzdtVar2 = zzdtVar;
                                            i6 = i4;
                                            i10 = i45 == true ? 1 : 0;
                                            if (i17 == 0) {
                                                iZzh = zzdu.zzk(bArr6, i43, zzdtVar2);
                                                unsafe8.putObject(obj3, j3, Long.valueOf(zzdtVar2.zzb));
                                                unsafe8.putInt(obj3, j5, i14);
                                                if (iZzh != i43) {
                                                    unsafe9 = unsafe;
                                                    i5 = i5;
                                                    i94 = i14;
                                                    bArr7 = bArr6;
                                                    iZzg = iZzh;
                                                    zzdtVar7 = zzdtVar2;
                                                    i4 = i6;
                                                    i98 = i10 == true ? 1 : 0;
                                                    i95 = i87;
                                                    i96 = i15;
                                                    i91 = 3;
                                                    i93 = -1;
                                                    i92 = 0;
                                                    zzgaVar3 = this;
                                                    obj6 = obj3;
                                                } else {
                                                    i7 = i5;
                                                    i16 = i87;
                                                }
                                            }
                                            iZzh = i43;
                                            if (iZzh != i43) {
                                                unsafe9 = unsafe;
                                                i5 = i5;
                                                i94 = i14;
                                                bArr7 = bArr6;
                                                iZzg = iZzh;
                                                zzdtVar7 = zzdtVar2;
                                                i4 = i6;
                                                i98 = i10 == true ? 1 : 0;
                                                i95 = i87;
                                                i96 = i15;
                                                i91 = 3;
                                                i93 = -1;
                                                i92 = 0;
                                                zzgaVar3 = this;
                                                obj6 = obj3;
                                            } else {
                                                i7 = i5;
                                                i16 = i87;
                                            }
                                            break;
                                        case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                                        case IronSourceConstants.RETRY_LIMIT /* 62 */:
                                            obj3 = obj;
                                            i87 = i87;
                                            i14 = i44;
                                            zzdtVar2 = zzdtVar;
                                            i6 = i4;
                                            i10 = i45 == true ? 1 : 0;
                                            if (i17 == 0) {
                                                iZzh = zzdu.zzh(bArr6, i43, zzdtVar2);
                                                unsafe8.putObject(obj3, j3, Integer.valueOf(zzdtVar2.zza));
                                                unsafe8.putInt(obj3, j5, i14);
                                                if (iZzh != i43) {
                                                    unsafe9 = unsafe;
                                                    i5 = i5;
                                                    i94 = i14;
                                                    bArr7 = bArr6;
                                                    iZzg = iZzh;
                                                    zzdtVar7 = zzdtVar2;
                                                    i4 = i6;
                                                    i98 = i10 == true ? 1 : 0;
                                                    i95 = i87;
                                                    i96 = i15;
                                                    i91 = 3;
                                                    i93 = -1;
                                                    i92 = 0;
                                                    zzgaVar3 = this;
                                                    obj6 = obj3;
                                                } else {
                                                    i7 = i5;
                                                    i16 = i87;
                                                }
                                            }
                                            iZzh = i43;
                                            if (iZzh != i43) {
                                                unsafe9 = unsafe;
                                                i5 = i5;
                                                i94 = i14;
                                                bArr7 = bArr6;
                                                iZzg = iZzh;
                                                zzdtVar7 = zzdtVar2;
                                                i4 = i6;
                                                i98 = i10 == true ? 1 : 0;
                                                i95 = i87;
                                                i96 = i15;
                                                i91 = 3;
                                                i93 = -1;
                                                i92 = 0;
                                                zzgaVar3 = this;
                                                obj6 = obj3;
                                            } else {
                                                i7 = i5;
                                                i16 = i87;
                                            }
                                            break;
                                        case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                                        case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                                            obj3 = obj;
                                            i87 = i87;
                                            i14 = i44;
                                            zzdtVar2 = zzdtVar;
                                            i6 = i4;
                                            i10 = i45 == true ? 1 : 0;
                                            if (i17 == 1) {
                                                unsafe8.putObject(obj3, j3, Long.valueOf(zzdu.zzn(bArr6, i43)));
                                                iZzh = i43 + 8;
                                                unsafe8.putInt(obj3, j5, i14);
                                                if (iZzh != i43) {
                                                    unsafe9 = unsafe;
                                                    i5 = i5;
                                                    i94 = i14;
                                                    bArr7 = bArr6;
                                                    iZzg = iZzh;
                                                    zzdtVar7 = zzdtVar2;
                                                    i4 = i6;
                                                    i98 = i10 == true ? 1 : 0;
                                                    i95 = i87;
                                                    i96 = i15;
                                                    i91 = 3;
                                                    i93 = -1;
                                                    i92 = 0;
                                                    zzgaVar3 = this;
                                                    obj6 = obj3;
                                                } else {
                                                    i7 = i5;
                                                    i16 = i87;
                                                }
                                            }
                                            iZzh = i43;
                                            if (iZzh != i43) {
                                                unsafe9 = unsafe;
                                                i5 = i5;
                                                i94 = i14;
                                                bArr7 = bArr6;
                                                iZzg = iZzh;
                                                zzdtVar7 = zzdtVar2;
                                                i4 = i6;
                                                i98 = i10 == true ? 1 : 0;
                                                i95 = i87;
                                                i96 = i15;
                                                i91 = 3;
                                                i93 = -1;
                                                i92 = 0;
                                                zzgaVar3 = this;
                                                obj6 = obj3;
                                            } else {
                                                i7 = i5;
                                                i16 = i87;
                                            }
                                            break;
                                        case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                                        case 64:
                                            obj3 = obj;
                                            i87 = i87;
                                            i14 = i44;
                                            zzdtVar2 = zzdtVar;
                                            i6 = i4;
                                            i10 = i45 == true ? 1 : 0;
                                            if (i17 == 5) {
                                                unsafe8.putObject(obj3, j3, Integer.valueOf(zzdu.zzb(bArr6, i43)));
                                                iZzh = i43 + 4;
                                                unsafe8.putInt(obj3, j5, i14);
                                                if (iZzh != i43) {
                                                    unsafe9 = unsafe;
                                                    i5 = i5;
                                                    i94 = i14;
                                                    bArr7 = bArr6;
                                                    iZzg = iZzh;
                                                    zzdtVar7 = zzdtVar2;
                                                    i4 = i6;
                                                    i98 = i10 == true ? 1 : 0;
                                                    i95 = i87;
                                                    i96 = i15;
                                                    i91 = 3;
                                                    i93 = -1;
                                                    i92 = 0;
                                                    zzgaVar3 = this;
                                                    obj6 = obj3;
                                                } else {
                                                    i7 = i5;
                                                    i16 = i87;
                                                }
                                            }
                                            iZzh = i43;
                                            if (iZzh != i43) {
                                                unsafe9 = unsafe;
                                                i5 = i5;
                                                i94 = i14;
                                                bArr7 = bArr6;
                                                iZzg = iZzh;
                                                zzdtVar7 = zzdtVar2;
                                                i4 = i6;
                                                i98 = i10 == true ? 1 : 0;
                                                i95 = i87;
                                                i96 = i15;
                                                i91 = 3;
                                                i93 = -1;
                                                i92 = 0;
                                                zzgaVar3 = this;
                                                obj6 = obj3;
                                            } else {
                                                i7 = i5;
                                                i16 = i87;
                                            }
                                            break;
                                        case 58:
                                            obj3 = obj;
                                            i87 = i87;
                                            i14 = i44;
                                            zzdtVar2 = zzdtVar;
                                            i6 = i4;
                                            i10 = i45 == true ? 1 : 0;
                                            if (i17 == 0) {
                                                iZzh = zzdu.zzk(bArr6, i43, zzdtVar2);
                                                if (zzdtVar2.zzb != 0) {
                                                    z6 = true;
                                                } else {
                                                    z6 = false;
                                                }
                                                unsafe8.putObject(obj3, j3, Boolean.valueOf(z6));
                                                unsafe8.putInt(obj3, j5, i14);
                                                if (iZzh != i43) {
                                                    unsafe9 = unsafe;
                                                    i5 = i5;
                                                    i94 = i14;
                                                    bArr7 = bArr6;
                                                    iZzg = iZzh;
                                                    zzdtVar7 = zzdtVar2;
                                                    i4 = i6;
                                                    i98 = i10 == true ? 1 : 0;
                                                    i95 = i87;
                                                    i96 = i15;
                                                    i91 = 3;
                                                    i93 = -1;
                                                    i92 = 0;
                                                    zzgaVar3 = this;
                                                    obj6 = obj3;
                                                } else {
                                                    i7 = i5;
                                                    i16 = i87;
                                                }
                                            }
                                            iZzh = i43;
                                            if (iZzh != i43) {
                                                unsafe9 = unsafe;
                                                i5 = i5;
                                                i94 = i14;
                                                bArr7 = bArr6;
                                                iZzg = iZzh;
                                                zzdtVar7 = zzdtVar2;
                                                i4 = i6;
                                                i98 = i10 == true ? 1 : 0;
                                                i95 = i87;
                                                i96 = i15;
                                                i91 = 3;
                                                i93 = -1;
                                                i92 = 0;
                                                zzgaVar3 = this;
                                                obj6 = obj3;
                                            } else {
                                                i7 = i5;
                                                i16 = i87;
                                            }
                                            break;
                                        case 59:
                                            obj3 = obj;
                                            i87 = i87;
                                            i14 = i44;
                                            zzdtVar2 = zzdtVar;
                                            i6 = i4;
                                            i10 = i45 == true ? 1 : 0;
                                            if (i17 == 2) {
                                                iZzh17 = zzdu.zzh(bArr6, i43, zzdtVar2);
                                                i88 = zzdtVar2.zza;
                                                if (i88 == 0) {
                                                    unsafe8.putObject(obj3, j3, "");
                                                } else {
                                                    if ((i18 & DriveFile.MODE_WRITE_ONLY) == 0) {
                                                    }
                                                    unsafe8.putObject(obj3, j3, new String(bArr6, iZzh17, i88, zzfa.zzb));
                                                    iZzh17 += i88;
                                                }
                                                unsafe8.putInt(obj3, j5, i14);
                                                iZzh = iZzh17;
                                                if (iZzh != i43) {
                                                    unsafe9 = unsafe;
                                                    i5 = i5;
                                                    i94 = i14;
                                                    bArr7 = bArr6;
                                                    iZzg = iZzh;
                                                    zzdtVar7 = zzdtVar2;
                                                    i4 = i6;
                                                    i98 = i10 == true ? 1 : 0;
                                                    i95 = i87;
                                                    i96 = i15;
                                                    i91 = 3;
                                                    i93 = -1;
                                                    i92 = 0;
                                                    zzgaVar3 = this;
                                                    obj6 = obj3;
                                                } else {
                                                    i7 = i5;
                                                    i16 = i87;
                                                }
                                            }
                                            iZzh = i43;
                                            if (iZzh != i43) {
                                                unsafe9 = unsafe;
                                                i5 = i5;
                                                i94 = i14;
                                                bArr7 = bArr6;
                                                iZzg = iZzh;
                                                zzdtVar7 = zzdtVar2;
                                                i4 = i6;
                                                i98 = i10 == true ? 1 : 0;
                                                i95 = i87;
                                                i96 = i15;
                                                i91 = 3;
                                                i93 = -1;
                                                i92 = 0;
                                                zzgaVar3 = this;
                                                obj6 = obj3;
                                            } else {
                                                i7 = i5;
                                                i16 = i87;
                                            }
                                            break;
                                        case C13864o6.f102389f /* 60 */:
                                            obj5 = obj;
                                            i6 = i4;
                                            zzdtVar6 = zzdtVar;
                                            i10 = i45 == true ? 1 : 0;
                                            i14 = i44;
                                            if (i17 == 2) {
                                                Object objZzu3 = zzgaVar2.zzu(obj5, i14, i87);
                                                int iZzm3 = zzdu.zzm(objZzu3, zzgaVar2.zzr(i87), bArr, i43, i4, zzdtVar);
                                                zzgaVar2.zzC(obj5, i14, i87, objZzu3);
                                                iZzh = iZzm3;
                                                bArr6 = bArr6;
                                                obj3 = obj5;
                                                zzdtVar2 = zzdtVar6;
                                                if (iZzh != i43) {
                                                    unsafe9 = unsafe;
                                                    i5 = i5;
                                                    i94 = i14;
                                                    bArr7 = bArr6;
                                                    iZzg = iZzh;
                                                    zzdtVar7 = zzdtVar2;
                                                    i4 = i6;
                                                    i98 = i10 == true ? 1 : 0;
                                                    i95 = i87;
                                                    i96 = i15;
                                                    i91 = 3;
                                                    i93 = -1;
                                                    i92 = 0;
                                                    zzgaVar3 = this;
                                                    obj6 = obj3;
                                                } else {
                                                    i7 = i5;
                                                    i16 = i87;
                                                }
                                            } else {
                                                obj3 = obj5;
                                                i87 = i87;
                                                zzdtVar2 = zzdtVar6;
                                                iZzh = i43;
                                                if (iZzh != i43) {
                                                    unsafe9 = unsafe;
                                                    i5 = i5;
                                                    i94 = i14;
                                                    bArr7 = bArr6;
                                                    iZzg = iZzh;
                                                    zzdtVar7 = zzdtVar2;
                                                    i4 = i6;
                                                    i98 = i10 == true ? 1 : 0;
                                                    i95 = i87;
                                                    i96 = i15;
                                                    i91 = 3;
                                                    i93 = -1;
                                                    i92 = 0;
                                                    zzgaVar3 = this;
                                                    obj6 = obj3;
                                                } else {
                                                    i7 = i5;
                                                    i16 = i87;
                                                }
                                            }
                                            break;
                                        case 61:
                                            obj5 = obj;
                                            zzdtVar6 = zzdtVar;
                                            i14 = i44;
                                            i6 = i4;
                                            i10 = i45 == true ? 1 : 0;
                                            if (i17 == 2) {
                                                int iZza2 = zzdu.zza(bArr6, i43, zzdtVar6);
                                                unsafe8.putObject(obj5, j3, zzdtVar6.zzc);
                                                unsafe8.putInt(obj5, j5, i14);
                                                obj3 = obj5;
                                                iZzh = iZza2;
                                                zzdtVar2 = zzdtVar6;
                                                if (iZzh != i43) {
                                                    unsafe9 = unsafe;
                                                    i5 = i5;
                                                    i94 = i14;
                                                    bArr7 = bArr6;
                                                    iZzg = iZzh;
                                                    zzdtVar7 = zzdtVar2;
                                                    i4 = i6;
                                                    i98 = i10 == true ? 1 : 0;
                                                    i95 = i87;
                                                    i96 = i15;
                                                    i91 = 3;
                                                    i93 = -1;
                                                    i92 = 0;
                                                    zzgaVar3 = this;
                                                    obj6 = obj3;
                                                } else {
                                                    i7 = i5;
                                                    i16 = i87;
                                                }
                                            }
                                            obj3 = obj5;
                                            i87 = i87;
                                            zzdtVar2 = zzdtVar6;
                                            iZzh = i43;
                                            if (iZzh != i43) {
                                                unsafe9 = unsafe;
                                                i5 = i5;
                                                i94 = i14;
                                                bArr7 = bArr6;
                                                iZzg = iZzh;
                                                zzdtVar7 = zzdtVar2;
                                                i4 = i6;
                                                i98 = i10 == true ? 1 : 0;
                                                i95 = i87;
                                                i96 = i15;
                                                i91 = 3;
                                                i93 = -1;
                                                i92 = 0;
                                                zzgaVar3 = this;
                                                obj6 = obj3;
                                            } else {
                                                i7 = i5;
                                                i16 = i87;
                                            }
                                            break;
                                        case 63:
                                            obj5 = obj;
                                            zzdtVar6 = zzdtVar;
                                            i14 = i44;
                                            i6 = i4;
                                            if (i17 == 0) {
                                                int iZzh110 = zzdu.zzh(bArr6, i43, zzdtVar6);
                                                i89 = zzdtVar6.zza;
                                                zzeyVarZzq2 = zzgaVar2.zzq(i87);
                                                if (zzeyVarZzq2 != null) {
                                                    i10 = i45 == true ? 1 : 0;
                                                    unsafe8.putObject(obj5, j3, Integer.valueOf(i89));
                                                    unsafe8.putInt(obj5, j5, i14);
                                                } else {
                                                    i10 = i45 == true ? 1 : 0;
                                                    unsafe8.putObject(obj5, j3, Integer.valueOf(i89));
                                                    unsafe8.putInt(obj5, j5, i14);
                                                }
                                                obj3 = obj5;
                                                iZzh = iZzh110;
                                                zzdtVar2 = zzdtVar6;
                                                if (iZzh != i43) {
                                                    unsafe9 = unsafe;
                                                    i5 = i5;
                                                    i94 = i14;
                                                    bArr7 = bArr6;
                                                    iZzg = iZzh;
                                                    zzdtVar7 = zzdtVar2;
                                                    i4 = i6;
                                                    i98 = i10 == true ? 1 : 0;
                                                    i95 = i87;
                                                    i96 = i15;
                                                    i91 = 3;
                                                    i93 = -1;
                                                    i92 = 0;
                                                    zzgaVar3 = this;
                                                    obj6 = obj3;
                                                } else {
                                                    i7 = i5;
                                                    i16 = i87;
                                                }
                                            } else {
                                                i10 = i45 == true ? 1 : 0;
                                                obj3 = obj5;
                                                i87 = i87;
                                                zzdtVar2 = zzdtVar6;
                                                iZzh = i43;
                                                if (iZzh != i43) {
                                                    unsafe9 = unsafe;
                                                    i5 = i5;
                                                    i94 = i14;
                                                    bArr7 = bArr6;
                                                    iZzg = iZzh;
                                                    zzdtVar7 = zzdtVar2;
                                                    i4 = i6;
                                                    i98 = i10 == true ? 1 : 0;
                                                    i95 = i87;
                                                    i96 = i15;
                                                    i91 = 3;
                                                    i93 = -1;
                                                    i92 = 0;
                                                    zzgaVar3 = this;
                                                    obj6 = obj3;
                                                } else {
                                                    i7 = i5;
                                                    i16 = i87;
                                                }
                                            }
                                            break;
                                        case 66:
                                            i90 = i45 == true ? 1 : 0;
                                            i14 = i44;
                                            i6 = i4;
                                            if (i17 == 0) {
                                                int iZzh111 = zzdu.zzh(bArr6, i43, zzdtVar);
                                                unsafe8.putObject(obj, j3, Integer.valueOf(zzej.zzb(zzdtVar.zza)));
                                                unsafe8.putInt(obj, j5, i14);
                                                obj3 = obj;
                                                iZzh = iZzh111;
                                                zzdtVar2 = zzdtVar;
                                                i10 = i90;
                                                if (iZzh != i43) {
                                                    unsafe9 = unsafe;
                                                    i5 = i5;
                                                    i94 = i14;
                                                    bArr7 = bArr6;
                                                    iZzg = iZzh;
                                                    zzdtVar7 = zzdtVar2;
                                                    i4 = i6;
                                                    i98 = i10 == true ? 1 : 0;
                                                    i95 = i87;
                                                    i96 = i15;
                                                    i91 = 3;
                                                    i93 = -1;
                                                    i92 = 0;
                                                    zzgaVar3 = this;
                                                    obj6 = obj3;
                                                } else {
                                                    i7 = i5;
                                                    i16 = i87;
                                                }
                                            } else {
                                                obj3 = obj;
                                                i87 = i87;
                                                zzdtVar2 = zzdtVar;
                                                i10 = i90 == true ? 1 : 0;
                                                iZzh = i43;
                                                if (iZzh != i43) {
                                                    unsafe9 = unsafe;
                                                    i5 = i5;
                                                    i94 = i14;
                                                    bArr7 = bArr6;
                                                    iZzg = iZzh;
                                                    zzdtVar7 = zzdtVar2;
                                                    i4 = i6;
                                                    i98 = i10 == true ? 1 : 0;
                                                    i95 = i87;
                                                    i96 = i15;
                                                    i91 = 3;
                                                    i93 = -1;
                                                    i92 = 0;
                                                    zzgaVar3 = this;
                                                    obj6 = obj3;
                                                } else {
                                                    i7 = i5;
                                                    i16 = i87;
                                                }
                                            }
                                            break;
                                        case 67:
                                            i90 = i45 == true ? 1 : 0;
                                            i14 = i44;
                                            i6 = i4;
                                            if (i17 == 0) {
                                                int iZzk4 = zzdu.zzk(bArr6, i43, zzdtVar);
                                                unsafe8.putObject(obj, j3, Long.valueOf(zzej.zzc(zzdtVar.zzb)));
                                                unsafe8.putInt(obj, j5, i14);
                                                obj3 = obj;
                                                zzdtVar2 = zzdtVar;
                                                iZzh = iZzk4;
                                                i10 = i90;
                                                if (iZzh != i43) {
                                                    unsafe9 = unsafe;
                                                    i5 = i5;
                                                    i94 = i14;
                                                    bArr7 = bArr6;
                                                    iZzg = iZzh;
                                                    zzdtVar7 = zzdtVar2;
                                                    i4 = i6;
                                                    i98 = i10 == true ? 1 : 0;
                                                    i95 = i87;
                                                    i96 = i15;
                                                    i91 = 3;
                                                    i93 = -1;
                                                    i92 = 0;
                                                    zzgaVar3 = this;
                                                    obj6 = obj3;
                                                } else {
                                                    i7 = i5;
                                                    i16 = i87;
                                                }
                                            } else {
                                                obj3 = obj;
                                                i10 = i90 == true ? 1 : 0;
                                                zzdtVar2 = zzdtVar;
                                                iZzh = i43;
                                                if (iZzh != i43) {
                                                    unsafe9 = unsafe;
                                                    i5 = i5;
                                                    i94 = i14;
                                                    bArr7 = bArr6;
                                                    iZzg = iZzh;
                                                    zzdtVar7 = zzdtVar2;
                                                    i4 = i6;
                                                    i98 = i10 == true ? 1 : 0;
                                                    i95 = i87;
                                                    i96 = i15;
                                                    i91 = 3;
                                                    i93 = -1;
                                                    i92 = 0;
                                                    zzgaVar3 = this;
                                                    obj6 = obj3;
                                                } else {
                                                    i7 = i5;
                                                    i16 = i87;
                                                }
                                            }
                                            break;
                                        case 68:
                                            if (i17 == 3) {
                                                Object objZzu4 = zzgaVar2.zzu(obj, i44, i87);
                                                i14 = i44;
                                                int iZzl2 = zzdu.zzl(objZzu4, zzgaVar2.zzr(i87), bArr, i43, i4, ((i45 == true ? 1 : 0) & (-8)) | 4, zzdtVar);
                                                zzgaVar2.zzC(obj, i14, i87, objZzu4);
                                                obj3 = obj;
                                                i6 = i4;
                                                i87 = i87;
                                                iZzh = iZzl2;
                                                i10 = i45 == true ? 1 : 0;
                                                zzdtVar2 = zzdtVar;
                                            } else {
                                                i14 = i44;
                                                obj3 = obj;
                                                i6 = i4;
                                                i10 = i45 == true ? 1 : 0;
                                                zzdtVar2 = zzdtVar;
                                                iZzh = i43;
                                            }
                                            if (iZzh != i43) {
                                                unsafe9 = unsafe;
                                                i5 = i5;
                                                i94 = i14;
                                                bArr7 = bArr6;
                                                iZzg = iZzh;
                                                zzdtVar7 = zzdtVar2;
                                                i4 = i6;
                                                i98 = i10 == true ? 1 : 0;
                                                i95 = i87;
                                                i96 = i15;
                                                i91 = 3;
                                                i93 = -1;
                                                i92 = 0;
                                                zzgaVar3 = this;
                                                obj6 = obj3;
                                            } else {
                                                i7 = i5;
                                                i16 = i87;
                                            }
                                            break;
                                        default:
                                            obj3 = obj;
                                            i6 = i4;
                                            i10 = i45 == true ? 1 : 0;
                                            i14 = i44;
                                            zzdtVar2 = zzdtVar;
                                            iZzh = i43;
                                            if (iZzh != i43) {
                                                unsafe9 = unsafe;
                                                i5 = i5;
                                                i94 = i14;
                                                bArr7 = bArr6;
                                                iZzg = iZzh;
                                                zzdtVar7 = zzdtVar2;
                                                i4 = i6;
                                                i98 = i10 == true ? 1 : 0;
                                                i95 = i87;
                                                i96 = i15;
                                                i91 = 3;
                                                i93 = -1;
                                                i92 = 0;
                                                zzgaVar3 = this;
                                                obj6 = obj3;
                                            } else {
                                                i7 = i5;
                                                i16 = i87;
                                            }
                                            break;
                                    }
                                } else {
                                    if (i17 == 2) {
                                        unsafe7 = zzb;
                                        Object objZzs2 = zzgaVar2.zzs(i41);
                                        object = unsafe7.getObject(obj, j3);
                                        if (!((zzfr) object).zze()) {
                                            zzfr zzfrVarZzb2 = zzfr.zza().zzb();
                                            zzfs.zza(zzfrVarZzb2, object);
                                            unsafe7.putObject(obj, j3, zzfrVarZzb2);
                                        }
                                        throw null;
                                    }
                                    obj4 = obj;
                                    zzdtVar5 = zzdtVar2;
                                    i46 = i41;
                                    i7 = i5;
                                    i16 = i46;
                                    i6 = i4;
                                    obj3 = obj4;
                                    i10 = i45;
                                    i14 = i44;
                                    zzdtVar2 = zzdtVar5;
                                    iZzh = i43;
                                }
                            }
                        } else if (i17 == 2) {
                            zzezVarZzd = (zzez) unsafe4.getObject(obj6, j3);
                            if (!zzezVarZzd.zzc()) {
                                size = zzezVarZzd.size();
                                if (size == 0) {
                                    i47 = 10;
                                } else {
                                    i47 = size + size;
                                }
                                zzezVarZzd = zzezVarZzd.zzd(i47);
                                unsafe4.putObject(obj6, j3, zzezVarZzd);
                            }
                            iZzg = zzdu.zze(zzgaVar3.zzr(i41), i19 == true ? 1 : 0, bArr, iZzi, i4, zzezVarZzd, zzdtVar);
                            i5 = i5;
                            i96 = i42;
                            i98 = i19 == true ? 1 : 0;
                            i94 = i100;
                            unsafe9 = unsafe4;
                            zzdtVar7 = zzdtVar4;
                            i95 = i41;
                            i91 = 3;
                            i93 = -1;
                            i92 = 0;
                            bArr7 = bArr;
                            i4 = i4;
                        } else {
                            i15 = i42;
                            i43 = iZzi;
                            unsafe = unsafe4;
                            i44 = i100;
                            zzdtVar5 = zzdtVar4;
                            i45 = i19 == true ? 1 : 0;
                            obj4 = obj6;
                            i46 = i41;
                            i7 = i5;
                            i16 = i46;
                            i6 = i4;
                            obj3 = obj4;
                            i10 = i45;
                            i14 = i44;
                            zzdtVar2 = zzdtVar5;
                            iZzh = i43;
                        }
                    }
                } else {
                    i6 = i4;
                    i7 = i5;
                    i14 = i100;
                    unsafe = unsafe9;
                    i15 = i96;
                    i16 = 0;
                    i10 = i99;
                    zzdt zzdtVar9 = zzdtVar7;
                    iZzh = iZzi;
                    obj3 = obj6;
                    zzdtVar2 = zzdtVar9;
                }
                if (i10 == i7) {
                }
                bArr7 = bArr;
                unsafe9 = unsafe;
                iZzg = zzdu.zzg((i10 == true ? 1 : 0) == true ? 1 : 0, bArr, iZzh, i4, zzc(obj), zzdtVar);
                zzdtVar7 = zzdtVar2;
                i5 = i7;
                i4 = i6;
                i98 = i10 == true ? 1 : 0;
                obj6 = obj3;
                i96 = i15;
                i95 = i16;
                i91 = 3;
                i93 = -1;
                i92 = 0;
                i94 = i14;
                zzgaVar3 = this;
            } else {
                i6 = i4;
                i7 = i5;
                obj2 = obj6;
                unsafe = unsafe9;
                i8 = 1;
                i9 = i97;
                i10 = i98;
                i11 = i96;
                i12 = 1048575;
            }
        }
        if (i11 != i12) {
            unsafe.putInt(obj2, i11, i9);
        }
        for (int i112 = zzgaVar3.zzi; i112 < zzgaVar3.zzj; i112 += i8) {
            int i113 = zzgaVar3.zzh[i112];
            int i114 = zzgaVar3.zzc[i113];
            Object objZzf = zzhj.zzf(obj2, zzgaVar3.zzo(i113) & 1048575);
            if (objZzf != null && zzgaVar3.zzq(i113) != null) {
                throw null;
            }
        }
        if (i7 == 0) {
            if (iZzg != i6) {
                throw zzfb.zzd();
            }
        } else if (iZzg > i6 || i10 != i7) {
            throw zzfb.zzd();
        }
        return iZzg;
    }

    @Override // com.google.android.gms.internal.auth.zzgi
    public final Object zzd() {
        return ((zzev) this.zzg).zzc();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006c  */
    /* JADX WARN: Code duplicated, block: B:27:0x0072  */
    /* JADX WARN: Code duplicated, block: B:38:0x007f A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.auth.zzgi
    public final void zze(Object obj) {
        if (zzH(obj)) {
            if (obj instanceof zzev) {
                zzev zzevVar = (zzev) obj;
                zzevVar.zzl(Integer.MAX_VALUE);
                zzevVar.zza = 0;
                zzevVar.zzj();
            }
            int length = this.zzc.length;
            for (int i3 = 0; i3 < length; i3 += 3) {
                int iZzo = zzo(i3);
                int i4 = 1048575 & iZzo;
                int iZzn = zzn(iZzo);
                long j3 = i4;
                if (iZzn != 9) {
                    if (iZzn != 60 && iZzn != 68) {
                        switch (iZzn) {
                            case 17:
                                if (zzE(obj, i3)) {
                                    zzr(i3).zze(zzb.getObject(obj, j3));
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
                                this.zzk.zza(obj, j3);
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(obj, j3);
                                if (object != null) {
                                    ((zzfr) object).zzc();
                                    unsafe.putObject(obj, j3, object);
                                }
                                break;
                        }
                    } else if (zzI(obj, this.zzc[i3], i3)) {
                        zzr(i3).zze(zzb.getObject(obj, j3));
                    }
                } else if (zzE(obj, i3)) {
                    zzr(i3).zze(zzb.getObject(obj, j3));
                }
            }
            this.zzl.zze(obj);
        }
    }

    @Override // com.google.android.gms.internal.auth.zzgi
    public final void zzf(Object obj, Object obj2) {
        zzw(obj);
        obj2.getClass();
        for (int i3 = 0; i3 < this.zzc.length; i3 += 3) {
            int iZzo = zzo(i3);
            int i4 = this.zzc[i3];
            long j3 = 1048575 & iZzo;
            switch (zzn(iZzo)) {
                case 0:
                    if (zzE(obj2, i3)) {
                        zzhj.zzl(obj, j3, zzhj.zza(obj2, j3));
                        zzz(obj, i3);
                    }
                    break;
                case 1:
                    if (zzE(obj2, i3)) {
                        zzhj.zzm(obj, j3, zzhj.zzb(obj2, j3));
                        zzz(obj, i3);
                    }
                    break;
                case 2:
                    if (zzE(obj2, i3)) {
                        zzhj.zzo(obj, j3, zzhj.zzd(obj2, j3));
                        zzz(obj, i3);
                    }
                    break;
                case 3:
                    if (zzE(obj2, i3)) {
                        zzhj.zzo(obj, j3, zzhj.zzd(obj2, j3));
                        zzz(obj, i3);
                    }
                    break;
                case 4:
                    if (zzE(obj2, i3)) {
                        zzhj.zzn(obj, j3, zzhj.zzc(obj2, j3));
                        zzz(obj, i3);
                    }
                    break;
                case 5:
                    if (zzE(obj2, i3)) {
                        zzhj.zzo(obj, j3, zzhj.zzd(obj2, j3));
                        zzz(obj, i3);
                    }
                    break;
                case 6:
                    if (zzE(obj2, i3)) {
                        zzhj.zzn(obj, j3, zzhj.zzc(obj2, j3));
                        zzz(obj, i3);
                    }
                    break;
                case 7:
                    if (zzE(obj2, i3)) {
                        zzhj.zzk(obj, j3, zzhj.zzt(obj2, j3));
                        zzz(obj, i3);
                    }
                    break;
                case 8:
                    if (zzE(obj2, i3)) {
                        zzhj.zzp(obj, j3, zzhj.zzf(obj2, j3));
                        zzz(obj, i3);
                    }
                    break;
                case 9:
                    zzx(obj, obj2, i3);
                    break;
                case 10:
                    if (zzE(obj2, i3)) {
                        zzhj.zzp(obj, j3, zzhj.zzf(obj2, j3));
                        zzz(obj, i3);
                    }
                    break;
                case 11:
                    if (zzE(obj2, i3)) {
                        zzhj.zzn(obj, j3, zzhj.zzc(obj2, j3));
                        zzz(obj, i3);
                    }
                    break;
                case 12:
                    if (zzE(obj2, i3)) {
                        zzhj.zzn(obj, j3, zzhj.zzc(obj2, j3));
                        zzz(obj, i3);
                    }
                    break;
                case 13:
                    if (zzE(obj2, i3)) {
                        zzhj.zzn(obj, j3, zzhj.zzc(obj2, j3));
                        zzz(obj, i3);
                    }
                    break;
                case 14:
                    if (zzE(obj2, i3)) {
                        zzhj.zzo(obj, j3, zzhj.zzd(obj2, j3));
                        zzz(obj, i3);
                    }
                    break;
                case 15:
                    if (zzE(obj2, i3)) {
                        zzhj.zzn(obj, j3, zzhj.zzc(obj2, j3));
                        zzz(obj, i3);
                    }
                    break;
                case 16:
                    if (zzE(obj2, i3)) {
                        zzhj.zzo(obj, j3, zzhj.zzd(obj2, j3));
                        zzz(obj, i3);
                    }
                    break;
                case 17:
                    zzx(obj, obj2, i3);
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
                    this.zzk.zzb(obj, obj2, j3);
                    break;
                case 50:
                    int i5 = zzgk.zza;
                    zzhj.zzp(obj, j3, zzfs.zza(zzhj.zzf(obj, j3), zzhj.zzf(obj2, j3)));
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
                    if (zzI(obj2, i4, i3)) {
                        zzhj.zzp(obj, j3, zzhj.zzf(obj2, j3));
                        zzA(obj, i4, i3);
                    }
                    break;
                case C13864o6.f102389f /* 60 */:
                    zzy(obj, obj2, i3);
                    break;
                case 61:
                case IronSourceConstants.RETRY_LIMIT /* 62 */:
                case 63:
                case 64:
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                case 66:
                case 67:
                    if (zzI(obj2, i4, i3)) {
                        zzhj.zzp(obj, j3, zzhj.zzf(obj2, j3));
                        zzA(obj, i4, i3);
                    }
                    break;
                case 68:
                    zzy(obj, obj2, i3);
                    break;
            }
        }
        zzgk.zzd(this.zzl, obj, obj2);
    }

    @Override // com.google.android.gms.internal.auth.zzgi
    public final void zzg(Object obj, byte[] bArr, int i3, int i4, zzdt zzdtVar) throws IOException {
        zzb(obj, bArr, i3, i4, 0, zzdtVar);
    }

    @Override // com.google.android.gms.internal.auth.zzgi
    public final boolean zzh(Object obj, Object obj2) {
        boolean zZzf;
        int length = this.zzc.length;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int iZzo = zzo(i3);
            long j3 = iZzo & 1048575;
            switch (zzn(iZzo)) {
                case 0:
                    if (!zzD(obj, obj2, i3) || Double.doubleToLongBits(zzhj.zza(obj, j3)) != Double.doubleToLongBits(zzhj.zza(obj2, j3))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!zzD(obj, obj2, i3) || Float.floatToIntBits(zzhj.zzb(obj, j3)) != Float.floatToIntBits(zzhj.zzb(obj2, j3))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!zzD(obj, obj2, i3) || zzhj.zzd(obj, j3) != zzhj.zzd(obj2, j3)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!zzD(obj, obj2, i3) || zzhj.zzd(obj, j3) != zzhj.zzd(obj2, j3)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!zzD(obj, obj2, i3) || zzhj.zzc(obj, j3) != zzhj.zzc(obj2, j3)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!zzD(obj, obj2, i3) || zzhj.zzd(obj, j3) != zzhj.zzd(obj2, j3)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (!zzD(obj, obj2, i3) || zzhj.zzc(obj, j3) != zzhj.zzc(obj2, j3)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (!zzD(obj, obj2, i3) || zzhj.zzt(obj, j3) != zzhj.zzt(obj2, j3)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (!zzD(obj, obj2, i3) || !zzgk.zzf(zzhj.zzf(obj, j3), zzhj.zzf(obj2, j3))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (!zzD(obj, obj2, i3) || !zzgk.zzf(zzhj.zzf(obj, j3), zzhj.zzf(obj2, j3))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (!zzD(obj, obj2, i3) || !zzgk.zzf(zzhj.zzf(obj, j3), zzhj.zzf(obj2, j3))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (!zzD(obj, obj2, i3) || zzhj.zzc(obj, j3) != zzhj.zzc(obj2, j3)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!zzD(obj, obj2, i3) || zzhj.zzc(obj, j3) != zzhj.zzc(obj2, j3)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!zzD(obj, obj2, i3) || zzhj.zzc(obj, j3) != zzhj.zzc(obj2, j3)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!zzD(obj, obj2, i3) || zzhj.zzd(obj, j3) != zzhj.zzd(obj2, j3)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!zzD(obj, obj2, i3) || zzhj.zzc(obj, j3) != zzhj.zzc(obj2, j3)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!zzD(obj, obj2, i3) || zzhj.zzd(obj, j3) != zzhj.zzd(obj2, j3)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!zzD(obj, obj2, i3) || !zzgk.zzf(zzhj.zzf(obj, j3), zzhj.zzf(obj2, j3))) {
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
                    zZzf = zzgk.zzf(zzhj.zzf(obj, j3), zzhj.zzf(obj2, j3));
                    break;
                case 50:
                    zZzf = zzgk.zzf(zzhj.zzf(obj, j3), zzhj.zzf(obj2, j3));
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
                    long jZzl = zzl(i3) & 1048575;
                    if (zzhj.zzc(obj, jZzl) != zzhj.zzc(obj2, jZzl) || !zzgk.zzf(zzhj.zzf(obj, j3), zzhj.zzf(obj2, j3))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    continue;
                    break;
            }
            if (!zZzf) {
                return false;
            }
        }
        return this.zzl.zzb(obj).equals(this.zzl.zzb(obj2));
    }

    /* JADX WARN: Code duplicated, block: B:42:0x009d  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c2 A[LOOP:1: B:45:0x00b1->B:50:0x00c2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:62:0x00c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00df A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.auth.zzgi
    public final boolean zzi(Object obj) {
        int i3;
        int i4;
        List list;
        zzgi zzgiVarZzr;
        int i5;
        int i6 = 1048575;
        int i7 = 0;
        int i8 = 0;
        while (i8 < this.zzi) {
            int i9 = this.zzh[i8];
            int i10 = this.zzc[i9];
            int iZzo = zzo(i9);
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
            if ((268435456 & iZzo) != 0 && !zzF(obj, i9, i3, i4, i13)) {
                return false;
            }
            int iZzn = zzn(iZzo);
            if (iZzn == 9 || iZzn == 17) {
                if (zzF(obj, i9, i3, i4, i13) && !zzG(obj, iZzo, zzr(i9))) {
                    return false;
                }
            } else if (iZzn == 27) {
                list = (List) zzhj.zzf(obj, iZzo & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzgiVarZzr = zzr(i9);
                    for (i5 = 0; i5 < list.size(); i5++) {
                        if (!zzgiVarZzr.zzi(list.get(i5))) {
                            return false;
                        }
                    }
                }
            } else if (iZzn == 60 || iZzn == 68) {
                if (zzI(obj, i10, i9) && !zzG(obj, iZzo, zzr(i9))) {
                    return false;
                }
            } else if (iZzn == 49) {
                list = (List) zzhj.zzf(obj, iZzo & 1048575);
                if (list.isEmpty()) {
                    zzgiVarZzr = zzr(i9);
                    while (i5 < list.size()) {
                        if (!zzgiVarZzr.zzi(list.get(i5))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (iZzn == 50 && !((zzfr) zzhj.zzf(obj, iZzo & 1048575)).isEmpty()) {
                throw null;
            }
            i8++;
            i6 = i3;
            i7 = i4;
        }
        return true;
    }
}
