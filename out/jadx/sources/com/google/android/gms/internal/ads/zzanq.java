package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class zzanq {
    private final List zza;
    private final zzadx[] zzb;
    private final zzft zzc = new zzft(new zzfr() { // from class: com.google.android.gms.internal.ads.zzanp
        @Override // com.google.android.gms.internal.ads.zzfr
        public final void zza(long j3, zzed zzedVar) {
            this.zza.zzd(j3, zzedVar);
        }
    });

    public zzanq(List list) {
        this.zza = list;
        this.zzb = new zzadx[list.size()];
    }

    public final void zza(long j3, zzed zzedVar) {
        this.zzc.zzb(j3, zzedVar);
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
            String strZzb = zzadVar.zza;
            if (strZzb == null) {
                strZzb = zzaoaVar.zzb();
            }
            zzab zzabVar = new zzab();
            zzabVar.zzL(strZzb);
            zzabVar.zzZ(str);
            zzabVar.zzab(zzadVar.zze);
            zzabVar.zzP(zzadVar.zzd);
            zzabVar.zzx(zzadVar.zzH);
            zzabVar.zzM(zzadVar.zzr);
            zzadxVarZzw.zzl(zzabVar.zzaf());
            this.zzb[i3] = zzadxVarZzw;
        }
    }

    public final void zzc() {
        this.zzc.zzc();
    }

    final /* synthetic */ void zzd(long j3, zzed zzedVar) {
        zzacd.zza(j3, zzedVar, this.zzb);
    }

    public final void zze(int i3) {
        this.zzc.zzd(i3);
    }
}
