package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.json.C13293am;
import com.json.C14170v8;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public final class zzgi {
    public static final /* synthetic */ int zzh = 0;
    public final Uri zza;
    public final int zzb;

    @Nullable
    public final byte[] zzc;
    public final Map zzd;
    public final long zze;
    public final long zzf;
    public final int zzg;

    static {
        zzax.zzb("media3.datasource");
    }

    private zzgi(Uri uri, long j3, int i3, @Nullable byte[] bArr, Map map, long j4, long j5, @Nullable String str, int i4, @Nullable Object obj) {
        boolean z2 = false;
        boolean z3 = j4 >= 0;
        zzdb.zzd(z3);
        zzdb.zzd(z3);
        if (j5 > 0) {
            z2 = true;
        } else if (j5 == -1) {
            j5 = -1;
            z2 = true;
        }
        zzdb.zzd(z2);
        uri.getClass();
        this.zza = uri;
        this.zzb = 1;
        this.zzc = null;
        this.zzd = Collections.unmodifiableMap(new HashMap(map));
        this.zze = j4;
        this.zzf = j5;
        this.zzg = i4;
    }

    @Deprecated
    public zzgi(Uri uri, long j3, long j4, @Nullable String str) {
        this(uri, 0L, 1, null, Collections.emptyMap(), j3, j4, null, 0, null);
    }

    public final String toString() {
        return "DataSpec[" + C13293am.f99294a + " " + this.zza.toString() + ", " + this.zze + ", " + this.zzf + ", null, " + this.zzg + C14170v8.i.f104248e;
    }

    public final zzgg zza() {
        return new zzgg(this, null);
    }

    public final boolean zzb(int i3) {
        return (this.zzg & i3) == i3;
    }
}
