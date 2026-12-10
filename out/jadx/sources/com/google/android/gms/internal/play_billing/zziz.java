package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class zziz {
    public static final /* synthetic */ int zza = 0;
    private static final zzjj zzb;

    static {
        int i3 = zziu.zza;
        zzb = new zzjl();
    }

    public static void zzA(int i3, List list, zzjw zzjwVar, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjwVar.zzC(i3, list, z2);
    }

    public static void zzB(int i3, List list, zzjw zzjwVar, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjwVar.zzE(i3, list, z2);
    }

    public static void zzC(int i3, List list, zzjw zzjwVar, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjwVar.zzJ(i3, list, z2);
    }

    public static void zzD(int i3, List list, zzjw zzjwVar, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjwVar.zzL(i3, list, z2);
    }

    static boolean zzE(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    static int zza(List list) {
        int iZzA;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzhl) {
            zzhl zzhlVar = (zzhl) list;
            iZzA = 0;
            while (i3 < size) {
                iZzA += zzgr.zzA(zzhlVar.zze(i3));
                i3++;
            }
        } else {
            iZzA = 0;
            while (i3 < size) {
                iZzA += zzgr.zzA(((Integer) list.get(i3)).intValue());
                i3++;
            }
        }
        return iZzA;
    }

    static int zzb(int i3, List list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzgr.zzz(i3 << 3) + 4);
    }

    static int zzc(List list) {
        return list.size() * 4;
    }

    static int zzd(int i3, List list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzgr.zzz(i3 << 3) + 8);
    }

    static int zze(List list) {
        return list.size() * 8;
    }

    static int zzf(List list) {
        int iZzA;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzhl) {
            zzhl zzhlVar = (zzhl) list;
            iZzA = 0;
            while (i3 < size) {
                iZzA += zzgr.zzA(zzhlVar.zze(i3));
                i3++;
            }
        } else {
            iZzA = 0;
            while (i3 < size) {
                iZzA += zzgr.zzA(((Integer) list.get(i3)).intValue());
                i3++;
            }
        }
        return iZzA;
    }

    static int zzg(List list) {
        int iZzA;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzib) {
            zzib zzibVar = (zzib) list;
            iZzA = 0;
            while (i3 < size) {
                iZzA += zzgr.zzA(zzibVar.zze(i3));
                i3++;
            }
        } else {
            iZzA = 0;
            while (i3 < size) {
                iZzA += zzgr.zzA(((Long) list.get(i3)).longValue());
                i3++;
            }
        }
        return iZzA;
    }

    static int zzh(int i3, Object obj, zzix zzixVar) {
        int i4 = i3 << 3;
        if (!(obj instanceof zzhx)) {
            return zzgr.zzz(i4) + zzgr.zzx((zzim) obj, zzixVar);
        }
        int iZzz = zzgr.zzz(i4);
        int iZza = ((zzhx) obj).zza();
        return iZzz + zzgr.zzz(iZza) + iZza;
    }

    static int zzi(List list) {
        int iZzz;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzhl) {
            zzhl zzhlVar = (zzhl) list;
            iZzz = 0;
            while (i3 < size) {
                int iZze = zzhlVar.zze(i3);
                iZzz += zzgr.zzz((iZze >> 31) ^ (iZze + iZze));
                i3++;
            }
        } else {
            iZzz = 0;
            while (i3 < size) {
                int iIntValue = ((Integer) list.get(i3)).intValue();
                iZzz += zzgr.zzz((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i3++;
            }
        }
        return iZzz;
    }

    static int zzj(List list) {
        int iZzA;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzib) {
            zzib zzibVar = (zzib) list;
            iZzA = 0;
            while (i3 < size) {
                long jZze = zzibVar.zze(i3);
                iZzA += zzgr.zzA((jZze >> 63) ^ (jZze + jZze));
                i3++;
            }
        } else {
            iZzA = 0;
            while (i3 < size) {
                long jLongValue = ((Long) list.get(i3)).longValue();
                iZzA += zzgr.zzA((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i3++;
            }
        }
        return iZzA;
    }

    static int zzk(List list) {
        int iZzz;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzhl) {
            zzhl zzhlVar = (zzhl) list;
            iZzz = 0;
            while (i3 < size) {
                iZzz += zzgr.zzz(zzhlVar.zze(i3));
                i3++;
            }
        } else {
            iZzz = 0;
            while (i3 < size) {
                iZzz += zzgr.zzz(((Integer) list.get(i3)).intValue());
                i3++;
            }
        }
        return iZzz;
    }

    static int zzl(List list) {
        int iZzA;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzib) {
            zzib zzibVar = (zzib) list;
            iZzA = 0;
            while (i3 < size) {
                iZzA += zzgr.zzA(zzibVar.zze(i3));
                i3++;
            }
        } else {
            iZzA = 0;
            while (i3 < size) {
                iZzA += zzgr.zzA(((Long) list.get(i3)).longValue());
                i3++;
            }
        }
        return iZzA;
    }

    public static zzjj zzm() {
        return zzb;
    }

    static Object zzn(Object obj, int i3, int i4, Object obj2, zzjj zzjjVar) {
        Object obj3 = obj2;
        if (obj2 == null) {
            zzhk zzhkVar = (zzhk) obj;
            zzjk zzjkVar = zzhkVar.zzc;
            obj3 = zzjkVar;
            if (zzjkVar == zzjk.zzc()) {
                zzjk zzjkVarZzf = zzjk.zzf();
                zzhkVar.zzc = zzjkVarZzf;
                obj3 = zzjkVarZzf;
            }
        }
        ((zzjk) obj3).zzj(i3 << 3, Long.valueOf(i4));
        return obj3;
    }

    static void zzo(zzgx zzgxVar, Object obj, Object obj2) {
        if (((zzhh) obj2).zzb.zza.isEmpty()) {
            return;
        }
        throw null;
    }

    static void zzp(zzjj zzjjVar, Object obj, Object obj2) {
        zzhk zzhkVar = (zzhk) obj;
        zzjk zzjkVarZze = zzhkVar.zzc;
        zzjk zzjkVar = ((zzhk) obj2).zzc;
        if (!zzjk.zzc().equals(zzjkVar)) {
            if (zzjk.zzc().equals(zzjkVarZze)) {
                zzjkVarZze = zzjk.zze(zzjkVarZze, zzjkVar);
            } else {
                zzjkVarZze.zzd(zzjkVar);
            }
        }
        zzhkVar.zzc = zzjkVarZze;
    }

    public static void zzq(int i3, List list, zzjw zzjwVar, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjwVar.zzc(i3, list, z2);
    }

    public static void zzr(int i3, List list, zzjw zzjwVar, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjwVar.zzg(i3, list, z2);
    }

    public static void zzs(int i3, List list, zzjw zzjwVar, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjwVar.zzj(i3, list, z2);
    }

    public static void zzt(int i3, List list, zzjw zzjwVar, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjwVar.zzl(i3, list, z2);
    }

    public static void zzu(int i3, List list, zzjw zzjwVar, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjwVar.zzn(i3, list, z2);
    }

    public static void zzv(int i3, List list, zzjw zzjwVar, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjwVar.zzp(i3, list, z2);
    }

    public static void zzw(int i3, List list, zzjw zzjwVar, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjwVar.zzs(i3, list, z2);
    }

    public static void zzx(int i3, List list, zzjw zzjwVar, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjwVar.zzu(i3, list, z2);
    }

    public static void zzy(int i3, List list, zzjw zzjwVar, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjwVar.zzy(i3, list, z2);
    }

    public static void zzz(int i3, List list, zzjw zzjwVar, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjwVar.zzA(i3, list, z2);
    }
}
