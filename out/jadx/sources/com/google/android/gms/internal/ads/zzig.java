package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzig extends zzbi {
    public final int zzc;

    @Nullable
    public final String zzd;
    public final int zze;

    @Nullable
    public final zzad zzf;
    public final int zzg;

    @Nullable
    public final zzur zzh;
    final boolean zzi;

    static {
        Integer.toString(1001, 36);
        Integer.toString(1002, 36);
        Integer.toString(1003, 36);
        Integer.toString(1004, 36);
        Integer.toString(1005, 36);
        Integer.toString(1006, 36);
    }

    private zzig(int i3, Throwable th, int i4) {
        this(i3, th, null, i4, null, -1, null, 4, false);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private zzig(int i3, @Nullable Throwable th, @Nullable String str, int i4, @Nullable String str2, int i5, @Nullable zzad zzadVar, int i6, boolean z2) {
        String str3;
        String str4;
        if (i3 == 0) {
            str3 = "Source error";
        } else if (i3 != 1) {
            str3 = "Unexpected runtime error";
        } else {
            String strValueOf = String.valueOf(zzadVar);
            int i7 = zzen.zza;
            if (i6 == 0) {
                str4 = "NO";
            } else if (i6 == 1) {
                str4 = "NO_UNSUPPORTED_TYPE";
            } else if (i6 == 2) {
                str4 = "NO_UNSUPPORTED_DRM";
            } else if (i6 == 3) {
                str4 = "NO_EXCEEDS_CAPABILITIES";
            } else {
                if (i6 != 4) {
                    throw new IllegalStateException();
                }
                str4 = "YES";
            }
            str3 = str2 + " error, index=" + i5 + ", format=" + strValueOf + ", format_supported=" + str4;
        }
        this(TextUtils.isEmpty(null) ? str3 : str3.concat(": null"), th, i4, i3, str2, i5, zzadVar, i6, null, SystemClock.elapsedRealtime(), z2);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0022  */
    private zzig(String str, @Nullable Throwable th, int i3, int i4, @Nullable String str2, int i5, @Nullable zzad zzadVar, int i6, @Nullable zzur zzurVar, long j3, boolean z2) {
        int i7;
        boolean z3;
        super(str, th, i3, Bundle.EMPTY, j3);
        if (z2) {
            i7 = i4;
            if (i7 == 1) {
                i7 = 1;
            } else {
                z3 = false;
            }
            zzdb.zzd(z3);
            zzdb.zzd(th != null);
            this.zzc = i7;
            this.zzd = str2;
            this.zze = i5;
            this.zzf = zzadVar;
            this.zzg = i6;
            this.zzh = zzurVar;
            this.zzi = z2;
        }
        i7 = i4;
        z3 = true;
        zzdb.zzd(z3);
        zzdb.zzd(th != null);
        this.zzc = i7;
        this.zzd = str2;
        this.zze = i5;
        this.zzf = zzadVar;
        this.zzg = i6;
        this.zzh = zzurVar;
        this.zzi = z2;
    }

    public static zzig zzb(Throwable th, String str, int i3, @Nullable zzad zzadVar, int i4, boolean z2, int i5) {
        return new zzig(1, th, null, i5, str, i3, zzadVar, zzadVar == null ? 4 : i4, z2);
    }

    public static zzig zzc(IOException iOException, int i3) {
        return new zzig(0, iOException, i3);
    }

    public static zzig zzd(RuntimeException runtimeException, int i3) {
        return new zzig(2, runtimeException, i3);
    }

    @CheckResult
    final zzig zza(@Nullable zzur zzurVar) {
        String message = getMessage();
        int i3 = zzen.zza;
        return new zzig(message, getCause(), this.zza, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, zzurVar, this.zzb, this.zzi);
    }
}
