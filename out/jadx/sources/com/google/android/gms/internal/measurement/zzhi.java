package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import com.google.android.gms.drive.DriveFile;
import com.google.common.base.Optional;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;

/* JADX INFO: loaded from: classes8.dex */
public final class zzhi {
    private static volatile Optional<Boolean> zza = Optional.m79274a();
    private static final Object zzb = new Object();

    private static boolean zza(Context context) {
        try {
            return (context.getPackageManager().getApplicationInfo("com.google.android.gms", 0).flags & TsExtractor.TS_STREAM_TYPE_AC3) != 0;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public static boolean zza(Context context, Uri uri) {
        String authority = uri.getAuthority();
        boolean z2 = false;
        if (!"com.google.android.gms.phenotype".equals(authority)) {
            Log.e("PhenotypeClientHelper", authority + " is an unsupported authority. Only com.google.android.gms.phenotype authority is supported.");
            return false;
        }
        if (zza.mo79158c()) {
            return ((Boolean) zza.mo79157b()).booleanValue();
        }
        synchronized (zzb) {
            try {
                if (zza.mo79158c()) {
                    return ((Boolean) zza.mo79157b()).booleanValue();
                }
                if (!"com.google.android.gms".equals(context.getPackageName())) {
                    ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.phenotype", Build.VERSION.SDK_INT < 29 ? 0 : DriveFile.MODE_READ_ONLY);
                    if (providerInfoResolveContentProvider != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName)) {
                    }
                    zza = Optional.m79275d(Boolean.valueOf(z2));
                    return ((Boolean) zza.mo79157b()).booleanValue();
                }
                if (zza(context)) {
                    z2 = true;
                }
                zza = Optional.m79275d(Boolean.valueOf(z2));
                return ((Boolean) zza.mo79157b()).booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
