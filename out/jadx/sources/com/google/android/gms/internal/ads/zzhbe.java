package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class zzhbe extends zzhbj {
    zzhbe() {
        super(null);
    }

    @Override // com.google.android.gms.internal.ads.zzhbj
    public final void zza() {
        if (!zzj()) {
            for (int i3 = 0; i3 < zzc(); i3++) {
                Map.Entry entryZzg = zzg(i3);
                if (((zzgyl) ((zzhbf) entryZzg).zza()).zze()) {
                    entryZzg.setValue(Collections.unmodifiableList((List) entryZzg.getValue()));
                }
            }
            for (Map.Entry entry : zzd()) {
                if (((zzgyl) entry.getKey()).zze()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.zza();
    }
}
