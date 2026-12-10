package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class zzalo implements zzaki {
    private final zzed zza = new zzed();

    @Override // com.google.android.gms.internal.ads.zzaki
    public final void zza(byte[] bArr, int i3, int i4, zzakh zzakhVar, zzdg zzdgVar) {
        zzct zzctVarZzp;
        this.zza.zzJ(bArr, i4 + i3);
        this.zza.zzL(i3);
        ArrayList arrayList = new ArrayList();
        while (true) {
            zzed zzedVar = this.zza;
            if (zzedVar.zzb() <= 0) {
                zzdgVar.zza(new zzaka(arrayList, C16907C.TIME_UNSET, C16907C.TIME_UNSET));
                return;
            }
            zzdb.zze(zzedVar.zzb() >= 8, "Incomplete Mp4Webvtt Top Level box header found.");
            zzed zzedVar2 = this.zza;
            int iZzg = zzedVar2.zzg() - 8;
            if (zzedVar2.zzg() == 1987343459) {
                zzed zzedVar3 = this.zza;
                CharSequence charSequenceZza = null;
                zzcr zzcrVarZzb = null;
                while (iZzg > 0) {
                    zzdb.zze(iZzg >= 8, "Incomplete vtt cue box header found.");
                    int iZzg2 = zzedVar3.zzg();
                    int iZzg3 = zzedVar3.zzg();
                    int i5 = iZzg - 8;
                    int i6 = iZzg2 - 8;
                    String strZzC = zzen.zzC(zzedVar3.zzN(), zzedVar3.zzd(), i6);
                    zzedVar3.zzM(i6);
                    if (iZzg3 == 1937011815) {
                        zzcrVarZzb = zzaly.zzb(strZzC);
                    } else if (iZzg3 == 1885436268) {
                        charSequenceZza = zzaly.zza(null, strZzC.trim(), Collections.emptyList());
                    }
                    iZzg = i5 - i6;
                }
                if (charSequenceZza == null) {
                    charSequenceZza = "";
                }
                if (zzcrVarZzb != null) {
                    zzcrVarZzb.zzl(charSequenceZza);
                    zzctVarZzp = zzcrVarZzb.zzp();
                } else {
                    zzalw zzalwVar = new zzalw();
                    zzalwVar.zzc = charSequenceZza;
                    zzctVarZzp = zzalwVar.zza().zzp();
                }
                arrayList.add(zzctVarZzp);
            } else {
                this.zza.zzM(iZzg);
            }
        }
    }
}
