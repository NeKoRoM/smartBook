package com.google.android.gms.internal.drive;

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

/* JADX INFO: loaded from: classes11.dex */
final class zzlu<T> implements zzmf<T> {
    private static final int[] zzub = new int[0];
    private static final Unsafe zzuc = zznd.zzff();
    private final int[] zzud;
    private final Object[] zzue;
    private final int zzuf;
    private final int zzug;
    private final zzlq zzuh;
    private final boolean zzui;
    private final boolean zzuj;
    private final boolean zzuk;
    private final boolean zzul;
    private final int[] zzum;
    private final int zzun;
    private final int zzuo;
    private final zzly zzup;
    private final zzla zzuq;
    private final zzmx<?, ?> zzur;
    private final zzjy<?> zzus;
    private final zzll zzut;

    private zzlu(int[] iArr, Object[] objArr, int i3, int i4, zzlq zzlqVar, boolean z2, boolean z3, int[] iArr2, int i5, int i6, zzly zzlyVar, zzla zzlaVar, zzmx<?, ?> zzmxVar, zzjy<?> zzjyVar, zzll zzllVar) {
        this.zzud = iArr;
        this.zzue = objArr;
        this.zzuf = i3;
        this.zzug = i4;
        this.zzuj = zzlqVar instanceof zzkk;
        this.zzuk = z2;
        this.zzui = zzjyVar != null && zzjyVar.zze(zzlqVar);
        this.zzul = false;
        this.zzum = iArr2;
        this.zzun = i5;
        this.zzuo = i6;
        this.zzup = zzlyVar;
        this.zzuq = zzlaVar;
        this.zzur = zzmxVar;
        this.zzus = zzjyVar;
        this.zzuh = zzlqVar;
        this.zzut = zzllVar;
    }

    private static <UT, UB> int zza(zzmx<UT, UB> zzmxVar, T t2) {
        return zzmxVar.zzn(zzmxVar.zzr(t2));
    }

    private final int zza(T t2, byte[] bArr, int i3, int i4, int i5, int i6, int i7, int i8, int i9, long j3, int i10, zziz zzizVar) throws IOException {
        int iZzb;
        Unsafe unsafe = zzuc;
        long j4 = this.zzud[i10 + 2] & 1048575;
        switch (i9) {
            case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                if (i7 != 1) {
                    return i3;
                }
                unsafe.putObject(t2, j3, Double.valueOf(zziy.zzc(bArr, i3)));
                iZzb = i3 + 8;
                unsafe.putInt(t2, j4, i6);
                return iZzb;
            case IronSourceConstants.SET_USER_ID /* 52 */:
                if (i7 != 5) {
                    return i3;
                }
                unsafe.putObject(t2, j3, Float.valueOf(zziy.zzd(bArr, i3)));
                iZzb = i3 + 4;
                unsafe.putInt(t2, j4, i6);
                return iZzb;
            case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
            case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                if (i7 != 0) {
                    return i3;
                }
                iZzb = zziy.zzb(bArr, i3, zzizVar);
                unsafe.putObject(t2, j3, Long.valueOf(zzizVar.zznl));
                unsafe.putInt(t2, j4, i6);
                return iZzb;
            case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
            case IronSourceConstants.RETRY_LIMIT /* 62 */:
                if (i7 != 0) {
                    return i3;
                }
                iZzb = zziy.zza(bArr, i3, zzizVar);
                unsafe.putObject(t2, j3, Integer.valueOf(zzizVar.zznk));
                unsafe.putInt(t2, j4, i6);
                return iZzb;
            case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                if (i7 != 1) {
                    return i3;
                }
                unsafe.putObject(t2, j3, Long.valueOf(zziy.zzb(bArr, i3)));
                iZzb = i3 + 8;
                unsafe.putInt(t2, j4, i6);
                return iZzb;
            case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
            case 64:
                if (i7 != 5) {
                    return i3;
                }
                unsafe.putObject(t2, j3, Integer.valueOf(zziy.zza(bArr, i3)));
                iZzb = i3 + 4;
                unsafe.putInt(t2, j4, i6);
                return iZzb;
            case 58:
                if (i7 != 0) {
                    return i3;
                }
                iZzb = zziy.zzb(bArr, i3, zzizVar);
                unsafe.putObject(t2, j3, Boolean.valueOf(zzizVar.zznl != 0));
                unsafe.putInt(t2, j4, i6);
                return iZzb;
            case 59:
                if (i7 != 2) {
                    return i3;
                }
                int iZza = zziy.zza(bArr, i3, zzizVar);
                int i11 = zzizVar.zznk;
                if (i11 == 0) {
                    unsafe.putObject(t2, j3, "");
                } else {
                    if ((i8 & DriveFile.MODE_WRITE_ONLY) != 0 && !zznf.zze(bArr, iZza, iZza + i11)) {
                        throw zzkq.zzdn();
                    }
                    unsafe.putObject(t2, j3, new String(bArr, iZza, i11, zzkm.UTF_8));
                    iZza += i11;
                }
                unsafe.putInt(t2, j4, i6);
                return iZza;
            case C13864o6.f102389f /* 60 */:
                if (i7 != 2) {
                    return i3;
                }
                int iZza2 = zziy.zza(zzap(i10), bArr, i3, i4, zzizVar);
                Object object = unsafe.getInt(t2, j4) == i6 ? unsafe.getObject(t2, j3) : null;
                if (object == null) {
                    unsafe.putObject(t2, j3, zzizVar.zznm);
                } else {
                    unsafe.putObject(t2, j3, zzkm.zza(object, zzizVar.zznm));
                }
                unsafe.putInt(t2, j4, i6);
                return iZza2;
            case 61:
                if (i7 != 2) {
                    return i3;
                }
                iZzb = zziy.zze(bArr, i3, zzizVar);
                unsafe.putObject(t2, j3, zzizVar.zznm);
                unsafe.putInt(t2, j4, i6);
                return iZzb;
            case 63:
                if (i7 != 0) {
                    return i3;
                }
                int iZza3 = zziy.zza(bArr, i3, zzizVar);
                int i12 = zzizVar.zznk;
                zzko zzkoVarZzar = zzar(i10);
                if (zzkoVarZzar != null && !zzkoVarZzar.zzan(i12)) {
                    zzo(t2).zzb(i5, Long.valueOf(i12));
                    return iZza3;
                }
                unsafe.putObject(t2, j3, Integer.valueOf(i12));
                iZzb = iZza3;
                unsafe.putInt(t2, j4, i6);
                return iZzb;
            case 66:
                if (i7 != 0) {
                    return i3;
                }
                iZzb = zziy.zza(bArr, i3, zzizVar);
                unsafe.putObject(t2, j3, Integer.valueOf(zzjo.zzw(zzizVar.zznk)));
                unsafe.putInt(t2, j4, i6);
                return iZzb;
            case 67:
                if (i7 != 0) {
                    return i3;
                }
                iZzb = zziy.zzb(bArr, i3, zzizVar);
                unsafe.putObject(t2, j3, Long.valueOf(zzjo.zzk(zzizVar.zznl)));
                unsafe.putInt(t2, j4, i6);
                return iZzb;
            case 68:
                if (i7 != 3) {
                    return i3;
                }
                iZzb = zziy.zza(zzap(i10), bArr, i3, i4, (i5 & (-8)) | 4, zzizVar);
                Object object2 = unsafe.getInt(t2, j4) == i6 ? unsafe.getObject(t2, j3) : null;
                if (object2 == null) {
                    unsafe.putObject(t2, j3, zzizVar.zznm);
                } else {
                    unsafe.putObject(t2, j3, zzkm.zza(object2, zzizVar.zznm));
                }
                unsafe.putInt(t2, j4, i6);
                return iZzb;
            default:
                return i3;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    private final int zza(T t2, byte[] bArr, int i3, int i4, int i5, int i6, int i7, int i8, long j3, int i9, long j4, zziz zzizVar) throws IOException {
        int iZza;
        int iZza2 = i3;
        Unsafe unsafe = zzuc;
        zzkp zzkpVarZzr = (zzkp) unsafe.getObject(t2, j4);
        if (!zzkpVarZzr.zzbo()) {
            int size = zzkpVarZzr.size();
            zzkpVarZzr = zzkpVarZzr.zzr(size == 0 ? 10 : size << 1);
            unsafe.putObject(t2, j4, zzkpVarZzr);
        }
        switch (i9) {
            case 18:
            case C24020c9.f164483J /* 35 */:
                if (i7 == 2) {
                    zzju zzjuVar = (zzju) zzkpVarZzr;
                    int iZza3 = zziy.zza(bArr, iZza2, zzizVar);
                    int i10 = zzizVar.zznk + iZza3;
                    while (iZza3 < i10) {
                        zzjuVar.zzc(zziy.zzc(bArr, iZza3));
                        iZza3 += 8;
                    }
                    if (iZza3 == i10) {
                        return iZza3;
                    }
                    throw zzkq.zzdi();
                }
                if (i7 == 1) {
                    zzju zzjuVar2 = (zzju) zzkpVarZzr;
                    zzjuVar2.zzc(zziy.zzc(bArr, i3));
                    while (true) {
                        int i11 = iZza2 + 8;
                        if (i11 >= i4) {
                            return i11;
                        }
                        iZza2 = zziy.zza(bArr, i11, zzizVar);
                        if (i5 != zzizVar.zznk) {
                            return i11;
                        }
                        zzjuVar2.zzc(zziy.zzc(bArr, iZza2));
                    }
                }
                return iZza2;
            case 19:
            case 36:
                if (i7 == 2) {
                    zzkh zzkhVar = (zzkh) zzkpVarZzr;
                    int iZza4 = zziy.zza(bArr, iZza2, zzizVar);
                    int i12 = zzizVar.zznk + iZza4;
                    while (iZza4 < i12) {
                        zzkhVar.zzc(zziy.zzd(bArr, iZza4));
                        iZza4 += 4;
                    }
                    if (iZza4 == i12) {
                        return iZza4;
                    }
                    throw zzkq.zzdi();
                }
                if (i7 == 5) {
                    zzkh zzkhVar2 = (zzkh) zzkpVarZzr;
                    zzkhVar2.zzc(zziy.zzd(bArr, i3));
                    while (true) {
                        int i13 = iZza2 + 4;
                        if (i13 >= i4) {
                            return i13;
                        }
                        iZza2 = zziy.zza(bArr, i13, zzizVar);
                        if (i5 != zzizVar.zznk) {
                            return i13;
                        }
                        zzkhVar2.zzc(zziy.zzd(bArr, iZza2));
                    }
                }
                return iZza2;
            case 20:
            case 21:
            case 37:
            case C24020c9.f164484K /* 38 */:
                if (i7 == 2) {
                    zzle zzleVar = (zzle) zzkpVarZzr;
                    int iZza5 = zziy.zza(bArr, iZza2, zzizVar);
                    int i14 = zzizVar.zznk + iZza5;
                    while (iZza5 < i14) {
                        iZza5 = zziy.zzb(bArr, iZza5, zzizVar);
                        zzleVar.zzv(zzizVar.zznl);
                    }
                    if (iZza5 == i14) {
                        return iZza5;
                    }
                    throw zzkq.zzdi();
                }
                if (i7 == 0) {
                    zzle zzleVar2 = (zzle) zzkpVarZzr;
                    int iZzb = zziy.zzb(bArr, iZza2, zzizVar);
                    zzleVar2.zzv(zzizVar.zznl);
                    while (iZzb < i4) {
                        int iZza6 = zziy.zza(bArr, iZzb, zzizVar);
                        if (i5 != zzizVar.zznk) {
                            return iZzb;
                        }
                        iZzb = zziy.zzb(bArr, iZza6, zzizVar);
                        zzleVar2.zzv(zzizVar.zznl);
                    }
                    return iZzb;
                }
                return iZza2;
            case 22:
            case 29:
            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
            case 43:
                if (i7 == 2) {
                    return zziy.zza(bArr, iZza2, (zzkp<?>) zzkpVarZzr, zzizVar);
                }
                if (i7 == 0) {
                    return zziy.zza(i5, bArr, i3, i4, (zzkp<?>) zzkpVarZzr, zzizVar);
                }
                return iZza2;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i7 == 2) {
                    zzle zzleVar3 = (zzle) zzkpVarZzr;
                    int iZza7 = zziy.zza(bArr, iZza2, zzizVar);
                    int i15 = zzizVar.zznk + iZza7;
                    while (iZza7 < i15) {
                        zzleVar3.zzv(zziy.zzb(bArr, iZza7));
                        iZza7 += 8;
                    }
                    if (iZza7 == i15) {
                        return iZza7;
                    }
                    throw zzkq.zzdi();
                }
                if (i7 == 1) {
                    zzle zzleVar4 = (zzle) zzkpVarZzr;
                    zzleVar4.zzv(zziy.zzb(bArr, i3));
                    while (true) {
                        int i16 = iZza2 + 8;
                        if (i16 >= i4) {
                            return i16;
                        }
                        iZza2 = zziy.zza(bArr, i16, zzizVar);
                        if (i5 != zzizVar.zznk) {
                            return i16;
                        }
                        zzleVar4.zzv(zziy.zzb(bArr, iZza2));
                    }
                }
                return iZza2;
            case 24:
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
            case 41:
            case 45:
                if (i7 == 2) {
                    zzkl zzklVar = (zzkl) zzkpVarZzr;
                    int iZza8 = zziy.zza(bArr, iZza2, zzizVar);
                    int i17 = zzizVar.zznk + iZza8;
                    while (iZza8 < i17) {
                        zzklVar.zzam(zziy.zza(bArr, iZza8));
                        iZza8 += 4;
                    }
                    if (iZza8 == i17) {
                        return iZza8;
                    }
                    throw zzkq.zzdi();
                }
                if (i7 == 5) {
                    zzkl zzklVar2 = (zzkl) zzkpVarZzr;
                    zzklVar2.zzam(zziy.zza(bArr, i3));
                    while (true) {
                        int i18 = iZza2 + 4;
                        if (i18 >= i4) {
                            return i18;
                        }
                        iZza2 = zziy.zza(bArr, i18, zzizVar);
                        if (i5 != zzizVar.zznk) {
                            return i18;
                        }
                        zzklVar2.zzam(zziy.zza(bArr, iZza2));
                    }
                }
                return iZza2;
            case 25:
            case 42:
                if (i7 == 2) {
                    zzja zzjaVar = (zzja) zzkpVarZzr;
                    iZza = zziy.zza(bArr, iZza2, zzizVar);
                    int i19 = zzizVar.zznk + iZza;
                    while (iZza < i19) {
                        iZza = zziy.zzb(bArr, iZza, zzizVar);
                        zzjaVar.addBoolean(zzizVar.zznl != 0);
                    }
                    if (iZza != i19) {
                        throw zzkq.zzdi();
                    }
                    return iZza;
                }
                if (i7 == 0) {
                    zzja zzjaVar2 = (zzja) zzkpVarZzr;
                    iZza2 = zziy.zzb(bArr, iZza2, zzizVar);
                    zzjaVar2.addBoolean(zzizVar.zznl != 0);
                    while (iZza2 < i4) {
                        int iZza9 = zziy.zza(bArr, iZza2, zzizVar);
                        if (i5 == zzizVar.zznk) {
                            iZza2 = zziy.zzb(bArr, iZza9, zzizVar);
                            zzjaVar2.addBoolean(zzizVar.zznl != 0);
                        }
                    }
                }
                return iZza2;
            case 26:
                if (i7 == 2) {
                    if ((j3 & 536870912) == 0) {
                        iZza2 = zziy.zza(bArr, iZza2, zzizVar);
                        int i20 = zzizVar.zznk;
                        if (i20 < 0) {
                            throw zzkq.zzdj();
                        }
                        if (i20 == 0) {
                            zzkpVarZzr.add("");
                        } else {
                            zzkpVarZzr.add(new String(bArr, iZza2, i20, zzkm.UTF_8));
                            iZza2 += i20;
                        }
                        while (iZza2 < i4) {
                            int iZza10 = zziy.zza(bArr, iZza2, zzizVar);
                            if (i5 == zzizVar.zznk) {
                                iZza2 = zziy.zza(bArr, iZza10, zzizVar);
                                int i21 = zzizVar.zznk;
                                if (i21 < 0) {
                                    throw zzkq.zzdj();
                                }
                                if (i21 == 0) {
                                    zzkpVarZzr.add("");
                                } else {
                                    zzkpVarZzr.add(new String(bArr, iZza2, i21, zzkm.UTF_8));
                                    iZza2 += i21;
                                }
                            }
                        }
                    } else {
                        iZza2 = zziy.zza(bArr, iZza2, zzizVar);
                        int i22 = zzizVar.zznk;
                        if (i22 < 0) {
                            throw zzkq.zzdj();
                        }
                        if (i22 == 0) {
                            zzkpVarZzr.add("");
                        } else {
                            int i23 = iZza2 + i22;
                            if (!zznf.zze(bArr, iZza2, i23)) {
                                throw zzkq.zzdn();
                            }
                            zzkpVarZzr.add(new String(bArr, iZza2, i22, zzkm.UTF_8));
                            iZza2 = i23;
                        }
                        while (iZza2 < i4) {
                            int iZza11 = zziy.zza(bArr, iZza2, zzizVar);
                            if (i5 == zzizVar.zznk) {
                                iZza2 = zziy.zza(bArr, iZza11, zzizVar);
                                int i24 = zzizVar.zznk;
                                if (i24 < 0) {
                                    throw zzkq.zzdj();
                                }
                                if (i24 == 0) {
                                    zzkpVarZzr.add("");
                                } else {
                                    int i25 = iZza2 + i24;
                                    if (!zznf.zze(bArr, iZza2, i25)) {
                                        throw zzkq.zzdn();
                                    }
                                    zzkpVarZzr.add(new String(bArr, iZza2, i24, zzkm.UTF_8));
                                    iZza2 = i25;
                                }
                            }
                        }
                    }
                }
                return iZza2;
            case 27:
                if (i7 == 2) {
                    return zziy.zza(zzap(i8), i5, bArr, i3, i4, zzkpVarZzr, zzizVar);
                }
                return iZza2;
            case Service.MONITORING_FIELD_NUMBER /* 28 */:
                if (i7 == 2) {
                    int iZza12 = zziy.zza(bArr, iZza2, zzizVar);
                    int i26 = zzizVar.zznk;
                    if (i26 < 0) {
                        throw zzkq.zzdj();
                    }
                    if (i26 > bArr.length - iZza12) {
                        throw zzkq.zzdi();
                    }
                    if (i26 == 0) {
                        zzkpVarZzr.add(zzjc.zznq);
                    } else {
                        zzkpVarZzr.add(zzjc.zzb(bArr, iZza12, i26));
                        iZza12 += i26;
                    }
                    while (iZza12 < i4) {
                        int iZza13 = zziy.zza(bArr, iZza12, zzizVar);
                        if (i5 != zzizVar.zznk) {
                            return iZza12;
                        }
                        iZza12 = zziy.zza(bArr, iZza13, zzizVar);
                        int i27 = zzizVar.zznk;
                        if (i27 < 0) {
                            throw zzkq.zzdj();
                        }
                        if (i27 > bArr.length - iZza12) {
                            throw zzkq.zzdi();
                        }
                        if (i27 == 0) {
                            zzkpVarZzr.add(zzjc.zznq);
                        } else {
                            zzkpVarZzr.add(zzjc.zzb(bArr, iZza12, i27));
                            iZza12 += i27;
                        }
                    }
                    return iZza12;
                }
                return iZza2;
            case 30:
            case 44:
                if (i7 != 2) {
                    if (i7 == 0) {
                        iZza = zziy.zza(i5, bArr, i3, i4, (zzkp<?>) zzkpVarZzr, zzizVar);
                    }
                    return iZza2;
                }
                iZza = zziy.zza(bArr, iZza2, (zzkp<?>) zzkpVarZzr, zzizVar);
                zzkk zzkkVar = (zzkk) t2;
                zzmy zzmyVar = zzkkVar.zzrq;
                if (zzmyVar == zzmy.zzfa()) {
                    zzmyVar = null;
                }
                zzmy zzmyVar2 = (zzmy) zzmh.zza(i6, zzkpVarZzr, zzar(i8), zzmyVar, this.zzur);
                if (zzmyVar2 != null) {
                    zzkkVar.zzrq = zzmyVar2;
                }
                return iZza;
            case 33:
            case 47:
                if (i7 == 2) {
                    zzkl zzklVar3 = (zzkl) zzkpVarZzr;
                    int iZza14 = zziy.zza(bArr, iZza2, zzizVar);
                    int i28 = zzizVar.zznk + iZza14;
                    while (iZza14 < i28) {
                        iZza14 = zziy.zza(bArr, iZza14, zzizVar);
                        zzklVar3.zzam(zzjo.zzw(zzizVar.zznk));
                    }
                    if (iZza14 == i28) {
                        return iZza14;
                    }
                    throw zzkq.zzdi();
                }
                if (i7 == 0) {
                    zzkl zzklVar4 = (zzkl) zzkpVarZzr;
                    int iZza15 = zziy.zza(bArr, iZza2, zzizVar);
                    zzklVar4.zzam(zzjo.zzw(zzizVar.zznk));
                    while (iZza15 < i4) {
                        int iZza16 = zziy.zza(bArr, iZza15, zzizVar);
                        if (i5 != zzizVar.zznk) {
                            return iZza15;
                        }
                        iZza15 = zziy.zza(bArr, iZza16, zzizVar);
                        zzklVar4.zzam(zzjo.zzw(zzizVar.zznk));
                    }
                    return iZza15;
                }
                return iZza2;
            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
            case 48:
                if (i7 == 2) {
                    zzle zzleVar5 = (zzle) zzkpVarZzr;
                    int iZza17 = zziy.zza(bArr, iZza2, zzizVar);
                    int i29 = zzizVar.zznk + iZza17;
                    while (iZza17 < i29) {
                        iZza17 = zziy.zzb(bArr, iZza17, zzizVar);
                        zzleVar5.zzv(zzjo.zzk(zzizVar.zznl));
                    }
                    if (iZza17 == i29) {
                        return iZza17;
                    }
                    throw zzkq.zzdi();
                }
                if (i7 == 0) {
                    zzle zzleVar6 = (zzle) zzkpVarZzr;
                    int iZzb2 = zziy.zzb(bArr, iZza2, zzizVar);
                    zzleVar6.zzv(zzjo.zzk(zzizVar.zznl));
                    while (iZzb2 < i4) {
                        int iZza18 = zziy.zza(bArr, iZzb2, zzizVar);
                        if (i5 != zzizVar.zznk) {
                            return iZzb2;
                        }
                        iZzb2 = zziy.zzb(bArr, iZza18, zzizVar);
                        zzleVar6.zzv(zzjo.zzk(zzizVar.zznl));
                    }
                    return iZzb2;
                }
                return iZza2;
            case 49:
                if (i7 == 3) {
                    zzmf zzmfVarZzap = zzap(i8);
                    int i30 = (i5 & (-8)) | 4;
                    iZza2 = zziy.zza(zzmfVarZzap, bArr, i3, i4, i30, zzizVar);
                    zzkpVarZzr.add(zzizVar.zznm);
                    while (iZza2 < i4) {
                        int iZza19 = zziy.zza(bArr, iZza2, zzizVar);
                        if (i5 == zzizVar.zznk) {
                            iZza2 = zziy.zza(zzmfVarZzap, bArr, iZza19, i4, i30, zzizVar);
                            zzkpVarZzr.add(zzizVar.zznm);
                        }
                    }
                }
                return iZza2;
            default:
                return iZza2;
        }
    }

    private final <K, V> int zza(T t2, byte[] bArr, int i3, int i4, int i5, long j3, zziz zzizVar) throws IOException {
        Unsafe unsafe = zzuc;
        Object objZzaq = zzaq(i5);
        Object object = unsafe.getObject(t2, j3);
        if (this.zzut.zzj(object)) {
            Object objZzl = this.zzut.zzl(objZzaq);
            this.zzut.zzb(objZzl, object);
            unsafe.putObject(t2, j3, objZzl);
            object = objZzl;
        }
        zzlj<?, ?> zzljVarZzm = this.zzut.zzm(objZzaq);
        Map<?, ?> mapZzh = this.zzut.zzh(object);
        int iZza = zziy.zza(bArr, i3, zzizVar);
        int i6 = zzizVar.zznk;
        if (i6 < 0 || i6 > i4 - iZza) {
            throw zzkq.zzdi();
        }
        int i7 = i6 + iZza;
        K k3 = zzljVarZzm.zztv;
        V v2 = zzljVarZzm.zztx;
        while (iZza < i7) {
            int iZza2 = iZza + 1;
            int i8 = bArr[iZza];
            if (i8 < 0) {
                iZza2 = zziy.zza(i8, bArr, iZza2, zzizVar);
                i8 = zzizVar.zznk;
            }
            int i9 = iZza2;
            int i10 = i8 >>> 3;
            int i11 = i8 & 7;
            if (i10 != 1) {
                if (i10 == 2 && i11 == zzljVarZzm.zztw.zzfk()) {
                    iZza = zza(bArr, i9, i4, zzljVarZzm.zztw, zzljVarZzm.zztx.getClass(), zzizVar);
                    v2 = zzizVar.zznm;
                } else {
                    iZza = zziy.zza(i8, bArr, i9, i4, zzizVar);
                }
            } else if (i11 == zzljVarZzm.zztu.zzfk()) {
                iZza = zza(bArr, i9, i4, zzljVarZzm.zztu, (Class<?>) null, zzizVar);
                k3 = (K) zzizVar.zznm;
            } else {
                iZza = zziy.zza(i8, bArr, i9, i4, zzizVar);
            }
        }
        if (iZza != i7) {
            throw zzkq.zzdm();
        }
        mapZzh.put(k3, v2);
        return i7;
    }

    private static int zza(byte[] bArr, int i3, int i4, zznm zznmVar, Class<?> cls, zziz zzizVar) throws IOException {
        switch (zzlv.zzox[zznmVar.ordinal()]) {
            case 1:
                int iZzb = zziy.zzb(bArr, i3, zzizVar);
                zzizVar.zznm = Boolean.valueOf(zzizVar.zznl != 0);
                return iZzb;
            case 2:
                return zziy.zze(bArr, i3, zzizVar);
            case 3:
                zzizVar.zznm = Double.valueOf(zziy.zzc(bArr, i3));
                return i3 + 8;
            case 4:
            case 5:
                zzizVar.zznm = Integer.valueOf(zziy.zza(bArr, i3));
                return i3 + 4;
            case 6:
            case 7:
                zzizVar.zznm = Long.valueOf(zziy.zzb(bArr, i3));
                return i3 + 8;
            case 8:
                zzizVar.zznm = Float.valueOf(zziy.zzd(bArr, i3));
                return i3 + 4;
            case 9:
            case 10:
            case 11:
                int iZza = zziy.zza(bArr, i3, zzizVar);
                zzizVar.zznm = Integer.valueOf(zzizVar.zznk);
                return iZza;
            case 12:
            case 13:
                int iZzb2 = zziy.zzb(bArr, i3, zzizVar);
                zzizVar.zznm = Long.valueOf(zzizVar.zznl);
                return iZzb2;
            case 14:
                return zziy.zza(zzmd.zzej().zzf(cls), bArr, i3, i4, zzizVar);
            case 15:
                int iZza2 = zziy.zza(bArr, i3, zzizVar);
                zzizVar.zznm = Integer.valueOf(zzjo.zzw(zzizVar.zznk));
                return iZza2;
            case 16:
                int iZzb3 = zziy.zzb(bArr, i3, zzizVar);
                zzizVar.zznm = Long.valueOf(zzjo.zzk(zzizVar.zznl));
                return iZzb3;
            case 17:
                return zziy.zzd(bArr, i3, zzizVar);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:132:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:134:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:137:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:138:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:175:0x0387  */
    /* JADX WARN: Code duplicated, block: B:192:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:195:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:200:0x040f  */
    /* JADX WARN: Code duplicated, block: B:201:0x0412  */
    /* JADX WARN: Code duplicated, block: B:204:0x0417  */
    /* JADX WARN: Code duplicated, block: B:205:0x041a  */
    static <T> zzlu<T> zza(Class<T> cls, zzlo zzloVar, zzly zzlyVar, zzla zzlaVar, zzmx<?, ?> zzmxVar, zzjy<?> zzjyVar, zzll zzllVar) {
        int i3;
        int iCharAt;
        int iCharAt2;
        int i4;
        int i5;
        int[] iArr;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        char cCharAt;
        int i11;
        char cCharAt2;
        int i12;
        char cCharAt3;
        int i13;
        char cCharAt4;
        int i14;
        char cCharAt5;
        int i15;
        char cCharAt6;
        int i16;
        char cCharAt7;
        int i17;
        char cCharAt8;
        int i18;
        int i19;
        boolean z2;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int iObjectFieldOffset;
        int i25;
        int iObjectFieldOffset2;
        int i26;
        Field fieldZza;
        int i27;
        char cCharAt9;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        Object obj;
        Field fieldZza2;
        int i34;
        Object obj2;
        Field fieldZza3;
        int i35;
        char cCharAt10;
        int i36;
        char cCharAt11;
        int i37;
        char cCharAt12;
        int i38;
        char cCharAt13;
        char cCharAt14;
        if (!(zzloVar instanceof zzme)) {
            ((zzms) zzloVar).zzec();
            int i39 = zzkk.zze.zzrx;
            throw new NoSuchMethodError();
        }
        zzme zzmeVar = (zzme) zzloVar;
        int i40 = 0;
        boolean z3 = zzmeVar.zzec() == zzkk.zze.zzsg;
        String strZzek = zzmeVar.zzek();
        int length = strZzek.length();
        int iCharAt3 = strZzek.charAt(0);
        if (iCharAt3 >= 55296) {
            int i41 = iCharAt3 & 8191;
            int i42 = 1;
            int i43 = 13;
            while (true) {
                i3 = i42 + 1;
                cCharAt14 = strZzek.charAt(i42);
                if (cCharAt14 < 55296) {
                    break;
                }
                i41 |= (cCharAt14 & 8191) << i43;
                i43 += 13;
                i42 = i3;
            }
            iCharAt3 = i41 | (cCharAt14 << i43);
        } else {
            i3 = 1;
        }
        int i44 = i3 + 1;
        int iCharAt4 = strZzek.charAt(i3);
        if (iCharAt4 >= 55296) {
            int i45 = iCharAt4 & 8191;
            int i46 = 13;
            while (true) {
                i38 = i44 + 1;
                cCharAt13 = strZzek.charAt(i44);
                if (cCharAt13 < 55296) {
                    break;
                }
                i45 |= (cCharAt13 & 8191) << i46;
                i46 += 13;
                i44 = i38;
            }
            iCharAt4 = i45 | (cCharAt13 << i46);
            i44 = i38;
        }
        if (iCharAt4 == 0) {
            iArr = zzub;
            i9 = 0;
            i6 = 0;
            i7 = 0;
            iCharAt = 0;
            iCharAt2 = 0;
            i8 = 0;
        } else {
            int i47 = i44 + 1;
            int iCharAt5 = strZzek.charAt(i44);
            if (iCharAt5 >= 55296) {
                int i48 = iCharAt5 & 8191;
                int i49 = 13;
                while (true) {
                    i17 = i47 + 1;
                    cCharAt8 = strZzek.charAt(i47);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i48 |= (cCharAt8 & 8191) << i49;
                    i49 += 13;
                    i47 = i17;
                }
                iCharAt5 = i48 | (cCharAt8 << i49);
                i47 = i17;
            }
            int i50 = i47 + 1;
            int iCharAt6 = strZzek.charAt(i47);
            if (iCharAt6 >= 55296) {
                int i51 = iCharAt6 & 8191;
                int i52 = 13;
                while (true) {
                    i16 = i50 + 1;
                    cCharAt7 = strZzek.charAt(i50);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i51 |= (cCharAt7 & 8191) << i52;
                    i52 += 13;
                    i50 = i16;
                }
                iCharAt6 = i51 | (cCharAt7 << i52);
                i50 = i16;
            }
            int i53 = i50 + 1;
            int iCharAt7 = strZzek.charAt(i50);
            if (iCharAt7 >= 55296) {
                int i54 = iCharAt7 & 8191;
                int i55 = 13;
                while (true) {
                    i15 = i53 + 1;
                    cCharAt6 = strZzek.charAt(i53);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i54 |= (cCharAt6 & 8191) << i55;
                    i55 += 13;
                    i53 = i15;
                }
                iCharAt7 = i54 | (cCharAt6 << i55);
                i53 = i15;
            }
            int i56 = i53 + 1;
            int iCharAt8 = strZzek.charAt(i53);
            if (iCharAt8 >= 55296) {
                int i57 = iCharAt8 & 8191;
                int i58 = 13;
                while (true) {
                    i14 = i56 + 1;
                    cCharAt5 = strZzek.charAt(i56);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i57 |= (cCharAt5 & 8191) << i58;
                    i58 += 13;
                    i56 = i14;
                }
                iCharAt8 = i57 | (cCharAt5 << i58);
                i56 = i14;
            }
            int i59 = i56 + 1;
            iCharAt = strZzek.charAt(i56);
            if (iCharAt >= 55296) {
                int i60 = iCharAt & 8191;
                int i61 = 13;
                while (true) {
                    i13 = i59 + 1;
                    cCharAt4 = strZzek.charAt(i59);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i60 |= (cCharAt4 & 8191) << i61;
                    i61 += 13;
                    i59 = i13;
                }
                iCharAt = i60 | (cCharAt4 << i61);
                i59 = i13;
            }
            int i62 = i59 + 1;
            iCharAt2 = strZzek.charAt(i59);
            if (iCharAt2 >= 55296) {
                int i63 = iCharAt2 & 8191;
                int i64 = i62;
                int i65 = 13;
                while (true) {
                    i12 = i64 + 1;
                    cCharAt3 = strZzek.charAt(i64);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i63 |= (cCharAt3 & 8191) << i65;
                    i65 += 13;
                    i64 = i12;
                }
                iCharAt2 = i63 | (cCharAt3 << i65);
                i4 = i12;
            } else {
                i4 = i62;
            }
            int i66 = i4 + 1;
            int iCharAt9 = strZzek.charAt(i4);
            if (iCharAt9 >= 55296) {
                int i67 = iCharAt9 & 8191;
                int i68 = i66;
                int i69 = 13;
                while (true) {
                    i11 = i68 + 1;
                    cCharAt2 = strZzek.charAt(i68);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i67 |= (cCharAt2 & 8191) << i69;
                    i69 += 13;
                    i68 = i11;
                }
                iCharAt9 = i67 | (cCharAt2 << i69);
                i5 = i11;
            } else {
                i5 = i66;
            }
            int i70 = i5 + 1;
            int iCharAt10 = strZzek.charAt(i5);
            if (iCharAt10 >= 55296) {
                int i71 = iCharAt10 & 8191;
                int i72 = i70;
                int i73 = 13;
                while (true) {
                    i10 = i72 + 1;
                    cCharAt = strZzek.charAt(i72);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i71 |= (cCharAt & 8191) << i73;
                    i73 += 13;
                    i72 = i10;
                }
                iCharAt10 = i71 | (cCharAt << i73);
                i70 = i10;
            }
            iArr = new int[iCharAt10 + iCharAt2 + iCharAt9];
            i40 = (iCharAt5 << 1) + iCharAt6;
            i6 = iCharAt7;
            i7 = iCharAt8;
            int i74 = i70;
            i8 = iCharAt10;
            i9 = iCharAt5;
            i44 = i74;
        }
        Unsafe unsafe = zzuc;
        Object[] objArrZzel = zzmeVar.zzel();
        Class<?> cls2 = zzmeVar.zzee().getClass();
        int i75 = i40;
        int[] iArr2 = new int[iCharAt * 3];
        Object[] objArr = new Object[iCharAt << 1];
        int i76 = i8 + iCharAt2;
        int i77 = i8;
        int i78 = i76;
        int i79 = 0;
        int i80 = 0;
        while (i44 < length) {
            int i81 = i44 + 1;
            int iCharAt11 = strZzek.charAt(i44);
            if (iCharAt11 >= 55296) {
                int i82 = iCharAt11 & 8191;
                int i83 = i81;
                int i84 = 13;
                while (true) {
                    i37 = i83 + 1;
                    cCharAt12 = strZzek.charAt(i83);
                    i18 = length;
                    if (cCharAt12 < 55296) {
                        break;
                    }
                    i82 |= (cCharAt12 & 8191) << i84;
                    i84 += 13;
                    i83 = i37;
                    length = i18;
                }
                iCharAt11 = i82 | (cCharAt12 << i84);
                i19 = i37;
            } else {
                i18 = length;
                i19 = i81;
            }
            int i85 = i19 + 1;
            int iCharAt12 = strZzek.charAt(i19);
            if (iCharAt12 >= 55296) {
                int i86 = iCharAt12 & 8191;
                int i87 = i85;
                int i88 = 13;
                while (true) {
                    i36 = i87 + 1;
                    cCharAt11 = strZzek.charAt(i87);
                    z2 = z3;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i86 |= (cCharAt11 & 8191) << i88;
                    i88 += 13;
                    i87 = i36;
                    z3 = z2;
                }
                iCharAt12 = i86 | (cCharAt11 << i88);
                i20 = i36;
            } else {
                z2 = z3;
                i20 = i85;
            }
            int i89 = iCharAt12 & 255;
            int i90 = i7;
            if ((iCharAt12 & 1024) != 0) {
                iArr[i79] = i80;
                i79++;
            }
            if (i89 >= 51) {
                int i91 = i20 + 1;
                int iCharAt13 = strZzek.charAt(i20);
                if (iCharAt13 >= 55296) {
                    int i92 = i91;
                    int i93 = iCharAt13 & 8191;
                    int i94 = 13;
                    while (true) {
                        i35 = i92 + 1;
                        cCharAt10 = strZzek.charAt(i92);
                        i21 = i79;
                        if (cCharAt10 < 55296) {
                            break;
                        }
                        i93 |= (cCharAt10 & 8191) << i94;
                        i94 += 13;
                        i92 = i35;
                        i79 = i21;
                    }
                    iCharAt13 = i93 | (cCharAt10 << i94);
                    i91 = i35;
                } else {
                    i21 = i79;
                }
                int i95 = i89 - 51;
                if (i95 == 9 || i95 == 17) {
                    i31 = 1;
                    i32 = i75 + 1;
                    objArr[((i80 / 3) << 1) + 1] = objArrZzel[i75];
                } else {
                    if (i95 == 12) {
                        i31 = 1;
                        if ((iCharAt3 & 1) == 1) {
                            i32 = i75 + 1;
                            objArr[((i80 / 3) << 1) + 1] = objArrZzel[i75];
                        }
                    } else {
                        i31 = 1;
                    }
                    i33 = iCharAt13 << i31;
                    obj = objArrZzel[i33];
                    if (obj instanceof Field) {
                        fieldZza2 = (Field) obj;
                    } else {
                        fieldZza2 = zza(cls2, (String) obj);
                        objArrZzel[i33] = fieldZza2;
                    }
                    int i96 = i6;
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZza2);
                    i34 = i33 + 1;
                    obj2 = objArrZzel[i34];
                    if (obj2 instanceof Field) {
                        fieldZza3 = (Field) obj2;
                    } else {
                        fieldZza3 = zza(cls2, (String) obj2);
                        objArrZzel[i34] = fieldZza3;
                    }
                    i9 = i9;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZza3);
                    iObjectFieldOffset = iObjectFieldOffset3;
                    i25 = i91;
                    i26 = 0;
                    zzmeVar = zzmeVar;
                    i22 = i96;
                }
                i75 = i32;
                i33 = iCharAt13 << i31;
                obj = objArrZzel[i33];
                if (obj instanceof Field) {
                    fieldZza2 = (Field) obj;
                } else {
                    fieldZza2 = zza(cls2, (String) obj);
                    objArrZzel[i33] = fieldZza2;
                }
                int i97 = i6;
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldZza2);
                i34 = i33 + 1;
                obj2 = objArrZzel[i34];
                if (obj2 instanceof Field) {
                    fieldZza3 = (Field) obj2;
                } else {
                    fieldZza3 = zza(cls2, (String) obj2);
                    objArrZzel[i34] = fieldZza3;
                }
                i9 = i9;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZza3);
                iObjectFieldOffset = iObjectFieldOffset4;
                i25 = i91;
                i26 = 0;
                zzmeVar = zzmeVar;
                i22 = i97;
            } else {
                i21 = i79;
                int i98 = i6;
                int i99 = i75 + 1;
                Field fieldZza4 = zza(cls2, (String) objArrZzel[i75]);
                i22 = i98;
                if (i89 == 9 || i89 == 17) {
                    zzmeVar = zzmeVar;
                    i23 = 1;
                    objArr[((i80 / 3) << 1) + 1] = fieldZza4.getType();
                } else {
                    if (i89 == 27 || i89 == 49) {
                        zzmeVar = zzmeVar;
                        i23 = 1;
                        i28 = i75 + 2;
                        objArr[((i80 / 3) << 1) + 1] = objArrZzel[i99];
                    } else {
                        if (i89 == 12 || i89 == 30 || i89 == 44) {
                            i23 = 1;
                            if ((iCharAt3 & 1) == i23) {
                                i28 = i75 + 2;
                                objArr[((i80 / 3) << i23) + i23] = objArrZzel[i99];
                            }
                        } else if (i89 == 50) {
                            i23 = 1;
                            int i100 = i77 + 1;
                            iArr[i77] = i80;
                            int i101 = (i80 / 3) << 1;
                            int i102 = i75 + 2;
                            objArr[i101] = objArrZzel[i99];
                            if ((iCharAt12 & C13781a.f101803n) != 0) {
                                objArr[i101 + 1] = objArrZzel[i102];
                                zzmeVar = zzmeVar;
                                i24 = i75 + 3;
                                i77 = i100;
                            } else {
                                i77 = i100;
                                zzmeVar = zzmeVar;
                                i24 = i102;
                            }
                        } else {
                            i23 = 1;
                            zzmeVar = zzmeVar;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZza4);
                        if ((iCharAt3 & 1) == i23 || i89 > 17) {
                            i75 = i24;
                            i25 = i20;
                            iObjectFieldOffset2 = 0;
                            i26 = 0;
                        } else {
                            i25 = i20 + 1;
                            int iCharAt14 = strZzek.charAt(i20);
                            if (iCharAt14 >= 55296) {
                                int i103 = i25;
                                int i104 = iCharAt14 & 8191;
                                int i105 = 13;
                                while (true) {
                                    i27 = i103 + 1;
                                    cCharAt9 = strZzek.charAt(i103);
                                    i75 = i24;
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i104 |= (cCharAt9 & 8191) << i105;
                                    i105 += 13;
                                    i24 = i75;
                                    i103 = i27;
                                }
                                iCharAt14 = (cCharAt9 << i105) | i104;
                                i25 = i27;
                            } else {
                                i75 = i24;
                            }
                            int i106 = (i9 << 1) + (iCharAt14 / 32);
                            Object obj3 = objArrZzel[i106];
                            if (obj3 instanceof Field) {
                                fieldZza = (Field) obj3;
                            } else {
                                fieldZza = zza(cls2, (String) obj3);
                                objArrZzel[i106] = fieldZza;
                            }
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZza);
                            i26 = iCharAt14 % 32;
                        }
                        if (i89 < 18 && i89 <= 49) {
                            iArr[i78] = iObjectFieldOffset;
                            i78++;
                        }
                        int i107 = i80 + 1;
                        iArr2[i80] = iCharAt11;
                        int i108 = i80 + 2;
                        if ((iCharAt12 & 512) != 0) {
                            i29 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i29 = 0;
                        }
                        if ((iCharAt12 & 256) != 0) {
                            i30 = DriveFile.MODE_READ_ONLY;
                        } else {
                            i30 = 0;
                        }
                        iArr2[i107] = i29 | i30 | (i89 << 20) | iObjectFieldOffset;
                        i80 += 3;
                        iArr2[i108] = (i26 << 20) | iObjectFieldOffset2;
                        i44 = i25;
                        i7 = i90;
                        zzmeVar = zzmeVar;
                        length = i18;
                        z3 = z2;
                        i9 = i9;
                        i6 = i22;
                        i79 = i21;
                    }
                    i24 = i28;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZza4);
                    if ((iCharAt3 & 1) == i23) {
                        i75 = i24;
                        i25 = i20;
                        iObjectFieldOffset2 = 0;
                        i26 = 0;
                    } else {
                        i75 = i24;
                        i25 = i20;
                        iObjectFieldOffset2 = 0;
                        i26 = 0;
                    }
                    if (i89 < 18) {
                    }
                    int i109 = i80 + 1;
                    iArr2[i80] = iCharAt11;
                    int i1010 = i80 + 2;
                    if ((iCharAt12 & 512) != 0) {
                        i29 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i29 = 0;
                    }
                    if ((iCharAt12 & 256) != 0) {
                        i30 = DriveFile.MODE_READ_ONLY;
                    } else {
                        i30 = 0;
                    }
                    iArr2[i109] = i29 | i30 | (i89 << 20) | iObjectFieldOffset;
                    i80 += 3;
                    iArr2[i1010] = (i26 << 20) | iObjectFieldOffset2;
                    i44 = i25;
                    i7 = i90;
                    zzmeVar = zzmeVar;
                    length = i18;
                    z3 = z2;
                    i9 = i9;
                    i6 = i22;
                    i79 = i21;
                }
                i24 = i99;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZza4);
                if ((iCharAt3 & 1) == i23) {
                    i75 = i24;
                    i25 = i20;
                    iObjectFieldOffset2 = 0;
                    i26 = 0;
                } else {
                    i75 = i24;
                    i25 = i20;
                    iObjectFieldOffset2 = 0;
                    i26 = 0;
                }
                if (i89 < 18) {
                }
                int i1011 = i80 + 1;
                iArr2[i80] = iCharAt11;
                int i1012 = i80 + 2;
                if ((iCharAt12 & 512) != 0) {
                    i29 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i29 = 0;
                }
                if ((iCharAt12 & 256) != 0) {
                    i30 = DriveFile.MODE_READ_ONLY;
                } else {
                    i30 = 0;
                }
                iArr2[i1011] = i29 | i30 | (i89 << 20) | iObjectFieldOffset;
                i80 += 3;
                iArr2[i1012] = (i26 << 20) | iObjectFieldOffset2;
                i44 = i25;
                i7 = i90;
                zzmeVar = zzmeVar;
                length = i18;
                z3 = z2;
                i9 = i9;
                i6 = i22;
                i79 = i21;
            }
            int i1013 = i80 + 1;
            iArr2[i80] = iCharAt11;
            int i1014 = i80 + 2;
            if ((iCharAt12 & 512) != 0) {
                i29 = DriveFile.MODE_WRITE_ONLY;
            } else {
                i29 = 0;
            }
            if ((iCharAt12 & 256) != 0) {
                i30 = DriveFile.MODE_READ_ONLY;
            } else {
                i30 = 0;
            }
            iArr2[i1013] = i29 | i30 | (i89 << 20) | iObjectFieldOffset;
            i80 += 3;
            iArr2[i1014] = (i26 << 20) | iObjectFieldOffset2;
            i44 = i25;
            i7 = i90;
            zzmeVar = zzmeVar;
            length = i18;
            z3 = z2;
            i9 = i9;
            i6 = i22;
            i79 = i21;
        }
        return new zzlu<>(iArr2, objArr, i6, i7, zzmeVar.zzee(), z3, false, iArr, i8, i76, zzlyVar, zzlaVar, zzmxVar, zzjyVar, zzllVar);
    }

    private final <K, V, UT, UB> UB zza(int i3, int i4, Map<K, V> map, zzko zzkoVar, UB ub, zzmx<UT, UB> zzmxVar) {
        zzlj<?, ?> zzljVarZzm = this.zzut.zzm(zzaq(i3));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!zzkoVar.zzan(((Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = zzmxVar.zzez();
                }
                zzjk zzjkVarZzu = zzjc.zzu(zzli.zza(zzljVarZzm, next.getKey(), next.getValue()));
                try {
                    zzli.zza(zzjkVarZzu.zzby(), zzljVarZzm, next.getKey(), next.getValue());
                    zzmxVar.zza(ub, i4, zzjkVarZzu.zzbx());
                    it.remove();
                } catch (IOException e3) {
                    throw new RuntimeException(e3);
                }
            }
        }
        return ub;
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
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 40 + name.length() + String.valueOf(string).length());
            sb.append("Field ");
            sb.append(str);
            sb.append(" for ");
            sb.append(name);
            sb.append(" not found. Known fields are ");
            sb.append(string);
            throw new RuntimeException(sb.toString());
        }
    }

    private static void zza(int i3, Object obj, zzns zznsVar) throws IOException {
        if (obj instanceof String) {
            zznsVar.zza(i3, (String) obj);
        } else {
            zznsVar.zza(i3, (zzjc) obj);
        }
    }

    private static <UT, UB> void zza(zzmx<UT, UB> zzmxVar, T t2, zzns zznsVar) throws IOException {
        zzmxVar.zza(zzmxVar.zzr(t2), zznsVar);
    }

    private final <K, V> void zza(zzns zznsVar, int i3, Object obj, int i4) throws IOException {
        if (obj != null) {
            zznsVar.zza(i3, this.zzut.zzm(zzaq(i4)), this.zzut.zzi(obj));
        }
    }

    private final void zza(T t2, T t3, int i3) {
        long jZzas = zzas(i3) & 1048575;
        if (zza(t3, i3)) {
            Object objZzo = zznd.zzo(t2, jZzas);
            Object objZzo2 = zznd.zzo(t3, jZzas);
            if (objZzo != null && objZzo2 != null) {
                zznd.zza(t2, jZzas, zzkm.zza(objZzo, objZzo2));
                zzb(t2, i3);
            } else if (objZzo2 != null) {
                zznd.zza(t2, jZzas, objZzo2);
                zzb(t2, i3);
            }
        }
    }

    private final boolean zza(T t2, int i3) {
        if (!this.zzuk) {
            int iZzat = zzat(i3);
            return (zznd.zzj(t2, (long) (iZzat & 1048575)) & (1 << (iZzat >>> 20))) != 0;
        }
        int iZzas = zzas(i3);
        long j3 = iZzas & 1048575;
        switch ((iZzas & 267386880) >>> 20) {
            case 0:
                return zznd.zzn(t2, j3) != 0.0d;
            case 1:
                return zznd.zzm(t2, j3) != 0.0f;
            case 2:
                return zznd.zzk(t2, j3) != 0;
            case 3:
                return zznd.zzk(t2, j3) != 0;
            case 4:
                return zznd.zzj(t2, j3) != 0;
            case 5:
                return zznd.zzk(t2, j3) != 0;
            case 6:
                return zznd.zzj(t2, j3) != 0;
            case 7:
                return zznd.zzl(t2, j3);
            case 8:
                Object objZzo = zznd.zzo(t2, j3);
                if (objZzo instanceof String) {
                    return !((String) objZzo).isEmpty();
                }
                if (objZzo instanceof zzjc) {
                    return !zzjc.zznq.equals(objZzo);
                }
                throw new IllegalArgumentException();
            case 9:
                return zznd.zzo(t2, j3) != null;
            case 10:
                return !zzjc.zznq.equals(zznd.zzo(t2, j3));
            case 11:
                return zznd.zzj(t2, j3) != 0;
            case 12:
                return zznd.zzj(t2, j3) != 0;
            case 13:
                return zznd.zzj(t2, j3) != 0;
            case 14:
                return zznd.zzk(t2, j3) != 0;
            case 15:
                return zznd.zzj(t2, j3) != 0;
            case 16:
                return zznd.zzk(t2, j3) != 0;
            case 17:
                return zznd.zzo(t2, j3) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zza(T t2, int i3, int i4) {
        return zznd.zzj(t2, (long) (zzat(i4) & 1048575)) == i3;
    }

    private final boolean zza(T t2, int i3, int i4, int i5) {
        if (this.zzuk) {
            return zza(t2, i3);
        }
        return (i4 & i5) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean zza(Object obj, int i3, zzmf zzmfVar) {
        return zzmfVar.zzp(zznd.zzo(obj, i3 & 1048575));
    }

    private final zzmf zzap(int i3) {
        int i4 = (i3 / 3) << 1;
        zzmf zzmfVar = (zzmf) this.zzue[i4];
        if (zzmfVar != null) {
            return zzmfVar;
        }
        zzmf<T> zzmfVarZzf = zzmd.zzej().zzf((Class) this.zzue[i4 + 1]);
        this.zzue[i4] = zzmfVarZzf;
        return zzmfVarZzf;
    }

    private final Object zzaq(int i3) {
        return this.zzue[(i3 / 3) << 1];
    }

    private final zzko zzar(int i3) {
        return (zzko) this.zzue[((i3 / 3) << 1) + 1];
    }

    private final int zzas(int i3) {
        return this.zzud[i3 + 1];
    }

    private final int zzat(int i3) {
        return this.zzud[i3 + 2];
    }

    private final int zzau(int i3) {
        if (i3 < this.zzuf || i3 > this.zzug) {
            return -1;
        }
        return zzq(i3, 0);
    }

    private final void zzb(T t2, int i3) {
        if (this.zzuk) {
            return;
        }
        int iZzat = zzat(i3);
        long j3 = iZzat & 1048575;
        zznd.zza((Object) t2, j3, zznd.zzj(t2, j3) | (1 << (iZzat >>> 20)));
    }

    private final void zzb(T t2, int i3, int i4) {
        zznd.zza((Object) t2, zzat(i4) & 1048575, i3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    private final void zzb(T t2, zzns zznsVar) throws IOException {
        Iterator it;
        Map.Entry<?, ?> entry;
        int i3;
        if (this.zzui) {
            zzkb<T> zzkbVarZzb = this.zzus.zzb(t2);
            if (zzkbVarZzb.zzos.isEmpty()) {
                it = null;
                entry = null;
            } else {
                it = zzkbVarZzb.iterator();
                entry = (Map.Entry) it.next();
            }
        } else {
            it = null;
            entry = null;
        }
        int length = this.zzud.length;
        Unsafe unsafe = zzuc;
        int i4 = -1;
        int i5 = 0;
        for (int i6 = 0; i6 < length; i6 += 3) {
            int iZzas = zzas(i6);
            int[] iArr = this.zzud;
            int i7 = iArr[i6];
            int i8 = (267386880 & iZzas) >>> 20;
            if (this.zzuk || i8 > 17) {
                i3 = 0;
            } else {
                int i9 = iArr[i6 + 2];
                int i10 = i9 & 1048575;
                if (i10 != i4) {
                    i5 = unsafe.getInt(t2, i10);
                    i4 = i10;
                }
                i3 = 1 << (i9 >>> 20);
            }
            while (entry != null && this.zzus.zza(entry) <= i7) {
                this.zzus.zza(zznsVar, entry);
                entry = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            long j3 = iZzas & 1048575;
            switch (i8) {
                case 0:
                    if ((i3 & i5) != 0) {
                        zznsVar.zza(i7, zznd.zzn(t2, j3));
                        continue;
                    }
                    break;
                case 1:
                    if ((i3 & i5) != 0) {
                        zznsVar.zza(i7, zznd.zzm(t2, j3));
                    } else {
                        continue;
                    }
                    break;
                case 2:
                    if ((i3 & i5) != 0) {
                        zznsVar.zzi(i7, unsafe.getLong(t2, j3));
                    } else {
                        continue;
                    }
                    break;
                case 3:
                    if ((i3 & i5) != 0) {
                        zznsVar.zza(i7, unsafe.getLong(t2, j3));
                    } else {
                        continue;
                    }
                    break;
                case 4:
                    if ((i3 & i5) != 0) {
                        zznsVar.zzc(i7, unsafe.getInt(t2, j3));
                    } else {
                        continue;
                    }
                    break;
                case 5:
                    if ((i3 & i5) != 0) {
                        zznsVar.zzc(i7, unsafe.getLong(t2, j3));
                    } else {
                        continue;
                    }
                    break;
                case 6:
                    if ((i3 & i5) != 0) {
                        zznsVar.zzf(i7, unsafe.getInt(t2, j3));
                    } else {
                        continue;
                    }
                    break;
                case 7:
                    if ((i3 & i5) != 0) {
                        zznsVar.zzb(i7, zznd.zzl(t2, j3));
                    } else {
                        continue;
                    }
                    break;
                case 8:
                    if ((i3 & i5) != 0) {
                        zza(i7, unsafe.getObject(t2, j3), zznsVar);
                    } else {
                        continue;
                    }
                    break;
                case 9:
                    if ((i3 & i5) != 0) {
                        zznsVar.zza(i7, unsafe.getObject(t2, j3), zzap(i6));
                    } else {
                        continue;
                    }
                    break;
                case 10:
                    if ((i3 & i5) != 0) {
                        zznsVar.zza(i7, (zzjc) unsafe.getObject(t2, j3));
                    } else {
                        continue;
                    }
                    break;
                case 11:
                    if ((i3 & i5) != 0) {
                        zznsVar.zzd(i7, unsafe.getInt(t2, j3));
                    } else {
                        continue;
                    }
                    break;
                case 12:
                    if ((i3 & i5) != 0) {
                        zznsVar.zzn(i7, unsafe.getInt(t2, j3));
                    } else {
                        continue;
                    }
                    break;
                case 13:
                    if ((i3 & i5) != 0) {
                        zznsVar.zzm(i7, unsafe.getInt(t2, j3));
                    } else {
                        continue;
                    }
                    break;
                case 14:
                    if ((i3 & i5) != 0) {
                        zznsVar.zzj(i7, unsafe.getLong(t2, j3));
                    } else {
                        continue;
                    }
                    break;
                case 15:
                    if ((i3 & i5) != 0) {
                        zznsVar.zze(i7, unsafe.getInt(t2, j3));
                    } else {
                        continue;
                    }
                    break;
                case 16:
                    if ((i3 & i5) != 0) {
                        zznsVar.zzb(i7, unsafe.getLong(t2, j3));
                    } else {
                        continue;
                    }
                    break;
                case 17:
                    if ((i3 & i5) != 0) {
                        zznsVar.zzb(i7, unsafe.getObject(t2, j3), zzap(i6));
                    } else {
                        continue;
                    }
                    break;
                case 18:
                    zzmh.zza(this.zzud[i6], (List<Double>) unsafe.getObject(t2, j3), zznsVar, false);
                    continue;
                    break;
                case 19:
                    zzmh.zzb(this.zzud[i6], (List<Float>) unsafe.getObject(t2, j3), zznsVar, false);
                    continue;
                    break;
                case 20:
                    zzmh.zzc(this.zzud[i6], (List) unsafe.getObject(t2, j3), zznsVar, false);
                    continue;
                    break;
                case 21:
                    zzmh.zzd(this.zzud[i6], (List) unsafe.getObject(t2, j3), zznsVar, false);
                    continue;
                    break;
                case 22:
                    zzmh.zzh(this.zzud[i6], (List) unsafe.getObject(t2, j3), zznsVar, false);
                    continue;
                    break;
                case 23:
                    zzmh.zzf(this.zzud[i6], (List) unsafe.getObject(t2, j3), zznsVar, false);
                    continue;
                    break;
                case 24:
                    zzmh.zzk(this.zzud[i6], (List) unsafe.getObject(t2, j3), zznsVar, false);
                    continue;
                    break;
                case 25:
                    zzmh.zzn(this.zzud[i6], (List) unsafe.getObject(t2, j3), zznsVar, false);
                    continue;
                    break;
                case 26:
                    zzmh.zza(this.zzud[i6], (List<String>) unsafe.getObject(t2, j3), zznsVar);
                    break;
                case 27:
                    zzmh.zza(this.zzud[i6], (List<?>) unsafe.getObject(t2, j3), zznsVar, zzap(i6));
                    break;
                case Service.MONITORING_FIELD_NUMBER /* 28 */:
                    zzmh.zzb(this.zzud[i6], (List) unsafe.getObject(t2, j3), zznsVar);
                    break;
                case 29:
                    zzmh.zzi(this.zzud[i6], (List) unsafe.getObject(t2, j3), zznsVar, false);
                    break;
                case 30:
                    zzmh.zzm(this.zzud[i6], (List) unsafe.getObject(t2, j3), zznsVar, false);
                    break;
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                    zzmh.zzl(this.zzud[i6], (List) unsafe.getObject(t2, j3), zznsVar, false);
                    break;
                case 32:
                    zzmh.zzg(this.zzud[i6], (List) unsafe.getObject(t2, j3), zznsVar, false);
                    break;
                case 33:
                    zzmh.zzj(this.zzud[i6], (List) unsafe.getObject(t2, j3), zznsVar, false);
                    break;
                case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                    zzmh.zze(this.zzud[i6], (List) unsafe.getObject(t2, j3), zznsVar, false);
                    break;
                case C24020c9.f164483J /* 35 */:
                    zzmh.zza(this.zzud[i6], (List<Double>) unsafe.getObject(t2, j3), zznsVar, true);
                    break;
                case 36:
                    zzmh.zzb(this.zzud[i6], (List<Float>) unsafe.getObject(t2, j3), zznsVar, true);
                    break;
                case 37:
                    zzmh.zzc(this.zzud[i6], (List) unsafe.getObject(t2, j3), zznsVar, true);
                    break;
                case C24020c9.f164484K /* 38 */:
                    zzmh.zzd(this.zzud[i6], (List) unsafe.getObject(t2, j3), zznsVar, true);
                    break;
                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                    zzmh.zzh(this.zzud[i6], (List) unsafe.getObject(t2, j3), zznsVar, true);
                    break;
                case 40:
                    zzmh.zzf(this.zzud[i6], (List) unsafe.getObject(t2, j3), zznsVar, true);
                    break;
                case 41:
                    zzmh.zzk(this.zzud[i6], (List) unsafe.getObject(t2, j3), zznsVar, true);
                    break;
                case 42:
                    zzmh.zzn(this.zzud[i6], (List) unsafe.getObject(t2, j3), zznsVar, true);
                    break;
                case 43:
                    zzmh.zzi(this.zzud[i6], (List) unsafe.getObject(t2, j3), zznsVar, true);
                    break;
                case 44:
                    zzmh.zzm(this.zzud[i6], (List) unsafe.getObject(t2, j3), zznsVar, true);
                    break;
                case 45:
                    zzmh.zzl(this.zzud[i6], (List) unsafe.getObject(t2, j3), zznsVar, true);
                    break;
                case 46:
                    zzmh.zzg(this.zzud[i6], (List) unsafe.getObject(t2, j3), zznsVar, true);
                    break;
                case 47:
                    zzmh.zzj(this.zzud[i6], (List) unsafe.getObject(t2, j3), zznsVar, true);
                    break;
                case 48:
                    zzmh.zze(this.zzud[i6], (List) unsafe.getObject(t2, j3), zznsVar, true);
                    break;
                case 49:
                    zzmh.zzb(this.zzud[i6], (List<?>) unsafe.getObject(t2, j3), zznsVar, zzap(i6));
                    break;
                case 50:
                    zza(zznsVar, i7, unsafe.getObject(t2, j3), i6);
                    break;
                case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                    if (zza(t2, i7, i6)) {
                        zznsVar.zza(i7, zze(t2, j3));
                    }
                    break;
                case IronSourceConstants.SET_USER_ID /* 52 */:
                    if (zza(t2, i7, i6)) {
                        zznsVar.zza(i7, zzf(t2, j3));
                    }
                    break;
                case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                    if (zza(t2, i7, i6)) {
                        zznsVar.zzi(i7, zzh(t2, j3));
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                    if (zza(t2, i7, i6)) {
                        zznsVar.zza(i7, zzh(t2, j3));
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                    if (zza(t2, i7, i6)) {
                        zznsVar.zzc(i7, zzg(t2, j3));
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                    if (zza(t2, i7, i6)) {
                        zznsVar.zzc(i7, zzh(t2, j3));
                    }
                    break;
                case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                    if (zza(t2, i7, i6)) {
                        zznsVar.zzf(i7, zzg(t2, j3));
                    }
                    break;
                case 58:
                    if (zza(t2, i7, i6)) {
                        zznsVar.zzb(i7, zzi(t2, j3));
                    }
                    break;
                case 59:
                    if (zza(t2, i7, i6)) {
                        zza(i7, unsafe.getObject(t2, j3), zznsVar);
                    }
                    break;
                case C13864o6.f102389f /* 60 */:
                    if (zza(t2, i7, i6)) {
                        zznsVar.zza(i7, unsafe.getObject(t2, j3), zzap(i6));
                    }
                    break;
                case 61:
                    if (zza(t2, i7, i6)) {
                        zznsVar.zza(i7, (zzjc) unsafe.getObject(t2, j3));
                    }
                    break;
                case IronSourceConstants.RETRY_LIMIT /* 62 */:
                    if (zza(t2, i7, i6)) {
                        zznsVar.zzd(i7, zzg(t2, j3));
                    }
                    break;
                case 63:
                    if (zza(t2, i7, i6)) {
                        zznsVar.zzn(i7, zzg(t2, j3));
                    }
                    break;
                case 64:
                    if (zza(t2, i7, i6)) {
                        zznsVar.zzm(i7, zzg(t2, j3));
                    }
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (zza(t2, i7, i6)) {
                        zznsVar.zzj(i7, zzh(t2, j3));
                    }
                    break;
                case 66:
                    if (zza(t2, i7, i6)) {
                        zznsVar.zze(i7, zzg(t2, j3));
                    }
                    break;
                case 67:
                    if (zza(t2, i7, i6)) {
                        zznsVar.zzb(i7, zzh(t2, j3));
                    }
                    break;
                case 68:
                    if (zza(t2, i7, i6)) {
                        zznsVar.zzb(i7, unsafe.getObject(t2, j3), zzap(i6));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.zzus.zza(zznsVar, entry);
            entry = it.hasNext() ? (Map.Entry) it.next() : null;
        }
        zza(this.zzur, t2, zznsVar);
    }

    private final void zzb(T t2, T t3, int i3) {
        int iZzas = zzas(i3);
        int i4 = this.zzud[i3];
        long j3 = iZzas & 1048575;
        if (zza(t3, i4, i3)) {
            Object objZzo = zznd.zzo(t2, j3);
            Object objZzo2 = zznd.zzo(t3, j3);
            if (objZzo != null && objZzo2 != null) {
                zznd.zza(t2, j3, zzkm.zza(objZzo, objZzo2));
                zzb(t2, i4, i3);
            } else if (objZzo2 != null) {
                zznd.zza(t2, j3, objZzo2);
                zzb(t2, i4, i3);
            }
        }
    }

    private final boolean zzc(T t2, T t3, int i3) {
        return zza(t2, i3) == zza(t3, i3);
    }

    private static <E> List<E> zzd(Object obj, long j3) {
        return (List) zznd.zzo(obj, j3);
    }

    private static <T> double zze(T t2, long j3) {
        return ((Double) zznd.zzo(t2, j3)).doubleValue();
    }

    private static <T> float zzf(T t2, long j3) {
        return ((Float) zznd.zzo(t2, j3)).floatValue();
    }

    private static <T> int zzg(T t2, long j3) {
        return ((Integer) zznd.zzo(t2, j3)).intValue();
    }

    private static <T> long zzh(T t2, long j3) {
        return ((Long) zznd.zzo(t2, j3)).longValue();
    }

    private static <T> boolean zzi(T t2, long j3) {
        return ((Boolean) zznd.zzo(t2, j3)).booleanValue();
    }

    private static zzmy zzo(Object obj) {
        zzkk zzkkVar = (zzkk) obj;
        zzmy zzmyVar = zzkkVar.zzrq;
        if (zzmyVar != zzmy.zzfa()) {
            return zzmyVar;
        }
        zzmy zzmyVarZzfb = zzmy.zzfb();
        zzkkVar.zzrq = zzmyVarZzfb;
        return zzmyVarZzfb;
    }

    private final int zzp(int i3, int i4) {
        if (i3 < this.zzuf || i3 > this.zzug) {
            return -1;
        }
        return zzq(i3, i4);
    }

    private final int zzq(int i3, int i4) {
        int length = (this.zzud.length / 3) - 1;
        while (i4 <= length) {
            int i5 = (length + i4) >>> 1;
            int i6 = i5 * 3;
            int i7 = this.zzud[i6];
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

    /* JADX WARN: Code duplicated, block: B:12:0x003a  */
    @Override // com.google.android.gms.internal.drive.zzmf
    public final boolean equals(T t2, T t3) {
        int length = this.zzud.length;
        int i3 = 0;
        while (true) {
            boolean zZzd = true;
            if (i3 >= length) {
                if (!this.zzur.zzr(t2).equals(this.zzur.zzr(t3))) {
                    return false;
                }
                if (this.zzui) {
                    return this.zzus.zzb(t2).equals(this.zzus.zzb(t3));
                }
                return true;
            }
            int iZzas = zzas(i3);
            long j3 = iZzas & 1048575;
            switch ((iZzas & 267386880) >>> 20) {
                case 0:
                    if (!zzc(t2, t3, i3) || Double.doubleToLongBits(zznd.zzn(t2, j3)) != Double.doubleToLongBits(zznd.zzn(t3, j3))) {
                        zZzd = false;
                    }
                    break;
                case 1:
                    if (!zzc(t2, t3, i3) || Float.floatToIntBits(zznd.zzm(t2, j3)) != Float.floatToIntBits(zznd.zzm(t3, j3))) {
                        zZzd = false;
                    }
                    break;
                case 2:
                    if (!zzc(t2, t3, i3) || zznd.zzk(t2, j3) != zznd.zzk(t3, j3)) {
                        zZzd = false;
                    }
                    break;
                case 3:
                    if (!zzc(t2, t3, i3) || zznd.zzk(t2, j3) != zznd.zzk(t3, j3)) {
                        zZzd = false;
                    }
                    break;
                case 4:
                    if (!zzc(t2, t3, i3) || zznd.zzj(t2, j3) != zznd.zzj(t3, j3)) {
                        zZzd = false;
                    }
                    break;
                case 5:
                    if (!zzc(t2, t3, i3) || zznd.zzk(t2, j3) != zznd.zzk(t3, j3)) {
                        zZzd = false;
                    }
                    break;
                case 6:
                    if (!zzc(t2, t3, i3) || zznd.zzj(t2, j3) != zznd.zzj(t3, j3)) {
                        zZzd = false;
                    }
                    break;
                case 7:
                    if (!zzc(t2, t3, i3) || zznd.zzl(t2, j3) != zznd.zzl(t3, j3)) {
                        zZzd = false;
                    }
                    break;
                case 8:
                    if (!zzc(t2, t3, i3) || !zzmh.zzd(zznd.zzo(t2, j3), zznd.zzo(t3, j3))) {
                        zZzd = false;
                    }
                    break;
                case 9:
                    if (!zzc(t2, t3, i3) || !zzmh.zzd(zznd.zzo(t2, j3), zznd.zzo(t3, j3))) {
                        zZzd = false;
                    }
                    break;
                case 10:
                    if (!zzc(t2, t3, i3) || !zzmh.zzd(zznd.zzo(t2, j3), zznd.zzo(t3, j3))) {
                        zZzd = false;
                    }
                    break;
                case 11:
                    if (!zzc(t2, t3, i3) || zznd.zzj(t2, j3) != zznd.zzj(t3, j3)) {
                        zZzd = false;
                    }
                    break;
                case 12:
                    if (!zzc(t2, t3, i3) || zznd.zzj(t2, j3) != zznd.zzj(t3, j3)) {
                        zZzd = false;
                    }
                    break;
                case 13:
                    if (!zzc(t2, t3, i3) || zznd.zzj(t2, j3) != zznd.zzj(t3, j3)) {
                        zZzd = false;
                    }
                    break;
                case 14:
                    if (!zzc(t2, t3, i3) || zznd.zzk(t2, j3) != zznd.zzk(t3, j3)) {
                        zZzd = false;
                    }
                    break;
                case 15:
                    if (!zzc(t2, t3, i3) || zznd.zzj(t2, j3) != zznd.zzj(t3, j3)) {
                        zZzd = false;
                    }
                    break;
                case 16:
                    if (!zzc(t2, t3, i3) || zznd.zzk(t2, j3) != zznd.zzk(t3, j3)) {
                        zZzd = false;
                    }
                    break;
                case 17:
                    if (!zzc(t2, t3, i3) || !zzmh.zzd(zznd.zzo(t2, j3), zznd.zzo(t3, j3))) {
                        zZzd = false;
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
                    zZzd = zzmh.zzd(zznd.zzo(t2, j3), zznd.zzo(t3, j3));
                    break;
                case 50:
                    zZzd = zzmh.zzd(zznd.zzo(t2, j3), zznd.zzo(t3, j3));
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
                    long jZzat = zzat(i3) & 1048575;
                    if (zznd.zzj(t2, jZzat) != zznd.zzj(t3, jZzat) || !zzmh.zzd(zznd.zzo(t2, j3), zznd.zzo(t3, j3))) {
                        zZzd = false;
                    }
                    break;
            }
            if (!zZzd) {
                return false;
            }
            i3 += 3;
        }
    }

    @Override // com.google.android.gms.internal.drive.zzmf
    public final int hashCode(T t2) {
        int i3;
        int iZzu;
        int length = this.zzud.length;
        int i4 = 0;
        for (int i5 = 0; i5 < length; i5 += 3) {
            int iZzas = zzas(i5);
            int i6 = this.zzud[i5];
            long j3 = 1048575 & iZzas;
            int iHashCode = 37;
            switch ((iZzas & 267386880) >>> 20) {
                case 0:
                    i3 = i4 * 53;
                    iZzu = zzkm.zzu(Double.doubleToLongBits(zznd.zzn(t2, j3)));
                    i4 = i3 + iZzu;
                    break;
                case 1:
                    i3 = i4 * 53;
                    iZzu = Float.floatToIntBits(zznd.zzm(t2, j3));
                    i4 = i3 + iZzu;
                    break;
                case 2:
                    i3 = i4 * 53;
                    iZzu = zzkm.zzu(zznd.zzk(t2, j3));
                    i4 = i3 + iZzu;
                    break;
                case 3:
                    i3 = i4 * 53;
                    iZzu = zzkm.zzu(zznd.zzk(t2, j3));
                    i4 = i3 + iZzu;
                    break;
                case 4:
                    i3 = i4 * 53;
                    iZzu = zznd.zzj(t2, j3);
                    i4 = i3 + iZzu;
                    break;
                case 5:
                    i3 = i4 * 53;
                    iZzu = zzkm.zzu(zznd.zzk(t2, j3));
                    i4 = i3 + iZzu;
                    break;
                case 6:
                    i3 = i4 * 53;
                    iZzu = zznd.zzj(t2, j3);
                    i4 = i3 + iZzu;
                    break;
                case 7:
                    i3 = i4 * 53;
                    iZzu = zzkm.zze(zznd.zzl(t2, j3));
                    i4 = i3 + iZzu;
                    break;
                case 8:
                    i3 = i4 * 53;
                    iZzu = ((String) zznd.zzo(t2, j3)).hashCode();
                    i4 = i3 + iZzu;
                    break;
                case 9:
                    Object objZzo = zznd.zzo(t2, j3);
                    if (objZzo != null) {
                        iHashCode = objZzo.hashCode();
                    }
                    i4 = (i4 * 53) + iHashCode;
                    break;
                case 10:
                    i3 = i4 * 53;
                    iZzu = zznd.zzo(t2, j3).hashCode();
                    i4 = i3 + iZzu;
                    break;
                case 11:
                    i3 = i4 * 53;
                    iZzu = zznd.zzj(t2, j3);
                    i4 = i3 + iZzu;
                    break;
                case 12:
                    i3 = i4 * 53;
                    iZzu = zznd.zzj(t2, j3);
                    i4 = i3 + iZzu;
                    break;
                case 13:
                    i3 = i4 * 53;
                    iZzu = zznd.zzj(t2, j3);
                    i4 = i3 + iZzu;
                    break;
                case 14:
                    i3 = i4 * 53;
                    iZzu = zzkm.zzu(zznd.zzk(t2, j3));
                    i4 = i3 + iZzu;
                    break;
                case 15:
                    i3 = i4 * 53;
                    iZzu = zznd.zzj(t2, j3);
                    i4 = i3 + iZzu;
                    break;
                case 16:
                    i3 = i4 * 53;
                    iZzu = zzkm.zzu(zznd.zzk(t2, j3));
                    i4 = i3 + iZzu;
                    break;
                case 17:
                    Object objZzo2 = zznd.zzo(t2, j3);
                    if (objZzo2 != null) {
                        iHashCode = objZzo2.hashCode();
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
                    iZzu = zznd.zzo(t2, j3).hashCode();
                    i4 = i3 + iZzu;
                    break;
                case 50:
                    i3 = i4 * 53;
                    iZzu = zznd.zzo(t2, j3).hashCode();
                    i4 = i3 + iZzu;
                    break;
                case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                    if (zza(t2, i6, i5)) {
                        i3 = i4 * 53;
                        iZzu = zzkm.zzu(Double.doubleToLongBits(zze(t2, j3)));
                        i4 = i3 + iZzu;
                    }
                    break;
                case IronSourceConstants.SET_USER_ID /* 52 */:
                    if (zza(t2, i6, i5)) {
                        i3 = i4 * 53;
                        iZzu = Float.floatToIntBits(zzf(t2, j3));
                        i4 = i3 + iZzu;
                    }
                    break;
                case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                    if (zza(t2, i6, i5)) {
                        i3 = i4 * 53;
                        iZzu = zzkm.zzu(zzh(t2, j3));
                        i4 = i3 + iZzu;
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                    if (zza(t2, i6, i5)) {
                        i3 = i4 * 53;
                        iZzu = zzkm.zzu(zzh(t2, j3));
                        i4 = i3 + iZzu;
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                    if (zza(t2, i6, i5)) {
                        i3 = i4 * 53;
                        iZzu = zzg(t2, j3);
                        i4 = i3 + iZzu;
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                    if (zza(t2, i6, i5)) {
                        i3 = i4 * 53;
                        iZzu = zzkm.zzu(zzh(t2, j3));
                        i4 = i3 + iZzu;
                    }
                    break;
                case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                    if (zza(t2, i6, i5)) {
                        i3 = i4 * 53;
                        iZzu = zzg(t2, j3);
                        i4 = i3 + iZzu;
                    }
                    break;
                case 58:
                    if (zza(t2, i6, i5)) {
                        i3 = i4 * 53;
                        iZzu = zzkm.zze(zzi(t2, j3));
                        i4 = i3 + iZzu;
                    }
                    break;
                case 59:
                    if (zza(t2, i6, i5)) {
                        i3 = i4 * 53;
                        iZzu = ((String) zznd.zzo(t2, j3)).hashCode();
                        i4 = i3 + iZzu;
                    }
                    break;
                case C13864o6.f102389f /* 60 */:
                    if (zza(t2, i6, i5)) {
                        i3 = i4 * 53;
                        iZzu = zznd.zzo(t2, j3).hashCode();
                        i4 = i3 + iZzu;
                    }
                    break;
                case 61:
                    if (zza(t2, i6, i5)) {
                        i3 = i4 * 53;
                        iZzu = zznd.zzo(t2, j3).hashCode();
                        i4 = i3 + iZzu;
                    }
                    break;
                case IronSourceConstants.RETRY_LIMIT /* 62 */:
                    if (zza(t2, i6, i5)) {
                        i3 = i4 * 53;
                        iZzu = zzg(t2, j3);
                        i4 = i3 + iZzu;
                    }
                    break;
                case 63:
                    if (zza(t2, i6, i5)) {
                        i3 = i4 * 53;
                        iZzu = zzg(t2, j3);
                        i4 = i3 + iZzu;
                    }
                    break;
                case 64:
                    if (zza(t2, i6, i5)) {
                        i3 = i4 * 53;
                        iZzu = zzg(t2, j3);
                        i4 = i3 + iZzu;
                    }
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (zza(t2, i6, i5)) {
                        i3 = i4 * 53;
                        iZzu = zzkm.zzu(zzh(t2, j3));
                        i4 = i3 + iZzu;
                    }
                    break;
                case 66:
                    if (zza(t2, i6, i5)) {
                        i3 = i4 * 53;
                        iZzu = zzg(t2, j3);
                        i4 = i3 + iZzu;
                    }
                    break;
                case 67:
                    if (zza(t2, i6, i5)) {
                        i3 = i4 * 53;
                        iZzu = zzkm.zzu(zzh(t2, j3));
                        i4 = i3 + iZzu;
                    }
                    break;
                case 68:
                    if (zza(t2, i6, i5)) {
                        i3 = i4 * 53;
                        iZzu = zznd.zzo(t2, j3).hashCode();
                        i4 = i3 + iZzu;
                    }
                    break;
            }
        }
        int iHashCode2 = (i4 * 53) + this.zzur.zzr(t2).hashCode();
        return this.zzui ? (iHashCode2 * 53) + this.zzus.zzb(t2).hashCode() : iHashCode2;
    }

    @Override // com.google.android.gms.internal.drive.zzmf
    public final T newInstance() {
        return (T) this.zzup.newInstance(this.zzuh);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 12941. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    final int zza(T r30, byte[] r31, int r32, int r33, int r34, com.google.android.gms.internal.drive.zziz r35) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.drive.zzlu.zza(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.drive.zziz):int");
    }

    /* JADX WARN: Code duplicated, block: B:178:0x054a  */
    /* JADX WARN: Code duplicated, block: B:9:0x0032  */
    @Override // com.google.android.gms.internal.drive.zzmf
    public final void zza(T t2, zzns zznsVar) throws IOException {
        Iterator it;
        Map.Entry<?, ?> entry;
        Iterator itDescendingIterator;
        Map.Entry<?, ?> entry2;
        if (zznsVar.zzcd() == zzkk.zze.zzsj) {
            zza(this.zzur, t2, zznsVar);
            if (this.zzui) {
                zzkb<T> zzkbVarZzb = this.zzus.zzb(t2);
                if (zzkbVarZzb.zzos.isEmpty()) {
                    itDescendingIterator = null;
                    entry2 = null;
                } else {
                    itDescendingIterator = zzkbVarZzb.descendingIterator();
                    entry2 = (Map.Entry) itDescendingIterator.next();
                }
            } else {
                itDescendingIterator = null;
                entry2 = null;
            }
            for (int length = this.zzud.length - 3; length >= 0; length -= 3) {
                int iZzas = zzas(length);
                int i3 = this.zzud[length];
                while (entry2 != null && this.zzus.zza(entry2) > i3) {
                    this.zzus.zza(zznsVar, entry2);
                    entry2 = itDescendingIterator.hasNext() ? (Map.Entry) itDescendingIterator.next() : null;
                }
                switch ((iZzas & 267386880) >>> 20) {
                    case 0:
                        if (zza(t2, length)) {
                            zznsVar.zza(i3, zznd.zzn(t2, iZzas & 1048575));
                        }
                        break;
                    case 1:
                        if (zza(t2, length)) {
                            zznsVar.zza(i3, zznd.zzm(t2, iZzas & 1048575));
                        }
                        break;
                    case 2:
                        if (zza(t2, length)) {
                            zznsVar.zzi(i3, zznd.zzk(t2, iZzas & 1048575));
                        }
                        break;
                    case 3:
                        if (zza(t2, length)) {
                            zznsVar.zza(i3, zznd.zzk(t2, iZzas & 1048575));
                        }
                        break;
                    case 4:
                        if (zza(t2, length)) {
                            zznsVar.zzc(i3, zznd.zzj(t2, iZzas & 1048575));
                        }
                        break;
                    case 5:
                        if (zza(t2, length)) {
                            zznsVar.zzc(i3, zznd.zzk(t2, iZzas & 1048575));
                        }
                        break;
                    case 6:
                        if (zza(t2, length)) {
                            zznsVar.zzf(i3, zznd.zzj(t2, iZzas & 1048575));
                        }
                        break;
                    case 7:
                        if (zza(t2, length)) {
                            zznsVar.zzb(i3, zznd.zzl(t2, iZzas & 1048575));
                        }
                        break;
                    case 8:
                        if (zza(t2, length)) {
                            zza(i3, zznd.zzo(t2, iZzas & 1048575), zznsVar);
                        }
                        break;
                    case 9:
                        if (zza(t2, length)) {
                            zznsVar.zza(i3, zznd.zzo(t2, iZzas & 1048575), zzap(length));
                        }
                        break;
                    case 10:
                        if (zza(t2, length)) {
                            zznsVar.zza(i3, (zzjc) zznd.zzo(t2, iZzas & 1048575));
                        }
                        break;
                    case 11:
                        if (zza(t2, length)) {
                            zznsVar.zzd(i3, zznd.zzj(t2, iZzas & 1048575));
                        }
                        break;
                    case 12:
                        if (zza(t2, length)) {
                            zznsVar.zzn(i3, zznd.zzj(t2, iZzas & 1048575));
                        }
                        break;
                    case 13:
                        if (zza(t2, length)) {
                            zznsVar.zzm(i3, zznd.zzj(t2, iZzas & 1048575));
                        }
                        break;
                    case 14:
                        if (zza(t2, length)) {
                            zznsVar.zzj(i3, zznd.zzk(t2, iZzas & 1048575));
                        }
                        break;
                    case 15:
                        if (zza(t2, length)) {
                            zznsVar.zze(i3, zznd.zzj(t2, iZzas & 1048575));
                        }
                        break;
                    case 16:
                        if (zza(t2, length)) {
                            zznsVar.zzb(i3, zznd.zzk(t2, iZzas & 1048575));
                        }
                        break;
                    case 17:
                        if (zza(t2, length)) {
                            zznsVar.zzb(i3, zznd.zzo(t2, iZzas & 1048575), zzap(length));
                        }
                        break;
                    case 18:
                        zzmh.zza(this.zzud[length], (List<Double>) zznd.zzo(t2, iZzas & 1048575), zznsVar, false);
                        break;
                    case 19:
                        zzmh.zzb(this.zzud[length], (List<Float>) zznd.zzo(t2, iZzas & 1048575), zznsVar, false);
                        break;
                    case 20:
                        zzmh.zzc(this.zzud[length], (List) zznd.zzo(t2, iZzas & 1048575), zznsVar, false);
                        break;
                    case 21:
                        zzmh.zzd(this.zzud[length], (List) zznd.zzo(t2, iZzas & 1048575), zznsVar, false);
                        break;
                    case 22:
                        zzmh.zzh(this.zzud[length], (List) zznd.zzo(t2, iZzas & 1048575), zznsVar, false);
                        break;
                    case 23:
                        zzmh.zzf(this.zzud[length], (List) zznd.zzo(t2, iZzas & 1048575), zznsVar, false);
                        break;
                    case 24:
                        zzmh.zzk(this.zzud[length], (List) zznd.zzo(t2, iZzas & 1048575), zznsVar, false);
                        break;
                    case 25:
                        zzmh.zzn(this.zzud[length], (List) zznd.zzo(t2, iZzas & 1048575), zznsVar, false);
                        break;
                    case 26:
                        zzmh.zza(this.zzud[length], (List<String>) zznd.zzo(t2, iZzas & 1048575), zznsVar);
                        break;
                    case 27:
                        zzmh.zza(this.zzud[length], (List<?>) zznd.zzo(t2, iZzas & 1048575), zznsVar, zzap(length));
                        break;
                    case Service.MONITORING_FIELD_NUMBER /* 28 */:
                        zzmh.zzb(this.zzud[length], (List) zznd.zzo(t2, iZzas & 1048575), zznsVar);
                        break;
                    case 29:
                        zzmh.zzi(this.zzud[length], (List) zznd.zzo(t2, iZzas & 1048575), zznsVar, false);
                        break;
                    case 30:
                        zzmh.zzm(this.zzud[length], (List) zznd.zzo(t2, iZzas & 1048575), zznsVar, false);
                        break;
                    case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                        zzmh.zzl(this.zzud[length], (List) zznd.zzo(t2, iZzas & 1048575), zznsVar, false);
                        break;
                    case 32:
                        zzmh.zzg(this.zzud[length], (List) zznd.zzo(t2, iZzas & 1048575), zznsVar, false);
                        break;
                    case 33:
                        zzmh.zzj(this.zzud[length], (List) zznd.zzo(t2, iZzas & 1048575), zznsVar, false);
                        break;
                    case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                        zzmh.zze(this.zzud[length], (List) zznd.zzo(t2, iZzas & 1048575), zznsVar, false);
                        break;
                    case C24020c9.f164483J /* 35 */:
                        zzmh.zza(this.zzud[length], (List<Double>) zznd.zzo(t2, iZzas & 1048575), zznsVar, true);
                        break;
                    case 36:
                        zzmh.zzb(this.zzud[length], (List<Float>) zznd.zzo(t2, iZzas & 1048575), zznsVar, true);
                        break;
                    case 37:
                        zzmh.zzc(this.zzud[length], (List) zznd.zzo(t2, iZzas & 1048575), zznsVar, true);
                        break;
                    case C24020c9.f164484K /* 38 */:
                        zzmh.zzd(this.zzud[length], (List) zznd.zzo(t2, iZzas & 1048575), zznsVar, true);
                        break;
                    case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                        zzmh.zzh(this.zzud[length], (List) zznd.zzo(t2, iZzas & 1048575), zznsVar, true);
                        break;
                    case 40:
                        zzmh.zzf(this.zzud[length], (List) zznd.zzo(t2, iZzas & 1048575), zznsVar, true);
                        break;
                    case 41:
                        zzmh.zzk(this.zzud[length], (List) zznd.zzo(t2, iZzas & 1048575), zznsVar, true);
                        break;
                    case 42:
                        zzmh.zzn(this.zzud[length], (List) zznd.zzo(t2, iZzas & 1048575), zznsVar, true);
                        break;
                    case 43:
                        zzmh.zzi(this.zzud[length], (List) zznd.zzo(t2, iZzas & 1048575), zznsVar, true);
                        break;
                    case 44:
                        zzmh.zzm(this.zzud[length], (List) zznd.zzo(t2, iZzas & 1048575), zznsVar, true);
                        break;
                    case 45:
                        zzmh.zzl(this.zzud[length], (List) zznd.zzo(t2, iZzas & 1048575), zznsVar, true);
                        break;
                    case 46:
                        zzmh.zzg(this.zzud[length], (List) zznd.zzo(t2, iZzas & 1048575), zznsVar, true);
                        break;
                    case 47:
                        zzmh.zzj(this.zzud[length], (List) zznd.zzo(t2, iZzas & 1048575), zznsVar, true);
                        break;
                    case 48:
                        zzmh.zze(this.zzud[length], (List) zznd.zzo(t2, iZzas & 1048575), zznsVar, true);
                        break;
                    case 49:
                        zzmh.zzb(this.zzud[length], (List<?>) zznd.zzo(t2, iZzas & 1048575), zznsVar, zzap(length));
                        break;
                    case 50:
                        zza(zznsVar, i3, zznd.zzo(t2, iZzas & 1048575), length);
                        break;
                    case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                        if (zza(t2, i3, length)) {
                            zznsVar.zza(i3, zze(t2, iZzas & 1048575));
                        }
                        break;
                    case IronSourceConstants.SET_USER_ID /* 52 */:
                        if (zza(t2, i3, length)) {
                            zznsVar.zza(i3, zzf(t2, iZzas & 1048575));
                        }
                        break;
                    case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                        if (zza(t2, i3, length)) {
                            zznsVar.zzi(i3, zzh(t2, iZzas & 1048575));
                        }
                        break;
                    case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                        if (zza(t2, i3, length)) {
                            zznsVar.zza(i3, zzh(t2, iZzas & 1048575));
                        }
                        break;
                    case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                        if (zza(t2, i3, length)) {
                            zznsVar.zzc(i3, zzg(t2, iZzas & 1048575));
                        }
                        break;
                    case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                        if (zza(t2, i3, length)) {
                            zznsVar.zzc(i3, zzh(t2, iZzas & 1048575));
                        }
                        break;
                    case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                        if (zza(t2, i3, length)) {
                            zznsVar.zzf(i3, zzg(t2, iZzas & 1048575));
                        }
                        break;
                    case 58:
                        if (zza(t2, i3, length)) {
                            zznsVar.zzb(i3, zzi(t2, iZzas & 1048575));
                        }
                        break;
                    case 59:
                        if (zza(t2, i3, length)) {
                            zza(i3, zznd.zzo(t2, iZzas & 1048575), zznsVar);
                        }
                        break;
                    case C13864o6.f102389f /* 60 */:
                        if (zza(t2, i3, length)) {
                            zznsVar.zza(i3, zznd.zzo(t2, iZzas & 1048575), zzap(length));
                        }
                        break;
                    case 61:
                        if (zza(t2, i3, length)) {
                            zznsVar.zza(i3, (zzjc) zznd.zzo(t2, iZzas & 1048575));
                        }
                        break;
                    case IronSourceConstants.RETRY_LIMIT /* 62 */:
                        if (zza(t2, i3, length)) {
                            zznsVar.zzd(i3, zzg(t2, iZzas & 1048575));
                        }
                        break;
                    case 63:
                        if (zza(t2, i3, length)) {
                            zznsVar.zzn(i3, zzg(t2, iZzas & 1048575));
                        }
                        break;
                    case 64:
                        if (zza(t2, i3, length)) {
                            zznsVar.zzm(i3, zzg(t2, iZzas & 1048575));
                        }
                        break;
                    case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                        if (zza(t2, i3, length)) {
                            zznsVar.zzj(i3, zzh(t2, iZzas & 1048575));
                        }
                        break;
                    case 66:
                        if (zza(t2, i3, length)) {
                            zznsVar.zze(i3, zzg(t2, iZzas & 1048575));
                        }
                        break;
                    case 67:
                        if (zza(t2, i3, length)) {
                            zznsVar.zzb(i3, zzh(t2, iZzas & 1048575));
                        }
                        break;
                    case 68:
                        if (zza(t2, i3, length)) {
                            zznsVar.zzb(i3, zznd.zzo(t2, iZzas & 1048575), zzap(length));
                        }
                        break;
                }
            }
            while (entry2 != null) {
                this.zzus.zza(zznsVar, entry2);
                entry2 = itDescendingIterator.hasNext() ? (Map.Entry) itDescendingIterator.next() : null;
            }
            return;
        }
        if (!this.zzuk) {
            zzb(t2, zznsVar);
            return;
        }
        if (this.zzui) {
            zzkb<T> zzkbVarZzb2 = this.zzus.zzb(t2);
            if (zzkbVarZzb2.zzos.isEmpty()) {
                it = null;
                entry = null;
            } else {
                it = zzkbVarZzb2.iterator();
                entry = (Map.Entry) it.next();
            }
        } else {
            it = null;
            entry = null;
        }
        int length2 = this.zzud.length;
        for (int i4 = 0; i4 < length2; i4 += 3) {
            int iZzas2 = zzas(i4);
            int i5 = this.zzud[i4];
            while (entry != null && this.zzus.zza(entry) <= i5) {
                this.zzus.zza(zznsVar, entry);
                entry = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            switch ((iZzas2 & 267386880) >>> 20) {
                case 0:
                    if (zza(t2, i4)) {
                        zznsVar.zza(i5, zznd.zzn(t2, iZzas2 & 1048575));
                    }
                    break;
                case 1:
                    if (zza(t2, i4)) {
                        zznsVar.zza(i5, zznd.zzm(t2, iZzas2 & 1048575));
                    }
                    break;
                case 2:
                    if (zza(t2, i4)) {
                        zznsVar.zzi(i5, zznd.zzk(t2, iZzas2 & 1048575));
                    }
                    break;
                case 3:
                    if (zza(t2, i4)) {
                        zznsVar.zza(i5, zznd.zzk(t2, iZzas2 & 1048575));
                    }
                    break;
                case 4:
                    if (zza(t2, i4)) {
                        zznsVar.zzc(i5, zznd.zzj(t2, iZzas2 & 1048575));
                    }
                    break;
                case 5:
                    if (zza(t2, i4)) {
                        zznsVar.zzc(i5, zznd.zzk(t2, iZzas2 & 1048575));
                    }
                    break;
                case 6:
                    if (zza(t2, i4)) {
                        zznsVar.zzf(i5, zznd.zzj(t2, iZzas2 & 1048575));
                    }
                    break;
                case 7:
                    if (zza(t2, i4)) {
                        zznsVar.zzb(i5, zznd.zzl(t2, iZzas2 & 1048575));
                    }
                    break;
                case 8:
                    if (zza(t2, i4)) {
                        zza(i5, zznd.zzo(t2, iZzas2 & 1048575), zznsVar);
                    }
                    break;
                case 9:
                    if (zza(t2, i4)) {
                        zznsVar.zza(i5, zznd.zzo(t2, iZzas2 & 1048575), zzap(i4));
                    }
                    break;
                case 10:
                    if (zza(t2, i4)) {
                        zznsVar.zza(i5, (zzjc) zznd.zzo(t2, iZzas2 & 1048575));
                    }
                    break;
                case 11:
                    if (zza(t2, i4)) {
                        zznsVar.zzd(i5, zznd.zzj(t2, iZzas2 & 1048575));
                    }
                    break;
                case 12:
                    if (zza(t2, i4)) {
                        zznsVar.zzn(i5, zznd.zzj(t2, iZzas2 & 1048575));
                    }
                    break;
                case 13:
                    if (zza(t2, i4)) {
                        zznsVar.zzm(i5, zznd.zzj(t2, iZzas2 & 1048575));
                    }
                    break;
                case 14:
                    if (zza(t2, i4)) {
                        zznsVar.zzj(i5, zznd.zzk(t2, iZzas2 & 1048575));
                    }
                    break;
                case 15:
                    if (zza(t2, i4)) {
                        zznsVar.zze(i5, zznd.zzj(t2, iZzas2 & 1048575));
                    }
                    break;
                case 16:
                    if (zza(t2, i4)) {
                        zznsVar.zzb(i5, zznd.zzk(t2, iZzas2 & 1048575));
                    }
                    break;
                case 17:
                    if (zza(t2, i4)) {
                        zznsVar.zzb(i5, zznd.zzo(t2, iZzas2 & 1048575), zzap(i4));
                    }
                    break;
                case 18:
                    zzmh.zza(this.zzud[i4], (List<Double>) zznd.zzo(t2, iZzas2 & 1048575), zznsVar, false);
                    break;
                case 19:
                    zzmh.zzb(this.zzud[i4], (List<Float>) zznd.zzo(t2, iZzas2 & 1048575), zznsVar, false);
                    break;
                case 20:
                    zzmh.zzc(this.zzud[i4], (List) zznd.zzo(t2, iZzas2 & 1048575), zznsVar, false);
                    break;
                case 21:
                    zzmh.zzd(this.zzud[i4], (List) zznd.zzo(t2, iZzas2 & 1048575), zznsVar, false);
                    break;
                case 22:
                    zzmh.zzh(this.zzud[i4], (List) zznd.zzo(t2, iZzas2 & 1048575), zznsVar, false);
                    break;
                case 23:
                    zzmh.zzf(this.zzud[i4], (List) zznd.zzo(t2, iZzas2 & 1048575), zznsVar, false);
                    break;
                case 24:
                    zzmh.zzk(this.zzud[i4], (List) zznd.zzo(t2, iZzas2 & 1048575), zznsVar, false);
                    break;
                case 25:
                    zzmh.zzn(this.zzud[i4], (List) zznd.zzo(t2, iZzas2 & 1048575), zznsVar, false);
                    break;
                case 26:
                    zzmh.zza(this.zzud[i4], (List<String>) zznd.zzo(t2, iZzas2 & 1048575), zznsVar);
                    break;
                case 27:
                    zzmh.zza(this.zzud[i4], (List<?>) zznd.zzo(t2, iZzas2 & 1048575), zznsVar, zzap(i4));
                    break;
                case Service.MONITORING_FIELD_NUMBER /* 28 */:
                    zzmh.zzb(this.zzud[i4], (List) zznd.zzo(t2, iZzas2 & 1048575), zznsVar);
                    break;
                case 29:
                    zzmh.zzi(this.zzud[i4], (List) zznd.zzo(t2, iZzas2 & 1048575), zznsVar, false);
                    break;
                case 30:
                    zzmh.zzm(this.zzud[i4], (List) zznd.zzo(t2, iZzas2 & 1048575), zznsVar, false);
                    break;
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                    zzmh.zzl(this.zzud[i4], (List) zznd.zzo(t2, iZzas2 & 1048575), zznsVar, false);
                    break;
                case 32:
                    zzmh.zzg(this.zzud[i4], (List) zznd.zzo(t2, iZzas2 & 1048575), zznsVar, false);
                    break;
                case 33:
                    zzmh.zzj(this.zzud[i4], (List) zznd.zzo(t2, iZzas2 & 1048575), zznsVar, false);
                    break;
                case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                    zzmh.zze(this.zzud[i4], (List) zznd.zzo(t2, iZzas2 & 1048575), zznsVar, false);
                    break;
                case C24020c9.f164483J /* 35 */:
                    zzmh.zza(this.zzud[i4], (List<Double>) zznd.zzo(t2, iZzas2 & 1048575), zznsVar, true);
                    break;
                case 36:
                    zzmh.zzb(this.zzud[i4], (List<Float>) zznd.zzo(t2, iZzas2 & 1048575), zznsVar, true);
                    break;
                case 37:
                    zzmh.zzc(this.zzud[i4], (List) zznd.zzo(t2, iZzas2 & 1048575), zznsVar, true);
                    break;
                case C24020c9.f164484K /* 38 */:
                    zzmh.zzd(this.zzud[i4], (List) zznd.zzo(t2, iZzas2 & 1048575), zznsVar, true);
                    break;
                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                    zzmh.zzh(this.zzud[i4], (List) zznd.zzo(t2, iZzas2 & 1048575), zznsVar, true);
                    break;
                case 40:
                    zzmh.zzf(this.zzud[i4], (List) zznd.zzo(t2, iZzas2 & 1048575), zznsVar, true);
                    break;
                case 41:
                    zzmh.zzk(this.zzud[i4], (List) zznd.zzo(t2, iZzas2 & 1048575), zznsVar, true);
                    break;
                case 42:
                    zzmh.zzn(this.zzud[i4], (List) zznd.zzo(t2, iZzas2 & 1048575), zznsVar, true);
                    break;
                case 43:
                    zzmh.zzi(this.zzud[i4], (List) zznd.zzo(t2, iZzas2 & 1048575), zznsVar, true);
                    break;
                case 44:
                    zzmh.zzm(this.zzud[i4], (List) zznd.zzo(t2, iZzas2 & 1048575), zznsVar, true);
                    break;
                case 45:
                    zzmh.zzl(this.zzud[i4], (List) zznd.zzo(t2, iZzas2 & 1048575), zznsVar, true);
                    break;
                case 46:
                    zzmh.zzg(this.zzud[i4], (List) zznd.zzo(t2, iZzas2 & 1048575), zznsVar, true);
                    break;
                case 47:
                    zzmh.zzj(this.zzud[i4], (List) zznd.zzo(t2, iZzas2 & 1048575), zznsVar, true);
                    break;
                case 48:
                    zzmh.zze(this.zzud[i4], (List) zznd.zzo(t2, iZzas2 & 1048575), zznsVar, true);
                    break;
                case 49:
                    zzmh.zzb(this.zzud[i4], (List<?>) zznd.zzo(t2, iZzas2 & 1048575), zznsVar, zzap(i4));
                    break;
                case 50:
                    zza(zznsVar, i5, zznd.zzo(t2, iZzas2 & 1048575), i4);
                    break;
                case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                    if (zza(t2, i5, i4)) {
                        zznsVar.zza(i5, zze(t2, iZzas2 & 1048575));
                    }
                    break;
                case IronSourceConstants.SET_USER_ID /* 52 */:
                    if (zza(t2, i5, i4)) {
                        zznsVar.zza(i5, zzf(t2, iZzas2 & 1048575));
                    }
                    break;
                case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                    if (zza(t2, i5, i4)) {
                        zznsVar.zzi(i5, zzh(t2, iZzas2 & 1048575));
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                    if (zza(t2, i5, i4)) {
                        zznsVar.zza(i5, zzh(t2, iZzas2 & 1048575));
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                    if (zza(t2, i5, i4)) {
                        zznsVar.zzc(i5, zzg(t2, iZzas2 & 1048575));
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                    if (zza(t2, i5, i4)) {
                        zznsVar.zzc(i5, zzh(t2, iZzas2 & 1048575));
                    }
                    break;
                case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                    if (zza(t2, i5, i4)) {
                        zznsVar.zzf(i5, zzg(t2, iZzas2 & 1048575));
                    }
                    break;
                case 58:
                    if (zza(t2, i5, i4)) {
                        zznsVar.zzb(i5, zzi(t2, iZzas2 & 1048575));
                    }
                    break;
                case 59:
                    if (zza(t2, i5, i4)) {
                        zza(i5, zznd.zzo(t2, iZzas2 & 1048575), zznsVar);
                    }
                    break;
                case C13864o6.f102389f /* 60 */:
                    if (zza(t2, i5, i4)) {
                        zznsVar.zza(i5, zznd.zzo(t2, iZzas2 & 1048575), zzap(i4));
                    }
                    break;
                case 61:
                    if (zza(t2, i5, i4)) {
                        zznsVar.zza(i5, (zzjc) zznd.zzo(t2, iZzas2 & 1048575));
                    }
                    break;
                case IronSourceConstants.RETRY_LIMIT /* 62 */:
                    if (zza(t2, i5, i4)) {
                        zznsVar.zzd(i5, zzg(t2, iZzas2 & 1048575));
                    }
                    break;
                case 63:
                    if (zza(t2, i5, i4)) {
                        zznsVar.zzn(i5, zzg(t2, iZzas2 & 1048575));
                    }
                    break;
                case 64:
                    if (zza(t2, i5, i4)) {
                        zznsVar.zzm(i5, zzg(t2, iZzas2 & 1048575));
                    }
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (zza(t2, i5, i4)) {
                        zznsVar.zzj(i5, zzh(t2, iZzas2 & 1048575));
                    }
                    break;
                case 66:
                    if (zza(t2, i5, i4)) {
                        zznsVar.zze(i5, zzg(t2, iZzas2 & 1048575));
                    }
                    break;
                case 67:
                    if (zza(t2, i5, i4)) {
                        zznsVar.zzb(i5, zzh(t2, iZzas2 & 1048575));
                    }
                    break;
                case 68:
                    if (zza(t2, i5, i4)) {
                        zznsVar.zzb(i5, zznd.zzo(t2, iZzas2 & 1048575), zzap(i4));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.zzus.zza(zznsVar, entry);
            entry = it.hasNext() ? (Map.Entry) it.next() : null;
        }
        zza(this.zzur, t2, zznsVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:21:0x0065  */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x0222, code lost:
    
        if (r0 == r15) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0241, code lost:
    
        if (r0 == r15) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01e1, code lost:
    
        if (r0 == r15) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01e3, code lost:
    
        r2 = r0;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:20:0x0062. Please report as an issue. */
    @Override // com.google.android.gms.internal.drive.zzmf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zza(T t2, byte[] bArr, int i3, int i4, zziz zzizVar) throws IOException {
        int i5;
        int iZza;
        int i6;
        int i7;
        int i8;
        int iZzb;
        zzlu<T> zzluVar = this;
        T t3 = t2;
        byte[] bArr2 = bArr;
        int i9 = i4;
        zziz zzizVar2 = zzizVar;
        if (!zzluVar.zzuk) {
            zza(t2, bArr, i3, i4, 0, zzizVar);
            return;
        }
        Unsafe unsafe = zzuc;
        int i10 = -1;
        int iZza2 = i3;
        int i11 = -1;
        int i12 = 0;
        while (iZza2 < i9) {
            int i13 = iZza2 + 1;
            byte b3 = bArr2[iZza2];
            if (b3 < 0) {
                iZza = zziy.zza(b3, bArr2, i13, zzizVar2);
                i5 = zzizVar2.zznk;
            } else {
                i5 = b3;
                iZza = i13;
            }
            int i14 = i5 >>> 3;
            int i15 = i5 & 7;
            int iZzp = i14 > i11 ? zzluVar.zzp(i14, i12 / 3) : zzluVar.zzau(i14);
            if (iZzp == i10) {
                i14 = i14;
                i7 = iZza;
                unsafe = unsafe;
                i6 = 0;
            } else {
                int i16 = zzluVar.zzud[iZzp + 1];
                int i17 = (267386880 & i16) >>> 20;
                long j3 = 1048575 & i16;
                if (i17 <= 17) {
                    switch (i17) {
                        case 0:
                            i8 = iZzp;
                            if (i15 == 1) {
                                zznd.zza(t3, j3, zziy.zzc(bArr2, iZza));
                                iZza2 = iZza + 8;
                                i11 = i14;
                                i12 = i8;
                            }
                            i6 = i8;
                            i7 = iZza;
                            break;
                        case 1:
                            i8 = iZzp;
                            if (i15 == 5) {
                                zznd.zza((Object) t3, j3, zziy.zzd(bArr2, iZza));
                                iZza2 = iZza + 4;
                                i11 = i14;
                                i12 = i8;
                            }
                            i6 = i8;
                            i7 = iZza;
                            break;
                        case 2:
                        case 3:
                            i8 = iZzp;
                            if (i15 == 0) {
                                iZzb = zziy.zzb(bArr2, iZza, zzizVar2);
                                unsafe.putLong(t2, j3, zzizVar2.zznl);
                                iZza2 = iZzb;
                                i11 = i14;
                                i12 = i8;
                            }
                            i6 = i8;
                            i7 = iZza;
                            break;
                        case 4:
                        case 11:
                            i8 = iZzp;
                            if (i15 == 0) {
                                iZza2 = zziy.zza(bArr2, iZza, zzizVar2);
                                unsafe.putInt(t3, j3, zzizVar2.zznk);
                                i11 = i14;
                                i12 = i8;
                            }
                            i6 = i8;
                            i7 = iZza;
                            break;
                        case 5:
                        case 14:
                            if (i15 == 1) {
                                i8 = iZzp;
                                unsafe.putLong(t2, j3, zziy.zzb(bArr2, iZza));
                                iZza2 = iZza + 8;
                                i11 = i14;
                                i12 = i8;
                            }
                            i6 = iZzp;
                            i7 = iZza;
                            break;
                        case 6:
                        case 13:
                            if (i15 == 5) {
                                unsafe.putInt(t3, j3, zziy.zza(bArr2, iZza));
                                iZza2 = iZza + 4;
                                i12 = iZzp;
                                i11 = i14;
                            }
                            i6 = iZzp;
                            i7 = iZza;
                            break;
                        case 7:
                            if (i15 == 0) {
                                int iZzb2 = zziy.zzb(bArr2, iZza, zzizVar2);
                                zznd.zza(t3, j3, zzizVar2.zznl != 0);
                                iZza2 = iZzb2;
                                i12 = iZzp;
                                i11 = i14;
                            }
                            i6 = iZzp;
                            i7 = iZza;
                            break;
                        case 8:
                            if (i15 == 2) {
                                iZza2 = (536870912 & i16) == 0 ? zziy.zzc(bArr2, iZza, zzizVar2) : zziy.zzd(bArr2, iZza, zzizVar2);
                                unsafe.putObject(t3, j3, zzizVar2.zznm);
                                i12 = iZzp;
                                i11 = i14;
                            }
                            i6 = iZzp;
                            i7 = iZza;
                            break;
                        case 9:
                            if (i15 == 2) {
                                iZza2 = zziy.zza(zzluVar.zzap(iZzp), bArr2, iZza, i9, zzizVar2);
                                Object object = unsafe.getObject(t3, j3);
                                if (object == null) {
                                    unsafe.putObject(t3, j3, zzizVar2.zznm);
                                } else {
                                    unsafe.putObject(t3, j3, zzkm.zza(object, zzizVar2.zznm));
                                }
                                i12 = iZzp;
                                i11 = i14;
                            }
                            i6 = iZzp;
                            i7 = iZza;
                            break;
                        case 10:
                            if (i15 == 2) {
                                iZza2 = zziy.zze(bArr2, iZza, zzizVar2);
                                unsafe.putObject(t3, j3, zzizVar2.zznm);
                                i12 = iZzp;
                                i11 = i14;
                            }
                            i6 = iZzp;
                            i7 = iZza;
                            break;
                        case 12:
                            i8 = iZzp;
                            if (i15 == 0) {
                                iZza2 = zziy.zza(bArr2, iZza, zzizVar2);
                                unsafe.putInt(t3, j3, zzizVar2.zznk);
                                i11 = i14;
                                i12 = i8;
                            }
                            i6 = i8;
                            i7 = iZza;
                            break;
                        case 15:
                            i8 = iZzp;
                            if (i15 == 0) {
                                iZza2 = zziy.zza(bArr2, iZza, zzizVar2);
                                unsafe.putInt(t3, j3, zzjo.zzw(zzizVar2.zznk));
                                i11 = i14;
                                i12 = i8;
                            }
                            i6 = i8;
                            i7 = iZza;
                            break;
                        case 16:
                            if (i15 == 0) {
                                iZzb = zziy.zzb(bArr2, iZza, zzizVar2);
                                i8 = iZzp;
                                unsafe.putLong(t2, j3, zzjo.zzk(zzizVar2.zznl));
                                iZza2 = iZzb;
                                i11 = i14;
                                i12 = i8;
                            }
                            i6 = iZzp;
                            i7 = iZza;
                            break;
                        default:
                            i6 = iZzp;
                            i7 = iZza;
                            break;
                    }
                } else if (i17 != 27) {
                    i6 = iZzp;
                    if (i17 <= 49) {
                        i14 = i14;
                        int i18 = iZza;
                        unsafe = unsafe;
                        iZza2 = zza(t2, bArr, iZza, i4, i5, i14, i15, i6, i16, i17, j3, zzizVar);
                    } else {
                        i14 = i14;
                        iZza = iZza;
                        unsafe = unsafe;
                        if (i17 != 50) {
                            iZza2 = zza(t2, bArr, iZza, i4, i5, i14, i15, i16, i17, j3, i6, zzizVar);
                        } else if (i15 == 2) {
                            iZza2 = zza(t2, bArr, iZza, i4, i6, j3, zzizVar);
                        } else {
                            i7 = iZza;
                        }
                    }
                    zzluVar = this;
                    t3 = t2;
                    bArr2 = bArr;
                    i9 = i4;
                    zzizVar2 = zzizVar;
                    unsafe = unsafe;
                    i12 = i6;
                    i11 = i14;
                } else if (i15 == 2) {
                    zzkp zzkpVarZzr = (zzkp) unsafe.getObject(t3, j3);
                    if (!zzkpVarZzr.zzbo()) {
                        int size = zzkpVarZzr.size();
                        zzkpVarZzr = zzkpVarZzr.zzr(size == 0 ? 10 : size << 1);
                        unsafe.putObject(t3, j3, zzkpVarZzr);
                    }
                    iZza2 = zziy.zza(zzluVar.zzap(iZzp), i5, bArr, iZza, i4, zzkpVarZzr, zzizVar);
                    i11 = i14;
                    i12 = iZzp;
                } else {
                    i6 = iZzp;
                    i7 = iZza;
                }
                i10 = -1;
            }
            iZza2 = zziy.zza(i5, bArr, i7, i4, zzo(t2), zzizVar);
            zzluVar = this;
            t3 = t2;
            bArr2 = bArr;
            i9 = i4;
            zzizVar2 = zzizVar;
            unsafe = unsafe;
            i12 = i6;
            i11 = i14;
            i10 = -1;
        }
        if (iZza2 != i9) {
            throw zzkq.zzdm();
        }
    }

    @Override // com.google.android.gms.internal.drive.zzmf
    public final void zzc(T t2, T t3) {
        t3.getClass();
        for (int i3 = 0; i3 < this.zzud.length; i3 += 3) {
            int iZzas = zzas(i3);
            long j3 = 1048575 & iZzas;
            int i4 = this.zzud[i3];
            switch ((iZzas & 267386880) >>> 20) {
                case 0:
                    if (zza(t3, i3)) {
                        zznd.zza(t2, j3, zznd.zzn(t3, j3));
                        zzb(t2, i3);
                    }
                    break;
                case 1:
                    if (zza(t3, i3)) {
                        zznd.zza((Object) t2, j3, zznd.zzm(t3, j3));
                        zzb(t2, i3);
                    }
                    break;
                case 2:
                    if (zza(t3, i3)) {
                        zznd.zza((Object) t2, j3, zznd.zzk(t3, j3));
                        zzb(t2, i3);
                    }
                    break;
                case 3:
                    if (zza(t3, i3)) {
                        zznd.zza((Object) t2, j3, zznd.zzk(t3, j3));
                        zzb(t2, i3);
                    }
                    break;
                case 4:
                    if (zza(t3, i3)) {
                        zznd.zza((Object) t2, j3, zznd.zzj(t3, j3));
                        zzb(t2, i3);
                    }
                    break;
                case 5:
                    if (zza(t3, i3)) {
                        zznd.zza((Object) t2, j3, zznd.zzk(t3, j3));
                        zzb(t2, i3);
                    }
                    break;
                case 6:
                    if (zza(t3, i3)) {
                        zznd.zza((Object) t2, j3, zznd.zzj(t3, j3));
                        zzb(t2, i3);
                    }
                    break;
                case 7:
                    if (zza(t3, i3)) {
                        zznd.zza(t2, j3, zznd.zzl(t3, j3));
                        zzb(t2, i3);
                    }
                    break;
                case 8:
                    if (zza(t3, i3)) {
                        zznd.zza(t2, j3, zznd.zzo(t3, j3));
                        zzb(t2, i3);
                    }
                    break;
                case 9:
                    zza(t2, t3, i3);
                    break;
                case 10:
                    if (zza(t3, i3)) {
                        zznd.zza(t2, j3, zznd.zzo(t3, j3));
                        zzb(t2, i3);
                    }
                    break;
                case 11:
                    if (zza(t3, i3)) {
                        zznd.zza((Object) t2, j3, zznd.zzj(t3, j3));
                        zzb(t2, i3);
                    }
                    break;
                case 12:
                    if (zza(t3, i3)) {
                        zznd.zza((Object) t2, j3, zznd.zzj(t3, j3));
                        zzb(t2, i3);
                    }
                    break;
                case 13:
                    if (zza(t3, i3)) {
                        zznd.zza((Object) t2, j3, zznd.zzj(t3, j3));
                        zzb(t2, i3);
                    }
                    break;
                case 14:
                    if (zza(t3, i3)) {
                        zznd.zza((Object) t2, j3, zznd.zzk(t3, j3));
                        zzb(t2, i3);
                    }
                    break;
                case 15:
                    if (zza(t3, i3)) {
                        zznd.zza((Object) t2, j3, zznd.zzj(t3, j3));
                        zzb(t2, i3);
                    }
                    break;
                case 16:
                    if (zza(t3, i3)) {
                        zznd.zza((Object) t2, j3, zznd.zzk(t3, j3));
                        zzb(t2, i3);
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
                    this.zzuq.zza(t2, t3, j3);
                    break;
                case 50:
                    zzmh.zza(this.zzut, t2, t3, j3);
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
                    if (zza(t3, i4, i3)) {
                        zznd.zza(t2, j3, zznd.zzo(t3, j3));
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
                    if (zza(t3, i4, i3)) {
                        zznd.zza(t2, j3, zznd.zzo(t3, j3));
                        zzb(t2, i4, i3);
                    }
                    break;
                case 68:
                    zzb(t2, t3, i3);
                    break;
            }
        }
        if (this.zzuk) {
            return;
        }
        zzmh.zza(this.zzur, t2, t3);
        if (this.zzui) {
            zzmh.zza(this.zzus, t2, t3);
        }
    }

    @Override // com.google.android.gms.internal.drive.zzmf
    public final void zzd(T t2) {
        int i3;
        int i4 = this.zzun;
        while (true) {
            i3 = this.zzuo;
            if (i4 >= i3) {
                break;
            }
            long jZzas = zzas(this.zzum[i4]) & 1048575;
            Object objZzo = zznd.zzo(t2, jZzas);
            if (objZzo != null) {
                zznd.zza(t2, jZzas, this.zzut.zzk(objZzo));
            }
            i4++;
        }
        int length = this.zzum.length;
        while (i3 < length) {
            this.zzuq.zza(t2, this.zzum[i3]);
            i3++;
        }
        this.zzur.zzd(t2);
        if (this.zzui) {
            this.zzus.zzd(t2);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:262:0x0569 A[PHI: r5
      0x0569: PHI (r5v4 int) = 
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v16 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v1 int)
      (r5v17 int)
      (r5v1 int)
     binds: [B:256:0x0550, B:459:0x09bc, B:453:0x09a0, B:450:0x098e, B:447:0x097e, B:444:0x0970, B:441:0x0962, B:438:0x0957, B:435:0x094b, B:432:0x093d, B:429:0x092f, B:426:0x091b, B:402:0x082a, B:396:0x080c, B:390:0x07ee, B:384:0x07d0, B:378:0x07b2, B:372:0x0794, B:366:0x0776, B:360:0x0758, B:354:0x073a, B:348:0x071d, B:342:0x0700, B:336:0x06e3, B:330:0x06c6, B:323:0x06a6, B:318:0x0672, B:315:0x0665, B:312:0x0655, B:309:0x0645, B:306:0x0635, B:303:0x0627, B:300:0x061b, B:297:0x060f, B:291:0x05f1, B:288:0x05dd, B:285:0x05cc, B:282:0x05bd, B:279:0x05ae, B:277:0x05a8, B:275:0x05a1, B:272:0x0594, B:269:0x0585, B:266:0x0576, B:261:0x0568, B:259:0x0558] A[DONT_GENERATE, DONT_INLINE]] */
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
    @Override // com.google.android.gms.internal.drive.zzmf
    public final int zzn(T t2) {
        int i3;
        int i4;
        long j3;
        int iZzd;
        int iZzc;
        int iZzk;
        int iZzv;
        int iZzi;
        int iZzab;
        int iZzad;
        int iZzb;
        int iZzi2;
        int iZzab2;
        int iZzad2;
        int i5 = 267386880;
        int i6 = 1;
        if (!this.zzuk) {
            Unsafe unsafe = zzuc;
            int i7 = -1;
            int i8 = 0;
            int iZzb2 = 0;
            int i9 = 0;
            while (i8 < this.zzud.length) {
                int iZzas = zzas(i8);
                int[] iArr = this.zzud;
                int i10 = iArr[i8];
                int i11 = (iZzas & 267386880) >>> 20;
                if (i11 <= 17) {
                    int i12 = iArr[i8 + 2];
                    int i13 = i12 & 1048575;
                    i4 = i6 << (i12 >>> 20);
                    if (i13 != i7) {
                        i9 = unsafe.getInt(t2, i13);
                        i7 = i13;
                    }
                    i3 = i12;
                } else {
                    i3 = (!this.zzul || i11 < zzke.zzqh.m74686id() || i11 > zzke.zzqu.m74686id()) ? 0 : this.zzud[i8 + 2] & 1048575;
                    i4 = 0;
                }
                long j4 = iZzas & 1048575;
                switch (i11) {
                    case 0:
                        j3 = 0;
                        if ((i9 & i4) != 0) {
                            iZzb2 += zzjr.zzb(i10, 0.0d);
                        }
                        break;
                    case 1:
                        j3 = 0;
                        if ((i9 & i4) != 0) {
                            iZzb2 += zzjr.zzb(i10, 0.0f);
                        }
                        break;
                    case 2:
                        j3 = 0;
                        if ((i9 & i4) != 0) {
                            iZzd = zzjr.zzd(i10, unsafe.getLong(t2, j4));
                            iZzb2 += iZzd;
                        }
                        break;
                    case 3:
                        j3 = 0;
                        if ((i9 & i4) != 0) {
                            iZzd = zzjr.zze(i10, unsafe.getLong(t2, j4));
                            iZzb2 += iZzd;
                        }
                        break;
                    case 4:
                        j3 = 0;
                        if ((i9 & i4) != 0) {
                            iZzd = zzjr.zzg(i10, unsafe.getInt(t2, j4));
                            iZzb2 += iZzd;
                        }
                        break;
                    case 5:
                        j3 = 0;
                        if ((i9 & i4) != 0) {
                            iZzd = zzjr.zzg(i10, 0L);
                            iZzb2 += iZzd;
                        }
                        break;
                    case 6:
                        if ((i9 & i4) != 0) {
                            iZzb2 += zzjr.zzj(i10, 0);
                        }
                        j3 = 0;
                        break;
                    case 7:
                        if ((i9 & i4) != 0) {
                            iZzb2 += zzjr.zzc(i10, true);
                        }
                        j3 = 0;
                        break;
                    case 8:
                        if ((i9 & i4) != 0) {
                            Object object = unsafe.getObject(t2, j4);
                            iZzc = object instanceof zzjc ? zzjr.zzc(i10, (zzjc) object) : zzjr.zzb(i10, (String) object);
                            iZzb2 += iZzc;
                        }
                        j3 = 0;
                        break;
                    case 9:
                        if ((i9 & i4) != 0) {
                            iZzc = zzmh.zzc(i10, unsafe.getObject(t2, j4), zzap(i8));
                            iZzb2 += iZzc;
                        }
                        j3 = 0;
                        break;
                    case 10:
                        if ((i9 & i4) != 0) {
                            iZzc = zzjr.zzc(i10, (zzjc) unsafe.getObject(t2, j4));
                            iZzb2 += iZzc;
                        }
                        j3 = 0;
                        break;
                    case 11:
                        if ((i9 & i4) != 0) {
                            iZzc = zzjr.zzh(i10, unsafe.getInt(t2, j4));
                            iZzb2 += iZzc;
                        }
                        j3 = 0;
                        break;
                    case 12:
                        if ((i9 & i4) != 0) {
                            iZzc = zzjr.zzl(i10, unsafe.getInt(t2, j4));
                            iZzb2 += iZzc;
                        }
                        j3 = 0;
                        break;
                    case 13:
                        if ((i9 & i4) != 0) {
                            iZzk = zzjr.zzk(i10, 0);
                            iZzb2 += iZzk;
                        }
                        j3 = 0;
                        break;
                    case 14:
                        if ((i9 & i4) != 0) {
                            iZzc = zzjr.zzh(i10, 0L);
                            iZzb2 += iZzc;
                        }
                        j3 = 0;
                        break;
                    case 15:
                        if ((i9 & i4) != 0) {
                            iZzc = zzjr.zzi(i10, unsafe.getInt(t2, j4));
                            iZzb2 += iZzc;
                        }
                        j3 = 0;
                        break;
                    case 16:
                        if ((i9 & i4) != 0) {
                            iZzc = zzjr.zzf(i10, unsafe.getLong(t2, j4));
                            iZzb2 += iZzc;
                        }
                        j3 = 0;
                        break;
                    case 17:
                        if ((i9 & i4) != 0) {
                            iZzc = zzjr.zzc(i10, (zzlq) unsafe.getObject(t2, j4), zzap(i8));
                            iZzb2 += iZzc;
                        }
                        j3 = 0;
                        break;
                    case 18:
                        iZzc = zzmh.zzw(i10, (List) unsafe.getObject(t2, j4), false);
                        iZzb2 += iZzc;
                        j3 = 0;
                        break;
                    case 19:
                        iZzv = zzmh.zzv(i10, (List) unsafe.getObject(t2, j4), false);
                        iZzb2 += iZzv;
                        j3 = 0;
                        break;
                    case 20:
                        iZzv = zzmh.zzo(i10, (List) unsafe.getObject(t2, j4), false);
                        iZzb2 += iZzv;
                        j3 = 0;
                        break;
                    case 21:
                        iZzv = zzmh.zzp(i10, (List) unsafe.getObject(t2, j4), false);
                        iZzb2 += iZzv;
                        j3 = 0;
                        break;
                    case 22:
                        iZzv = zzmh.zzs(i10, (List) unsafe.getObject(t2, j4), false);
                        iZzb2 += iZzv;
                        j3 = 0;
                        break;
                    case 23:
                        iZzv = zzmh.zzw(i10, (List) unsafe.getObject(t2, j4), false);
                        iZzb2 += iZzv;
                        j3 = 0;
                        break;
                    case 24:
                        iZzv = zzmh.zzv(i10, (List) unsafe.getObject(t2, j4), false);
                        iZzb2 += iZzv;
                        j3 = 0;
                        break;
                    case 25:
                        iZzv = zzmh.zzx(i10, (List) unsafe.getObject(t2, j4), false);
                        iZzb2 += iZzv;
                        j3 = 0;
                        break;
                    case 26:
                        iZzc = zzmh.zzc(i10, (List) unsafe.getObject(t2, j4));
                        iZzb2 += iZzc;
                        j3 = 0;
                        break;
                    case 27:
                        iZzc = zzmh.zzc(i10, (List<?>) unsafe.getObject(t2, j4), zzap(i8));
                        iZzb2 += iZzc;
                        j3 = 0;
                        break;
                    case Service.MONITORING_FIELD_NUMBER /* 28 */:
                        iZzc = zzmh.zzd(i10, (List<zzjc>) unsafe.getObject(t2, j4));
                        iZzb2 += iZzc;
                        j3 = 0;
                        break;
                    case 29:
                        iZzc = zzmh.zzt(i10, (List) unsafe.getObject(t2, j4), false);
                        iZzb2 += iZzc;
                        j3 = 0;
                        break;
                    case 30:
                        iZzv = zzmh.zzr(i10, (List) unsafe.getObject(t2, j4), false);
                        iZzb2 += iZzv;
                        j3 = 0;
                        break;
                    case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                        iZzv = zzmh.zzv(i10, (List) unsafe.getObject(t2, j4), false);
                        iZzb2 += iZzv;
                        j3 = 0;
                        break;
                    case 32:
                        iZzv = zzmh.zzw(i10, (List) unsafe.getObject(t2, j4), false);
                        iZzb2 += iZzv;
                        j3 = 0;
                        break;
                    case 33:
                        iZzv = zzmh.zzu(i10, (List) unsafe.getObject(t2, j4), false);
                        iZzb2 += iZzv;
                        j3 = 0;
                        break;
                    case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                        iZzv = zzmh.zzq(i10, (List) unsafe.getObject(t2, j4), false);
                        iZzb2 += iZzv;
                        j3 = 0;
                        break;
                    case C24020c9.f164483J /* 35 */:
                        iZzi = zzmh.zzi((List) unsafe.getObject(t2, j4));
                        if (iZzi > 0) {
                            if (this.zzul) {
                                unsafe.putInt(t2, i3, iZzi);
                            }
                            iZzab = zzjr.zzab(i10);
                            iZzad = zzjr.zzad(iZzi);
                            iZzk = iZzab + iZzad + iZzi;
                            iZzb2 += iZzk;
                        }
                        j3 = 0;
                        break;
                    case 36:
                        iZzi = zzmh.zzh((List) unsafe.getObject(t2, j4));
                        if (iZzi > 0) {
                            if (this.zzul) {
                                unsafe.putInt(t2, i3, iZzi);
                            }
                            iZzab = zzjr.zzab(i10);
                            iZzad = zzjr.zzad(iZzi);
                            iZzk = iZzab + iZzad + iZzi;
                            iZzb2 += iZzk;
                        }
                        j3 = 0;
                        break;
                    case 37:
                        iZzi = zzmh.zza((List) unsafe.getObject(t2, j4));
                        if (iZzi > 0) {
                            if (this.zzul) {
                                unsafe.putInt(t2, i3, iZzi);
                            }
                            iZzab = zzjr.zzab(i10);
                            iZzad = zzjr.zzad(iZzi);
                            iZzk = iZzab + iZzad + iZzi;
                            iZzb2 += iZzk;
                        }
                        j3 = 0;
                        break;
                    case C24020c9.f164484K /* 38 */:
                        iZzi = zzmh.zzb((List) unsafe.getObject(t2, j4));
                        if (iZzi > 0) {
                            if (this.zzul) {
                                unsafe.putInt(t2, i3, iZzi);
                            }
                            iZzab = zzjr.zzab(i10);
                            iZzad = zzjr.zzad(iZzi);
                            iZzk = iZzab + iZzad + iZzi;
                            iZzb2 += iZzk;
                        }
                        j3 = 0;
                        break;
                    case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                        iZzi = zzmh.zze((List) unsafe.getObject(t2, j4));
                        if (iZzi > 0) {
                            if (this.zzul) {
                                unsafe.putInt(t2, i3, iZzi);
                            }
                            iZzab = zzjr.zzab(i10);
                            iZzad = zzjr.zzad(iZzi);
                            iZzk = iZzab + iZzad + iZzi;
                            iZzb2 += iZzk;
                        }
                        j3 = 0;
                        break;
                    case 40:
                        iZzi = zzmh.zzi((List) unsafe.getObject(t2, j4));
                        if (iZzi > 0) {
                            if (this.zzul) {
                                unsafe.putInt(t2, i3, iZzi);
                            }
                            iZzab = zzjr.zzab(i10);
                            iZzad = zzjr.zzad(iZzi);
                            iZzk = iZzab + iZzad + iZzi;
                            iZzb2 += iZzk;
                        }
                        j3 = 0;
                        break;
                    case 41:
                        iZzi = zzmh.zzh((List) unsafe.getObject(t2, j4));
                        if (iZzi > 0) {
                            if (this.zzul) {
                                unsafe.putInt(t2, i3, iZzi);
                            }
                            iZzab = zzjr.zzab(i10);
                            iZzad = zzjr.zzad(iZzi);
                            iZzk = iZzab + iZzad + iZzi;
                            iZzb2 += iZzk;
                        }
                        j3 = 0;
                        break;
                    case 42:
                        iZzi = zzmh.zzj((List) unsafe.getObject(t2, j4));
                        if (iZzi > 0) {
                            if (this.zzul) {
                                unsafe.putInt(t2, i3, iZzi);
                            }
                            iZzab = zzjr.zzab(i10);
                            iZzad = zzjr.zzad(iZzi);
                            iZzk = iZzab + iZzad + iZzi;
                            iZzb2 += iZzk;
                        }
                        j3 = 0;
                        break;
                    case 43:
                        iZzi = zzmh.zzf((List<Integer>) unsafe.getObject(t2, j4));
                        if (iZzi > 0) {
                            if (this.zzul) {
                                unsafe.putInt(t2, i3, iZzi);
                            }
                            iZzab = zzjr.zzab(i10);
                            iZzad = zzjr.zzad(iZzi);
                            iZzk = iZzab + iZzad + iZzi;
                            iZzb2 += iZzk;
                        }
                        j3 = 0;
                        break;
                    case 44:
                        iZzi = zzmh.zzd((List) unsafe.getObject(t2, j4));
                        if (iZzi > 0) {
                            if (this.zzul) {
                                unsafe.putInt(t2, i3, iZzi);
                            }
                            iZzab = zzjr.zzab(i10);
                            iZzad = zzjr.zzad(iZzi);
                            iZzk = iZzab + iZzad + iZzi;
                            iZzb2 += iZzk;
                        }
                        j3 = 0;
                        break;
                    case 45:
                        iZzi = zzmh.zzh((List) unsafe.getObject(t2, j4));
                        if (iZzi > 0) {
                            if (this.zzul) {
                                unsafe.putInt(t2, i3, iZzi);
                            }
                            iZzab = zzjr.zzab(i10);
                            iZzad = zzjr.zzad(iZzi);
                            iZzk = iZzab + iZzad + iZzi;
                            iZzb2 += iZzk;
                        }
                        j3 = 0;
                        break;
                    case 46:
                        iZzi = zzmh.zzi((List) unsafe.getObject(t2, j4));
                        if (iZzi > 0) {
                            if (this.zzul) {
                                unsafe.putInt(t2, i3, iZzi);
                            }
                            iZzab = zzjr.zzab(i10);
                            iZzad = zzjr.zzad(iZzi);
                            iZzk = iZzab + iZzad + iZzi;
                            iZzb2 += iZzk;
                        }
                        j3 = 0;
                        break;
                    case 47:
                        iZzi = zzmh.zzg((List<Integer>) unsafe.getObject(t2, j4));
                        if (iZzi > 0) {
                            if (this.zzul) {
                                unsafe.putInt(t2, i3, iZzi);
                            }
                            iZzab = zzjr.zzab(i10);
                            iZzad = zzjr.zzad(iZzi);
                            iZzk = iZzab + iZzad + iZzi;
                            iZzb2 += iZzk;
                        }
                        j3 = 0;
                        break;
                    case 48:
                        iZzi = zzmh.zzc((List) unsafe.getObject(t2, j4));
                        if (iZzi > 0) {
                            if (this.zzul) {
                                unsafe.putInt(t2, i3, iZzi);
                            }
                            iZzab = zzjr.zzab(i10);
                            iZzad = zzjr.zzad(iZzi);
                            iZzk = iZzab + iZzad + iZzi;
                            iZzb2 += iZzk;
                        }
                        j3 = 0;
                        break;
                    case 49:
                        iZzc = zzmh.zzd(i10, (List) unsafe.getObject(t2, j4), zzap(i8));
                        iZzb2 += iZzc;
                        j3 = 0;
                        break;
                    case 50:
                        iZzc = this.zzut.zzb(i10, unsafe.getObject(t2, j4), zzaq(i8));
                        iZzb2 += iZzc;
                        j3 = 0;
                        break;
                    case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                        if (zza(t2, i10, i8)) {
                            iZzc = zzjr.zzb(i10, 0.0d);
                            iZzb2 += iZzc;
                        }
                        j3 = 0;
                        break;
                    case IronSourceConstants.SET_USER_ID /* 52 */:
                        if (zza(t2, i10, i8)) {
                            iZzk = zzjr.zzb(i10, 0.0f);
                            iZzb2 += iZzk;
                        }
                        j3 = 0;
                        break;
                    case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                        if (zza(t2, i10, i8)) {
                            iZzc = zzjr.zzd(i10, zzh(t2, j4));
                            iZzb2 += iZzc;
                        }
                        j3 = 0;
                        break;
                    case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                        if (zza(t2, i10, i8)) {
                            iZzc = zzjr.zze(i10, zzh(t2, j4));
                            iZzb2 += iZzc;
                        }
                        j3 = 0;
                        break;
                    case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                        if (zza(t2, i10, i8)) {
                            iZzc = zzjr.zzg(i10, zzg(t2, j4));
                            iZzb2 += iZzc;
                        }
                        j3 = 0;
                        break;
                    case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                        if (zza(t2, i10, i8)) {
                            iZzc = zzjr.zzg(i10, 0L);
                            iZzb2 += iZzc;
                        }
                        j3 = 0;
                        break;
                    case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                        if (zza(t2, i10, i8)) {
                            iZzk = zzjr.zzj(i10, 0);
                            iZzb2 += iZzk;
                        }
                        j3 = 0;
                        break;
                    case 58:
                        if (zza(t2, i10, i8)) {
                            iZzk = zzjr.zzc(i10, true);
                            iZzb2 += iZzk;
                        }
                        j3 = 0;
                        break;
                    case 59:
                        if (zza(t2, i10, i8)) {
                            Object object2 = unsafe.getObject(t2, j4);
                            iZzc = object2 instanceof zzjc ? zzjr.zzc(i10, (zzjc) object2) : zzjr.zzb(i10, (String) object2);
                            iZzb2 += iZzc;
                        }
                        j3 = 0;
                        break;
                    case C13864o6.f102389f /* 60 */:
                        if (zza(t2, i10, i8)) {
                            iZzc = zzmh.zzc(i10, unsafe.getObject(t2, j4), zzap(i8));
                            iZzb2 += iZzc;
                        }
                        j3 = 0;
                        break;
                    case 61:
                        if (zza(t2, i10, i8)) {
                            iZzc = zzjr.zzc(i10, (zzjc) unsafe.getObject(t2, j4));
                            iZzb2 += iZzc;
                        }
                        j3 = 0;
                        break;
                    case IronSourceConstants.RETRY_LIMIT /* 62 */:
                        if (zza(t2, i10, i8)) {
                            iZzc = zzjr.zzh(i10, zzg(t2, j4));
                            iZzb2 += iZzc;
                        }
                        j3 = 0;
                        break;
                    case 63:
                        if (zza(t2, i10, i8)) {
                            iZzc = zzjr.zzl(i10, zzg(t2, j4));
                            iZzb2 += iZzc;
                        }
                        j3 = 0;
                        break;
                    case 64:
                        if (zza(t2, i10, i8)) {
                            iZzk = zzjr.zzk(i10, 0);
                            iZzb2 += iZzk;
                        }
                        j3 = 0;
                        break;
                    case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                        if (zza(t2, i10, i8)) {
                            iZzc = zzjr.zzh(i10, 0L);
                            iZzb2 += iZzc;
                        }
                        j3 = 0;
                        break;
                    case 66:
                        if (zza(t2, i10, i8)) {
                            iZzc = zzjr.zzi(i10, zzg(t2, j4));
                            iZzb2 += iZzc;
                        }
                        j3 = 0;
                        break;
                    case 67:
                        if (zza(t2, i10, i8)) {
                            iZzc = zzjr.zzf(i10, zzh(t2, j4));
                            iZzb2 += iZzc;
                        }
                        j3 = 0;
                        break;
                    case 68:
                        if (zza(t2, i10, i8)) {
                            iZzc = zzjr.zzc(i10, (zzlq) unsafe.getObject(t2, j4), zzap(i8));
                            iZzb2 += iZzc;
                        }
                        j3 = 0;
                        break;
                    default:
                        j3 = 0;
                        break;
                }
                i8 += 3;
                i6 = 1;
            }
            int iZzb3 = 0;
            int iZza = iZzb2 + zza(this.zzur, t2);
            if (!this.zzui) {
                return iZza;
            }
            zzkb<T> zzkbVarZzb = this.zzus.zzb(t2);
            for (int i14 = 0; i14 < zzkbVarZzb.zzos.zzer(); i14++) {
                Map.Entry entryZzaw = zzkbVarZzb.zzos.zzaw(i14);
                iZzb3 += zzkb.zzb((zzkd<?>) entryZzaw.getKey(), entryZzaw.getValue());
            }
            for (Map.Entry entry : zzkbVarZzb.zzos.zzes()) {
                iZzb3 += zzkb.zzb((zzkd<?>) entry.getKey(), entry.getValue());
            }
            return iZza + iZzb3;
        }
        Unsafe unsafe2 = zzuc;
        int i15 = 0;
        int i16 = 0;
        while (i15 < this.zzud.length) {
            int iZzas2 = zzas(i15);
            int i17 = (iZzas2 & i5) >>> 20;
            int i18 = this.zzud[i15];
            long j5 = iZzas2 & 1048575;
            int i19 = (i17 < zzke.zzqh.m74686id() || i17 > zzke.zzqu.m74686id()) ? 0 : this.zzud[i15 + 2] & 1048575;
            switch (i17) {
                case 0:
                    if (zza(t2, i15)) {
                        iZzb = zzjr.zzb(i18, 0.0d);
                        i16 += iZzb;
                    }
                    break;
                case 1:
                    if (zza(t2, i15)) {
                        iZzb = zzjr.zzb(i18, 0.0f);
                        i16 += iZzb;
                    }
                    break;
                case 2:
                    if (zza(t2, i15)) {
                        iZzb = zzjr.zzd(i18, zznd.zzk(t2, j5));
                        i16 += iZzb;
                    }
                    break;
                case 3:
                    if (zza(t2, i15)) {
                        iZzb = zzjr.zze(i18, zznd.zzk(t2, j5));
                        i16 += iZzb;
                    }
                    break;
                case 4:
                    if (zza(t2, i15)) {
                        iZzb = zzjr.zzg(i18, zznd.zzj(t2, j5));
                        i16 += iZzb;
                    }
                    break;
                case 5:
                    if (zza(t2, i15)) {
                        iZzb = zzjr.zzg(i18, 0L);
                        i16 += iZzb;
                    }
                    break;
                case 6:
                    if (zza(t2, i15)) {
                        iZzb = zzjr.zzj(i18, 0);
                        i16 += iZzb;
                    }
                    break;
                case 7:
                    if (zza(t2, i15)) {
                        iZzb = zzjr.zzc(i18, true);
                        i16 += iZzb;
                    }
                    break;
                case 8:
                    if (zza(t2, i15)) {
                        Object objZzo = zznd.zzo(t2, j5);
                        iZzb = objZzo instanceof zzjc ? zzjr.zzc(i18, (zzjc) objZzo) : zzjr.zzb(i18, (String) objZzo);
                        i16 += iZzb;
                    }
                    break;
                case 9:
                    if (zza(t2, i15)) {
                        iZzb = zzmh.zzc(i18, zznd.zzo(t2, j5), zzap(i15));
                        i16 += iZzb;
                    }
                    break;
                case 10:
                    if (zza(t2, i15)) {
                        iZzb = zzjr.zzc(i18, (zzjc) zznd.zzo(t2, j5));
                        i16 += iZzb;
                    }
                    break;
                case 11:
                    if (zza(t2, i15)) {
                        iZzb = zzjr.zzh(i18, zznd.zzj(t2, j5));
                        i16 += iZzb;
                    }
                    break;
                case 12:
                    if (zza(t2, i15)) {
                        iZzb = zzjr.zzl(i18, zznd.zzj(t2, j5));
                        i16 += iZzb;
                    }
                    break;
                case 13:
                    if (zza(t2, i15)) {
                        iZzb = zzjr.zzk(i18, 0);
                        i16 += iZzb;
                    }
                    break;
                case 14:
                    if (zza(t2, i15)) {
                        iZzb = zzjr.zzh(i18, 0L);
                        i16 += iZzb;
                    }
                    break;
                case 15:
                    if (zza(t2, i15)) {
                        iZzb = zzjr.zzi(i18, zznd.zzj(t2, j5));
                        i16 += iZzb;
                    }
                    break;
                case 16:
                    if (zza(t2, i15)) {
                        iZzb = zzjr.zzf(i18, zznd.zzk(t2, j5));
                        i16 += iZzb;
                    }
                    break;
                case 17:
                    if (zza(t2, i15)) {
                        iZzb = zzjr.zzc(i18, (zzlq) zznd.zzo(t2, j5), zzap(i15));
                        i16 += iZzb;
                    }
                    break;
                case 18:
                    iZzb = zzmh.zzw(i18, zzd(t2, j5), false);
                    i16 += iZzb;
                    break;
                case 19:
                    iZzb = zzmh.zzv(i18, zzd(t2, j5), false);
                    i16 += iZzb;
                    break;
                case 20:
                    iZzb = zzmh.zzo(i18, zzd(t2, j5), false);
                    i16 += iZzb;
                    break;
                case 21:
                    iZzb = zzmh.zzp(i18, zzd(t2, j5), false);
                    i16 += iZzb;
                    break;
                case 22:
                    iZzb = zzmh.zzs(i18, zzd(t2, j5), false);
                    i16 += iZzb;
                    break;
                case 23:
                    iZzb = zzmh.zzw(i18, zzd(t2, j5), false);
                    i16 += iZzb;
                    break;
                case 24:
                    iZzb = zzmh.zzv(i18, zzd(t2, j5), false);
                    i16 += iZzb;
                    break;
                case 25:
                    iZzb = zzmh.zzx(i18, zzd(t2, j5), false);
                    i16 += iZzb;
                    break;
                case 26:
                    iZzb = zzmh.zzc(i18, zzd(t2, j5));
                    i16 += iZzb;
                    break;
                case 27:
                    iZzb = zzmh.zzc(i18, (List<?>) zzd(t2, j5), zzap(i15));
                    i16 += iZzb;
                    break;
                case Service.MONITORING_FIELD_NUMBER /* 28 */:
                    iZzb = zzmh.zzd(i18, (List<zzjc>) zzd(t2, j5));
                    i16 += iZzb;
                    break;
                case 29:
                    iZzb = zzmh.zzt(i18, zzd(t2, j5), false);
                    i16 += iZzb;
                    break;
                case 30:
                    iZzb = zzmh.zzr(i18, zzd(t2, j5), false);
                    i16 += iZzb;
                    break;
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                    iZzb = zzmh.zzv(i18, zzd(t2, j5), false);
                    i16 += iZzb;
                    break;
                case 32:
                    iZzb = zzmh.zzw(i18, zzd(t2, j5), false);
                    i16 += iZzb;
                    break;
                case 33:
                    iZzb = zzmh.zzu(i18, zzd(t2, j5), false);
                    i16 += iZzb;
                    break;
                case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                    iZzb = zzmh.zzq(i18, zzd(t2, j5), false);
                    i16 += iZzb;
                    break;
                case C24020c9.f164483J /* 35 */:
                    iZzi2 = zzmh.zzi((List) unsafe2.getObject(t2, j5));
                    if (iZzi2 > 0) {
                        if (this.zzul) {
                            unsafe2.putInt(t2, i19, iZzi2);
                        }
                        iZzab2 = zzjr.zzab(i18);
                        iZzad2 = zzjr.zzad(iZzi2);
                        iZzb = iZzab2 + iZzad2 + iZzi2;
                        i16 += iZzb;
                    }
                    break;
                case 36:
                    iZzi2 = zzmh.zzh((List) unsafe2.getObject(t2, j5));
                    if (iZzi2 > 0) {
                        if (this.zzul) {
                            unsafe2.putInt(t2, i19, iZzi2);
                        }
                        iZzab2 = zzjr.zzab(i18);
                        iZzad2 = zzjr.zzad(iZzi2);
                        iZzb = iZzab2 + iZzad2 + iZzi2;
                        i16 += iZzb;
                    }
                    break;
                case 37:
                    iZzi2 = zzmh.zza((List) unsafe2.getObject(t2, j5));
                    if (iZzi2 > 0) {
                        if (this.zzul) {
                            unsafe2.putInt(t2, i19, iZzi2);
                        }
                        iZzab2 = zzjr.zzab(i18);
                        iZzad2 = zzjr.zzad(iZzi2);
                        iZzb = iZzab2 + iZzad2 + iZzi2;
                        i16 += iZzb;
                    }
                    break;
                case C24020c9.f164484K /* 38 */:
                    iZzi2 = zzmh.zzb((List) unsafe2.getObject(t2, j5));
                    if (iZzi2 > 0) {
                        if (this.zzul) {
                            unsafe2.putInt(t2, i19, iZzi2);
                        }
                        iZzab2 = zzjr.zzab(i18);
                        iZzad2 = zzjr.zzad(iZzi2);
                        iZzb = iZzab2 + iZzad2 + iZzi2;
                        i16 += iZzb;
                    }
                    break;
                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                    iZzi2 = zzmh.zze((List) unsafe2.getObject(t2, j5));
                    if (iZzi2 > 0) {
                        if (this.zzul) {
                            unsafe2.putInt(t2, i19, iZzi2);
                        }
                        iZzab2 = zzjr.zzab(i18);
                        iZzad2 = zzjr.zzad(iZzi2);
                        iZzb = iZzab2 + iZzad2 + iZzi2;
                        i16 += iZzb;
                    }
                    break;
                case 40:
                    iZzi2 = zzmh.zzi((List) unsafe2.getObject(t2, j5));
                    if (iZzi2 > 0) {
                        if (this.zzul) {
                            unsafe2.putInt(t2, i19, iZzi2);
                        }
                        iZzab2 = zzjr.zzab(i18);
                        iZzad2 = zzjr.zzad(iZzi2);
                        iZzb = iZzab2 + iZzad2 + iZzi2;
                        i16 += iZzb;
                    }
                    break;
                case 41:
                    iZzi2 = zzmh.zzh((List) unsafe2.getObject(t2, j5));
                    if (iZzi2 > 0) {
                        if (this.zzul) {
                            unsafe2.putInt(t2, i19, iZzi2);
                        }
                        iZzab2 = zzjr.zzab(i18);
                        iZzad2 = zzjr.zzad(iZzi2);
                        iZzb = iZzab2 + iZzad2 + iZzi2;
                        i16 += iZzb;
                    }
                    break;
                case 42:
                    iZzi2 = zzmh.zzj((List) unsafe2.getObject(t2, j5));
                    if (iZzi2 > 0) {
                        if (this.zzul) {
                            unsafe2.putInt(t2, i19, iZzi2);
                        }
                        iZzab2 = zzjr.zzab(i18);
                        iZzad2 = zzjr.zzad(iZzi2);
                        iZzb = iZzab2 + iZzad2 + iZzi2;
                        i16 += iZzb;
                    }
                    break;
                case 43:
                    iZzi2 = zzmh.zzf((List<Integer>) unsafe2.getObject(t2, j5));
                    if (iZzi2 > 0) {
                        if (this.zzul) {
                            unsafe2.putInt(t2, i19, iZzi2);
                        }
                        iZzab2 = zzjr.zzab(i18);
                        iZzad2 = zzjr.zzad(iZzi2);
                        iZzb = iZzab2 + iZzad2 + iZzi2;
                        i16 += iZzb;
                    }
                    break;
                case 44:
                    iZzi2 = zzmh.zzd((List) unsafe2.getObject(t2, j5));
                    if (iZzi2 > 0) {
                        if (this.zzul) {
                            unsafe2.putInt(t2, i19, iZzi2);
                        }
                        iZzab2 = zzjr.zzab(i18);
                        iZzad2 = zzjr.zzad(iZzi2);
                        iZzb = iZzab2 + iZzad2 + iZzi2;
                        i16 += iZzb;
                    }
                    break;
                case 45:
                    iZzi2 = zzmh.zzh((List) unsafe2.getObject(t2, j5));
                    if (iZzi2 > 0) {
                        if (this.zzul) {
                            unsafe2.putInt(t2, i19, iZzi2);
                        }
                        iZzab2 = zzjr.zzab(i18);
                        iZzad2 = zzjr.zzad(iZzi2);
                        iZzb = iZzab2 + iZzad2 + iZzi2;
                        i16 += iZzb;
                    }
                    break;
                case 46:
                    iZzi2 = zzmh.zzi((List) unsafe2.getObject(t2, j5));
                    if (iZzi2 > 0) {
                        if (this.zzul) {
                            unsafe2.putInt(t2, i19, iZzi2);
                        }
                        iZzab2 = zzjr.zzab(i18);
                        iZzad2 = zzjr.zzad(iZzi2);
                        iZzb = iZzab2 + iZzad2 + iZzi2;
                        i16 += iZzb;
                    }
                    break;
                case 47:
                    iZzi2 = zzmh.zzg((List<Integer>) unsafe2.getObject(t2, j5));
                    if (iZzi2 > 0) {
                        if (this.zzul) {
                            unsafe2.putInt(t2, i19, iZzi2);
                        }
                        iZzab2 = zzjr.zzab(i18);
                        iZzad2 = zzjr.zzad(iZzi2);
                        iZzb = iZzab2 + iZzad2 + iZzi2;
                        i16 += iZzb;
                    }
                    break;
                case 48:
                    iZzi2 = zzmh.zzc((List) unsafe2.getObject(t2, j5));
                    if (iZzi2 > 0) {
                        if (this.zzul) {
                            unsafe2.putInt(t2, i19, iZzi2);
                        }
                        iZzab2 = zzjr.zzab(i18);
                        iZzad2 = zzjr.zzad(iZzi2);
                        iZzb = iZzab2 + iZzad2 + iZzi2;
                        i16 += iZzb;
                    }
                    break;
                case 49:
                    iZzb = zzmh.zzd(i18, zzd(t2, j5), zzap(i15));
                    i16 += iZzb;
                    break;
                case 50:
                    iZzb = this.zzut.zzb(i18, zznd.zzo(t2, j5), zzaq(i15));
                    i16 += iZzb;
                    break;
                case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                    if (zza(t2, i18, i15)) {
                        iZzb = zzjr.zzb(i18, 0.0d);
                        i16 += iZzb;
                    }
                    break;
                case IronSourceConstants.SET_USER_ID /* 52 */:
                    if (zza(t2, i18, i15)) {
                        iZzb = zzjr.zzb(i18, 0.0f);
                        i16 += iZzb;
                    }
                    break;
                case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                    if (zza(t2, i18, i15)) {
                        iZzb = zzjr.zzd(i18, zzh(t2, j5));
                        i16 += iZzb;
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                    if (zza(t2, i18, i15)) {
                        iZzb = zzjr.zze(i18, zzh(t2, j5));
                        i16 += iZzb;
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                    if (zza(t2, i18, i15)) {
                        iZzb = zzjr.zzg(i18, zzg(t2, j5));
                        i16 += iZzb;
                    }
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                    if (zza(t2, i18, i15)) {
                        iZzb = zzjr.zzg(i18, 0L);
                        i16 += iZzb;
                    }
                    break;
                case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                    if (zza(t2, i18, i15)) {
                        iZzb = zzjr.zzj(i18, 0);
                        i16 += iZzb;
                    }
                    break;
                case 58:
                    if (zza(t2, i18, i15)) {
                        iZzb = zzjr.zzc(i18, true);
                        i16 += iZzb;
                    }
                    break;
                case 59:
                    if (zza(t2, i18, i15)) {
                        Object objZzo2 = zznd.zzo(t2, j5);
                        iZzb = objZzo2 instanceof zzjc ? zzjr.zzc(i18, (zzjc) objZzo2) : zzjr.zzb(i18, (String) objZzo2);
                        i16 += iZzb;
                    }
                    break;
                case C13864o6.f102389f /* 60 */:
                    if (zza(t2, i18, i15)) {
                        iZzb = zzmh.zzc(i18, zznd.zzo(t2, j5), zzap(i15));
                        i16 += iZzb;
                    }
                    break;
                case 61:
                    if (zza(t2, i18, i15)) {
                        iZzb = zzjr.zzc(i18, (zzjc) zznd.zzo(t2, j5));
                        i16 += iZzb;
                    }
                    break;
                case IronSourceConstants.RETRY_LIMIT /* 62 */:
                    if (zza(t2, i18, i15)) {
                        iZzb = zzjr.zzh(i18, zzg(t2, j5));
                        i16 += iZzb;
                    }
                    break;
                case 63:
                    if (zza(t2, i18, i15)) {
                        iZzb = zzjr.zzl(i18, zzg(t2, j5));
                        i16 += iZzb;
                    }
                    break;
                case 64:
                    if (zza(t2, i18, i15)) {
                        iZzb = zzjr.zzk(i18, 0);
                        i16 += iZzb;
                    }
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (zza(t2, i18, i15)) {
                        iZzb = zzjr.zzh(i18, 0L);
                        i16 += iZzb;
                    }
                    break;
                case 66:
                    if (zza(t2, i18, i15)) {
                        iZzb = zzjr.zzi(i18, zzg(t2, j5));
                        i16 += iZzb;
                    }
                    break;
                case 67:
                    if (zza(t2, i18, i15)) {
                        iZzb = zzjr.zzf(i18, zzh(t2, j5));
                        i16 += iZzb;
                    }
                    break;
                case 68:
                    if (zza(t2, i18, i15)) {
                        iZzb = zzjr.zzc(i18, (zzlq) zznd.zzo(t2, j5), zzap(i15));
                        i16 += iZzb;
                    }
                    break;
            }
            i15 += 3;
            i5 = 267386880;
        }
        return i16 + zza(this.zzur, t2);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:54:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e7 A[LOOP:2: B:52:0x00d6->B:57:0x00e7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:74:0x00e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x00fb A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [com.google.android.gms.internal.drive.zzmf] */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18, types: [com.google.android.gms.internal.drive.zzmf] */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    @Override // com.google.android.gms.internal.drive.zzmf
    public final boolean zzp(T t2) {
        int i3;
        List list;
        ?? Zzap;
        int i4;
        int i5 = -1;
        int i6 = 0;
        for (int i7 = 0; i7 < this.zzun; i7++) {
            int i8 = this.zzum[i7];
            int i9 = this.zzud[i8];
            int iZzas = zzas(i8);
            if (this.zzuk) {
                i3 = 0;
            } else {
                int i10 = this.zzud[i8 + 2];
                int i11 = i10 & 1048575;
                i3 = 1 << (i10 >>> 20);
                if (i11 != i5) {
                    i6 = zzuc.getInt(t2, i11);
                    i5 = i11;
                }
            }
            if ((268435456 & iZzas) != 0 && !zza(t2, i8, i6, i3)) {
                return false;
            }
            int i12 = (267386880 & iZzas) >>> 20;
            if (i12 == 9 || i12 == 17) {
                if (zza(t2, i8, i6, i3) && !zza(t2, iZzas, zzap(i8))) {
                    return false;
                }
            } else if (i12 == 27) {
                list = (List) zznd.zzo(t2, iZzas & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    Zzap = zzap(i8);
                    for (i4 = 0; i4 < list.size(); i4++) {
                        if (!Zzap.zzp(list.get(i4))) {
                            return false;
                        }
                    }
                }
            } else if (i12 == 60 || i12 == 68) {
                if (zza(t2, i9, i8) && !zza(t2, iZzas, zzap(i8))) {
                    return false;
                }
            } else if (i12 == 49) {
                list = (List) zznd.zzo(t2, iZzas & 1048575);
                if (list.isEmpty()) {
                    Zzap = zzap(i8);
                    while (i4 < list.size()) {
                        if (!Zzap.zzp(list.get(i4))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (i12 != 50) {
                continue;
            } else {
                Map<?, ?> mapZzi = this.zzut.zzi(zznd.zzo(t2, iZzas & 1048575));
                if (mapZzi.isEmpty()) {
                    continue;
                } else if (this.zzut.zzm(zzaq(i8)).zztw.zzfj() == zznr.MESSAGE) {
                    ?? Zzf = 0;
                    for (Object obj : mapZzi.values()) {
                        Zzf = Zzf;
                        if (Zzf == 0) {
                            Zzf = zzmd.zzej().zzf(obj.getClass());
                        }
                        if (!Zzf.zzp(obj)) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            }
        }
        return !this.zzui || this.zzus.zzb(t2).isInitialized();
    }
}
