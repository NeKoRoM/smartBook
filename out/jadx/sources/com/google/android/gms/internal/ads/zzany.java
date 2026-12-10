package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.json.mediationsdk.metadata.C13781a;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes11.dex */
public final class zzany {
    public final int zza;

    @Nullable
    public final String zzb;
    public final int zzc;
    public final List zzd;
    public final byte[] zze;

    public zzany(int i3, @Nullable String str, int i4, @Nullable List list, byte[] bArr) {
        this.zza = i3;
        this.zzb = str;
        this.zzc = i4;
        this.zzd = list == null ? Collections.emptyList() : Collections.unmodifiableList(list);
        this.zze = bArr;
    }

    public final int zza() {
        int i3 = this.zzc;
        if (i3 != 2) {
            return i3 != 3 ? 0 : 512;
        }
        return C13781a.f101803n;
    }
}
