package com.google.android.gms.drive.events;

import androidx.annotation.Nullable;
import com.google.android.gms.drive.DriveId;

/* JADX INFO: loaded from: classes3.dex */
public final class zzj {
    public static boolean zza(int i3, @Nullable DriveId driveId) {
        if (i3 != 1) {
            if (i3 == 4 || i3 == 7) {
                return driveId == null;
            }
            if (i3 != 8) {
                return false;
            }
        }
        return driveId != null;
    }
}
