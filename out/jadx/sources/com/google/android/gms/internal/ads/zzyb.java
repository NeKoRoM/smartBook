package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Point;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes10.dex */
public final class zzyb extends zzyg implements zzlp {
    public static final /* synthetic */ int zzb = 0;
    private static final zzgaz zzc = zzgaz.zzb(new Comparator() { // from class: com.google.android.gms.internal.ads.zzxb
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            Integer num = (Integer) obj;
            Integer num2 = (Integer) obj2;
            int i3 = zzyb.zzb;
            if (num.intValue() == -1) {
                return num2.intValue() == -1 ? 0 : -1;
            }
            if (num2.intValue() == -1) {
                return 1;
            }
            return num.intValue() - num2.intValue();
        }
    });

    @Nullable
    public final Context zza;
    private final Object zzd;
    private final boolean zze;

    @GuardedBy
    private zzxp zzf;

    @Nullable
    @GuardedBy
    private zzxt zzg;

    @GuardedBy
    private zzg zzh;
    private final zzwx zzi;

    public zzyb(Context context) {
        zzwx zzwxVar = new zzwx();
        zzxp zzxpVarZzd = zzxp.zzd(context);
        this.zzd = new Object();
        this.zza = context != null ? context.getApplicationContext() : null;
        this.zzi = zzwxVar;
        this.zzf = zzxpVarZzd;
        this.zzh = zzg.zza;
        boolean z2 = false;
        if (context != null && zzen.zzM(context)) {
            z2 = true;
        }
        this.zze = z2;
        if (!z2 && context != null && zzen.zza >= 32) {
            this.zzg = zzxt.zza(context);
        }
        if (this.zzf.zzM && context == null) {
            zzdt.zzf("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    static /* bridge */ /* synthetic */ int zzb(int i3, int i4) {
        if (i3 == 0 || i3 != i4) {
            return Integer.bitCount(i3 & i4);
        }
        return Integer.MAX_VALUE;
    }

    protected static int zzc(zzad zzadVar, @Nullable String str, boolean z2) {
        if (!TextUtils.isEmpty(str) && str.equals(zzadVar.zzd)) {
            return 4;
        }
        String strZzh = zzh(str);
        String strZzh2 = zzh(zzadVar.zzd);
        if (strZzh2 == null || strZzh == null) {
            return (z2 && strZzh2 == null) ? 1 : 0;
        }
        if (strZzh2.startsWith(strZzh) || strZzh.startsWith(strZzh2)) {
            return 3;
        }
        int i3 = zzen.zza;
        return strZzh2.split("-", 2)[0].equals(strZzh.split("-", 2)[0]) ? 2 : 0;
    }

    @Nullable
    protected static String zzh(@Nullable String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, C16907C.LANGUAGE_UNDETERMINED)) {
            return null;
        }
        return str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:29:0x004c  */
    public static /* synthetic */ boolean zzm(zzyb zzybVar, zzad zzadVar) {
        boolean z2;
        byte b3;
        zzxt zzxtVar;
        zzxt zzxtVar2;
        synchronized (zzybVar.zzd) {
            try {
                z2 = true;
                if (zzybVar.zzf.zzM && !zzybVar.zze && zzadVar.zzC > 2) {
                    String str = zzadVar.zzo;
                    if (str != null) {
                        switch (str) {
                            case "audio/eac3-joc":
                                b3 = 2;
                                break;
                            case "audio/ac3":
                                b3 = 0;
                                break;
                            case "audio/ac4":
                                b3 = 3;
                                break;
                            case "audio/eac3":
                                b3 = 1;
                                break;
                            default:
                                b3 = -1;
                                break;
                        }
                        if ((b3 != 0 && b3 != 1 && b3 != 2 && b3 != 3) || (zzen.zza >= 32 && (zzxtVar = zzybVar.zzg) != null && zzxtVar.zzg())) {
                        }
                    }
                    if (zzen.zza < 32 || (zzxtVar2 = zzybVar.zzg) == null || !zzxtVar2.zzg() || !zzxtVar2.zze() || !zzybVar.zzg.zzf() || !zzybVar.zzg.zzd(zzybVar.zzh, zzadVar)) {
                        z2 = false;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z2;
    }

    private static void zzt(zzwr zzwrVar, zzcb zzcbVar, Map map) {
        for (int i3 = 0; i3 < zzwrVar.zzb; i3++) {
            if (((zzbx) zzcbVar.zzA.get(zzwrVar.zzb(i3))) != null) {
                throw null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzu() {
        boolean z2;
        zzxt zzxtVar;
        synchronized (this.zzd) {
            try {
                z2 = false;
                if (this.zzf.zzM && !this.zze && zzen.zza >= 32 && (zzxtVar = this.zzg) != null && zzxtVar.zzg()) {
                    z2 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z2) {
            zzs();
        }
    }

    @Nullable
    private static final Pair zzv(int i3, zzyf zzyfVar, int[][][] iArr, zzxv zzxvVar, Comparator comparator) {
        RandomAccess randomAccessZzo;
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < 2; i4++) {
            if (i3 == zzyfVar.zzc(i4)) {
                zzwr zzwrVarZzd = zzyfVar.zzd(i4);
                for (int i5 = 0; i5 < zzwrVarZzd.zzb; i5++) {
                    zzbw zzbwVarZzb = zzwrVarZzd.zzb(i5);
                    List listZza = zzxvVar.zza(i4, zzbwVarZzb, iArr[i4][i5]);
                    boolean[] zArr = new boolean[zzbwVarZzb.zza];
                    int i6 = 0;
                    while (i6 < zzbwVarZzb.zza) {
                        int i7 = i6 + 1;
                        zzxw zzxwVar = (zzxw) listZza.get(i6);
                        int iZzb = zzxwVar.zzb();
                        if (!zArr[i6] && iZzb != 0) {
                            if (iZzb == 1) {
                                randomAccessZzo = zzfzo.zzo(zzxwVar);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(zzxwVar);
                                for (int i8 = i7; i8 < zzbwVarZzb.zza; i8++) {
                                    zzxw zzxwVar2 = (zzxw) listZza.get(i8);
                                    if (zzxwVar2.zzb() == 2 && zzxwVar.zzc(zzxwVar2)) {
                                        arrayList2.add(zzxwVar2);
                                        zArr[i8] = true;
                                    }
                                }
                                randomAccessZzo = arrayList2;
                            }
                            arrayList.add(randomAccessZzo);
                        }
                        i6 = i7;
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i9 = 0; i9 < list.size(); i9++) {
            iArr2[i9] = ((zzxw) list.get(i9)).zzc;
        }
        zzxw zzxwVar3 = (zzxw) list.get(0);
        return Pair.create(new zzyc(zzxwVar3.zzb, iArr2, 0), Integer.valueOf(zzxwVar3.zza));
    }

    @Override // com.google.android.gms.internal.ads.zzlp
    public final void zza(zzln zzlnVar) {
        synchronized (this.zzd) {
            boolean z2 = this.zzf.zzQ;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzyg
    protected final Pair zzd(zzyf zzyfVar, int[][][] iArr, final int[] iArr2, zzur zzurVar, zzbv zzbvVar) throws zzig {
        final zzxp zzxpVar;
        int i3;
        final boolean z2;
        final String str;
        int[] iArr3;
        int length;
        zzxt zzxtVar;
        synchronized (this.zzd) {
            try {
                zzxpVar = this.zzf;
                if (zzxpVar.zzM && zzen.zza >= 32 && (zzxtVar = this.zzg) != null) {
                    Looper looperMyLooper = Looper.myLooper();
                    zzdb.zzb(looperMyLooper);
                    zzxtVar.zzb(this, looperMyLooper);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        int i4 = 2;
        zzyc[] zzycVarArr = new zzyc[2];
        Pair pairZzv = zzv(2, zzyfVar, iArr, new zzxv() { // from class: com.google.android.gms.internal.ads.zzxh
            /* JADX WARN: Code duplicated, block: B:22:0x0040  */
            @Override // com.google.android.gms.internal.ads.zzxv
            public final List zza(int i5, zzbw zzbwVar, int[] iArr4) {
                int i6;
                int i7;
                int i8;
                Point point;
                int i9 = zzyb.zzb;
                zzxp zzxpVar2 = zzxpVar;
                int i10 = iArr2[i5];
                int i11 = zzxpVar2.zzi;
                int i12 = zzxpVar2.zzj;
                boolean z3 = zzxpVar2.zzk;
                int i13 = Integer.MAX_VALUE;
                if (i11 == Integer.MAX_VALUE) {
                    i13 = Integer.MAX_VALUE;
                } else if (i12 != Integer.MAX_VALUE) {
                    int i14 = Integer.MAX_VALUE;
                    for (int i15 = 0; i15 < zzbwVar.zza; i15++) {
                        zzad zzadVarZzb = zzbwVar.zzb(i15);
                        int i16 = zzadVarZzb.zzu;
                        if (i16 > 0 && (i6 = zzadVarZzb.zzv) > 0) {
                            if (!z3) {
                                i7 = i11;
                                i8 = i12;
                            } else if ((i16 > i6) != (i11 > i12)) {
                                i8 = i11;
                                i7 = i12;
                            } else {
                                i7 = i11;
                                i8 = i12;
                            }
                            int i17 = i16 * i8;
                            int i18 = i6 * i7;
                            if (i17 >= i18) {
                                int i19 = zzen.zza;
                                point = new Point(i7, ((i18 + i16) - 1) / i16);
                            } else {
                                int i20 = zzen.zza;
                                point = new Point(((i17 + i6) - 1) / i6, i8);
                            }
                            int i21 = zzadVarZzb.zzu;
                            int i22 = zzadVarZzb.zzv;
                            int i23 = i21 * i22;
                            if (i21 >= ((int) (point.x * 0.98f)) && i22 >= ((int) (point.y * 0.98f)) && i23 < i14) {
                                i14 = i23;
                            }
                        }
                    }
                    i13 = i14;
                }
                zzfzl zzfzlVar = new zzfzl();
                for (int i24 = 0; i24 < zzbwVar.zza; i24++) {
                    int iZza = zzbwVar.zzb(i24).zza();
                    zzfzlVar.zzf(new zzxz(i5, zzbwVar, i24, zzxpVar2, iArr4[i24], i10, i13 == Integer.MAX_VALUE || (iZza != -1 && iZza <= i13)));
                }
                return zzfzlVar.zzi();
            }
        }, new Comparator() { // from class: com.google.android.gms.internal.ads.zzxi
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                List list = (List) obj;
                List list2 = (List) obj2;
                return zzfzd.zzj().zzc((zzxz) Collections.max(list, new Comparator() { // from class: com.google.android.gms.internal.ads.zzxx
                    @Override // java.util.Comparator
                    public final int compare(Object obj3, Object obj4) {
                        return zzxz.zzd((zzxz) obj3, (zzxz) obj4);
                    }
                }), (zzxz) Collections.max(list2, new Comparator() { // from class: com.google.android.gms.internal.ads.zzxx
                    @Override // java.util.Comparator
                    public final int compare(Object obj3, Object obj4) {
                        return zzxz.zzd((zzxz) obj3, (zzxz) obj4);
                    }
                }), new Comparator() { // from class: com.google.android.gms.internal.ads.zzxx
                    @Override // java.util.Comparator
                    public final int compare(Object obj3, Object obj4) {
                        return zzxz.zzd((zzxz) obj3, (zzxz) obj4);
                    }
                }).zzb(list.size(), list2.size()).zzc((zzxz) Collections.max(list, new Comparator() { // from class: com.google.android.gms.internal.ads.zzxy
                    @Override // java.util.Comparator
                    public final int compare(Object obj3, Object obj4) {
                        return zzxz.zza((zzxz) obj3, (zzxz) obj4);
                    }
                }), (zzxz) Collections.max(list2, new Comparator() { // from class: com.google.android.gms.internal.ads.zzxy
                    @Override // java.util.Comparator
                    public final int compare(Object obj3, Object obj4) {
                        return zzxz.zza((zzxz) obj3, (zzxz) obj4);
                    }
                }), new Comparator() { // from class: com.google.android.gms.internal.ads.zzxy
                    @Override // java.util.Comparator
                    public final int compare(Object obj3, Object obj4) {
                        return zzxz.zza((zzxz) obj3, (zzxz) obj4);
                    }
                }).zza();
            }
        });
        int i5 = 4;
        Pair pairZzv2 = pairZzv == null ? zzv(4, zzyfVar, iArr, new zzxv() { // from class: com.google.android.gms.internal.ads.zzxd
            @Override // com.google.android.gms.internal.ads.zzxv
            public final List zza(int i6, zzbw zzbwVar, int[] iArr4) {
                int i7 = zzyb.zzb;
                zzfzl zzfzlVar = new zzfzl();
                for (int i8 = 0; i8 < zzbwVar.zza; i8++) {
                    zzfzlVar.zzf(new zzxm(i6, zzbwVar, i8, zzxpVar, iArr4[i8]));
                }
                return zzfzlVar.zzi();
            }
        }, new Comparator() { // from class: com.google.android.gms.internal.ads.zzxe
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ((zzxm) ((List) obj).get(0)).compareTo((zzxm) ((List) obj2).get(0));
            }
        }) : null;
        if (pairZzv2 != null) {
            zzycVarArr[((Integer) pairZzv2.second).intValue()] = (zzyc) pairZzv2.first;
        } else if (pairZzv != null) {
            zzycVarArr[((Integer) pairZzv.second).intValue()] = (zzyc) pairZzv.first;
        }
        int i6 = 0;
        while (true) {
            i3 = 1;
            if (i6 >= 2) {
                z2 = false;
                break;
            }
            if (zzyfVar.zzc(i6) == 2 && zzyfVar.zzd(i6).zzb > 0) {
                z2 = true;
                break;
            }
            i6++;
        }
        Pair pairZzv3 = zzv(1, zzyfVar, iArr, new zzxv() { // from class: com.google.android.gms.internal.ads.zzxf
            @Override // com.google.android.gms.internal.ads.zzxv
            public final List zza(int i7, zzbw zzbwVar, int[] iArr4) {
                final zzyb zzybVar = this.zza;
                zzfwr zzfwrVar = new zzfwr() { // from class: com.google.android.gms.internal.ads.zzxc
                    @Override // com.google.android.gms.internal.ads.zzfwr
                    public final boolean zza(Object obj) {
                        return zzyb.zzm(zzybVar, (zzad) obj);
                    }
                };
                int i8 = iArr2[i7];
                zzfzl zzfzlVar = new zzfzl();
                for (int i9 = 0; i9 < zzbwVar.zza; i9++) {
                    int i10 = i9;
                    zzfzlVar.zzf(new zzxl(i7, zzbwVar, i10, zzxpVar, iArr4[i9], z2, zzfwrVar, i8));
                }
                return zzfzlVar.zzi();
            }
        }, new Comparator() { // from class: com.google.android.gms.internal.ads.zzxg
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ((zzxl) Collections.max((List) obj)).zza((zzxl) Collections.max((List) obj2));
            }
        });
        if (pairZzv3 != null) {
            zzycVarArr[((Integer) pairZzv3.second).intValue()] = (zzyc) pairZzv3.first;
        }
        if (pairZzv3 == null) {
            str = null;
        } else {
            Object obj = pairZzv3.first;
            str = ((zzyc) obj).zza.zzb(((zzyc) obj).zzb[0]).zzd;
        }
        int i7 = 3;
        Pair pairZzv4 = zzv(3, zzyfVar, iArr, new zzxv() { // from class: com.google.android.gms.internal.ads.zzxj
            @Override // com.google.android.gms.internal.ads.zzxv
            public final List zza(int i8, zzbw zzbwVar, int[] iArr4) {
                int i9 = zzyb.zzb;
                zzfzl zzfzlVar = new zzfzl();
                for (int i10 = 0; i10 < zzbwVar.zza; i10++) {
                    int i11 = i10;
                    zzfzlVar.zzf(new zzxu(i8, zzbwVar, i11, zzxpVar, iArr4[i10], str));
                }
                return zzfzlVar.zzi();
            }
        }, new Comparator() { // from class: com.google.android.gms.internal.ads.zzxk
            @Override // java.util.Comparator
            public final int compare(Object obj2, Object obj3) {
                return ((zzxu) ((List) obj2).get(0)).zza((zzxu) ((List) obj3).get(0));
            }
        });
        if (pairZzv4 != null) {
            zzycVarArr[((Integer) pairZzv4.second).intValue()] = (zzyc) pairZzv4.first;
        }
        int i8 = 0;
        while (i8 < i4) {
            int iZzc = zzyfVar.zzc(i8);
            if (iZzc != i4 && iZzc != i3 && iZzc != i7 && iZzc != i5) {
                zzwr zzwrVarZzd = zzyfVar.zzd(i8);
                int[][] iArr4 = iArr[i8];
                int i9 = 0;
                zzbw zzbwVar = null;
                int i10 = 0;
                zzxn zzxnVar = null;
                while (i9 < zzwrVarZzd.zzb) {
                    zzbw zzbwVarZzb = zzwrVarZzd.zzb(i9);
                    int[] iArr5 = iArr4[i9];
                    zzxn zzxnVar2 = zzxnVar;
                    for (int i11 = 0; i11 < zzbwVarZzb.zza; i11++) {
                        if (zzlo.zza(iArr5[i11], zzxpVar.zzN)) {
                            zzxn zzxnVar3 = new zzxn(zzbwVarZzb.zzb(i11), iArr5[i11]);
                            if (zzxnVar2 == null || zzxnVar3.compareTo(zzxnVar2) > 0) {
                                zzbwVar = zzbwVarZzb;
                                zzxnVar2 = zzxnVar3;
                                i10 = i11;
                            }
                        }
                    }
                    i9++;
                    zzxnVar = zzxnVar2;
                }
                zzycVarArr[i8] = zzbwVar == null ? null : new zzyc(zzbwVar, new int[]{i10}, 0);
            }
            i8++;
            i4 = 2;
            i5 = 4;
            i3 = 1;
            i7 = 3;
        }
        HashMap map = new HashMap();
        for (int i12 = 0; i12 < 2; i12++) {
            zzt(zzyfVar.zzd(i12), zzxpVar, map);
        }
        zzt(zzyfVar.zze(), zzxpVar, map);
        for (int i13 = 0; i13 < 2; i13++) {
            if (((zzbx) map.get(Integer.valueOf(zzyfVar.zzc(i13)))) != null) {
                throw null;
            }
        }
        int i14 = 0;
        for (int i15 = 2; i14 < i15; i15 = 2) {
            zzwr zzwrVarZzd2 = zzyfVar.zzd(i14);
            if (zzxpVar.zzg(i14, zzwrVarZzd2)) {
                if (zzxpVar.zze(i14, zzwrVarZzd2) != null) {
                    throw null;
                }
                zzycVarArr[i14] = null;
            }
            i14++;
        }
        int i16 = 0;
        for (int i17 = 2; i16 < i17; i17 = 2) {
            int iZzc2 = zzyfVar.zzc(i16);
            if (zzxpVar.zzf(i16) || zzxpVar.zzB.contains(Integer.valueOf(iZzc2))) {
                zzycVarArr[i16] = null;
            }
            i16++;
        }
        zzwx zzwxVar = this.zzi;
        zzyr zzyrVarZzq = zzq();
        zzfzo zzfzoVarZzf = zzwy.zzf(zzycVarArr);
        int i18 = 2;
        zzyd[] zzydVarArr = new zzyd[2];
        int i19 = 0;
        while (i19 < i18) {
            zzyc zzycVar = zzycVarArr[i19];
            if (zzycVar == null || (length = (iArr3 = zzycVar.zzb).length) == 0) {
                i19 = i19;
            } else {
                zzydVarArr[i19] = length == 1 ? new zzye(zzycVar.zza, iArr3[0], 0, 0, null) : zzwxVar.zza(zzycVar.zza, iArr3, 0, zzyrVarZzq, (zzfzo) zzfzoVarZzf.get(i19));
            }
            i19++;
            i18 = 2;
        }
        zzlr[] zzlrVarArr = new zzlr[i18];
        for (int i20 = 0; i20 < i18; i20++) {
            zzlrVarArr[i20] = (zzxpVar.zzf(i20) || zzxpVar.zzB.contains(Integer.valueOf(zzyfVar.zzc(i20))) || (zzyfVar.zzc(i20) != -2 && zzydVarArr[i20] == null)) ? null : zzlr.zza;
        }
        return Pair.create(zzlrVarArr, zzydVarArr);
    }

    @Override // com.google.android.gms.internal.ads.zzyj
    @Nullable
    public final zzlp zze() {
        return this;
    }

    public final zzxp zzf() {
        zzxp zzxpVar;
        synchronized (this.zzd) {
            zzxpVar = this.zzf;
        }
        return zzxpVar;
    }

    @Override // com.google.android.gms.internal.ads.zzyj
    public final void zzj() {
        zzxt zzxtVar;
        synchronized (this.zzd) {
            try {
                if (zzen.zza >= 32 && (zzxtVar = this.zzg) != null) {
                    zzxtVar.zzc();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        super.zzj();
    }

    @Override // com.google.android.gms.internal.ads.zzyj
    public final void zzk(zzg zzgVar) {
        boolean zEquals;
        synchronized (this.zzd) {
            zEquals = this.zzh.equals(zzgVar);
            this.zzh = zzgVar;
        }
        if (zEquals) {
            return;
        }
        zzu();
    }

    public final void zzl(zzxo zzxoVar) {
        boolean zEquals;
        zzxp zzxpVar = new zzxp(zzxoVar);
        synchronized (this.zzd) {
            zEquals = this.zzf.equals(zzxpVar);
            this.zzf = zzxpVar;
        }
        if (zEquals) {
            return;
        }
        if (zzxpVar.zzM && this.zza == null) {
            zzdt.zzf("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
        zzs();
    }

    @Override // com.google.android.gms.internal.ads.zzyj
    public final boolean zzn() {
        return true;
    }
}
