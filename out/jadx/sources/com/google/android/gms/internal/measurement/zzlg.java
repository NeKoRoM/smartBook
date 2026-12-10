package com.google.android.gms.internal.measurement;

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

/* JADX INFO: loaded from: classes8.dex */
final class zzlg<T> implements zzlu<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzml.zzb();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzlc zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final boolean zzj;
    private final int[] zzk;
    private final int zzl;
    private final int zzm;
    private final zzlk zzn;
    private final zzkm zzo;
    private final zzmk<?, ?> zzp;
    private final zzji<?> zzq;
    private final zzkv zzr;

    private zzlg(int[] iArr, Object[] objArr, int i3, int i4, zzlc zzlcVar, boolean z2, int[] iArr2, int i5, int i6, zzlk zzlkVar, zzkm zzkmVar, zzmk<?, ?> zzmkVar, zzji<?> zzjiVar, zzkv zzkvVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i3;
        this.zzf = i4;
        this.zzi = zzlcVar instanceof zzjt;
        this.zzh = zzjiVar != null && zzjiVar.zza(zzlcVar);
        this.zzj = false;
        this.zzk = iArr2;
        this.zzl = i5;
        this.zzm = i6;
        this.zzn = zzlkVar;
        this.zzo = zzkmVar;
        this.zzp = zzmkVar;
        this.zzq = zzjiVar;
        this.zzg = zzlcVar;
        this.zzr = zzkvVar;
    }

    private static <T> double zza(T t2, long j3) {
        return ((Double) zzml.zze(t2, j3)).doubleValue();
    }

    private final int zza(int i3) {
        if (i3 < this.zze || i3 > this.zzf) {
            return -1;
        }
        return zza(i3, 0);
    }

    private final int zza(int i3, int i4) {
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

    private static int zza(byte[] bArr, int i3, int i4, zzms zzmsVar, Class<?> cls, zzij zzijVar) throws IOException {
        switch (zzlf.zza[zzmsVar.ordinal()]) {
            case 1:
                int iZzd = zzig.zzd(bArr, i3, zzijVar);
                zzijVar.zzc = Boolean.valueOf(zzijVar.zzb != 0);
                return iZzd;
            case 2:
                return zzig.zza(bArr, i3, zzijVar);
            case 3:
                zzijVar.zzc = Double.valueOf(zzig.zza(bArr, i3));
                return i3 + 8;
            case 4:
            case 5:
                zzijVar.zzc = Integer.valueOf(zzig.zzc(bArr, i3));
                return i3 + 4;
            case 6:
            case 7:
                zzijVar.zzc = Long.valueOf(zzig.zzd(bArr, i3));
                return i3 + 8;
            case 8:
                zzijVar.zzc = Float.valueOf(zzig.zzb(bArr, i3));
                return i3 + 4;
            case 9:
            case 10:
            case 11:
                int iZzc = zzig.zzc(bArr, i3, zzijVar);
                zzijVar.zzc = Integer.valueOf(zzijVar.zza);
                return iZzc;
            case 12:
            case 13:
                int iZzd2 = zzig.zzd(bArr, i3, zzijVar);
                zzijVar.zzc = Long.valueOf(zzijVar.zzb);
                return iZzd2;
            case 14:
                return zzig.zza(zzlq.zza().zza((Class) cls), bArr, i3, i4, zzijVar);
            case 15:
                int iZzc2 = zzig.zzc(bArr, i3, zzijVar);
                zzijVar.zzc = Integer.valueOf(zziw.zza(zzijVar.zza));
                return iZzc2;
            case 16:
                int iZzd3 = zzig.zzd(bArr, i3, zzijVar);
                zzijVar.zzc = Long.valueOf(zziw.zza(zzijVar.zzb));
                return iZzd3;
            case 17:
                return zzig.zzb(bArr, i3, zzijVar);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:125:0x0265  */
    /* JADX WARN: Code duplicated, block: B:126:0x0268  */
    /* JADX WARN: Code duplicated, block: B:129:0x027f  */
    /* JADX WARN: Code duplicated, block: B:131:0x0283  */
    /* JADX WARN: Code duplicated, block: B:168:0x033e  */
    /* JADX WARN: Code duplicated, block: B:183:0x038b  */
    /* JADX WARN: Code duplicated, block: B:186:0x039a  */
    static <T> zzlg<T> zza(Class<T> cls, zzla zzlaVar, zzlk zzlkVar, zzkm zzkmVar, zzmk<?, ?> zzmkVar, zzji<?> zzjiVar, zzkv zzkvVar) {
        int i3;
        int iCharAt;
        int iCharAt2;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int[] iArr;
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
        zzls zzlsVar;
        int i21;
        int iObjectFieldOffset;
        int i22;
        int i23;
        int iObjectFieldOffset2;
        Field fieldZza;
        int i24;
        char cCharAt9;
        int i25;
        int i26;
        int i27;
        int i28;
        Object obj;
        Field fieldZza2;
        int i29;
        Object obj2;
        Field fieldZza3;
        int i30;
        char cCharAt10;
        int i31;
        char cCharAt11;
        int i32;
        char cCharAt12;
        int i33;
        char cCharAt13;
        if (!(zzlaVar instanceof zzls)) {
            throw new NoSuchMethodError();
        }
        zzls zzlsVar2 = (zzls) zzlaVar;
        String strZzd = zzlsVar2.zzd();
        int length = strZzd.length();
        char c3 = 55296;
        if (strZzd.charAt(0) >= 55296) {
            int i34 = 1;
            while (true) {
                i3 = i34 + 1;
                if (strZzd.charAt(i34) < 55296) {
                    break;
                }
                i34 = i3;
            }
        } else {
            i3 = 1;
        }
        int i35 = i3 + 1;
        int iCharAt3 = strZzd.charAt(i3);
        if (iCharAt3 >= 55296) {
            int i36 = iCharAt3 & 8191;
            int i37 = 13;
            while (true) {
                i33 = i35 + 1;
                cCharAt13 = strZzd.charAt(i35);
                if (cCharAt13 < 55296) {
                    break;
                }
                i36 |= (cCharAt13 & 8191) << i37;
                i37 += 13;
                i35 = i33;
            }
            iCharAt3 = i36 | (cCharAt13 << i37);
            i35 = i33;
        }
        if (iCharAt3 == 0) {
            iArr = zza;
            i4 = 0;
            i8 = 0;
            iCharAt = 0;
            iCharAt2 = 0;
            i7 = 0;
            i6 = 0;
            i5 = 0;
        } else {
            int i38 = i35 + 1;
            int iCharAt4 = strZzd.charAt(i35);
            if (iCharAt4 >= 55296) {
                int i39 = iCharAt4 & 8191;
                int i40 = 13;
                while (true) {
                    i16 = i38 + 1;
                    cCharAt8 = strZzd.charAt(i38);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i39 |= (cCharAt8 & 8191) << i40;
                    i40 += 13;
                    i38 = i16;
                }
                iCharAt4 = i39 | (cCharAt8 << i40);
                i38 = i16;
            }
            int i41 = i38 + 1;
            int iCharAt5 = strZzd.charAt(i38);
            if (iCharAt5 >= 55296) {
                int i42 = iCharAt5 & 8191;
                int i43 = 13;
                while (true) {
                    i15 = i41 + 1;
                    cCharAt7 = strZzd.charAt(i41);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i42 |= (cCharAt7 & 8191) << i43;
                    i43 += 13;
                    i41 = i15;
                }
                iCharAt5 = i42 | (cCharAt7 << i43);
                i41 = i15;
            }
            int i44 = i41 + 1;
            int iCharAt6 = strZzd.charAt(i41);
            if (iCharAt6 >= 55296) {
                int i45 = iCharAt6 & 8191;
                int i46 = 13;
                while (true) {
                    i14 = i44 + 1;
                    cCharAt6 = strZzd.charAt(i44);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i45 |= (cCharAt6 & 8191) << i46;
                    i46 += 13;
                    i44 = i14;
                }
                iCharAt6 = i45 | (cCharAt6 << i46);
                i44 = i14;
            }
            int i47 = i44 + 1;
            int iCharAt7 = strZzd.charAt(i44);
            if (iCharAt7 >= 55296) {
                int i48 = iCharAt7 & 8191;
                int i49 = 13;
                while (true) {
                    i13 = i47 + 1;
                    cCharAt5 = strZzd.charAt(i47);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i48 |= (cCharAt5 & 8191) << i49;
                    i49 += 13;
                    i47 = i13;
                }
                iCharAt7 = i48 | (cCharAt5 << i49);
                i47 = i13;
            }
            int i50 = i47 + 1;
            iCharAt = strZzd.charAt(i47);
            if (iCharAt >= 55296) {
                int i51 = iCharAt & 8191;
                int i52 = 13;
                while (true) {
                    i12 = i50 + 1;
                    cCharAt4 = strZzd.charAt(i50);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i51 |= (cCharAt4 & 8191) << i52;
                    i52 += 13;
                    i50 = i12;
                }
                iCharAt = i51 | (cCharAt4 << i52);
                i50 = i12;
            }
            int i53 = i50 + 1;
            iCharAt2 = strZzd.charAt(i50);
            if (iCharAt2 >= 55296) {
                int i54 = iCharAt2 & 8191;
                int i55 = 13;
                while (true) {
                    i11 = i53 + 1;
                    cCharAt3 = strZzd.charAt(i53);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i54 |= (cCharAt3 & 8191) << i55;
                    i55 += 13;
                    i53 = i11;
                }
                iCharAt2 = i54 | (cCharAt3 << i55);
                i53 = i11;
            }
            int i56 = i53 + 1;
            int iCharAt8 = strZzd.charAt(i53);
            if (iCharAt8 >= 55296) {
                int i57 = iCharAt8 & 8191;
                int i58 = 13;
                while (true) {
                    i10 = i56 + 1;
                    cCharAt2 = strZzd.charAt(i56);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i57 |= (cCharAt2 & 8191) << i58;
                    i58 += 13;
                    i56 = i10;
                }
                iCharAt8 = i57 | (cCharAt2 << i58);
                i56 = i10;
            }
            int i59 = i56 + 1;
            int iCharAt9 = strZzd.charAt(i56);
            if (iCharAt9 >= 55296) {
                int i60 = iCharAt9 & 8191;
                int i61 = 13;
                while (true) {
                    i9 = i59 + 1;
                    cCharAt = strZzd.charAt(i59);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i60 |= (cCharAt & 8191) << i61;
                    i61 += 13;
                    i59 = i9;
                }
                iCharAt9 = i60 | (cCharAt << i61);
                i59 = i9;
            }
            int[] iArr2 = new int[iCharAt9 + iCharAt2 + iCharAt8];
            int i62 = (iCharAt4 << 1) + iCharAt5;
            i4 = iCharAt4;
            i5 = iCharAt9;
            i35 = i59;
            i6 = iCharAt7;
            i7 = iCharAt6;
            i8 = i62;
            iArr = iArr2;
        }
        Unsafe unsafe = zzb;
        Object[] objArrZze = zzlsVar2.zze();
        Class<?> cls2 = zzlsVar2.zza().getClass();
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr = new Object[iCharAt << 1];
        int i63 = i5 + iCharAt2;
        int i64 = i5;
        int i65 = i63;
        int i66 = 0;
        int i67 = 0;
        while (i35 < length) {
            int i68 = i35 + 1;
            int iCharAt10 = strZzd.charAt(i35);
            if (iCharAt10 >= c3) {
                int i69 = iCharAt10 & 8191;
                int i70 = i68;
                int i71 = 13;
                while (true) {
                    i32 = i70 + 1;
                    cCharAt12 = strZzd.charAt(i70);
                    if (cCharAt12 < c3) {
                        break;
                    }
                    i69 |= (cCharAt12 & 8191) << i71;
                    i71 += 13;
                    i70 = i32;
                }
                iCharAt10 = i69 | (cCharAt12 << i71);
                i17 = i32;
            } else {
                i17 = i68;
            }
            int i72 = i17 + 1;
            int iCharAt11 = strZzd.charAt(i17);
            if (iCharAt11 >= c3) {
                int i73 = iCharAt11 & 8191;
                int i74 = i72;
                int i75 = 13;
                while (true) {
                    i31 = i74 + 1;
                    cCharAt11 = strZzd.charAt(i74);
                    i18 = length;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i73 |= (cCharAt11 & 8191) << i75;
                    i75 += 13;
                    i74 = i31;
                    length = i18;
                }
                iCharAt11 = i73 | (cCharAt11 << i75);
                i19 = i31;
            } else {
                i18 = length;
                i19 = i72;
            }
            int i76 = iCharAt11 & 255;
            int i77 = i6;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i67] = i66;
                i67++;
            }
            int i78 = i7;
            if (i76 >= 51) {
                int i79 = i19 + 1;
                int iCharAt12 = strZzd.charAt(i19);
                char c4 = 55296;
                if (iCharAt12 >= 55296) {
                    int i80 = iCharAt12 & 8191;
                    int i81 = 13;
                    while (true) {
                        i30 = i79 + 1;
                        cCharAt10 = strZzd.charAt(i79);
                        if (cCharAt10 < c4) {
                            break;
                        }
                        i80 |= (cCharAt10 & 8191) << i81;
                        i81 += 13;
                        i79 = i30;
                        c4 = 55296;
                    }
                    iCharAt12 = i80 | (cCharAt10 << i81);
                    i79 = i30;
                }
                int i82 = i76 - 51;
                int i83 = i79;
                if (i82 == 9 || i82 == 17) {
                    i26 = 1;
                    i27 = i8 + 1;
                    objArr[((i66 / 3) << 1) + 1] = objArrZze[i8];
                } else {
                    if (i82 != 12 || (!zzlsVar2.zzb().equals(zzln.PROTO2) && (iCharAt11 & C13781a.f101803n) == 0)) {
                        i26 = 1;
                    } else {
                        i26 = 1;
                        i27 = i8 + 1;
                        objArr[((i66 / 3) << 1) + 1] = objArrZze[i8];
                    }
                    i28 = iCharAt12 << i26;
                    obj = objArrZze[i28];
                    if (obj instanceof Field) {
                        fieldZza2 = (Field) obj;
                    } else {
                        fieldZza2 = zza(cls2, (String) obj);
                        objArrZze[i28] = fieldZza2;
                    }
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZza2);
                    i29 = i28 + 1;
                    obj2 = objArrZze[i29];
                    int i84 = i8;
                    if (obj2 instanceof Field) {
                        fieldZza3 = (Field) obj2;
                    } else {
                        fieldZza3 = zza(cls2, (String) obj2);
                        objArrZze[i29] = fieldZza3;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZza3);
                    strZzd = strZzd;
                    iObjectFieldOffset = iObjectFieldOffset3;
                    i21 = i84;
                    i23 = 0;
                    zzlsVar = zzlsVar2;
                    i20 = iCharAt10;
                    i22 = i83;
                }
                i8 = i27;
                i28 = iCharAt12 << i26;
                obj = objArrZze[i28];
                if (obj instanceof Field) {
                    fieldZza2 = (Field) obj;
                } else {
                    fieldZza2 = zza(cls2, (String) obj);
                    objArrZze[i28] = fieldZza2;
                }
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldZza2);
                i29 = i28 + 1;
                obj2 = objArrZze[i29];
                int i85 = i8;
                if (obj2 instanceof Field) {
                    fieldZza3 = (Field) obj2;
                } else {
                    fieldZza3 = zza(cls2, (String) obj2);
                    objArrZze[i29] = fieldZza3;
                }
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZza3);
                strZzd = strZzd;
                iObjectFieldOffset = iObjectFieldOffset4;
                i21 = i85;
                i23 = 0;
                zzlsVar = zzlsVar2;
                i20 = iCharAt10;
                i22 = i83;
            } else {
                int i86 = i8 + 1;
                Field fieldZza4 = zza(cls2, (String) objArrZze[i8]);
                i20 = iCharAt10;
                if (i76 == 9 || i76 == 17) {
                    zzlsVar = zzlsVar2;
                    objArr[((i66 / 3) << 1) + 1] = fieldZza4.getType();
                } else {
                    if (i76 == 27 || i76 == 49) {
                        zzlsVar = zzlsVar2;
                        i25 = i8 + 2;
                        objArr[((i66 / 3) << 1) + 1] = objArrZze[i86];
                    } else if (i76 == 12 || i76 == 30 || i76 == 44) {
                        zzlsVar = zzlsVar2;
                        if (zzlsVar2.zzb() == zzln.PROTO2 || (iCharAt11 & C13781a.f101803n) != 0) {
                            i25 = i8 + 2;
                            objArr[((i66 / 3) << 1) + 1] = objArrZze[i86];
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZza4);
                        if ((iCharAt11 & 4096) != 0 || i76 > 17) {
                            i22 = i19;
                            i23 = 0;
                            iObjectFieldOffset2 = 1048575;
                        } else {
                            i22 = i19 + 1;
                            int iCharAt13 = strZzd.charAt(i19);
                            if (iCharAt13 >= 55296) {
                                int i87 = iCharAt13 & 8191;
                                int i88 = 13;
                                while (true) {
                                    i24 = i22 + 1;
                                    cCharAt9 = strZzd.charAt(i22);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i87 |= (cCharAt9 & 8191) << i88;
                                    i88 += 13;
                                    i22 = i24;
                                }
                                iCharAt13 = i87 | (cCharAt9 << i88);
                                i22 = i24;
                            }
                            int i89 = (i4 << 1) + (iCharAt13 / 32);
                            Object obj3 = objArrZze[i89];
                            if (obj3 instanceof Field) {
                                fieldZza = (Field) obj3;
                            } else {
                                fieldZza = zza(cls2, (String) obj3);
                                objArrZze[i89] = fieldZza;
                            }
                            i23 = iCharAt13 % 32;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZza);
                        }
                        if (i76 >= 18 && i76 <= 49) {
                            iArr[i65] = iObjectFieldOffset;
                            i65++;
                        }
                    } else if (i76 == 50) {
                        int i90 = i64 + 1;
                        iArr[i64] = i66;
                        int i91 = (i66 / 3) << 1;
                        int i92 = i8 + 2;
                        objArr[i91] = objArrZze[i86];
                        if ((iCharAt11 & C13781a.f101803n) != 0) {
                            i86 = i8 + 3;
                            objArr[i91 + 1] = objArrZze[i92];
                            zzlsVar = zzlsVar2;
                            i64 = i90;
                        } else {
                            i64 = i90;
                            zzlsVar = zzlsVar2;
                            i21 = i92;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZza4);
                        if ((iCharAt11 & 4096) != 0) {
                            i22 = i19;
                            i23 = 0;
                            iObjectFieldOffset2 = 1048575;
                        } else {
                            i22 = i19;
                            i23 = 0;
                            iObjectFieldOffset2 = 1048575;
                        }
                        if (i76 >= 18) {
                            iArr[i65] = iObjectFieldOffset;
                            i65++;
                        }
                    } else {
                        zzlsVar = zzlsVar2;
                    }
                    i21 = i25;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZza4);
                    if ((iCharAt11 & 4096) != 0) {
                        i22 = i19;
                        i23 = 0;
                        iObjectFieldOffset2 = 1048575;
                    } else {
                        i22 = i19;
                        i23 = 0;
                        iObjectFieldOffset2 = 1048575;
                    }
                    if (i76 >= 18) {
                        iArr[i65] = iObjectFieldOffset;
                        i65++;
                    }
                }
                i21 = i86;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZza4);
                if ((iCharAt11 & 4096) != 0) {
                    i22 = i19;
                    i23 = 0;
                    iObjectFieldOffset2 = 1048575;
                } else {
                    i22 = i19;
                    i23 = 0;
                    iObjectFieldOffset2 = 1048575;
                }
                if (i76 >= 18) {
                    iArr[i65] = iObjectFieldOffset;
                    i65++;
                }
            }
            int i93 = i66 + 1;
            iArr3[i66] = i20;
            int i94 = i66 + 2;
            Class<?> cls3 = cls2;
            int i95 = i22;
            iArr3[i93] = ((iCharAt11 & 512) != 0 ? DriveFile.MODE_WRITE_ONLY : 0) | ((iCharAt11 & 256) != 0 ? DriveFile.MODE_READ_ONLY : 0) | ((iCharAt11 & C13781a.f101803n) != 0 ? Integer.MIN_VALUE : 0) | (i76 << 20) | iObjectFieldOffset;
            i66 += 3;
            iArr3[i94] = (i23 << 20) | iObjectFieldOffset2;
            strZzd = strZzd;
            i6 = i77;
            i8 = i21;
            zzlsVar2 = zzlsVar;
            length = i18;
            i7 = i78;
            cls2 = cls3;
            i35 = i95;
            c3 = 55296;
        }
        return new zzlg<>(iArr3, objArr, i7, i6, zzlsVar2.zza(), false, iArr, i5, i63, zzlkVar, zzkmVar, zzmkVar, zzjiVar, zzkvVar);
    }

    private final <K, V, UT, UB> UB zza(int i3, int i4, Map<K, V> map, zzjx zzjxVar, UB ub, zzmk<UT, UB> zzmkVar, Object obj) {
        zzkt<?, ?> zzktVarZza = this.zzr.zza(zzf(i3));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!zzjxVar.zza(((Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = zzmkVar.zzc(obj);
                }
                zzit zzitVarZzc = zzik.zzc(zzku.zza(zzktVarZza, next.getKey(), next.getValue()));
                try {
                    zzku.zza(zzitVarZzc.zzb(), zzktVarZza, next.getKey(), next.getValue());
                    zzmkVar.zza(ub, i4, zzitVarZzc.zza());
                    it.remove();
                } catch (IOException e3) {
                    throw new RuntimeException(e3);
                }
            }
        }
        return ub;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object zza(T t2, int i3) {
        zzlu zzluVarZze = zze(i3);
        long jZzc = zzc(i3) & 1048575;
        if (!zzc((Object) t2, i3)) {
            return zzluVarZze.zza();
        }
        Object object = zzb.getObject(t2, jZzc);
        if (zzg(object)) {
            return object;
        }
        Object objZza = zzluVarZze.zza();
        if (object != null) {
            zzluVarZze.zza(objZza, object);
        }
        return objZza;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object zza(T t2, int i3, int i4) {
        zzlu zzluVarZze = zze(i4);
        if (!zzc(t2, i3, i4)) {
            return zzluVarZze.zza();
        }
        Object object = zzb.getObject(t2, zzc(i4) & 1048575);
        if (zzg(object)) {
            return object;
        }
        Object objZza = zzluVarZze.zza();
        if (object != null) {
            zzluVarZze.zza(objZza, object);
        }
        return objZza;
    }

    private final <UT, UB> UB zza(Object obj, int i3, UB ub, zzmk<UT, UB> zzmkVar, Object obj2) {
        zzjx zzjxVarZzd;
        int i4 = this.zzc[i3];
        Object objZze = zzml.zze(obj, zzc(i3) & 1048575);
        return (objZze == null || (zzjxVarZzd = zzd(i3)) == null) ? ub : (UB) zza(i3, i4, this.zzr.zze(objZze), zzjxVarZzd, ub, zzmkVar, obj2);
    }

    private static Field zza(Class<?> cls, String str) {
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

    private static void zza(int i3, Object obj, zznb zznbVar) throws IOException {
        if (obj instanceof String) {
            zznbVar.zza(i3, (String) obj);
        } else {
            zznbVar.zza(i3, (zzik) obj);
        }
    }

    private static <UT, UB> void zza(zzmk<UT, UB> zzmkVar, T t2, zznb zznbVar) throws IOException {
        zzmkVar.zzb(zzmkVar.zzd(t2), zznbVar);
    }

    private final <K, V> void zza(zznb zznbVar, int i3, Object obj, int i4) throws IOException {
        if (obj != null) {
            zznbVar.zza(i3, this.zzr.zza(zzf(i4)), this.zzr.zzd(obj));
        }
    }

    private final void zza(T t2, int i3, int i4, Object obj) {
        zzb.putObject(t2, zzc(i4) & 1048575, obj);
        zzb(t2, i3, i4);
    }

    private final void zza(Object obj, int i3, zzlr zzlrVar) throws IOException {
        if (zzg(i3)) {
            zzml.zza(obj, i3 & 1048575, zzlrVar.zzr());
        } else if (this.zzi) {
            zzml.zza(obj, i3 & 1048575, zzlrVar.zzq());
        } else {
            zzml.zza(obj, i3 & 1048575, zzlrVar.zzp());
        }
    }

    private final void zza(T t2, int i3, Object obj) {
        zzb.putObject(t2, zzc(i3) & 1048575, obj);
        zzb((Object) t2, i3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void zza(T t2, T t3, int i3) {
        if (zzc((Object) t3, i3)) {
            long jZzc = zzc(i3) & 1048575;
            Unsafe unsafe = zzb;
            Object object = unsafe.getObject(t3, jZzc);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i3] + " is present but null: " + String.valueOf(t3));
            }
            zzlu zzluVarZze = zze(i3);
            if (!zzc((Object) t2, i3)) {
                if (zzg(object)) {
                    Object objZza = zzluVarZze.zza();
                    zzluVarZze.zza(objZza, object);
                    unsafe.putObject(t2, jZzc, objZza);
                } else {
                    unsafe.putObject(t2, jZzc, object);
                }
                zzb((Object) t2, i3);
                return;
            }
            Object object2 = unsafe.getObject(t2, jZzc);
            if (!zzg(object2)) {
                Object objZza2 = zzluVarZze.zza();
                zzluVarZze.zza(objZza2, object2);
                unsafe.putObject(t2, jZzc, objZza2);
                object2 = objZza2;
            }
            zzluVarZze.zza(object2, object);
        }
    }

    private final boolean zza(T t2, int i3, int i4, int i5, int i6) {
        if (i4 == 1048575) {
            return zzc((Object) t2, i3);
        }
        return (i5 & i6) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean zza(Object obj, int i3, zzlu zzluVar) {
        return zzluVar.zze(zzml.zze(obj, i3 & 1048575));
    }

    private static <T> float zzb(T t2, long j3) {
        return ((Float) zzml.zze(t2, j3)).floatValue();
    }

    private final int zzb(int i3) {
        return this.zzc[i3 + 2];
    }

    private final void zzb(T t2, int i3) {
        int iZzb = zzb(i3);
        long j3 = 1048575 & iZzb;
        if (j3 == 1048575) {
            return;
        }
        zzml.zza((Object) t2, j3, (1 << (iZzb >>> 20)) | zzml.zzc(t2, j3));
    }

    private final void zzb(T t2, int i3, int i4) {
        zzml.zza((Object) t2, zzb(i4) & 1048575, i3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void zzb(T t2, T t3, int i3) {
        int i4 = this.zzc[i3];
        if (zzc(t3, i4, i3)) {
            long jZzc = zzc(i3) & 1048575;
            Unsafe unsafe = zzb;
            Object object = unsafe.getObject(t3, jZzc);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i3] + " is present but null: " + String.valueOf(t3));
            }
            zzlu zzluVarZze = zze(i3);
            if (!zzc(t2, i4, i3)) {
                if (zzg(object)) {
                    Object objZza = zzluVarZze.zza();
                    zzluVarZze.zza(objZza, object);
                    unsafe.putObject(t2, jZzc, objZza);
                } else {
                    unsafe.putObject(t2, jZzc, object);
                }
                zzb(t2, i4, i3);
                return;
            }
            Object object2 = unsafe.getObject(t2, jZzc);
            if (!zzg(object2)) {
                Object objZza2 = zzluVarZze.zza();
                zzluVarZze.zza(objZza2, object2);
                unsafe.putObject(t2, jZzc, objZza2);
                object2 = objZza2;
            }
            zzluVarZze.zza(object2, object);
        }
    }

    private final int zzc(int i3) {
        return this.zzc[i3 + 1];
    }

    private static <T> int zzc(T t2, long j3) {
        return ((Integer) zzml.zze(t2, j3)).intValue();
    }

    static zzmj zzc(Object obj) {
        zzjt zzjtVar = (zzjt) obj;
        zzmj zzmjVar = zzjtVar.zzb;
        if (zzmjVar != zzmj.zzc()) {
            return zzmjVar;
        }
        zzmj zzmjVarZzd = zzmj.zzd();
        zzjtVar.zzb = zzmjVarZzd;
        return zzmjVarZzd;
    }

    private final boolean zzc(T t2, int i3) {
        int iZzb = zzb(i3);
        long j3 = iZzb & 1048575;
        if (j3 != 1048575) {
            return (zzml.zzc(t2, j3) & (1 << (iZzb >>> 20))) != 0;
        }
        int iZzc = zzc(i3);
        long j4 = iZzc & 1048575;
        switch ((iZzc & 267386880) >>> 20) {
            case 0:
                return Double.doubleToRawLongBits(zzml.zza(t2, j4)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzml.zzb(t2, j4)) != 0;
            case 2:
                return zzml.zzd(t2, j4) != 0;
            case 3:
                return zzml.zzd(t2, j4) != 0;
            case 4:
                return zzml.zzc(t2, j4) != 0;
            case 5:
                return zzml.zzd(t2, j4) != 0;
            case 6:
                return zzml.zzc(t2, j4) != 0;
            case 7:
                return zzml.zzh(t2, j4);
            case 8:
                Object objZze = zzml.zze(t2, j4);
                if (objZze instanceof String) {
                    return !((String) objZze).isEmpty();
                }
                if (objZze instanceof zzik) {
                    return !zzik.zza.equals(objZze);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzml.zze(t2, j4) != null;
            case 10:
                return !zzik.zza.equals(zzml.zze(t2, j4));
            case 11:
                return zzml.zzc(t2, j4) != 0;
            case 12:
                return zzml.zzc(t2, j4) != 0;
            case 13:
                return zzml.zzc(t2, j4) != 0;
            case 14:
                return zzml.zzd(t2, j4) != 0;
            case 15:
                return zzml.zzc(t2, j4) != 0;
            case 16:
                return zzml.zzd(t2, j4) != 0;
            case 17:
                return zzml.zze(t2, j4) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zzc(T t2, int i3, int i4) {
        return zzml.zzc(t2, (long) (zzb(i4) & 1048575)) == i3;
    }

    private final boolean zzc(T t2, T t3, int i3) {
        return zzc((Object) t2, i3) == zzc((Object) t3, i3);
    }

    private static <T> long zzd(T t2, long j3) {
        return ((Long) zzml.zze(t2, j3)).longValue();
    }

    private final zzjx zzd(int i3) {
        return (zzjx) this.zzd[((i3 / 3) << 1) + 1];
    }

    private final zzlu zze(int i3) {
        int i4 = (i3 / 3) << 1;
        zzlu zzluVar = (zzlu) this.zzd[i4];
        if (zzluVar != null) {
            return zzluVar;
        }
        zzlu<T> zzluVarZza = zzlq.zza().zza((Class) this.zzd[i4 + 1]);
        this.zzd[i4] = zzluVarZza;
        return zzluVarZza;
    }

    private static <T> boolean zze(T t2, long j3) {
        return ((Boolean) zzml.zze(t2, j3)).booleanValue();
    }

    private final Object zzf(int i3) {
        return this.zzd[(i3 / 3) << 1];
    }

    private static void zzf(Object obj) {
        if (zzg(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + String.valueOf(obj));
    }

    private static boolean zzg(int i3) {
        return (i3 & DriveFile.MODE_WRITE_ONLY) != 0;
    }

    private static boolean zzg(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzjt) {
            return ((zzjt) obj).zzco();
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:24:0x0073 A[PHI: r12
      0x0073: PHI (r12v4 int) = 
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v7 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v1 int)
      (r12v8 int)
      (r12v1 int)
     binds: [B:18:0x005a, B:179:0x04d4, B:176:0x04c0, B:170:0x049a, B:167:0x047d, B:164:0x0462, B:161:0x0449, B:158:0x0430, B:155:0x041a, B:152:0x0406, B:149:0x03ee, B:146:0x03d5, B:143:0x03b6, B:123:0x02bf, B:120:0x02a9, B:117:0x0293, B:114:0x027d, B:111:0x0267, B:108:0x0251, B:105:0x023b, B:102:0x0225, B:99:0x0210, B:96:0x01fb, B:93:0x01e6, B:90:0x01d1, B:87:0x01bc, B:83:0x01a4, B:78:0x0170, B:75:0x0164, B:72:0x0154, B:69:0x0144, B:66:0x0134, B:63:0x0128, B:60:0x011c, B:57:0x0110, B:51:0x00f2, B:48:0x00df, B:45:0x00ce, B:42:0x00bf, B:39:0x00b0, B:37:0x00aa, B:35:0x00a3, B:32:0x0098, B:29:0x0089, B:26:0x007a, B:23:0x0072, B:21:0x0062] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.measurement.zzlu
    public final int zza(T t2) {
        int i3;
        int i4;
        int i5;
        int iZza;
        int iZzb;
        int iZzh;
        int iZzd;
        int iZzi;
        int iZzj;
        Unsafe unsafe = zzb;
        int i6 = 1048575;
        int i7 = 1048575;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        while (i9 < this.zzc.length) {
            int iZzc = zzc(i9);
            int i11 = (267386880 & iZzc) >>> 20;
            int[] iArr = this.zzc;
            int i12 = iArr[i9];
            int i13 = iArr[i9 + 2];
            int i14 = i13 & i6;
            if (i11 <= 17) {
                if (i14 != i7) {
                    i8 = i14 == i6 ? 0 : unsafe.getInt(t2, i14);
                    i7 = i14;
                }
                i3 = i7;
                i4 = i8;
                i5 = 1 << (i13 >>> 20);
            } else {
                i3 = i7;
                i4 = i8;
                i5 = 0;
            }
            long j3 = iZzc & i6;
            if (i11 >= zzjn.zza.zza()) {
                zzjn.zzb.zza();
            }
            switch (i11) {
                case 0:
                    if (zza(t2, i9, i3, i4, i5)) {
                        iZza = zzjc.zza(i12, 0.0d);
                        i10 += iZza;
                    }
                    break;
                case 1:
                    if (zza(t2, i9, i3, i4, i5)) {
                        iZza = zzjc.zza(i12, 0.0f);
                        i10 += iZza;
                    }
                    break;
                case 2:
                    if (zza(t2, i9, i3, i4, i5)) {
                        iZza = zzjc.zzd(i12, unsafe.getLong(t2, j3));
                        i10 += iZza;
                    }
                    break;
                case 3:
                    if (zza(t2, i9, i3, i4, i5)) {
                        iZza = zzjc.zzg(i12, unsafe.getLong(t2, j3));
                        i10 += iZza;
                    }
                    break;
                case 4:
                    if (zza(t2, i9, i3, i4, i5)) {
                        iZza = zzjc.zzg(i12, unsafe.getInt(t2, j3));
                        i10 += iZza;
                    }
                    break;
                case 5:
                    if (zza(t2, i9, i3, i4, i5)) {
                        iZza = zzjc.zzc(i12, 0L);
                        i10 += iZza;
                    }
                    break;
                case 6:
                    if (zza(t2, i9, i3, i4, i5)) {
                        iZza = zzjc.zzf(i12, 0);
                        i10 += iZza;
                    }
                    break;
                case 7:
                    if (zza(t2, i9, i3, i4, i5)) {
                        iZzb = zzjc.zzb(i12, true);
                        i10 += iZzb;
                    }
                    break;
                case 8:
                    if (zza(t2, i9, i3, i4, i5)) {
                        Object object = unsafe.getObject(t2, j3);
                        iZzb = object instanceof zzik ? zzjc.zzc(i12, (zzik) object) : zzjc.zzb(i12, (String) object);
                        i10 += iZzb;
                    }
                    break;
                case 9:
                    if (zza(t2, i9, i3, i4, i5)) {
                        iZzb = zzlw.zza(i12, unsafe.getObject(t2, j3), (zzlu<?>) zze(i9));
                        i10 += iZzb;
                    }
                    break;
                case 10:
                    if (zza(t2, i9, i3, i4, i5)) {
                        iZzb = zzjc.zzc(i12, (zzik) unsafe.getObject(t2, j3));
                        i10 += iZzb;
                    }
                    break;
                case 11:
                    if (zza(t2, i9, i3, i4, i5)) {
                        iZzb = zzjc.zzj(i12, unsafe.getInt(t2, j3));
                        i10 += iZzb;
                    }
                    break;
                case 12:
                    if (zza(t2, i9, i3, i4, i5)) {
                        iZzb = zzjc.zze(i12, unsafe.getInt(t2, j3));
                        i10 += iZzb;
                    }
                    break;
                case 13:
                    if (zza(t2, i9, i3, i4, i5)) {
                        iZzh = zzjc.zzh(i12, 0);
                        i10 += iZzh;
                    }
                    break;
                case 14:
                    if (zza(t2, i9, i3, i4, i5)) {
                        iZzb = zzjc.zze(i12, 0L);
                        i10 += iZzb;
                    }
                    break;
                case 15:
                    if (zza(t2, i9, i3, i4, i5)) {
                        iZzb = zzjc.zzi(i12, unsafe.getInt(t2, j3));
                        i10 += iZzb;
                    }
                    break;
                case 16:
                    if (zza(t2, i9, i3, i4, i5)) {
                        iZzb = zzjc.zzf(i12, unsafe.getLong(t2, j3));
                        i10 += iZzb;
                    }
                    break;
                case 17:
                    if (zza(t2, i9, i3, i4, i5)) {
                        iZzb = zzjc.zzb(i12, (zzlc) unsafe.getObject(t2, j3), zze(i9));
                        i10 += iZzb;
                    }
                    break;
                case 18:
                    iZzb = zzlw.zzd(i12, (List) unsafe.getObject(t2, j3), false);
                    i10 += iZzb;
                    break;
                case 19:
                    iZzb = zzlw.zzc(i12, (List) unsafe.getObject(t2, j3), false);
                    i10 += iZzb;
                    break;
                case 20:
                    iZzb = zzlw.zzf(i12, (List) unsafe.getObject(t2, j3), false);
                    i10 += iZzb;
                    break;
                case 21:
                    iZzb = zzlw.zzj(i12, (List) unsafe.getObject(t2, j3), false);
                    i10 += iZzb;
                    break;
                case 22:
                    iZzb = zzlw.zze(i12, (List) unsafe.getObject(t2, j3), false);
                    i10 += iZzb;
                    break;
                case 23:
                    iZzb = zzlw.zzd(i12, (List) unsafe.getObject(t2, j3), false);
                    i10 += iZzb;
                    break;
                case 24:
                    iZzb = zzlw.zzc(i12, (List) unsafe.getObject(t2, j3), false);
                    i10 += iZzb;
                    break;
                case 25:
                    iZzb = zzlw.zza(i12, (List<?>) unsafe.getObject(t2, j3), false);
                    i10 += iZzb;
                    break;
                case 26:
                    iZzb = zzlw.zzb(i12, (List) unsafe.getObject(t2, j3));
                    i10 += iZzb;
                    break;
                case 27:
                    iZzb = zzlw.zzb(i12, (List<?>) unsafe.getObject(t2, j3), (zzlu<?>) zze(i9));
                    i10 += iZzb;
                    break;
                case Service.MONITORING_FIELD_NUMBER /* 28 */:
                    iZzb = zzlw.zza(i12, (List<zzik>) unsafe.getObject(t2, j3));
                    i10 += iZzb;
                    break;
                case 29:
                    iZzb = zzlw.zzi(i12, (List) unsafe.getObject(t2, j3), false);
                    i10 += iZzb;
                    break;
                case 30:
                    iZzb = zzlw.zzb(i12, (List<Integer>) unsafe.getObject(t2, j3), false);
                    i10 += iZzb;
                    break;
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                    iZzb = zzlw.zzc(i12, (List) unsafe.getObject(t2, j3), false);
                    i10 += iZzb;
                    break;
                case 32:
                    iZzb = zzlw.zzd(i12, (List) unsafe.getObject(t2, j3), false);
                    i10 += iZzb;
                    break;
                case 33:
                    iZzb = zzlw.zzg(i12, (List) unsafe.getObject(t2, j3), false);
                    i10 += iZzb;
                    break;
                case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                    iZzb = zzlw.zzh(i12, (List) unsafe.getObject(t2, j3), false);
                    i10 += iZzb;
                    break;
                case C24020c9.f164483J /* 35 */:
                    iZzd = zzlw.zzd((List) unsafe.getObject(t2, j3));
                    if (iZzd > 0) {
                        iZzi = zzjc.zzi(i12);
                        iZzj = zzjc.zzj(iZzd);
                        iZzh = iZzi + iZzj + iZzd;
                        i10 += iZzh;
                    }
                    break;
                case 36:
                    iZzd = zzlw.zzc((List) unsafe.getObject(t2, j3));
                    if (iZzd > 0) {
                        iZzi = zzjc.zzi(i12);
                        iZzj = zzjc.zzj(iZzd);
                        iZzh = iZzi + iZzj + iZzd;
                        i10 += iZzh;
                    }
                    break;
                case 37:
                    iZzd = zzlw.zzf((List) unsafe.getObject(t2, j3));
                    if (iZzd > 0) {
                        iZzi = zzjc.zzi(i12);
                        iZzj = zzjc.zzj(iZzd);
                        iZzh = iZzi + iZzj + iZzd;
                        i10 += iZzh;
                    }
                    break;
                case C24020c9.f164484K /* 38 */:
                    iZzd = zzlw.zzj((List) unsafe.getObject(t2, j3));
                    if (iZzd > 0) {
                        iZzi = zzjc.zzi(i12);
                        iZzj = zzjc.zzj(iZzd);
                        iZzh = iZzi + iZzj + iZzd;
                        i10 += iZzh;
                    }
                    break;
                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                    iZzd = zzlw.zze((List) unsafe.getObject(t2, j3));
                    if (iZzd > 0) {
                        iZzi = zzjc.zzi(i12);
                        iZzj = zzjc.zzj(iZzd);
                        iZzh = iZzi + iZzj + iZzd;
                        i10 += iZzh;
                    }
                    break;
                case 40:
                    iZzd = zzlw.zzd((List) unsafe.getObject(t2, j3));
                    if (iZzd > 0) {
                        iZzi = zzjc.zzi(i12);
                        iZzj = zzjc.zzj(iZzd);
                        iZzh = iZzi + iZzj + iZzd;
                        i10 += iZzh;
                    }
                    break;
                case 41:
                    iZzd = zzlw.zzc((List) unsafe.getObject(t2, j3));
                    if (iZzd > 0) {
                        iZzi = zzjc.zzi(i12);
                        iZzj = zzjc.zzj(iZzd);
                        iZzh = iZzi + iZzj + iZzd;
                        i10 += iZzh;
                    }
                    break;
                case 42:
                    iZzd = zzlw.zza((List<?>) unsafe.getObject(t2, j3));
                    if (iZzd > 0) {
                        iZzi = zzjc.zzi(i12);
                        iZzj = zzjc.zzj(iZzd);
                        iZzh = iZzi + iZzj + iZzd;
                        i10 += iZzh;
                    }
                    break;
                case 43:
                    iZzd = zzlw.zzi((List) unsafe.getObject(t2, j3));
                    if (iZzd > 0) {
                        iZzi = zzjc.zzi(i12);
                        iZzj = zzjc.zzj(iZzd);
                        iZzh = iZzi + iZzj + iZzd;
                        i10 += iZzh;
                    }
                    break;
                case 44:
                    iZzd = zzlw.zzb((List) unsafe.getObject(t2, j3));
                    if (iZzd > 0) {
                        iZzi = zzjc.zzi(i12);
                        iZzj = zzjc.zzj(iZzd);
                        iZzh = iZzi + iZzj + iZzd;
                        i10 += iZzh;
                    }
                    break;
                case 45:
                    iZzd = zzlw.zzc((List) unsafe.getObject(t2, j3));
                    if (iZzd > 0) {
                        iZzi = zzjc.zzi(i12);
                        iZzj = zzjc.zzj(iZzd);
                        iZzh = iZzi + iZzj + iZzd;
                        i10 += iZzh;
                    }
                    break;
                case 46:
                    iZzd = zzlw.zzd((List) unsafe.getObject(t2, j3));
                    if (iZzd > 0) {
                        iZzi = zzjc.zzi(i12);
                        iZzj = zzjc.zzj(iZzd);
                        iZzh = iZzi + iZzj + iZzd;
                        i10 += iZzh;
                    }
                    break;
                case 47:
                    iZzd = zzlw.zzg((List) unsafe.getObject(t2, j3));
                    if (iZzd > 0) {
                        iZzi = zzjc.zzi(i12);
                        iZzj = zzjc.zzj(iZzd);
                        iZzh = iZzi + iZzj + iZzd;
                        i10 += iZzh;
                    }
                    break;
                case 48:
                    iZzd = zzlw.zzh((List) unsafe.getObject(t2, j3));
                    if (iZzd > 0) {
                        iZzi = zzjc.zzi(i12);
                        iZzj = zzjc.zzj(iZzd);
                        iZzh = iZzi + iZzj + iZzd;
                        i10 += iZzh;
                    }
                    break;
                case 49:
                    iZzb = zzlw.zza(i12, (List<zzlc>) unsafe.getObject(t2, j3), (zzlu<?>) zze(i9));
                    i10 += iZzb;
                    break;
                case 50:
                    iZzb = this.zzr.zza(i12, unsafe.getObject(t2, j3), zzf(i9));
                    i10 += iZzb;
                    break;
                case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                    if (zzc(t2, i12, i9)) {
                        iZzb = zzjc.zza(i12, 0.0d);
                        i10 += iZzb;
                    }
                    break;
                case IronSourceConstants.SET_USER_ID /* 52 */:
                    if (zzc(t2, i12, i9)) {
                        iZzb = zzjc.zza(i12, 0.0f);
                        i10 += iZzb;
                    }
                    break;
                case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                    if (zzc(t2, i12, i9)) {
                        iZzb = zzjc.zzd(i12, zzd(t2, j3));
                        i10 += iZzb;
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                    if (zzc(t2, i12, i9)) {
                        iZzb = zzjc.zzg(i12, zzd(t2, j3));
                        i10 += iZzb;
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                    if (zzc(t2, i12, i9)) {
                        iZzb = zzjc.zzg(i12, zzc(t2, j3));
                        i10 += iZzb;
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                    if (zzc(t2, i12, i9)) {
                        iZzb = zzjc.zzc(i12, 0L);
                        i10 += iZzb;
                    }
                    break;
                case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                    if (zzc(t2, i12, i9)) {
                        iZzh = zzjc.zzf(i12, 0);
                        i10 += iZzh;
                    }
                    break;
                case 58:
                    if (zzc(t2, i12, i9)) {
                        iZzb = zzjc.zzb(i12, true);
                        i10 += iZzb;
                    }
                    break;
                case 59:
                    if (zzc(t2, i12, i9)) {
                        Object object2 = unsafe.getObject(t2, j3);
                        iZzb = object2 instanceof zzik ? zzjc.zzc(i12, (zzik) object2) : zzjc.zzb(i12, (String) object2);
                        i10 += iZzb;
                    }
                    break;
                case C13864o6.f102389f /* 60 */:
                    if (zzc(t2, i12, i9)) {
                        iZzb = zzlw.zza(i12, unsafe.getObject(t2, j3), (zzlu<?>) zze(i9));
                        i10 += iZzb;
                    }
                    break;
                case 61:
                    if (zzc(t2, i12, i9)) {
                        iZzb = zzjc.zzc(i12, (zzik) unsafe.getObject(t2, j3));
                        i10 += iZzb;
                    }
                    break;
                case IronSourceConstants.RETRY_LIMIT /* 62 */:
                    if (zzc(t2, i12, i9)) {
                        iZzb = zzjc.zzj(i12, zzc(t2, j3));
                        i10 += iZzb;
                    }
                    break;
                case 63:
                    if (zzc(t2, i12, i9)) {
                        iZzb = zzjc.zze(i12, zzc(t2, j3));
                        i10 += iZzb;
                    }
                    break;
                case 64:
                    if (zzc(t2, i12, i9)) {
                        iZzh = zzjc.zzh(i12, 0);
                        i10 += iZzh;
                    }
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (zzc(t2, i12, i9)) {
                        iZzb = zzjc.zze(i12, 0L);
                        i10 += iZzb;
                    }
                    break;
                case 66:
                    if (zzc(t2, i12, i9)) {
                        iZzb = zzjc.zzi(i12, zzc(t2, j3));
                        i10 += iZzb;
                    }
                    break;
                case 67:
                    if (zzc(t2, i12, i9)) {
                        iZzb = zzjc.zzf(i12, zzd(t2, j3));
                        i10 += iZzb;
                    }
                    break;
                case 68:
                    if (zzc(t2, i12, i9)) {
                        iZzb = zzjc.zzb(i12, (zzlc) unsafe.getObject(t2, j3), zze(i9));
                        i10 += iZzb;
                    }
                    break;
                default:
                    break;
            }
            i9 += 3;
            i7 = i3;
            i8 = i4;
            i6 = 1048575;
        }
        int iZza2 = 0;
        zzmk<?, ?> zzmkVar = this.zzp;
        int iZza3 = i10 + zzmkVar.zza(zzmkVar.zzd(t2));
        if (!this.zzh) {
            return iZza3;
        }
        zzjm<T> zzjmVarZza = this.zzq.zza(t2);
        int iZza4 = zzjmVarZza.zza.zza();
        for (int i15 = 0; i15 < iZza4; i15++) {
            Map.Entry entryZza = zzjmVarZza.zza.zza(i15);
            iZza2 += zzjm.zza((zzjo<?>) entryZza.getKey(), entryZza.getValue());
        }
        for (Map.Entry entry : zzjmVarZza.zza.zzb()) {
            iZza2 += zzjm.zza((zzjo<?>) entry.getKey(), entry.getValue());
        }
        return iZza3 + iZza2;
    }

    /* JADX WARN: Code duplicated, block: B:390:0x0937 A[PHI: r7 r8 r9 r10 r12 r13 r15
      0x0937: PHI (r7v132 int) = (r7v70 int), (r7v71 int), (r7v72 int), (r7v86 int), (r7v101 int), (r7v120 int), (r7v133 int) binds: [B:384:0x0916, B:364:0x08b5, B:344:0x0855, B:260:0x06d3, B:206:0x05da, B:153:0x04b6, B:131:0x042a] A[DONT_GENERATE, DONT_INLINE]
      0x0937: PHI (r8v138 int) = 
      (r8v94 int)
      (r8v95 int)
      (r8v96 int)
      (r8v106 int)
      (r8v118 int)
      (r8v129 int)
      (r37v0 int A[IMMUTABLE_TYPE, METHOD_ARGUMENT])
     binds: [B:384:0x0916, B:364:0x08b5, B:344:0x0855, B:260:0x06d3, B:206:0x05da, B:153:0x04b6, B:131:0x042a] A[DONT_GENERATE, DONT_INLINE]
      0x0937: PHI (r9v106 int) = (r9v76 int), (r9v77 int), (r9v78 int), (r9v85 int), (r9v93 int), (r9v102 int), (r9v107 int) binds: [B:384:0x0916, B:364:0x08b5, B:344:0x0855, B:260:0x06d3, B:206:0x05da, B:153:0x04b6, B:131:0x042a] A[DONT_GENERATE, DONT_INLINE]
      0x0937: PHI (r10v80 sun.misc.Unsafe) = 
      (r10v39 sun.misc.Unsafe)
      (r10v40 sun.misc.Unsafe)
      (r10v41 sun.misc.Unsafe)
      (r10v53 sun.misc.Unsafe)
      (r10v67 sun.misc.Unsafe)
      (r10v75 sun.misc.Unsafe)
      (r10v81 sun.misc.Unsafe)
     binds: [B:384:0x0916, B:364:0x08b5, B:344:0x0855, B:260:0x06d3, B:206:0x05da, B:153:0x04b6, B:131:0x042a] A[DONT_GENERATE, DONT_INLINE]
      0x0937: PHI (r12v96 int) = (r12v64 int), (r12v65 int), (r12v66 int), (r12v73 int), (r12v81 int), (r12v91 int), (r12v97 int) binds: [B:384:0x0916, B:364:0x08b5, B:344:0x0855, B:260:0x06d3, B:206:0x05da, B:153:0x04b6, B:131:0x042a] A[DONT_GENERATE, DONT_INLINE]
      0x0937: PHI (r13v84 int) = (r13v52 int), (r13v53 int), (r13v54 int), (r13v61 int), (r13v69 int), (r13v77 int), (r13v85 int) binds: [B:384:0x0916, B:364:0x08b5, B:344:0x0855, B:260:0x06d3, B:206:0x05da, B:153:0x04b6, B:131:0x042a] A[DONT_GENERATE, DONT_INLINE]
      0x0937: PHI (r15v38 com.google.android.gms.internal.measurement.zzij) = 
      (r15v13 com.google.android.gms.internal.measurement.zzij)
      (r15v14 com.google.android.gms.internal.measurement.zzij)
      (r15v15 com.google.android.gms.internal.measurement.zzij)
      (r15v22 com.google.android.gms.internal.measurement.zzij)
      (r15v27 com.google.android.gms.internal.measurement.zzij)
      (r15v33 com.google.android.gms.internal.measurement.zzij)
      (r15v39 com.google.android.gms.internal.measurement.zzij)
     binds: [B:384:0x0916, B:364:0x08b5, B:344:0x0855, B:260:0x06d3, B:206:0x05da, B:153:0x04b6, B:131:0x042a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:516:0x0cd0 A[PHI: r4 r5 r8 r11 r19
      0x0cd0: PHI (r4v80 int) = 
      (r4v51 int)
      (r4v52 int)
      (r4v53 int)
      (r4v54 int)
      (r4v55 int)
      (r4v57 int)
      (r4v59 int)
      (r4v60 int)
      (r4v70 int)
      (r4v81 int)
     binds: [B:514:0x0cbc, B:511:0x0c9e, B:508:0x0c80, B:505:0x0c63, B:502:0x0c46, B:498:0x0c26, B:490:0x0bfd, B:476:0x0bc1, B:453:0x0b0a, B:442:0x0a9c] A[DONT_GENERATE, DONT_INLINE]
      0x0cd0: PHI (r5v83 'this' com.google.android.gms.internal.measurement.zzlg<T>) = 
      (r5v57 'this' com.google.android.gms.internal.measurement.zzlg<T>)
      (r5v58 'this' com.google.android.gms.internal.measurement.zzlg<T>)
      (r5v59 'this' com.google.android.gms.internal.measurement.zzlg<T>)
      (r5v60 'this' com.google.android.gms.internal.measurement.zzlg<T>)
      (r5v61 'this' com.google.android.gms.internal.measurement.zzlg<T>)
      (r5v63 'this' com.google.android.gms.internal.measurement.zzlg<T>)
      (r5v65 'this' com.google.android.gms.internal.measurement.zzlg<T>)
      (r5v66 'this' com.google.android.gms.internal.measurement.zzlg<T>)
      (r5v75 'this' com.google.android.gms.internal.measurement.zzlg<T>)
      (r5v84 'this' com.google.android.gms.internal.measurement.zzlg<T>)
     binds: [B:514:0x0cbc, B:511:0x0c9e, B:508:0x0c80, B:505:0x0c63, B:502:0x0c46, B:498:0x0c26, B:490:0x0bfd, B:476:0x0bc1, B:453:0x0b0a, B:442:0x0a9c] A[DONT_GENERATE, DONT_INLINE]
      0x0cd0: PHI (r8v89 int) = 
      (r8v61 int)
      (r8v62 int)
      (r8v63 int)
      (r8v64 int)
      (r8v65 int)
      (r8v67 int)
      (r8v69 int)
      (r8v70 int)
      (r8v78 int)
      (r8v90 int)
     binds: [B:514:0x0cbc, B:511:0x0c9e, B:508:0x0c80, B:505:0x0c63, B:502:0x0c46, B:498:0x0c26, B:490:0x0bfd, B:476:0x0bc1, B:453:0x0b0a, B:442:0x0a9c] A[DONT_GENERATE, DONT_INLINE]
      0x0cd0: PHI (r11v40 int) = 
      (r11v15 int)
      (r11v16 int)
      (r11v17 int)
      (r11v18 int)
      (r11v19 int)
      (r11v21 int)
      (r11v23 int)
      (r11v24 int)
      (r11v32 int)
      (r11v41 int)
     binds: [B:514:0x0cbc, B:511:0x0c9e, B:508:0x0c80, B:505:0x0c63, B:502:0x0c46, B:498:0x0c26, B:490:0x0bfd, B:476:0x0bc1, B:453:0x0b0a, B:442:0x0a9c] A[DONT_GENERATE, DONT_INLINE]
      0x0cd0: PHI (r19v52 int) = 
      (r19v31 int)
      (r19v32 int)
      (r19v33 int)
      (r19v34 int)
      (r19v35 int)
      (r19v37 int)
      (r19v39 int)
      (r19v40 int)
      (r19v44 int)
      (r19v53 int)
     binds: [B:514:0x0cbc, B:511:0x0c9e, B:508:0x0c80, B:505:0x0c63, B:502:0x0c46, B:498:0x0c26, B:490:0x0bfd, B:476:0x0bc1, B:453:0x0b0a, B:442:0x0a9c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:592:0x0949 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:598:0x0d52 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:603:0x0cd3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:645:0x093a A[SYNTHETIC] */
    final int zza(T t2, byte[] bArr, int i3, int i4, int i5, zzij zzijVar) throws IOException {
        Unsafe unsafe;
        int i6;
        zzlg<T> zzlgVar;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        zzij zzijVar2;
        int i12;
        int i13;
        int iZzc;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        zzij zzijVar3;
        int i19;
        int i20;
        int i21;
        int iZzd;
        int i22;
        int i23;
        int i24;
        int iZza;
        int i25;
        int i26;
        int iZzc2;
        int i27;
        int i28;
        Unsafe unsafe2;
        Object obj;
        zzkc zzkcVarZza;
        zzij zzijVar4;
        int i29;
        int i30;
        Unsafe unsafe3;
        int i31;
        int iZzc3;
        int iZza2;
        int i32;
        Unsafe unsafe4;
        int i33;
        int i34;
        int i35;
        zzij zzijVar5;
        int i36;
        int i37;
        zzkc zzkcVar;
        zzij zzijVar6;
        int i38;
        int iZza3;
        zzlg<T> zzlgVar2 = this;
        T t3 = t2;
        byte[] bArr2 = bArr;
        int i39 = i4;
        i5 = i5;
        zzij zzijVar7 = zzijVar;
        zzf(t2);
        Unsafe unsafe5 = zzb;
        int iZza4 = i3;
        int i40 = -1;
        int i41 = 0;
        int i42 = 0;
        int i43 = 0;
        int i44 = 1048575;
        while (true) {
            if (iZza4 < i39) {
                int i45 = iZza4 + 1;
                int i46 = bArr2[iZza4];
                if (i46 < 0) {
                    int iZza5 = zzig.zza(i46, bArr2, i45, zzijVar7);
                    i8 = zzijVar7.zza;
                    i45 = iZza5;
                } else {
                    i8 = i46;
                }
                int i47 = (i8 == true ? 1 : 0) >>> 3;
                int i48 = (i8 == true ? 1 : 0) & 7;
                int iZza6 = i47 > i40 ? (i47 < zzlgVar2.zze || i47 > zzlgVar2.zzf) ? -1 : zzlgVar2.zza(i47, i41 / 3) : zzlgVar2.zza(i47);
                if (iZza6 != -1) {
                    int[] iArr = zzlgVar2.zzc;
                    int i49 = iArr[iZza6 + 1];
                    int i50 = (i49 & 267386880) >>> 20;
                    int i51 = i45;
                    boolean z2 = i8 == true ? 1 : 0;
                    long j3 = i49 & 1048575;
                    if (i50 <= 17) {
                        int i52 = iArr[iZza6 + 2];
                        int i53 = 1 << (i52 >>> 20);
                        int i54 = 1048575;
                        int i55 = i52 & 1048575;
                        i41 = iZza6;
                        if (i55 != i44) {
                            if (i44 != 1048575) {
                                unsafe5.putInt(t3, i44, i43);
                                i54 = 1048575;
                            }
                            i44 = i55;
                            i10 = i55 == i54 ? 0 : unsafe5.getInt(t3, i55);
                        } else {
                            i10 = i43;
                            i44 = i44;
                        }
                        switch (i50) {
                            case 0:
                                i5 = i5;
                                zzijVar7 = zzijVar7;
                                i41 = i41;
                                i51 = i51;
                                i13 = z2 ? 1 : 0;
                                i40 = i47;
                                unsafe5 = unsafe5;
                                if (i48 == 1) {
                                    zzml.zza(t3, j3, zzig.zza(bArr2, i51));
                                    iZzc = i51 + 8;
                                    i16 = i10 | i53;
                                    unsafe5 = unsafe5;
                                    i39 = i4;
                                    i41 = i41;
                                    zzijVar7 = zzijVar7;
                                    i40 = i40;
                                    i42 = i13;
                                    i44 = i44;
                                    iZza4 = iZzc;
                                    i43 = i16;
                                } else {
                                    i5 = i5;
                                    this = zzlgVar2;
                                    unsafe = unsafe5;
                                    i12 = i51;
                                    zzijVar2 = zzijVar7;
                                    i9 = i40;
                                    i8 = i13;
                                    i11 = i41;
                                }
                                break;
                            case 1:
                                i5 = i5;
                                zzijVar7 = zzijVar7;
                                i41 = i41;
                                i51 = i51;
                                i13 = z2 ? 1 : 0;
                                i40 = i47;
                                unsafe5 = unsafe5;
                                if (i48 == 5) {
                                    zzml.zza((Object) t3, j3, zzig.zzb(bArr2, i51));
                                    iZzc = i51 + 4;
                                    i16 = i10 | i53;
                                    unsafe5 = unsafe5;
                                    i39 = i4;
                                    i41 = i41;
                                    zzijVar7 = zzijVar7;
                                    i40 = i40;
                                    i42 = i13;
                                    i44 = i44;
                                    iZza4 = iZzc;
                                    i43 = i16;
                                } else {
                                    i5 = i5;
                                    this = zzlgVar2;
                                    unsafe = unsafe5;
                                    i12 = i51;
                                    zzijVar2 = zzijVar7;
                                    i9 = i40;
                                    i8 = i13;
                                    i11 = i41;
                                }
                                break;
                            case 2:
                            case 3:
                                i14 = i5;
                                zzijVar7 = zzijVar7;
                                i41 = i41;
                                i51 = i51;
                                i13 = z2 ? 1 : 0;
                                i40 = i47;
                                unsafe5 = unsafe5;
                                if (i48 == 0) {
                                    int iZzd2 = zzig.zzd(bArr2, i51, zzijVar7);
                                    unsafe5.putLong(t2, j3, zzijVar7.zzb);
                                    i15 = i10 | i53;
                                    unsafe5 = unsafe5;
                                    i39 = i4;
                                    iZza4 = iZzd2;
                                    i5 = i14;
                                    i41 = i41;
                                    zzijVar7 = zzijVar7;
                                    i40 = i40;
                                    i42 = i13 == true ? 1 : 0;
                                    i43 = i15;
                                } else {
                                    i5 = i14;
                                    i5 = i5;
                                    this = zzlgVar2;
                                    unsafe = unsafe5;
                                    i12 = i51;
                                    zzijVar2 = zzijVar7;
                                    i9 = i40;
                                    i8 = i13;
                                    i11 = i41;
                                }
                                break;
                            case 4:
                            case 11:
                                i14 = i5;
                                zzijVar7 = zzijVar7;
                                i41 = i41;
                                i51 = i51;
                                i13 = z2 ? 1 : 0;
                                i40 = i47;
                                unsafe5 = unsafe5;
                                if (i48 == 0) {
                                    iZzc = zzig.zzc(bArr2, i51, zzijVar7);
                                    unsafe5.putInt(t3, j3, zzijVar7.zza);
                                    i16 = i10 | i53;
                                    i5 = i14;
                                    unsafe5 = unsafe5;
                                    i39 = i4;
                                    i41 = i41;
                                    zzijVar7 = zzijVar7;
                                    i40 = i40;
                                    i42 = i13;
                                    i44 = i44;
                                    iZza4 = iZzc;
                                    i43 = i16;
                                } else {
                                    i5 = i14;
                                    i5 = i5;
                                    this = zzlgVar2;
                                    unsafe = unsafe5;
                                    i12 = i51;
                                    zzijVar2 = zzijVar7;
                                    i9 = i40;
                                    i8 = i13;
                                    i11 = i41;
                                }
                                break;
                            case 5:
                            case 14:
                                i14 = i5;
                                zzijVar7 = zzijVar7;
                                i41 = i41;
                                i51 = i51;
                                i13 = z2 ? 1 : 0;
                                i40 = i47;
                                unsafe5 = unsafe5;
                                if (i48 == 1) {
                                    unsafe5.putLong(t2, j3, zzig.zzd(bArr2, i51));
                                    iZzc = i51 + 8;
                                    i16 = i10 | i53;
                                    unsafe5 = unsafe5;
                                    i39 = i4;
                                    i5 = i14;
                                    i41 = i41;
                                    zzijVar7 = zzijVar7;
                                    i40 = i40;
                                    i42 = i13;
                                    i44 = i44;
                                    iZza4 = iZzc;
                                    i43 = i16;
                                } else {
                                    i5 = i14;
                                    i5 = i5;
                                    this = zzlgVar2;
                                    unsafe = unsafe5;
                                    i12 = i51;
                                    zzijVar2 = zzijVar7;
                                    i9 = i40;
                                    i8 = i13;
                                    i11 = i41;
                                }
                                break;
                            case 6:
                            case 13:
                                i14 = i5;
                                zzijVar7 = zzijVar7;
                                i41 = i41;
                                i51 = i51;
                                i13 = z2 ? 1 : 0;
                                i40 = i47;
                                unsafe5 = unsafe5;
                                if (i48 == 5) {
                                    unsafe5.putInt(t3, j3, zzig.zzc(bArr2, i51));
                                    iZzc = i51 + 4;
                                    i16 = i10 | i53;
                                    i5 = i14;
                                    unsafe5 = unsafe5;
                                    i39 = i4;
                                    i41 = i41;
                                    zzijVar7 = zzijVar7;
                                    i40 = i40;
                                    i42 = i13;
                                    i44 = i44;
                                    iZza4 = iZzc;
                                    i43 = i16;
                                } else {
                                    i5 = i14;
                                    i5 = i5;
                                    this = zzlgVar2;
                                    unsafe = unsafe5;
                                    i12 = i51;
                                    zzijVar2 = zzijVar7;
                                    i9 = i40;
                                    i8 = i13;
                                    i11 = i41;
                                }
                                break;
                            case 7:
                                i14 = i5;
                                zzijVar7 = zzijVar7;
                                i41 = i41;
                                i51 = i51;
                                i13 = z2 ? 1 : 0;
                                i40 = i47;
                                unsafe5 = unsafe5;
                                if (i48 == 0) {
                                    iZzc = zzig.zzd(bArr2, i51, zzijVar7);
                                    zzml.zzc(t3, j3, zzijVar7.zzb != 0);
                                    i16 = i10 | i53;
                                    i5 = i14;
                                    unsafe5 = unsafe5;
                                    i39 = i4;
                                    i41 = i41;
                                    zzijVar7 = zzijVar7;
                                    i40 = i40;
                                    i42 = i13;
                                    i44 = i44;
                                    iZza4 = iZzc;
                                    i43 = i16;
                                } else {
                                    i5 = i14;
                                    i5 = i5;
                                    this = zzlgVar2;
                                    unsafe = unsafe5;
                                    i12 = i51;
                                    zzijVar2 = zzijVar7;
                                    i9 = i40;
                                    i8 = i13;
                                    i11 = i41;
                                }
                                break;
                            case 8:
                                i14 = i5;
                                zzijVar7 = zzijVar7;
                                i41 = i41;
                                i51 = i51;
                                i13 = z2 ? 1 : 0;
                                i40 = i47;
                                unsafe5 = unsafe5;
                                if (i48 == 2) {
                                    if (zzg(i49)) {
                                        iZzc = zzig.zzb(bArr2, i51, zzijVar7);
                                    } else {
                                        iZzc = zzig.zzc(bArr2, i51, zzijVar7);
                                        int i56 = zzijVar7.zza;
                                        if (i56 < 0) {
                                            throw zzkb.zzf();
                                        }
                                        if (i56 == 0) {
                                            zzijVar7.zzc = "";
                                        } else {
                                            zzijVar7.zzc = new String(bArr2, iZzc, i56, zzjv.zza);
                                            iZzc += i56;
                                        }
                                    }
                                    unsafe5.putObject(t3, j3, zzijVar7.zzc);
                                    i16 = i10 | i53;
                                    i5 = i14;
                                    unsafe5 = unsafe5;
                                    i39 = i4;
                                    i41 = i41;
                                    zzijVar7 = zzijVar7;
                                    i40 = i40;
                                    i42 = i13;
                                    i44 = i44;
                                    iZza4 = iZzc;
                                    i43 = i16;
                                } else {
                                    i5 = i14;
                                    i5 = i5;
                                    this = zzlgVar2;
                                    unsafe = unsafe5;
                                    i12 = i51;
                                    zzijVar2 = zzijVar7;
                                    i9 = i40;
                                    i8 = i13;
                                    i11 = i41;
                                }
                                break;
                            case 9:
                                i5 = i5;
                                zzijVar7 = zzijVar7;
                                i41 = i41;
                                i17 = z2 ? 1 : 0;
                                i51 = i51;
                                i40 = i47;
                                unsafe5 = unsafe5;
                                if (i48 == 2) {
                                    Object objZza = zzlgVar2.zza((Object) t3, i41);
                                    zzlu zzluVarZze = zzlgVar2.zze(i41);
                                    i13 = i17 == true ? 1 : 0;
                                    iZzc = zzig.zza(objZza, zzluVarZze, bArr, i51, i4, zzijVar);
                                    zzlgVar2.zza(t3, i41, objZza);
                                    i16 = i10 | i53;
                                    unsafe5 = unsafe5;
                                    i39 = i4;
                                    i5 = i5;
                                    i41 = i41;
                                    zzijVar7 = zzijVar7;
                                    i40 = i40;
                                    i42 = i13;
                                    i44 = i44;
                                    iZza4 = iZzc;
                                    i43 = i16;
                                } else {
                                    i13 = i17;
                                    i5 = i5;
                                    this = zzlgVar2;
                                    unsafe = unsafe5;
                                    i12 = i51;
                                    zzijVar2 = zzijVar7;
                                    i9 = i40;
                                    i8 = i13;
                                    i11 = i41;
                                }
                                break;
                            case 10:
                                i5 = i5;
                                zzijVar7 = zzijVar7;
                                i41 = i41;
                                i17 = z2 ? 1 : 0;
                                i51 = i51;
                                i40 = i47;
                                unsafe5 = unsafe5;
                                if (i48 == 2) {
                                    iZzc = zzig.zza(bArr2, i51, zzijVar7);
                                    unsafe5.putObject(t3, j3, zzijVar7.zzc);
                                    i16 = i10 | i53;
                                    i42 = i17 == true ? 1 : 0;
                                    unsafe5 = unsafe5;
                                    i39 = i4;
                                    i41 = i41;
                                    zzijVar7 = zzijVar7;
                                    i40 = i40;
                                    i44 = i44;
                                    iZza4 = iZzc;
                                    i43 = i16;
                                } else {
                                    i13 = i17;
                                    i5 = i5;
                                    this = zzlgVar2;
                                    unsafe = unsafe5;
                                    i12 = i51;
                                    zzijVar2 = zzijVar7;
                                    i9 = i40;
                                    i8 = i13;
                                    i11 = i41;
                                }
                                break;
                            case 12:
                                i39 = i4;
                                i5 = i5;
                                zzijVar7 = zzijVar7;
                                i41 = i41;
                                i51 = i51;
                                i13 = z2 ? 1 : 0;
                                i40 = i47;
                                unsafe5 = unsafe5;
                                if (i48 == 0) {
                                    int iZzc4 = zzig.zzc(bArr2, i51, zzijVar7);
                                    int i57 = zzijVar7.zza;
                                    zzjx zzjxVarZzd = zzlgVar2.zzd(i41);
                                    if ((i49 & Integer.MIN_VALUE) == 0 || zzjxVarZzd == null || zzjxVarZzd.zza(i57)) {
                                        unsafe5.putInt(t3, j3, i57);
                                        i42 = i13 == true ? 1 : 0;
                                        i43 = i10 | i53;
                                    } else {
                                        zzc(t2).zza(i13 == true ? 1 : 0, Long.valueOf(i57));
                                        i42 = i13 == true ? 1 : 0;
                                        i43 = i10;
                                    }
                                    iZza4 = iZzc4;
                                } else {
                                    i5 = i5;
                                    this = zzlgVar2;
                                    unsafe = unsafe5;
                                    i12 = i51;
                                    zzijVar2 = zzijVar7;
                                    i9 = i40;
                                    i8 = i13;
                                    i11 = i41;
                                }
                                break;
                            case 15:
                                i5 = i5;
                                zzijVar7 = zzijVar7;
                                i41 = i41;
                                i51 = i51;
                                i13 = z2 ? 1 : 0;
                                i40 = i47;
                                unsafe5 = unsafe5;
                                if (i48 == 0) {
                                    iZzc = zzig.zzc(bArr2, i51, zzijVar7);
                                    unsafe5.putInt(t3, j3, zziw.zza(zzijVar7.zza));
                                    i16 = i10 | i53;
                                    unsafe5 = unsafe5;
                                    i39 = i4;
                                    i41 = i41;
                                    zzijVar7 = zzijVar7;
                                    i40 = i40;
                                    i42 = i13;
                                    i44 = i44;
                                    iZza4 = iZzc;
                                    i43 = i16;
                                } else {
                                    i5 = i5;
                                    this = zzlgVar2;
                                    unsafe = unsafe5;
                                    i12 = i51;
                                    zzijVar2 = zzijVar7;
                                    i9 = i40;
                                    i8 = i13;
                                    i11 = i41;
                                }
                                break;
                            case 16:
                                if (i48 == 0) {
                                    int iZzd3 = zzig.zzd(bArr2, i51, zzijVar7);
                                    unsafe5.putLong(t2, j3, zziw.zza(zzijVar7.zzb));
                                    i15 = i10 | i53;
                                    unsafe5 = unsafe5;
                                    i39 = i4;
                                    i5 = i5;
                                    i41 = i41;
                                    zzijVar7 = zzijVar7;
                                    i40 = i47;
                                    i42 = z2 ? 1 : 0;
                                    iZza4 = iZzd3;
                                    i43 = i15;
                                } else {
                                    zzijVar7 = zzijVar7;
                                    unsafe5 = unsafe5;
                                    i41 = i41;
                                    i40 = i47;
                                    i51 = i51;
                                    i5 = i5;
                                    i13 = z2 ? 1 : 0;
                                    i5 = i5;
                                    this = zzlgVar2;
                                    unsafe = unsafe5;
                                    i12 = i51;
                                    zzijVar2 = zzijVar7;
                                    i9 = i40;
                                    i8 = i13;
                                    i11 = i41;
                                }
                                break;
                            case 17:
                                if (i48 == 3) {
                                    Object objZza2 = zzlgVar2.zza((Object) t3, i41);
                                    iZza4 = zzig.zza(objZza2, zzlgVar2.zze(i41), bArr, i51, i4, (i47 << 3) | 4, zzijVar);
                                    zzlgVar2.zza(t3, i41, objZza2);
                                    i43 = i10 | i53;
                                    i42 = z2 ? 1 : 0;
                                    i41 = i41;
                                    i40 = i47;
                                    i44 = i44;
                                    i39 = i4;
                                    i5 = i5;
                                } else {
                                    i13 = z2 ? 1 : 0;
                                    i40 = i47;
                                    unsafe5 = unsafe5;
                                    i5 = i5;
                                    this = zzlgVar2;
                                    unsafe = unsafe5;
                                    i12 = i51;
                                    zzijVar2 = zzijVar7;
                                    i9 = i40;
                                    i8 = i13;
                                    i11 = i41;
                                }
                                break;
                            default:
                                i13 = z2 ? 1 : 0;
                                i40 = i47;
                                unsafe5 = unsafe5;
                                i5 = i5;
                                this = zzlgVar2;
                                unsafe = unsafe5;
                                i12 = i51;
                                zzijVar2 = zzijVar7;
                                i9 = i40;
                                i8 = i13;
                                i11 = i41;
                                break;
                        }
                    } else {
                        i10 = i43;
                        i44 = i44;
                        zzij zzijVar8 = zzijVar7;
                        int i58 = z2 ? 1 : 0;
                        i9 = i47;
                        Unsafe unsafe6 = unsafe5;
                        int i59 = i4;
                        if (i50 != 27) {
                            Unsafe unsafe7 = unsafe6;
                            if (i50 <= 49) {
                                long j4 = i49;
                                Unsafe unsafe8 = zzb;
                                zzkc zzkcVar2 = (zzkc) unsafe8.getObject(t3, j3);
                                if (zzkcVar2.zzc()) {
                                    zzkcVarZza = zzkcVar2;
                                } else {
                                    zzkcVarZza = zzkcVar2.zza(zzkcVar2.size() << 1);
                                    unsafe8.putObject(t3, j3, zzkcVarZza);
                                }
                                switch (i50) {
                                    case 18:
                                    case C24020c9.f164483J /* 35 */:
                                        i5 = i5;
                                        i41 = iZza6;
                                        zzijVar4 = zzijVar8;
                                        i29 = i51;
                                        i30 = i58 == true ? 1 : 0;
                                        unsafe3 = unsafe7;
                                        i31 = i59;
                                        if (i48 != 2) {
                                            if (i48 == 1) {
                                                zzje zzjeVar = (zzje) zzkcVarZza;
                                                zzjeVar.zza(zzig.zza(bArr2, i29));
                                                iZzc3 = i29 + 8;
                                                while (iZzc3 < i31) {
                                                    int iZzc5 = zzig.zzc(bArr2, iZzc3, zzijVar4);
                                                    if (i30 == zzijVar4.zza) {
                                                        zzjeVar.zza(zzig.zza(bArr2, iZzc5));
                                                        iZzc3 = iZzc5 + 8;
                                                    }
                                                }
                                            } else {
                                                iZza2 = i29;
                                            }
                                            if (iZza2 == i29) {
                                                i12 = iZza2;
                                                this = zzlgVar2;
                                                i5 = i5;
                                                unsafe = unsafe3;
                                                i8 = i30;
                                                zzijVar2 = zzijVar4;
                                                t3 = t2;
                                                i11 = i41;
                                            } else {
                                                iZza4 = iZza2;
                                                i5 = i5;
                                                unsafe5 = unsafe3;
                                                i42 = i30;
                                                i39 = i31;
                                                zzijVar7 = zzijVar4;
                                                i40 = i9;
                                                i43 = i10;
                                                i44 = i44;
                                                t3 = t2;
                                            }
                                        } else {
                                            zzje zzjeVar2 = (zzje) zzkcVarZza;
                                            iZzc3 = zzig.zzc(bArr2, i29, zzijVar4);
                                            int i60 = zzijVar4.zza;
                                            int i61 = iZzc3 + i60;
                                            if (i61 > bArr2.length) {
                                                throw zzkb.zzi();
                                            }
                                            zzjeVar2.zzc(zzjeVar2.size() + (i60 / 8));
                                            while (iZzc3 < i61) {
                                                zzjeVar2.zza(zzig.zza(bArr2, iZzc3));
                                                iZzc3 += 8;
                                            }
                                            if (iZzc3 != i61) {
                                                throw zzkb.zzi();
                                            }
                                        }
                                        iZza2 = iZzc3;
                                        if (iZza2 == i29) {
                                            i12 = iZza2;
                                            this = zzlgVar2;
                                            i5 = i5;
                                            unsafe = unsafe3;
                                            i8 = i30;
                                            zzijVar2 = zzijVar4;
                                            t3 = t2;
                                            i11 = i41;
                                        } else {
                                            iZza4 = iZza2;
                                            i5 = i5;
                                            unsafe5 = unsafe3;
                                            i42 = i30;
                                            i39 = i31;
                                            zzijVar7 = zzijVar4;
                                            i40 = i9;
                                            i43 = i10;
                                            i44 = i44;
                                            t3 = t2;
                                        }
                                        break;
                                    case 19:
                                    case 36:
                                        i5 = i5;
                                        i41 = iZza6;
                                        zzijVar4 = zzijVar8;
                                        i29 = i51;
                                        i30 = i58 == true ? 1 : 0;
                                        unsafe3 = unsafe7;
                                        i31 = i59;
                                        if (i48 != 2) {
                                            if (i48 == 5) {
                                                zzjs zzjsVar = (zzjs) zzkcVarZza;
                                                zzjsVar.zza(zzig.zzb(bArr2, i29));
                                                iZzc3 = i29 + 4;
                                                while (iZzc3 < i31) {
                                                    int iZzc6 = zzig.zzc(bArr2, iZzc3, zzijVar4);
                                                    if (i30 == zzijVar4.zza) {
                                                        zzjsVar.zza(zzig.zzb(bArr2, iZzc6));
                                                        iZzc3 = iZzc6 + 4;
                                                    }
                                                }
                                            } else {
                                                iZza2 = i29;
                                            }
                                            if (iZza2 == i29) {
                                                i12 = iZza2;
                                                this = zzlgVar2;
                                                i5 = i5;
                                                unsafe = unsafe3;
                                                i8 = i30;
                                                zzijVar2 = zzijVar4;
                                                t3 = t2;
                                                i11 = i41;
                                            } else {
                                                iZza4 = iZza2;
                                                i5 = i5;
                                                unsafe5 = unsafe3;
                                                i42 = i30;
                                                i39 = i31;
                                                zzijVar7 = zzijVar4;
                                                i40 = i9;
                                                i43 = i10;
                                                i44 = i44;
                                                t3 = t2;
                                            }
                                        } else {
                                            zzjs zzjsVar2 = (zzjs) zzkcVarZza;
                                            iZzc3 = zzig.zzc(bArr2, i29, zzijVar4);
                                            int i62 = zzijVar4.zza;
                                            int i63 = iZzc3 + i62;
                                            if (i63 > bArr2.length) {
                                                throw zzkb.zzi();
                                            }
                                            zzjsVar2.zzc(zzjsVar2.size() + (i62 / 4));
                                            while (iZzc3 < i63) {
                                                zzjsVar2.zza(zzig.zzb(bArr2, iZzc3));
                                                iZzc3 += 4;
                                            }
                                            if (iZzc3 != i63) {
                                                throw zzkb.zzi();
                                            }
                                        }
                                        iZza2 = iZzc3;
                                        if (iZza2 == i29) {
                                            i12 = iZza2;
                                            this = zzlgVar2;
                                            i5 = i5;
                                            unsafe = unsafe3;
                                            i8 = i30;
                                            zzijVar2 = zzijVar4;
                                            t3 = t2;
                                            i11 = i41;
                                        } else {
                                            iZza4 = iZza2;
                                            i5 = i5;
                                            unsafe5 = unsafe3;
                                            i42 = i30;
                                            i39 = i31;
                                            zzijVar7 = zzijVar4;
                                            i40 = i9;
                                            i43 = i10;
                                            i44 = i44;
                                            t3 = t2;
                                        }
                                        break;
                                    case 20:
                                    case 21:
                                    case 37:
                                    case C24020c9.f164484K /* 38 */:
                                        i5 = i5;
                                        i41 = iZza6;
                                        zzijVar4 = zzijVar8;
                                        i29 = i51;
                                        i30 = i58 == true ? 1 : 0;
                                        unsafe3 = unsafe7;
                                        i31 = i59;
                                        if (i48 != 2) {
                                            if (i48 == 0) {
                                                zzkn zzknVar = (zzkn) zzkcVarZza;
                                                iZzc3 = zzig.zzd(bArr2, i29, zzijVar4);
                                                zzknVar.zza(zzijVar4.zzb);
                                                while (iZzc3 < i31) {
                                                    int iZzc7 = zzig.zzc(bArr2, iZzc3, zzijVar4);
                                                    if (i30 == zzijVar4.zza) {
                                                        iZzc3 = zzig.zzd(bArr2, iZzc7, zzijVar4);
                                                        zzknVar.zza(zzijVar4.zzb);
                                                    }
                                                }
                                            } else {
                                                iZza2 = i29;
                                            }
                                            if (iZza2 == i29) {
                                                i12 = iZza2;
                                                this = zzlgVar2;
                                                i5 = i5;
                                                unsafe = unsafe3;
                                                i8 = i30;
                                                zzijVar2 = zzijVar4;
                                                t3 = t2;
                                                i11 = i41;
                                            } else {
                                                iZza4 = iZza2;
                                                i5 = i5;
                                                unsafe5 = unsafe3;
                                                i42 = i30;
                                                i39 = i31;
                                                zzijVar7 = zzijVar4;
                                                i40 = i9;
                                                i43 = i10;
                                                i44 = i44;
                                                t3 = t2;
                                            }
                                        } else {
                                            zzkn zzknVar2 = (zzkn) zzkcVarZza;
                                            iZzc3 = zzig.zzc(bArr2, i29, zzijVar4);
                                            int i64 = zzijVar4.zza + iZzc3;
                                            while (iZzc3 < i64) {
                                                iZzc3 = zzig.zzd(bArr2, iZzc3, zzijVar4);
                                                zzknVar2.zza(zzijVar4.zzb);
                                            }
                                            if (iZzc3 != i64) {
                                                throw zzkb.zzi();
                                            }
                                        }
                                        iZza2 = iZzc3;
                                        if (iZza2 == i29) {
                                            i12 = iZza2;
                                            this = zzlgVar2;
                                            i5 = i5;
                                            unsafe = unsafe3;
                                            i8 = i30;
                                            zzijVar2 = zzijVar4;
                                            t3 = t2;
                                            i11 = i41;
                                        } else {
                                            iZza4 = iZza2;
                                            i5 = i5;
                                            unsafe5 = unsafe3;
                                            i42 = i30;
                                            i39 = i31;
                                            zzijVar7 = zzijVar4;
                                            i40 = i9;
                                            i43 = i10;
                                            i44 = i44;
                                            t3 = t2;
                                        }
                                        break;
                                    case 22:
                                    case 29:
                                    case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                                    case 43:
                                        i41 = iZza6;
                                        zzijVar4 = zzijVar8;
                                        i32 = i51;
                                        i30 = i58 == true ? 1 : 0;
                                        unsafe4 = unsafe7;
                                        i31 = i59;
                                        i33 = i5;
                                        if (i48 != 2) {
                                            if (i48 == 0) {
                                                i29 = i32;
                                                i5 = i33;
                                                unsafe3 = unsafe4;
                                                iZzc3 = zzig.zza(i30 == true ? 1 : 0, bArr, i29, i4, (zzkc<?>) zzkcVarZza, zzijVar);
                                                iZza2 = iZzc3;
                                                if (iZza2 == i29) {
                                                    i12 = iZza2;
                                                    this = zzlgVar2;
                                                    i5 = i5;
                                                    unsafe = unsafe3;
                                                    i8 = i30;
                                                    zzijVar2 = zzijVar4;
                                                    t3 = t2;
                                                    i11 = i41;
                                                } else {
                                                    iZza4 = iZza2;
                                                    i5 = i5;
                                                    unsafe5 = unsafe3;
                                                    i42 = i30;
                                                    i39 = i31;
                                                    zzijVar7 = zzijVar4;
                                                    i40 = i9;
                                                    i43 = i10;
                                                    i44 = i44;
                                                    t3 = t2;
                                                }
                                            }
                                            i29 = i32;
                                            i5 = i33;
                                            unsafe3 = unsafe4;
                                            iZza2 = i29;
                                            if (iZza2 == i29) {
                                                i12 = iZza2;
                                                this = zzlgVar2;
                                                i5 = i5;
                                                unsafe = unsafe3;
                                                i8 = i30;
                                                zzijVar2 = zzijVar4;
                                                t3 = t2;
                                                i11 = i41;
                                            } else {
                                                iZza4 = iZza2;
                                                i5 = i5;
                                                unsafe5 = unsafe3;
                                                i42 = i30;
                                                i39 = i31;
                                                zzijVar7 = zzijVar4;
                                                i40 = i9;
                                                i43 = i10;
                                                i44 = i44;
                                                t3 = t2;
                                            }
                                            break;
                                        } else {
                                            iZza2 = zzig.zza(bArr2, i32, (zzkc<?>) zzkcVarZza, zzijVar4);
                                            i29 = i32;
                                            i5 = i33;
                                            unsafe3 = unsafe4;
                                            if (iZza2 == i29) {
                                                i12 = iZza2;
                                                this = zzlgVar2;
                                                i5 = i5;
                                                unsafe = unsafe3;
                                                i8 = i30;
                                                zzijVar2 = zzijVar4;
                                                t3 = t2;
                                                i11 = i41;
                                            } else {
                                                iZza4 = iZza2;
                                                i5 = i5;
                                                unsafe5 = unsafe3;
                                                i42 = i30;
                                                i39 = i31;
                                                zzijVar7 = zzijVar4;
                                                i40 = i9;
                                                i43 = i10;
                                                i44 = i44;
                                                t3 = t2;
                                            }
                                        }
                                        break;
                                    case 23:
                                    case 32:
                                    case 40:
                                    case 46:
                                        i41 = iZza6;
                                        zzijVar4 = zzijVar8;
                                        i32 = i51;
                                        i30 = i58 == true ? 1 : 0;
                                        unsafe4 = unsafe7;
                                        i31 = i59;
                                        i33 = i5;
                                        if (i48 != 2) {
                                            if (i48 == 1) {
                                                zzkn zzknVar3 = (zzkn) zzkcVarZza;
                                                zzknVar3.zza(zzig.zzd(bArr2, i32));
                                                i34 = i32 + 8;
                                                while (i34 < i31) {
                                                    int iZzc8 = zzig.zzc(bArr2, i34, zzijVar4);
                                                    if (i30 != zzijVar4.zza) {
                                                        i29 = i32;
                                                        i5 = i33;
                                                        iZza2 = i34;
                                                        unsafe3 = unsafe4;
                                                        if (iZza2 == i29) {
                                                            i12 = iZza2;
                                                            this = zzlgVar2;
                                                            i5 = i5;
                                                            unsafe = unsafe3;
                                                            i8 = i30;
                                                            zzijVar2 = zzijVar4;
                                                            t3 = t2;
                                                            i11 = i41;
                                                        } else {
                                                            iZza4 = iZza2;
                                                            i5 = i5;
                                                            unsafe5 = unsafe3;
                                                            i42 = i30;
                                                            i39 = i31;
                                                            zzijVar7 = zzijVar4;
                                                            i40 = i9;
                                                            i43 = i10;
                                                            i44 = i44;
                                                            t3 = t2;
                                                        }
                                                    } else {
                                                        zzknVar3.zza(zzig.zzd(bArr2, iZzc8));
                                                        i34 = iZzc8 + 8;
                                                    }
                                                    break;
                                                }
                                                i29 = i32;
                                                i5 = i33;
                                                iZza2 = i34;
                                                unsafe3 = unsafe4;
                                                if (iZza2 == i29) {
                                                    i12 = iZza2;
                                                    this = zzlgVar2;
                                                    i5 = i5;
                                                    unsafe = unsafe3;
                                                    i8 = i30;
                                                    zzijVar2 = zzijVar4;
                                                    t3 = t2;
                                                    i11 = i41;
                                                } else {
                                                    iZza4 = iZza2;
                                                    i5 = i5;
                                                    unsafe5 = unsafe3;
                                                    i42 = i30;
                                                    i39 = i31;
                                                    zzijVar7 = zzijVar4;
                                                    i40 = i9;
                                                    i43 = i10;
                                                    i44 = i44;
                                                    t3 = t2;
                                                }
                                            }
                                            i29 = i32;
                                            i5 = i33;
                                            unsafe3 = unsafe4;
                                            iZza2 = i29;
                                            if (iZza2 == i29) {
                                                i12 = iZza2;
                                                this = zzlgVar2;
                                                i5 = i5;
                                                unsafe = unsafe3;
                                                i8 = i30;
                                                zzijVar2 = zzijVar4;
                                                t3 = t2;
                                                i11 = i41;
                                            } else {
                                                iZza4 = iZza2;
                                                i5 = i5;
                                                unsafe5 = unsafe3;
                                                i42 = i30;
                                                i39 = i31;
                                                zzijVar7 = zzijVar4;
                                                i40 = i9;
                                                i43 = i10;
                                                i44 = i44;
                                                t3 = t2;
                                            }
                                            break;
                                        } else {
                                            zzkn zzknVar4 = (zzkn) zzkcVarZza;
                                            iZza2 = zzig.zzc(bArr2, i32, zzijVar4);
                                            int i65 = zzijVar4.zza;
                                            int i66 = iZza2 + i65;
                                            if (i66 > bArr2.length) {
                                                throw zzkb.zzi();
                                            }
                                            zzknVar4.zzd(zzknVar4.size() + (i65 / 8));
                                            while (iZza2 < i66) {
                                                zzknVar4.zza(zzig.zzd(bArr2, iZza2));
                                                iZza2 += 8;
                                            }
                                            if (iZza2 != i66) {
                                                throw zzkb.zzi();
                                            }
                                            i29 = i32;
                                            i5 = i33;
                                            unsafe3 = unsafe4;
                                            if (iZza2 == i29) {
                                                i12 = iZza2;
                                                this = zzlgVar2;
                                                i5 = i5;
                                                unsafe = unsafe3;
                                                i8 = i30;
                                                zzijVar2 = zzijVar4;
                                                t3 = t2;
                                                i11 = i41;
                                            } else {
                                                iZza4 = iZza2;
                                                i5 = i5;
                                                unsafe5 = unsafe3;
                                                i42 = i30;
                                                i39 = i31;
                                                zzijVar7 = zzijVar4;
                                                i40 = i9;
                                                i43 = i10;
                                                i44 = i44;
                                                t3 = t2;
                                            }
                                        }
                                        break;
                                    case 24:
                                    case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                                    case 41:
                                    case 45:
                                        i41 = iZza6;
                                        zzijVar4 = zzijVar8;
                                        i32 = i51;
                                        i30 = i58 == true ? 1 : 0;
                                        unsafe4 = unsafe7;
                                        i31 = i59;
                                        i33 = i5;
                                        if (i48 != 2) {
                                            if (i48 == 5) {
                                                zzjw zzjwVar = (zzjw) zzkcVarZza;
                                                zzjwVar.zzd(zzig.zzc(bArr2, i32));
                                                i34 = i32 + 4;
                                                while (i34 < i31) {
                                                    int iZzc9 = zzig.zzc(bArr2, i34, zzijVar4);
                                                    if (i30 != zzijVar4.zza) {
                                                        i29 = i32;
                                                        i5 = i33;
                                                        iZza2 = i34;
                                                        unsafe3 = unsafe4;
                                                        if (iZza2 == i29) {
                                                            i12 = iZza2;
                                                            this = zzlgVar2;
                                                            i5 = i5;
                                                            unsafe = unsafe3;
                                                            i8 = i30;
                                                            zzijVar2 = zzijVar4;
                                                            t3 = t2;
                                                            i11 = i41;
                                                        } else {
                                                            iZza4 = iZza2;
                                                            i5 = i5;
                                                            unsafe5 = unsafe3;
                                                            i42 = i30;
                                                            i39 = i31;
                                                            zzijVar7 = zzijVar4;
                                                            i40 = i9;
                                                            i43 = i10;
                                                            i44 = i44;
                                                            t3 = t2;
                                                        }
                                                    } else {
                                                        zzjwVar.zzd(zzig.zzc(bArr2, iZzc9));
                                                        i34 = iZzc9 + 4;
                                                    }
                                                    break;
                                                }
                                                i29 = i32;
                                                i5 = i33;
                                                iZza2 = i34;
                                                unsafe3 = unsafe4;
                                                if (iZza2 == i29) {
                                                    i12 = iZza2;
                                                    this = zzlgVar2;
                                                    i5 = i5;
                                                    unsafe = unsafe3;
                                                    i8 = i30;
                                                    zzijVar2 = zzijVar4;
                                                    t3 = t2;
                                                    i11 = i41;
                                                } else {
                                                    iZza4 = iZza2;
                                                    i5 = i5;
                                                    unsafe5 = unsafe3;
                                                    i42 = i30;
                                                    i39 = i31;
                                                    zzijVar7 = zzijVar4;
                                                    i40 = i9;
                                                    i43 = i10;
                                                    i44 = i44;
                                                    t3 = t2;
                                                }
                                            }
                                            i29 = i32;
                                            i5 = i33;
                                            unsafe3 = unsafe4;
                                            iZza2 = i29;
                                            if (iZza2 == i29) {
                                                i12 = iZza2;
                                                this = zzlgVar2;
                                                i5 = i5;
                                                unsafe = unsafe3;
                                                i8 = i30;
                                                zzijVar2 = zzijVar4;
                                                t3 = t2;
                                                i11 = i41;
                                            } else {
                                                iZza4 = iZza2;
                                                i5 = i5;
                                                unsafe5 = unsafe3;
                                                i42 = i30;
                                                i39 = i31;
                                                zzijVar7 = zzijVar4;
                                                i40 = i9;
                                                i43 = i10;
                                                i44 = i44;
                                                t3 = t2;
                                            }
                                            break;
                                        } else {
                                            zzjw zzjwVar2 = (zzjw) zzkcVarZza;
                                            iZza2 = zzig.zzc(bArr2, i32, zzijVar4);
                                            int i67 = zzijVar4.zza;
                                            int i68 = iZza2 + i67;
                                            if (i68 > bArr2.length) {
                                                throw zzkb.zzi();
                                            }
                                            zzjwVar2.zze(zzjwVar2.size() + (i67 / 4));
                                            while (iZza2 < i68) {
                                                zzjwVar2.zzd(zzig.zzc(bArr2, iZza2));
                                                iZza2 += 4;
                                            }
                                            if (iZza2 != i68) {
                                                throw zzkb.zzi();
                                            }
                                            i29 = i32;
                                            i5 = i33;
                                            unsafe3 = unsafe4;
                                            if (iZza2 == i29) {
                                                i12 = iZza2;
                                                this = zzlgVar2;
                                                i5 = i5;
                                                unsafe = unsafe3;
                                                i8 = i30;
                                                zzijVar2 = zzijVar4;
                                                t3 = t2;
                                                i11 = i41;
                                            } else {
                                                iZza4 = iZza2;
                                                i5 = i5;
                                                unsafe5 = unsafe3;
                                                i42 = i30;
                                                i39 = i31;
                                                zzijVar7 = zzijVar4;
                                                i40 = i9;
                                                i43 = i10;
                                                i44 = i44;
                                                t3 = t2;
                                            }
                                        }
                                        break;
                                    case 25:
                                    case 42:
                                        i41 = iZza6;
                                        zzijVar4 = zzijVar8;
                                        i32 = i51;
                                        i30 = i58 == true ? 1 : 0;
                                        unsafe4 = unsafe7;
                                        i31 = i59;
                                        i33 = i5;
                                        if (i48 != 2) {
                                            if (i48 == 0) {
                                                zzii zziiVar = (zzii) zzkcVarZza;
                                                iZza2 = zzig.zzd(bArr2, i32, zzijVar4);
                                                zziiVar.zza(zzijVar4.zzb != 0);
                                                while (iZza2 < i31) {
                                                    int iZzc10 = zzig.zzc(bArr2, iZza2, zzijVar4);
                                                    if (i30 == zzijVar4.zza) {
                                                        iZza2 = zzig.zzd(bArr2, iZzc10, zzijVar4);
                                                        zziiVar.zza(zzijVar4.zzb != 0);
                                                    }
                                                }
                                            }
                                            i29 = i32;
                                            i5 = i33;
                                            unsafe3 = unsafe4;
                                            iZza2 = i29;
                                            if (iZza2 == i29) {
                                                i12 = iZza2;
                                                this = zzlgVar2;
                                                i5 = i5;
                                                unsafe = unsafe3;
                                                i8 = i30;
                                                zzijVar2 = zzijVar4;
                                                t3 = t2;
                                                i11 = i41;
                                            } else {
                                                iZza4 = iZza2;
                                                i5 = i5;
                                                unsafe5 = unsafe3;
                                                i42 = i30;
                                                i39 = i31;
                                                zzijVar7 = zzijVar4;
                                                i40 = i9;
                                                i43 = i10;
                                                i44 = i44;
                                                t3 = t2;
                                            }
                                        } else {
                                            zzii zziiVar2 = (zzii) zzkcVarZza;
                                            iZza2 = zzig.zzc(bArr2, i32, zzijVar4);
                                            int i69 = zzijVar4.zza + iZza2;
                                            while (iZza2 < i69) {
                                                iZza2 = zzig.zzd(bArr2, iZza2, zzijVar4);
                                                zziiVar2.zza(zzijVar4.zzb != 0);
                                            }
                                            if (iZza2 != i69) {
                                                throw zzkb.zzi();
                                            }
                                        }
                                        i29 = i32;
                                        i5 = i33;
                                        unsafe3 = unsafe4;
                                        if (iZza2 == i29) {
                                            i12 = iZza2;
                                            this = zzlgVar2;
                                            i5 = i5;
                                            unsafe = unsafe3;
                                            i8 = i30;
                                            zzijVar2 = zzijVar4;
                                            t3 = t2;
                                            i11 = i41;
                                        } else {
                                            iZza4 = iZza2;
                                            i5 = i5;
                                            unsafe5 = unsafe3;
                                            i42 = i30;
                                            i39 = i31;
                                            zzijVar7 = zzijVar4;
                                            i40 = i9;
                                            i43 = i10;
                                            i44 = i44;
                                            t3 = t2;
                                        }
                                        break;
                                    case 26:
                                        i41 = iZza6;
                                        zzijVar4 = zzijVar8;
                                        i32 = i51;
                                        i30 = i58 == true ? 1 : 0;
                                        unsafe4 = unsafe7;
                                        i31 = i59;
                                        i33 = i5;
                                        if (i48 == 2) {
                                            if ((j4 & 536870912) == 0) {
                                                iZza2 = zzig.zzc(bArr2, i32, zzijVar4);
                                                int i70 = zzijVar4.zza;
                                                if (i70 < 0) {
                                                    throw zzkb.zzf();
                                                }
                                                if (i70 == 0) {
                                                    zzkcVarZza.add("");
                                                } else {
                                                    zzkcVarZza.add(new String(bArr2, iZza2, i70, zzjv.zza));
                                                    iZza2 += i70;
                                                }
                                                while (iZza2 < i31) {
                                                    int iZzc11 = zzig.zzc(bArr2, iZza2, zzijVar4);
                                                    if (i30 == zzijVar4.zza) {
                                                        iZza2 = zzig.zzc(bArr2, iZzc11, zzijVar4);
                                                        int i71 = zzijVar4.zza;
                                                        if (i71 < 0) {
                                                            throw zzkb.zzf();
                                                        }
                                                        if (i71 == 0) {
                                                            zzkcVarZza.add("");
                                                        } else {
                                                            zzkcVarZza.add(new String(bArr2, iZza2, i71, zzjv.zza));
                                                            iZza2 += i71;
                                                        }
                                                    }
                                                }
                                            } else {
                                                iZza2 = zzig.zzc(bArr2, i32, zzijVar4);
                                                int i72 = zzijVar4.zza;
                                                if (i72 < 0) {
                                                    throw zzkb.zzf();
                                                }
                                                if (i72 == 0) {
                                                    zzkcVarZza.add("");
                                                } else {
                                                    int i73 = iZza2 + i72;
                                                    if (!zzmp.zzc(bArr2, iZza2, i73)) {
                                                        throw zzkb.zzd();
                                                    }
                                                    zzkcVarZza.add(new String(bArr2, iZza2, i72, zzjv.zza));
                                                    iZza2 = i73;
                                                }
                                                while (iZza2 < i31) {
                                                    int iZzc12 = zzig.zzc(bArr2, iZza2, zzijVar4);
                                                    if (i30 == zzijVar4.zza) {
                                                        iZza2 = zzig.zzc(bArr2, iZzc12, zzijVar4);
                                                        int i74 = zzijVar4.zza;
                                                        if (i74 < 0) {
                                                            throw zzkb.zzf();
                                                        }
                                                        if (i74 == 0) {
                                                            zzkcVarZza.add("");
                                                        } else {
                                                            int i75 = iZza2 + i74;
                                                            if (!zzmp.zzc(bArr2, iZza2, i75)) {
                                                                throw zzkb.zzd();
                                                            }
                                                            zzkcVarZza.add(new String(bArr2, iZza2, i74, zzjv.zza));
                                                            iZza2 = i75;
                                                        }
                                                    }
                                                }
                                            }
                                            i29 = i32;
                                            i5 = i33;
                                            unsafe3 = unsafe4;
                                            if (iZza2 == i29) {
                                                i12 = iZza2;
                                                this = zzlgVar2;
                                                i5 = i5;
                                                unsafe = unsafe3;
                                                i8 = i30;
                                                zzijVar2 = zzijVar4;
                                                t3 = t2;
                                                i11 = i41;
                                            } else {
                                                iZza4 = iZza2;
                                                i5 = i5;
                                                unsafe5 = unsafe3;
                                                i42 = i30;
                                                i39 = i31;
                                                zzijVar7 = zzijVar4;
                                                i40 = i9;
                                                i43 = i10;
                                                i44 = i44;
                                                t3 = t2;
                                            }
                                        }
                                        i29 = i32;
                                        i5 = i33;
                                        unsafe3 = unsafe4;
                                        iZza2 = i29;
                                        if (iZza2 == i29) {
                                            i12 = iZza2;
                                            this = zzlgVar2;
                                            i5 = i5;
                                            unsafe = unsafe3;
                                            i8 = i30;
                                            zzijVar2 = zzijVar4;
                                            t3 = t2;
                                            i11 = i41;
                                        } else {
                                            iZza4 = iZza2;
                                            i5 = i5;
                                            unsafe5 = unsafe3;
                                            i42 = i30;
                                            i39 = i31;
                                            zzijVar7 = zzijVar4;
                                            i40 = i9;
                                            i43 = i10;
                                            i44 = i44;
                                            t3 = t2;
                                        }
                                        break;
                                    case 27:
                                        i5 = i5;
                                        i59 = i59;
                                        i35 = iZza6;
                                        zzijVar5 = zzijVar8;
                                        i36 = i51;
                                        i37 = i58 == true ? 1 : 0;
                                        unsafe7 = unsafe7;
                                        if (i48 == 2) {
                                            zzijVar4 = zzijVar5;
                                            int iZzb = zzig.zzb(zzlgVar2.zze(i35), i37 == true ? 1 : 0, bArr, i36, i4, zzkcVarZza, zzijVar);
                                            i31 = i59;
                                            i41 = i35;
                                            i5 = i5;
                                            unsafe3 = unsafe7;
                                            i30 = i37 == true ? 1 : 0;
                                            iZza2 = iZzb;
                                            i29 = i36;
                                        } else {
                                            zzijVar4 = zzijVar5;
                                            i30 = i37;
                                            i31 = i59;
                                            unsafe3 = unsafe7;
                                            i29 = i36;
                                            i41 = i35;
                                            iZza2 = i29;
                                        }
                                        if (iZza2 == i29) {
                                            i12 = iZza2;
                                            this = zzlgVar2;
                                            i5 = i5;
                                            unsafe = unsafe3;
                                            i8 = i30;
                                            zzijVar2 = zzijVar4;
                                            t3 = t2;
                                            i11 = i41;
                                        } else {
                                            iZza4 = iZza2;
                                            i5 = i5;
                                            unsafe5 = unsafe3;
                                            i42 = i30;
                                            i39 = i31;
                                            zzijVar7 = zzijVar4;
                                            i40 = i9;
                                            i43 = i10;
                                            i44 = i44;
                                            t3 = t2;
                                        }
                                        break;
                                    case Service.MONITORING_FIELD_NUMBER /* 28 */:
                                        i5 = i5;
                                        i59 = i59;
                                        zzkc zzkcVar3 = zzkcVarZza;
                                        i35 = iZza6;
                                        zzijVar5 = zzijVar8;
                                        i36 = i51;
                                        i37 = i58 == true ? 1 : 0;
                                        unsafe7 = unsafe7;
                                        if (i48 == 2) {
                                            int iZzc13 = zzig.zzc(bArr2, i36, zzijVar5);
                                            int i76 = zzijVar5.zza;
                                            if (i76 < 0) {
                                                throw zzkb.zzf();
                                            }
                                            if (i76 > bArr2.length - iZzc13) {
                                                throw zzkb.zzi();
                                            }
                                            if (i76 == 0) {
                                                zzkcVar = zzkcVar3;
                                                zzkcVar.add(zzik.zza);
                                            } else {
                                                zzkcVar = zzkcVar3;
                                                zzkcVar.add(zzik.zza(bArr2, iZzc13, i76));
                                                iZzc13 += i76;
                                            }
                                            while (iZzc13 < i59) {
                                                int iZzc14 = zzig.zzc(bArr2, iZzc13, zzijVar5);
                                                if (i37 != zzijVar5.zza) {
                                                    iZza2 = iZzc13;
                                                    zzijVar4 = zzijVar5;
                                                    i30 = i37 == true ? 1 : 0;
                                                    i31 = i59;
                                                    unsafe3 = unsafe7;
                                                    i29 = i36;
                                                    i41 = i35;
                                                    if (iZza2 == i29) {
                                                        i12 = iZza2;
                                                        this = zzlgVar2;
                                                        i5 = i5;
                                                        unsafe = unsafe3;
                                                        i8 = i30;
                                                        zzijVar2 = zzijVar4;
                                                        t3 = t2;
                                                        i11 = i41;
                                                    } else {
                                                        iZza4 = iZza2;
                                                        i5 = i5;
                                                        unsafe5 = unsafe3;
                                                        i42 = i30;
                                                        i39 = i31;
                                                        zzijVar7 = zzijVar4;
                                                        i40 = i9;
                                                        i43 = i10;
                                                        i44 = i44;
                                                        t3 = t2;
                                                    }
                                                    break;
                                                } else {
                                                    iZzc13 = zzig.zzc(bArr2, iZzc14, zzijVar5);
                                                    int i77 = zzijVar5.zza;
                                                    if (i77 < 0) {
                                                        throw zzkb.zzf();
                                                    }
                                                    if (i77 > bArr2.length - iZzc13) {
                                                        throw zzkb.zzi();
                                                    }
                                                    if (i77 == 0) {
                                                        zzkcVar.add(zzik.zza);
                                                    } else {
                                                        zzkcVar.add(zzik.zza(bArr2, iZzc13, i77));
                                                        iZzc13 += i77;
                                                    }
                                                }
                                            }
                                            iZza2 = iZzc13;
                                            zzijVar4 = zzijVar5;
                                            i30 = i37 == true ? 1 : 0;
                                            i31 = i59;
                                            unsafe3 = unsafe7;
                                            i29 = i36;
                                            i41 = i35;
                                            if (iZza2 == i29) {
                                                i12 = iZza2;
                                                this = zzlgVar2;
                                                i5 = i5;
                                                unsafe = unsafe3;
                                                i8 = i30;
                                                zzijVar2 = zzijVar4;
                                                t3 = t2;
                                                i11 = i41;
                                            } else {
                                                iZza4 = iZza2;
                                                i5 = i5;
                                                unsafe5 = unsafe3;
                                                i42 = i30;
                                                i39 = i31;
                                                zzijVar7 = zzijVar4;
                                                i40 = i9;
                                                i43 = i10;
                                                i44 = i44;
                                                t3 = t2;
                                            }
                                        }
                                        zzijVar4 = zzijVar5;
                                        i30 = i37;
                                        i31 = i59;
                                        unsafe3 = unsafe7;
                                        i29 = i36;
                                        i41 = i35;
                                        iZza2 = i29;
                                        if (iZza2 == i29) {
                                            i12 = iZza2;
                                            this = zzlgVar2;
                                            i5 = i5;
                                            unsafe = unsafe3;
                                            i8 = i30;
                                            zzijVar2 = zzijVar4;
                                            t3 = t2;
                                            i11 = i41;
                                        } else {
                                            iZza4 = iZza2;
                                            i5 = i5;
                                            unsafe5 = unsafe3;
                                            i42 = i30;
                                            i39 = i31;
                                            zzijVar7 = zzijVar4;
                                            i40 = i9;
                                            i43 = i10;
                                            i44 = i44;
                                            t3 = t2;
                                        }
                                        break;
                                    case 30:
                                    case 44:
                                        i35 = iZza6;
                                        zzijVar6 = zzijVar8;
                                        i36 = i51;
                                        i38 = i58 == true ? 1 : 0;
                                        if (i48 != 2) {
                                            if (i48 == 0) {
                                                iZza3 = zzig.zza(i38 == true ? 1 : 0, bArr, i36, i4, (zzkc<?>) zzkcVarZza, zzijVar);
                                            }
                                            zzijVar4 = zzijVar6;
                                            i41 = i35;
                                            i29 = i36;
                                            i30 = i38;
                                            unsafe3 = unsafe7;
                                            i31 = i59;
                                            iZza2 = i29;
                                            if (iZza2 == i29) {
                                                i12 = iZza2;
                                                this = zzlgVar2;
                                                i5 = i5;
                                                unsafe = unsafe3;
                                                i8 = i30;
                                                zzijVar2 = zzijVar4;
                                                t3 = t2;
                                                i11 = i41;
                                            } else {
                                                iZza4 = iZza2;
                                                i5 = i5;
                                                unsafe5 = unsafe3;
                                                i42 = i30;
                                                i39 = i31;
                                                zzijVar7 = zzijVar4;
                                                i40 = i9;
                                                i43 = i10;
                                                i44 = i44;
                                                t3 = t2;
                                            }
                                        } else {
                                            iZza3 = zzig.zza(bArr2, i36, (zzkc<?>) zzkcVarZza, zzijVar6);
                                        }
                                        zzlw.zza(t2, i9, zzkcVarZza, zzlgVar2.zzd(i35), null, zzlgVar2.zzp);
                                        zzijVar4 = zzijVar6;
                                        i30 = i38 == true ? 1 : 0;
                                        iZza2 = iZza3;
                                        i31 = i59;
                                        unsafe3 = unsafe7;
                                        i29 = i36;
                                        i41 = i35;
                                        if (iZza2 == i29) {
                                            i12 = iZza2;
                                            this = zzlgVar2;
                                            i5 = i5;
                                            unsafe = unsafe3;
                                            i8 = i30;
                                            zzijVar2 = zzijVar4;
                                            t3 = t2;
                                            i11 = i41;
                                        } else {
                                            iZza4 = iZza2;
                                            i5 = i5;
                                            unsafe5 = unsafe3;
                                            i42 = i30;
                                            i39 = i31;
                                            zzijVar7 = zzijVar4;
                                            i40 = i9;
                                            i43 = i10;
                                            i44 = i44;
                                            t3 = t2;
                                        }
                                        break;
                                    case 33:
                                    case 47:
                                        i35 = iZza6;
                                        zzijVar6 = zzijVar8;
                                        i36 = i51;
                                        i38 = i58 == true ? 1 : 0;
                                        if (i48 != 2) {
                                            if (i48 == 0) {
                                                zzjw zzjwVar3 = (zzjw) zzkcVarZza;
                                                iZza2 = zzig.zzc(bArr2, i36, zzijVar6);
                                                zzjwVar3.zzd(zziw.zza(zzijVar6.zza));
                                                while (iZza2 < i59) {
                                                    int iZzc15 = zzig.zzc(bArr2, iZza2, zzijVar6);
                                                    if (i38 == zzijVar6.zza) {
                                                        iZza2 = zzig.zzc(bArr2, iZzc15, zzijVar6);
                                                        zzjwVar3.zzd(zziw.zza(zzijVar6.zza));
                                                    }
                                                }
                                            }
                                            zzijVar4 = zzijVar6;
                                            i41 = i35;
                                            i29 = i36;
                                            i30 = i38;
                                            unsafe3 = unsafe7;
                                            i31 = i59;
                                            iZza2 = i29;
                                            if (iZza2 == i29) {
                                                i12 = iZza2;
                                                this = zzlgVar2;
                                                i5 = i5;
                                                unsafe = unsafe3;
                                                i8 = i30;
                                                zzijVar2 = zzijVar4;
                                                t3 = t2;
                                                i11 = i41;
                                            } else {
                                                iZza4 = iZza2;
                                                i5 = i5;
                                                unsafe5 = unsafe3;
                                                i42 = i30;
                                                i39 = i31;
                                                zzijVar7 = zzijVar4;
                                                i40 = i9;
                                                i43 = i10;
                                                i44 = i44;
                                                t3 = t2;
                                            }
                                        } else {
                                            zzjw zzjwVar4 = (zzjw) zzkcVarZza;
                                            iZza2 = zzig.zzc(bArr2, i36, zzijVar6);
                                            int i78 = zzijVar6.zza + iZza2;
                                            while (iZza2 < i78) {
                                                iZza2 = zzig.zzc(bArr2, iZza2, zzijVar6);
                                                zzjwVar4.zzd(zziw.zza(zzijVar6.zza));
                                            }
                                            if (iZza2 != i78) {
                                                throw zzkb.zzi();
                                            }
                                        }
                                        i5 = i5;
                                        zzijVar4 = zzijVar6;
                                        i41 = i35;
                                        i29 = i36;
                                        i30 = i38;
                                        unsafe3 = unsafe7;
                                        i31 = i59;
                                        if (iZza2 == i29) {
                                            i12 = iZza2;
                                            this = zzlgVar2;
                                            i5 = i5;
                                            unsafe = unsafe3;
                                            i8 = i30;
                                            zzijVar2 = zzijVar4;
                                            t3 = t2;
                                            i11 = i41;
                                        } else {
                                            iZza4 = iZza2;
                                            i5 = i5;
                                            unsafe5 = unsafe3;
                                            i42 = i30;
                                            i39 = i31;
                                            zzijVar7 = zzijVar4;
                                            i40 = i9;
                                            i43 = i10;
                                            i44 = i44;
                                            t3 = t2;
                                        }
                                        break;
                                    case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                                    case 48:
                                        i35 = iZza6;
                                        zzijVar6 = zzijVar8;
                                        i36 = i51;
                                        if (i48 == 2) {
                                            zzkn zzknVar5 = (zzkn) zzkcVarZza;
                                            iZza2 = zzig.zzc(bArr2, i36, zzijVar6);
                                            int i79 = zzijVar6.zza + iZza2;
                                            while (iZza2 < i79) {
                                                iZza2 = zzig.zzd(bArr2, iZza2, zzijVar6);
                                                zzknVar5.zza(zziw.zza(zzijVar6.zzb));
                                            }
                                            if (iZza2 != i79) {
                                                throw zzkb.zzi();
                                            }
                                            i5 = i5;
                                            zzijVar4 = zzijVar6;
                                            i41 = i35;
                                            i31 = i59;
                                            i29 = i36;
                                            i30 = i58 == true ? 1 : 0;
                                            unsafe3 = unsafe7;
                                            if (iZza2 == i29) {
                                                i12 = iZza2;
                                                this = zzlgVar2;
                                                i5 = i5;
                                                unsafe = unsafe3;
                                                i8 = i30;
                                                zzijVar2 = zzijVar4;
                                                t3 = t2;
                                                i11 = i41;
                                            } else {
                                                iZza4 = iZza2;
                                                i5 = i5;
                                                unsafe5 = unsafe3;
                                                i42 = i30;
                                                i39 = i31;
                                                zzijVar7 = zzijVar4;
                                                i40 = i9;
                                                i43 = i10;
                                                i44 = i44;
                                                t3 = t2;
                                            }
                                        } else if (i48 == 0) {
                                            zzkn zzknVar6 = (zzkn) zzkcVarZza;
                                            iZza2 = zzig.zzd(bArr2, i36, zzijVar6);
                                            zzknVar6.zza(zziw.zza(zzijVar6.zzb));
                                            while (true) {
                                                if (iZza2 < i59) {
                                                    int iZzc16 = zzig.zzc(bArr2, iZza2, zzijVar6);
                                                    i38 = i58;
                                                    if (i38 == zzijVar6.zza) {
                                                        iZza2 = zzig.zzd(bArr2, iZzc16, zzijVar6);
                                                        zzknVar6.zza(zziw.zza(zzijVar6.zzb));
                                                        i58 = i38 == true ? 1 : 0;
                                                    }
                                                } else {
                                                    i38 = i58;
                                                }
                                            }
                                            i5 = i5;
                                            zzijVar4 = zzijVar6;
                                            i41 = i35;
                                            i29 = i36;
                                            i30 = i38;
                                            unsafe3 = unsafe7;
                                            i31 = i59;
                                            if (iZza2 == i29) {
                                                i12 = iZza2;
                                                this = zzlgVar2;
                                                i5 = i5;
                                                unsafe = unsafe3;
                                                i8 = i30;
                                                zzijVar2 = zzijVar4;
                                                t3 = t2;
                                                i11 = i41;
                                            } else {
                                                iZza4 = iZza2;
                                                i5 = i5;
                                                unsafe5 = unsafe3;
                                                i42 = i30;
                                                i39 = i31;
                                                zzijVar7 = zzijVar4;
                                                i40 = i9;
                                                i43 = i10;
                                                i44 = i44;
                                                t3 = t2;
                                            }
                                        } else {
                                            i5 = i5;
                                            zzijVar4 = zzijVar6;
                                            i41 = i35;
                                            i31 = i59;
                                            i29 = i36;
                                            i30 = i58 == true ? 1 : 0;
                                            unsafe3 = unsafe7;
                                            iZza2 = i29;
                                            if (iZza2 == i29) {
                                                i12 = iZza2;
                                                this = zzlgVar2;
                                                i5 = i5;
                                                unsafe = unsafe3;
                                                i8 = i30;
                                                zzijVar2 = zzijVar4;
                                                t3 = t2;
                                                i11 = i41;
                                            } else {
                                                iZza4 = iZza2;
                                                i5 = i5;
                                                unsafe5 = unsafe3;
                                                i42 = i30;
                                                i39 = i31;
                                                zzijVar7 = zzijVar4;
                                                i40 = i9;
                                                i43 = i10;
                                                i44 = i44;
                                                t3 = t2;
                                            }
                                        }
                                        break;
                                    case 49:
                                        if (i48 == 3) {
                                            i36 = i51;
                                            i35 = iZza6;
                                            zzijVar6 = zzijVar8;
                                            iZza2 = zzig.zza(zzlgVar2.zze(iZza6), i58 == true ? 1 : 0, bArr, i36, i4, (zzkc<?>) zzkcVarZza, zzijVar);
                                            i5 = i5;
                                            zzijVar4 = zzijVar6;
                                            i41 = i35;
                                            i31 = i59;
                                            i29 = i36;
                                            i30 = i58 == true ? 1 : 0;
                                            unsafe3 = unsafe7;
                                            if (iZza2 == i29) {
                                                i12 = iZza2;
                                                this = zzlgVar2;
                                                i5 = i5;
                                                unsafe = unsafe3;
                                                i8 = i30;
                                                zzijVar2 = zzijVar4;
                                                t3 = t2;
                                                i11 = i41;
                                            } else {
                                                iZza4 = iZza2;
                                                i5 = i5;
                                                unsafe5 = unsafe3;
                                                i42 = i30;
                                                i39 = i31;
                                                zzijVar7 = zzijVar4;
                                                i40 = i9;
                                                i43 = i10;
                                                i44 = i44;
                                                t3 = t2;
                                            }
                                            break;
                                        }
                                    default:
                                        i41 = iZza6;
                                        zzijVar4 = zzijVar8;
                                        i29 = i51;
                                        i30 = i58 == true ? 1 : 0;
                                        unsafe3 = unsafe7;
                                        i31 = i59;
                                        iZza2 = i29;
                                        if (iZza2 == i29) {
                                            i12 = iZza2;
                                            this = zzlgVar2;
                                            i5 = i5;
                                            unsafe = unsafe3;
                                            i8 = i30;
                                            zzijVar2 = zzijVar4;
                                            t3 = t2;
                                            i11 = i41;
                                        } else {
                                            iZza4 = iZza2;
                                            i5 = i5;
                                            unsafe5 = unsafe3;
                                            i42 = i30;
                                            i39 = i31;
                                            zzijVar7 = zzijVar4;
                                            i40 = i9;
                                            i43 = i10;
                                            i44 = i44;
                                            t3 = t2;
                                        }
                                        break;
                                }
                            } else {
                                Unsafe unsafe9 = unsafe7;
                                i41 = iZza6;
                                i18 = i51;
                                int i80 = i58 == true ? 1 : 0;
                                if (i50 != 50) {
                                    zzijVar2 = zzijVar8;
                                    unsafe = unsafe9;
                                    t3 = t2;
                                    Unsafe unsafe10 = zzb;
                                    long j5 = iArr[i41 + 2] & 1048575;
                                    switch (i50) {
                                        case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                                            this = this;
                                            i20 = i18;
                                            i9 = i9;
                                            i11 = i41;
                                            i8 = i80 == true ? 1 : 0;
                                            if (i48 == 1) {
                                                unsafe10.putObject(t3, j3, Double.valueOf(zzig.zza(bArr2, i20)));
                                                i21 = i20 + 8;
                                                unsafe10.putInt(t3, j5, i9);
                                                iZza4 = i21;
                                            } else {
                                                iZza4 = i20;
                                            }
                                            if (iZza4 == i20) {
                                                i5 = i5;
                                                i12 = iZza4;
                                            } else {
                                                bArr2 = bArr;
                                                i39 = i4;
                                                zzijVar7 = zzijVar2;
                                                i42 = i8 == true ? 1 : 0 ? 1 : 0;
                                                i41 = i11;
                                                i40 = i9;
                                                i43 = i10;
                                                i44 = i44;
                                                unsafe5 = unsafe;
                                                zzlgVar2 = this;
                                                i5 = i5;
                                            }
                                            break;
                                        case IronSourceConstants.SET_USER_ID /* 52 */:
                                            this = this;
                                            i20 = i18;
                                            i9 = i9;
                                            i11 = i41;
                                            i8 = i80 == true ? 1 : 0;
                                            if (i48 == 5) {
                                                unsafe10.putObject(t3, j3, Float.valueOf(zzig.zzb(bArr2, i20)));
                                                i21 = i20 + 4;
                                                unsafe10.putInt(t3, j5, i9);
                                                iZza4 = i21;
                                            } else {
                                                iZza4 = i20;
                                            }
                                            if (iZza4 == i20) {
                                                i5 = i5;
                                                i12 = iZza4;
                                            } else {
                                                bArr2 = bArr;
                                                i39 = i4;
                                                zzijVar7 = zzijVar2;
                                                i42 = i8 == true ? 1 : 0 ? 1 : 0;
                                                i41 = i11;
                                                i40 = i9;
                                                i43 = i10;
                                                i44 = i44;
                                                unsafe5 = unsafe;
                                                zzlgVar2 = this;
                                                i5 = i5;
                                            }
                                            break;
                                        case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                                        case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                                            this = this;
                                            i20 = i18;
                                            i9 = i9;
                                            i11 = i41;
                                            i8 = i80 == true ? 1 : 0;
                                            if (i48 == 0) {
                                                iZzd = zzig.zzd(bArr2, i20, zzijVar2);
                                                unsafe10.putObject(t3, j3, Long.valueOf(zzijVar2.zzb));
                                                unsafe10.putInt(t3, j5, i9);
                                                iZza4 = iZzd;
                                            } else {
                                                iZza4 = i20;
                                            }
                                            if (iZza4 == i20) {
                                                i5 = i5;
                                                i12 = iZza4;
                                            } else {
                                                bArr2 = bArr;
                                                i39 = i4;
                                                zzijVar7 = zzijVar2;
                                                i42 = i8 == true ? 1 : 0 ? 1 : 0;
                                                i41 = i11;
                                                i40 = i9;
                                                i43 = i10;
                                                i44 = i44;
                                                unsafe5 = unsafe;
                                                zzlgVar2 = this;
                                                i5 = i5;
                                            }
                                            break;
                                        case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                                        case IronSourceConstants.RETRY_LIMIT /* 62 */:
                                            this = this;
                                            i20 = i18;
                                            i9 = i9;
                                            i11 = i41;
                                            i8 = i80 == true ? 1 : 0;
                                            if (i48 == 0) {
                                                iZzd = zzig.zzc(bArr2, i20, zzijVar2);
                                                unsafe10.putObject(t3, j3, Integer.valueOf(zzijVar2.zza));
                                                unsafe10.putInt(t3, j5, i9);
                                                iZza4 = iZzd;
                                            } else {
                                                iZza4 = i20;
                                            }
                                            if (iZza4 == i20) {
                                                i5 = i5;
                                                i12 = iZza4;
                                            } else {
                                                bArr2 = bArr;
                                                i39 = i4;
                                                zzijVar7 = zzijVar2;
                                                i42 = i8 == true ? 1 : 0 ? 1 : 0;
                                                i41 = i11;
                                                i40 = i9;
                                                i43 = i10;
                                                i44 = i44;
                                                unsafe5 = unsafe;
                                                zzlgVar2 = this;
                                                i5 = i5;
                                            }
                                            break;
                                        case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                                        case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                                            this = this;
                                            i20 = i18;
                                            i9 = i9;
                                            i11 = i41;
                                            i8 = i80 == true ? 1 : 0;
                                            if (i48 == 1) {
                                                unsafe10.putObject(t3, j3, Long.valueOf(zzig.zzd(bArr2, i20)));
                                                i21 = i20 + 8;
                                                unsafe10.putInt(t3, j5, i9);
                                                iZza4 = i21;
                                            } else {
                                                iZza4 = i20;
                                            }
                                            if (iZza4 == i20) {
                                                i5 = i5;
                                                i12 = iZza4;
                                            } else {
                                                bArr2 = bArr;
                                                i39 = i4;
                                                zzijVar7 = zzijVar2;
                                                i42 = i8 == true ? 1 : 0 ? 1 : 0;
                                                i41 = i11;
                                                i40 = i9;
                                                i43 = i10;
                                                i44 = i44;
                                                unsafe5 = unsafe;
                                                zzlgVar2 = this;
                                                i5 = i5;
                                            }
                                            break;
                                        case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                                        case 64:
                                            this = this;
                                            i20 = i18;
                                            i9 = i9;
                                            i11 = i41;
                                            i8 = i80 == true ? 1 : 0;
                                            if (i48 == 5) {
                                                unsafe10.putObject(t3, j3, Integer.valueOf(zzig.zzc(bArr2, i20)));
                                                i21 = i20 + 4;
                                                unsafe10.putInt(t3, j5, i9);
                                                iZza4 = i21;
                                            } else {
                                                iZza4 = i20;
                                            }
                                            if (iZza4 == i20) {
                                                i5 = i5;
                                                i12 = iZza4;
                                            } else {
                                                bArr2 = bArr;
                                                i39 = i4;
                                                zzijVar7 = zzijVar2;
                                                i42 = i8 == true ? 1 : 0 ? 1 : 0;
                                                i41 = i11;
                                                i40 = i9;
                                                i43 = i10;
                                                i44 = i44;
                                                unsafe5 = unsafe;
                                                zzlgVar2 = this;
                                                i5 = i5;
                                            }
                                            break;
                                        case 58:
                                            this = this;
                                            i20 = i18;
                                            i9 = i9;
                                            i11 = i41;
                                            i8 = i80 == true ? 1 : 0;
                                            if (i48 == 0) {
                                                iZzd = zzig.zzd(bArr2, i20, zzijVar2);
                                                unsafe10.putObject(t3, j3, Boolean.valueOf(zzijVar2.zzb != 0));
                                                unsafe10.putInt(t3, j5, i9);
                                                iZza4 = iZzd;
                                            } else {
                                                iZza4 = i20;
                                            }
                                            if (iZza4 == i20) {
                                                i5 = i5;
                                                i12 = iZza4;
                                            } else {
                                                bArr2 = bArr;
                                                i39 = i4;
                                                zzijVar7 = zzijVar2;
                                                i42 = i8 == true ? 1 : 0 ? 1 : 0;
                                                i41 = i11;
                                                i40 = i9;
                                                i43 = i10;
                                                i44 = i44;
                                                unsafe5 = unsafe;
                                                zzlgVar2 = this;
                                                i5 = i5;
                                            }
                                            break;
                                        case 59:
                                            this = this;
                                            i20 = i18;
                                            i9 = i9;
                                            i11 = i41;
                                            i8 = i80 == true ? 1 : 0;
                                            if (i48 == 2) {
                                                int iZzc17 = zzig.zzc(bArr2, i20, zzijVar2);
                                                int i81 = zzijVar2.zza;
                                                if (i81 == 0) {
                                                    unsafe10.putObject(t3, j3, "");
                                                } else {
                                                    if ((i49 & DriveFile.MODE_WRITE_ONLY) != 0 && !zzmp.zzc(bArr2, iZzc17, iZzc17 + i81)) {
                                                        throw zzkb.zzd();
                                                    }
                                                    unsafe10.putObject(t3, j3, new String(bArr2, iZzc17, i81, zzjv.zza));
                                                    iZzc17 += i81;
                                                }
                                                unsafe10.putInt(t3, j5, i9);
                                                iZza4 = iZzc17;
                                            } else {
                                                iZza4 = i20;
                                            }
                                            if (iZza4 == i20) {
                                                i5 = i5;
                                                i12 = iZza4;
                                            } else {
                                                bArr2 = bArr;
                                                i39 = i4;
                                                zzijVar7 = zzijVar2;
                                                i42 = i8 == true ? 1 : 0 ? 1 : 0;
                                                i41 = i11;
                                                i40 = i9;
                                                i43 = i10;
                                                i44 = i44;
                                                unsafe5 = unsafe;
                                                zzlgVar2 = this;
                                                i5 = i5;
                                            }
                                            break;
                                        case C13864o6.f102389f /* 60 */:
                                            this = this;
                                            i22 = i18;
                                            i23 = i41;
                                            i24 = i9;
                                            i8 = i80 == true ? 1 : 0;
                                            if (i48 == 2) {
                                                Object objZza3 = this.zza(t3, i24, i23);
                                                int iZza7 = zzig.zza(objZza3, this.zze(i23), bArr, i22, i4, zzijVar);
                                                this.zza(t3, i24, i23, objZza3);
                                                iZza4 = iZza7;
                                                i11 = i23;
                                                i20 = i22;
                                                i9 = i24;
                                                this = this;
                                            } else {
                                                i11 = i23;
                                                i9 = i24;
                                                i20 = i22;
                                                iZza4 = i20;
                                            }
                                            if (iZza4 == i20) {
                                                i5 = i5;
                                                i12 = iZza4;
                                            } else {
                                                bArr2 = bArr;
                                                i39 = i4;
                                                zzijVar7 = zzijVar2;
                                                i42 = i8 == true ? 1 : 0 ? 1 : 0;
                                                i41 = i11;
                                                i40 = i9;
                                                i43 = i10;
                                                i44 = i44;
                                                unsafe5 = unsafe;
                                                zzlgVar2 = this;
                                                i5 = i5;
                                            }
                                            break;
                                        case 61:
                                            this = this;
                                            i22 = i18;
                                            i23 = i41;
                                            i24 = i9;
                                            i8 = i80 == true ? 1 : 0;
                                            if (i48 == 2) {
                                                iZza = zzig.zza(bArr2, i22, zzijVar2);
                                                unsafe10.putObject(t3, j3, zzijVar2.zzc);
                                                unsafe10.putInt(t3, j5, i24);
                                                iZza4 = iZza;
                                                i11 = i23;
                                                i9 = i24;
                                                i20 = i22;
                                                if (iZza4 == i20) {
                                                    i5 = i5;
                                                    i12 = iZza4;
                                                } else {
                                                    bArr2 = bArr;
                                                    i39 = i4;
                                                    zzijVar7 = zzijVar2;
                                                    i42 = i8 == true ? 1 : 0 ? 1 : 0;
                                                    i41 = i11;
                                                    i40 = i9;
                                                    i43 = i10;
                                                    i44 = i44;
                                                    unsafe5 = unsafe;
                                                    zzlgVar2 = this;
                                                    i5 = i5;
                                                }
                                            }
                                            i11 = i23;
                                            i9 = i24;
                                            i20 = i22;
                                            iZza4 = i20;
                                            if (iZza4 == i20) {
                                                i5 = i5;
                                                i12 = iZza4;
                                            } else {
                                                bArr2 = bArr;
                                                i39 = i4;
                                                zzijVar7 = zzijVar2;
                                                i42 = i8 == true ? 1 : 0 ? 1 : 0;
                                                i41 = i11;
                                                i40 = i9;
                                                i43 = i10;
                                                i44 = i44;
                                                unsafe5 = unsafe;
                                                zzlgVar2 = this;
                                                i5 = i5;
                                            }
                                            break;
                                        case 63:
                                            this = this;
                                            i22 = i18;
                                            i23 = i41;
                                            i24 = i9;
                                            if (i48 == 0) {
                                                iZza = zzig.zzc(bArr2, i22, zzijVar2);
                                                int i82 = zzijVar2.zza;
                                                zzjx zzjxVarZzd2 = this.zzd(i23);
                                                if (zzjxVarZzd2 == null || zzjxVarZzd2.zza(i82)) {
                                                    i8 = i80 == true ? 1 : 0;
                                                    unsafe10.putObject(t3, j3, Integer.valueOf(i82));
                                                    unsafe10.putInt(t3, j5, i24);
                                                } else {
                                                    zzmj zzmjVarZzc = zzc(t2);
                                                    Long lValueOf = Long.valueOf(i82);
                                                    i8 = i80 == true ? 1 : 0;
                                                    zzmjVarZzc.zza(i8 == true ? 1 : 0, lValueOf);
                                                }
                                                iZza4 = iZza;
                                                i11 = i23;
                                                i9 = i24;
                                                i20 = i22;
                                                if (iZza4 == i20) {
                                                    i5 = i5;
                                                    i12 = iZza4;
                                                } else {
                                                    bArr2 = bArr;
                                                    i39 = i4;
                                                    zzijVar7 = zzijVar2;
                                                    i42 = i8 == true ? 1 : 0 ? 1 : 0;
                                                    i41 = i11;
                                                    i40 = i9;
                                                    i43 = i10;
                                                    i44 = i44;
                                                    unsafe5 = unsafe;
                                                    zzlgVar2 = this;
                                                    i5 = i5;
                                                }
                                            } else {
                                                i8 = i80 == true ? 1 : 0;
                                                i11 = i23;
                                                i9 = i24;
                                                i20 = i22;
                                                iZza4 = i20;
                                                if (iZza4 == i20) {
                                                    i5 = i5;
                                                    i12 = iZza4;
                                                } else {
                                                    bArr2 = bArr;
                                                    i39 = i4;
                                                    zzijVar7 = zzijVar2;
                                                    i42 = i8 == true ? 1 : 0 ? 1 : 0;
                                                    i41 = i11;
                                                    i40 = i9;
                                                    i43 = i10;
                                                    i44 = i44;
                                                    unsafe5 = unsafe;
                                                    zzlgVar2 = this;
                                                    i5 = i5;
                                                }
                                            }
                                            break;
                                        case 66:
                                            this = this;
                                            i22 = i18;
                                            i25 = i41;
                                            i24 = i9;
                                            i26 = i80 == true ? 1 : 0;
                                            if (i48 == 0) {
                                                iZzc2 = zzig.zzc(bArr2, i22, zzijVar2);
                                                unsafe10.putObject(t3, j3, Integer.valueOf(zziw.zza(zzijVar2.zza)));
                                                unsafe10.putInt(t3, j5, i24);
                                                iZza4 = iZzc2;
                                                i11 = i25;
                                                i8 = i26;
                                                i9 = i24;
                                                i20 = i22;
                                                if (iZza4 == i20) {
                                                    i5 = i5;
                                                    i12 = iZza4;
                                                } else {
                                                    bArr2 = bArr;
                                                    i39 = i4;
                                                    zzijVar7 = zzijVar2;
                                                    i42 = i8 == true ? 1 : 0 ? 1 : 0;
                                                    i41 = i11;
                                                    i40 = i9;
                                                    i43 = i10;
                                                    i44 = i44;
                                                    unsafe5 = unsafe;
                                                    zzlgVar2 = this;
                                                    i5 = i5;
                                                }
                                            }
                                            i11 = i25;
                                            i8 = i26;
                                            i9 = i24;
                                            i20 = i22;
                                            iZza4 = i20;
                                            if (iZza4 == i20) {
                                                i5 = i5;
                                                i12 = iZza4;
                                            } else {
                                                bArr2 = bArr;
                                                i39 = i4;
                                                zzijVar7 = zzijVar2;
                                                i42 = i8 == true ? 1 : 0 ? 1 : 0;
                                                i41 = i11;
                                                i40 = i9;
                                                i43 = i10;
                                                i44 = i44;
                                                unsafe5 = unsafe;
                                                zzlgVar2 = this;
                                                i5 = i5;
                                            }
                                            break;
                                        case 67:
                                            this = this;
                                            i22 = i18;
                                            i25 = i41;
                                            i24 = i9;
                                            i26 = i80 == true ? 1 : 0;
                                            if (i48 == 0) {
                                                iZzc2 = zzig.zzd(bArr2, i22, zzijVar2);
                                                unsafe10.putObject(t3, j3, Long.valueOf(zziw.zza(zzijVar2.zzb)));
                                                unsafe10.putInt(t3, j5, i24);
                                                iZza4 = iZzc2;
                                                i11 = i25;
                                                i8 = i26;
                                                i9 = i24;
                                                i20 = i22;
                                                if (iZza4 == i20) {
                                                    i5 = i5;
                                                    i12 = iZza4;
                                                } else {
                                                    bArr2 = bArr;
                                                    i39 = i4;
                                                    zzijVar7 = zzijVar2;
                                                    i42 = i8 == true ? 1 : 0 ? 1 : 0;
                                                    i41 = i11;
                                                    i40 = i9;
                                                    i43 = i10;
                                                    i44 = i44;
                                                    unsafe5 = unsafe;
                                                    zzlgVar2 = this;
                                                    i5 = i5;
                                                }
                                            }
                                            i11 = i25;
                                            i8 = i26;
                                            i9 = i24;
                                            i20 = i22;
                                            iZza4 = i20;
                                            if (iZza4 == i20) {
                                                i5 = i5;
                                                i12 = iZza4;
                                            } else {
                                                bArr2 = bArr;
                                                i39 = i4;
                                                zzijVar7 = zzijVar2;
                                                i42 = i8 == true ? 1 : 0 ? 1 : 0;
                                                i41 = i11;
                                                i40 = i9;
                                                i43 = i10;
                                                i44 = i44;
                                                unsafe5 = unsafe;
                                                zzlgVar2 = this;
                                                i5 = i5;
                                            }
                                            break;
                                        case 68:
                                            if (i48 == 3) {
                                                this = this;
                                                Object objZza4 = this.zza(t3, i9, i41);
                                                i22 = i18;
                                                iZza4 = zzig.zza(objZza4, this.zze(i41), bArr, i22, i4, ((i80 == true ? 1 : 0) & (-8)) | 4, zzijVar);
                                                this.zza(t3, i9, i41, objZza4);
                                                i11 = i41;
                                                i9 = i9;
                                                i8 = i80 == true ? 1 : 0;
                                                i20 = i22;
                                                if (iZza4 == i20) {
                                                    i5 = i5;
                                                    i12 = iZza4;
                                                } else {
                                                    bArr2 = bArr;
                                                    i39 = i4;
                                                    zzijVar7 = zzijVar2;
                                                    i42 = i8 == true ? 1 : 0 ? 1 : 0;
                                                    i41 = i11;
                                                    i40 = i9;
                                                    i43 = i10;
                                                    i44 = i44;
                                                    unsafe5 = unsafe;
                                                    zzlgVar2 = this;
                                                    i5 = i5;
                                                }
                                                break;
                                            }
                                        default:
                                            this = this;
                                            i20 = i18;
                                            i9 = i9;
                                            i8 = i80 == true ? 1 : 0;
                                            i11 = i41;
                                            iZza4 = i20;
                                            if (iZza4 == i20) {
                                                i5 = i5;
                                                i12 = iZza4;
                                            } else {
                                                bArr2 = bArr;
                                                i39 = i4;
                                                zzijVar7 = zzijVar2;
                                                i42 = i8 == true ? 1 : 0 ? 1 : 0;
                                                i41 = i11;
                                                i40 = i9;
                                                i43 = i10;
                                                i44 = i44;
                                                unsafe5 = unsafe;
                                                zzlgVar2 = this;
                                                i5 = i5;
                                            }
                                            break;
                                    }
                                } else if (i48 == 2) {
                                    Unsafe unsafe11 = zzb;
                                    Object objZzf = zzlgVar2.zzf(i41);
                                    zzijVar3 = zzijVar8;
                                    t3 = t2;
                                    Object object = unsafe11.getObject(t3, j3);
                                    if (zzlgVar2.zzr.zzf(object)) {
                                        Object objZzb = zzlgVar2.zzr.zzb(objZzf);
                                        zzlgVar2.zzr.zza(objZzb, object);
                                        unsafe11.putObject(t3, j3, objZzb);
                                        object = objZzb;
                                    }
                                    zzkt<?, ?> zzktVarZza = zzlgVar2.zzr.zza(objZzf);
                                    Map<?, ?> mapZze = zzlgVar2.zzr.zze(object);
                                    int iZzc18 = zzig.zzc(bArr2, i18, zzijVar3);
                                    int i83 = zzijVar3.zza;
                                    if (i83 < 0 || i83 > i59 - iZzc18) {
                                        throw zzkb.zzi();
                                    }
                                    int i84 = iZzc18 + i83;
                                    Object obj2 = zzktVarZza.zzb;
                                    Object obj3 = zzktVarZza.zzd;
                                    while (iZzc18 < i84) {
                                        int iZza8 = iZzc18 + 1;
                                        int i85 = bArr2[iZzc18];
                                        if (i85 < 0) {
                                            iZza8 = zzig.zza(i85, bArr2, iZza8, zzijVar3);
                                            i85 = zzijVar3.zza;
                                        }
                                        Object obj4 = obj3;
                                        int i86 = i85 >>> 3;
                                        Object obj5 = obj2;
                                        int i87 = i85 & 7;
                                        if (i86 != 1) {
                                            if (i86 != 2) {
                                                i27 = i84;
                                                i28 = i80;
                                                obj5 = obj5;
                                                unsafe2 = unsafe9;
                                                iZzc18 = zzig.zza(i85, bArr2, iZza8, i59, zzijVar3);
                                                i84 = i27;
                                                obj2 = obj5;
                                                obj = obj4;
                                                i80 = i28;
                                                unsafe9 = unsafe2;
                                            } else if (i87 == zzktVarZza.zzc.zza()) {
                                                iZzc18 = zza(bArr, iZza8, i4, zzktVarZza.zzc, zzktVarZza.zzd.getClass(), zzijVar);
                                                obj = zzijVar3.zzc;
                                                i84 = i84;
                                                obj2 = obj5;
                                                i80 = i80 == true ? 1 : 0;
                                            } else {
                                                i27 = i84;
                                                i28 = i80;
                                                unsafe2 = unsafe9;
                                            }
                                            obj3 = obj;
                                        } else {
                                            i27 = i84;
                                            i28 = i80;
                                            unsafe2 = unsafe9;
                                            if (i87 == zzktVarZza.zza.zza()) {
                                                iZzc18 = zza(bArr, iZza8, i4, zzktVarZza.zza, (Class<?>) null, zzijVar);
                                                obj2 = zzijVar3.zzc;
                                                i84 = i27;
                                                obj = obj4;
                                            }
                                            i80 = i28;
                                            unsafe9 = unsafe2;
                                            obj3 = obj;
                                        }
                                        iZzc18 = zzig.zza(i85, bArr2, iZza8, i59, zzijVar3);
                                        i84 = i27;
                                        obj2 = obj5;
                                        obj = obj4;
                                        i80 = i28;
                                        unsafe9 = unsafe2;
                                        obj3 = obj;
                                    }
                                    int i88 = i84;
                                    i19 = i80;
                                    unsafe = unsafe9;
                                    Object obj6 = obj2;
                                    if (iZzc18 != i88) {
                                        throw zzkb.zzg();
                                    }
                                    mapZze.put(obj6, obj3);
                                    if (i88 == i18) {
                                        i12 = i88;
                                        zzijVar2 = zzijVar3;
                                        i8 = i19;
                                        i11 = i41;
                                    } else {
                                        i5 = i5;
                                        iZza4 = i88;
                                        zzijVar7 = zzijVar3;
                                        i39 = i59;
                                        i40 = i9;
                                        i43 = i10;
                                        i42 = i19 == true ? 1 : 0;
                                        i44 = i44;
                                        unsafe5 = unsafe;
                                        zzlgVar2 = this;
                                    }
                                } else {
                                    i19 = i80 == true ? 1 : 0;
                                    zzijVar3 = zzijVar8;
                                    unsafe = unsafe9;
                                    t3 = t2;
                                    i12 = i18;
                                    zzijVar2 = zzijVar3;
                                    i8 = i19;
                                    i11 = i41;
                                }
                            }
                        } else if (i48 == 2) {
                            zzkc zzkcVarZza2 = (zzkc) unsafe6.getObject(t3, j3);
                            if (!zzkcVarZza2.zzc()) {
                                int size = zzkcVarZza2.size();
                                zzkcVarZza2 = zzkcVarZza2.zza(size == 0 ? 10 : size << 1);
                                unsafe6.putObject(t3, j3, zzkcVarZza2);
                            }
                            iZza4 = zzig.zzb(zzlgVar2.zze(iZza6), i58 == true ? 1 : 0, bArr, i51, i4, zzkcVarZza2, zzijVar);
                            zzijVar7 = zzijVar8;
                            i41 = iZza6;
                            i39 = i59;
                            unsafe5 = unsafe6;
                            i40 = i9;
                            i42 = i58 == true ? 1 : 0;
                            i43 = i10;
                            i44 = i44;
                            i5 = i5;
                        } else {
                            unsafe = unsafe6;
                            i18 = i51;
                            i41 = iZza6;
                            zzijVar3 = zzijVar8;
                            i19 = i58 == true ? 1 : 0;
                            i12 = i18;
                            zzijVar2 = zzijVar3;
                            i8 = i19;
                            i11 = i41;
                        }
                    }
                } else {
                    unsafe = unsafe5;
                    i5 = i5;
                    this = zzlgVar2;
                    i9 = i47;
                    i10 = i43;
                    i44 = i44;
                    i11 = 0;
                    zzijVar2 = zzijVar7;
                    i12 = i45;
                }
                if (i8 == i5 && i5 != 0) {
                    iZza4 = i12;
                    i6 = i5;
                    i42 = i8;
                    i43 = i10;
                    i44 = i44;
                    i7 = 1048575;
                    zzlgVar = this;
                } else if (!this.zzh || zzijVar2.zzd == zzjg.zza) {
                    int i89 = i8;
                    int i90 = i5;
                    zzlg<T> zzlgVar3 = this;
                    iZza4 = zzig.zza(i89 == true ? 1 : 0, bArr, i12, i4, zzc(t2), zzijVar);
                    bArr2 = bArr;
                    i39 = i4;
                    zzijVar7 = zzijVar2;
                    i5 = i90;
                    zzlgVar2 = zzlgVar3;
                    i42 = i89 == true ? 1 : 0;
                    i41 = i11;
                    i40 = i9;
                    i43 = i10;
                    i44 = i44;
                    unsafe5 = unsafe;
                } else {
                    iZza4 = zzig.zza(i8 == true ? 1 : 0, bArr, i12, i4, t2, this.zzg, this.zzp, zzijVar);
                    bArr2 = bArr;
                    zzijVar7 = zzijVar2;
                    i42 = i8 == true ? 1 : 0;
                    i41 = i11;
                    i40 = i9;
                    i43 = i10;
                    i44 = i44;
                    unsafe5 = unsafe;
                    zzlgVar2 = this;
                    i5 = i5;
                    i39 = i4;
                }
            } else {
                unsafe = unsafe5;
                i6 = i5;
                zzlgVar = zzlgVar2;
                i7 = 1048575;
            }
        }
        if (i44 != i7) {
            unsafe.putInt(t3, i44, i43);
        }
        zzmj zzmjVar = null;
        for (int i91 = zzlgVar.zzl; i91 < zzlgVar.zzm; i91++) {
            zzmjVar = (zzmj) zza(t2, zzlgVar.zzk[i91], zzmjVar, (zzmk<UT, zzmj>) zzlgVar.zzp, t2);
        }
        if (zzmjVar != null) {
            zzlgVar.zzp.zzb(t3, zzmjVar);
        }
        if (i6 == 0) {
            if (iZza4 != i4) {
                throw zzkb.zzg();
            }
        } else if (iZza4 > i4 || i42 != i6) {
            throw zzkb.zzg();
        }
        return iZza4;
    }

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final T zza() {
        return (T) this.zzn.zza(this.zzg);
    }

    /* JADX WARN: Code duplicated, block: B:168:0x0630 A[Catch: all -> 0x00cb, TryCatch #7 {all -> 0x00cb, blocks: (B:49:0x00c5, B:54:0x00d3, B:166:0x062b, B:168:0x0630, B:169:0x0635, B:65:0x00ff, B:67:0x0114, B:68:0x0125, B:69:0x0136, B:70:0x0147, B:71:0x0158, B:73:0x0162, B:76:0x0169, B:77:0x016e, B:78:0x017b, B:79:0x018c, B:80:0x019a, B:81:0x01ac, B:82:0x01b4, B:83:0x01c6, B:84:0x01d8, B:85:0x01ea, B:86:0x01fc, B:87:0x020e, B:88:0x0220, B:89:0x0232, B:90:0x0244, B:92:0x0254, B:96:0x0275, B:93:0x025e, B:95:0x0266, B:97:0x0286, B:98:0x0298, B:99:0x02a6, B:100:0x02b4, B:101:0x02c2), top: B:194:0x00c5 }] */
    /* JADX WARN: Code duplicated, block: B:174:0x0641 A[LOOP:2: B:172:0x063d->B:174:0x0641, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:176:0x0655  */
    /* JADX WARN: Code duplicated, block: B:183:0x0665 A[LOOP:3: B:181:0x0661->B:183:0x0665, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:185:0x0679  */
    /* JADX WARN: Code duplicated, block: B:212:0x063b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:292:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.zzlu
    public final void zza(T t2, zzlr zzlrVar, zzjg zzjgVar) throws Throwable {
        zzmk zzmkVar;
        T t3;
        int i3;
        zzmk zzmkVar2;
        T t4;
        Object obj;
        zzji<?> zzjiVar;
        zzjg zzjgVar2;
        Object obj2;
        int i4;
        T t5 = t2;
        zzjg zzjgVar3 = zzjgVar;
        zzjgVar.getClass();
        zzf(t2);
        zzmk zzmkVar3 = this.zzp;
        zzji<?> zzjiVar2 = this.zzq;
        Object objZza = null;
        Object obj3 = null;
        while (true) {
            try {
                int iZzc = zzlrVar.zzc();
                int iZza = zza(iZzc);
                if (iZza >= 0) {
                    zzmkVar = zzmkVar3;
                    t3 = t5;
                    try {
                        int iZzc2 = zzc(iZza);
                        switch ((267386880 & iZzc2) >>> 20) {
                            case 0:
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzml.zza(t3, iZzc2 & 1048575, zzlrVar.zza());
                                zzb((Object) t3, iZza);
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 1:
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzml.zza((Object) t3, iZzc2 & 1048575, zzlrVar.zzb());
                                zzb((Object) t3, iZza);
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 2:
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzml.zza((Object) t3, iZzc2 & 1048575, zzlrVar.zzl());
                                zzb((Object) t3, iZza);
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 3:
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzml.zza((Object) t3, iZzc2 & 1048575, zzlrVar.zzo());
                                zzb((Object) t3, iZza);
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 4:
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzml.zza((Object) t3, iZzc2 & 1048575, zzlrVar.zzg());
                                zzb((Object) t3, iZza);
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 5:
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzml.zza((Object) t3, iZzc2 & 1048575, zzlrVar.zzk());
                                zzb((Object) t3, iZza);
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 6:
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzml.zza((Object) t3, iZzc2 & 1048575, zzlrVar.zzf());
                                zzb((Object) t3, iZza);
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 7:
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzml.zzc(t3, iZzc2 & 1048575, zzlrVar.zzs());
                                zzb((Object) t3, iZza);
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 8:
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zza((Object) t3, iZzc2, zzlrVar);
                                zzb((Object) t3, iZza);
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 9:
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlc zzlcVar = (zzlc) zza((Object) t3, iZza);
                                zzlrVar.zzb(zzlcVar, (zzlu<zzlc>) zze(iZza), zzjgVar2);
                                zza(t3, iZza, zzlcVar);
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 10:
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzml.zza(t3, iZzc2 & 1048575, zzlrVar.zzp());
                                zzb((Object) t3, iZza);
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 11:
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzml.zza((Object) t3, iZzc2 & 1048575, zzlrVar.zzj());
                                zzb((Object) t3, iZza);
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 12:
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                int iZze = zzlrVar.zze();
                                zzjx zzjxVarZzd = zzd(iZza);
                                if (zzjxVarZzd != null && !zzjxVarZzd.zza(iZze)) {
                                    objZza = zzlw.zza(t3, iZzc, iZze, obj, zzmkVar);
                                    zzmkVar3 = zzmkVar;
                                    zzjiVar2 = zzjiVar;
                                    zzjgVar3 = zzjgVar2;
                                    t5 = t3;
                                }
                                zzml.zza((Object) t3, iZzc2 & 1048575, iZze);
                                zzb((Object) t3, iZza);
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 13:
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzml.zza((Object) t3, iZzc2 & 1048575, zzlrVar.zzh());
                                zzb((Object) t3, iZza);
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 14:
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzml.zza((Object) t3, iZzc2 & 1048575, zzlrVar.zzm());
                                zzb((Object) t3, iZza);
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 15:
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzml.zza((Object) t3, iZzc2 & 1048575, zzlrVar.zzi());
                                zzb((Object) t3, iZza);
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 16:
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzml.zza((Object) t3, iZzc2 & 1048575, zzlrVar.zzn());
                                zzb((Object) t3, iZza);
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 17:
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlc zzlcVar2 = (zzlc) zza((Object) t3, iZza);
                                zzlrVar.zza(zzlcVar2, (zzlu<zzlc>) zze(iZza), zzjgVar2);
                                zza(t3, iZza, zzlcVar2);
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 18:
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzc(this.zzo.zza(t3, iZzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 19:
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzg(this.zzo.zza(t3, iZzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 20:
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzi(this.zzo.zza(t3, iZzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 21:
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzq(this.zzo.zza(t3, iZzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 22:
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzh(this.zzo.zza(t3, iZzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 23:
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzf(this.zzo.zza(t3, iZzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 24:
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zze(this.zzo.zza(t3, iZzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 25:
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zza(this.zzo.zza(t3, iZzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 26:
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                if (zzg(iZzc2)) {
                                    zzlrVar.zzo(this.zzo.zza(t3, iZzc2 & 1048575));
                                } else {
                                    zzlrVar.zzn(this.zzo.zza(t3, iZzc2 & 1048575));
                                }
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 27:
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzb((List) this.zzo.zza(t3, iZzc2 & 1048575), (zzlu) zze(iZza), zzjgVar2);
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case Service.MONITORING_FIELD_NUMBER /* 28 */:
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzb(this.zzo.zza(t3, iZzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 29:
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzp(this.zzo.zza(t3, iZzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 30:
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                List<Integer> listZza = this.zzo.zza(t3, iZzc2 & 1048575);
                                zzlrVar.zzd(listZza);
                                objZza = zzlw.zza(t2, iZzc, listZza, zzd(iZza), objZza, zzmkVar);
                                zzmkVar3 = zzmkVar;
                                zzjiVar2 = zzjiVar;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                break;
                            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzj(this.zzo.zza(t3, iZzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 32:
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzk(this.zzo.zza(t3, iZzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 33:
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzl(this.zzo.zza(t3, iZzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzm(this.zzo.zza(t3, iZzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case C24020c9.f164483J /* 35 */:
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzc(this.zzo.zza(t3, iZzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 36:
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzg(this.zzo.zza(t3, iZzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 37:
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzi(this.zzo.zza(t3, iZzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case C24020c9.f164484K /* 38 */:
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzq(this.zzo.zza(t3, iZzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzh(this.zzo.zza(t3, iZzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 40:
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzf(this.zzo.zza(t3, iZzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 41:
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zze(this.zzo.zza(t3, iZzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 42:
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zza(this.zzo.zza(t3, iZzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 43:
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzp(this.zzo.zza(t3, iZzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 44:
                                List<Integer> listZza2 = this.zzo.zza(t3, iZzc2 & 1048575);
                                zzlrVar.zzd(listZza2);
                                obj2 = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                try {
                                    objZza = zzlw.zza(t2, iZzc, listZza2, zzd(iZza), obj2, zzmkVar);
                                } catch (zzke unused) {
                                    objZza = obj2;
                                    zzmkVar.zza(zzlrVar);
                                    if (objZza == null) {
                                        objZza = zzmkVar.zzc(t3);
                                    }
                                    if (!zzmkVar.zza(objZza, zzlrVar, 0)) {
                                        for (i4 = this.zzl; i4 < this.zzm; i4++) {
                                            objZza = zza(t2, this.zzk[i4], objZza, (zzmk<UT, Object>) zzmkVar, t2);
                                        }
                                        if (objZza != null) {
                                            zzmkVar.zzb(t3, objZza);
                                            return;
                                        }
                                        return;
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    objZza = obj2;
                                    for (i3 = this.zzl; i3 < this.zzm; i3++) {
                                        objZza = zza(t2, this.zzk[i3], objZza, (zzmk<UT, Object>) zzmkVar, t2);
                                    }
                                    if (objZza != null) {
                                        zzmkVar.zzb(t3, objZza);
                                    }
                                    throw th;
                                }
                                zzmkVar3 = zzmkVar;
                                zzjiVar2 = zzjiVar;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                break;
                            case 45:
                                zzlrVar.zzj(this.zzo.zza(t3, iZzc2 & 1048575));
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 46:
                                zzlrVar.zzk(this.zzo.zza(t3, iZzc2 & 1048575));
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 47:
                                zzlrVar.zzl(this.zzo.zza(t3, iZzc2 & 1048575));
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 48:
                                zzlrVar.zzm(this.zzo.zza(t3, iZzc2 & 1048575));
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 49:
                                zzlrVar.zza((List) this.zzo.zza(t3, iZzc2 & 1048575), (zzlu) zze(iZza), zzjgVar3);
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 50:
                                Object objZzf = zzf(iZza);
                                long jZzc = zzc(iZza) & 1048575;
                                Object objZze = zzml.zze(t3, jZzc);
                                if (objZze == null) {
                                    objZze = this.zzr.zzb(objZzf);
                                    zzml.zza(t3, jZzc, objZze);
                                } else if (this.zzr.zzf(objZze)) {
                                    Object objZzb = this.zzr.zzb(objZzf);
                                    this.zzr.zza(objZzb, objZze);
                                    zzml.zza(t3, jZzc, objZzb);
                                    objZze = objZzb;
                                }
                                zzlrVar.zza(this.zzr.zze(objZze), this.zzr.zza(objZzf), zzjgVar3);
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                                zzml.zza(t3, iZzc2 & 1048575, Double.valueOf(zzlrVar.zza()));
                                zzb(t3, iZzc, iZza);
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case IronSourceConstants.SET_USER_ID /* 52 */:
                                zzml.zza(t3, iZzc2 & 1048575, Float.valueOf(zzlrVar.zzb()));
                                zzb(t3, iZzc, iZza);
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                                zzml.zza(t3, iZzc2 & 1048575, Long.valueOf(zzlrVar.zzl()));
                                zzb(t3, iZzc, iZza);
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                                zzml.zza(t3, iZzc2 & 1048575, Long.valueOf(zzlrVar.zzo()));
                                zzb(t3, iZzc, iZza);
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                                zzml.zza(t3, iZzc2 & 1048575, Integer.valueOf(zzlrVar.zzg()));
                                zzb(t3, iZzc, iZza);
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                                zzml.zza(t3, iZzc2 & 1048575, Long.valueOf(zzlrVar.zzk()));
                                zzb(t3, iZzc, iZza);
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                                zzml.zza(t3, iZzc2 & 1048575, Integer.valueOf(zzlrVar.zzf()));
                                zzb(t3, iZzc, iZza);
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 58:
                                zzml.zza(t3, iZzc2 & 1048575, Boolean.valueOf(zzlrVar.zzs()));
                                zzb(t3, iZzc, iZza);
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 59:
                                zza((Object) t3, iZzc2, zzlrVar);
                                zzb(t3, iZzc, iZza);
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case C13864o6.f102389f /* 60 */:
                                zzlc zzlcVar3 = (zzlc) zza(t3, iZzc, iZza);
                                zzlrVar.zzb(zzlcVar3, (zzlu<zzlc>) zze(iZza), zzjgVar3);
                                zza(t3, iZzc, iZza, zzlcVar3);
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 61:
                                zzml.zza(t3, iZzc2 & 1048575, zzlrVar.zzp());
                                zzb(t3, iZzc, iZza);
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case IronSourceConstants.RETRY_LIMIT /* 62 */:
                                zzml.zza(t3, iZzc2 & 1048575, Integer.valueOf(zzlrVar.zzj()));
                                zzb(t3, iZzc, iZza);
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 63:
                                int iZze2 = zzlrVar.zze();
                                zzjx zzjxVarZzd2 = zzd(iZza);
                                if (zzjxVarZzd2 == null || zzjxVarZzd2.zza(iZze2)) {
                                    zzml.zza(t3, iZzc2 & 1048575, Integer.valueOf(iZze2));
                                    zzb(t3, iZzc, iZza);
                                    obj = objZza;
                                    zzjiVar = zzjiVar2;
                                    zzjgVar2 = zzjgVar3;
                                    zzjiVar2 = zzjiVar;
                                    objZza = obj;
                                    zzjgVar3 = zzjgVar2;
                                } else {
                                    objZza = zzlw.zza(t3, iZzc, iZze2, objZza, zzmkVar);
                                }
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 64:
                                zzml.zza(t3, iZzc2 & 1048575, Integer.valueOf(zzlrVar.zzh()));
                                zzb(t3, iZzc, iZza);
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                                zzml.zza(t3, iZzc2 & 1048575, Long.valueOf(zzlrVar.zzm()));
                                zzb(t3, iZzc, iZza);
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 66:
                                zzml.zza(t3, iZzc2 & 1048575, Integer.valueOf(zzlrVar.zzi()));
                                zzb(t3, iZzc, iZza);
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 67:
                                zzml.zza(t3, iZzc2 & 1048575, Long.valueOf(zzlrVar.zzn()));
                                zzb(t3, iZzc, iZza);
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 68:
                                zzlc zzlcVar4 = (zzlc) zza(t3, iZzc, iZza);
                                zzlrVar.zza(zzlcVar4, (zzlu<zzlc>) zze(iZza), zzjgVar3);
                                zza(t3, iZzc, iZza, zzlcVar4);
                                obj = objZza;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                objZza = obj;
                                zzjgVar3 = zzjgVar2;
                                t5 = t3;
                                zzmkVar3 = zzmkVar;
                                break;
                            default:
                                if (objZza == null) {
                                    try {
                                        try {
                                            objZza = zzmkVar.zzc(t3);
                                        } catch (zzke unused2) {
                                            obj2 = objZza;
                                            zzjiVar = zzjiVar2;
                                            zzjgVar2 = zzjgVar3;
                                            objZza = obj2;
                                            zzmkVar.zza(zzlrVar);
                                            if (objZza == null) {
                                                objZza = zzmkVar.zzc(t3);
                                            }
                                            if (!zzmkVar.zza(objZza, zzlrVar, 0)) {
                                                while (i4 < this.zzm) {
                                                    objZza = zza(t2, this.zzk[i4], objZza, (zzmk<UT, Object>) zzmkVar, t2);
                                                }
                                                if (objZza != null) {
                                                    zzmkVar.zzb(t3, objZza);
                                                    return;
                                                }
                                                return;
                                            }
                                            zzmkVar3 = zzmkVar;
                                            zzjiVar2 = zzjiVar;
                                            zzjgVar3 = zzjgVar2;
                                            t5 = t3;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        while (i3 < this.zzm) {
                                            objZza = zza(t2, this.zzk[i3], objZza, (zzmk<UT, Object>) zzmkVar, t2);
                                        }
                                        if (objZza != null) {
                                            zzmkVar.zzb(t3, objZza);
                                        }
                                        throw th;
                                    }
                                }
                                try {
                                    if (!zzmkVar.zza(objZza, zzlrVar, 0)) {
                                        for (int i5 = this.zzl; i5 < this.zzm; i5++) {
                                            objZza = zza(t2, this.zzk[i5], objZza, (zzmk<UT, Object>) zzmkVar, t2);
                                        }
                                        if (objZza != null) {
                                            zzmkVar.zzb(t3, objZza);
                                            return;
                                        }
                                        return;
                                    }
                                    t5 = t3;
                                    zzmkVar3 = zzmkVar;
                                } catch (zzke unused3) {
                                    zzjiVar = zzjiVar2;
                                    zzjgVar2 = zzjgVar3;
                                    zzmkVar.zza(zzlrVar);
                                    if (objZza == null) {
                                        objZza = zzmkVar.zzc(t3);
                                    }
                                    if (!zzmkVar.zza(objZza, zzlrVar, 0)) {
                                        while (i4 < this.zzm) {
                                            objZza = zza(t2, this.zzk[i4], objZza, (zzmk<UT, Object>) zzmkVar, t2);
                                        }
                                        if (objZza != null) {
                                            zzmkVar.zzb(t3, objZza);
                                            return;
                                        }
                                        return;
                                    }
                                    zzmkVar3 = zzmkVar;
                                    zzjiVar2 = zzjiVar;
                                    zzjgVar3 = zzjgVar2;
                                    t5 = t3;
                                }
                                break;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        while (i3 < this.zzm) {
                            objZza = zza(t2, this.zzk[i3], objZza, (zzmk<UT, Object>) zzmkVar, t2);
                        }
                        if (objZza != null) {
                            zzmkVar.zzb(t3, objZza);
                        }
                        throw th;
                    }
                } else {
                    if (iZzc == Integer.MAX_VALUE) {
                        for (int i6 = this.zzl; i6 < this.zzm; i6++) {
                            objZza = zza(t2, this.zzk[i6], objZza, (zzmk<UT, Object>) zzmkVar3, t2);
                        }
                        if (objZza != null) {
                            zzmkVar3.zzb(t5, objZza);
                            return;
                        }
                        return;
                    }
                    try {
                        Object objZza2 = !this.zzh ? null : zzjiVar2.zza(zzjgVar3, this.zzg, iZzc);
                        if (objZza2 != null) {
                            Object objZzb2 = obj3 == null ? zzjiVar2.zzb(t5) : obj3;
                            zzmkVar2 = zzmkVar3;
                            t4 = t5;
                            try {
                                objZza = zzjiVar2.zza(t2, zzlrVar, objZza2, zzjgVar, objZzb2, objZza, zzmkVar2);
                                obj3 = objZzb2;
                            } catch (Throwable th4) {
                                th = th4;
                                t3 = t4;
                                zzmkVar = zzmkVar2;
                                while (i3 < this.zzm) {
                                    objZza = zza(t2, this.zzk[i3], objZza, (zzmk<UT, Object>) zzmkVar, t2);
                                }
                                if (objZza != null) {
                                    zzmkVar.zzb(t3, objZza);
                                }
                                throw th;
                            }
                        } else {
                            zzmkVar2 = zzmkVar3;
                            t4 = t5;
                            zzmkVar2.zza(zzlrVar);
                            if (objZza == null) {
                                objZza = zzmkVar2.zzc(t4);
                            }
                            if (!zzmkVar2.zza(objZza, zzlrVar, 0)) {
                                int i7 = this.zzl;
                                while (i7 < this.zzm) {
                                    zzmk zzmkVar4 = zzmkVar2;
                                    objZza = zza(t2, this.zzk[i7], objZza, (zzmk<UT, Object>) zzmkVar4, t2);
                                    i7++;
                                    t4 = t4;
                                    zzmkVar2 = zzmkVar4;
                                }
                                T t6 = t4;
                                zzmk zzmkVar5 = zzmkVar2;
                                if (objZza != null) {
                                    zzmkVar5.zzb(t6, objZza);
                                    return;
                                }
                                return;
                            }
                        }
                        t5 = t4;
                        zzmkVar3 = zzmkVar2;
                    } catch (Throwable th5) {
                        th = th5;
                        zzmkVar = zzmkVar3;
                        t3 = t5;
                    }
                }
            } catch (Throwable th6) {
                th = th6;
                zzmkVar = zzmkVar3;
                t3 = t5;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:176:0x054a  */
    /* JADX WARN: Code duplicated, block: B:9:0x0036  */
    @Override // com.google.android.gms.internal.measurement.zzlu
    public final void zza(T t2, zznb zznbVar) throws IOException {
        Map.Entry<?, ?> entry;
        Iterator it;
        int i3;
        int i4;
        int i5;
        int i6;
        Map.Entry<?, ?> entry2;
        int i7;
        int i8;
        Unsafe unsafe;
        Iterator itZzc;
        Map.Entry<?, ?> entry3;
        zznb zznbVar2 = zznbVar;
        int i9 = 267386880;
        int i10 = 1048575;
        if (zznbVar.zza() == 2) {
            zza(this.zzp, t2, zznbVar2);
            if (this.zzh) {
                zzjm<T> zzjmVarZza = this.zzq.zza(t2);
                if (zzjmVarZza.zza.isEmpty()) {
                    itZzc = null;
                    entry3 = null;
                } else {
                    itZzc = zzjmVarZza.zzc();
                    entry3 = (Map.Entry) itZzc.next();
                }
            } else {
                itZzc = null;
                entry3 = null;
            }
            for (int length = this.zzc.length - 3; length >= 0; length -= 3) {
                int iZzc = zzc(length);
                int i11 = this.zzc[length];
                while (entry3 != null && this.zzq.zza(entry3) > i11) {
                    this.zzq.zza(zznbVar2, entry3);
                    entry3 = itZzc.hasNext() ? (Map.Entry) itZzc.next() : null;
                }
                switch ((iZzc & 267386880) >>> 20) {
                    case 0:
                        if (zzc((Object) t2, length)) {
                            zznbVar2.zza(i11, zzml.zza(t2, iZzc & 1048575));
                        }
                        break;
                    case 1:
                        if (zzc((Object) t2, length)) {
                            zznbVar2.zza(i11, zzml.zzb(t2, iZzc & 1048575));
                        }
                        break;
                    case 2:
                        if (zzc((Object) t2, length)) {
                            zznbVar2.zzb(i11, zzml.zzd(t2, iZzc & 1048575));
                        }
                        break;
                    case 3:
                        if (zzc((Object) t2, length)) {
                            zznbVar2.zze(i11, zzml.zzd(t2, iZzc & 1048575));
                        }
                        break;
                    case 4:
                        if (zzc((Object) t2, length)) {
                            zznbVar2.zzc(i11, zzml.zzc(t2, iZzc & 1048575));
                        }
                        break;
                    case 5:
                        if (zzc((Object) t2, length)) {
                            zznbVar2.zza(i11, zzml.zzd(t2, iZzc & 1048575));
                        }
                        break;
                    case 6:
                        if (zzc((Object) t2, length)) {
                            zznbVar2.zzb(i11, zzml.zzc(t2, iZzc & 1048575));
                        }
                        break;
                    case 7:
                        if (zzc((Object) t2, length)) {
                            zznbVar2.zza(i11, zzml.zzh(t2, iZzc & 1048575));
                        }
                        break;
                    case 8:
                        if (zzc((Object) t2, length)) {
                            zza(i11, zzml.zze(t2, iZzc & 1048575), zznbVar2);
                        }
                        break;
                    case 9:
                        if (zzc((Object) t2, length)) {
                            zznbVar2.zzb(i11, zzml.zze(t2, iZzc & 1048575), zze(length));
                        }
                        break;
                    case 10:
                        if (zzc((Object) t2, length)) {
                            zznbVar2.zza(i11, (zzik) zzml.zze(t2, iZzc & 1048575));
                        }
                        break;
                    case 11:
                        if (zzc((Object) t2, length)) {
                            zznbVar2.zzf(i11, zzml.zzc(t2, iZzc & 1048575));
                        }
                        break;
                    case 12:
                        if (zzc((Object) t2, length)) {
                            zznbVar2.zza(i11, zzml.zzc(t2, iZzc & 1048575));
                        }
                        break;
                    case 13:
                        if (zzc((Object) t2, length)) {
                            zznbVar2.zzd(i11, zzml.zzc(t2, iZzc & 1048575));
                        }
                        break;
                    case 14:
                        if (zzc((Object) t2, length)) {
                            zznbVar2.zzc(i11, zzml.zzd(t2, iZzc & 1048575));
                        }
                        break;
                    case 15:
                        if (zzc((Object) t2, length)) {
                            zznbVar2.zze(i11, zzml.zzc(t2, iZzc & 1048575));
                        }
                        break;
                    case 16:
                        if (zzc((Object) t2, length)) {
                            zznbVar2.zzd(i11, zzml.zzd(t2, iZzc & 1048575));
                        }
                        break;
                    case 17:
                        if (zzc((Object) t2, length)) {
                            zznbVar2.zza(i11, zzml.zze(t2, iZzc & 1048575), zze(length));
                        }
                        break;
                    case 18:
                        zzlw.zzb(this.zzc[length], (List<Double>) zzml.zze(t2, iZzc & 1048575), zznbVar2, false);
                        break;
                    case 19:
                        zzlw.zzf(this.zzc[length], (List) zzml.zze(t2, iZzc & 1048575), zznbVar2, false);
                        break;
                    case 20:
                        zzlw.zzh(this.zzc[length], (List) zzml.zze(t2, iZzc & 1048575), zznbVar2, false);
                        break;
                    case 21:
                        zzlw.zzn(this.zzc[length], (List) zzml.zze(t2, iZzc & 1048575), zznbVar2, false);
                        break;
                    case 22:
                        zzlw.zzg(this.zzc[length], (List) zzml.zze(t2, iZzc & 1048575), zznbVar2, false);
                        break;
                    case 23:
                        zzlw.zze(this.zzc[length], (List) zzml.zze(t2, iZzc & 1048575), zznbVar2, false);
                        break;
                    case 24:
                        zzlw.zzd(this.zzc[length], (List) zzml.zze(t2, iZzc & 1048575), zznbVar2, false);
                        break;
                    case 25:
                        zzlw.zza(this.zzc[length], (List<Boolean>) zzml.zze(t2, iZzc & 1048575), zznbVar2, false);
                        break;
                    case 26:
                        zzlw.zzb(this.zzc[length], (List<String>) zzml.zze(t2, iZzc & 1048575), zznbVar2);
                        break;
                    case 27:
                        zzlw.zzb(this.zzc[length], (List<?>) zzml.zze(t2, iZzc & 1048575), zznbVar2, (zzlu<?>) zze(length));
                        break;
                    case Service.MONITORING_FIELD_NUMBER /* 28 */:
                        zzlw.zza(this.zzc[length], (List<zzik>) zzml.zze(t2, iZzc & 1048575), zznbVar2);
                        break;
                    case 29:
                        zzlw.zzm(this.zzc[length], (List) zzml.zze(t2, iZzc & 1048575), zznbVar2, false);
                        break;
                    case 30:
                        zzlw.zzc(this.zzc[length], (List) zzml.zze(t2, iZzc & 1048575), zznbVar2, false);
                        break;
                    case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                        zzlw.zzi(this.zzc[length], (List) zzml.zze(t2, iZzc & 1048575), zznbVar2, false);
                        break;
                    case 32:
                        zzlw.zzj(this.zzc[length], (List) zzml.zze(t2, iZzc & 1048575), zznbVar2, false);
                        break;
                    case 33:
                        zzlw.zzk(this.zzc[length], (List) zzml.zze(t2, iZzc & 1048575), zznbVar2, false);
                        break;
                    case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                        zzlw.zzl(this.zzc[length], (List) zzml.zze(t2, iZzc & 1048575), zznbVar2, false);
                        break;
                    case C24020c9.f164483J /* 35 */:
                        zzlw.zzb(this.zzc[length], (List<Double>) zzml.zze(t2, iZzc & 1048575), zznbVar2, true);
                        break;
                    case 36:
                        zzlw.zzf(this.zzc[length], (List) zzml.zze(t2, iZzc & 1048575), zznbVar2, true);
                        break;
                    case 37:
                        zzlw.zzh(this.zzc[length], (List) zzml.zze(t2, iZzc & 1048575), zznbVar2, true);
                        break;
                    case C24020c9.f164484K /* 38 */:
                        zzlw.zzn(this.zzc[length], (List) zzml.zze(t2, iZzc & 1048575), zznbVar2, true);
                        break;
                    case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                        zzlw.zzg(this.zzc[length], (List) zzml.zze(t2, iZzc & 1048575), zznbVar2, true);
                        break;
                    case 40:
                        zzlw.zze(this.zzc[length], (List) zzml.zze(t2, iZzc & 1048575), zznbVar2, true);
                        break;
                    case 41:
                        zzlw.zzd(this.zzc[length], (List) zzml.zze(t2, iZzc & 1048575), zznbVar2, true);
                        break;
                    case 42:
                        zzlw.zza(this.zzc[length], (List<Boolean>) zzml.zze(t2, iZzc & 1048575), zznbVar2, true);
                        break;
                    case 43:
                        zzlw.zzm(this.zzc[length], (List) zzml.zze(t2, iZzc & 1048575), zznbVar2, true);
                        break;
                    case 44:
                        zzlw.zzc(this.zzc[length], (List) zzml.zze(t2, iZzc & 1048575), zznbVar2, true);
                        break;
                    case 45:
                        zzlw.zzi(this.zzc[length], (List) zzml.zze(t2, iZzc & 1048575), zznbVar2, true);
                        break;
                    case 46:
                        zzlw.zzj(this.zzc[length], (List) zzml.zze(t2, iZzc & 1048575), zznbVar2, true);
                        break;
                    case 47:
                        zzlw.zzk(this.zzc[length], (List) zzml.zze(t2, iZzc & 1048575), zznbVar2, true);
                        break;
                    case 48:
                        zzlw.zzl(this.zzc[length], (List) zzml.zze(t2, iZzc & 1048575), zznbVar2, true);
                        break;
                    case 49:
                        zzlw.zza(this.zzc[length], (List<?>) zzml.zze(t2, iZzc & 1048575), zznbVar2, (zzlu<?>) zze(length));
                        break;
                    case 50:
                        zza(zznbVar2, i11, zzml.zze(t2, iZzc & 1048575), length);
                        break;
                    case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                        if (zzc(t2, i11, length)) {
                            zznbVar2.zza(i11, zza(t2, iZzc & 1048575));
                        }
                        break;
                    case IronSourceConstants.SET_USER_ID /* 52 */:
                        if (zzc(t2, i11, length)) {
                            zznbVar2.zza(i11, zzb(t2, iZzc & 1048575));
                        }
                        break;
                    case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                        if (zzc(t2, i11, length)) {
                            zznbVar2.zzb(i11, zzd(t2, iZzc & 1048575));
                        }
                        break;
                    case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                        if (zzc(t2, i11, length)) {
                            zznbVar2.zze(i11, zzd(t2, iZzc & 1048575));
                        }
                        break;
                    case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                        if (zzc(t2, i11, length)) {
                            zznbVar2.zzc(i11, zzc(t2, iZzc & 1048575));
                        }
                        break;
                    case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                        if (zzc(t2, i11, length)) {
                            zznbVar2.zza(i11, zzd(t2, iZzc & 1048575));
                        }
                        break;
                    case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                        if (zzc(t2, i11, length)) {
                            zznbVar2.zzb(i11, zzc(t2, iZzc & 1048575));
                        }
                        break;
                    case 58:
                        if (zzc(t2, i11, length)) {
                            zznbVar2.zza(i11, zze(t2, iZzc & 1048575));
                        }
                        break;
                    case 59:
                        if (zzc(t2, i11, length)) {
                            zza(i11, zzml.zze(t2, iZzc & 1048575), zznbVar2);
                        }
                        break;
                    case C13864o6.f102389f /* 60 */:
                        if (zzc(t2, i11, length)) {
                            zznbVar2.zzb(i11, zzml.zze(t2, iZzc & 1048575), zze(length));
                        }
                        break;
                    case 61:
                        if (zzc(t2, i11, length)) {
                            zznbVar2.zza(i11, (zzik) zzml.zze(t2, iZzc & 1048575));
                        }
                        break;
                    case IronSourceConstants.RETRY_LIMIT /* 62 */:
                        if (zzc(t2, i11, length)) {
                            zznbVar2.zzf(i11, zzc(t2, iZzc & 1048575));
                        }
                        break;
                    case 63:
                        if (zzc(t2, i11, length)) {
                            zznbVar2.zza(i11, zzc(t2, iZzc & 1048575));
                        }
                        break;
                    case 64:
                        if (zzc(t2, i11, length)) {
                            zznbVar2.zzd(i11, zzc(t2, iZzc & 1048575));
                        }
                        break;
                    case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                        if (zzc(t2, i11, length)) {
                            zznbVar2.zzc(i11, zzd(t2, iZzc & 1048575));
                        }
                        break;
                    case 66:
                        if (zzc(t2, i11, length)) {
                            zznbVar2.zze(i11, zzc(t2, iZzc & 1048575));
                        }
                        break;
                    case 67:
                        if (zzc(t2, i11, length)) {
                            zznbVar2.zzd(i11, zzd(t2, iZzc & 1048575));
                        }
                        break;
                    case 68:
                        if (zzc(t2, i11, length)) {
                            zznbVar2.zza(i11, zzml.zze(t2, iZzc & 1048575), zze(length));
                        }
                        break;
                }
            }
            while (entry3 != null) {
                this.zzq.zza(zznbVar2, entry3);
                entry3 = itZzc.hasNext() ? (Map.Entry) itZzc.next() : null;
            }
            return;
        }
        if (this.zzh) {
            zzjm<T> zzjmVarZza2 = this.zzq.zza(t2);
            if (zzjmVarZza2.zza.isEmpty()) {
                entry = null;
                it = null;
            } else {
                Iterator itZzd = zzjmVarZza2.zzd();
                entry = (Map.Entry) itZzd.next();
                it = itZzd;
            }
        } else {
            entry = null;
            it = null;
        }
        int length2 = this.zzc.length;
        Unsafe unsafe2 = zzb;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        while (i14 < length2) {
            int iZzc2 = zzc(i14);
            int[] iArr = this.zzc;
            int i15 = iArr[i14];
            int i16 = (iZzc2 & i9) >>> 20;
            if (i16 <= 17) {
                int i17 = iArr[i14 + 2];
                int i18 = i17 & i10;
                if (i18 != i12) {
                    i13 = i18 == i10 ? 0 : unsafe2.getInt(t2, i18);
                    i12 = i18;
                } else {
                    it = it;
                }
                i4 = i13;
                i5 = 1 << (i17 >>> 20);
                i3 = i12;
            } else {
                it = it;
                i3 = i12;
                i4 = i13;
                i5 = 0;
            }
            while (entry != null && this.zzq.zza(entry) <= i15) {
                this.zzq.zza(zznbVar2, entry);
                entry = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            long j3 = iZzc2 & 1048575;
            switch (i16) {
                case 0:
                    i6 = i3;
                    entry2 = entry;
                    i7 = length2;
                    i8 = i14;
                    unsafe = unsafe2;
                    if (zza(t2, i8, i6, i4, i5)) {
                        zznbVar2.zza(i15, zzml.zza(t2, j3));
                        continue;
                    }
                    i14 = i8 + 3;
                    i13 = i4;
                    unsafe2 = unsafe;
                    it = it;
                    entry = entry2;
                    length2 = i7;
                    i12 = i6;
                    i9 = 267386880;
                    i10 = 1048575;
                    break;
                case 1:
                    i6 = i3;
                    entry2 = entry;
                    i7 = length2;
                    i8 = i14;
                    unsafe = unsafe2;
                    if (zza(t2, i8, i6, i4, i5)) {
                        zznbVar2.zza(i15, zzml.zzb(t2, j3));
                    } else {
                        continue;
                    }
                    i14 = i8 + 3;
                    i13 = i4;
                    unsafe2 = unsafe;
                    it = it;
                    entry = entry2;
                    length2 = i7;
                    i12 = i6;
                    i9 = 267386880;
                    i10 = 1048575;
                    break;
                case 2:
                    i6 = i3;
                    entry2 = entry;
                    i7 = length2;
                    i8 = i14;
                    unsafe = unsafe2;
                    if (zza(t2, i8, i6, i4, i5)) {
                        zznbVar2.zzb(i15, unsafe.getLong(t2, j3));
                    } else {
                        continue;
                    }
                    i14 = i8 + 3;
                    i13 = i4;
                    unsafe2 = unsafe;
                    it = it;
                    entry = entry2;
                    length2 = i7;
                    i12 = i6;
                    i9 = 267386880;
                    i10 = 1048575;
                    break;
                case 3:
                    i6 = i3;
                    entry2 = entry;
                    i7 = length2;
                    i8 = i14;
                    unsafe = unsafe2;
                    if (zza(t2, i8, i6, i4, i5)) {
                        zznbVar2.zze(i15, unsafe.getLong(t2, j3));
                    } else {
                        continue;
                    }
                    i14 = i8 + 3;
                    i13 = i4;
                    unsafe2 = unsafe;
                    it = it;
                    entry = entry2;
                    length2 = i7;
                    i12 = i6;
                    i9 = 267386880;
                    i10 = 1048575;
                    break;
                case 4:
                    i6 = i3;
                    entry2 = entry;
                    i7 = length2;
                    i8 = i14;
                    unsafe = unsafe2;
                    if (zza(t2, i8, i6, i4, i5)) {
                        zznbVar2.zzc(i15, unsafe.getInt(t2, j3));
                    } else {
                        continue;
                    }
                    i14 = i8 + 3;
                    i13 = i4;
                    unsafe2 = unsafe;
                    it = it;
                    entry = entry2;
                    length2 = i7;
                    i12 = i6;
                    i9 = 267386880;
                    i10 = 1048575;
                    break;
                case 5:
                    i6 = i3;
                    entry2 = entry;
                    i7 = length2;
                    i8 = i14;
                    unsafe = unsafe2;
                    if (zza(t2, i8, i6, i4, i5)) {
                        zznbVar2.zza(i15, unsafe.getLong(t2, j3));
                    } else {
                        continue;
                    }
                    i14 = i8 + 3;
                    i13 = i4;
                    unsafe2 = unsafe;
                    it = it;
                    entry = entry2;
                    length2 = i7;
                    i12 = i6;
                    i9 = 267386880;
                    i10 = 1048575;
                    break;
                case 6:
                    i6 = i3;
                    entry2 = entry;
                    i7 = length2;
                    i8 = i14;
                    unsafe = unsafe2;
                    if (zza(t2, i8, i6, i4, i5)) {
                        zznbVar2.zzb(i15, unsafe.getInt(t2, j3));
                    } else {
                        continue;
                    }
                    i14 = i8 + 3;
                    i13 = i4;
                    unsafe2 = unsafe;
                    it = it;
                    entry = entry2;
                    length2 = i7;
                    i12 = i6;
                    i9 = 267386880;
                    i10 = 1048575;
                    break;
                case 7:
                    i6 = i3;
                    entry2 = entry;
                    i7 = length2;
                    i8 = i14;
                    unsafe = unsafe2;
                    if (zza(t2, i8, i6, i4, i5)) {
                        zznbVar2.zza(i15, zzml.zzh(t2, j3));
                    } else {
                        continue;
                    }
                    i14 = i8 + 3;
                    i13 = i4;
                    unsafe2 = unsafe;
                    it = it;
                    entry = entry2;
                    length2 = i7;
                    i12 = i6;
                    i9 = 267386880;
                    i10 = 1048575;
                    break;
                case 8:
                    i6 = i3;
                    entry2 = entry;
                    i7 = length2;
                    i8 = i14;
                    unsafe = unsafe2;
                    if (zza(t2, i8, i6, i4, i5)) {
                        zza(i15, unsafe.getObject(t2, j3), zznbVar2);
                    } else {
                        continue;
                    }
                    i14 = i8 + 3;
                    i13 = i4;
                    unsafe2 = unsafe;
                    it = it;
                    entry = entry2;
                    length2 = i7;
                    i12 = i6;
                    i9 = 267386880;
                    i10 = 1048575;
                    break;
                case 9:
                    i6 = i3;
                    entry2 = entry;
                    i7 = length2;
                    i8 = i14;
                    unsafe = unsafe2;
                    if (zza(t2, i8, i6, i4, i5)) {
                        zznbVar2.zzb(i15, unsafe.getObject(t2, j3), zze(i8));
                    } else {
                        continue;
                    }
                    i14 = i8 + 3;
                    i13 = i4;
                    unsafe2 = unsafe;
                    it = it;
                    entry = entry2;
                    length2 = i7;
                    i12 = i6;
                    i9 = 267386880;
                    i10 = 1048575;
                    break;
                case 10:
                    i6 = i3;
                    entry2 = entry;
                    i7 = length2;
                    i8 = i14;
                    unsafe = unsafe2;
                    if (zza(t2, i8, i6, i4, i5)) {
                        zznbVar2.zza(i15, (zzik) unsafe.getObject(t2, j3));
                    } else {
                        continue;
                    }
                    i14 = i8 + 3;
                    i13 = i4;
                    unsafe2 = unsafe;
                    it = it;
                    entry = entry2;
                    length2 = i7;
                    i12 = i6;
                    i9 = 267386880;
                    i10 = 1048575;
                    break;
                case 11:
                    i6 = i3;
                    entry2 = entry;
                    i7 = length2;
                    i8 = i14;
                    unsafe = unsafe2;
                    if (zza(t2, i8, i6, i4, i5)) {
                        zznbVar2.zzf(i15, unsafe.getInt(t2, j3));
                    } else {
                        continue;
                    }
                    i14 = i8 + 3;
                    i13 = i4;
                    unsafe2 = unsafe;
                    it = it;
                    entry = entry2;
                    length2 = i7;
                    i12 = i6;
                    i9 = 267386880;
                    i10 = 1048575;
                    break;
                case 12:
                    i6 = i3;
                    entry2 = entry;
                    i7 = length2;
                    i8 = i14;
                    unsafe = unsafe2;
                    if (zza(t2, i8, i6, i4, i5)) {
                        zznbVar2.zza(i15, unsafe.getInt(t2, j3));
                    } else {
                        continue;
                    }
                    i14 = i8 + 3;
                    i13 = i4;
                    unsafe2 = unsafe;
                    it = it;
                    entry = entry2;
                    length2 = i7;
                    i12 = i6;
                    i9 = 267386880;
                    i10 = 1048575;
                    break;
                case 13:
                    i6 = i3;
                    entry2 = entry;
                    i7 = length2;
                    i8 = i14;
                    unsafe = unsafe2;
                    if (zza(t2, i8, i6, i4, i5)) {
                        zznbVar2.zzd(i15, unsafe.getInt(t2, j3));
                    } else {
                        continue;
                    }
                    i14 = i8 + 3;
                    i13 = i4;
                    unsafe2 = unsafe;
                    it = it;
                    entry = entry2;
                    length2 = i7;
                    i12 = i6;
                    i9 = 267386880;
                    i10 = 1048575;
                    break;
                case 14:
                    i6 = i3;
                    entry2 = entry;
                    i7 = length2;
                    i8 = i14;
                    unsafe = unsafe2;
                    if (zza(t2, i8, i6, i4, i5)) {
                        zznbVar2.zzc(i15, unsafe.getLong(t2, j3));
                    } else {
                        continue;
                    }
                    i14 = i8 + 3;
                    i13 = i4;
                    unsafe2 = unsafe;
                    it = it;
                    entry = entry2;
                    length2 = i7;
                    i12 = i6;
                    i9 = 267386880;
                    i10 = 1048575;
                    break;
                case 15:
                    i6 = i3;
                    entry2 = entry;
                    i7 = length2;
                    i8 = i14;
                    unsafe = unsafe2;
                    if (zza(t2, i8, i6, i4, i5)) {
                        zznbVar2.zze(i15, unsafe.getInt(t2, j3));
                    } else {
                        continue;
                    }
                    i14 = i8 + 3;
                    i13 = i4;
                    unsafe2 = unsafe;
                    it = it;
                    entry = entry2;
                    length2 = i7;
                    i12 = i6;
                    i9 = 267386880;
                    i10 = 1048575;
                    break;
                case 16:
                    entry2 = entry;
                    i7 = length2;
                    i8 = i14;
                    unsafe = unsafe2;
                    i6 = i3;
                    if (zza(t2, i8, i3, i4, i5)) {
                        zznbVar2.zzd(i15, unsafe.getLong(t2, j3));
                    } else {
                        continue;
                    }
                    i14 = i8 + 3;
                    i13 = i4;
                    unsafe2 = unsafe;
                    it = it;
                    entry = entry2;
                    length2 = i7;
                    i12 = i6;
                    i9 = 267386880;
                    i10 = 1048575;
                    break;
                case 17:
                    entry2 = entry;
                    i8 = i14;
                    i7 = length2;
                    unsafe = unsafe2;
                    if (zza(t2, i14, i3, i4, i5)) {
                        zznbVar2 = zznbVar;
                        zznbVar2.zza(i15, unsafe.getObject(t2, j3), zze(i8));
                    } else {
                        zznbVar2 = zznbVar;
                    }
                    i6 = i3;
                    continue;
                    i14 = i8 + 3;
                    i13 = i4;
                    unsafe2 = unsafe;
                    it = it;
                    entry = entry2;
                    length2 = i7;
                    i12 = i6;
                    i9 = 267386880;
                    i10 = 1048575;
                    break;
                case 18:
                    zzlw.zzb(this.zzc[i14], (List<Double>) unsafe2.getObject(t2, j3), zznbVar2, false);
                    break;
                case 19:
                    zzlw.zzf(this.zzc[i14], (List) unsafe2.getObject(t2, j3), zznbVar2, false);
                    break;
                case 20:
                    zzlw.zzh(this.zzc[i14], (List) unsafe2.getObject(t2, j3), zznbVar2, false);
                    break;
                case 21:
                    zzlw.zzn(this.zzc[i14], (List) unsafe2.getObject(t2, j3), zznbVar2, false);
                    break;
                case 22:
                    zzlw.zzg(this.zzc[i14], (List) unsafe2.getObject(t2, j3), zznbVar2, false);
                    break;
                case 23:
                    zzlw.zze(this.zzc[i14], (List) unsafe2.getObject(t2, j3), zznbVar2, false);
                    break;
                case 24:
                    zzlw.zzd(this.zzc[i14], (List) unsafe2.getObject(t2, j3), zznbVar2, false);
                    break;
                case 25:
                    zzlw.zza(this.zzc[i14], (List<Boolean>) unsafe2.getObject(t2, j3), zznbVar2, false);
                    break;
                case 26:
                    zzlw.zzb(this.zzc[i14], (List<String>) unsafe2.getObject(t2, j3), zznbVar2);
                    break;
                case 27:
                    zzlw.zzb(this.zzc[i14], (List<?>) unsafe2.getObject(t2, j3), zznbVar2, (zzlu<?>) zze(i14));
                    break;
                case Service.MONITORING_FIELD_NUMBER /* 28 */:
                    zzlw.zza(this.zzc[i14], (List<zzik>) unsafe2.getObject(t2, j3), zznbVar2);
                    break;
                case 29:
                    zzlw.zzm(this.zzc[i14], (List) unsafe2.getObject(t2, j3), zznbVar2, false);
                    break;
                case 30:
                    zzlw.zzc(this.zzc[i14], (List) unsafe2.getObject(t2, j3), zznbVar2, false);
                    break;
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                    zzlw.zzi(this.zzc[i14], (List) unsafe2.getObject(t2, j3), zznbVar2, false);
                    break;
                case 32:
                    zzlw.zzj(this.zzc[i14], (List) unsafe2.getObject(t2, j3), zznbVar2, false);
                    break;
                case 33:
                    zzlw.zzk(this.zzc[i14], (List) unsafe2.getObject(t2, j3), zznbVar2, false);
                    break;
                case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                    zzlw.zzl(this.zzc[i14], (List) unsafe2.getObject(t2, j3), zznbVar2, false);
                    break;
                case C24020c9.f164483J /* 35 */:
                    zzlw.zzb(this.zzc[i14], (List<Double>) unsafe2.getObject(t2, j3), zznbVar2, true);
                    break;
                case 36:
                    zzlw.zzf(this.zzc[i14], (List) unsafe2.getObject(t2, j3), zznbVar2, true);
                    break;
                case 37:
                    zzlw.zzh(this.zzc[i14], (List) unsafe2.getObject(t2, j3), zznbVar2, true);
                    break;
                case C24020c9.f164484K /* 38 */:
                    zzlw.zzn(this.zzc[i14], (List) unsafe2.getObject(t2, j3), zznbVar2, true);
                    break;
                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                    zzlw.zzg(this.zzc[i14], (List) unsafe2.getObject(t2, j3), zznbVar2, true);
                    break;
                case 40:
                    zzlw.zze(this.zzc[i14], (List) unsafe2.getObject(t2, j3), zznbVar2, true);
                    break;
                case 41:
                    zzlw.zzd(this.zzc[i14], (List) unsafe2.getObject(t2, j3), zznbVar2, true);
                    break;
                case 42:
                    zzlw.zza(this.zzc[i14], (List<Boolean>) unsafe2.getObject(t2, j3), zznbVar2, true);
                    break;
                case 43:
                    zzlw.zzm(this.zzc[i14], (List) unsafe2.getObject(t2, j3), zznbVar2, true);
                    break;
                case 44:
                    zzlw.zzc(this.zzc[i14], (List) unsafe2.getObject(t2, j3), zznbVar2, true);
                    break;
                case 45:
                    zzlw.zzi(this.zzc[i14], (List) unsafe2.getObject(t2, j3), zznbVar2, true);
                    break;
                case 46:
                    zzlw.zzj(this.zzc[i14], (List) unsafe2.getObject(t2, j3), zznbVar2, true);
                    break;
                case 47:
                    zzlw.zzk(this.zzc[i14], (List) unsafe2.getObject(t2, j3), zznbVar2, true);
                    break;
                case 48:
                    zzlw.zzl(this.zzc[i14], (List) unsafe2.getObject(t2, j3), zznbVar2, true);
                    break;
                case 49:
                    zzlw.zza(this.zzc[i14], (List<?>) unsafe2.getObject(t2, j3), zznbVar2, (zzlu<?>) zze(i14));
                    break;
                case 50:
                    zza(zznbVar2, i15, unsafe2.getObject(t2, j3), i14);
                    break;
                case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                    if (zzc(t2, i15, i14)) {
                        zznbVar2.zza(i15, zza(t2, j3));
                    }
                    break;
                case IronSourceConstants.SET_USER_ID /* 52 */:
                    if (zzc(t2, i15, i14)) {
                        zznbVar2.zza(i15, zzb(t2, j3));
                    }
                    break;
                case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                    if (zzc(t2, i15, i14)) {
                        zznbVar2.zzb(i15, zzd(t2, j3));
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                    if (zzc(t2, i15, i14)) {
                        zznbVar2.zze(i15, zzd(t2, j3));
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                    if (zzc(t2, i15, i14)) {
                        zznbVar2.zzc(i15, zzc(t2, j3));
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                    if (zzc(t2, i15, i14)) {
                        zznbVar2.zza(i15, zzd(t2, j3));
                    }
                    break;
                case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                    if (zzc(t2, i15, i14)) {
                        zznbVar2.zzb(i15, zzc(t2, j3));
                    }
                    break;
                case 58:
                    if (zzc(t2, i15, i14)) {
                        zznbVar2.zza(i15, zze(t2, j3));
                    }
                    break;
                case 59:
                    if (zzc(t2, i15, i14)) {
                        zza(i15, unsafe2.getObject(t2, j3), zznbVar2);
                    }
                    break;
                case C13864o6.f102389f /* 60 */:
                    if (zzc(t2, i15, i14)) {
                        zznbVar2.zzb(i15, unsafe2.getObject(t2, j3), zze(i14));
                    }
                    break;
                case 61:
                    if (zzc(t2, i15, i14)) {
                        zznbVar2.zza(i15, (zzik) unsafe2.getObject(t2, j3));
                    }
                    break;
                case IronSourceConstants.RETRY_LIMIT /* 62 */:
                    if (zzc(t2, i15, i14)) {
                        zznbVar2.zzf(i15, zzc(t2, j3));
                    }
                    break;
                case 63:
                    if (zzc(t2, i15, i14)) {
                        zznbVar2.zza(i15, zzc(t2, j3));
                    }
                    break;
                case 64:
                    if (zzc(t2, i15, i14)) {
                        zznbVar2.zzd(i15, zzc(t2, j3));
                    }
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (zzc(t2, i15, i14)) {
                        zznbVar2.zzc(i15, zzd(t2, j3));
                    }
                    break;
                case 66:
                    if (zzc(t2, i15, i14)) {
                        zznbVar2.zze(i15, zzc(t2, j3));
                    }
                    break;
                case 67:
                    if (zzc(t2, i15, i14)) {
                        zznbVar2.zzd(i15, zzd(t2, j3));
                    }
                    break;
                case 68:
                    if (zzc(t2, i15, i14)) {
                        zznbVar2.zza(i15, unsafe2.getObject(t2, j3), zze(i14));
                    }
                    break;
            }
            i6 = i3;
            entry2 = entry;
            i7 = length2;
            i8 = i14;
            unsafe = unsafe2;
            i14 = i8 + 3;
            i13 = i4;
            unsafe2 = unsafe;
            it = it;
            entry = entry2;
            length2 = i7;
            i12 = i6;
            i9 = 267386880;
            i10 = 1048575;
        }
        Iterator it2 = it;
        while (entry != null) {
            this.zzq.zza(zznbVar2, entry);
            entry = it2.hasNext() ? (Map.Entry) it2.next() : null;
        }
        zza(this.zzp, t2, zznbVar2);
    }

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final void zza(T t2, T t3) {
        zzf(t2);
        t3.getClass();
        for (int i3 = 0; i3 < this.zzc.length; i3 += 3) {
            int iZzc = zzc(i3);
            long j3 = 1048575 & iZzc;
            int i4 = this.zzc[i3];
            switch ((iZzc & 267386880) >>> 20) {
                case 0:
                    if (zzc((Object) t3, i3)) {
                        zzml.zza(t2, j3, zzml.zza(t3, j3));
                        zzb((Object) t2, i3);
                    }
                    break;
                case 1:
                    if (zzc((Object) t3, i3)) {
                        zzml.zza((Object) t2, j3, zzml.zzb(t3, j3));
                        zzb((Object) t2, i3);
                    }
                    break;
                case 2:
                    if (zzc((Object) t3, i3)) {
                        zzml.zza((Object) t2, j3, zzml.zzd(t3, j3));
                        zzb((Object) t2, i3);
                    }
                    break;
                case 3:
                    if (zzc((Object) t3, i3)) {
                        zzml.zza((Object) t2, j3, zzml.zzd(t3, j3));
                        zzb((Object) t2, i3);
                    }
                    break;
                case 4:
                    if (zzc((Object) t3, i3)) {
                        zzml.zza((Object) t2, j3, zzml.zzc(t3, j3));
                        zzb((Object) t2, i3);
                    }
                    break;
                case 5:
                    if (zzc((Object) t3, i3)) {
                        zzml.zza((Object) t2, j3, zzml.zzd(t3, j3));
                        zzb((Object) t2, i3);
                    }
                    break;
                case 6:
                    if (zzc((Object) t3, i3)) {
                        zzml.zza((Object) t2, j3, zzml.zzc(t3, j3));
                        zzb((Object) t2, i3);
                    }
                    break;
                case 7:
                    if (zzc((Object) t3, i3)) {
                        zzml.zzc(t2, j3, zzml.zzh(t3, j3));
                        zzb((Object) t2, i3);
                    }
                    break;
                case 8:
                    if (zzc((Object) t3, i3)) {
                        zzml.zza(t2, j3, zzml.zze(t3, j3));
                        zzb((Object) t2, i3);
                    }
                    break;
                case 9:
                    zza(t2, t3, i3);
                    break;
                case 10:
                    if (zzc((Object) t3, i3)) {
                        zzml.zza(t2, j3, zzml.zze(t3, j3));
                        zzb((Object) t2, i3);
                    }
                    break;
                case 11:
                    if (zzc((Object) t3, i3)) {
                        zzml.zza((Object) t2, j3, zzml.zzc(t3, j3));
                        zzb((Object) t2, i3);
                    }
                    break;
                case 12:
                    if (zzc((Object) t3, i3)) {
                        zzml.zza((Object) t2, j3, zzml.zzc(t3, j3));
                        zzb((Object) t2, i3);
                    }
                    break;
                case 13:
                    if (zzc((Object) t3, i3)) {
                        zzml.zza((Object) t2, j3, zzml.zzc(t3, j3));
                        zzb((Object) t2, i3);
                    }
                    break;
                case 14:
                    if (zzc((Object) t3, i3)) {
                        zzml.zza((Object) t2, j3, zzml.zzd(t3, j3));
                        zzb((Object) t2, i3);
                    }
                    break;
                case 15:
                    if (zzc((Object) t3, i3)) {
                        zzml.zza((Object) t2, j3, zzml.zzc(t3, j3));
                        zzb((Object) t2, i3);
                    }
                    break;
                case 16:
                    if (zzc((Object) t3, i3)) {
                        zzml.zza((Object) t2, j3, zzml.zzd(t3, j3));
                        zzb((Object) t2, i3);
                    }
                    break;
                case 17:
                    zza(t2, t3, i3);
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
                    this.zzo.zza(t2, t3, j3);
                    break;
                case 50:
                    zzlw.zza(this.zzr, t2, t3, j3);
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
                    if (zzc(t3, i4, i3)) {
                        zzml.zza(t2, j3, zzml.zze(t3, j3));
                        zzb(t2, i4, i3);
                    }
                    break;
                case C13864o6.f102389f /* 60 */:
                    zzb(t2, t3, i3);
                    break;
                case 61:
                case IronSourceConstants.RETRY_LIMIT /* 62 */:
                case 63:
                case 64:
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                case 66:
                case 67:
                    if (zzc(t3, i4, i3)) {
                        zzml.zza(t2, j3, zzml.zze(t3, j3));
                        zzb(t2, i4, i3);
                    }
                    break;
                case 68:
                    zzb(t2, t3, i3);
                    break;
            }
        }
        zzlw.zza(this.zzp, t2, t3);
        if (this.zzh) {
            zzlw.zza(this.zzq, t2, t3);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final void zza(T t2, byte[] bArr, int i3, int i4, zzij zzijVar) throws IOException {
        zza(t2, bArr, i3, i4, 0, zzijVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final int zzb(T t2) {
        int i3;
        int iZza;
        int length = this.zzc.length;
        int i4 = 0;
        for (int i5 = 0; i5 < length; i5 += 3) {
            int iZzc = zzc(i5);
            int i6 = this.zzc[i5];
            long j3 = 1048575 & iZzc;
            int iHashCode = 37;
            switch ((iZzc & 267386880) >>> 20) {
                case 0:
                    i3 = i4 * 53;
                    iZza = zzjv.zza(Double.doubleToLongBits(zzml.zza(t2, j3)));
                    i4 = i3 + iZza;
                    break;
                case 1:
                    i3 = i4 * 53;
                    iZza = Float.floatToIntBits(zzml.zzb(t2, j3));
                    i4 = i3 + iZza;
                    break;
                case 2:
                    i3 = i4 * 53;
                    iZza = zzjv.zza(zzml.zzd(t2, j3));
                    i4 = i3 + iZza;
                    break;
                case 3:
                    i3 = i4 * 53;
                    iZza = zzjv.zza(zzml.zzd(t2, j3));
                    i4 = i3 + iZza;
                    break;
                case 4:
                    i3 = i4 * 53;
                    iZza = zzml.zzc(t2, j3);
                    i4 = i3 + iZza;
                    break;
                case 5:
                    i3 = i4 * 53;
                    iZza = zzjv.zza(zzml.zzd(t2, j3));
                    i4 = i3 + iZza;
                    break;
                case 6:
                    i3 = i4 * 53;
                    iZza = zzml.zzc(t2, j3);
                    i4 = i3 + iZza;
                    break;
                case 7:
                    i3 = i4 * 53;
                    iZza = zzjv.zza(zzml.zzh(t2, j3));
                    i4 = i3 + iZza;
                    break;
                case 8:
                    i3 = i4 * 53;
                    iZza = ((String) zzml.zze(t2, j3)).hashCode();
                    i4 = i3 + iZza;
                    break;
                case 9:
                    Object objZze = zzml.zze(t2, j3);
                    if (objZze != null) {
                        iHashCode = objZze.hashCode();
                    }
                    i4 = (i4 * 53) + iHashCode;
                    break;
                case 10:
                    i3 = i4 * 53;
                    iZza = zzml.zze(t2, j3).hashCode();
                    i4 = i3 + iZza;
                    break;
                case 11:
                    i3 = i4 * 53;
                    iZza = zzml.zzc(t2, j3);
                    i4 = i3 + iZza;
                    break;
                case 12:
                    i3 = i4 * 53;
                    iZza = zzml.zzc(t2, j3);
                    i4 = i3 + iZza;
                    break;
                case 13:
                    i3 = i4 * 53;
                    iZza = zzml.zzc(t2, j3);
                    i4 = i3 + iZza;
                    break;
                case 14:
                    i3 = i4 * 53;
                    iZza = zzjv.zza(zzml.zzd(t2, j3));
                    i4 = i3 + iZza;
                    break;
                case 15:
                    i3 = i4 * 53;
                    iZza = zzml.zzc(t2, j3);
                    i4 = i3 + iZza;
                    break;
                case 16:
                    i3 = i4 * 53;
                    iZza = zzjv.zza(zzml.zzd(t2, j3));
                    i4 = i3 + iZza;
                    break;
                case 17:
                    Object objZze2 = zzml.zze(t2, j3);
                    if (objZze2 != null) {
                        iHashCode = objZze2.hashCode();
                    }
                    i4 = (i4 * 53) + iHashCode;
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
                    i3 = i4 * 53;
                    iZza = zzml.zze(t2, j3).hashCode();
                    i4 = i3 + iZza;
                    break;
                case 50:
                    i3 = i4 * 53;
                    iZza = zzml.zze(t2, j3).hashCode();
                    i4 = i3 + iZza;
                    break;
                case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                    if (zzc(t2, i6, i5)) {
                        i3 = i4 * 53;
                        iZza = zzjv.zza(Double.doubleToLongBits(zza(t2, j3)));
                        i4 = i3 + iZza;
                    }
                    break;
                case IronSourceConstants.SET_USER_ID /* 52 */:
                    if (zzc(t2, i6, i5)) {
                        i3 = i4 * 53;
                        iZza = Float.floatToIntBits(zzb(t2, j3));
                        i4 = i3 + iZza;
                    }
                    break;
                case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                    if (zzc(t2, i6, i5)) {
                        i3 = i4 * 53;
                        iZza = zzjv.zza(zzd(t2, j3));
                        i4 = i3 + iZza;
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                    if (zzc(t2, i6, i5)) {
                        i3 = i4 * 53;
                        iZza = zzjv.zza(zzd(t2, j3));
                        i4 = i3 + iZza;
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                    if (zzc(t2, i6, i5)) {
                        i3 = i4 * 53;
                        iZza = zzc(t2, j3);
                        i4 = i3 + iZza;
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                    if (zzc(t2, i6, i5)) {
                        i3 = i4 * 53;
                        iZza = zzjv.zza(zzd(t2, j3));
                        i4 = i3 + iZza;
                    }
                    break;
                case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                    if (zzc(t2, i6, i5)) {
                        i3 = i4 * 53;
                        iZza = zzc(t2, j3);
                        i4 = i3 + iZza;
                    }
                    break;
                case 58:
                    if (zzc(t2, i6, i5)) {
                        i3 = i4 * 53;
                        iZza = zzjv.zza(zze(t2, j3));
                        i4 = i3 + iZza;
                    }
                    break;
                case 59:
                    if (zzc(t2, i6, i5)) {
                        i3 = i4 * 53;
                        iZza = ((String) zzml.zze(t2, j3)).hashCode();
                        i4 = i3 + iZza;
                    }
                    break;
                case C13864o6.f102389f /* 60 */:
                    if (zzc(t2, i6, i5)) {
                        i3 = i4 * 53;
                        iZza = zzml.zze(t2, j3).hashCode();
                        i4 = i3 + iZza;
                    }
                    break;
                case 61:
                    if (zzc(t2, i6, i5)) {
                        i3 = i4 * 53;
                        iZza = zzml.zze(t2, j3).hashCode();
                        i4 = i3 + iZza;
                    }
                    break;
                case IronSourceConstants.RETRY_LIMIT /* 62 */:
                    if (zzc(t2, i6, i5)) {
                        i3 = i4 * 53;
                        iZza = zzc(t2, j3);
                        i4 = i3 + iZza;
                    }
                    break;
                case 63:
                    if (zzc(t2, i6, i5)) {
                        i3 = i4 * 53;
                        iZza = zzc(t2, j3);
                        i4 = i3 + iZza;
                    }
                    break;
                case 64:
                    if (zzc(t2, i6, i5)) {
                        i3 = i4 * 53;
                        iZza = zzc(t2, j3);
                        i4 = i3 + iZza;
                    }
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (zzc(t2, i6, i5)) {
                        i3 = i4 * 53;
                        iZza = zzjv.zza(zzd(t2, j3));
                        i4 = i3 + iZza;
                    }
                    break;
                case 66:
                    if (zzc(t2, i6, i5)) {
                        i3 = i4 * 53;
                        iZza = zzc(t2, j3);
                        i4 = i3 + iZza;
                    }
                    break;
                case 67:
                    if (zzc(t2, i6, i5)) {
                        i3 = i4 * 53;
                        iZza = zzjv.zza(zzd(t2, j3));
                        i4 = i3 + iZza;
                    }
                    break;
                case 68:
                    if (zzc(t2, i6, i5)) {
                        i3 = i4 * 53;
                        iZza = zzml.zze(t2, j3).hashCode();
                        i4 = i3 + iZza;
                    }
                    break;
            }
        }
        int iHashCode2 = (i4 * 53) + this.zzp.zzd(t2).hashCode();
        return this.zzh ? (iHashCode2 * 53) + this.zzq.zza(t2).hashCode() : iHashCode2;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003a  */
    @Override // com.google.android.gms.internal.measurement.zzlu
    public final boolean zzb(T t2, T t3) {
        int length = this.zzc.length;
        int i3 = 0;
        while (true) {
            boolean zZza = true;
            if (i3 >= length) {
                if (!this.zzp.zzd(t2).equals(this.zzp.zzd(t3))) {
                    return false;
                }
                if (this.zzh) {
                    return this.zzq.zza(t2).equals(this.zzq.zza(t3));
                }
                return true;
            }
            int iZzc = zzc(i3);
            long j3 = iZzc & 1048575;
            switch ((iZzc & 267386880) >>> 20) {
                case 0:
                    if (!zzc(t2, t3, i3) || Double.doubleToLongBits(zzml.zza(t2, j3)) != Double.doubleToLongBits(zzml.zza(t3, j3))) {
                        zZza = false;
                    }
                    break;
                case 1:
                    if (!zzc(t2, t3, i3) || Float.floatToIntBits(zzml.zzb(t2, j3)) != Float.floatToIntBits(zzml.zzb(t3, j3))) {
                        zZza = false;
                    }
                    break;
                case 2:
                    if (!zzc(t2, t3, i3) || zzml.zzd(t2, j3) != zzml.zzd(t3, j3)) {
                        zZza = false;
                    }
                    break;
                case 3:
                    if (!zzc(t2, t3, i3) || zzml.zzd(t2, j3) != zzml.zzd(t3, j3)) {
                        zZza = false;
                    }
                    break;
                case 4:
                    if (!zzc(t2, t3, i3) || zzml.zzc(t2, j3) != zzml.zzc(t3, j3)) {
                        zZza = false;
                    }
                    break;
                case 5:
                    if (!zzc(t2, t3, i3) || zzml.zzd(t2, j3) != zzml.zzd(t3, j3)) {
                        zZza = false;
                    }
                    break;
                case 6:
                    if (!zzc(t2, t3, i3) || zzml.zzc(t2, j3) != zzml.zzc(t3, j3)) {
                        zZza = false;
                    }
                    break;
                case 7:
                    if (!zzc(t2, t3, i3) || zzml.zzh(t2, j3) != zzml.zzh(t3, j3)) {
                        zZza = false;
                    }
                    break;
                case 8:
                    if (!zzc(t2, t3, i3) || !zzlw.zza(zzml.zze(t2, j3), zzml.zze(t3, j3))) {
                        zZza = false;
                    }
                    break;
                case 9:
                    if (!zzc(t2, t3, i3) || !zzlw.zza(zzml.zze(t2, j3), zzml.zze(t3, j3))) {
                        zZza = false;
                    }
                    break;
                case 10:
                    if (!zzc(t2, t3, i3) || !zzlw.zza(zzml.zze(t2, j3), zzml.zze(t3, j3))) {
                        zZza = false;
                    }
                    break;
                case 11:
                    if (!zzc(t2, t3, i3) || zzml.zzc(t2, j3) != zzml.zzc(t3, j3)) {
                        zZza = false;
                    }
                    break;
                case 12:
                    if (!zzc(t2, t3, i3) || zzml.zzc(t2, j3) != zzml.zzc(t3, j3)) {
                        zZza = false;
                    }
                    break;
                case 13:
                    if (!zzc(t2, t3, i3) || zzml.zzc(t2, j3) != zzml.zzc(t3, j3)) {
                        zZza = false;
                    }
                    break;
                case 14:
                    if (!zzc(t2, t3, i3) || zzml.zzd(t2, j3) != zzml.zzd(t3, j3)) {
                        zZza = false;
                    }
                    break;
                case 15:
                    if (!zzc(t2, t3, i3) || zzml.zzc(t2, j3) != zzml.zzc(t3, j3)) {
                        zZza = false;
                    }
                    break;
                case 16:
                    if (!zzc(t2, t3, i3) || zzml.zzd(t2, j3) != zzml.zzd(t3, j3)) {
                        zZza = false;
                    }
                    break;
                case 17:
                    if (!zzc(t2, t3, i3) || !zzlw.zza(zzml.zze(t2, j3), zzml.zze(t3, j3))) {
                        zZza = false;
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
                    zZza = zzlw.zza(zzml.zze(t2, j3), zzml.zze(t3, j3));
                    break;
                case 50:
                    zZza = zzlw.zza(zzml.zze(t2, j3), zzml.zze(t3, j3));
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
                    long jZzb = zzb(i3) & 1048575;
                    if (zzml.zzc(t2, jZzb) != zzml.zzc(t3, jZzb) || !zzlw.zza(zzml.zze(t2, j3), zzml.zze(t3, j3))) {
                        zZza = false;
                    }
                    break;
            }
            if (!zZza) {
                return false;
            }
            i3 += 3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0073  */
    /* JADX WARN: Code duplicated, block: B:40:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.zzlu
    public final void zzd(T t2) {
        if (zzg(t2)) {
            if (t2 instanceof zzjt) {
                zzjt zzjtVar = (zzjt) t2;
                zzjtVar.zzc(Integer.MAX_VALUE);
                zzjtVar.zza = 0;
                zzjtVar.zzcm();
            }
            int length = this.zzc.length;
            for (int i3 = 0; i3 < length; i3 += 3) {
                int iZzc = zzc(i3);
                long j3 = 1048575 & iZzc;
                int i4 = (iZzc & 267386880) >>> 20;
                if (i4 != 9) {
                    if (i4 != 60 && i4 != 68) {
                        switch (i4) {
                            case 17:
                                if (zzc((Object) t2, i3)) {
                                    zze(i3).zzd(zzb.getObject(t2, j3));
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
                                this.zzo.zzb(t2, j3);
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(t2, j3);
                                if (object != null) {
                                    unsafe.putObject(t2, j3, this.zzr.zzc(object));
                                }
                                break;
                        }
                    } else if (zzc(t2, this.zzc[i3], i3)) {
                        zze(i3).zzd(zzb.getObject(t2, j3));
                    }
                } else if (zzc((Object) t2, i3)) {
                    zze(i3).zzd(zzb.getObject(t2, j3));
                }
            }
            this.zzp.zzf(t2);
            if (this.zzh) {
                this.zzq.zzc(t2);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f9 A[LOOP:2: B:52:0x00e8->B:57:0x00f9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:74:0x00f8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x0116 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23, types: [com.google.android.gms.internal.measurement.zzlu] */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v8, types: [com.google.android.gms.internal.measurement.zzlu] */
    @Override // com.google.android.gms.internal.measurement.zzlu
    public final boolean zze(T t2) {
        int i3;
        int i4;
        List list;
        ?? Zze;
        int i5;
        int i6 = 1048575;
        int i7 = 0;
        int i8 = 0;
        while (i8 < this.zzl) {
            int i9 = this.zzk[i8];
            int i10 = this.zzc[i9];
            int iZzc = zzc(i9);
            int i11 = this.zzc[i9 + 2];
            int i12 = i11 & 1048575;
            int i13 = 1 << (i11 >>> 20);
            if (i12 != i6) {
                if (i12 != 1048575) {
                    i7 = zzb.getInt(t2, i12);
                }
                i4 = i7;
                i3 = i12;
            } else {
                i3 = i6;
                i4 = i7;
            }
            if ((268435456 & iZzc) != 0 && !zza(t2, i9, i3, i4, i13)) {
                return false;
            }
            int i14 = (267386880 & iZzc) >>> 20;
            if (i14 == 9 || i14 == 17) {
                if (zza(t2, i9, i3, i4, i13) && !zza((Object) t2, iZzc, zze(i9))) {
                    return false;
                }
            } else if (i14 == 27) {
                list = (List) zzml.zze(t2, iZzc & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    Zze = zze(i9);
                    for (i5 = 0; i5 < list.size(); i5++) {
                        if (!Zze.zze(list.get(i5))) {
                            return false;
                        }
                    }
                }
            } else if (i14 == 60 || i14 == 68) {
                if (zzc(t2, i10, i9) && !zza((Object) t2, iZzc, zze(i9))) {
                    return false;
                }
            } else if (i14 == 49) {
                list = (List) zzml.zze(t2, iZzc & 1048575);
                if (list.isEmpty()) {
                    Zze = zze(i9);
                    while (i5 < list.size()) {
                        if (!Zze.zze(list.get(i5))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (i14 != 50) {
                continue;
            } else {
                Map<?, ?> mapZzd = this.zzr.zzd(zzml.zze(t2, iZzc & 1048575));
                if (mapZzd.isEmpty()) {
                    continue;
                } else if (this.zzr.zza(zzf(i9)).zzc.zzb() == zzmz.MESSAGE) {
                    ?? Zza = 0;
                    for (Object obj : mapZzd.values()) {
                        Zza = Zza;
                        if (Zza == 0) {
                            Zza = zzlq.zza().zza((Class) obj.getClass());
                        }
                        if (!Zza.zze(obj)) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            }
            i8++;
            i6 = i3;
            i7 = i4;
        }
        return !this.zzh || this.zzq.zza(t2).zzg();
    }
}
