package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Arrays;
import okhttp3.internal.http2.Settings;

/* JADX INFO: loaded from: classes6.dex */
public final class zzys {
    private int zza;
    private int zzb;
    private int zzc = 0;
    private zzyl[] zzd = new zzyl[100];

    public zzys(boolean z2, int i3) {
    }

    public final synchronized int zza() {
        return this.zzb * 65536;
    }

    public final synchronized zzyl zzb() {
        zzyl zzylVar;
        try {
            this.zzb++;
            int i3 = this.zzc;
            if (i3 > 0) {
                zzyl[] zzylVarArr = this.zzd;
                int i4 = i3 - 1;
                this.zzc = i4;
                zzylVar = zzylVarArr[i4];
                if (zzylVar == null) {
                    throw null;
                }
                zzylVarArr[i4] = null;
            } else {
                zzylVar = new zzyl(new byte[65536], 0);
                int i5 = this.zzb;
                zzyl[] zzylVarArr2 = this.zzd;
                int length = zzylVarArr2.length;
                if (i5 > length) {
                    this.zzd = (zzyl[]) Arrays.copyOf(zzylVarArr2, length + length);
                    return zzylVar;
                }
            }
            return zzylVar;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void zzc(zzyl zzylVar) {
        zzyl[] zzylVarArr = this.zzd;
        int i3 = this.zzc;
        this.zzc = i3 + 1;
        zzylVarArr[i3] = zzylVar;
        this.zzb--;
        notifyAll();
    }

    public final synchronized void zzd(@Nullable zzym zzymVar) {
        while (zzymVar != null) {
            try {
                zzyl[] zzylVarArr = this.zzd;
                int i3 = this.zzc;
                this.zzc = i3 + 1;
                zzylVarArr[i3] = zzymVar.zzc();
                this.zzb--;
                zzymVar = zzymVar.zzd();
            } catch (Throwable th) {
                throw th;
            }
        }
        notifyAll();
    }

    public final synchronized void zze() {
        zzf(0);
    }

    public final synchronized void zzf(int i3) {
        int i4 = this.zza;
        this.zza = i3;
        if (i3 < i4) {
            zzg();
        }
    }

    public final synchronized void zzg() {
        int i3 = this.zza;
        int i4 = zzen.zza;
        int iMax = Math.max(0, ((i3 + Settings.DEFAULT_INITIAL_WINDOW_SIZE) / 65536) - this.zzb);
        int i5 = this.zzc;
        if (iMax >= i5) {
            return;
        }
        Arrays.fill(this.zzd, iMax, i5, (Object) null);
        this.zzc = iMax;
    }
}
