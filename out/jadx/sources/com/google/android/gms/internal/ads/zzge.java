package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class zzge extends IOException {
    public final int zza;

    public zzge(int i3) {
        this.zza = i3;
    }

    public zzge(@Nullable String str, int i3) {
        super(str);
        this.zza = i3;
    }

    public zzge(@Nullable String str, @Nullable Throwable th, int i3) {
        super(str, th);
        this.zza = i3;
    }

    public zzge(@Nullable Throwable th, int i3) {
        super(th);
        this.zza = i3;
    }
}
