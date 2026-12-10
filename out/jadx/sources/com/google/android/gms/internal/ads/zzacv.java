package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.EOFException;
import java.io.IOException;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: loaded from: classes7.dex */
public final class zzacv {
    public static int zza(zzacs zzacsVar, byte[] bArr, int i3, int i4) throws IOException {
        int i5 = 0;
        while (i5 < i4) {
            int iZzb = zzacsVar.zzb(bArr, i3 + i5, i4 - i5);
            if (iZzb == -1) {
                break;
            }
            i5 += iZzb;
        }
        return i5;
    }

    @Pure
    public static void zzb(boolean z2, @Nullable String str) throws zzbh {
        if (!z2) {
            throw zzbh.zza(str, null);
        }
    }

    public static boolean zzc(zzacs zzacsVar, byte[] bArr, int i3, int i4, boolean z2) throws IOException {
        try {
            return zzacsVar.zzm(bArr, 0, i4, z2);
        } catch (EOFException e3) {
            if (z2) {
                return false;
            }
            throw e3;
        }
    }

    public static boolean zzd(zzacs zzacsVar, byte[] bArr, int i3, int i4) throws IOException {
        try {
            zzacsVar.zzi(bArr, i3, i4);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    public static boolean zze(zzacs zzacsVar, int i3) throws IOException {
        try {
            zzacsVar.zzk(i3);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }
}
