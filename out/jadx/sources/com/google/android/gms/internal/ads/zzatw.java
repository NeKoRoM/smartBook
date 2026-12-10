package com.google.android.gms.internal.ads;

import android.content.pm.ApkChecksum;
import android.content.pm.PackageManager;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class zzatw implements PackageManager.OnChecksumsReadyListener {
    final zzgfa zza = zzgfa.zze();

    @Override // android.content.pm.PackageManager.OnChecksumsReadyListener
    public final void onChecksumsReady(List list) {
        if (list == null) {
            this.zza.zzc("");
            return;
        }
        try {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                ApkChecksum apkChecksumM74648a = AbstractC10314a.m74648a(list.get(i3));
                if (apkChecksumM74648a.getType() == 8) {
                    zzgfa zzgfaVar = this.zza;
                    zzgcb zzgcbVarZzf = zzgcb.zzi().zzf();
                    byte[] value = apkChecksumM74648a.getValue();
                    zzgfaVar.zzc(zzgcbVarZzf.zzj(value, 0, value.length));
                    return;
                }
            }
        } catch (Throwable unused) {
        }
        this.zza.zzc("");
    }
}
