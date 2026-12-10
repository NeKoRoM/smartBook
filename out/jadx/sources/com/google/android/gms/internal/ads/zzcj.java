package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class zzcj {
    private final zzfzo zza;
    private final List zzb = new ArrayList();
    private ByteBuffer[] zzc = new ByteBuffer[0];
    private boolean zzd;

    public zzcj(zzfzo zzfzoVar) {
        this.zza = zzfzoVar;
        zzck zzckVar = zzck.zza;
        this.zzd = false;
    }

    private final int zzi() {
        return this.zzc.length - 1;
    }

    private final void zzj(ByteBuffer byteBuffer) {
        boolean z2;
        do {
            z2 = false;
            for (int i3 = 0; i3 <= zzi(); i3++) {
                if (!this.zzc[i3].hasRemaining()) {
                    zzcm zzcmVar = (zzcm) this.zzb.get(i3);
                    if (!zzcmVar.zzh()) {
                        ByteBuffer byteBuffer2 = i3 > 0 ? this.zzc[i3 - 1] : byteBuffer.hasRemaining() ? byteBuffer : zzcm.zza;
                        long jRemaining = byteBuffer2.remaining();
                        zzcmVar.zze(byteBuffer2);
                        this.zzc[i3] = zzcmVar.zzb();
                        boolean z3 = true;
                        if (jRemaining - ((long) byteBuffer2.remaining()) <= 0 && !this.zzc[i3].hasRemaining()) {
                            z3 = false;
                        }
                        z2 |= z3;
                    } else if (!this.zzc[i3].hasRemaining() && i3 < zzi()) {
                        ((zzcm) this.zzb.get(i3 + 1)).zzd();
                    }
                }
            }
        } while (z2);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzcj)) {
            return false;
        }
        zzcj zzcjVar = (zzcj) obj;
        if (this.zza.size() != zzcjVar.zza.size()) {
            return false;
        }
        for (int i3 = 0; i3 < this.zza.size(); i3++) {
            if (this.zza.get(i3) != zzcjVar.zza.get(i3)) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final zzck zza(zzck zzckVar) throws zzcl {
        if (zzckVar.equals(zzck.zza)) {
            throw new zzcl("Unhandled input format:", zzckVar);
        }
        for (int i3 = 0; i3 < this.zza.size(); i3++) {
            zzcm zzcmVar = (zzcm) this.zza.get(i3);
            zzck zzckVarZza = zzcmVar.zza(zzckVar);
            if (zzcmVar.zzg()) {
                zzdb.zzf(!zzckVarZza.equals(zzck.zza));
                zzckVar = zzckVarZza;
            }
        }
        return zzckVar;
    }

    public final ByteBuffer zzb() {
        if (!zzh()) {
            return zzcm.zza;
        }
        ByteBuffer byteBuffer = this.zzc[zzi()];
        if (byteBuffer.hasRemaining()) {
            return byteBuffer;
        }
        zzj(zzcm.zza);
        return this.zzc[zzi()];
    }

    public final void zzc() {
        this.zzb.clear();
        this.zzd = false;
        for (int i3 = 0; i3 < this.zza.size(); i3++) {
            zzcm zzcmVar = (zzcm) this.zza.get(i3);
            zzcmVar.zzc();
            if (zzcmVar.zzg()) {
                this.zzb.add(zzcmVar);
            }
        }
        this.zzc = new ByteBuffer[this.zzb.size()];
        for (int i4 = 0; i4 <= zzi(); i4++) {
            this.zzc[i4] = ((zzcm) this.zzb.get(i4)).zzb();
        }
    }

    public final void zzd() {
        if (!zzh() || this.zzd) {
            return;
        }
        this.zzd = true;
        ((zzcm) this.zzb.get(0)).zzd();
    }

    public final void zze(ByteBuffer byteBuffer) {
        if (!zzh() || this.zzd) {
            return;
        }
        zzj(byteBuffer);
    }

    public final void zzf() {
        for (int i3 = 0; i3 < this.zza.size(); i3++) {
            zzcm zzcmVar = (zzcm) this.zza.get(i3);
            zzcmVar.zzc();
            zzcmVar.zzf();
        }
        this.zzc = new ByteBuffer[0];
        zzck zzckVar = zzck.zza;
        this.zzd = false;
    }

    public final boolean zzg() {
        return this.zzd && ((zzcm) this.zzb.get(zzi())).zzh() && !this.zzc[zzi()].hasRemaining();
    }

    public final boolean zzh() {
        return !this.zzb.isEmpty();
    }
}
