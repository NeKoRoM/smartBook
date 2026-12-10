package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import javax.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes12.dex */
@ParametersAreNonnullByDefault
public final class zzboi {

    @VisibleForTesting
    static final com.google.android.gms.ads.internal.util.zzbc zza = new zzbog();

    @VisibleForTesting
    static final com.google.android.gms.ads.internal.util.zzbc zzb = new zzboh();
    private final zzbnu zzc;

    public zzboi(Context context, VersionInfoParcel versionInfoParcel, String str, @Nullable zzfko zzfkoVar) {
        this.zzc = new zzbnu(context, versionInfoParcel, str, zza, zzb, zzfkoVar);
    }

    public final zzbny zza(String str, zzbob zzbobVar, zzboa zzboaVar) {
        return new zzbom(this.zzc, str, zzbobVar, zzboaVar);
    }

    public final zzbor zzb() {
        return new zzbor(this.zzc);
    }
}
