package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes13.dex */
public enum zzs {
    DEBUG(3),
    ERROR(6),
    INFO(4),
    VERBOSE(2),
    WARN(5);

    zzs(int i3) {
    }

    public static zzs zza(int i3) {
        if (i3 == 2) {
            return VERBOSE;
        }
        if (i3 == 3) {
            return DEBUG;
        }
        if (i3 != 5) {
            return i3 != 6 ? INFO : ERROR;
        }
        return WARN;
    }
}
