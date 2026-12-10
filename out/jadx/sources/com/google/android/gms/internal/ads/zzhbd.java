package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes12.dex */
final class zzhbd {
    public static final /* synthetic */ int zza = 0;
    private static final zzhbn zzb;

    static {
        int i3 = zzhas.zza;
        zzb = new zzhbp();
    }

    public static void zzA(int i3, List list, zzhcc zzhccVar, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhccVar.zzu(i3, list, z2);
    }

    public static void zzB(int i3, List list, zzhcc zzhccVar, zzhbb zzhbbVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((zzgyd) zzhccVar).zzv(i3, list.get(i4), zzhbbVar);
        }
    }

    public static void zzC(int i3, List list, zzhcc zzhccVar, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhccVar.zzy(i3, list, z2);
    }

    public static void zzD(int i3, List list, zzhcc zzhccVar, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhccVar.zzA(i3, list, z2);
    }

    public static void zzE(int i3, List list, zzhcc zzhccVar, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhccVar.zzC(i3, list, z2);
    }

    public static void zzF(int i3, List list, zzhcc zzhccVar, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhccVar.zzE(i3, list, z2);
    }

    public static void zzG(int i3, List list, zzhcc zzhccVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhccVar.zzH(i3, list);
    }

    public static void zzH(int i3, List list, zzhcc zzhccVar, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhccVar.zzJ(i3, list, z2);
    }

    public static void zzI(int i3, List list, zzhcc zzhccVar, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhccVar.zzL(i3, list, z2);
    }

    static boolean zzJ(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    static int zza(List list) {
        int iZzE;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzgyy) {
            zzgyy zzgyyVar = (zzgyy) list;
            iZzE = 0;
            while (i3 < size) {
                iZzE += zzgyc.zzE(zzgyyVar.zzd(i3));
                i3++;
            }
        } else {
            iZzE = 0;
            while (i3 < size) {
                iZzE += zzgyc.zzE(((Integer) list.get(i3)).intValue());
                i3++;
            }
        }
        return iZzE;
    }

    static int zzb(int i3, List list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzgyc.zzD(i3 << 3) + 4);
    }

    static int zzc(List list) {
        return list.size() * 4;
    }

    static int zzd(int i3, List list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzgyc.zzD(i3 << 3) + 8);
    }

    static int zze(List list) {
        return list.size() * 8;
    }

    static int zzf(List list) {
        int iZzE;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzgyy) {
            zzgyy zzgyyVar = (zzgyy) list;
            iZzE = 0;
            while (i3 < size) {
                iZzE += zzgyc.zzE(zzgyyVar.zzd(i3));
                i3++;
            }
        } else {
            iZzE = 0;
            while (i3 < size) {
                iZzE += zzgyc.zzE(((Integer) list.get(i3)).intValue());
                i3++;
            }
        }
        return iZzE;
    }

    static int zzg(List list) {
        int iZzE;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzgzx) {
            zzgzx zzgzxVar = (zzgzx) list;
            iZzE = 0;
            while (i3 < size) {
                iZzE += zzgyc.zzE(zzgzxVar.zza(i3));
                i3++;
            }
        } else {
            iZzE = 0;
            while (i3 < size) {
                iZzE += zzgyc.zzE(((Long) list.get(i3)).longValue());
                i3++;
            }
        }
        return iZzE;
    }

    static int zzh(int i3, Object obj, zzhbb zzhbbVar) {
        int i4 = i3 << 3;
        if (!(obj instanceof zzgzt)) {
            return zzgyc.zzD(i4) + zzgyc.zzA((zzhai) obj, zzhbbVar);
        }
        int iZzD = zzgyc.zzD(i4);
        int iZza = ((zzgzt) obj).zza();
        return iZzD + zzgyc.zzD(iZza) + iZza;
    }

    static int zzi(List list) {
        int iZzD;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzgyy) {
            zzgyy zzgyyVar = (zzgyy) list;
            iZzD = 0;
            while (i3 < size) {
                int iZzd = zzgyyVar.zzd(i3);
                iZzD += zzgyc.zzD((iZzd >> 31) ^ (iZzd + iZzd));
                i3++;
            }
        } else {
            iZzD = 0;
            while (i3 < size) {
                int iIntValue = ((Integer) list.get(i3)).intValue();
                iZzD += zzgyc.zzD((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i3++;
            }
        }
        return iZzD;
    }

    static int zzj(List list) {
        int iZzE;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzgzx) {
            zzgzx zzgzxVar = (zzgzx) list;
            iZzE = 0;
            while (i3 < size) {
                long jZza = zzgzxVar.zza(i3);
                iZzE += zzgyc.zzE((jZza >> 63) ^ (jZza + jZza));
                i3++;
            }
        } else {
            iZzE = 0;
            while (i3 < size) {
                long jLongValue = ((Long) list.get(i3)).longValue();
                iZzE += zzgyc.zzE((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i3++;
            }
        }
        return iZzE;
    }

    static int zzk(List list) {
        int iZzD;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzgyy) {
            zzgyy zzgyyVar = (zzgyy) list;
            iZzD = 0;
            while (i3 < size) {
                iZzD += zzgyc.zzD(zzgyyVar.zzd(i3));
                i3++;
            }
        } else {
            iZzD = 0;
            while (i3 < size) {
                iZzD += zzgyc.zzD(((Integer) list.get(i3)).intValue());
                i3++;
            }
        }
        return iZzD;
    }

    static int zzl(List list) {
        int iZzE;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzgzx) {
            zzgzx zzgzxVar = (zzgzx) list;
            iZzE = 0;
            while (i3 < size) {
                iZzE += zzgyc.zzE(zzgzxVar.zza(i3));
                i3++;
            }
        } else {
            iZzE = 0;
            while (i3 < size) {
                iZzE += zzgyc.zzE(((Long) list.get(i3)).longValue());
                i3++;
            }
        }
        return iZzE;
    }

    public static zzhbn zzm() {
        return zzb;
    }

    static Object zzn(Object obj, int i3, List list, zzgzd zzgzdVar, Object obj2, zzhbn zzhbnVar) {
        if (zzgzdVar == null) {
            return obj2;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i4 = 0;
            for (int i5 = 0; i5 < size; i5++) {
                Integer num = (Integer) list.get(i5);
                int iIntValue = num.intValue();
                if (zzgzdVar.zza(iIntValue)) {
                    if (i5 != i4) {
                        list.set(i4, num);
                    }
                    i4++;
                } else {
                    obj2 = zzo(obj, i3, iIntValue, obj2, zzhbnVar);
                }
            }
            if (i4 != size) {
                list.subList(i4, size).clear();
                return obj2;
            }
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue2 = ((Integer) it.next()).intValue();
                if (!zzgzdVar.zza(iIntValue2)) {
                    obj2 = zzo(obj, i3, iIntValue2, obj2, zzhbnVar);
                    it.remove();
                }
            }
        }
        return obj2;
    }

    static Object zzo(Object obj, int i3, int i4, Object obj2, zzhbn zzhbnVar) {
        if (obj2 == null) {
            obj2 = zzhbnVar.zza(obj);
        }
        zzhbnVar.zzh(obj2, i3, i4);
        return obj2;
    }

    static void zzp(zzgyi zzgyiVar, Object obj, Object obj2) {
        if (((zzgyt) obj2).zza.zza.isEmpty()) {
            return;
        }
        throw null;
    }

    static void zzq(zzhbn zzhbnVar, Object obj, Object obj2) {
        zzgyx zzgyxVar = (zzgyx) obj;
        zzhbo zzhboVarZze = zzgyxVar.zzt;
        zzhbo zzhboVar = ((zzgyx) obj2).zzt;
        if (!zzhbo.zzc().equals(zzhboVar)) {
            if (zzhbo.zzc().equals(zzhboVarZze)) {
                zzhboVarZze = zzhbo.zze(zzhboVarZze, zzhboVar);
            } else {
                zzhboVarZze.zzd(zzhboVar);
            }
        }
        zzgyxVar.zzt = zzhboVarZze;
    }

    public static void zzr(int i3, List list, zzhcc zzhccVar, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhccVar.zzc(i3, list, z2);
    }

    public static void zzs(int i3, List list, zzhcc zzhccVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhccVar.zze(i3, list);
    }

    public static void zzt(int i3, List list, zzhcc zzhccVar, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhccVar.zzg(i3, list, z2);
    }

    public static void zzu(int i3, List list, zzhcc zzhccVar, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhccVar.zzj(i3, list, z2);
    }

    public static void zzv(int i3, List list, zzhcc zzhccVar, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhccVar.zzl(i3, list, z2);
    }

    public static void zzw(int i3, List list, zzhcc zzhccVar, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhccVar.zzn(i3, list, z2);
    }

    public static void zzx(int i3, List list, zzhcc zzhccVar, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhccVar.zzp(i3, list, z2);
    }

    public static void zzy(int i3, List list, zzhcc zzhccVar, zzhbb zzhbbVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((zzgyd) zzhccVar).zzq(i3, list.get(i4), zzhbbVar);
        }
    }

    public static void zzz(int i3, List list, zzhcc zzhccVar, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhccVar.zzs(i3, list, z2);
    }
}
