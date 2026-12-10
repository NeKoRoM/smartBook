package com.google.android.gms.internal.drive;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes14.dex */
final class zzmh {
    private static final Class<?> zzuz = zzep();
    private static final zzmx<?, ?> zzva = zzf(false);
    private static final zzmx<?, ?> zzvb = zzf(true);
    private static final zzmx<?, ?> zzvc = new zzmz();

    static int zza(List<Long> list) {
        int iZzo;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzle) {
            zzle zzleVar = (zzle) list;
            iZzo = 0;
            while (i3 < size) {
                iZzo += zzjr.zzo(zzleVar.getLong(i3));
                i3++;
            }
        } else {
            iZzo = 0;
            while (i3 < size) {
                iZzo += zzjr.zzo(list.get(i3).longValue());
                i3++;
            }
        }
        return iZzo;
    }

    private static <UT, UB> UB zza(int i3, int i4, UB ub, zzmx<UT, UB> zzmxVar) {
        if (ub == null) {
            ub = zzmxVar.zzez();
        }
        zzmxVar.zza(ub, i3, i4);
        return ub;
    }

    static <UT, UB> UB zza(int i3, List<Integer> list, zzko zzkoVar, UB ub, zzmx<UT, UB> zzmxVar) {
        if (zzkoVar == null) {
            return ub;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i4 = 0;
            for (int i5 = 0; i5 < size; i5++) {
                Integer num = list.get(i5);
                int iIntValue = num.intValue();
                if (zzkoVar.zzan(iIntValue)) {
                    if (i5 != i4) {
                        list.set(i4, num);
                    }
                    i4++;
                } else {
                    ub = (UB) zza(i3, iIntValue, ub, zzmxVar);
                }
            }
            if (i4 != size) {
                list.subList(i4, size).clear();
            }
        } else {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue2 = it.next().intValue();
                if (!zzkoVar.zzan(iIntValue2)) {
                    ub = (UB) zza(i3, iIntValue2, ub, zzmxVar);
                    it.remove();
                }
            }
        }
        return ub;
    }

    public static void zza(int i3, List<String> list, zzns zznsVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznsVar.zza(i3, list);
    }

    public static void zza(int i3, List<?> list, zzns zznsVar, zzmf zzmfVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznsVar.zza(i3, list, zzmfVar);
    }

    public static void zza(int i3, List<Double> list, zzns zznsVar, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznsVar.zzg(i3, list, z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static <T, FT extends zzkd<FT>> void zza(zzjy<FT> zzjyVar, T t2, T t3) {
        zzkb<T> zzkbVarZzb = zzjyVar.zzb(t3);
        if (zzkbVarZzb.zzos.isEmpty()) {
            return;
        }
        zzjyVar.zzc(t2).zza(zzkbVarZzb);
    }

    static <T> void zza(zzll zzllVar, T t2, T t3, long j3) {
        zznd.zza(t2, j3, zzllVar.zzb(zznd.zzo(t2, j3), zznd.zzo(t3, j3)));
    }

    static <T, UT, UB> void zza(zzmx<UT, UB> zzmxVar, T t2, T t3) {
        zzmxVar.zze(t2, zzmxVar.zzg(zzmxVar.zzr(t2), zzmxVar.zzr(t3)));
    }

    static int zzb(List<Long> list) {
        int iZzp;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzle) {
            zzle zzleVar = (zzle) list;
            iZzp = 0;
            while (i3 < size) {
                iZzp += zzjr.zzp(zzleVar.getLong(i3));
                i3++;
            }
        } else {
            iZzp = 0;
            while (i3 < size) {
                iZzp += zzjr.zzp(list.get(i3).longValue());
                i3++;
            }
        }
        return iZzp;
    }

    public static void zzb(int i3, List<zzjc> list, zzns zznsVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznsVar.zzb(i3, list);
    }

    public static void zzb(int i3, List<?> list, zzns zznsVar, zzmf zzmfVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznsVar.zzb(i3, list, zzmfVar);
    }

    public static void zzb(int i3, List<Float> list, zzns zznsVar, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznsVar.zzf(i3, list, z2);
    }

    static int zzc(int i3, Object obj, zzmf zzmfVar) {
        return obj instanceof zzkx ? zzjr.zza(i3, (zzkx) obj) : zzjr.zzb(i3, (zzlq) obj, zzmfVar);
    }

    static int zzc(int i3, List<?> list) {
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        int iZzab = zzjr.zzab(i3) * size;
        if (list instanceof zzkz) {
            zzkz zzkzVar = (zzkz) list;
            while (i4 < size) {
                Object objZzao = zzkzVar.zzao(i4);
                iZzab += objZzao instanceof zzjc ? zzjr.zzb((zzjc) objZzao) : zzjr.zzm((String) objZzao);
                i4++;
            }
        } else {
            while (i4 < size) {
                Object obj = list.get(i4);
                iZzab += obj instanceof zzjc ? zzjr.zzb((zzjc) obj) : zzjr.zzm((String) obj);
                i4++;
            }
        }
        return iZzab;
    }

    static int zzc(int i3, List<?> list, zzmf zzmfVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzab = zzjr.zzab(i3) * size;
        for (int i4 = 0; i4 < size; i4++) {
            Object obj = list.get(i4);
            iZzab += obj instanceof zzkx ? zzjr.zza((zzkx) obj) : zzjr.zza((zzlq) obj, zzmfVar);
        }
        return iZzab;
    }

    static int zzc(List<Long> list) {
        int iZzq;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzle) {
            zzle zzleVar = (zzle) list;
            iZzq = 0;
            while (i3 < size) {
                iZzq += zzjr.zzq(zzleVar.getLong(i3));
                i3++;
            }
        } else {
            iZzq = 0;
            while (i3 < size) {
                iZzq += zzjr.zzq(list.get(i3).longValue());
                i3++;
            }
        }
        return iZzq;
    }

    public static void zzc(int i3, List<Long> list, zzns zznsVar, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznsVar.zzc(i3, list, z2);
    }

    static int zzd(int i3, List<zzjc> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzab = size * zzjr.zzab(i3);
        for (int i4 = 0; i4 < list.size(); i4++) {
            iZzab += zzjr.zzb(list.get(i4));
        }
        return iZzab;
    }

    static int zzd(int i3, List<zzlq> list, zzmf zzmfVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzc = 0;
        for (int i4 = 0; i4 < size; i4++) {
            iZzc += zzjr.zzc(i3, list.get(i4), zzmfVar);
        }
        return iZzc;
    }

    static int zzd(List<Integer> list) {
        int iZzah;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzkl) {
            zzkl zzklVar = (zzkl) list;
            iZzah = 0;
            while (i3 < size) {
                iZzah += zzjr.zzah(zzklVar.getInt(i3));
                i3++;
            }
        } else {
            iZzah = 0;
            while (i3 < size) {
                iZzah += zzjr.zzah(list.get(i3).intValue());
                i3++;
            }
        }
        return iZzah;
    }

    public static void zzd(int i3, List<Long> list, zzns zznsVar, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznsVar.zzd(i3, list, z2);
    }

    static boolean zzd(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    static int zze(List<Integer> list) {
        int iZzac;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzkl) {
            zzkl zzklVar = (zzkl) list;
            iZzac = 0;
            while (i3 < size) {
                iZzac += zzjr.zzac(zzklVar.getInt(i3));
                i3++;
            }
        } else {
            iZzac = 0;
            while (i3 < size) {
                iZzac += zzjr.zzac(list.get(i3).intValue());
                i3++;
            }
        }
        return iZzac;
    }

    public static void zze(int i3, List<Long> list, zzns zznsVar, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznsVar.zzn(i3, list, z2);
    }

    public static zzmx<?, ?> zzem() {
        return zzva;
    }

    public static zzmx<?, ?> zzen() {
        return zzvb;
    }

    public static zzmx<?, ?> zzeo() {
        return zzvc;
    }

    private static Class<?> zzep() {
        try {
            return Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Class<?> zzeq() {
        try {
            return Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    static int zzf(List<Integer> list) {
        int iZzad;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzkl) {
            zzkl zzklVar = (zzkl) list;
            iZzad = 0;
            while (i3 < size) {
                iZzad += zzjr.zzad(zzklVar.getInt(i3));
                i3++;
            }
        } else {
            iZzad = 0;
            while (i3 < size) {
                iZzad += zzjr.zzad(list.get(i3).intValue());
                i3++;
            }
        }
        return iZzad;
    }

    private static zzmx<?, ?> zzf(boolean z2) {
        try {
            Class<?> clsZzeq = zzeq();
            if (clsZzeq == null) {
                return null;
            }
            return (zzmx) clsZzeq.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z2));
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void zzf(int i3, List<Long> list, zzns zznsVar, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznsVar.zze(i3, list, z2);
    }

    static int zzg(List<Integer> list) {
        int iZzae;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzkl) {
            zzkl zzklVar = (zzkl) list;
            iZzae = 0;
            while (i3 < size) {
                iZzae += zzjr.zzae(zzklVar.getInt(i3));
                i3++;
            }
        } else {
            iZzae = 0;
            while (i3 < size) {
                iZzae += zzjr.zzae(list.get(i3).intValue());
                i3++;
            }
        }
        return iZzae;
    }

    public static void zzg(int i3, List<Long> list, zzns zznsVar, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznsVar.zzl(i3, list, z2);
    }

    public static void zzg(Class<?> cls) {
        Class<?> cls2;
        if (!zzkk.class.isAssignableFrom(cls) && (cls2 = zzuz) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    static int zzh(List<?> list) {
        return list.size() << 2;
    }

    public static void zzh(int i3, List<Integer> list, zzns zznsVar, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznsVar.zza(i3, list, z2);
    }

    static int zzi(List<?> list) {
        return list.size() << 3;
    }

    public static void zzi(int i3, List<Integer> list, zzns zznsVar, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznsVar.zzj(i3, list, z2);
    }

    static int zzj(List<?> list) {
        return list.size();
    }

    public static void zzj(int i3, List<Integer> list, zzns zznsVar, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznsVar.zzm(i3, list, z2);
    }

    public static void zzk(int i3, List<Integer> list, zzns zznsVar, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznsVar.zzb(i3, list, z2);
    }

    public static void zzl(int i3, List<Integer> list, zzns zznsVar, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznsVar.zzk(i3, list, z2);
    }

    public static void zzm(int i3, List<Integer> list, zzns zznsVar, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznsVar.zzh(i3, list, z2);
    }

    public static void zzn(int i3, List<Boolean> list, zzns zznsVar, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznsVar.zzi(i3, list, z2);
    }

    static int zzo(int i3, List<Long> list, boolean z2) {
        if (list.size() == 0) {
            return 0;
        }
        return zza(list) + (list.size() * zzjr.zzab(i3));
    }

    static int zzp(int i3, List<Long> list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzb(list) + (size * zzjr.zzab(i3));
    }

    static int zzq(int i3, List<Long> list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzc(list) + (size * zzjr.zzab(i3));
    }

    static int zzr(int i3, List<Integer> list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzd(list) + (size * zzjr.zzab(i3));
    }

    static int zzs(int i3, List<Integer> list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zze(list) + (size * zzjr.zzab(i3));
    }

    static int zzt(int i3, List<Integer> list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzf(list) + (size * zzjr.zzab(i3));
    }

    static int zzu(int i3, List<Integer> list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzg(list) + (size * zzjr.zzab(i3));
    }

    static int zzv(int i3, List<?> list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzjr.zzj(i3, 0);
    }

    static int zzw(int i3, List<?> list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzjr.zzg(i3, 0L);
    }

    static int zzx(int i3, List<?> list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzjr.zzc(i3, true);
    }
}
