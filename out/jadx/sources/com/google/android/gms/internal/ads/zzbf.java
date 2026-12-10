package com.google.android.gms.internal.ads;

import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes11.dex */
@VisibleForTesting
final class zzbf {
    public final int zza;

    public zzbf(int i3, int i4) {
        this.zza = i4;
    }

    public final int zza() {
        int i3 = this.zza;
        if (i3 == 2) {
            return 10;
        }
        if (i3 == 5) {
            return 11;
        }
        if (i3 == 29) {
            return 12;
        }
        if (i3 == 42) {
            return 16;
        }
        if (i3 != 22) {
            return i3 != 23 ? 0 : 15;
        }
        return 1073741824;
    }
}
