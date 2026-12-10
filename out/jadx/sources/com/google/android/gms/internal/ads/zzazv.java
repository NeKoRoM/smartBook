package com.google.android.gms.internal.ads;

import androidx.annotation.VisibleForTesting;
import java.util.PriorityQueue;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
public final class zzazv {
    @VisibleForTesting
    static long zza(long j3, int i3) {
        if (i3 == 1) {
            return j3;
        }
        int i4 = i3 >> 1;
        long j4 = (j3 * j3) % 1073807359;
        return ((i3 & 1) == 0 ? zza(j4, i4) : j3 * (zza(j4, i4) % 1073807359)) % 1073807359;
    }

    @VisibleForTesting
    static String zzb(String[] strArr, int i3, int i4) {
        int i5 = i4 + i3;
        if (strArr.length < i5) {
            com.google.android.gms.ads.internal.util.client.zzm.zzg("Unable to construct shingle");
            return "";
        }
        StringBuilder sb = new StringBuilder();
        while (true) {
            int i6 = i5 - 1;
            if (i3 >= i6) {
                sb.append(strArr[i6]);
                return sb.toString();
            }
            sb.append(strArr[i3]);
            sb.append(' ');
            i3++;
        }
    }

    public static void zzc(String[] strArr, int i3, int i4, PriorityQueue priorityQueue) {
        int length = strArr.length;
        if (length < 6) {
            zzd(i3, zze(strArr, 0, length), zzb(strArr, 0, length), length, priorityQueue);
            return;
        }
        long jZze = zze(strArr, 0, 6);
        zzd(i3, jZze, zzb(strArr, 0, 6), 6, priorityQueue);
        int i5 = 1;
        while (true) {
            int length2 = strArr.length;
            if (i5 >= length2 - 5) {
                return;
            }
            long jZza = zzazr.zza(strArr[i5 - 1]);
            long jZza2 = zzazr.zza(strArr[i5 + 5]);
            String strZzb = zzb(strArr, i5, 6);
            jZze = ((((((jZze + 1073807359) - ((zza(16785407L, 5) * ((jZza + 2147483647L) % 1073807359)) % 1073807359)) % 1073807359) * 16785407) % 1073807359) + ((jZza2 + 2147483647L) % 1073807359)) % 1073807359;
            zzd(i3, jZze, strZzb, length2, priorityQueue);
            i5++;
        }
    }

    @VisibleForTesting
    static void zzd(int i3, long j3, String str, int i4, PriorityQueue priorityQueue) {
        zzazu zzazuVar = new zzazu(j3, str, i4);
        if ((priorityQueue.size() != i3 || (((zzazu) priorityQueue.peek()).zzc <= zzazuVar.zzc && ((zzazu) priorityQueue.peek()).zza <= zzazuVar.zza)) && !priorityQueue.contains(zzazuVar)) {
            priorityQueue.add(zzazuVar);
            if (priorityQueue.size() > i3) {
                priorityQueue.poll();
            }
        }
    }

    private static long zze(String[] strArr, int i3, int i4) {
        long jZza = (((long) zzazr.zza(strArr[0])) + 2147483647L) % 1073807359;
        for (int i5 = 1; i5 < i4; i5++) {
            jZza = (((jZza * 16785407) % 1073807359) + ((((long) zzazr.zza(strArr[i5])) + 2147483647L) % 1073807359)) % 1073807359;
        }
        return jZza;
    }
}
