package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes3.dex */
final class zzfs implements Comparable {
    private long zzc;
    private long zzb = C16907C.TIME_UNSET;
    private final zzed zza = new zzed();

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        zzfs zzfsVar = (zzfs) obj;
        int iCompare = Long.compare(this.zzb, zzfsVar.zzb);
        return iCompare != 0 ? iCompare : Long.compare(this.zzc, zzfsVar.zzc);
    }

    public final void zzc(long j3, long j4, zzed zzedVar) {
        zzdb.zzf(j3 != C16907C.TIME_UNSET);
        this.zzb = j3;
        this.zzc = j4;
        this.zza.zzI(zzedVar.zzb());
        System.arraycopy(zzedVar.zzN(), zzedVar.zzd(), this.zza.zzN(), 0, zzedVar.zzb());
    }
}
