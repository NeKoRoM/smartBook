package com.google.android.gms.ads.internal.util;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.common.util.ClientLibraryUtils;
import com.google.android.gms.internal.ads.zzaox;
import com.google.android.gms.internal.ads.zzaps;
import com.google.android.gms.internal.ads.zzaqw;
import com.google.android.gms.internal.ads.zzbcn;
import com.google.android.gms.internal.ads.zzcao;
import com.google.common.util.concurrent.ListenableFuture;
import com.json.C13293am;
import java.util.Map;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes10.dex */
@ParametersAreNonnullByDefault
public final class zzbn {
    private static zzaps zza;
    private static final Object zzb = new Object();

    /* JADX WARN: Code duplicated, block: B:16:0x0036 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:7:0x0010, B:9:0x0014, B:11:0x001d, B:13:0x002f, B:17:0x003b, B:16:0x0036, B:18:0x003d), top: B:22:0x0010 }] */
    public zzbn(Context context) {
        zzaps zzapsVarZza;
        context = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        synchronized (zzb) {
            try {
                if (zza == null) {
                    zzbcn.zza(context);
                    if (ClientLibraryUtils.isPackageSide()) {
                        zzapsVarZza = zzaqw.zza(context, null);
                    } else {
                        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzev)).booleanValue()) {
                            zzapsVarZza = zzay.zzb(context);
                        } else {
                            zzapsVarZza = zzaqw.zza(context, null);
                        }
                    }
                    zza = zzapsVarZza;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final ListenableFuture zza(String str) {
        zzcao zzcaoVar = new zzcao();
        zza.zza(new zzbl(str, null, zzcaoVar));
        return zzcaoVar;
    }

    public final ListenableFuture zzb(int i3, String str, @Nullable Map map, @Nullable byte[] bArr) {
        zzbj zzbjVar = new zzbj(null);
        zzbh zzbhVar = new zzbh(this, str, zzbjVar);
        com.google.android.gms.ads.internal.util.client.zzl zzlVar = new com.google.android.gms.ads.internal.util.client.zzl(null);
        zzbi zzbiVar = new zzbi(this, i3, str, zzbjVar, zzbhVar, bArr, map, zzlVar);
        if (com.google.android.gms.ads.internal.util.client.zzl.zzk()) {
            try {
                zzlVar.zzd(str, C13293am.f99294a, zzbiVar.zzl(), zzbiVar.zzx());
            } catch (zzaox e3) {
                com.google.android.gms.ads.internal.util.client.zzm.zzj(e3.getMessage());
            }
        }
        zza.zza(zzbiVar);
        return zzbjVar;
    }
}
