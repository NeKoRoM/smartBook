package com.google.android.gms.internal.ads;

import android.util.Pair;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzaok {
    public static Pair zza(zzacs zzacsVar) throws IOException {
        zzacsVar.zzj();
        zzaoj zzaojVarZzd = zzd(1684108385, zzacsVar, new zzed(8));
        zzacsVar.zzk(8);
        return Pair.create(Long.valueOf(zzacsVar.zzf()), Long.valueOf(zzaojVarZzd.zzb));
    }

    public static zzaoi zzb(zzacs zzacsVar) throws IOException {
        byte[] bArr;
        zzed zzedVar = new zzed(16);
        zzaoj zzaojVarZzd = zzd(1718449184, zzacsVar, zzedVar);
        zzdb.zzf(zzaojVarZzd.zzb >= 16);
        zzacsVar.zzh(zzedVar.zzN(), 0, 16);
        zzedVar.zzL(0);
        int iZzk = zzedVar.zzk();
        int iZzk2 = zzedVar.zzk();
        int iZzj = zzedVar.zzj();
        int iZzj2 = zzedVar.zzj();
        int iZzk3 = zzedVar.zzk();
        int iZzk4 = zzedVar.zzk();
        int i3 = ((int) zzaojVarZzd.zzb) - 16;
        if (i3 > 0) {
            bArr = new byte[i3];
            zzacsVar.zzh(bArr, 0, i3);
        } else {
            bArr = zzen.zzf;
        }
        byte[] bArr2 = bArr;
        zzacsVar.zzk((int) (zzacsVar.zze() - zzacsVar.zzf()));
        return new zzaoi(iZzk, iZzk2, iZzj, iZzj2, iZzk3, iZzk4, bArr2);
    }

    public static boolean zzc(zzacs zzacsVar) throws IOException {
        zzed zzedVar = new zzed(8);
        int i3 = zzaoj.zza(zzacsVar, zzedVar).zza;
        if (i3 != 1380533830 && i3 != 1380333108) {
            return false;
        }
        zzacsVar.zzh(zzedVar.zzN(), 0, 4);
        zzedVar.zzL(0);
        int iZzg = zzedVar.zzg();
        if (iZzg == 1463899717) {
            return true;
        }
        zzdt.zzc("WavHeaderReader", "Unsupported form type: " + iZzg);
        return false;
    }

    private static zzaoj zzd(int i3, zzacs zzacsVar, zzed zzedVar) throws IOException {
        zzaoj zzaojVarZza = zzaoj.zza(zzacsVar, zzedVar);
        while (true) {
            int i4 = zzaojVarZza.zza;
            if (i4 == i3) {
                return zzaojVarZza;
            }
            zzdt.zzf("WavHeaderReader", "Ignoring unknown WAV chunk: " + i4);
            long j3 = zzaojVarZza.zzb;
            long j4 = 8 + j3;
            if ((1 & j3) != 0) {
                j4 = 9 + j3;
            }
            if (j4 > 2147483647L) {
                throw zzbh.zzc("Chunk is too large (~2GB+) to skip; id: " + zzaojVarZza.zza);
            }
            zzacsVar.zzk((int) j4);
            zzaojVarZza = zzaoj.zza(zzacsVar, zzedVar);
        }
    }
}
