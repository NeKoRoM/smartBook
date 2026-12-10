package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes13.dex */
final class zzakl implements zzadx {
    private final zzadx zza;
    private final zzakg zzb;

    @Nullable
    private zzaki zzg;
    private zzad zzh;
    private int zzd = 0;
    private int zze = 0;
    private byte[] zzf = zzen.zzf;
    private final zzed zzc = new zzed();

    public zzakl(zzadx zzadxVar, zzakg zzakgVar) {
        this.zza = zzadxVar;
        this.zzb = zzakgVar;
    }

    private final void zzb(int i3) {
        int length = this.zzf.length;
        int i4 = this.zze;
        if (length - i4 >= i3) {
            return;
        }
        int i5 = i4 - this.zzd;
        int iMax = Math.max(i5 + i5, i3 + i5);
        byte[] bArr = this.zzf;
        byte[] bArr2 = iMax <= bArr.length ? bArr : new byte[iMax];
        System.arraycopy(bArr, this.zzd, bArr2, 0, i5);
        this.zzd = 0;
        this.zze = i5;
        this.zzf = bArr2;
    }

    final /* synthetic */ void zza(long j3, int i3, zzaka zzakaVar) {
        zzdb.zzb(this.zzh);
        zzfzo zzfzoVar = zzakaVar.zza;
        long j4 = zzakaVar.zzc;
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(zzfzoVar.size());
        Iterator<E> it = zzfzoVar.iterator();
        while (it.hasNext()) {
            arrayList.add(((zzct) it.next()).zza());
        }
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("c", arrayList);
        bundle.putLong(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, j4);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeBundle(bundle);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        zzed zzedVar = this.zzc;
        int length = bArrMarshall.length;
        zzedVar.zzJ(bArrMarshall, length);
        this.zza.zzq(this.zzc, length);
        long j5 = zzakaVar.zzb;
        if (j5 == C16907C.TIME_UNSET) {
            zzdb.zzf(this.zzh.zzt == Long.MAX_VALUE);
        } else {
            long j6 = this.zzh.zzt;
            j3 = j6 == Long.MAX_VALUE ? j3 + j5 : j5 + j6;
        }
        this.zza.zzs(j3, i3, length, 0, null);
    }

    @Override // com.google.android.gms.internal.ads.zzadx
    public final /* synthetic */ int zzf(zzn zznVar, int i3, boolean z2) {
        return zzadv.zza(this, zznVar, i3, z2);
    }

    @Override // com.google.android.gms.internal.ads.zzadx
    public final int zzg(zzn zznVar, int i3, boolean z2, int i4) throws IOException {
        if (this.zzg == null) {
            return this.zza.zzg(zznVar, i3, z2, 0);
        }
        zzb(i3);
        int iZza = zznVar.zza(this.zzf, this.zze, i3);
        if (iZza != -1) {
            this.zze += iZza;
            return iZza;
        }
        if (z2) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // com.google.android.gms.internal.ads.zzadx
    public final void zzl(zzad zzadVar) {
        String str = zzadVar.zzo;
        str.getClass();
        zzdb.zzd(zzbg.zzb(str) == 3);
        if (!zzadVar.equals(this.zzh)) {
            this.zzh = zzadVar;
            this.zzg = this.zzb.zzc(zzadVar) ? this.zzb.zzb(zzadVar) : null;
        }
        if (this.zzg == null) {
            this.zza.zzl(zzadVar);
            return;
        }
        zzadx zzadxVar = this.zza;
        zzab zzabVarZzb = zzadVar.zzb();
        zzabVarZzb.zzZ("application/x-media3-cues");
        zzabVarZzb.zzA(zzadVar.zzo);
        zzabVarZzb.zzad(Long.MAX_VALUE);
        zzabVarZzb.zzE(this.zzb.zza(zzadVar));
        zzadxVar.zzl(zzabVarZzb.zzaf());
    }

    @Override // com.google.android.gms.internal.ads.zzadx
    public final /* synthetic */ void zzq(zzed zzedVar, int i3) {
        zzadv.zzb(this, zzedVar, i3);
    }

    @Override // com.google.android.gms.internal.ads.zzadx
    public final void zzr(zzed zzedVar, int i3, int i4) {
        if (this.zzg == null) {
            this.zza.zzr(zzedVar, i3, i4);
            return;
        }
        zzb(i3);
        zzedVar.zzH(this.zzf, this.zze, i3);
        this.zze += i3;
    }

    @Override // com.google.android.gms.internal.ads.zzadx
    public final void zzs(final long j3, final int i3, int i4, int i5, @Nullable zzadw zzadwVar) {
        if (this.zzg == null) {
            this.zza.zzs(j3, i3, i4, i5, zzadwVar);
            return;
        }
        zzdb.zze(zzadwVar == null, "DRM on subtitles is not supported");
        int i6 = (this.zze - i5) - i4;
        this.zzg.zza(this.zzf, i6, i4, zzakh.zza(), new zzdg() { // from class: com.google.android.gms.internal.ads.zzakk
            @Override // com.google.android.gms.internal.ads.zzdg
            public final void zza(Object obj) {
                this.zza.zza(j3, i3, (zzaka) obj);
            }
        });
        int i7 = i6 + i4;
        this.zzd = i7;
        if (i7 == this.zze) {
            this.zzd = 0;
            this.zze = 0;
        }
    }
}
