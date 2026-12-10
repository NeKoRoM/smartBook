package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Collections;

/* JADX INFO: loaded from: classes5.dex */
final class zzaex extends zzafb {
    private static final int[] zzb = {5512, 11025, 22050, 44100};
    private boolean zzc;
    private boolean zzd;
    private int zze;

    public zzaex(zzadx zzadxVar) {
        super(zzadxVar);
    }

    @Override // com.google.android.gms.internal.ads.zzafb
    protected final boolean zza(zzed zzedVar) throws zzafa {
        if (this.zzc) {
            zzedVar.zzM(1);
        } else {
            int iZzm = zzedVar.zzm();
            int i3 = iZzm >> 4;
            this.zze = i3;
            if (i3 == 2) {
                int i4 = zzb[(iZzm >> 2) & 3];
                zzab zzabVar = new zzab();
                zzabVar.zzZ(MimeTypes.AUDIO_MPEG);
                zzabVar.zzz(1);
                zzabVar.zzaa(i4);
                this.zza.zzl(zzabVar.zzaf());
                this.zzd = true;
            } else if (i3 == 7 || i3 == 8) {
                zzab zzabVar2 = new zzab();
                zzabVar2.zzZ(i3 == 7 ? MimeTypes.AUDIO_ALAW : MimeTypes.AUDIO_MLAW);
                zzabVar2.zzz(1);
                zzabVar2.zzaa(8000);
                this.zza.zzl(zzabVar2.zzaf());
                this.zzd = true;
            } else if (i3 != 10) {
                throw new zzafa("Audio format not supported: " + i3);
            }
            this.zzc = true;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzafb
    protected final boolean zzb(zzed zzedVar, long j3) throws zzbh {
        if (this.zze == 2) {
            int iZzb = zzedVar.zzb();
            this.zza.zzq(zzedVar, iZzb);
            this.zza.zzs(j3, 1, iZzb, 0, null);
            return true;
        }
        int iZzm = zzedVar.zzm();
        if (iZzm != 0 || this.zzd) {
            if (this.zze == 10 && iZzm != 1) {
                return false;
            }
            int iZzb2 = zzedVar.zzb();
            this.zza.zzq(zzedVar, iZzb2);
            this.zza.zzs(j3, 1, iZzb2, 0, null);
            return true;
        }
        int iZzb3 = zzedVar.zzb();
        byte[] bArr = new byte[iZzb3];
        zzedVar.zzH(bArr, 0, iZzb3);
        zzabm zzabmVarZza = zzabo.zza(bArr);
        zzab zzabVar = new zzab();
        zzabVar.zzZ(MimeTypes.AUDIO_AAC);
        zzabVar.zzA(zzabmVarZza.zzc);
        zzabVar.zzz(zzabmVarZza.zzb);
        zzabVar.zzaa(zzabmVarZza.zza);
        zzabVar.zzM(Collections.singletonList(bArr));
        this.zza.zzl(zzabVar.zzaf());
        this.zzd = true;
        return false;
    }
}
