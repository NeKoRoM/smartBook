package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
final class zzaod {
    private final List zza;
    private final zzadx[] zzb;

    public zzaod(List list) {
        this.zza = list;
        this.zzb = new zzadx[list.size()];
    }

    public final void zza(long j3, zzed zzedVar) {
        if (zzedVar.zzb() < 9) {
            return;
        }
        int iZzg = zzedVar.zzg();
        int iZzg2 = zzedVar.zzg();
        int iZzm = zzedVar.zzm();
        if (iZzg == 434 && iZzg2 == 1195456820 && iZzm == 3) {
            zzacd.zzb(j3, zzedVar, this.zzb);
        }
    }

    public final void zzb(zzacu zzacuVar, zzaoa zzaoaVar) {
        for (int i3 = 0; i3 < this.zzb.length; i3++) {
            zzaoaVar.zzc();
            zzadx zzadxVarZzw = zzacuVar.zzw(zzaoaVar.zza(), 3);
            zzad zzadVar = (zzad) this.zza.get(i3);
            String str = zzadVar.zzo;
            boolean z2 = true;
            if (!MimeTypes.APPLICATION_CEA608.equals(str) && !MimeTypes.APPLICATION_CEA708.equals(str)) {
                z2 = false;
            }
            zzdb.zze(z2, "Invalid closed caption MIME type provided: ".concat(String.valueOf(str)));
            zzab zzabVar = new zzab();
            zzabVar.zzL(zzaoaVar.zzb());
            zzabVar.zzZ(str);
            zzabVar.zzab(zzadVar.zze);
            zzabVar.zzP(zzadVar.zzd);
            zzabVar.zzx(zzadVar.zzH);
            zzabVar.zzM(zzadVar.zzr);
            zzadxVarZzw.zzl(zzabVar.zzaf());
            this.zzb[i3] = zzadxVarZzw;
        }
    }
}
