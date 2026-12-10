package com.google.android.gms.internal.ads;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public final class zzajd {
    private static final int[] zza = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};

    @Nullable
    public static zzadu zza(zzacs zzacsVar) throws IOException {
        return zzc(zzacsVar, true, false);
    }

    @Nullable
    public static zzadu zzb(zzacs zzacsVar, boolean z2) throws IOException {
        return zzc(zzacsVar, false, z2);
    }

    @Nullable
    private static zzadu zzc(zzacs zzacsVar, boolean z2, boolean z3) throws IOException {
        long jZzt;
        int i3;
        int[] iArr;
        long jZzd = zzacsVar.zzd();
        long j3 = PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        long j4 = -1;
        if (jZzd != -1 && jZzd <= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
            j3 = jZzd;
        }
        zzed zzedVar = new zzed(64);
        int i4 = (int) j3;
        int i5 = 0;
        int i6 = 0;
        boolean z4 = false;
        while (i6 < i4) {
            zzedVar.zzI(8);
            if (!zzacsVar.zzm(zzedVar.zzN(), i5, 8, true)) {
                break;
            }
            long jZzu = zzedVar.zzu();
            int iZzg = zzedVar.zzg();
            if (jZzu == 1) {
                zzacsVar.zzh(zzedVar.zzN(), 8, 8);
                i3 = 16;
                zzedVar.zzK(16);
                jZzt = zzedVar.zzt();
            } else {
                if (jZzu == 0) {
                    long jZzd2 = zzacsVar.zzd();
                    if (jZzd2 != j4) {
                        jZzu = (jZzd2 - zzacsVar.zze()) + 8;
                    }
                }
                jZzt = jZzu;
                i3 = 8;
            }
            long j5 = i3;
            if (jZzt < j5) {
                return new zzaic(iZzg, jZzt, i3);
            }
            i6 += i3;
            if (iZzg == 1836019574) {
                i4 += (int) jZzt;
                if (jZzd != -1 && i4 > jZzd) {
                    i4 = (int) jZzd;
                }
                i5 = 0;
            } else {
                if (iZzg == 1836019558 || iZzg == 1836475768) {
                    i5 = 1;
                    break;
                }
                z4 |= !(iZzg != 1835295092);
                long j6 = jZzd;
                int i7 = i4;
                if ((((long) i6) + jZzt) - j5 >= i7) {
                    i5 = 0;
                    break;
                }
                int i8 = (int) (jZzt - j5);
                i6 += i8;
                if (iZzg != 1718909296) {
                    i5 = 0;
                    if (i8 != 0) {
                        zzacsVar.zzg(i8);
                    }
                } else {
                    if (i8 < 8) {
                        return new zzaic(1718909296, i8, 8);
                    }
                    zzedVar.zzI(i8);
                    i5 = 0;
                    zzacsVar.zzh(zzedVar.zzN(), 0, i8);
                    int iZzg2 = zzedVar.zzg();
                    boolean zZzd = zzd(iZzg2, z3) | z4;
                    zzedVar.zzM(4);
                    int iZzb = zzedVar.zzb() / 4;
                    if (zZzd || iZzb <= 0) {
                        iArr = null;
                    } else {
                        iArr = new int[iZzb];
                        for (int i9 = 0; i9 < iZzb; i9++) {
                            int iZzg3 = zzedVar.zzg();
                            iArr[i9] = iZzg3;
                            if (zzd(iZzg3, z3)) {
                                zZzd = true;
                                break;
                            }
                        }
                    }
                    if (!zZzd) {
                        return new zzaji(iZzg2, iArr);
                    }
                    z4 = zZzd;
                }
                i4 = i7;
                jZzd = j6;
            }
            j4 = -1;
        }
        if (!z4) {
            return zzaiz.zza;
        }
        if (z2 != i5) {
            return i5 != 0 ? zzaiu.zza : zzaiu.zzb;
        }
        return null;
    }

    private static boolean zzd(int i3, boolean z2) {
        if ((i3 >>> 8) == 3368816) {
            return true;
        }
        if (i3 == 1751476579) {
            if (z2) {
                return true;
            }
            i3 = 1751476579;
        }
        int[] iArr = zza;
        for (int i4 = 0; i4 < 29; i4++) {
            if (iArr[i4] == i3) {
                return true;
            }
        }
        return false;
    }
}
