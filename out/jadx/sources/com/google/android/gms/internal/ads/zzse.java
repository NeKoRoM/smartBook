package com.google.android.gms.internal.ads;

import androidx.annotation.IntRange;
import com.google.android.gms.drive.DriveFile;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
final class zzse extends zzhm {
    private long zzg;
    private int zzh;
    private int zzi;

    public zzse() {
        super(2, 0);
        this.zzi = 32;
    }

    @Override // com.google.android.gms.internal.ads.zzhm, com.google.android.gms.internal.ads.zzhg
    public final void zzb() {
        super.zzb();
        this.zzh = 0;
    }

    public final int zzm() {
        return this.zzh;
    }

    public final long zzn() {
        return this.zzg;
    }

    public final void zzo(@IntRange int i3) {
        this.zzi = i3;
    }

    public final boolean zzp(zzhm zzhmVar) {
        ByteBuffer byteBuffer;
        zzdb.zzd(!zzhmVar.zzd(1073741824));
        zzdb.zzd(!zzhmVar.zzd(DriveFile.MODE_READ_ONLY));
        zzdb.zzd(!zzhmVar.zzd(4));
        if (zzq()) {
            if (this.zzh >= this.zzi) {
                return false;
            }
            ByteBuffer byteBuffer2 = zzhmVar.zzc;
            if (byteBuffer2 != null && (byteBuffer = this.zzc) != null && byteBuffer.position() + byteBuffer2.remaining() > 3072000) {
                return false;
            }
        }
        int i3 = this.zzh;
        this.zzh = i3 + 1;
        if (i3 == 0) {
            this.zze = zzhmVar.zze;
            if (zzhmVar.zzd(1)) {
                zzc(1);
            }
        }
        ByteBuffer byteBuffer3 = zzhmVar.zzc;
        if (byteBuffer3 != null) {
            zzj(byteBuffer3.remaining());
            this.zzc.put(byteBuffer3);
        }
        this.zzg = zzhmVar.zze;
        return true;
    }

    public final boolean zzq() {
        return this.zzh > 0;
    }
}
