package com.google.android.gms.location;

import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class LocationStatusCodes {
    public static final int ERROR = 1;
    public static final int GEOFENCE_NOT_AVAILABLE = 1000;
    public static final int GEOFENCE_TOO_MANY_GEOFENCES = 1001;
    public static final int GEOFENCE_TOO_MANY_PENDING_INTENTS = 1002;
    public static final int SUCCESS = 0;

    private LocationStatusCodes() {
    }

    public static int zza(int i3) {
        if ((i3 < 0 || i3 > 1) && (i3 < 1000 || i3 >= 1006)) {
            return 1;
        }
        return i3;
    }

    @NonNull
    public static Status zzb(int i3) {
        if (i3 == 1) {
            i3 = 13;
        }
        return new Status(i3);
    }
}
