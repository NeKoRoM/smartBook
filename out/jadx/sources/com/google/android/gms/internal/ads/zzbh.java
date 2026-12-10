package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class zzbh extends IOException {
    public final boolean zza;
    public final int zzb;

    protected zzbh(@Nullable String str, @Nullable Throwable th, boolean z2, int i3) {
        super(str, th);
        this.zza = z2;
        this.zzb = i3;
    }

    public static zzbh zza(@Nullable String str, @Nullable Throwable th) {
        return new zzbh(str, th, true, 1);
    }

    public static zzbh zzb(@Nullable String str, @Nullable Throwable th) {
        return new zzbh(str, th, true, 0);
    }

    public static zzbh zzc(@Nullable String str) {
        return new zzbh(str, null, false, 1);
    }

    @Override // java.lang.Throwable
    @Nullable
    public final String getMessage() {
        return super.getMessage() + " {contentIsMalformed=" + this.zza + ", dataType=" + this.zzb + "}";
    }
}
