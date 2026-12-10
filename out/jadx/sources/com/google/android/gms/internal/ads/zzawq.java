package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes6.dex */
public final class zzawq extends zzaxt {
    public zzawq(zzawf zzawfVar, String str, String str2, zzasf zzasfVar, int i3, int i4) {
        super(zzawfVar, "ixYfTYsdoNOUTNdQh/wT/2cJJ79pJ44MoQEAe7G5x6Iqy1F1xj2tWQNOQTIxtV7u", "WP0A/iiJ0kwZaUHwj1D1bpbR/N680LqPRhfJ3Mm7j/s=", zzasfVar, i3, 89);
    }

    @Override // com.google.android.gms.internal.ads.zzaxt
    protected final void zza() throws IllegalAccessException, InvocationTargetException {
        String str = (String) this.zze.invoke(null, null);
        synchronized (this.zzd) {
            this.zzd.zzg(str);
        }
    }
}
