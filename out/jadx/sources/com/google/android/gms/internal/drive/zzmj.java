package com.google.android.gms.internal.drive;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
final class zzmj extends zzmi {
    zzmj(int i3) {
        super(i3, null);
    }

    @Override // com.google.android.gms.internal.drive.zzmi
    public final void zzbp() {
        if (!isImmutable()) {
            for (int i3 = 0; i3 < zzer(); i3++) {
                Map.Entry entryZzaw = zzaw(i3);
                if (((zzkd) entryZzaw.getKey()).zzcs()) {
                    entryZzaw.setValue(Collections.unmodifiableList((List) entryZzaw.getValue()));
                }
            }
            for (Map.Entry entry : zzes()) {
                if (((zzkd) entry.getKey()).zzcs()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.zzbp();
    }
}
