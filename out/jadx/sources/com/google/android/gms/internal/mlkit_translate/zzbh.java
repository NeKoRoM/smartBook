package com.google.android.gms.internal.mlkit_translate;

import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzbh {
    static final zzbh zzb = zzb();

    /* synthetic */ zzbh(zzbg zzbgVar) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static zzbh zzb() {
        zzbc zzbcVar = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        try {
            try {
                Class.forName("java.nio.file.Path");
                return new zzbd(zzbcVar);
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException unused) {
                return new zzbf(objArr == true ? 1 : 0);
            }
        } catch (ClassNotFoundException unused2) {
            return ((Integer) Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null)).intValue() < ((Integer) Class.forName("android.os.Build$VERSION_CODES").getField("JELLY_BEAN").get(null)).intValue() ? new zzbf(objArr3 == true ? 1 : 0) : new zzav(objArr2 == true ? 1 : 0);
        }
    }

    abstract File zza();
}
