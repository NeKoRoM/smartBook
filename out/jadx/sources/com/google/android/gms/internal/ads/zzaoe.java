package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.math.RoundingMode;

/* JADX INFO: loaded from: classes4.dex */
final class zzaoe implements zzaof {
    private static final int[] zza = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
    private static final int[] zzb = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, TsExtractor.TS_STREAM_TYPE_HDMV_DTS, 143, 157, 173, 190, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};
    private final zzacu zzc;
    private final zzadx zzd;
    private final zzaoi zze;
    private final int zzf;
    private final byte[] zzg;
    private final zzed zzh;
    private final int zzi;
    private final zzad zzj;
    private int zzk;
    private long zzl;
    private int zzm;
    private long zzn;

    public zzaoe(zzacu zzacuVar, zzadx zzadxVar, zzaoi zzaoiVar) throws zzbh {
        this.zzc = zzacuVar;
        this.zzd = zzadxVar;
        this.zze = zzaoiVar;
        int iMax = Math.max(1, zzaoiVar.zzc / 10);
        this.zzi = iMax;
        zzed zzedVar = new zzed(zzaoiVar.zzf);
        zzedVar.zzk();
        int iZzk = zzedVar.zzk();
        this.zzf = iZzk;
        int i3 = zzaoiVar.zzb;
        int i4 = zzaoiVar.zzd;
        int i5 = (((i4 - (i3 * 4)) * 8) / (zzaoiVar.zze * i3)) + 1;
        if (iZzk != i5) {
            throw zzbh.zza("Expected frames per block: " + i5 + "; got: " + iZzk, null);
        }
        int i6 = zzen.zza;
        int i7 = ((iMax + iZzk) - 1) / iZzk;
        this.zzg = new byte[i4 * i7];
        this.zzh = new zzed(i7 * (iZzk + iZzk) * i3);
        int i8 = ((zzaoiVar.zzc * zzaoiVar.zzd) * 8) / iZzk;
        zzab zzabVar = new zzab();
        zzabVar.zzZ(MimeTypes.AUDIO_RAW);
        zzabVar.zzy(i8);
        zzabVar.zzU(i8);
        zzabVar.zzQ((iMax + iMax) * i3);
        zzabVar.zzz(zzaoiVar.zzb);
        zzabVar.zzaa(zzaoiVar.zzc);
        zzabVar.zzT(2);
        this.zzj = zzabVar.zzaf();
    }

    private final int zzd(int i3) {
        int i4 = this.zze.zzb;
        return i3 / (i4 + i4);
    }

    private final int zze(int i3) {
        return (i3 + i3) * this.zze.zzb;
    }

    private final void zzf(int i3) {
        long jZzu = this.zzl + zzen.zzu(this.zzn, 1000000L, this.zze.zzc, RoundingMode.FLOOR);
        int iZze = zze(i3);
        this.zzd.zzs(jZzu, 1, iZze, this.zzm - iZze, null);
        this.zzn += (long) i3;
        this.zzm -= iZze;
    }

    @Override // com.google.android.gms.internal.ads.zzaof
    public final void zza(int i3, long j3) {
        this.zzc.zzO(new zzaol(this.zze, this.zzf, i3, j3));
        this.zzd.zzl(this.zzj);
    }

    @Override // com.google.android.gms.internal.ads.zzaof
    public final void zzb(long j3) {
        this.zzk = 0;
        this.zzl = j3;
        this.zzm = 0;
        this.zzn = 0L;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0040 A[LOOP:0: B:6:0x0025->B:12:0x0040, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:41:0x0046 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x0022 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0027  */
    /* JADX WARN: Code duplicated, block: B:9:0x002b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x003d -> B:4:0x0022). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.google.android.gms.internal.ads.zzaof
    public final boolean zzc(com.google.android.gms.internal.ads.zzacs r21, long r22) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaoe.zzc(com.google.android.gms.internal.ads.zzacs, long):boolean");
    }
}
